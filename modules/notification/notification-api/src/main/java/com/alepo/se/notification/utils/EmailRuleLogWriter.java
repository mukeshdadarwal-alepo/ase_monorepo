/*
 * Alepo Copyright
 */
package com.alepo.se.notification.utils;

import com.alepo.se.notification.model.EmailRuleLog;
import com.alepo.se.notification.model.EmailRuleTransactionLog;
import com.alepo.se.notification.service.EmailRuleLogLocalServiceUtil;
import com.alepo.se.notification.service.EmailRuleTransactionLogLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Calendar;


/**
 * The class EmailRuleLogWriter is used for writing the email rule logs.
 * 
 */
public class EmailRuleLogWriter
{

    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(EmailRuleLogWriter.class);
    /** The instance. */
    private static EmailRuleLogWriter instance = new EmailRuleLogWriter();
    /** The cal. */
    private final Calendar cal = Calendar.getInstance();


    /**
     * Returns the single instance of email rule log writer.
     *
     * @return single instance of EmailRuleLogWriter
     */
    public static EmailRuleLogWriter getInstance()
    {
        return instance;
    }


    /**
     * Writes the email rule log.
     *
     * @param ruletName the rulet name
     * @return the long
     */
    public long writeEmailRuleLog(String ruletName)
    {
        long logIndex = 0L;
        try
        {
            EmailRuleLog emailLog = null;
            emailLog = EmailRuleLogLocalServiceUtil.createEmailRuleLog(CounterLocalServiceUtil.increment(EmailRuleLog.class.getName()));
            emailLog.setRuleName(ruletName);
            emailLog.setExecutionTime(cal.getTime());
            EmailRuleLog emailLogNew = EmailRuleLogLocalServiceUtil.addEmailRuleLog(emailLog);
            _log.info("New EmailRuleLog index : " + emailLogNew.getEmailRuleLogIndex());
            logIndex = emailLogNew.getEmailRuleLogIndex();
        }
        catch (SystemException e)
        {
            _log.debug("Not able to log email rule for rule name : " + ruletName);
            _log.debug(e.getMessage());
        }
        return logIndex;
    }


    /**
     * Writes the email rule transaction log.
     *
     * @param emailRuleLogIndex the email rule log index
     * @param userIndex the user index
     * @param emailSend the email send
     * @param smsSend the sms send
     * @param failureReason the failure reason
     */
    public void writeEmailRuleTransactionLog(long emailRuleLogIndex, String userIndex, String emailSend, String smsSend, String failureReason)
    {
        try
        {
            EmailRuleTransactionLog emailTranLog = EmailRuleTransactionLogLocalServiceUtil
                    .createEmailRuleTransactionLog(CounterLocalServiceUtil.increment(EmailRuleTransactionLog.class.getName()));
            emailTranLog.setEmailRuleLogIndex(emailRuleLogIndex);
            emailTranLog.setUserIndex(userIndex);
            emailTranLog.setEmailEvent(emailSend);
            emailTranLog.setSmsEvent(smsSend);
            emailTranLog.setFailureReason(failureReason);
            EmailRuleTransactionLogLocalServiceUtil.addEmailRuleTransactionLog(emailTranLog);
        }
        catch (SystemException e)
        {
            _log.debug("Not able to log transaction for email rule index : " + emailRuleLogIndex + "  and user index is : " + userIndex);
            _log.debug(e.getMessage());
        }
    }
}
