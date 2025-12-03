package com.alepo.se.notification.processors.factory;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.notification.constants.EmailRuleStatusCodeInterface;
import com.alepo.se.notification.model.EmailRule;
import com.alepo.se.notification.service.EmailRuleLocalServiceUtil;
import com.alepo.se.notification.service.EventLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.notification.utils.EmailRuleLogWriter;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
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


/**
 * Processes scheduled events for custom email rules within the system.
 *
 * This class implements the ScheduledEventProcessor interface to handle the event
 * processing logic for email rule-based scheduling. It utilizes the
 * EmailRuleStatusCodeInterface to manage status codes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CustomEmailRuleScheduleEventProcessor implements ScheduledEventProcessor, EmailRuleStatusCodeInterface
{

    private static Log _log = LogFactoryUtil.getLog(CustomEmailRuleScheduleEventProcessor.class);


    /**
     * Processes a scheduled event based on the specified rule name and job name. This
     * method retrieves the relevant email rules and initiates the processing of each
     * rule.
     *
     * @param ruleName The name of the rule to process.
     * @param jobName The name of the job associated with the scheduled event.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @Override
    public void processScheduledEvent(String ruleName, String jobName)
    {
        _log.info("Start email rule process : " + ruleName);
        try
        {
            DynamicQuery query = EmailRuleLocalServiceUtil.dynamicQuery();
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
     * Processes the result set items for email or SMS event triggering. This method
     * iterates through the result set, constructs trigger requests, and initiates the
     * notification process.
     *
     * @param rsItems The list of result set items, each represented as a string array.
     * @param emailRuleObject The EmailRule object containing the rule details.
     * @param emailRuleLogIndex The index of the email rule log entry.
     * @param emailEvent The email event code.
     * @param smsEvent The SMS event code.
     *
     * @AIGeneratedComment.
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
                    processResponse(trigger, emailEvent, emailRuleLogIndex, userIndex);
                }
            }
            else
            {
                EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, null, null, null,
                        EmailRuleStatusCodeInterface.MESSAGE_USERNOT_FOUND);
            }
        }
    }


    /**
     * Processes the responses received from triggering email or SMS notifications. This
     * method updates the email rule log based on the responses and the associated user
     * index.
     *
     * @param trigger An array of TriggerResponse objects received after notification
     *            triggering.
     * @param emailEvent The email event code.
     * @param emailRuleLogIndex The index of the email rule log entry to update.
     * @param userIndex The index of the user associated with the response.
     *
     * @AIGeneratedComment.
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
     * Constructs an array of TriggerRequest objects based on user details and event
     * information. This method prepares the data needed to trigger email or SMS
     * notifications.
     *
     * @param emailRuleLogIndex The index of the email rule log entry.
     * @param emailRuleObject The EmailRule object containing the rule details.
     * @param usersDetails An array of user details required for the trigger.
     * @param emailEvent The email event code.
     * @param smsEvent The SMS event code.
     * @return An ArrayList of TriggerRequest objects prepared for notification
     *         triggering.
     *
     * @AIGeneratedComment.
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
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, "", "-1", null,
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
                    EmailRuleLogWriter.getInstance().writeEmailRuleTransactionLog(emailRuleLogIndex, userMobileNo, null, "-1",
                            EmailRuleStatusCodeInterface.MESSAGE_USER_MOBILE_NO_NOTFOUND);
                    _log.debug("User mobile number not available");
                }
            }
        }
        return arrlist;
    }


    /**
     * Executes the user query and returns the results as a list of string arrays. Each
     * string array in the list represents a row of the query result.
     *
     * @param userQuery The query string to be executed.
     * @return A list of string arrays, where each array contains the data of a single
     *         row.
     *
     * @AIGeneratedComment.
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
                        String[] userItem = {null, null, null};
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
     * Checks the occurrence of specific events and updates the email rule log
     * accordingly. This method determines if the event is to be processed based on the
     * event name and type.
     *
     * @param eventName The name of the event to check.
     * @param emailRuleLogIndex The index of the email rule log entry to update.
     * @param eventType The type of event to check for.
     * @return The status code indicating the result of the event check.
     *
     * @AIGeneratedComment.
     */
    private int checkEvents(String eventName, long emailRuleLogIndex, String eventType)
    {
        try
        {
            if (StringUtils.isBlank(eventName))
            {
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
     * Handles the processing of exceptions that occur during event handling. This method
     * logs the exception details and updates the email rule log based on the event type
     * and log index.
     *
     * @param e The exception that occurred.
     * @param eventType The type of event during which the exception occurred.
     * @param emailRuleLogIndex The index of the email rule log entry to update.
     *
     * @AIGeneratedComment.
     */
    private void processException(Exception e, String eventType, long emailRuleLogIndex)
    {
        _log.debug(e.getMessage());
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
