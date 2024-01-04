/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class CloneServiceDefinition extends a request processor class to clone the service
 * parameters.
 */
@Component(service = RequestProcessorAbstract.class)
public class CloneServiceDefination extends RequestProcessorAbstract
{

    /**
     * Instantiates a new clone service definition.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public CloneServiceDefination() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * Processes the request.
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_SUCCESS);
        Services services = (Services) ctx.getValue("entity");
        Long oldServiceIndex = Long.parseLong((String) ctx.getValue("serviceIndex"));
        try
        {
            String oldServiceTags = TagsAndTokensLocalServiceUtil.getTag(oldServiceIndex, Services.class);
            TagsAndTokensLocalServiceUtil.addTagsAndTokens(services.getServiceIndex(), Services.class, oldServiceTags);
            List<ServiceParameters> oldServiceParameters = ServiceParametersLocalServiceUtil.getServiceParamters(oldServiceIndex.intValue());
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
