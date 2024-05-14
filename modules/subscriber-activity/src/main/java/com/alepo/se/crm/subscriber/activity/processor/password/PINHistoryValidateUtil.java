package com.alepo.se.crm.subscriber.activity.processor.password;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.PinHistory;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.CustomerPasswordPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.PinHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;


public class PINHistoryValidateUtil
{

    protected final static Log log = LogFactoryUtil.getLog(PINHistoryValidateUtil.class);


    public static boolean validateUpdatePIN(DelegateContext ctx, DelegateResponse response)
    {
        int uniquePinCount = 0;
        try
        {
            List<CustomerPasswordPolicy> customerPasswordPolicyList = CustomerPasswordPolicyLocalServiceUtil.getCustomerPasswordPolicies(0, 1);
            if (!CollectionUtils.isEmpty(customerPasswordPolicyList))
            {
                CustomerPasswordPolicy customerPasswordPolicy = customerPasswordPolicyList.get(0);
                uniquePinCount = customerPasswordPolicy.getUniquePasswordCount();
            }
        }
        catch (SystemException e)
        {
            log.error("Error while fetching password/pin policy", e);
        }
        Subscriber subscriber = getSubscriber(ctx);
        Long subscriberIndex = subscriber.getSubscriberIndex();
        deleteExtraPINHistories(subscriberIndex, uniquePinCount);
        PinHistory pinHistory = createPinHistory(subscriberIndex, ctx.getStringValue("PIN"));
        boolean result = validatePinHistory(subscriberIndex, ctx.getStringValue("PIN"), pinHistory, uniquePinCount, response, ctx.getOperationCode());
        addPinHistory(subscriberIndex, pinHistory, uniquePinCount, response);
        return result;
    }


    private static void deleteExtraPINHistories(Long subscriberIndex, int allowedPINSize)
    {
        try
        {
            List<PinHistory> userPinHistoryList = PinHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                    .sorted(Comparator.comparing(PinHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
            if (userPinHistoryList.size() > allowedPINSize)
            {
                log.info("Entires in PIN history table " + userPinHistoryList.size() + " is greater than allowed size" + allowedPINSize
                        + ", deleting extra entries");
                int diff = userPinHistoryList.size() - allowedPINSize;
                while (diff != 0)
                {
                    Long pk = userPinHistoryList.get(userPinHistoryList.size() - diff).getPrimaryKey();
                    PinHistoryLocalServiceUtil.deletePinHistory(pk);
                    log.info("Deleted entry with key:" + pk);
                    diff--;
                }
            }
        }
        catch (Exception e)
        {
            log.error("Error while deleteing the PIN history", e);
        }
    }


    private static PinHistory createPinHistory(Long subscriberIndex, String pin)
    {
        new PinHistoryLocalServiceUtil();
        PinHistory pinHistory = PinHistoryLocalServiceUtil.createPinHistory(0L);
        String encryptedPin = encryptPIN(pin);
        pinHistory.setSubscriberIndex(subscriberIndex);
        pinHistory.setPin(encryptedPin);
        pinHistory.setUpdatedTimeStamp(new Date());
        return pinHistory;
    }


    private static boolean validatePinHistory(Long subscriberIndex, String pin, PinHistory pinHistory, int uniquePinCount, DelegateResponse response,
            String opCode)
    {
        boolean isValid = true;
        List<PinHistory> userPinHistoryList = PinHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                .sorted(Comparator.comparing(PinHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
        List<String> pinList = userPinHistoryList.stream().map(PinHistory::getPin).collect(Collectors.toList());
        log.info("PIN:" + pin);
        if (pinList.contains(encryptPIN(pin)))
        {
            log.error("Reusing the same pin");
            response.setStatusKey(opCode, SubscriberActivityErrorKeys.KEY_INVALID_UPDATE_PIN, Integer.toString(uniquePinCount));
            isValid = false;
        }
        return isValid;
    }


    private static PinHistory addPinHistory(Long subscriberIndex, PinHistory pinHistory, int allowedPinSize, DelegateResponse response)
    {
        List<PinHistory> userPinHistoryList = PinHistoryLocalServiceUtil.findBySubscriberIndex(subscriberIndex).stream()
                .sorted(Comparator.comparing(PinHistory::getUpdatedTimeStamp).reversed()).collect(Collectors.toList());
        try
        {
            if (userPinHistoryList.size() < allowedPinSize)
            {
                return PinHistoryLocalServiceUtil.addPinHistory(pinHistory);
            }
            else
            {
                Long pk = userPinHistoryList.get(userPinHistoryList.size() - 1).getPrimaryKey();
                PinHistoryLocalServiceUtil.deletePinHistory(pk);
                return PinHistoryLocalServiceUtil.addPinHistory(pinHistory);
            }
        }
        catch (Exception e)
        {
            log.error("Error while updating the Pin", e);
            return null;
        }
    }


    private static Subscriber getSubscriber(DelegateContext ctx)
    {
        Subscriber subscriber = null;
        try
        {
            if (ctx.containsKey("subscriberId"))
            {
                String subscriberId = ctx.getStringValue("subscriberId");
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            }
            else
            {
                String deviceToken = ctx.getStringValue("deviceToken");
                subscriber = SubscriberLocalServiceUtil.getSubscriberAssociatedWithToken(deviceToken);
            }
        }
        catch (NoSuchSubscriberException | SystemException e)
        {
            log.info("Unable fetch Subscriber Details for given subscriberId");
            log.error("Error occurred: " + e.getMessage());
        }
        return subscriber;
    }


    private static String encryptPIN(String pin)
    {
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(PINHistoryValidateUtil.class.getName());
        try
        {
            return algo.encrypt(pin);
        }
        catch (Exception e)
        {
            log.error("Error occurred: " + e.getMessage());
        }
        return null;
    }
}
