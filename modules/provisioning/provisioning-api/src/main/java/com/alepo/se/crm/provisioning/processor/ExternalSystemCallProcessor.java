/**
 * 
 */
package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.facade.ExternalAPIMethodCallFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The class ExternalSystemCallProcessor calls out to external systems and store the
 * information received in the data store.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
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
        String configuration = getConfigurationParamName();
        String externalSystem = GetterUtil.getString(configuration.split(",")[0], configuration);
        String authType = GetterUtil.getString(configuration.split(",")[1], "auth2");
        try
        {
            ExternalAPIMethodCallFacade methodCall = new ExternalAPIMethodCallFacade(externalSystem, authType);
            response = methodCall.processMethodCall(ctx);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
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
