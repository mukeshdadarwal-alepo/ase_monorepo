package com.alepo.se.crm.subscriber.activity.processor.switchproduct;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.osgi.service.component.annotations.Component;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.crm.subscriber.enums.SwitchProductConfigEOPConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.processor.SubscriberUtil;
import com.alepo.se.crm.subscriber.activity.processor.utils.ServiceConfigEOPConversionUtil;
import com.alepo.se.crm.subscriber.activity.processor.utils.SwitchProductOnExpiryUtil;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.subscriber.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.subscriber.threadlocal.CanceledServiceOptionThreadLocal;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


@Component(service = RequestProcessorAbstract.class)
public class SwitchProductConfigEndOfPeriodProcessor extends RequestProcessor
{

    private static final Log LOGGER = LogFactoryUtil.getLog(SwitchProductConfigEndOfPeriodProcessor.class);


    public SwitchProductConfigEndOfPeriodProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        createContextForProcessing(ctx);
        if (ctx.containsKey("cancelEOPRequest") && ctx.getStringValue("cancelEOPRequest").equalsIgnoreCase("true"))
        {
            return processEOPCancelRequest(ctx);
        }
        return processEOPPurchaseAndRenewRequest(ctx);
    }


    private void createContextForProcessing(DelegateContext ctx)
    {
        SubscriberUtil.addSubscriberInContext(ctx);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        initializeThreadLocals((long) subscriber.getSubscriberIndex());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        long newProductIndex = subscriberDetail.getNewPlanIndex();
        if (!ctx.containsKey("newProductIndex"))
        {
            ctx.setValue("newProductIndex", Long.valueOf(newProductIndex));
        }
        if (!ctx.containsKey("productIndex"))
        {
            ctx.setValue("productIndex", Long.valueOf(subscriber.getPIndex()));
        }
    }


    private DelegateResponse processEOPCancelRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        try
        {
            HashSet<Long> switchProductConfigSet = new HashSet<Long>();
            long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
            List<SwitchProductConfigEOP> cancelServiceTxns = SwitchProductConfigEOPLocalServiceUtil
                    .getSwitchProductConfigEOPsByUserIndexAndOperationType(subscriberIndex, SwitchProductConfigEOPConstants.cancelOperationType);
            SwitchProductOnExpiryUtil switchProductOnExpiryUtil = SwitchProductOnExpiryUtil.getInstance();
            for (SwitchProductConfigEOP cancelServiceTxn : cancelServiceTxns)
            {
                List<SwitchProductConfigEOPDetails> serviceTxns = SwitchProductConfigEOPDetailsLocalServiceUtil
                        .getByPlanChangeRequest(cancelServiceTxn.getPlanChangeRequestIndex());
                switchProductConfigSet.add(cancelServiceTxn.getPlanChangeRequestIndex());
                for (SwitchProductConfigEOPDetails serviceTxn : serviceTxns)
                {
                    LOGGER.info(" services transactions found for cancelation" + serviceTxn.getServiceTransactionIndex());
                    delegateResponse = switchProductOnExpiryUtil.cancelService(getServicesTransactions(serviceTxn), ctx);
                }
                deleteSwitchProductConfigRecords(delegateResponse, ctx, serviceTxns);
            }
            List<SwitchProductConfigEOPDetails> serviceTxns = SwitchProductConfigEOPDetailsLocalServiceUtil
                    .getByUserIndexAndCommandState(subscriberIndex, 1);
            LOGGER.info(serviceTxns.size() + " services transactions found for cancelation");
            for (SwitchProductConfigEOPDetails serviceTxn : serviceTxns)
            {
                if (!switchProductConfigSet.contains(serviceTxn.getPlanChangeRequestIndex()))
                {
                    String query = SqlQueriesUtil.getInstance().getQuery("CANCEL_EOP_SERVICE_UPDATE");
                    query = query + serviceTxn.getServiceTransactionIndex();
                    LOGGER.info("Query to cancel service transaction: " + query);
                    CustomQueryLocalServiceUtil.queryExecute(query, null);
                    LOGGER.debug("serviceTransaction with serviceoptionIndex " + serviceTxn.getServiceOptionIndex() + " will get cancelled");
                }
            }
            delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to process EOP service cacellation", e);
            delegateResponse = createErrorResponse(ctx);
        }
        return delegateResponse;
    }


    private DelegateResponse processEOPPurchaseAndRenewRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        long newProductIndex = GetterUtil.getLong(ctx.getStringValue("newProductIndex"));
        long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        try
        {
            SwitchProductOnExpiryUtil switchProductOnExpiryUtil = SwitchProductOnExpiryUtil.getInstance();
            switchProductOnExpiryUtil.resetSwitchPlanRequestAndProductAssociation(ctx);
            List<SwitchProductConfigEOPDetails> serviceTxns = SwitchProductConfigEOPDetailsLocalServiceUtil.getByUserIndex(subscriberIndex);
            LOGGER.info(serviceTxns.size() + " services transactions found");
            Map<String, String> serviceOptionIndexMap = new HashMap<>();
            for (SwitchProductConfigEOPDetails serviceTxn : serviceTxns)
            {
                if (serviceTxn.getCommandState() == 0)
                {
                    LOGGER.debug("serviceTransaction with serviceoptionIndex " + serviceTxn.getServiceOptionIndex() + " will get purchased");
                    serviceOptionIndexMap.put(String.valueOf(serviceTxn.getServiceOptionIndex()), String.valueOf(serviceTxn.getServiceIndex()));
                    delegateResponse.setStatusKey(ctx.getOperationCode(), "SUCCESS", new String[0]);
                }
                else if (serviceTxn.getCommandState() == 1)
                {
                    LOGGER.debug("serviceTransaction with serviceoptionIndex " + serviceTxn.getServiceOptionIndex() + " will get cancelled");
                    delegateResponse = switchProductOnExpiryUtil.cancelService(getServicesTransactions(serviceTxn), ctx);
                }
                else if (serviceTxn.getCommandState() == 2)
                {
                    if (isAssociatedWithNewProduct(serviceTxn.getServiceIndex(), serviceTxn.getServiceOptionIndex(), newProductIndex))
                    {
                        LOGGER.debug("serviceTransaction with serviceoptionIndex " + serviceTxn.getServiceOptionIndex() + " will get renewed");
                        delegateResponse = switchProductOnExpiryUtil.renewService(getServicesTransactions(serviceTxn), ctx);
                    }
                }
                if (delegateResponse.getStatusCode() != 0)
                {
                    LOGGER.info(" error in processing EOP request ");
                    return delegateResponse;
                }
            }
            LOGGER.info(" total services to be purchased : " + serviceOptionIndexMap.size() + " for new product index : " + newProductIndex);
            if (serviceOptionIndexMap.size() > 0)
            {
                delegateResponse = checkForPurchaseService(newProductIndex, serviceOptionIndexMap, ctx);
            }
            deleteSwitchProductConfigRecords(delegateResponse, ctx, serviceTxns);
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to process EOP request", e);
            delegateResponse = createErrorResponse(ctx);
        }
        return delegateResponse;
    }


    public DelegateResponse deleteSwitchProductConfigRecords(DelegateResponse delegateResponse, DelegateContext ctx,
            List<SwitchProductConfigEOPDetails> serviceTxns)
    {
        if (delegateResponse.getStatusCode() == 0)
        {
            ServiceConfigEOPConversionUtil.getInstance(ctx.getOperationCode()).removeServiceEOPConfig(serviceTxns);
        }
        return delegateResponse;
    }


    public DelegateResponse checkForPurchaseService(long newProductIndex, Map<String, String> serviceOptionIndexMap, DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        List<PlanServiceOptions> planServiceOptList = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptionsListByPlan(newProductIndex);
        for (PlanServiceOptions planServiceOption : planServiceOptList)
        {
            if (serviceOptionIndexMap.containsKey(String.valueOf(planServiceOption.getServiceOptionIndex())))
            {
                ServiceOptions serOpt = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(planServiceOption.getServiceOptionIndex()));
                LOGGER.info("serviceOption with serviceoptionIndex " + planServiceOption.getServiceOptionIndex() + " will get purchased");
                response = SwitchProductOnExpiryUtil.getInstance().purchaseService(serOpt, ctx);
                if (response.getStatusCode().longValue() != 0L)
                    return response;
            }
        }
        try
        {
            SwitchProductEOPFacade.getInstance().planSwitchRollOver(ctx);
        }
        catch (AlepoCustomException | AlepoRollBackException e)
        {
            e.printStackTrace();
        }
        response.setStatusKey(ctx.getOperationCode(), "SUCCESS", new String[0]);
        return response;
    }


    private void initializeThreadLocals(long subscriberIndex)
    {
        CanceledInventoriesThreadLocal.setOperationName(PipelineOperationsConstants.SWITCHPRODUCTEOP);
        CanceledServiceOptionThreadLocal.setOperationName(PipelineOperationsConstants.SWITCHPRODUCTEOP);
        CanceledServiceOptionThreadLocal.createServiceOptionList(Long.valueOf(subscriberIndex));
        CanceledBankInstancesThreadLocal.setOperationName(PipelineOperationsConstants.SWITCHPRODUCTEOP);
        CanceledBankInstancesThreadLocal.createBankInstancesList(subscriberIndex);
    }


    private ServicesTransactions getServicesTransactions(SwitchProductConfigEOPDetails serviceTxn) throws PortalException, SystemException
    {
        return ServicesTransactionsLocalServiceUtil.getServicesTransactions(Long.valueOf(serviceTxn.getServiceTransactionIndex()));
    }


    private boolean isAssociatedWithNewProduct(long serviceTxnIndex, long serviceOptionIndex, long newProductIndex)
    {
        try
        {
            PlanServiceOptionsLocalServiceUtil.getPlanServiceOptions(newProductIndex, serviceTxnIndex, serviceOptionIndex);
            return true;
        }
        catch (Exception e)
        {
            return false;
        }
    }


    private DelegateResponse createErrorResponse(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_INTERNAL_ERROR_IN_PROCESSING_REQUEST, new String[0]);
        return response;
    }
}
