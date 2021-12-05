/*
 * Alepo Copyright
 */
package com.alepo.se.notification.processors.factory;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.notification.constants.EmailRuleStatusCodeInterface;
import com.alepo.se.notification.model.EmailRule;
import com.alepo.se.notification.processors.pojo.DataItem;
import com.alepo.se.notification.processors.pojo.TriggerRequest;
import com.alepo.se.notification.processors.pojo.TriggerResponse;
import com.alepo.se.notification.service.EmailRuleLocalServiceUtil;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.notification.utils.EmailRuleLogWriter;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class CustomEmailRuleScheduleEventProcessor implements the interface to create custom email rule and scheduled events.
 * 
 */
public class CustomEmailRuleScheduleEventProcessor implements ScheduledEventProcessor, EmailRuleStatusCodeInterface
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(CustomEmailRuleScheduleEventProcessor.class);


    /*
     * Processes the scheduled event.
     * 
     * @see com.alepo.notification.processors.factory.ScheduledEventProcessor#processScheduledEvent (java.lang.String, java.lang.String)
     */
    @SuppressWarnings(
    {"unchecked", "rawtypes"})
    @Override
    public void processScheduledEvent(String ruleName, String jobName)
    {
        _log.info("Start email rule process : " + ruleName);
        try
        {
            DynamicQuery query = DynamicQueryFactoryUtil.forClass(EmailRule.class);
            query.add(RestrictionsFactoryUtil.eq("ruleName", ruleName));
            List<EmailRule> items = (List) EmailRuleLocalServiceUtil.dynamicQuery(query);
            if (!items.isEmpty())
            {
                long emailRuleLogIndex = 0L;
                EmailRule emailRuleObject = items.get(0);
                emailRuleLogIndex = EmailRuleLogWriter.getInstance().writeEmailRuleLog(ruleName);
                int emailEvent = checkEvents(emailRuleObject.getEmailEventName(), emailRuleLogIndex, "EMAIL");
                int smsEvent = checkEvents(emailRuleObject.getSmsEventName(), emailRuleLogIndex, "SMS");
                String userQuery = emailRuleObject.getToSqlStatement();
                List<String[]> rsItems = getResultArrayList(userQuery.trim());
                if (rsItems.isEmpty())
                {
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, null, null, null,
                            EmailRuleStatusCodeInterface.MESSAGE_NO_USER_FOUND_IN_CRITERIA);
                }
                else
                {
                    processResultList(rsItems, emailRuleObject, emailRuleLogIndex, emailEvent, smsEvent);
                }
            }
        }
        catch (SystemException e)
        {
            _log.debug(e.getMessage());
        }
        catch (Exception e)
        {
            _log.debug(e.getMessage());
        }
    }


    /**
     * Processes the result list.
     *
     * @param rsItems the rs items
     * @param emailRuleObject the email rule object
     * @param emailRuleLogIndex the email rule log index
     * @param emailEvent the email event
     * @param smsEvent the sms event
     */
    private void processResultList(List<String[]> rsItems, EmailRule emailRuleObject, long emailRuleLogIndex, int emailEvent, int smsEvent)
    {
        for (int i = 0; i < rsItems.size(); i++)
        {
            String[] userItems = rsItems.get(i);
            String userIndex = userItems[0];
            if (StringUtils.isNotEmpty(userIndex))
            {
                ArrayList<TriggerRequest> requestArrList = getTriggerRequestArray(emailRuleLogIndex, emailRuleObject, userItems, emailEvent,
                        smsEvent);
                if (requestArrList != null)
                {
                    TriggerRequest[] trigerRequests = new TriggerRequest[requestArrList.size()];
                    TriggerRequest[] requestArr = requestArrList.toArray(trigerRequests);
                    TriggerResponse[] trigger = NotificationServiceUtil.trigger(requestArr);
                    /**
                     * Check trigger response
                     */
                    processResponse(trigger, emailEvent, emailRuleLogIndex, userIndex);
                }
            }
            else
            {
                /**
                 * Log this because user not present.
                 */
                EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, null, null, null,
                        EmailRuleStatusCodeInterface.MESSAGE_USERNOT_FOUND);
            }
        }
    }


    /**
     * Processes the response.
     *
     * @param trigger the trigger
     * @param emailEvent the email event
     * @param emailRuleLogIndex the email rule log index
     * @param userIndex the user index
     */
    private void processResponse(TriggerResponse[] trigger, int emailEvent, long emailRuleLogIndex, String userIndex)
    {
        for (int j = 0; j < trigger.length; j++)
        {
            TriggerResponse res = trigger[j];
            if (res == null)
            {
                if (emailEvent == 0)
                {
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, String.valueOf(userIndex), "-1", null,
                            EmailRuleStatusCodeInterface.MESSAGE_FAILED_TO_SEND_EMAIL);
                }
                else
                {
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, String.valueOf(userIndex), null, "-1",
                            EmailRuleStatusCodeInterface.MESSAGE_FAILED_TO_SEND_EMAIL);
                }
            }
            else
            {
                if (j == 1)
                {
                    _log.debug("Trigger response for SMS status code : " + res.getStatusCode());
                    _log.debug("Trigger response for SMS status message : " + res.getStatusMessage());
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, String.valueOf(userIndex), null,
                            String.valueOf(res.getStatusCode()), res.getStatusMessage());
                }
                else
                {
                    if (emailEvent == 0)
                    {
                        _log.debug("Trigger response for email status code : " + res.getStatusCode());
                        _log.debug("Trigger response for email status message : " + res.getStatusMessage());
                        EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, String.valueOf(userIndex),
                                String.valueOf(res.getStatusCode()), null, res.getStatusMessage());
                    }
                    else
                    {
                        _log.debug("Trigger response for SMS status code : " + res.getStatusCode());
                        _log.debug("Trigger response for SMS status message : " + res.getStatusMessage());
                        EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, String.valueOf(userIndex), null,
                                String.valueOf(res.getStatusCode()), res.getStatusMessage());
                    }
                }
            }
        }
    }


    /**
     * Returns the trigger request array.
     * 
     * @param emailRuleLogIndex the email rule log index
     * @param emailRuleObject the email rule object
     * @param usersDetails the users details
     * @param emailEvent the email event
     * @param smsEvent the sms event
     * @return the trigger request array
     */
    private ArrayList<TriggerRequest> getTriggerRequestArray(long emailRuleLogIndex, EmailRule emailRuleObject, String[] usersDetails, int emailEvent,
            int smsEvent)
    {
        ArrayList<TriggerRequest> arrlist = null;
        if (emailRuleObject != null && usersDetails != null)
        {
            arrlist = new ArrayList<TriggerRequest>();
            String userIndex = usersDetails[0];
            if (emailEvent == 0)
            {
                if (StringUtils.isNotEmpty(usersDetails[1]))
                {
                    TriggerRequest requestArrEmail = new TriggerRequest();
                    DataItem[] dataItems = new DataItem[2];
                    dataItems[0] = new DataItem("ScheduledJobName", emailRuleObject.getRuleName());
                    dataItems[1] = new DataItem("userIndex", userIndex);
                    requestArrEmail.setDataItems(dataItems);
                    requestArrEmail.setSync(false);
                    requestArrEmail.setEventName(emailRuleObject.getEmailEventName());
                    arrlist.add(requestArrEmail);
                    _log.debug("User email id found");
                }
                else
                {
                    /**
                     * Log this because user email id not present.
                     */
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, /* userEmailId */"", "-1", null,
                            EmailRuleStatusCodeInterface.MESSAGE_USER_EMAILID_NOTFOUND);
                    _log.debug("User email id not available");
                }
            }
            if (smsEvent == 0)
            {
                String userMobileNo = usersDetails[2];
                if (StringUtils.isNotEmpty(userMobileNo))
                {
                    TriggerRequest requestArrSMS = new TriggerRequest();
                    DataItem[] dataItems = new DataItem[2];
                    dataItems[0] = new DataItem("ScheduledJobName", emailRuleObject.getRuleName());
                    dataItems[1] = new DataItem("userIndex", userIndex);
                    _log.debug("Data items : " + Arrays.toString(dataItems));
                    requestArrSMS.setDataItems(dataItems);
                    requestArrSMS.setSync(false);
                    requestArrSMS.setEventName(emailRuleObject.getSmsEventName());
                    arrlist.add(requestArrSMS);
                    _log.debug("User mobile number found");
                }
                else
                {
                    /**
                     * Log this because user email id not present.
                     */
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, userMobileNo, null, "-1",
                            EmailRuleStatusCodeInterface.MESSAGE_USER_MOBILE_NO_NOTFOUND);
                    _log.debug("User mobile number not available");
                }
            }
        }
        return arrlist;
    }


    /**
     * Returns the result array list.
     * 
     * @param userQuery the user query
     * @return the result array list
     */
    private List<String[]> getResultArrayList(String userQuery)
    {
        List<String[]> items = null;
        try
        {
            List<Object> rsItems = CustomQueryLocalServiceUtil.queryResultSet(userQuery, null, null, null);
            if (!rsItems.isEmpty())
            {
                _log.info("Query result size : " + rsItems.size());
                items = new ArrayList<String[]>();
                for (Object obj : rsItems)
                {
                    Object[] objArray = (Object[]) obj;
                    if (objArray[0] != null)
                    {
                        String[] userItem =
                        {null, null, null};
                        userItem[0] = GetterUtil.getString((String) objArray[0], "");
                        userItem[1] = GetterUtil.getString((String) objArray[1], "");
                        userItem[2] = GetterUtil.getString((String) objArray[2], "");
                        items.add(userItem);
                    }
                }
            }
        }
        catch (SystemException e)
        {
            _log.debug(e.getMessage());
        }
        return items;
    }


    /**
     * Checks the events.
     * 
     * @param eventName the event name
     * @param emailRuleLogIndex the email rule log index
     * @param eventType the event type
     * @return the int
     */
    private int checkEvents(String eventName, long emailRuleLogIndex, String eventType)
    {
        try
        {
            if (StringUtils.isBlank(eventName))
            {
                /**
                 * Event name not configured in emailrule.
                 */
                return 1;
            }
            else
            {
                EventLocalServiceUtil.getEvent(eventName);
            }
        }
        catch (SystemException e)
        {
            processException(e, eventType, emailRuleLogIndex);
        }
        catch (PortalException e)
        {
            processException(e, eventType, emailRuleLogIndex);
        }
        return -1;
    }


    /**
     * Processes the exception.
     *
     * @param e the e
     * @param eventType the event type
     * @param emailRuleLogIndex the email rule log index
     */
    private void processException(Exception e, String eventType, long emailRuleLogIndex)
    {
        _log.debug(e.getMessage());
        /**
         * Event name available in emailRule but event not present in Event table. So log this status against corresponding event name.
         */
        if ("EMAIL".equals(eventType))
        {
            EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, null, "-1", null,
                    EmailRuleStatusCodeInterface.MESSAGE_EVENT_NOT_PRESENT);
        }
        else
        {
            EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, null, null, "-1",
                    EmailRuleStatusCodeInterface.MESSAGE_EVENT_NOT_PRESENT);
        }
    }
}
