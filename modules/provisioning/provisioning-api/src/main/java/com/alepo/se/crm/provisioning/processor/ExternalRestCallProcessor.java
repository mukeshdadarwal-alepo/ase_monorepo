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
 * The ExternalRestCallProcessor class, extends the RequestProcessorAbstract to handle
 * RESTful API calls to external systems.
 *
 * This class is responsible for the orchestration of sending and receiving data to and
 * from external systems via RESTful APIs. It provides a structured way to process
 * requests, manage configurations, and handle responses, ensuring that all external API
 * interactions are performed efficiently and reliably.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ExternalRestCallProcessor extends RequestProcessorAbstract
{

    private String externalSystem;
    private String resourceURL;
    private String methodType;
    private String authType;


    /**
     * Constructs a new ExternalRestCallProcessor with the given configuration parameter.
     * This constructor initializes the processor with the necessary setup that is derived
     * from the provided configuration parameter. If the parameter is incorrect or leads
     * to an error, an AlepoCustomException is thrown.
     *
     * @param configurationParam The configuration parameter used to initialize the
     *            processor.
     * @throws AlepoCustomException if there is an error during the initialization process
     *             due to an invalid parameter.
     *
     * @AIGeneratedComment.
     */
    public ExternalRestCallProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        setProcessorInstanceValues(configurationParam);
    }


    /**
     * Sets the processor instance values based on the provided configuration parameter.
     * This method configures the processor with necessary parameters that control its
     * operation, such as timeouts or endpoints. If the configuration parameter is invalid
     * or missing, an AlepoCustomException is thrown.
     *
     * @param configurationParam The configuration parameter used to set up the processor
     *            instance values.
     * @throws AlepoCustomException if the configuration parameter is invalid or causes an
     *             error during setup.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the incoming request and returns a response based on the delegate context
     * provided. This method acts as a central point for handling requests directed to
     * external REST services. It manages the orchestration of request validation,
     * sending, and response handling.
     *
     * @param ctx The context of the delegate request containing necessary information to
     *            process the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        ctx.setValue("externalSystem", externalSystem);
        ctx.setValue("resourceURL", resourceURL);
        ctx.setValue("methodType", methodType);
        DelegateResponse response = getNewResponseObject();
        try
        {
            ProvisioningTargets provisioningTarget = getExternalSystem(externalSystem);
            ExternalRestCall externalRestCall = new ExternalRestCall(authType);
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
     * Retrieves the ProvisioningTargets object associated with the specified external
     * system name. This method is used for fetching the system details required to
     * provision a service to an external system. If the external system is not found, a
     * NoSuchProvisioningTargetsException is thrown.
     *
     * @param externalSystem The name of the external system for which the provisioning
     *            target is retrieved.
     * @return The ProvisioningTargets object corresponding to the external system name.
     * @throws NoSuchProvisioningTargetsException if the external system cannot be found.
     * @throws SystemException if there is a system-level error during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    private ProvisioningTargets getExternalSystem(String externalSystem) throws NoSuchProvisioningTargetsException, SystemException
    {
        ProvisioningTargets provisioningTargets;
        provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
        return provisioningTargets;
    }
}
