package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The CloneServiceDefination class extends RequestProcessorAbstract to provide specific
 * implementation for cloning service definitions.
 *
 * This class is tasked with handling the cloning of service definitions as part of the
 * request processing. It leverages the abstract functionalities provided by
 * RequestProcessorAbstract and implements the necessary logic to fulfill its
 * responsibilities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CloneServiceDefination extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of CloneServiceDefination.
     *
     * This constructor is responsible for setting up the CloneServiceDefination object.
     * It may throw an AlepoCustomException if an error occurs during the initialization
     * process.
     *
     * @throws AlepoCustomException If initialization fails due to custom business logic
     *             conditions.
     *
     * @AIGeneratedComment.
     */
    public CloneServiceDefination() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response.
     *
     * This method is responsible for the core logic of handling a delegate request within
     * the system. It takes a context object containing necessary information and returns
     * a response object that encapsulates the result of the request processing.
     *
     * @param ctx The context of the delegate request.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        Services services = (Services) ctx.getValue("ENTITY");
        long oldServiceIndex = Long.parseLong(String.valueOf(services.getServiceIndex()));
        try
        {
            String oldServiceTags = TagsAndTokensLocalServiceUtil.getTag(oldServiceIndex, Services.class);
            TagsAndTokensLocalServiceUtil.addTagsAndTokens(services.getServiceIndex(), Services.class, oldServiceTags);
            int oldServiceIndexIntValue = (int) oldServiceIndex;
            List<ServiceParameters> oldServiceParameters = ServiceParametersLocalServiceUtil.getServiceParamters(oldServiceIndexIntValue);
            if (!oldServiceParameters.isEmpty())
            {
                ServiceParametersLocalServiceUtil.clonedServiceParameters(oldServiceParameters, services.getServiceIndex(), null);
            }
        }
        catch (SystemException exception)
        {
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_UNKNOWN_ERROR, exception.getMessage());
        }
        catch (AlepoRollBackException exception)
        {
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), exception));
        }
        return response;
    }
}
