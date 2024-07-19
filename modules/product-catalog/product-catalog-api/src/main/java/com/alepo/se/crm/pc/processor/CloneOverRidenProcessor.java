package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The CloneOverRidenProcessor class extends RequestProcessorAbstract to provide a custom
 * implementation for processing requests.
 *
 * This class overrides the default behavior provided by the RequestProcessorAbstract and
 * implements custom logic for handling requests. It is designed to be used in scenarios
 * where the standard request processing needs to be modified or extended.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CloneOverRidenProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new CloneOverRidenProcessor instance.
     *
     * This constructor initializes the processor, setting up any necessary state or
     * dependencies that are needed for the request processing. It may throw an
     * AlepoCustomException if there is an issue during the initialization phase.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public CloneOverRidenProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request using the provided context.
     *
     * This method is responsible for handling the request logic that is specific to the
     * delegate's implementation. It uses the context information to perform operations
     * and returns the processed response.
     *
     * @param ctx The delegate context containing necessary data for processing the
     *            request.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_SUCCESS);
        ServiceOptions serviceOptions = (ServiceOptions) ctx.getValue("entity");
        Long oldServiceOptionIndex = Long.parseLong((String) ctx.getValue("serviceOptionIndex"));
        try
        {
            List<ServiceParameters> oldOverridenParameters = ServiceParametersLocalServiceUtil
                    .getOverridenServiceParamters(serviceOptions.getServiceIndex(), oldServiceOptionIndex.intValue());
            if (!oldOverridenParameters.isEmpty())
            {
                ServiceParametersLocalServiceUtil.clonedServiceParameters(oldOverridenParameters, (long) serviceOptions.getServiceIndex(),
                        serviceOptions.getServiceOptionIndex());
            }
        }
        catch (SystemException exception)
        {
            logger_.error(exception);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_SERVICE_OPTION, exception.getMessage());
        }
        catch (AlepoRollBackException exception)
        {
            logger_.error(exception);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), exception));
        }
        return response;
    }
}
