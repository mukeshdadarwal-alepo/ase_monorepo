/*
 * Alepo Copyright
 */
package com.alepo.se.workflow.processor.base;

import static com.alepo.se.utils.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The class MandatoryContainsCheckProcessor verifies whether the input request contains
 * mandatory check parameters.
 */
@Component(service = RequestProcessorAbstract.class)
public class MandatoryContainsCheckProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new mandatory contain check processor.
     *
     * @param configurationParam the configuration param
     * @throws Exception the exception
     */
    public MandatoryContainsCheckProcessor(String configurationParam) throws Exception
    {
        super(configurationParam, false);
    }


    /*
     * Processes the request.
     * 
     * @see com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(
     * com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = getNewResponseObject();
        try
        {
            String mandatoryParams = getConfigurationParamName();
            ContextHelperUtil.checkContains(ctx, mandatoryParams);
            delegateResponse.setStatusKey(operation, KEY_SUCCESS);
        }
        catch (AlepoCustomException ae)
        {
            logger_.error(ae);
            logger_.error(ae.getMessage());
            delegateResponse.setStatus(ae);
        }
        catch (Exception e)
        {
            logger_.error(e);
            logger_.error(e.getMessage());
        }
        return delegateResponse;
    }
}
