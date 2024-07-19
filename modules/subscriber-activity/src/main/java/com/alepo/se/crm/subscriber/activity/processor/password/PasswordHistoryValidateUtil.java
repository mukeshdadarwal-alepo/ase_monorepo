package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.PasswordHistory;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PasswordHistoryLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;


/**
 * The PasswordHistoryValidateUtil class provides utility methods for validating password
 * changes against various constraints. It includes methods for regex pattern checking,
 * password history validation, and other password-related validations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PasswordHistoryValidateUtil
{

    protected final static Log log_ = LogFactoryUtil.getLog(PasswordHistoryValidateUtil.class);


    /**
     * Validates the updated password based on various criteria such as password strength,
     * history, and regex patterns. It orchestrates the validation process by calling
     * other utility methods and updates the response with the results.
     *
     * @param ctx The delegate context containing information required for validation.
     * @param response The response object to record any validation errors or success.
     *
     * @AIGeneratedComment.
     */
    public static void validateUpdatePassword(DelegateContext ctx, DelegateResponse response)
    {
        int allowedPasswordSize = 0;
        String regex = null;
        String password = ctx.getStringValue("password");
        String opCode = ctx.getOperationCode();
        try
        {
            List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
            if (!CollectionUtils.isEmpty(customerPasswordPolicyList))
            {
                CustomerPasswordPolicy customerPasswordPolicy = customerPasswordPolicyList.get(0);
                allowedPasswordSize = customerPasswordPolicy.getUniquePasswordCount();
                regex = customerPasswordPolicy.getPattern();
            }
        }
        catch (SystemException e)
        {
            log_.error("Error while fetching password policy", e);
        }
        Long subscriberIndex = 0l;
        if (ContextHelperUtil.getOpereationCode().equalsIgnoreCase("resetPassword"))
        {
            subscriberIndex = Long.parseLong(ctx.getStringValue("subscriberIndex"));
        }
        else
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            subscriberIndex = subscriber.getSubscriberIndex();
        }
        deleteExtraPasswordHistories(subscriberIndex, allowedPasswordSize);
        PasswordHistory passwordHistory = createPasswordHistory(subscriberIndex, password);
        boolean validate = "0".equals(ctx.getStringValue("forcePassword"));
        if (validate)
        {
            validatePasswordHistory(subscriberIndex, password, passwordHistory, allowedPasswordSize, response, opCode);
            validatePasswordRegex(password, regex, response, opCode);
        }
        addPasswordHistory(subscriberIndex, response, allowedPasswordSize, passwordHistory);
    }


    /**
     * Deletes extra password histories for a subscriber, keeping the number of password
     * histories within the allowed size. This method is called when the password history
     * exceeds the allowed size to maintain the correct history size.
     *
     * @param subscriberIndex The index of the subscriber whose extra password histories
     *            need to be deleted.
     * @param allowedPasswordSize The maximum number of password histories to retain.
     *
     * @AIGeneratedComment.
     */
    private static void deleteExtraPasswordHistories(Long subscriberIndex, int allowedPasswordSize)
    {
        try
        {
            List<PasswordHistory> userPasswordHistoryList = PasswordHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                    .sorted(Comparator.comparing(PasswordHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
            if (userPasswordHistoryList.size() > allowedPasswordSize)
            {
                log_.info("Entires in password history table " + userPasswordHistoryList.size() + " is greater than allowed size"
                        + allowedPasswordSize + ", deleting extra entries");
                int diff = userPasswordHistoryList.size() - allowedPasswordSize;
                while (diff != 0)
                {
                    Long pk = userPasswordHistoryList.get(userPasswordHistoryList.size() - diff).getPrimaryKey();
                    PasswordHistoryLocalServiceUtil.deletePasswordHistory(pk);
                    log_.info("Deleted entry with key:" + pk);
                    diff--;
                }
            }
        }
        catch (Exception e)
        {
            log_.error("Error while deleteing the password history", e);
        }
    }


    /**
     * Creates a new password history object for a subscriber with the given password as
     * the most recent entry.
     *
     * @param subscriberIndex The index of the subscriber for whom to create the password
     *            history.
     * @param password The password to add to the new history.
     * @return A new PasswordHistory object containing the given password.
     *
     * @AIGeneratedComment.
     */
    private static PasswordHistory createPasswordHistory(Long subscriberIndex, String password)
    {
        PasswordHistory passwordHistory = PasswordHistoryLocalServiceUtil.createPasswordHistory(0L);
        String encryptedPassword = passwordHistory.enryptPassword(password);
        passwordHistory.setSubscriberIndex(subscriberIndex);
        passwordHistory.setPassword(encryptedPassword);
        passwordHistory.setUpdatedTimeStamp(new Date());
        return passwordHistory;
    }


    /**
     * Adds the current password to the password history and ensures the size of the
     * history does not exceed the allowed size. If the history exceeds the allowed size,
     * the oldest passwords are removed.
     *
     * @param subscriberIndex The index of the subscriber for whom the password history is
     *            to be updated.
     * @param response The response object to record the operation's success or failure.
     * @param allowedPasswordSize The maximum number of passwords allowed in the history.
     * @param passwordHistory The current password history object to update.
     * @return The updated password history object.
     *
     * @AIGeneratedComment.
     */
    private static PasswordHistory addPasswordHistory(Long subscriberIndex, DelegateResponse response, int allowedPasswordSize,
            PasswordHistory passwordHistory)
    {
        List<PasswordHistory> userPasswordHistoryList = PasswordHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                .sorted(Comparator.comparing(PasswordHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
        try
        {
            if (userPasswordHistoryList.size() < allowedPasswordSize)
            {
                return PasswordHistoryLocalServiceUtil.addPasswordHistory(passwordHistory);
            }
            else
            {
                Long pk = userPasswordHistoryList.get(userPasswordHistoryList.size() - 1).getPrimaryKey();
                PasswordHistoryLocalServiceUtil.deletePasswordHistory(pk);
                return PasswordHistoryLocalServiceUtil.addPasswordHistory(passwordHistory);
            }
        }
        catch (Exception e)
        {
            log_.error("Error while updating the Password", e);
            return null;
        }
    }


    /**
     * Validates if the given password has been used previously by checking the password
     * history. It ensures that the new password is not one of the previously used
     * passwords up to the allowed password size.
     *
     * @param subscriberIndex The index of the subscriber whose password history is to be
     *            validated.
     * @param password The new password to check against the history.
     * @param passwordHistory The password history object containing past used passwords.
     * @param allowedPasswordSize The number of past passwords to check against.
     * @param response The response object to record any validation errors.
     * @param operationCode The operation code for logging purposes.
     *
     * @AIGeneratedComment.
     */
    private static void validatePasswordHistory(Long subscriberIndex, String password, PasswordHistory passwordHistory, int allowedPasswordSize,
            DelegateResponse response, String operationCode)
    {
        List<PasswordHistory> userPasswordHistoryList = PasswordHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                .sorted(Comparator.comparing(PasswordHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
        List<String> passwordList = userPasswordHistoryList.stream().map(PasswordHistory::getPassword).map(el -> passwordHistory.decryptPassword(el))
                .collect(Collectors.toList());
        if (passwordList.contains(password))
        {
            log_.error("Reusing the same password");
            response.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_INVALID_UPDATE_PASSWORD, Integer.toString(allowedPasswordSize));
        }
    }


    /**
     * Validates the password against a given regular expression (regex). This method
     * checks if the password matches the regex pattern provided and updates the response
     * accordingly.
     *
     * @param password The password to validate.
     * @param regex The regular expression pattern the password must match.
     * @param response The response object to record any validation errors.
     * @param operationCode The operation code for logging purposes.
     *
     * @AIGeneratedComment.
     */
    private static void validatePasswordRegex(String password, String regex, DelegateResponse response, String operationCode)
    {
        log_.info("Password : " + password);
        log_.info("Regex : " + regex);
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        log_.info("Is Password Valid :" + matcher.matches());
        if (!matcher.matches())
        {
            response.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_INVALID_PASSWORD, password);
        }
    }
}
