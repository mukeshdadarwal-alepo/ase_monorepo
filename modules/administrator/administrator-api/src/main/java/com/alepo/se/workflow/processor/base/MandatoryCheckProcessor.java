/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;

import org.osgi.service.component.annotations.Component;


/**
 * This class verifies whether incoming request contains mandatory parameters.
 *
 * @author alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class MandatoryCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new mandatory check processor.
     *
     * @param configurationParam the configuration param
     * @throws Exception the exception
     */
    public MandatoryCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /**
     * The processRequest method checks if the required mandatory parameters exist in the
     * request, if not aborts.
     *
     * @param ctx the ctx
     * @return the delegate response
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            String mandatoryParameters = getConfigurationParamName();
            ContextHelperUtil.checkMandatoryParam(ctx, mandatoryParameters);
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae.getErrorMessage());
            delegateResponse.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
        }
        return delegateResponse;
    }
}
