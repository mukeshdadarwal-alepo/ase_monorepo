package com.alepo.se.crm.subscriber.action.utils;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.Iterator;

import javax.portlet.ActionRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;


public class BulkEmailProcessorHelper extends SQLTableAjaxProcessor implements Runnable
{

    private Log logger = LogFactoryUtil.getLog(BulkEmailProcessorHelper.class);
    private ActionRequest req;


    public BulkEmailProcessorHelper(ActionRequest req, String propertyFile, boolean blockMode) throws Exception
    {
        super();
        this.req = req;
        logger.debug("Bulk Email Processing Helper Created");
    }


    @Override
    public void run()
    {
        logger.debug("Bulk Email Processing Helper Started");
        String eventName = ConfUtil.getInstance().getKeyValue("NotificationService", "EventSendEmail", "admin.conf");
        logger.debug("Value of Event Name for sendBulkEmail from Properties file: " + eventName);
        if (eventName != null)
        {
            String type = GetterUtil.getString(req.getParameter("type"));
            if ("user".equals(type))
            {
                processUserBulkEmailSend(eventName);
            }
            else if ("file".equals(type))
            {
                processEmailSend(eventName);
            }
            else if ("individualemail".equals(type) || "csv-email-userindices".equals(type))
            {
                processIndividualEmailSend(eventName);
            }
            else
            {
                processEmailSend(eventName);
            }
        }
        else
        {
            logger.error("Notification Event name is not present in admin.conf");
        }
        logger.debug("Bulk SMS Processing Helper Ended");
    }


