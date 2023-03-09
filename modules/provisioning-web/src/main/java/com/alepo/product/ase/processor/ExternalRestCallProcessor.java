/**
 * 
 */
package com.alepo.product.ase.processor;

import static com.alepo.delegate.processor.base.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.delegate.service.facade.ExternalRestCall;
import com.alepo.product.ase.NoSuchProvisioningTargetsException;
import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.json.JSONObjectImpl;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The class ExternalRestCallProcessor calls out to external systems.
 * 
 */
public class ExternalRestCallProcessor extends RequestProcessorAbstract
{
	private String externalSystem;
	private String resourceURL;
	private String methodType;
    /**
	 * Instantiates a new external system call processor.
	 *
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public ExternalRestCallProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        setProcessorInstanceValues(configurationParam);
        // TODO Auto-generated constructor stub
    }
    private void setProcessorInstanceValues(String configurationParam) throws AlepoCustomException
    {
        try
        {
            JSONObject obj = new JSONObjectImpl(configurationParam);
            externalSystem = obj.getString("externalSystem");
            resourceURL = obj.getString("resourceURL");
            methodType = obj.getString("methodType");
        }
        catch (JSONException ex)
        {
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, ex);
        }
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
    	ctx.setValue("externalSystem",externalSystem);
    	ctx.setValue("resourceURL",resourceURL);
    	ctx.setValue("methodType",methodType);
        DelegateResponse response = getNewResponseObject();
        try
        {
            ProvisioningTargets provisioningTarget = getExternalSystem(externalSystem);
            ExternalRestCall externalRestCall = new ExternalRestCall();
            response = externalRestCall.processRequest(ctx, provisioningTarget);
            response.setStatusKey(operation, KEY_SUCCESS);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_OPERATION_COMMAND, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INVALID_OPERATION_COMMAND, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        return response;
    }


    /**
	 * Returns the external system provisioning target.
	 *
     * @param externalSystem
     * @throws NoSuchProvisioningTargetsException
     * @throws SystemException
     */
    private ProvisioningTargets getExternalSystem(String externalSystem) throws NoSuchProvisioningTargetsException, SystemException
    {
        ProvisioningTargets provisioningTargets;
        provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
        return provisioningTargets;
    }
}
