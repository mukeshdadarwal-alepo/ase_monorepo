package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import static com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys.KEY_TO_FAILED_ADD_SERVICE;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.se.crm.subscriber.threadlocal.CanceledServiceOptionThreadLocal;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * The SwitchProductProcessor class is responsible for processing product switch requests.
 *
 * It extends RequestProcessorAbstract to inherit base functionality and implements
 * additional logic specific to product switching. This class manages the validation,
 * restriction, and execution of product switch operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SwitchProductProcessor extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of the SwitchProductProcessor. This constructor may
     * perform setup tasks and throws a custom exception if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the processor's
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public SwitchProductProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a product switch request by delegating to specific methods based on the
     * context. This method serves as an entry point for handling a switch request and
     * ensures that the appropriate workflow is executed.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            product switch request.
     * @return A response object that encapsulates the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return switchProduct(ctx);
    }


    /**
     * Handles the logic for switching a product within the given context. This method
     * performs the necessary updates to the user's account and associated records to
     * complete the product switch.
     *
     * @param ctx The delegate context containing user and product information for the
     *            switch operation.
     * @return A response object with the status and details of the switch operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse switchProduct(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            // restrictSwitchOperation(ctx);
            // Starts here
            long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
            CanceledInventoriesThreadLocal.setOperationName(operation);
            //
            CanceledBankInstancesThreadLocal.setOperationName(operation);
            CanceledBankInstancesThreadLocal.createBankInstancesList(subscriberIndex);
            //
            CanceledServiceOptionThreadLocal.setOperationName(operation);
            CanceledServiceOptionThreadLocal.createServiceOptionList(subscriberIndex);
            //
            SwitchProductFacade facade = new SwitchProductFacade(ctx.getOperationCode());
            DelegateResponse cancellableServiceResponse = facade.createContextToGetCancellableService(ctx);
            if (cancellableServiceResponse.getStatusKey().equalsIgnoreCase(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN)
                    || cancellableServiceResponse.getStatusKey().equalsIgnoreCase(SubscriberActivityErrorKeys.KEY_SERVICE_NOT_ALLOWED_FOR_SWITCH))
            {
                return cancellableServiceResponse;
            }
            facade.cancelEligibleService(ctx);
            facade.updateSubscriber(ctx);
            facade.purchaseRequestedServices(ctx);
            facade.updateCarryForwardServiceTransaction(ctx);
            facade.setSubscriberProductIndexToSrcProduct(ctx);
            CanceledInventoriesThreadLocal.reset();
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), e));
        }
        catch (NumberFormatException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), KEY_TO_FAILED_ADD_SERVICE, e.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        return response;
    }


    /**
     * Executes business rules to restrict product switching operations based on the
     * provided context. It checks for various conditions that might prevent a switch from
     * occurring, such as account status or product availability, and throws an exception
     * if any rules are violated.
     *
     * @param ctx The delegate context containing information about the operation to be
     *            restricted.
     * @return A response object indicating the result of the restriction check.
     * @throws PortalException if a portal-related error occurs during the operation.
     * @throws SystemException if a system-level error occurs during the operation.
     * @throws AlepoCustomException if a custom business rule is violated.
     *
     * @AIGeneratedComment.
     */
    // TODO : Following change is to be removed in the subsequent releases.
    private DelegateResponse restrictSwitchOperation(DelegateContext ctx) throws PortalException, SystemException, AlepoCustomException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        BillingPolicy sourceBillingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(subscriber.getBillingPolicyIndex());
        Long destPlanIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("productIndex")));
        Plan destPlan = PlanLocalServiceUtil.getPlan(destPlanIndex);
        BillingPolicy destBillingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(destPlan.getBillingPolicyIndex());
        if (sourceBillingPolicy.isIsPrepaid() || sourceBillingPolicy.getCycleDuration() != 3 || sourceBillingPolicy.getCycleDate() < 0
                || destBillingPolicy.isIsPrepaid() || destBillingPolicy.getIsBillInAdvance() || destBillingPolicy.getCycleDuration() != 3
                || destBillingPolicy.getCycleDate() < 0 || (sourceBillingPolicy.getCycleDate() == 0 && destBillingPolicy.getCycleDate() > 0)
                || (sourceBillingPolicy.getCycleDate() > 0 && destBillingPolicy.getCycleDate() == 0))
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.ERROR_SWITCH_RESTRICTION);
        }
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}
