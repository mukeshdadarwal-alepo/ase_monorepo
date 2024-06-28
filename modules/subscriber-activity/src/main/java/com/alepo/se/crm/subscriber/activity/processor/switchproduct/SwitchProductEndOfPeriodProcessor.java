package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.utils.SwitchProductOnExpiryUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.crm.subscriber.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.se.crm.subscriber.threadlocal.CanceledServiceOptionThreadLocal;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * The SwitchProductEndOfPeriodProcessor class is responsible for handling product switch
 * requests that occur at the end of a billing period.
 *
 * It extends the RequestProcessorAbstract class, inheriting its methods for processing
 * requests while implementing additional logic specific to end-of-period product
 * switching.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SwitchProductEndOfPeriodProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new SwitchProductEndOfPeriodProcessor which handles the logic for
     * switching products at the end of a billing period. This constructor may throw an
     * AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public SwitchProductEndOfPeriodProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns an appropriate delegate response.
     *
     * @param ctx The context of the delegate request containing all necessary
     *            information.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = DelegateResponse.createResponse();
        try
        {
            SubscriberUtil.addSubscriberInContext(ctx);
            long newProductIndex = GetterUtil.getLong(ctx.getStringValue("newProductIndex"));
            long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
            // Check if new plan exists
            PlanLocalServiceUtil.getPlan(newProductIndex);
            //
            CanceledInventoriesThreadLocal.setOperationName(PipelineOperationsConstants.SWITCHPRODUCTEOP);
            //
            CanceledBankInstancesThreadLocal.setOperationName(PipelineOperationsConstants.SWITCHPRODUCTEOP);
            CanceledBankInstancesThreadLocal.createBankInstancesList(subscriberIndex);
            //
            //
            CanceledServiceOptionThreadLocal.setOperationName(PipelineOperationsConstants.SWITCHPRODUCTEOP);
            CanceledServiceOptionThreadLocal.createServiceOptionList(subscriberIndex);
            //
            SwitchProductOnExpiryUtil switchProductOnExpiryUtil = SwitchProductOnExpiryUtil.getInstance();
            switchProductOnExpiryUtil.resetSwitchPlanRequestAndProductAssociation(ctx);
            List<ServicesTransactions> serviceTxns = switchProductOnExpiryUtil.fetchServicesTransactionsOfUser(ctx);
            logger_.info(serviceTxns.size() + "services transactions found");
            Map<String, String> serviceOptionIndexMap = new HashMap<String, String>();
            for (ServicesTransactions serviceTxn : serviceTxns)
            {
                serviceOptionIndexMap.put(String.valueOf(serviceTxn.getServiceOptionIndex()), String.valueOf(serviceTxn.getServiceIndex()));
                if (switchProductOnExpiryUtil.isAssociatedWithNewProduct(serviceTxn, newProductIndex))
                {
                    logger_.debug("serviceTransaction with serviceoptionIndex " + serviceTxn.getServiceOptionIndex() + " will get renewed");
                    delegateResponse = switchProductOnExpiryUtil.renewService(serviceTxn, ctx);
                }
                else
                {
                    logger_.debug("serviceTransaction with serviceoptionIndex " + serviceTxn.getServiceOptionIndex() + " will get cancelled");
                    delegateResponse = switchProductOnExpiryUtil.cancelService(serviceTxn, ctx);
                }
                if (delegateResponse.getStatusCode() != 0)
                {
                    return delegateResponse;
                }
            }
            logger_.debug("no of entries in serviceOptionIndexMap : " + serviceOptionIndexMap.size());
            delegateResponse = switchProductOnExpiryUtil.checkForPurchaseService(newProductIndex, serviceOptionIndexMap, ctx);
            // CanceledBankInstancesThreadLocal.removeBankInstances(subscriberIndex);
            // CanceledServiceOptionThreadLocal.removeServiceOption(subscriberIndex);
        }
        catch (NoSuchPlanException e)
        {
            logger_.error("Error occurred while setting the plan : " + e.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_SUCH_PLAN_EXIST);
        }
        catch (PortalException | SystemException | AlepoRollBackException | NumberFormatException e)
        {
            logger_.error("Error occurred while setting the plan : " + e.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error occurred while setting the plan : " + e.getMessage());
            delegateResponse.setStatus(ctx.getOperationCode(), e);
        }
        return delegateResponse;
    }
}