    private void processIndividualEmailSend(String eventName)
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        HttpSession session = request.getSession();
        String emailSubject = GetterUtil.getString(req.getParameter("subject"));
        String emailBody = GetterUtil.getString(req.getParameter("body"));
        String emailFrom = req.getParameter("from");
        String emailCc = "";
        emailCc = req.getParameter("cc");
        String emailBcc = "";
        emailBcc = req.getParameter("bcc");
        if ("Other".equalsIgnoreCase(emailFrom.trim()))
        {
            emailFrom = req.getParameter("other");
        }
        String usersString = GetterUtil.getString(req.getParameter("userIndexes"));
        if (StringUtils.isEmpty(usersString))
        {
            usersString = GetterUtil.getString(session.getAttribute("userIndexes") + "");
        }
        String[] users = usersString.split(StringPool.COMMA);
        String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
        for (String userIndex : users)
        {
            SubscriberDetail userDetails = null;
            try
            {
                userDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(userIndex));
            }
            catch (PortalException portExcp)
            {
                logger.error(portExcp);
                logger.debug(portExcp.getMessage());
            }
            catch (SystemException sysExcp)
            {
                logger.error(sysExcp);
                logger.debug(sysExcp.getMessage());
            }
            if (userDetails != null)
            {
                String email = userDetails.getEmail();
                if (StringUtils.isNotBlank(email))
                {
                    TriggerRequest[] soapRequest = new TriggerRequest[1];
                    TriggerRequest notif = new TriggerRequest();
                    notif.setEventName(GetterUtil.getString(eventName));
                    notif.setPriority(4);
                    notif.setTimeToLive(0L);
                    notif.setSync(false);
                    DataItem dataItem = new DataItem("EMAIL_TO", email);
                    DataItem dataItem1 = new DataItem("EMAIL_FROM", emailFrom);
                    DataItem dataItem2 = new DataItem("CC", emailCc);
                    DataItem dataItem3 = new DataItem("BCC", emailBcc);
                    DataItem dataItem4 = new DataItem("EMAIL_SUBJECT", emailSubject);
                    DataItem dataItem5 = new DataItem("EMAIL_BODY", emailBody);
                    DataItem dataItem6 = new DataItem("CALLERUSER", GetterUtil.getString(loggedUser));
                    DataItem dataItem7 = new DataItem("USERINDEX", userIndex);
                    DataItem[] dataItems = {dataItem, dataItem1, dataItem2, dataItem3, dataItem4, dataItem5, dataItem6, dataItem7};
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
                                logger.info("Email sent successfully from " + emailFrom + ", Response =" + respArray[0].getStatusMessage());
                            }
                            else
                            {
                                logger.error("Failed to send email to " + emailFrom + ", Response =" + respArray[0].getStatusMessage());
                            }
                        }
                    }
                }
            }
        }
    }


    private void processEmailSend(String eventName)
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        String emailTo = "";
        emailTo = GetterUtil.getString(req.getParameter("to")).replaceAll(";", ",");
        if (StringUtils.isEmpty(emailTo))
        {
            emailTo = (String) request.getSession().getAttribute("to");
        }
        String emailCc = "";
        emailCc = GetterUtil.getString(req.getParameter("cc")).replaceAll(";", ",");
        if (StringUtils.isEmpty(emailCc))
        {
            emailCc = (String) request.getSession().getAttribute("cc");
        }
        String emailBcc = GetterUtil.getString(req.getParameter("bcc")).replaceAll(";", ",");
        if (StringUtils.isEmpty(emailBcc))
        {
            emailBcc = (String) request.getSession().getAttribute("bcc");
        }
        String emailSubject = GetterUtil.getString(req.getParameter("subject"));
        String emailBody = GetterUtil.getString(req.getParameter("body"));
        String emailFrom = req.getParameter("from");
        if ("Other".equalsIgnoreCase(emailFrom.trim()))
        {
            emailFrom = req.getParameter("other");
        }
        TriggerRequest[] soapRequest = new TriggerRequest[1];
        TriggerRequest notif = new TriggerRequest();
        notif.setEventName(GetterUtil.getString(eventName));
        notif.setPriority(4);
        notif.setTimeToLive(0L);
        notif.setSync(false);
        DataItem dataItem = new DataItem("EMAIL_TO", emailTo);
        DataItem dataItem1 = new DataItem("EMAIL_FROM", emailFrom);
        DataItem dataItem2 = new DataItem("CC", emailCc);
        DataItem dataItem3 = new DataItem("BCC", emailBcc);
        DataItem dataItem4 = new DataItem("EMAIL_SUBJECT", emailSubject);
        DataItem dataItem5 = new DataItem("EMAIL_BODY", emailBody);
        try
        {
            HttpSession session = request.getSession();
            String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
            DataItem dataItem6 = new DataItem("CALLERUSER", GetterUtil.getString(loggedUser));
            DataItem[] dataItems = {dataItem, dataItem1, dataItem2, dataItem3, dataItem4, dataItem5, dataItem6};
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
                        logger.info("Email sent successfully from " + emailFrom + ", Response =" + respArray[0].getStatusMessage());
                    }
                    else
                    {
                        logger.error("Failed to send email from " + emailFrom + ", Response =" + respArray[0].getStatusMessage());
                    }
                }
            }
        }
        catch (RuntimeException e)
        {
            logger.error("failed to queue Email for :" + emailTo);
            logger.debug(e);
        }
    }


    private void processUserBulkEmailSend(String eventName)
    {
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        String emailSubject = GetterUtil.getString(req.getParameter("subject"));
        String emailBody = GetterUtil.getString(req.getParameter("body"));
        String emailFrom = req.getParameter("from");
        String emailCc = "";
        emailCc = req.getParameter("cc");
        String emailBcc = "";
        emailBcc = req.getParameter("bcc");
        long sleepTime = GetterUtil.getLong(req.getParameter("sleepTime"));
        if ("Other".equalsIgnoreCase(emailFrom.trim()))
        {
            emailFrom = req.getParameter("other");
        }
        try
        {
            String query = createBulkProcesingQuery(request);
            int startCount = 0;
            int endCount = 10;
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
                    String emailString = null;
                    do
                    {
                        Object obj = iterator.next();
                        Object[] data = (Object[]) obj;
                        // send sms here....
                        userIndex = String.valueOf(data[0]);
                        emailString = String.valueOf(data[1]);
                        logger.debug("UserIndex String : " + userIndex);
                        logger.debug("Email String : " + emailString);
                        if (!emailString.equals(StringPool.BLANK))
                        {
                            TriggerRequest[] soapRequest = new TriggerRequest[1];
                            TriggerRequest notif = new TriggerRequest();
                            notif.setEventName(String.valueOf(eventName));
                            notif.setPriority(4);
                            notif.setTimeToLive(0L);
                            notif.setSync(false);
                            DataItem dataItem1 = new DataItem("EMAIL_FROM", emailFrom);
                            DataItem dataItem2 = new DataItem("CC", emailCc);
                            DataItem dataItem3 = new DataItem("EMAIL_TO", emailString);
                            DataItem dataItem6 = new DataItem("BCC", emailBcc);
                            DataItem dataItem4 = new DataItem("EMAIL_SUBJECT", emailSubject);
                            DataItem dataItem5 = new DataItem("EMAIL_BODY", emailBody);
                            HttpSession session = request.getSession();
                            String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
                            DataItem dataItem7 = new DataItem("CALLERUSER", GetterUtil.getString(loggedUser));
                            DataItem dataItem8 = new DataItem("USERINDEX", userIndex);
                            DataItem[] dataItems = {dataItem1, dataItem2, dataItem3, dataItem4, dataItem5, dataItem6, dataItem7, dataItem8};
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
                                        logger.info("Email sent successfully to " + emailString + ", Response =" + respArray[0].getStatusMessage());
                                    }
                                    else
                                    {
                                        logger.error("Failed to send email to " + emailString + ", Response =" + respArray[0].getStatusMessage());
                                    }
                                }
                            }
                        }
                    }
                    while (iterator.hasNext());
                }
                startCount = startCount + 10;
                endCount = endCount + 10;
                try
                {
                    Thread.sleep(sleepTime);
                }
                catch (RuntimeException e)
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
}