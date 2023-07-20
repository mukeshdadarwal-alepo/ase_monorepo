/**
 * 
 */
package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.facade.ExternalRestCall;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;

import org.osgi.service.component.annotations.Component;


/**
 * The class ExternalRestCallProcessor calls out to external systems.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class ExternalRestCallProcessor extends RequestProcessorAbstract
{

    private String externalSystem;
    private String resourceURL;
    private String methodType;
    private String authType;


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
            JSONObject obj = JSONFactoryUtil.createJSONObject(configurationParam);
            externalSystem = obj.getString("externalSystem");
            resourceURL = obj.getString("resourceURL");
            methodType = obj.getString("methodType");
            authType = obj.getString("authType");
        }
        catch (JSONException ex)
        {
            throw new AlepoCustomException("createInstance", BasicErrorCodes.KEY_PRINTMESSAGE, ex);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        ctx.setValue("externalSystem", externalSystem);
        ctx.setValue("resourceURL", resourceURL);
        ctx.setValue("methodType", methodType);
        ctx.setValue("authType", authType);
        DelegateResponse response = getNewResponseObject();
        try
        {
            ProvisioningTargets provisioningTarget = getExternalSystem(externalSystem);
            ExternalRestCall externalRestCall = new ExternalRestCall();
            response = externalRestCall.processRequest(ctx, provisioningTarget);
            response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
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
