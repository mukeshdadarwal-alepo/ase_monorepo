package com.alepo.se.crm.subscriber.activity.processor.otp;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDateTime;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The GenerateOTPProcessor class handles the generation of one-time passwords for users.
 *
 * This class extends RequestProcessorAbstract and provides functionality specific to OTP
 * generation, such as request validation, OTP creation, and response handling. It
 * encapsulates the business logic related to OTP processing within the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateOTPProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(GenerateOTPProcessor.class);


    /**
     * Constructor for GenerateOTPProcessor. Initializes the processor for generating
     * OTPs. It may perform necessary setup operations and throw an Exception if the
     * initialization fails.
     *
     * @throws Exception If initialization of the processor encounters an issue.
     *
     * @AIGeneratedComment.
     */
    public GenerateOTPProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming OTP request. This method acts as a controller that
     * orchestrates the flow of validating the request and generating an OTP. It handles
     * the execution of various steps and returns the final response.
     *
     * @param ctx The DelegateContext containing the request to be processed.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return validateRequestAndGenerateOTP(ctx);
    }


    /**
     * Validates the request and generates an OTP if the request is valid. This method
     * first ensures that the incoming request meets the expected format and criteria,
     * then proceeds to generate an OTP using the generateOTP method.
     *
     * @param ctx The DelegateContext containing the request to validate and process.
     * @return A DelegateResponse object containing the outcome of the validation and OTP
     *         generation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateRequestAndGenerateOTP(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        try
        {
            extractSubscriberDetails(ctx);
            response.setValue("token", generateOTP(ctx));
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Generates a one-time password (OTP) for the user identified in the DelegateContext.
     * The method encapsulates the logic for OTP creation and ensures it meets the
     * required criteria.
     *
     * @param ctx The DelegateContext with the necessary details to generate an OTP.
     * @return A string representing the generated OTP.
     *
     * @AIGeneratedComment.
     */
    public String generateOTP(DelegateContext ctx)
    {
        String MaxNumber = "999999999";
        int otpLength;
        logger_.info("inside generate OTP");
        String token = "";
        try
        {
            LocalDateTime localDateTime = LocalDateTime.now();
            if (!ctx.containsKey("OTPLength") && !NumberUtils.isDigits(ctx.getStringValue("OTPLength")))
            {
                otpLength = NumberUtils.toInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "OTPLength"));
            }
            else
            {
                otpLength = NumberUtils.toInt(ctx.getStringValue("OTPLength"));
            }
            int otpExpiry = NumberUtils.toInt(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "OTPExpiry"));
            int min = Integer.parseInt(MaxNumber.substring(0, otpLength - 1));
            int max = Integer.parseInt(MaxNumber.substring(0, otpLength));
            int otp = CommonUtils.getRandomNumberInRange(min, max);
            EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
            ctx.setValue("otp", otp);
            ctx.setValue("otpExpiryTime", CommonUtils.convertTimeFormate(otpExpiry));
            ctx.setValue("eventDate", localDateTime);
            localDateTime = localDateTime.plusSeconds(otpExpiry);
            logger_.info("adding OTP expiry time" + ctx.getStringValue("otpExpiryTime"));
            token = algo.encrypt(String.valueOf(otp) + StringPool.SPACE + localDateTime + StringPool.SPACE + ctx.getStringValue("emailOrMobile")
                    + StringPool.SPACE + ctx.getStringValue("otpRecipientIndex"));
        }
        catch (Exception e)
        {
            logger_.info("unable to encrypt OTP token");
        }
        return token;
    }


    /**
     * Extracts the email or mobile number from the provided DelegateContext. The method
     * checks the context for user contact information and parses it. Throws an
     * AlepoCustomException if the extraction process fails.
     *
     * @param ctx The DelegateContext containing user information.
     * @throws AlepoCustomException If an error occurs during the extraction process.
     *
     * @AIGeneratedComment.
     */
    private void extractSubscriberDetails(DelegateContext ctx) throws AlepoCustomException
    {
        String emailOrMobile = StringPool.BLANK;
        long subscriberIndex = 0;
        if (ctx.containsKey(SubscriberDetail.class.getName()))
        {
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            ctx.setValue("email", subscriberDetail.getEmail());
            ctx.setValue("mobile", subscriberDetail.getMobile());
            if (StringUtils.isNotEmpty(subscriberDetail.getEmail()))
            {
                emailOrMobile = subscriberDetail.getEmail();
            }
            else if (StringUtils.isNotEmpty(subscriberDetail.getMobile()))
            {
                emailOrMobile = subscriberDetail.getMobile();
            }
            subscriberIndex = subscriberDetail.getUserIndex();
        }
        else
        {
            if (ctx.containsKey("email"))
            {
                emailOrMobile = ctx.getStringValue("email");
            }
            else if (ctx.containsKey("mobile"))
            {
                emailOrMobile = ctx.getStringValue("mobile");
            }
            if (ctx.containsKey("subscriberIndex"))
            {
                subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
            }
        }
        if (StringUtils.isEmpty(emailOrMobile))
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_CONTACT_INFO_MISSING);
        }
        ctx.setValue("emailOrMobile", emailOrMobile);
        ctx.setValue("otpRecipientIndex", subscriberIndex);
    }
}
