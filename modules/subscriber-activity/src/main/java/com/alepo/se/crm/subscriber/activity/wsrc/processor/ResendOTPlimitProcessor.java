package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import org.apache.commons.lang.math.NumberUtils;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.SubscriberOTPLog;
import com.alepo.product.ase.service.SubscriberOTPLogLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


public class ResendOTPlimitProcessor extends RequestProcessor
{

    static Log logger = LogFactoryUtil.getLog(ResendOTPlimitProcessor.class);

    public ResendOTPlimitProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return resendOTPCount(ctx);
    }


    public DelegateResponse resendOTPCount(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            String emailOrMobile = ctx.getStringValue("emailOrMobile");
            LocalDateTime localDateTime = (LocalDateTime) ctx.getValue("eventDate");
            Date eventDate = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
            SubscriberOTPLog subscriberOTPLog = SubscriberOTPLogLocalServiceUtil.getSubscriberOTPLogByEmailOrMobile(emailOrMobile);
            if (subscriberOTPLog == null)
            {
                long counter = CounterLocalServiceUtil.increment(SubscriberOTPLog.class.getName());
                subscriberOTPLog = SubscriberOTPLogLocalServiceUtil.createSubscriberOTPLog(counter);
                subscriberOTPLog.setEmailOrMobile(emailOrMobile);
                subscriberOTPLog.setSubscriberIndex(GetterUtil.getLong(ctx.getStringValue("subscriberIndex"), 0));
                subscriberOTPLog.setResendAttempts(1);
                subscriberOTPLog.setEventDate(eventDate);
                SubscriberOTPLogLocalServiceUtil.addSubscriberOTPLog(subscriberOTPLog);
            }
            else
            {
                LocalDateTime eventDateTime = LocalDateTime.ofInstant(subscriberOTPLog.getEventDate().toInstant(), ZoneId.systemDefault());
                int maxResendRetryAttempts = GetterUtil
                        .getInteger(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "MaxResendRetryAttempts"), 3);
                int maxInvalidRetryAttempts = GetterUtil
                        .getInteger(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "MaxInvalidRetryAttempts"), 3);
                int resendOrInvalidRetryTimeout = GetterUtil.getInteger(
                        SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "ResendOrInvalidRetryTimeout"), 300);
                // Checking if resend limit reached and increment on re-send
                if (subscriberOTPLog.getResendAttempts() >= maxResendRetryAttempts)
                {
                    if (eventDateTime.plusSeconds(resendOrInvalidRetryTimeout).isAfter(LocalDateTime.now()))
                    {
                        delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_REACHED_OTP_RESEND_LIMIT,
                                String.valueOf(resendOrInvalidRetryTimeout / 60));
                    }
                    else
                    {
                        subscriberOTPLog.setEventDate(eventDate);
                        subscriberOTPLog.setResendAttempts(1);
                    }
                }
                else
                {
                    subscriberOTPLog.setResendAttempts(subscriberOTPLog.getResendAttempts() + 1);
                }
                // Checking if invalid limit reached and increment on re-send
                if (subscriberOTPLog.getInvalidAttempts() >= maxInvalidRetryAttempts
                        && eventDateTime.plusSeconds(resendOrInvalidRetryTimeout).isAfter(LocalDateTime.now()))
                {
                    delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_REACHED_OTP_INVALID_LIMIT,
                            String.valueOf(resendOrInvalidRetryTimeout / 60));
                }
                // Making invalid attempts
                subscriberOTPLog.setInvalidAttempts(0);
                SubscriberOTPLogLocalServiceUtil.updateSubscriberOTPLog(subscriberOTPLog);
            }
        }
        catch (SystemException e)
        {
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        return delegateResponse;
    }
}
