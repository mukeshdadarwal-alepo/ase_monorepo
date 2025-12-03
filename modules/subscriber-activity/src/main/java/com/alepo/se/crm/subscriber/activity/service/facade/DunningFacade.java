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
import com.alepo.se.utils.PipelineOperationsConstants;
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
 * The DunningFacade class provides an interface for managing dunning processes. It
 * encapsulates the logic required to execute dunning actions on subscribers and ensures
 * that all dunning operations are performed consistently and reliably.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DunningFacade
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Retrieves the singleton instance of the DunningFacade class. This method provides a
     * global point of access to the DunningFacade object.
     *
     * @return The singleton instance of the DunningFacade.
     *
     * @AIGeneratedComment.
     */
    public static DunningFacade getInstance()
    {
        return new DunningFacade();
    }


    /**
     * Processes the dunning actions for a given subscriber within a delegate context.
     * This method is responsible for determining which actions to take based on the
     * subscriber's status and the specified type.
     *
     * @param ctx The delegate context in which the dunning actions are processed.
     * @param type The type of dunning action to be processed.
     * @param subscriber The subscriber object representing the individual undergoing
     *            dunning.
     *
     * @AIGeneratedComment.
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
        if (PipelineOperationsConstants.SUSPENDDUNNING.equalsIgnoreCase(ctx.getOperationCode()))
        {
            subscriber.setDunningActionStatus(DunningActionStatus.SUSPENDDUNNING.getIntValue());
            return;
        }
        if (PipelineOperationsConstants.RESUMEDUNNING.equalsIgnoreCase(ctx.getOperationCode()))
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
                    // SER-4867: On performing post amount credit operation of the entire
                    // due amount for a customer, the customer is moved out of Dunning but
                    // account status remains 'DUNNING' on customer 360 page, so don't
                    // activate subscriber when revokeSuspention operation is invoked and
                    // for other operation like revokeAllSuspention and removeDunning
                    // activate the subscriber
                    if (!PipelineOperationsConstants.REVOKESUSPENTION.equalsIgnoreCase(ctx.getOperationCode()))
                    {
                        subscriber.unsuspendSubscriber();
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                    }
                }
                if (PipelineOperationsConstants.REMOVEDUNNING.equalsIgnoreCase(ctx.getOperationCode()))
                {
                    subscriber.setDunningActionStatus(DunningActionStatus.REMOVEDUNNING.getIntValue());
                }
                else if (PipelineOperationsConstants.REVOKESUSPENDDUNNING.equalsIgnoreCase(ctx.getOperationCode()))
                {
                    subscriber.setDunningActionStatus(DunningActionStatus.REVOKESUSNPENDDUNNING.getIntValue());
                }
                else if (PipelineOperationsConstants.REVOKEDUNNING.equalsIgnoreCase(ctx.getOperationCode()))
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
     * Executes dunning actions on a subscriber based on the subscription type, action
     * type, and current date. It processes dunning actions such as sending reminders,
     * suspending services, or terminating accounts. The method uses the service
     * transaction index to track the transaction and operates within a given delegate
     * context.
     *
     * @param subscriber The subscriber on whom the dunning actions are to be performed.
     * @param SubscriptionType The type of subscription the subscriber holds.
     * @param type The type of dunning action to be executed.
     * @param dunningAction The specific dunning action to take.
     * @param currentDate The current date for timestamping the action.
     * @param serviceTransactionIndex An index for tracking the service transaction.
     * @param ctx The delegate context in which the method operates.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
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
