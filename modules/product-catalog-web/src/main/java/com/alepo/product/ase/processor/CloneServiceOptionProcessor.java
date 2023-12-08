package com.alepo.product.ase.processor;

import com.alepo.delegate.processor.base.ProductCatalogErrorKeys;
import com.alepo.product.ase.NoSuchServiceOptionsException;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.product.ase.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


public class CloneServiceOptionProcessor extends RequestProcessorAbstract
{

    public CloneServiceOptionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, ProductCatalogErrorKeys.KEY_SUCCESS);
        long oldServiceOptionIndex = Long.parseLong(ctx.getStringValue("serviceOptionIndex"));
        String newServiceOptionName = ctx.getStringValue("serviceOptionName");
        try
        {
            checkForDublicateServiceOptionName(newServiceOptionName);
            ServiceOptions clonedServiceOption = ServiceOptionsLocalServiceUtil.cloneServiceOption(newServiceOptionName, oldServiceOptionIndex);
            response.setValue("entity", clonedServiceOption);
            ServiceAllowanceLocalServiceUtil.cloneServiceAllowance(oldServiceOptionIndex, clonedServiceOption.getServiceOptionIndex());
            ServiceOptionsFeesLocalServiceUtil.cloneServiceOptionFees(oldServiceOptionIndex, clonedServiceOption.getServiceOptionIndex());
            ServiceOptionContractFeesLocalServiceUtil.cloneServiceOptionContractFees(oldServiceOptionIndex, clonedServiceOption.getServiceOptionIndex());
            PlanServiceOptionsLocalServiceUtil.clonePlanServiceOption(oldServiceOptionIndex, clonedServiceOption.getServiceOptionIndex());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_SERVICE_OPTION, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIL_TO_CLONE_SERVICE_OPTION, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        catch (AlepoRollBackException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    protected void checkForDublicateServiceOptionName(String newServiceOptionName) throws SystemException, AlepoCustomException
    {
        try
        {
            ServiceOptions oldServiceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(newServiceOptionName);
            if (oldServiceOption != null)
            {
                throw new AlepoCustomException(operation, ProductCatalogErrorKeys.KEY_SERVICE_OPTION_ALREADY_EXIST);
            }
        }
        catch (NoSuchServiceOptionsException e)
        {
            logger_.info("valid service Option Name");
        }
    }
}
