/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserBankLog;


// TODO: Auto-generated Javadoc
/**
 * The Class CloneUserStateUtil creates a copy of different user states i.e subscriber, subscriber detail, transaction, bank instance, bank mapping service transaction instance, inventory list and subscriber bank log list.
 */
public class CloneUserStateUtil 
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(CloneUserStateUtil.class);


    /**
     * Closes the user state.
     * 
     * @param ctx the ctx
     */
    public void closeUserState(DelegateContext ctx)
    {
        logger.debug("CloneUserStateUtil.closeUserState() ------------------------------------------------------------- starts");
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
            ctx.setValue("rollbackTransaction", getMapOfServiceTransaction(subscriber));
            ctx.setValue("rollbackSubscriber", (Subscriber) subscriber.clone());
            ctx.setValue("rollbackSubscriberDetail", (SubscriberDetail) subscriberDetail.clone());
            ctx.setValue("rollbackbankInstance", getRollBackBankInstance(subscriber));
            ctx.setValue("rollbackBankMappingServiceTxnInstance", getBankMappingServiceTxnInstance(subscriber));
            ctx.setValue("rollbackInventoryList", getMapOfInventoryList(subscriber));
            ctx.setValue("rollbackSubsciberBankLogList", getMapOfOldSubsciberBankLog(subscriber));
        }
        catch (Exception e)
        {
            logger.trace("Error in cloning the ctx For rollover ::" +e);
        }
        logger.debug("CloneUserStateUtil.closeUserState() ------------------------------------------------------------- ends");
    }


    /**
     * Returns the bank mapping service transaction instance.
     *
     * @param subscriber the subscriber
     * @return the bank mapping service txn instance
     * @throws SystemException the system exception
     */
    private Map<Long, ServiceTransactionsBankMapping> getBankMappingServiceTxnInstance(Subscriber subscriber) throws SystemException
    {
        Map<Long, ServiceTransactionsBankMapping> mapOfServiceTxnBank = new HashMap<Long, ServiceTransactionsBankMapping>();
        DynamicQuery queyTogetCurrentBank = DynamicQueryFactoryUtil.forClass(BankInstances.class)
                .add(RestrictionsFactoryUtil.eq("crmSystemId", String.valueOf(subscriber.getSubscriberIndex())))
                .add(RestrictionsFactoryUtil.isNotNull("associatedServices")).add(RestrictionsFactoryUtil.ne("associatedServices", ""))
                .setProjection(ProjectionFactoryUtil.property("bankInstanceIndex"));
        DynamicQuery serviceTransactionsBankMappingQuery = DynamicQueryFactoryUtil.forClass(ServiceTransactionsBankMapping.class).add(
                PropertyFactoryUtil.forName("bankInstanceIndex").in(queyTogetCurrentBank));
        List<ServiceTransactionsBankMapping> serviceTransactionsBankMappingList = (List) ServiceTransactionsBankMappingLocalServiceUtil
                .dynamicQuery(serviceTransactionsBankMappingQuery);
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : serviceTransactionsBankMappingList)
        {
            ServiceTransactionsBankMapping clonedServiceTransactionsBankMapping = (ServiceTransactionsBankMapping) serviceTransactionsBankMapping
                    .clone();
            mapOfServiceTxnBank.put(clonedServiceTransactionsBankMapping.getPrimaryKey(), clonedServiceTransactionsBankMapping);
        }
        return mapOfServiceTxnBank;
    }


    /**
     * Returns the map of old user bank log.
     * 
     * @param subscriber the subscriber
     * @return the map of old user bank log
     */
    private Map<Long, UserBankLog> getMapOfOldSubsciberBankLog(Subscriber subscriber)
    {
        Map<Long, UserBankLog> mapOfOldSubsciberBankLog = new HashMap<Long, UserBankLog>();
        List<UserBankLog> userBankLogList = UserBankLogLocalServiceUtil.getAuditBankListOfSubscriber(subscriber);
        for (UserBankLog userBankLog : userBankLogList)
        {
            UserBankLog cloneUserBankLog = (UserBankLog) userBankLog.clone();
            mapOfOldSubsciberBankLog.put(cloneUserBankLog.getPrimaryKey(), cloneUserBankLog);
        }
        return mapOfOldSubsciberBankLog;
    }


    /**
     * Returns the map of rollback inventory list.
     * 
     * @param subscriber the subscriber
     * @return the map of rollback inventory list
     * @throws SystemException the system exception
     */
    private Object getMapOfInventoryList(Subscriber subscriber) throws SystemException
    {
        Map<Long, InventoryRepository> mapOfOldInventory = new HashMap<Long, InventoryRepository>();
        DynamicQuery oldInventoryQuery = DynamicQueryFactoryUtil.forClass(InventoryRepository.class).add(PropertyFactoryUtil.forName("status").eq(1))
                .add(RestrictionsFactoryUtil.eq("userIndex", subscriber.getSubscriberIndex()));
        List<InventoryRepository> oldinventoryList = (List) InventoryRepositoryLocalServiceUtil.dynamicQuery(oldInventoryQuery);
        for (InventoryRepository invRep : oldinventoryList)
        {
            InventoryRepository cloneInvRep = (InventoryRepository) invRep.clone();
            mapOfOldInventory.put(cloneInvRep.getPrimaryKey(), cloneInvRep);
        }
        return mapOfOldInventory;
    }


    /**
     * Returns the map of rollback service transaction.
     * 
     * @param subscriber the subscriber
     * @return the map of rollback transaction
     * @throws SystemException the system exception
     */
    private Map<Long, ServicesTransactions> getMapOfServiceTransaction(Subscriber subscriber) throws SystemException
    {
        Map<Long, ServicesTransactions> rollbackTransaction = new HashMap<Long, ServicesTransactions>();
        DynamicQuery queryToFecthTansactionsbeforeSwitchProduct = DynamicQueryFactoryUtil.forClass(ServicesTransactions.class).add(
                PropertyFactoryUtil.forName("userIndex").eq(subscriber.getSubscriberIndex()));
        List<ServicesTransactions> listOfAssoctiatedServiceTansactions = (List) ServicesTransactionsLocalServiceUtil
                .dynamicQuery(queryToFecthTansactionsbeforeSwitchProduct);
        for (ServicesTransactions associatedTansactions : listOfAssoctiatedServiceTansactions)
        {
            ServicesTransactions clonedServicesTransactions = (ServicesTransactions) associatedTansactions.clone();
            rollbackTransaction.put(clonedServicesTransactions.getPrimaryKey(), clonedServicesTransactions);
        }
        return rollbackTransaction;
    }


    /**
     * Returns the roll back bank instance.
     * 
     * @param subscriber the subscriber
     * @return the roll back bank instance
     * @throws SystemException the system exception
     */
    private Map<Long, BankInstances> getRollBackBankInstance(Subscriber subscriber) throws SystemException
    {
        Map<Long, BankInstances> mapOfOldBank = new HashMap<Long, BankInstances>();
        DynamicQuery bankInstanceQuery = DynamicQueryFactoryUtil.forClass(BankInstances.class)
                .add(RestrictionsFactoryUtil.eq("crmSystemId", String.valueOf(subscriber.getSubscriberIndex())))
                .add(RestrictionsFactoryUtil.isNotNull("associatedServices")).add(RestrictionsFactoryUtil.ne("associatedServices", ""));
        List<BankInstances> bankInstanceList = (List) BankInstancesLocalServiceUtil.dynamicQuery(bankInstanceQuery);
        for (BankInstances bankInstance : bankInstanceList)
        {
            BankInstances clonedBankInstance = (BankInstances) bankInstance.clone();
            mapOfOldBank.put(clonedBankInstance.getBankInstanceIndex(), clonedBankInstance);
        }
        return mapOfOldBank;
    }
}
