package com.alepo.se.crm.subscriber.activity.processor.utils;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.PlanServiceOptions;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.PlanServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.switchproduct.SwitchProductEOPFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;


public class SwitchProductOnExpiryUtil
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public static SwitchProductOnExpiryUtil getInstance()
    {
        return new SwitchProductOnExpiryUtil();
    }


    /**
     * This method will check if the serviceoption is prersent in the destination plan and
     * not in source then will do purchase service
     * 
     * @param newProductIndex
     * @param serviceOptionIndexMap
     * @param ctx
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public DelegateResponse checkForPurchaseService(long newProductIndex, Map<String, String> serviceOptionIndexMap, DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException, AlepoRollBackException
    {
        DelegateResponse response = new DelegateResponse();
        List<PlanServiceOptions> planServiceOptList = PlanServiceOptionsLocalServiceUtil.getPlanServiceOptionsListByPlan(newProductIndex);
        for (PlanServiceOptions planServiceOption : planServiceOptList)
        {
            if (!serviceOptionIndexMap.containsKey(String.valueOf(planServiceOption.getServiceOptionIndex())))
            {
                ServiceOptions serOpt = ServiceOptionsLocalServiceUtil.getServiceOptions(planServiceOption.getServiceOptionIndex());
                if (serOpt.getPurchaseOption() == 0)
                {
                    logger_.info("serviceOption with serviceoptionIndex " + planServiceOption.getServiceOptionIndex() + " will get purchased");
                    response = purchaseService(serOpt, ctx);
                    if (response.getStatusCode() != 0)
                    {
                        return response;
                    }
                }
            }
        }
        SwitchProductEOPFacade.getInstance().planSwitchRollOver(ctx);
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * This will reset on switch Plan request and update user profile with the new
     * planIndex
     * 
     * @param ctx
     * @throws PortalException
     * @throws SystemException
     * @throws NumberFormatException
     * @throws AlepoRollBackException
     */
    public void resetSwitchPlanRequestAndProductAssociation(DelegateContext ctx)
            throws PortalException, SystemException, NumberFormatException, AlepoRollBackException
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        subscriberDetail.setOnExpireAction(0);
        subscriberDetail.setNewPlanIndex(0);
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        subscriber.setOldPlanIndex(GetterUtil.getLong(ctx.getStringValue("productIndex")));
        subscriber.setPIndex(GetterUtil.getLong(ctx.getStringValue("newProductIndex")));
        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        ctx.setValue("newObject", subscriber);
    }


    /**
     * purchase the requested service
     * 
     * @param serOpt
     * @param subscriberIndex
     * @return
     */
    public DelegateResponse purchaseService(ServiceOptions serOpt, DelegateContext ctx)
    {
        DelegateContext context = new DelegateContext();
        context.setValue("serviceTransactionIndex", -1);
        context.setValue("serviceIndex", String.valueOf(serOpt.getServiceIndex()));
        context.setValue("serviceOptionIndex", String.valueOf(serOpt.getServiceOptionIndex()));
        context.setValue("subscriberIndex", ctx.getStringValue("subscriberIndex"));
        context.setValue(Subscriber.class.getName(), ctx.getValue(Subscriber.class.getName()));
        context.setValue(SubscriberDetail.class.getName(), ctx.getValue(SubscriberDetail.class.getName()));
        context.setOperationCode(PipelineOperationsConstants.PURCHASESERVICEEOP);
        return SwitchProductEOPFacade.getInstance().purchaseServiceEOP(context);
    }


    /**
     * cancel the requested service
     * 
     * @param serviceTxn
     * @return
     */
    public DelegateResponse cancelService(ServicesTransactions serviceTxn, DelegateContext ctx)
    {
        DelegateContext context = prepareContext(serviceTxn, ctx);
        return SwitchProductEOPFacade.getInstance().cancelServiceEOP(context);
    }


    /**
     * renew the requested serviceOption
     * 
     * @param serviceTxn
     * @param ctx
     * @return
     * @throws SystemException
     */
    public DelegateResponse renewService(ServicesTransactions serviceTxn, DelegateContext ctx) throws SystemException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        if (serviceTxn.getRenewalOptions() != 5 && isServiceBanksAvailable(serviceTxn))
        {
            DelegateContext context = prepareContext(serviceTxn, ctx);
            response = SwitchProductEOPFacade.getInstance().renewService(context);
        }
        if (response.getStatusCode() == 0)
        {
            serviceTxn.setPlanIndex(GetterUtil.getLong(ctx.getStringValue("newProductIndex")));
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTxn);
        }
        return response;
    }


    private boolean isServiceBanksAvailable(ServicesTransactions serviceTxn) throws SystemException
    {
        List<ServiceAllowance> serviceBanks = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceTxn.getServiceOptionIndex());
        if (!serviceBanks.isEmpty())
        {
            return true;
        }
        return false;
    }


    /**
     * @param serviceTxn
     * @return DelegateContext
     */
    public DelegateContext prepareContext(ServicesTransactions serviceTxn, DelegateContext context)
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setValue("serviceTransactionIndex", serviceTxn.getServiceTransactionIndex());
        ctx.setValue("serviceIndex", serviceTxn.getServiceIndex());
        ctx.setValue("serviceOptionIndex", serviceTxn.getServiceOptionIndex());
        ctx.setValue("subscriberIndex", serviceTxn.getUserIndex());
        ctx.setValue(Subscriber.class.getName(), context.getValue(Subscriber.class.getName()));
        ctx.setValue(SubscriberDetail.class.getName(), context.getValue(SubscriberDetail.class.getName()));
        return ctx;
    }


    /**
     * checks if the seviceOption is associated with given product or not
     * 
     * @param serviceTxn
     * @param newProductIdex
     * @return boolean
     */
    public boolean isAssociatedWithNewProduct(ServicesTransactions serviceTxn, long newProductIdex)
    {
        try
        {
            PlanServiceOptionsLocalServiceUtil.getPlanServiceOptions(newProductIdex, serviceTxn.getServiceIndex(),
                    serviceTxn.getServiceOptionIndex());
        }
        catch (NoSuchPlanServiceOptionsException | SystemException e)
        {
            return false;
        }
        return true;
    }


    /**
     * @param ctx
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    public List<ServicesTransactions> fetchServicesTransactionsOfUser(DelegateContext ctx) throws PortalException, SystemException
    {
        long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
        long productIndex = GetterUtil.getLong(ctx.getStringValue("productIndex"));
        return ServicesTransactionsLocalServiceUtil.getActiveServiceTxnsOfSubscriberNotFixedValidity(subscriberIndex, productIndex);
    }
}
