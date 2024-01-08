package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.processor.utils.SwitchProductOnExpiryUtil;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.threadlocal.CanceledServiceOptionThreadLocal;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * This processor will perform switchPlan of the requested user
 * 
 * @author hussain.rana
 *
 */
public class SwitchProductEndOfPeriodProcessor extends RequestProcessor
{

    public SwitchProductEndOfPeriodProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            SubscriberUtil.addSubscriberInContext(ctx);
            long newProductIndex = GetterUtil.getLong(ctx.getStringValue("newProductIndex"));
            long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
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
        catch (PortalException | SystemException | AlepoRollBackException | NumberFormatException e)
        {
            logger_.debug(e.getCause());
            delegateResponse = getNewResponseObject();
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_FAILED_TO_PROCESS_OPERATION);
        }
        catch (AlepoCustomException e)
        {
            logger_.debug(e.getCause());
            delegateResponse = getNewResponseObject();
            delegateResponse.setStatus(e);
        }
        return delegateResponse;
    }
}
