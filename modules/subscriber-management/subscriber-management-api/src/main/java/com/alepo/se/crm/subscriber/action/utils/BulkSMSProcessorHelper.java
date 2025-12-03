package com.alepo.se.crm.subscriber.action.utils;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.portlet.ActionRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;


/**
 * The BulkSMSProcessorHelper class extends the SQLTableAjaxProcessor to provide
 * functionality for processing bulk SMS tasks. It implements the Runnable interface,
 * allowing it to be executed in a separate thread.
 *
 * This class is designed to handle the queuing and sending of SMS messages in bulk, as
 * part of a messaging or notification system. It provides methods for sending individual
 * messages, processing events that trigger bulk sends, and managing the overall messaging
 * workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class BulkSMSProcessorHelper extends SQLTableAjaxProcessor implements Runnable
{

    private Log logger = LogFactoryUtil.getLog(BulkSMSProcessorHelper.class);
    private ActionRequest req;
    private HttpSession session;
    private long companyId;


    /**
     * Constructs a new BulkSMSProcessorHelper instance for handling bulk SMS processing
     * tasks. This constructor initializes the helper with the necessary context and
     * configurations.
     *
     * @param req The action request object containing request data.
     * @param propertyFile The path to the configuration property file.
     * @param blockMode A boolean indicating if the processing should be in blocking mode.
     * @param session The HTTP session associated with the request.
     * @throws Exception If an error occurs during the initialization of the processor
     *             helper.
     *
     * @AIGeneratedComment.
     */
    public BulkSMSProcessorHelper(ActionRequest req, String propertyFile, boolean blockMode, HttpSession session, long companyId) throws Exception
    {
        super();
        this.req = req;
        this.session = session;
        logger.debug("Bulk SMS Processing Helper Created");
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread when the BulkSMSProcessorHelper is executed as a
     * Runnable. This method initiates the processing of SMS sending tasks.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        CompanyThreadLocal.setCompanyId(this.companyId);
        logger.debug("Bulk SMS Processing Helper Started");
        String eventName = ConfUtil.getInstance().getKeyValue("NotificationService", "EventBulkSMS", "admin.conf");
        logger.debug("Value of Event Name for sendBulkSMS from Properties file: " + eventName);
        if (eventName != null)
        {
            String type = GetterUtil.getString(req.getParameter("sendtype"));
            if ("individualsms".equals(type) || "csv-sms-userindices".equals(type))
            {
                processIndividualSMSSend(eventName);
            }
            else if ("user".equals(type))
            {
                processUserBulkSMSSend(eventName);
            }
            else if ("file".equals(type))
            {
                processMobileSMSSend(eventName);
            }
            else if ("mobile".equals(type))
            {
                processMobileSMSSend(eventName);
            }
        }
        else
        {
            logger.error("Notification Event name is not present in admin.conf");
        }
        logger.debug("Bulk SMS Processing Helper Ended");
    }


    /**
     * Handles the sending of individual SMS messages for a given event. This method sends
     * a single SMS message to a user associated with the specified event name.
     *
     * @param eventName The name of the event that requires sending an SMS to an
     *            individual.
     *
     * @AIGeneratedComment.
     */
    private void processIndividualSMSSend(String eventName)
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        HttpSession session = request.getSession();
        String usersString = GetterUtil.getString(req.getParameter("userIndexes"));
        if (StringUtils.isEmpty(usersString))
        {
            usersString = GetterUtil.getString(session.getAttribute("userIndexes") + StringPool.BLANK);
        }
        logger.info("userIndexes: " + usersString);
        String smsBody = GetterUtil.getString(req.getParameter("body"));
        String[] users = usersString.split(",");
        String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
        for (String userIndex : users)
        {
            try
            {
                SubscriberDetail userDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(userIndex));
                String mobileNo = userDetails.getMobile();
                triggerMessaging(userIndex, mobileNo, smsBody, loggedUser, eventName, "INDIVIDUALUSER");
            }
            catch (Exception e)
            {
                logger.error(e.getMessage(), e);
            }
        }
    }


    /**
     * Processes the sending of SMS messages to mobile devices associated with a specific
     * event. This method filters messages by the event name and sends them to the mobile
     * numbers linked to the event.
     *
     * @param eventName The name of the event triggering the SMS send.
     *
     * @AIGeneratedComment.
     */
    private void processMobileSMSSend(String eventName)
    {
        String smsTo = req.getParameter("toMobile");
        if (StringUtils.isEmpty(smsTo))
        {
            smsTo = (String) session.getAttribute("smsTo");
        }
        smsTo = String.valueOf(smsTo).replaceAll(StringPool.SEMICOLON, StringPool.COMMA);
        String smsBody = req.getParameter("body");
        String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
        if (smsTo != null && !smsTo.equals(StringPool.BLANK))
        {
            String[] mobiles = smsTo.split(StringPool.COMMA);
            for (String mobile : mobiles)
            {
                try
                {
                    TriggerRequest[] soapRequest = new TriggerRequest[1];
                    TriggerRequest notif = new TriggerRequest();
                    notif.setEventName(String.valueOf(eventName));
                    notif.setPriority(4);
                    notif.setTimeToLive(0L);
                    notif.setSync(false);
                    DataItem dataItem = new DataItem("USER", GetterUtil.getString(mobile));
                    DataItem dataItem1 = new DataItem("CONTENTS", GetterUtil.getString(smsBody));
                    DataItem dataItem2 = new DataItem("CALLERUSER", GetterUtil.getString(loggedUser));
                    DataItem[] dataItems = {dataItem, dataItem1, dataItem2};
                    notif.setDataItems(dataItems);
                    soapRequest[0] = notif;
                    TriggerResponse[] respArray = NotificationServiceUtil.trigger(soapRequest);
                    if (respArray != null)
                    {
                        logger.debug("Response array lenght is: " + respArray.length);
                        if (respArray.length > 0)
                        {
                            logger.debug("Response code from notification is: " + respArray[0].getStatusCode());
                            if (respArray[0].getStatusCode() == 102)
                            {
                                logger.info("SMS sent successfully to " + smsTo + ", Response =" + respArray[0].getStatusMessage());
                            }
                            else
                            {
                                logger.error("Failed to send sms to " + smsTo + ", Response =" + respArray[0].getStatusMessage());
                            }
                        }
                    }
                }
                catch (Exception e)
                {
                    logger.error("Failed to send sms to " + mobile, e);
                }
            }
        }
    }


    /**
     * Processes the sending of bulk SMS messages for a specific event. This method
     * iterates through a collection of messages associated with the event and triggers
     * their sending.
     *
     * @param eventName The name of the event for which bulk SMS messages should be sent.
     *
     * @AIGeneratedComment.
     */
    private void processUserBulkSMSSend(String eventName)
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        HttpSession session = request.getSession();
        String smsBody = req.getParameter("body");
        String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
        long sleepTime = GetterUtil.getLong(req.getParameter("sleepTime"));
        try
        {
            String query = createBulkProcesingQuery(request);
            int startCount = 0;
            int endCount = 1000;
            boolean nextLoop = true;
            do
            {
                Iterator iterator = CustomQueryLocalServiceUtil.queryResultSetIterator(query, null, null, null, startCount, endCount);
                if (!iterator.hasNext())
                {
                    nextLoop = false;
                }
                if (nextLoop)
                {
                    String userIndex = null;
                    String mobileNo = null;
                    do
                    {
                        Object obj = iterator.next();
                        Object[] data = (Object[]) obj;
                        // send sms here....
                        userIndex = String.valueOf(data[0]);
                        mobileNo = String.valueOf(data[1]);
                        logger.debug("UserIndex String : " + userIndex);
                        logger.debug("Mobile Number String : " + mobileNo);
                        triggerMessaging(userIndex, mobileNo, smsBody, loggedUser, eventName, StringPool.BLANK);
                    }
                    while (iterator.hasNext());
                }
                startCount = startCount + 1000;
                endCount = endCount + 1000;
                try
                {
                    Thread.sleep(sleepTime);
                }
                catch (Exception e)
                {
                    logger.error(e);
                }
            }
            while (nextLoop);
        }
        catch (Exception e)
        {
            logger.error(e);
        }
    }


    /**
     * Retrieves the count of bulk SMS messages that are queued for sending to users. This
     * method may access a database or message queue to determine the number of pending
     * SMS messages.
     *
     * @return The number of bulk SMS messages awaiting dispatch.
     * @throws AlepoCustomException If there is a custom exception condition encountered
     *             during the operation.
     * @throws SystemException If a system-level error occurs, preventing the operation
     *             from completing successfully.
     *
     * @AIGeneratedComment.
     */
    public int getUserBulkSMSCount() throws AlepoCustomException, SystemException
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        String queryId = request.getParameter("queryId") + ".count";
        String query = SqlQueriesUtil.getInstance().getQuery(queryId);
        if (StringUtils.isEmpty(query) && !query.equals(queryId))
        {
            logger.debug("No Query Found for QueryId : " + queryId);
            throw new AlepoCustomException(SubscriberManagementErrorKeys.KEY_INVALID_CONGFIGURATION);
        }
        List<String> sColumns = new ArrayList<String>();
        logger.debug("sCoumns=" + sColumns);
        String newQuery = buildQuery(request, sColumns, query, null);
        logger.debug("newQuery=" + newQuery);
        if (newQuery != null)
        {
            query = newQuery;
            logger.debug("ADD_NO_SELECT = " + request.getParameter("ADD_NO_SELECT"));
            if (request.getParameter("ADD_NO_SELECT") == null)
            {
                logger.debug("Selected columns needs to be mofied..with one passed from datatable");
                // String selectClause = "Select ";
                StringBuffer selectClause = new StringBuffer("Select ");
                for (String entityAttr : sColumns)
                {
                    if (entityAttr.startsWith("table.") || entityAttr.startsWith("[d]table.") || entityAttr.startsWith("[ip]table."))
                    {
                        selectClause.append(getSearchColumn(entityAttr).replace(StringPool.AT, " AS "));
                        selectClause.append(StringPool.COMMA_AND_SPACE);
                    }
                }
                query = query.replaceFirst("(?i)select", selectClause.toString());
                query = query.replaceFirst("SELECT_CLAUSE", "1");
            }
            logger.debug("Executing Query : " + query);
            Iterator iterator = CustomQueryLocalServiceUtil.queryResultSetIterator(query, null, null, null, 0, 1);
            if (iterator != null && iterator.hasNext())
            {
                Object obj = iterator.next();
                Object[] data = (Object[]) obj;
                // send sms here....
                if (data[0] != null && !String.valueOf(data[0]).equals(StringPool.BLANK))
                {
                    return GetterUtil.getInteger(String.valueOf(data[0]));
                }
            }
        }
        throw new AlepoCustomException(SubscriberManagementErrorKeys.KEY_INVALID_REQUEST);
    }


    /**
     * Triggers the messaging service to send an SMS to a specified mobile number. This
     * method constructs the message payload and invokes the appropriate messaging service
     * or API.
     *
     * @param userIndex The index of the user in the system.
     * @param mobileNo The mobile number to which the SMS should be sent.
     * @param smsBody The body of the SMS message.
     * @param loggedUser The username of the user triggering the message.
     * @param eventName The name of the event prompting the SMS send.
     * @param userType The type of user receiving the message (e.g., admin, subscriber).
     *
     * @AIGeneratedComment.
     */
    private void triggerMessaging(String userIndex, String mobileNo, String smsBody, String loggedUser, String eventName, String userType)
    {
        if (StringUtils.isNotBlank(mobileNo))
        {
            TriggerRequest[] soapRequest = new TriggerRequest[1];
            TriggerRequest notif = new TriggerRequest();
            notif.setEventName(String.valueOf(eventName));
            notif.setPriority(4);
            notif.setTimeToLive(0L);
            notif.setSync(false);
            DataItem dataItem = new DataItem("USERINDEX", GetterUtil.getString(userIndex));
            DataItem dataItem1 = new DataItem("CONTENTS", GetterUtil.getString(smsBody));
            DataItem dataItem2 = new DataItem("CALLERUSER", GetterUtil.getString(loggedUser));
            DataItem dataItem3 = new DataItem("USER", GetterUtil.getString(mobileNo));
            DataItem[] dataItems = {dataItem, dataItem1, dataItem2, dataItem3};
            notif.setDataItems(dataItems);
            soapRequest[0] = notif;
            TriggerResponse[] respArray = NotificationServiceUtil.trigger(soapRequest);
            String msg = userType.equalsIgnoreCase("INDIVIDUALUSER") ? userIndex : mobileNo;
            if (respArray != null)
            {
                logger.debug("Response array lenght is: " + respArray.length);
                if (respArray.length > 0)
                {
                    logger.debug("Response code from notification is: " + respArray[0].getStatusCode());
                    if (respArray[0].getStatusCode() == 102)
                    {
                        logger.info("SMS sent successfully to User" + msg + ", Response =" + respArray[0].getStatusMessage());
                    }
                    else
                    {
                        logger.error("Failed to send sms to " + msg + ", Response =" + respArray[0].getStatusMessage());
                    }
                }
            }
        }
    }
}