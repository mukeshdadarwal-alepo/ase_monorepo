package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.processor.bonusPoint.RewardPointUtils;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * The ApproveSubscriberFacade class provides a facade pattern implementation for managing
 * subscriber approvals.
 *
 * This class encapsulates the complex logic of subscriber service approvals and provides
 * a simplified interface to the rest of the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ApproveSubscriberFacade
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Retrieves the singleton instance of the ApproveSubscriberFacade.
     *
     * @return The singleton instance of the ApproveSubscriberFacade.
     *
     * @AIGeneratedComment.
     */
    public static ApproveSubscriberFacade getInstance()
    {
        return new ApproveSubscriberFacade();
    }


    /**
     * Grants approval to a subscriber, enabling them to use services.
     *
     * @param subscriber The subscriber to approve.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void approveSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriberLocalServiceUtil.apporveSubscriber(subscriber);
    }


    /**
     * Handles the initiation of services for a subscriber on their first connection.
     *
     * @param subscriber The subscriber whose first connection is being handled.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void startOnFirstConnect(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriberLocalServiceUtil.startOnFirstConnect(subscriber);
        List<ServicesTransactions> pendingServicesTransactionList = ServicesTransactionsLocalServiceUtil
                .getServicesOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        logger_.info("fetching activated services list of subscriber, size for list is  " + pendingServicesTransactionList.size());
        for (ServicesTransactions serviceTransaction : pendingServicesTransactionList)
        {
            startOnFirstConnect(serviceTransaction, subscriber);
        }
    }


    /**
     * Approves all pending services for a subscriber within a given context.
     *
     * @param ctx The delegate context in which service approvals are processed.
     * @param subscriber The subscriber whose services are to be approved.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If there is an error that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void approveServices(DelegateContext ctx, Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> activeServiceTransactions = new ArrayList<ServicesTransactions>();
        activeServiceTransactions = ServicesTransactionsLocalServiceUtil.getServicesOfSubscriber(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex());
        List<Long> ServiceOptionIndexList = new ArrayList<>();
        long bonusPoint = 0;
        logger_.info("Fetching activated services list of subscriber, size for list is  " + activeServiceTransactions.size());
        for (ServicesTransactions serviceTransaction : activeServiceTransactions)
        {
            approveService(serviceTransaction, subscriber);
            long optionIndex = (long) serviceTransaction.getServiceOptionIndex();
            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(optionIndex);
            if (serviceOptions.getRewardPoint() > 0 && serviceTransaction.fetchServiceTransactionState() != ServiceState.PENDING)
            {
                ServiceOptionIndexList.add(optionIndex);
                bonusPoint = bonusPoint + serviceOptions.getRewardPoint();
            }
        }
        if (bonusPoint > 0)
        {
            RewardPointUtils.setRewardPointAndMakeStatement(bonusPoint, subscriber.getSubscriberIndex(), RewardPointUtils.getComments(ctx),
                    ServiceOptionIndexList);
        }
    }


    /**
     * Approves a service transaction for a subscriber, allowing them access to the
     * service.
     *
     * @param serviceTransaction The service transaction to approve.
     * @param subscriber The subscriber for whom the service is approved.
     *
     * @AIGeneratedComment.
     */
    public void approveService(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions approvedServiceTransaction = serviceTransaction;
        logger_.info("Renew service for unapproved/notStarted user");
        approvedServiceTransaction = ServicesTransactionsLocalServiceUtil.approveServiceTransaction(approvedServiceTransaction,
                approvedServiceTransaction.fetchServiceOption(), subscriber);
        logger_.info("updated serviceTransactions:: " + approvedServiceTransaction.toString());
        ServiceBankFacade.getInstance().allocatedServiceBank(approvedServiceTransaction, approvedServiceTransaction.fetchServiceOption());
    }


    /**
     * Initiates service transactions for a subscriber upon their first connection.
     *
     * @param serviceTransaction The service transaction to start.
     * @param subscriber The subscriber for whom the service transaction is to be
     *            initiated.
     *
     * @AIGeneratedComment.
     */
    public void startOnFirstConnect(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        logger_.info("Renew service for unapproved/notStarted user");
        ServicesTransactionsLocalServiceUtil.startOnFirstConnect(serviceTransaction, subscriber);
        ServiceBankFacade.getInstance().allocatedServiceBank(serviceTransaction, serviceTransaction.fetchServiceOption());
        logger_.info("updated serviceTransactions:: " + serviceTransaction.toString());
    }
}
