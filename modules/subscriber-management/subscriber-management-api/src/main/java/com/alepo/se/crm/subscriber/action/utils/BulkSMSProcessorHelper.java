package com.alepo.se.crm.subscriber.action.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.portlet.ActionRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.processor.base.SubscriberManagementErrorKeys;
import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.NotificationServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;
import com.liferay.portal.util.PortalUtil;


public class BulkSMSProcessorHelper extends SQLTableAjaxProcessor implements Runnable
{

    private Log logger = LogFactoryUtil.getLog(BulkSMSProcessorHelper.class);
    private ActionRequest req;


    public BulkSMSProcessorHelper(ActionRequest req, String propertyFile, boolean blockMode) throws Exception
    {
        super(propertyFile, blockMode);
        this.req = req;
        logger.debug("Bulk SMS Processing Helper Created");
    }


    @Override
    public void run()
    {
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


    private void processMobileSMSSend(String eventName)
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        HttpSession session = request.getSession();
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
        String newQuery = buildQuery(request, sColumns, query);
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