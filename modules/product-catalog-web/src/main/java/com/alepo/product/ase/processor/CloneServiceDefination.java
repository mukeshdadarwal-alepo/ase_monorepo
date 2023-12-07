/*
 * Alepo Copyright
 */
package com.alepo.product.ase.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.model.Services;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class CloneServiceDefinition extends a request processor class to clone the service
 * parameters.
 */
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
