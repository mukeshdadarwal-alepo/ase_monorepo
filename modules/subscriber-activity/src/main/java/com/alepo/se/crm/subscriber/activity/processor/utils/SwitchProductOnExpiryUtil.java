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


/**
 * The SwitchProductOnExpiryUtil class provides utility functions to handle product
 * switching upon expiry.
 *
 * It includes methods to determine if a product is due for expiry and to initiate the
 * switch to a new product as defined by business rules. This class is typically used in
 * subscription-based services where products or services need to be automatically
 * switched or renewed upon reaching their expiry date.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SwitchProductOnExpiryUtil
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Provides a singleton instance of the SwitchProductOnExpiryUtil class. This method
     * ensures that only one instance of the utility class is used throughout the
     * application.
     *
     * @return The singleton instance of the SwitchProductOnExpiryUtil class.
     *
     * @AIGeneratedComment.
     */
    public static SwitchProductOnExpiryUtil getInstance()
    {
        return new SwitchProductOnExpiryUtil();
    }


    /**
     * Checks the eligibility for purchasing a service based on the new product index and
     * service options. This method evaluates the conditions and generates a response
     * indicating if the purchase can proceed.
     *
     * @param newProductIndex The index of the new product to check for purchase
     *            eligibility.
     * @param serviceOptionIndexMap A map containing service options to be considered in
     *            the eligibility check.
     * @param ctx The delegate context with additional information for the check.
     * @return A DelegateResponse indicating the eligibility for purchase.
     *
     * @AIGeneratedComment.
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
     * Resets the switch plan request and associated product information within the given
     * delegate context. This method is typically called to clear the state after a switch
     * plan operation has been completed or aborted.
     *
     * @param ctx The delegate context whose switch plan and product association are to be
     *            reset.
     *
     * @AIGeneratedComment.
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
     * Processes the purchase of a service based on the provided service options and
     * context. This method is responsible for handling the purchase transaction and
     * generating a response.
     *
     * @param serOpt The service options containing the details of the service to
     *            purchase.
     * @param ctx The delegate context with additional information for the purchase
     *            process.
     * @return A DelegateResponse indicating the result of the purchase operation.
     *
     * @AIGeneratedComment.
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
     * Cancels a service based on the provided service transaction and context. This
     * method is responsible for handling the cancellation process and generating a
     * response.
     *
     * @param serviceTxn The service transaction representing the service to cancel.
     * @param ctx The delegate context with additional information for the cancellation
     *            process.
     * @return A DelegateResponse indicating the result of the cancellation operation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse cancelService(ServicesTransactions serviceTxn, DelegateContext ctx)
    {
        DelegateContext context = prepareContext(serviceTxn, ctx);
        return SwitchProductEOPFacade.getInstance().cancelServiceEOP(context);
    }


    /**
     * Processes the renewal of a service based on the provided service transaction and
     * context. This method may throw a SystemException if there is an issue with the
     * system during the renewal process.
     *
     * @param serviceTxn The service transaction representing the service to renew.
     * @param ctx The delegate context with additional information for the renewal
     *            process.
     * @return A DelegateResponse indicating the result of the renewal operation.
     * @throws SystemException If a system-level error occurs during the renewal.
     *
     * @AIGeneratedComment.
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


    /**
     * Checks if the service banks are available for a given service transaction. This is
     * a private method used internally to validate the availability of resources.
     *
     * @param serviceTxn The service transaction to check for bank availability.
     * @return True if service banks are available, false otherwise.
     * @throws SystemException If a system-level error occurs during the check.
     *
     * @AIGeneratedComment.
     */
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
     * Prepares and returns an updated delegate context for the given service transaction.
     * This may involve setting specific attributes or state information in the context
     * based on the transaction.
     *
     * @param serviceTxn The service transaction for which the context is to be prepared.
     * @param context The existing delegate context to be updated.
     * @return The updated DelegateContext object.
     *
     * @AIGeneratedComment.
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
     * Checks if a given service transaction is associated with a new product identified
     * by its index.
     *
     * @param serviceTxn The service transaction to check.
     * @param newProductIdex The index of the new product to check against.
     * @return True if the service transaction is associated with the new product, false
     *         otherwise.
     *
     * @AIGeneratedComment.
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
     * Retrieves a list of service transactions associated with the user from the given
     * delegate context. This method may throw exceptions if there are issues accessing
     * the portal or system resources.
     *
     * @param ctx The delegate context containing user and environment data.
     * @return A list of ServicesTransactions objects for the user.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> fetchServicesTransactionsOfUser(DelegateContext ctx) throws PortalException, SystemException
    {
        long subscriberIndex = GetterUtil.getLong(ctx.getStringValue("subscriberIndex"));
        long productIndex = GetterUtil.getLong(ctx.getStringValue("productIndex"));
        return ServicesTransactionsLocalServiceUtil.getActiveServiceTxnsOfSubscriberNotFixedValidity(subscriberIndex, productIndex);
    }
}
