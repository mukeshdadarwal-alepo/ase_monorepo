package com.alepo.se.crm.pc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The CloneServiceOptionProcessor class is responsible for processing service option
 * cloning requests.
 *
 * This class extends RequestProcessorAbstract and is designed to handle the specific
 * logic required to clone service options within the system, ensuring that all necessary
 * checks and operations are performed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CloneServiceOptionProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for CloneServiceOptionProcessor. Initializes the processor and throws
     * an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException If an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public CloneServiceOptionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request encapsulated in the DelegateContext. This method
     * handles the specific business logic associated with the request and returns an
     * appropriate response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response after processing the request.
     *
     * @AIGeneratedComment.
     */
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
            ServiceOptionContractFeesLocalServiceUtil.cloneServiceOptionContractFees(oldServiceOptionIndex,
                    clonedServiceOption.getServiceOptionIndex());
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


    /**
     * Checks for the existence of a service option name in the system to prevent
     * duplicates. If a duplicate is found, it throws an AlepoCustomException.
     *
     * @param newServiceOptionName The name of the new service option to check for
     *            duplicates.
     * @throws SystemException If there is a system-level error during the check.
     * @throws AlepoCustomException If a duplicate service option name is found.
     *
     * @AIGeneratedComment.
     */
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
