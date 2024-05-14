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


public class PasswordHistoryValidateUtil
{

    protected final static Log log_ = LogFactoryUtil.getLog(PasswordHistoryValidateUtil.class);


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


    private static PasswordHistory createPasswordHistory(Long subscriberIndex, String password)
    {
        PasswordHistory passwordHistory = PasswordHistoryLocalServiceUtil.createPasswordHistory(0L);
        String encryptedPassword = passwordHistory.enryptPassword(password);
        passwordHistory.setSubscriberIndex(subscriberIndex);
        passwordHistory.setPassword(encryptedPassword);
        passwordHistory.setUpdatedTimeStamp(new Date());
        return passwordHistory;
    }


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
