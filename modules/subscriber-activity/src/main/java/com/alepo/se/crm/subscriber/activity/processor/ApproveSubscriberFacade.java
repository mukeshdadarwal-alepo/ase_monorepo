package com.alepo.se.crm.subscriber.activity.processor;

import java.util.ArrayList;
import java.util.List;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class ApproveSubscriberFacade
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public static ApproveSubscriberFacade getInstance()
    {
        return new ApproveSubscriberFacade();
    }


    public void approveSubscriber(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        SubscriberLocalServiceUtil.apporveSubscriber(subscriber);
    }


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


    public void approveServices(DelegateContext ctx, Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> activeServiceTransactions = new ArrayList<ServicesTransactions>();
        activeServiceTransactions = ServicesTransactionsLocalServiceUtil.getServicesOfSubscriber(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex());
        logger_.info("Fetching activated services list of subscriber, size for list is  " + activeServiceTransactions.size());
        for (ServicesTransactions serviceTransaction : activeServiceTransactions)
        {
            approveService(serviceTransaction, subscriber);
        }
    }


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


    public void startOnFirstConnect(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        logger_.info("Renew service for unapproved/notStarted user");
        ServicesTransactionsLocalServiceUtil.startOnFirstConnect(serviceTransaction, subscriber);
        ServiceBankFacade.getInstance().allocatedServiceBank(serviceTransaction, serviceTransaction.fetchServiceOption());
        logger_.info("updated serviceTransactions:: " + serviceTransaction.toString());
    }
	
}
