package com.alepo.se.crm.subscriber.activity.wsrc.processor;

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


/**
 * The ResendOTPlimitProcessor class extends RequestProcessorAbstract to provide specific
 * implementation for processing resend OTP limit requests.
 *
 * This class is responsible for managing the OTP resend functionality, ensuring users do
 * not exceed the allowed number of OTP resends.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ResendOTPlimitProcessor extends RequestProcessorAbstract
{

    static Log logger = LogFactoryUtil.getLog(ResendOTPlimitProcessor.class);


    /**
     * Constructor for ResendOTPlimitProcessor. Initializes the processor with necessary
     * configurations. It may throw an exception if the initialization fails due to
     * configuration issues or other reasons.
     *
     * @throws Exception if there is a failure during initialization.
     *
     * @AIGeneratedComment.
     */
    public ResendOTPlimitProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request related to OTP management. It acts as an entry point
     * for handling OTP resend limits and may invoke other methods as necessary to
     * complete the request processing.
     *
     * @param ctx The delegate context containing request data and state.
     * @return A DelegateResponse indicating the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return resendOTPCount(ctx);
    }


    /**
     * Handles the OTP (One Time Password) resend count request. It retrieves the user's
     * current OTP resend count from the provided context, increments it, and updates the
     * context with the new count.
     *
     * @param ctx The delegate context containing the user's OTP resend count.
     * @return A DelegateResponse with the updated OTP resend count.
     *
     * @AIGeneratedComment.
     */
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
