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
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class SwitchProductProcessor extends RequestProcessorAbstract
{

    public SwitchProductProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return switchProduct(ctx);
    }


    private DelegateResponse switchProduct(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            /**
             * Temporary method call to restrict functionality
             */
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
            if (cancellableServiceResponse.getStatusKey().equalsIgnoreCase(ProductCatalogErrorKeys.KEY_SERVICE_OPTION_NOT_ASSOCIATED_WITH_PLAN))
            {
                return cancellableServiceResponse;
            }
            /**
             * Cancelling each eligible services in context
             */
            facade.cancelEligibleService(ctx);
            /**
             * Setting Subscriber fields for billing call
             */
            facade.updateSubscriber(ctx);
            /**
             * Purchase requested services
             */
            facade.purchaseRequestedServices(ctx);
            /**
             * update carried forwarded Services
             */
            facade.updateCarryForwardServiceTransaction(ctx);
            /**
             * Setting Subscriber Product Index To source Product , because billing needs
             * it
             */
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
