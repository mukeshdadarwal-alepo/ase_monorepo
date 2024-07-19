package com.alepo.se.crm.subscriber.activity.processor.otp;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


@Deprecated
/**
 * The GenerateAnonymousOTPProcessor class extends RequestProcessorAbstract to handle the
 * generation of anonymous One-Time Passwords (OTPs).
 *
 * It provides functionality to process requests and generate OTPs without requiring user
 * authentication. This class is typically used in scenarios where temporary access is
 * granted to users for performing certain actions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateAnonymousOTPProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(GenerateAnonymousOTPProcessor.class);


    /**
     * Default constructor for GenerateAnonymousOTPProcessor. It initializes the processor
     * with default settings and is capable of throwing a generic exception if
     * initialization fails.
     *
     * @throws Exception If there is a general error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public GenerateAnonymousOTPProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructs a new GenerateAnonymousOTPProcessor with the specified configuration
     * parameter. The constructor initializes the processor with the necessary
     * configurations for OTP generation.
     *
     * @param configurationParam A string parameter used for configuring the processor.
     * @throws AlepoCustomException If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public GenerateAnonymousOTPProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request and generates a response based on the delegate
     * context provided. The method encapsulates the business logic for handling requests
     * specific to anonymous OTP generation.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process the request.
     * @return A response object representing the outcome of the processed request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        if (!ctx.containsKey("email") && !ctx.containsKey("mobile"))
        {
            logger_.info("email / mobile is missing in request.");
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, "email / mobile");
            return response;
        }
        try
        {
            String token = new GenerateOTPProcessor().generateOTP(ctx);
            response.setValue("token", token);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
            return response;
        }
        catch (Exception e)
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED);
            return response;
        }
    }
}
