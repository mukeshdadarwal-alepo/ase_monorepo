/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class AddUpdateServiceBanksAndTags allows to create, add and/or update the service
 * banks and tags.
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateServiceBanks extends RequestProcessorAbstract
{

    /**
     * Instantiates a new add/update service banks and tags.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public AddUpdateServiceBanks() throws AlepoCustomException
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
        try
        {
            ServiceOptions serviceOption = (ServiceOptions) ctx.getValue("entity");
            String operationName = ctx.getOperationCode();
            addAndUpdateBank(ctx, serviceOption, operationName);
            createServiceOptionAssoication(ctx, serviceOption, response);
        }
        catch (AlepoCustomException e)
        {
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Creates the service option association.
     *
     * @param ctx the ctx
     * @param serviceOption the service option
     * @param response the response
     * @throws AlepoCustomException the alepo custom exception
     */
    private void createServiceOptionAssoication(DelegateContext ctx, ServiceOptions serviceOption, DelegateResponse response)
            throws AlepoCustomException
    {
        // ctx contains pIndex which means request of serviceOption create coming from
        // plan 360 to creating it association with plan
        if (ctx.containsKey("pIndex"))
        {
            String planIndex = (String) ctx.getValue("pIndex");
            logger_.info("plan index to assoicate " + planIndex + "service option  " + serviceOption.getServiceOptionName());
            try
            {
                PlanServiceOptionsLocalServiceUtil.createServiceOptionAssociationWithPlan(Long.parseLong(planIndex), serviceOption);
                response.setStatusKey("CREATESERVICEOPTIONASSOICATION", ProductCatalogErrorKeys.KEY_SUCCESS);
            }
            catch (AlepoRollBackException aex)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_DUPLICATE_ENTRY);
            }
            catch (SystemException se)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIED_ADD_SERVICEOPATON_BANK, se);
            }
        }
        else
        {
            return;
        }
    }


    /**
     * Adds and/or updates the bank.
     * 
     * @param ctx the ctx
     * @param serviceOption the service option
     * @param command the command
     * @throws AlepoCustomException the alepo custom exception
     */
    private void addAndUpdateBank(DelegateContext ctx, ServiceOptions serviceOption, String command) throws AlepoCustomException
    {
        try
        {
            createAllowanceBanks(ctx, serviceOption);
        }
        catch (SystemException exception)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIED_ADD_SERVICEOPATON_BANK, exception);
        }
        catch (NumberFormatException exception)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIED_ADD_SERVICEOPATON_BANK, exception);
        }
    }


    /**
     * Creates the allowance bank.
     * 
     * @param ctx the ctx
     * @param serviceOption the service option
     * @throws AlepoCustomException the alepo custom exception
     * @throws SystemException the system exception
     */
    private void createAllowanceBanks(DelegateContext ctx, ServiceOptions serviceOption) throws AlepoCustomException, SystemException
    {
        try
        {
            List<ServiceAllowance> existingServiceAllowanceList = ServiceAllowanceLocalServiceUtil
                    .getServiceOptionBanks(serviceOption.getServiceOptionIndex());
            List<Long> updatedBanksTypeIndex = new ArrayList<Long>();
            for (int index = 1; index <= 100; index++)
            {
                String bank = (String) ctx.getValue("bank" + index);
                if (StringUtils.isNotBlank(bank) && !StringUtils.equals(bank, "0"))
                {
                    String bankValues[] = bank.split(":");
                    updatedBanksTypeIndex.add(Long.parseLong(bankValues[0]));
                    ServiceAllowanceLocalServiceUtil.serviceBankAdd(bank, serviceOption.getServiceOptionIndex());
                }
            }
            for (ServiceAllowance serviceAllowance : existingServiceAllowanceList)
            {
                if (!updatedBanksTypeIndex.contains(serviceAllowance.getBankTypeIndex()))
                {
                    logger_.debug("deleting serviec allowance entry --- " + serviceAllowance.getBankTypeIndex() + " as removed from service option");
                    ServiceAllowanceLocalServiceUtil.deleteServiceAllowance(serviceAllowance);
                }
            }
        }
        catch (NoSuchServiceOptionsException exception)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIED_ADD_SERVICEOPATON_BANK, exception);
        }
        catch (PortalException exception)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ProductCatalogErrorKeys.KEY_FAIED_ADD_SERVICEOPATON_BANK, exception);
        }
        catch (AlepoRollBackException exception)
        {
            throw new AlepoCustomException(exception);
        }
    }
}
