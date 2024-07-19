package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Utility class for cloning the state of a user.
 *
 * This class provides methods to replicate user-related data and states, such as bank
 * information, service transactions, and inventory lists, typically used in operations
 * that require maintaining a consistent state across different system components or
 * rollback mechanisms.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class CloneUserStateUtil
{

    private static Log logger = LogFactoryUtil.getLog(CloneUserStateUtil.class);


    /**
     * Closes the user state within the given delegate context. This method is typically
     * invoked at the end of a series of operations to ensure that any temporary state or
     * resources associated with the user are properly cleaned up.
     *
     * @param ctx The delegate context associated with the current operation or
     *            transaction.
     *
     * @AIGeneratedComment.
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
            logger.trace("Error in cloning the ctx For rollover ::" + e);
        }
        logger.debug("CloneUserStateUtil.closeUserState() ------------------------------------------------------------- ends");
    }


    /**
     * Retrieves a mapping between service transactions and bank instances for a
     * subscriber. This method is crucial for maintaining the integrity of financial
     * transactions, ensuring that each service transaction is correctly associated with a
     * bank instance.
     *
     * @param subscriber The subscriber whose transaction-to-bank mapping is to be
     *            retrieved.
     * @return A map where each key is a service transaction ID and the value is the
     *         corresponding ServiceTransactionsBankMapping.
     * @throws SystemException if there is an error in retrieving the mapping data.
     *
     * @AIGeneratedComment.
     */
    private Map<Long, ServiceTransactionsBankMapping> getBankMappingServiceTxnInstance(Subscriber subscriber) throws SystemException
    {
        Map<Long, ServiceTransactionsBankMapping> mapOfServiceTxnBank = new HashMap<Long, ServiceTransactionsBankMapping>();
        DynamicQuery queyTogetCurrentBank = BankInstancesLocalServiceUtil.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("crmSystemId", String.valueOf(subscriber.getSubscriberIndex())))
                .add(RestrictionsFactoryUtil.isNotNull("associatedServices")).add(RestrictionsFactoryUtil.ne("associatedServices", ""))
                .setProjection(ProjectionFactoryUtil.property("bankInstanceIndex"));
        DynamicQuery serviceTransactionsBankMappingQuery = ServiceTransactionsBankMappingLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("bankInstanceIndex").in(queyTogetCurrentBank));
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
     * Retrieves the historical bank log entries for a subscriber. This method is used to
     * obtain a record of all bank-related activities for a subscriber, which can be used
     * for reconciliation or rollback in case of errors.
     *
     * @param subscriber The subscriber whose historical bank logs are to be retrieved.
     * @return A map with log entry IDs as keys and the corresponding UserBankLog entries
     *         as values.
     *
     * @AIGeneratedComment.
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
     * Retrieves a collection of inventory items associated with the given subscriber. The
     * method is designed to fetch the inventory details, such as equipment or services,
     * that are allocated to the subscriber in the system.
     *
     * @param subscriber The subscriber whose inventory list is to be retrieved.
     * @return An object representing the collection of inventory items for the
     *         subscriber.
     * @throws SystemException if there is an error fetching the inventory data.
     *
     * @AIGeneratedComment.
     */
    private Object getMapOfInventoryList(Subscriber subscriber) throws SystemException
    {
        Map<Long, InventoryRepository> mapOfOldInventory = new HashMap<Long, InventoryRepository>();
        DynamicQuery oldInventoryQuery = InventoryRepositoryLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("status").eq(1))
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
     * Retrieves a map of service transactions for the specified subscriber. This method
     * is used to get a snapshot of all the transactions associated with a subscriber,
     * which might be required for auditing or rollback purposes.
     *
     * @param subscriber The subscriber whose service transactions are to be retrieved.
     * @return A map with transaction IDs as keys and the corresponding
     *         ServicesTransactions as values.
     * @throws SystemException if there is an issue retrieving the service transactions.
     *
     * @AIGeneratedComment.
     */
    private Map<Long, ServicesTransactions> getMapOfServiceTransaction(Subscriber subscriber) throws SystemException
    {
        Map<Long, ServicesTransactions> rollbackTransaction = new HashMap<Long, ServicesTransactions>();
        DynamicQuery queryToFecthTansactionsbeforeSwitchProduct = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriber.getSubscriberIndex()));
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
     * Retrieves a map of bank instances that need to be rolled back for the given
     * subscriber. This method is typically called in the event of a transaction failure
     * to ensure that the subscriber's banking information is reverted to its previous
     * state.
     *
     * @param subscriber The subscriber whose bank instances are to be retrieved.
     * @return A map with the bank instance IDs as keys and the corresponding
     *         BankInstances as values.
     * @throws SystemException if there is an error accessing the bank data.
     *
     * @AIGeneratedComment.
     */
    private Map<Long, BankInstances> getRollBackBankInstance(Subscriber subscriber) throws SystemException
    {
        Map<Long, BankInstances> mapOfOldBank = new HashMap<Long, BankInstances>();
        DynamicQuery bankInstanceQuery = BankInstancesLocalServiceUtil.dynamicQuery()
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
