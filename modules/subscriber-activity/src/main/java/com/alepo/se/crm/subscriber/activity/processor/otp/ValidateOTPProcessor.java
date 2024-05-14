package com.alepo.se.crm.subscriber.activity.processor.otp;

import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberOTPLog;
import com.alepo.se.crm.subscriber.service.SubscriberOTPLogLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.StringTokenizer;


@Component(service = RequestProcessorAbstract.class)
public class ValidateOTPProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(ValidateOTPProcessor.class);


    /**
     * Instantiates a GenerateAndValidateOTP processor.
     * 
     * @throws Exception the exception
     */
    public ValidateOTPProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateOTP(ctx);
    }


    private DelegateResponse validateOTP(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        String decryptedOTP;
        try
        {
            decryptedOTP = algo.decrypt(ctx.getStringValue("token"));
            response = authenticateOTP(ctx, decryptedOTP);
            if (response.getStatusKey().equalsIgnoreCase(BasicErrorCodes.KEY_INVALID_OTP))
            {
                response = logInvalidAttempts(ctx, response);
            }
            if (response.getStatusCode() == 0)
            {
                clearOTPLog(ctx);
            }
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_VALIDATE_OTP, e.getMessage());
            logger_.error("Error occurred in validating OTP: " + e.getMessage());
        }
        return response;
    }


    private DelegateResponse logInvalidAttempts(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            String emailOrMobile = ctx.getStringValue("emailOrMobile");
            LocalDateTime localDateTime = (LocalDateTime) ctx.getValue("eventDate");
            Date eventDate = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
            int maxInvalidRetryAttempts = GetterUtil
                    .getInteger(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "MaxInvalidRetryAttempts"), 3);
            int resendOrInvalidRetryTimeout = GetterUtil.getInteger(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "ResendOrInvalidRetryTimeout"), 300);
            SubscriberOTPLog subscriberOTPLog = SubscriberOTPLogLocalServiceUtil.getSubscriberOTPLogByEmailOrMobile(emailOrMobile);
            if (subscriberOTPLog == null)
            {
                long counter = CounterLocalServiceUtil.increment(SubscriberOTPLog.class.getName());
                subscriberOTPLog = SubscriberOTPLogLocalServiceUtil.createSubscriberOTPLog(counter);
                subscriberOTPLog.setEmailOrMobile(emailOrMobile);
                subscriberOTPLog.setSubscriberIndex(GetterUtil.getLong(ctx.getStringValue("subscriberIndex"), 0));
                subscriberOTPLog.setInvalidAttempts(1);
                subscriberOTPLog.setEventDate(eventDate);
                SubscriberOTPLogLocalServiceUtil.addSubscriberOTPLog(subscriberOTPLog);
            }
            else
            {
                LocalDateTime eventDateTime = LocalDateTime.ofInstant(subscriberOTPLog.getEventDate().toInstant(), ZoneId.systemDefault());
                if (subscriberOTPLog.getInvalidAttempts() >= maxInvalidRetryAttempts)
                {
                    if (eventDateTime.plusMinutes(resendOrInvalidRetryTimeout).isAfter(LocalDateTime.now()))
                    {
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_REACHED_OTP_INVALID_LIMIT,
                                String.valueOf(resendOrInvalidRetryTimeout / 60));
                        return response;
                    }
                    else
                    {
                        subscriberOTPLog.setEventDate(eventDate);
                        subscriberOTPLog.setInvalidAttempts(1);
                    }
                }
                else
                {
                    subscriberOTPLog.setInvalidAttempts(subscriberOTPLog.getInvalidAttempts() + 1);
                }
                SubscriberOTPLogLocalServiceUtil.updateSubscriberOTPLog(subscriberOTPLog);
            }
            ctx.setValue("InvalidAttemptUpdated", true);
            ctx.setValue("originalResponseKey", response.getStatusKey());
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_UPDATED_SUCCESSFULLY);
        }
        catch (SystemException e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        return response;
    }


    private DelegateResponse authenticateOTP(DelegateContext ctx, String decryptedOTP)
    {
        DelegateResponse response = new DelegateResponse();
        LocalDateTime localDateTime = LocalDateTime.now();
        try
        {
            StringTokenizer tokenArray = new StringTokenizer(decryptedOTP);
            if (tokenArray.countTokens() == 3)
            {
                String originalOTP = tokenArray.nextToken();
                String timeStamp = tokenArray.nextToken();
                String emailOrMobile = tokenArray.nextToken();
                ctx.setValue("emailOrMobile", emailOrMobile);
                LocalDateTime eventDate = LocalDateTime.parse(timeStamp);
                ctx.setValue("eventDate", localDateTime);
                boolean isExpired = localDateTime.isBefore(eventDate);
                if (!isExpired)
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_OTP_EXPIRED);
                }
                else if (!originalOTP.equalsIgnoreCase(ctx.getStringValue("otp")))
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_OTP);
                }
                else
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                }
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_AUTHENTICATION_FAILURE);
            }
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_VALIDATE_OTP, e.getMessage());
            logger_.error("Error occurred in authenticating OTP: " + e.getMessage());
        }
        return response;
    }


    private void clearOTPLog(DelegateContext ctx)
    {
        if (!ctx.containsKey("InvalidAttemptUpdated"))
        {
            String emailOrMobile = ctx.getStringValue("emailOrMobile");;
            SubscriberOTPLogLocalServiceUtil.deleteSubscriberOTPLogByEmailOrMobile(emailOrMobile);
        }
    }
}
