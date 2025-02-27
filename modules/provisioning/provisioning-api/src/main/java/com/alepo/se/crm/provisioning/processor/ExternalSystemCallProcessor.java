package com.alepo.se.crm.provisioning.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.facade.ExternalAPIMethodCallFacade;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;

import java.util.Map;


/**
 * The ExternalSystemCallProcessor class, extends the RequestProcessorAbstract to provide
 * specialized processing of requests intended for external system interactions.
 *
 * This class is designed to handle the complexities of communicating with different
 * external systems by providing a unified interface for request processing. It abstracts
 * the details of network communication, protocol translation, and error handling to
 * simplify external system integrations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ExternalSystemCallProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs an ExternalSystemCallProcessor with the necessary configuration. This
     * constructor initializes the processor with the configuration parameters required to
     * interact with external systems. It may throw an AlepoCustomException if the
     * configuration is invalid or insufficient for the processor's operation.
     *
     * @param configurationParam The configuration parameter necessary for setting up the
     *            processor.
     * @throws AlepoCustomException If there is an error in the configuration setup.
     *
     * @AIGeneratedComment.
     */
    public ExternalSystemCallProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes an incoming request and generates a response based on the delegate
     * context provided. The method implements the core business logic of handling
     * requests specific to external system calls. It might involve operations such as
     * parsing the request, communicating with external APIs, and constructing the
     * appropriate response to be returned to the caller.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse object representing the outcome of processing the
     *         request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String configuration = getConfigurationParamName();
        String externalSystem = GetterUtil.getString(configuration.split(",")[0], configuration);
        // Check if the external system is PCRF and if it's deployed
        if ("PCRF".equals(externalSystem))
        {
            if (validatePCRFAvailability())
            {
                logger_.info("Skipping PCRF external system call as PCRF is not deployed.");
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
                return response;
            }
        }
        try
        {
            ExternalAPIMethodCallFacade methodCall = new ExternalAPIMethodCallFacade(externalSystem);
            if (!ctx.containsKey("callMethod"))
            {
                ctx.setValue("callMethod", configuration.split(",")[1]);
            }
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


    /**
     * Processes an incoming request and generates a response based on the delegate
     * context provided. The method implements the core business logic of handling
     * requests specific to external system calls. It might involve operations such as
     * parsing the request, communicating with external APIs, and constructing the
     * appropriate response to be returned to the caller.
     *
     * @param ctx The delegate context containing information about the current request.
     * @return A DelegateResponse object representing the outcome of processing the
     *         request.
     *
     * @AIGeneratedComment.
     */
    /**
     * Checks if PCRF processing should be skipped based on system configuration.
     *
     * @return true if PCRF is not deployed and processing should be skipped, false
     *         otherwise
     */
    private boolean validatePCRFAvailability()
    {
        boolean isAlepoPCRFDeployed = false;
        try
        {
            isAlepoPCRFDeployed = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("AlepoDeployedSystems", "PCRF", StringPool.BLANK), false);
            // Return true if PCRF is not deployed (should skip processing)
            return !isAlepoPCRFDeployed;
        }
        catch (Exception e)
        {
            logger_.error("Error checking PCRF deployment status: " + e.getMessage(), e);
            return false;
        }
    }
}
