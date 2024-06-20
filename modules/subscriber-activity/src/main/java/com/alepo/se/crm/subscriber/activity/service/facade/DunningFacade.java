package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.DunningActionStatus;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;
import java.util.StringJoiner;

import org.apache.commons.lang.StringUtils;


/**
 * This class is DMS Service facade which performs DMS action.
 * 
 * @author alepo
 */
public class DunningFacade
{

    /** The logger. */
    private final Log logger = LogFactoryUtil.getLog(this.getClass());


    public static DunningFacade getInstance()
    {
        return new DunningFacade();
    }


    /**
     * Processes request coming from dms server.
     * 
     * @param ctx the ctx
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void processDunningActions(DelegateContext ctx, String type, Subscriber subscriber)
            throws SystemException, PortalException, AlepoRollBackException
    {
        logger.debug("called processDunningActions for:" + subscriber.getSubscriberId());
        if (StringUtils.isNotBlank(type) && type.equalsIgnoreCase("payment"))
        {
            if (subscriber != null && subscriber.getAccountStatus() == SubscriberState.DUNNING.getIntValue() && ctx.containsKey("transactionType")
                    && !"Debit".equalsIgnoreCase(ctx.getStringValue("transactionType")))
            {
                ctx.setValue("callMethod", "postPayment");
            }
            logger.debug("type = " + type);
            return;
        }
        if (ctx.getOperationCode().equalsIgnoreCase("suspendDunning"))
        {
            subscriber.setDunningActionStatus(DunningActionStatus.SUSPENDDUNNING.getIntValue());
            return;
        }
        if (ctx.getOperationCode().equalsIgnoreCase("resumeDunning"))
        {
            subscriber.setDunningActionStatus(DunningActionStatus.RESUMEDUNNING.getIntValue());
            return;
        }
        if (!ctx.containsKey("subscriptionTag") || (ctx.containsKey("subscriptionTag")
                && (GetterUtil.getString(String.valueOf(ctx.getValue("subscriptionTag"))).equalsIgnoreCase("ALL"))))
        {
            logger.debug("called with no subscriptionTag");
            if (type.equalsIgnoreCase("RevokeDunning") || type.equalsIgnoreCase("RemoveDunning"))
            {
                ServicesTransactionsLocalServiceUtil.unSuspendSubscriberActionServices(subscriber,
                        GetterUtil.getString(String.valueOf(ctx.getValue("action"))));
                if (type.equalsIgnoreCase("RemoveDunning"))
                {
                    // SER-4867:On performing post amount credit operation of the
                    // entire due amount on a customer, the customer is moved out of
                    // Dunning but account status remains 'DUNNING' on customer 360
                    // page
                    // so don't activate subscriber when revokeSuspention pipeline
                    // operation
                    // and for other operation like revokeAllSuspention and removeDunning
                    // activate subscriber
                    if (!ctx.getOperationCode().equalsIgnoreCase("revokeSuspention"))
                    {
                        subscriber.unsuspendSubscriber();
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                    }
                }
                if (ctx.getOperationCode().equalsIgnoreCase("removeDunning"))
                {
                    subscriber.setDunningActionStatus(DunningActionStatus.REMOVEDUNNING.getIntValue());
                }
                else if (ctx.getOperationCode().equalsIgnoreCase("revokeSuspendDunning"))
                {
                    subscriber.setDunningActionStatus(DunningActionStatus.REVOKESUSNPENDDUNNING.getIntValue());
                }
                else if (ctx.getOperationCode().equalsIgnoreCase("revokeDunning"))
                {
                    subscriber.setDunningActionStatus(DunningActionStatus.REVOKEDUNNING.getIntValue());
                }
            }
            else if (type.equalsIgnoreCase("serviceDeactivation"))
            {
                StringJoiner serviceName = new StringJoiner(",");
                StringJoiner serviceOptionName = new StringJoiner(",");
                long serviceTransactionIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("serviceTransactionIndex")), 0);
                if (serviceTransactionIndex != 0)
                {
                    ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                    String dunningAction = GetterUtil.getString(String.valueOf(ctx.getValue("action")));
                    if (dunningAction.equalsIgnoreCase("Incoming Barred"))
                    {
                        serviceTransaction.setInputData20("IncomingBarred");
                        logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                        serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                    }
                    else if (dunningAction.equalsIgnoreCase("Outgoing Barred"))
                    {
                        logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                        serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                        serviceTransaction.setInputData21("OutgoingBarred");
                        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                    }
                    else
                    {
                        ServicesTransactionsLocalServiceUtil.suspendService(serviceTransaction, ctx.getDateStamp());
                    }
                    long ServiceIndex = serviceTransaction.getServiceIndex();
                    Services services = ServicesLocalServiceUtil.getServices(ServiceIndex);
                    serviceName.add(String.valueOf(services.getServiceName()));
                    long ServiceOptionIndex = serviceTransaction.getServiceOptionIndex();
                    ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
                    serviceOptionName.add(String.valueOf(ServiceOptions.getServiceOptionName()));
                }
                else
                {
                    ServicesTransactionsLocalServiceUtil.suspendSubscriberActionServices(subscriber,
                            GetterUtil.getString(String.valueOf(ctx.getValue("action"))), ctx.getDateStamp(), serviceName, serviceOptionName);
                }
                ctx.setValue("serviceName", String.valueOf(serviceName));
                ctx.setValue("serviceOptionName", String.valueOf(serviceOptionName));
            }
            else
            {
                dunningActions(subscriber, null, type, null, ctx.getDateStamp(), 0, ctx);
            }
        }
        else
        {
            logger.debug("called with  subscriptionTag");
            if (type.equalsIgnoreCase("RemoveDunning"))
            {
                if (ctx.containsKey("action"))
                {
                    String action = GetterUtil.getString(String.valueOf(ctx.getValue("action")));
                    String subscriptionTag = GetterUtil.getString(String.valueOf(ctx.getValue("subscriptionTag")));
                    dunningActions(subscriber, subscriptionTag, type, action, ctx.getDateStamp(), 0, ctx);
                }
                else
                {
                    logger.debug("Action Not Found");
                }
            }
            else if (type.equalsIgnoreCase("serviceDeactivation"))
            {
                if (ctx.containsKey("action"))
                {
                    String action = GetterUtil.getString(String.valueOf(ctx.getValue("action")));
                    String subscriptionTag = GetterUtil.getString(String.valueOf(ctx.getValue("subscriptionTag")));
                    long serviceTransactionIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("serviceTransactionIndex")), 0);
                    dunningActions(subscriber, subscriptionTag, type, action, ctx.getDateStamp(), serviceTransactionIndex, ctx);
                }
                else
                {
                    logger.debug("Action Not Found");
                }
            }
        }
    }


    /**
     * Perform DMS actions on individual services.
     * 
     * @param subscriber
     * @throws SystemException
     * @throws PortalException
     */
    public void dunningActions(Subscriber subscriber, String SubscriptionType, String type, String dunningAction, Date currentDate,
            long serviceTransactionIndex, DelegateContext ctx) throws SystemException, PortalException, AlepoRollBackException
    {
        if (type.equalsIgnoreCase("dunning") && subscriber.getAccountStatus() != SubscriberState.BLOCKED.getIntValue()
                && subscriber.getAccountStatus() != SubscriberState.FREEZE.getIntValue())
        {
            logger.debug("setting dunning status");
            SubscriberLocalServiceUtil.setDunningStatus(subscriber);
        }
        else
        {
            StringJoiner serviceName = new StringJoiner(",");
            StringJoiner serviceOptionName = new StringJoiner(",");
            if (serviceTransactionIndex != 0)
            {
                if (type.equalsIgnoreCase("serviceDeactivation"))
                {
                    ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                    if (serviceTransaction.getState() != ServiceState.SUSPENDED.getIntValue())
                    {
                        if (dunningAction.equalsIgnoreCase("Incoming Barred"))
                        {
                            serviceTransaction.setInputData20("IncomingBarred");
                            logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                            serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                        }
                        else if (dunningAction.equalsIgnoreCase("Outgoing Barred"))
                        {
                            logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                            serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                            serviceTransaction.setInputData21("OutgoingBarred");
                            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                        }
                        else if (dunningAction.equalsIgnoreCase("Service Suspension"))
                        {
                            ServicesTransactionsLocalServiceUtil.suspendService(serviceTransaction, null);
                        }
                        long ServiceIndex = serviceTransaction.getServiceIndex();
                        Services services = ServicesLocalServiceUtil.getServices(ServiceIndex);
                        serviceName.add(String.valueOf(services.getServiceName()));
                        long ServiceOptionIndex = serviceTransaction.getServiceOptionIndex();
                        ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
                        serviceOptionName.add(String.valueOf(ServiceOptions.getServiceOptionName()));
                    }
                    else
                    {
                        logger.debug("service is already suspended :" + serviceTransaction.getServiceTransactionIndex());
                    }
                }
            }
            else
            {
                List<ServicesTransactions> serviceTransactions = ServicesTransactionsLocalServiceUtil
                        .getSubscriberNonCancelServices(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
                for (ServicesTransactions serviceTransaction : serviceTransactions)
                {
                    logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                    if (ServicesLocalServiceUtil.isSubscriptionTypePresent(serviceTransaction.getServiceIndex(), SubscriptionType))
                    {
                        if (type.equalsIgnoreCase("RevokeDunning") || type.equalsIgnoreCase("RemoveDunning"))
                        {
                            if (dunningAction.equalsIgnoreCase("Incoming Barred"))
                            {
                                logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                                // serviceTransaction.setState(ServiceState.SUSPENDED.getIntValue());
                                // // serviceTransaction.setSuspendDate(suspendDate);
                                serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
                                serviceTransaction.setInputData20("");
                                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                            }
                            else if (dunningAction.equalsIgnoreCase("Outgoing Barred"))
                            {
                                logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                                serviceTransaction.setState(ServiceState.ACTIVE.getIntValue()); // serviceTransaction.setSuspendDate(suspendDate);
                                serviceTransaction.setInputData21("");
                                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                            }
                            else if (dunningAction.equalsIgnoreCase("Service Suspension"))
                            {
                                serviceTransaction.setInputData20("");
                                serviceTransaction.setInputData21("");
                                ServicesTransactionsLocalServiceUtil.unSuspendService(serviceTransaction);
                            }
                        }
                        else if (type.equalsIgnoreCase("serviceDeactivation"))
                        {
                            if (serviceTransaction.getState() != ServiceState.SUSPENDED.getIntValue())
                            {
                                if (dunningAction.equalsIgnoreCase("Incoming Barred"))
                                {
                                    serviceTransaction.setInputData20("IncomingBarred");
                                    logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                                    serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                                    ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                                }
                                else if (dunningAction.equalsIgnoreCase("Outgoing Barred"))
                                {
                                    logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                                    serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                                    serviceTransaction.setInputData21("OutgoingBarred");
                                    ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
                                }
                                else if (dunningAction.equalsIgnoreCase("Service Suspension"))
                                {
                                    ServicesTransactionsLocalServiceUtil.suspendService(serviceTransaction, null);
                                }
                                long ServiceIndex = serviceTransaction.getServiceIndex();
                                Services services = ServicesLocalServiceUtil.getServices(ServiceIndex);
                                serviceName.add(String.valueOf(services.getServiceName()));
                                long ServiceOptionIndex = serviceTransaction.getServiceOptionIndex();
                                ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
                                serviceOptionName.add(String.valueOf(ServiceOptions.getServiceOptionName()));
                            }
                            else
                            {
                                logger.debug("service is already suspended :" + serviceTransaction.getServiceTransactionIndex());
                            }
                        }
                    }
                }
            }
            ctx.setValue("serviceName", String.valueOf(serviceName));
            ctx.setValue("serviceOptionName", String.valueOf(serviceOptionName));
        }
    }
}
