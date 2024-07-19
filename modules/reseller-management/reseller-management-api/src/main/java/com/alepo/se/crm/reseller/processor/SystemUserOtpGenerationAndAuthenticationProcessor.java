package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.security.EncoderAlgo;
import com.alepo.se.administrator.security.EncoderFactory;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.administrator.utils.OTPAuthenticationHelper;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.utils.SystemUserHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.time.LocalDateTime;

import org.apache.commons.lang.math.NumberUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The SystemUserOtpGenerationAndAuthenticationProcessor class handles the generation and
 * authentication of OTPs for system users.
 *
 * This class extends RequestProcessorAbstract to provide specific implementations for
 * OTP-related processes. It includes methods to generate a new OTP, authenticate an
 * existing OTP, and process various OTP-related requests.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SystemUserOtpGenerationAndAuthenticationProcessor extends RequestProcessorAbstract
{

    private static Log _logger = LogFactoryUtil.getLog(SystemUserOtpGenerationAndAuthenticationProcessor.class);


    /**
     * Default constructor for SystemUserOtpGenerationAndAuthenticationProcessor.
     * Initializes the processor with default settings, potentially throwing an exception
     * if the initialization fails.
     *
     * @throws Exception If the processor cannot be initialized properly.
     *
     * @AIGeneratedComment.
     */
    public SystemUserOtpGenerationAndAuthenticationProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructs a new SystemUserOtpGenerationAndAuthenticationProcessor with a specified
     * configuration parameter. The configuration parameter is used to initialize the
     * processor with system-specific settings.
     *
     * @param configurationParam The configuration parameter for system-specific settings.
     * @throws AlepoCustomException If there is an error during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public SystemUserOtpGenerationAndAuthenticationProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request encapsulated within the DelegateContext. This method
     * acts as a dispatcher that decides whether to generate or authenticate an OTP based
     * on the context's state and content.
     *
     * @param ctx The DelegateContext containing all necessary information to process the
     *            request.
     * @return A DelegateResponse with the outcome of the request processing.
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
            return generateOTP(ctx);
        }
        else if (cmd.equals("Auth"))
        {
            return authenticateOTP(ctx);
        }
        return response;
    }


    /**
     * Generates a new OTP (One Time Password) for the user specified in the
     * DelegateContext. The generated OTP is typically sent to the user's registered
     * contact method and stored for future validation. The DelegateResponse contains the
     * result of the OTP generation process.
     *
     * @param ctx The DelegateContext with user identification details.
     * @return A DelegateResponse with the generated OTP or an error message.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse generateOTP(DelegateContext ctx)
    {
        String MaxNumber = "999999999";
        int otpLength;
        _logger.info("inside generate OTP");
        DelegateResponse response = new DelegateResponse();
        if (!ctx.containsKey("deviceToken") && !ctx.containsKey("systemUserId") && !ctx.containsKey("email"))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "deviceToken / email / systemUserId");
            return response;
        }
        if ((ctx.containsKey("deviceToken") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("deviceToken")))
                || (ctx.containsKey("email") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("email")))
                || (ctx.containsKey("systemUserId") && org.apache.commons.lang.StringUtils.isBlank(ctx.getStringValue("systemUserId"))))
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_PARAMETER_DATA_RECEIVED, "deviceToken / email / systemUserId");
            return response;
        }
        LocalDateTime localDateTime = LocalDateTime.now();
        try
        {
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
            try
            {
                ctx.setValue("otp", otp);
                ctx.setValue("otpExpiryTime", CommonUtils.convertTimeFormate(otpExpiry));
                localDateTime = localDateTime.plusSeconds(otpExpiry);
                _logger.info("adding OTP expiry time" + ctx.getStringValue("otpExpiryTime"));
                EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
                String token = algo.encrypt(String.valueOf(otp) + " " + localDateTime);
                SystemUserExtended sysUser = SystemUserHelper.getSystemUser(ctx);
                if (null == sysUser)
                {
                    response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND, "User Not Found");
                    return response;
                }
                User user = UserLocalServiceUtil.getUser(sysUser.getUserId());
                ctx.setValue("firstName", user.getFirstName());
                ctx.setValue("LastName", user.getLastName());
                ctx.setValue("lastLoginIp", user.getLastLoginIP());
                ctx.setValue("email", user.getEmailAddress());
                ctx.setValue("mobile", sysUser.getMobile());
                response.setValue("token", token);
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            }
            catch (Exception e)
            {
                _logger.info("unable to encrypt OTP token");
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_GENERATE_OTP, e.getMessage());
                _logger.error("Error occurred: " + e.getMessage());
            }
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_GENERATE_OTP, e.getMessage());
            _logger.error("Error occurred: " + e.getMessage());
        }
        return response;
    }


    /**
     * Authenticates the OTP (One Time Password) provided in the DelegateContext. This
     * method checks the validity of the OTP against the user's session or stored data. If
     * the authentication is successful, a DelegateResponse with success status is
     * returned.
     *
     * @param ctx The DelegateContext containing the OTP and user information.
     * @return A DelegateResponse indicating the outcome of the authentication process.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse authenticateOTP(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        EncoderAlgo algo = EncoderFactory.createAlgoFactory(this.getClass().getName());
        String decryptedOTP;
        try
        {
            decryptedOTP = algo.decrypt(ctx.getStringValue("token"));
            response = OTPAuthenticationHelper.authenticateOTP(ctx, decryptedOTP);
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_UNABLE_TO_VALIDATE_OTP, e.getMessage());
            _logger.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
