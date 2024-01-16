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
@Component(service = RequestProcessorAbstract.class)
public class GenerateAnonymousOTPProcessor extends RequestProcessorAbstract
{

    private static Log logger_ = LogFactoryUtil.getLog(GenerateAnonymousOTPProcessor.class);

    /**
     * Instantiates a GenerateAndValidateOTP processor.
     * 
     * @throws Exception the exception
     */
    public GenerateAnonymousOTPProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Instantiates a new default value processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public GenerateAnonymousOTPProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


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
