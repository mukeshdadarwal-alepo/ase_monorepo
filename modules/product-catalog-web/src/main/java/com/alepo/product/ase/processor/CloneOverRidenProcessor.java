package com.alepo.product.ase.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;


public class CloneOverRidenProcessor extends RequestProcessorAbstract
{

    public CloneOverRidenProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_SUCCESS);
        ServiceOptions serviceOptions = (ServiceOptions) ctx.getValue("entity");
        Long oldServiceOptionIndex = Long.parseLong((String) ctx.getValue("serviceOptionIndex"));
        try
        {
            List<ServiceParameters> oldOverridenParameters = ServiceParametersLocalServiceUtil.getOverridenServiceParamters(
                    serviceOptions.getServiceIndex(), oldServiceOptionIndex.intValue());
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
