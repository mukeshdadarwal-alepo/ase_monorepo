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
 * Handles the logging of email rule transactions.
 *
 * The EmailRuleLogWriter class is responsible for creating and managing log entries
 * related to email rule processing. It provides methods to log transactions and outcomes
 * of email rule evaluations, including successes and failures.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class EmailRuleLogWriter
{

    private static Log _log = LogFactoryUtil.getLog(EmailRuleLogWriter.class);
    /**
     * The singleton instance of EmailRuleLogWriter. This static variable holds the single
     * instance of EmailRuleLogWriter that is shared across the application.
     *
     * @AIGeneratedComment.
     */
    private static EmailRuleLogWriter instance = new EmailRuleLogWriter();
    private final Calendar cal = Calendar.getInstance();


    /**
     * Provides access to the singleton instance of EmailRuleLogWriter. This method
     * ensures that only one instance of the EmailRuleLogWriter is used throughout the
     * application.
     *
     * @return The singleton instance of EmailRuleLogWriter.
     *
     * @AIGeneratedComment.
     */
    public static EmailRuleLogWriter getInstance()
    {
        return instance;
    }


    /**
     * Creates a log entry for an email rule and returns the log index. This method is
     * used to initiate a log entry when an email rule is triggered.
     *
     * @param ruletName The name of the email rule.
     * @return The index of the created log entry.
     *
     * @AIGeneratedComment.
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
     * Records a transaction log for an email rule operation. This method logs the outcome
     * of sending an email and/or SMS based on an email rule, including any failure
     * reasons.
     *
     * @param emailRuleLogIndex The index of the email rule log entry.
     * @param userIndex The index of the user associated with the email rule.
     * @param emailSend The status of the email send operation.
     * @param smsSend The status of the SMS send operation.
     * @param failureReason The reason for any failure that occurred during the operation.
     *
     * @AIGeneratedComment.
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
