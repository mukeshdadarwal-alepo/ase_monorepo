package com.alepo.product.ase.processor;

import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServiceParameters;
import com.alepo.product.ase.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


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
