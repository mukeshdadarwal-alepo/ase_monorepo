package com.alepo.se.crm.subscriber.activity.processor.otp;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.OTPAuthenticationHelper;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.time.LocalDateTime;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;


@Deprecated
/**
 * The GenerateAndValidateOTP class extends the RequestProcessorAbstract to provide OTP
 * generation and validation.
 *
 * This class is responsible for the lifecycle of OTP-related requests, including their
 * creation, validation, and any necessary communication with other system components.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAndValidateOTP extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(GenerateAndValidateOTP.class);


    /**
     * Default constructor for GenerateAndValidateOTP. It initializes the instance with
     * default settings for OTP generation and validation.
     * 
     * @throws Exception if there is a general error during the instantiation process.
     *
     * @AIGeneratedComment.
     */
    public GenerateAndValidateOTP() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructs a new GenerateAndValidateOTP instance with a specific configuration
     * parameter. This constructor allows for custom configuration of the OTP generation
     * and validation process.
     *
     * @param configurationParam A configuration parameter used to customize the process.
     * @throws AlepoCustomException if there is an error in setting up the configuration.
     *
     * @AIGeneratedComment.
     */
    public GenerateAndValidateOTP(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request encapsulated within the DelegateContext. This is the
     * main entry point for handling OTP generation and validation requests.
     *
     * @param ctx The context containing the request data.
     * @return A DelegateResponse indicating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        String cmd = getConfigurationParamName();
        if (cmd.equals("GenerateOTP"))
        {
            return validateRequestAndGenerateOTP(ctx);
        }
        else if (cmd.equals("ValidateOTP"))
        {
            return validateOTP(ctx);
        }
        return response;
    }


    /**
     * Validates the incoming request and generates an OTP if the request is valid. This
     * method first checks the request integrity and then proceeds to OTP generation.
     *
     * @param ctx The context containing the request to validate and generate an OTP for.
     * @return A DelegateResponse containing the generated OTP, or error details if
     *         validation fails.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse validateRequestAndGenerateOTP(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        if (!ctx.containsKey("deviceToken") && !ctx.containsKey("subscriberId") && !ctx.containsKey("email") && !ctx.containsKey("mobile"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                    "deviceToken / subscriberId / email / mobile");
            return response;
        }
        if ((ctx.containsKey("deviceToken") && StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                || (ctx.containsKey("subscriberId") && StringUtils.isBlank(ctx.getStringValue("subscriberId")))
                || (ctx.containsKey("email") && StringUtils.isBlank(ctx.getStringValue("email")))
                || (ctx.containsKey("mobile") && !NumberUtils.isDigits(ctx.getStringValue("mobile"))))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED,
                    "deviceToken / subscriberId / email / mobile");
            return response;
        }
        response = getSubscriber(ctx);
        if (response.getStatusCode() != 0)
        {
            return response;
        }
        String token = generateOTP(ctx);
        response.setValue("token", token);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Generates a One Time Password (OTP) for the current session represented by the
     * DelegateContext. This method creates a unique OTP and associates it with the
     * session data.
     *
     * @param ctx The context for which the OTP is to be generated.
     * @return The generated OTP as a String.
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
            localDateTime = localDateTime.plusSeconds(otpExpiry);
            logger_.info("adding OTP expiry time" + ctx.getStringValue("otpExpiryTime"));
            token = algo.encrypt(String.valueOf(otp) + " " + localDateTime);
        }
        catch (Exception e)
        {
            logger_.info("unable to encrypt OTP token");
        }
        return token;
    }


    /**
     * Retrieves subscriber information based on the data provided in the DelegateContext.
     * This method is responsible for fetching subscriber details from the system.
     *
     * @param ctx The context containing the necessary data to identify the subscriber.
     * @return A DelegateResponse with the subscriber information.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse getSubscriber(DelegateContext ctx)
    {
        Subscriber subscriber = null;
        DelegateResponse response = new DelegateResponse();
        try
        {
            if (ctx.containsKey("subscriberId"))
            {
                String subscriberId = ctx.getStringValue("subscriberId");
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            }
            else if (ctx.containsKey("email"))
            {
                long subscriberIndex = SubscriberDetailLocalServiceUtil.getSubscriberDetailsByEmail(ctx.getStringValue("email")).getUserIndex();
                ctx.setValue("subscriberIndex", subscriberIndex);
            }
            else if (ctx.containsKey("mobile"))
            {
                long subscriberIndex = SubscriberDetailLocalServiceUtil.getSubscriberDetailsByMobile(ctx.getStringValue("mobile")).getUserIndex();
                ctx.setValue("subscriberIndex", subscriberIndex);
            }
            else
            {
                String deviceToken = GetterUtil.getString(String.valueOf(ctx.getValue("deviceToken")));
                subscriber = SubscriberLocalServiceUtil.getSubscriberAssociatedWithToken(deviceToken);
                ctx.setValue("subscriberId", subscriber.getSubscriberId());
            }
            if (null == subscriber && !ctx.containsKey("subscriberIndex"))
            {
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND, "Subscriber Not Found");
                return response;
            }
            if (ctx.containsKey("pushNotificationToken"))
            {
                subscriber.setPushNotificationToken(ctx.getStringValue("pushNotificationToken"));
                try
                {
                    SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                }
                catch (NumberFormatException | AlepoRollBackException e)
                {
                    logger_.error("unable to update push notification on subscriber table");
                    logger_.error("Error occurred: " + e.getMessage());
                }
            }
            ctx.setOperationCode("fetchSubscriber");
            response = DelegateHandler.getInstance().process(ctx);
        }
        catch (SystemException | PortalException e)
        {
            logger_.info("Unable fetch Subscriber Details for given subscriberId");
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND, "Subscriber Not Found");
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }


    /**
     * Validates the OTP (One Time Password) provided in the DelegateContext. This method
     * checks if the OTP is correct and within its validity period.
     *
     * @param ctx The context containing the OTP and other necessary data.
     * @return A DelegateResponse indicating the result of the validation process.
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
            response = OTPAuthenticationHelper.authenticateOTP(ctx, decryptedOTP);
            if (response.getStatusCode() == 0 && ctx.containsKey("subscriberDetails")
                    && (ctx.getStringValue("subscriberDetails")).equalsIgnoreCase("true"))
            {
                if (!ctx.containsKey("deviceToken") && !ctx.containsKey("subscriberId") && !ctx.containsKey("email") && !ctx.containsKey("mobile"))
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING,
                            "deviceToken / subscriberId / email / mobile");
                    return response;
                }
                if ((ctx.containsKey("deviceToken") && StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                        || (ctx.containsKey("subscriberId") && StringUtils.isBlank(ctx.getStringValue("subscriberId")))
                        || (ctx.containsKey("email") && StringUtils.isBlank(ctx.getStringValue("email")))
                        || (ctx.containsKey("mobile") && NumberUtils.isDigits(ctx.getStringValue("subscriberId"))))
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED,
                            "deviceToken / subscriberId / email / mobile");
                    return response;
                }
                response = getSubscriber(ctx);
                if (response.getStatusCode() != 0)
                {
                    return response;
                }
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_VALIDATE_OTP, e.getMessage());
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
