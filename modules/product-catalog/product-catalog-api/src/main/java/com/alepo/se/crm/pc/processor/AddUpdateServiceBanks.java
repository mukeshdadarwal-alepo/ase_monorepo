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


/**
 * Handles the addition and updating of service banks within the system. This class
 * extends RequestProcessorAbstract to process requests that involve creating or modifying
 * service banks. It encapsulates the logic for managing service banks in relation to
 * service options.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddUpdateServiceBanks extends RequestProcessorAbstract
{

    /**
     * Constructor for AddUpdateServiceBanks that initializes the instance. It may throw
     * an AlepoCustomException if initialization fails due to Alepo-specific conditions.
     *
     * @throws AlepoCustomException if an error occurs during the initialization of this
     *             instance.
     *
     * @AIGeneratedComment.
     */
    public AddUpdateServiceBanks() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes an incoming request within the given delegate context and returns an
     * appropriate response. This method acts as an entry point for handling requests
     * related to service banks.
     *
     * @param ctx The delegate context in which the request is processed.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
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
     * Establishes associations between service options and other entities within the
     * delegate context. This method is crucial for linking service options to relevant
     * parts of the system and ensuring they are applied correctly.
     *
     * @param ctx The delegate context in which the association is to be created.
     * @param serviceOption The service options to be associated.
     * @param response The response object that may be modified based on the outcome of
     *            the association process.
     *
     * @AIGeneratedComment.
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
     * Adds a new bank or updates an existing bank based on the given command, within the
     * context of the provided service options. This method is responsible for maintaining
     * the state of banks in the system.
     *
     * @param ctx The delegate context in which the bank is to be added or updated.
     * @param serviceOption The service options associated with the bank.
     * @param command The command that specifies whether to add or update the bank.
     * @throws AlepoCustomException if there is an Alepo-specific issue during the add or
     *             update process.
     *
     * @AIGeneratedComment.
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
     * Creates allowance banks based on the provided service options within the given
     * delegate context. It ensures that the allowance banks are set up correctly for
     * service options to be applied.
     *
     * @param ctx The delegate context in which the allowance banks are to be created.
     * @param serviceOption The service options that determine the configuration of the
     *            allowance banks.
     * @throws AlepoCustomException if there is an issue specific to Alepo during the
     *             creation process.
     * @throws SystemException if there is a system-level issue during the creation
     *             process.
     *
     * @AIGeneratedComment.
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
