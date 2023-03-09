/**
 * 
 */
package com.alepo.product.ase.processor;

import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.ProvisioningErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.delegate.service.facade.ExternalAPIMethodCallFacade;
import com.alepo.product.ase.NoSuchProvisioningTargetsException;


/**
 * The class ExternalSystemCallProcessor calls out to external systems and store the
 * information received in the data store.
 * 
 */
public class ExternalSystemCallProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new external system call processor.
     *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public ExternalSystemCallProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String externalSystem = getConfigurationParamName();
        try
        {
            ExternalAPIMethodCallFacade methodCall = new ExternalAPIMethodCallFacade(externalSystem);
            response = methodCall.processMethodCall(ctx);
            response.setStatusKey(operation, KEY_SUCCESS);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, ProvisioningErrorKeys.KEY_NO_SUCH_PROVISIONING_TRAGET_EXISTS, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            e.setOperation(operation);
            response.setStatus(e);
        }

        return response;
    }
}
