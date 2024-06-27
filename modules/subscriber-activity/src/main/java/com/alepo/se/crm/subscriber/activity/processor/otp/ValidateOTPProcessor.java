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


/**
 * The ValidateOTPProcessor class handles the OTP (One-Time Password) validation process.
 *
 * This class extends RequestProcessorAbstract and is responsible for processing OTP
 * validation requests, including authentication, logging of attempts, and clearing logs
 * after successful validations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateOTPProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(ValidateOTPProcessor.class);


    /**
     * Constructs a new ValidateOTPProcessor instance. This constructor may throw an
     * exception if initialization of the processor fails.
     *
     * @throws Exception If there is an error during the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateOTPProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the OTP validation request. This is the entry point for the OTP
     * validation logic which may involve several steps including validating the OTP,
     * logging attempts, and clearing logs upon successful validation.
     *
     * @param ctx The context associated with the current delegate request.
     * @return DelegateResponse indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateOTP(ctx);
    }


    /**
     * Validates the OTP provided in the delegate context. Returns a response indicating
     * the success or failure of the validation.
     *
     * @param ctx The context associated with the current delegate request containing the
     *            OTP to validate.
     * @return DelegateResponse indicating the result of the OTP validation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Logs invalid OTP attempts to the system. Modifies the response to include details
     * about the invalid attempt.
     *
     * @param ctx The context associated with the current delegate request.
     * @param response The response object that will be updated with invalid attempt
     *            information.
     * @return Updated DelegateResponse after logging the invalid attempts.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Authenticates the OTP received in the delegate context against the decrypted OTP.
     * If authentication is successful, an appropriate DelegateResponse is returned.
     *
     * @param ctx The context associated with the current delegate request.
     * @param decryptedOTP The decrypted OTP to be validated against the context's OTP.
     * @return DelegateResponse indicating the result of the OTP authentication process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Clears the OTP log entries for the current context. This method is typically called
     * after successful OTP validation to remove the log entries associated with the OTP.
     *
     * @param ctx The context associated with the current delegate request.
     *
     * @AIGeneratedComment.
     */
    private void clearOTPLog(DelegateContext ctx)
    {
        if (!ctx.containsKey("InvalidAttemptUpdated"))
        {
            String emailOrMobile = ctx.getStringValue("emailOrMobile");;
            SubscriberOTPLogLocalServiceUtil.deleteSubscriberOTPLogByEmailOrMobile(emailOrMobile);
        }
    }
}
