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
 * The GenerateOTP class is responsible for generating one-time passwords (OTPs).
 *
 * It extends RequestProcessorAbstract to inherit the processing capabilities and provides
 * specific implementations for OTP generation. This class may be used in scenarios where
 * authentication or verification processes require a temporary password that is valid for
 * a single session or transaction.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GenerateOTP extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(GenerateOTP.class);


    /**
     * Default constructor for the GenerateOTP class. This constructor initializes the OTP
     * generation process with default settings. It may throw an exception if there is an
     * issue during the initialization phase.
     *
     * @throws Exception if the default initialization fails.
     *
     * @AIGeneratedComment.
     */
    public GenerateOTP() throws Exception
    {
        super(null, false);
    }


    /**
     * Constructs a GenerateOTP instance with the specified configuration parameter. This
     * constructor uses the provided configuration parameter to set up the OTP generation
     * process accordingly, potentially involving the configuration of internal states or
     * services.
     *
     * @param configurationParam The configuration parameter used to initialize the OTP
     *            generation.
     * @throws AlepoCustomException if there is an issue with the configuration parameter.
     *
     * @AIGeneratedComment.
     */
    public GenerateOTP(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request and generates a delegate response. This method is
     * responsible for handling the business logic associated with the request contained
     * within the DelegateContext. It performs necessary actions and returns a
     * DelegateResponse object representing the outcome of the processing.
     *
     * @param ctx The context of the delegate request containing necessary information.
     * @return A DelegateResponse object with the result of the request processing.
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
            String token = new GenerateAndValidateOTP().generateOTP(ctx);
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
