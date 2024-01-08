/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserBankLog;


// TODO: Auto-generated Javadoc
/**
 * The class RollBackUtil rolls back the service transaction, bank, inventory, and
 * subscriber bank log operations.
 */
public class RollBackUtil
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(RollBackListener.class);


    /**
     * Rolls back the response.
     * 
     * @param ctx the ctx
     * @param response the response
     */
    public void rollBack(DelegateContext ctx, DelegateResponse response)
    {
        logger.debug("RollBackUtil.rollBack()");
        try
        {
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            if (response.getStatusCode() != 0)
            {
                logger.debug("Doing rollback for operation :" + ctx.getOperationCode());
                clearEntityCache(ctx);
                rollbackSubscriber(ctx);
                rollbackServiceTransaction(ctx, subscriber.getSubscriberIndex());
                rollbackInventoryOperations(ctx, subscriber.getSubscriberIndex());
                rollbackBankOperation(ctx, subscriber.getSubscriberIndex());
                rollbackBankMappingServiceTxn(ctx, subscriber);
                rollbackSubscriberBankLog(ctx, subscriber);
                // rollbackBillingTransaction(ctx);
            }
        }
        catch (Exception e)
        {
            logger.error("Error occured while rolling back subscriber state : " + e.getMessage());
            logger.trace(e);
        }
    }


    /**
     * @param ctx clears entity cache of the classes present in the operation Event
     */
    private void clearEntityCache(DelegateContext ctx)
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        String entityClasses = operationsEvent.getEntityClass();
        if (StringUtils.isNotBlank(entityClasses))
        {
            for (String entityClass : entityClasses.split(StringPool.COMMA))
            {
                try
                {
                    Class returnEntityIMPL = UIHelper.returnEntityIMPL(Class.forName(entityClass));
                    logger.debug("Clearing cache registry for entity : " + returnEntityIMPL.getName());
                    //TODO: resolve the compilation issue with proper impl
                    //CustomEntityReloader
                    //        .reloadEntitySession(new CustomEntity(returnEntityIMPL.getName(), "Update", UUID.randomUUID().toString(), 0L));
                }
                catch (Exception e)
                {
                    logger.debug("Error occured in cleaning the cache .." + e.getMessage());
                }
            }
        }
    }


    /**
     * reverts inventory items and deletes StockTransferItems inserted
     * 
     * @param ctx
     * @throws SystemException
     * @throws PortalException
     * @throws IOException
     * @throws SQLException
     */
    public void rollbackInventoryTransfer(DelegateContext ctx) throws SystemException, PortalException, IOException, SQLException
    {
        if (ctx.containsKey("Old_InventoryRepositoryList") && ctx.containsKey("noteIndex") && ctx.containsKey("delete_deleteStockTransferItemList"))
        {
            List<InventoryRepository> iRepoList = (List<InventoryRepository>) ctx.getValue("Old_InventoryRepositoryList");
            //TODO: resolve the compilation issue
            //PortalUtil.runSQL("Delete from StockTransferItems where Noteindex= " + ctx.getStringValue("noteIndex"));
            logger.info("rollback called rollbackInventoryTransfer");
            for (int i = 0; i < iRepoList.size(); i++)
            {
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(iRepoList.get(i));
            }
        }
    }


    /**
     * Rolls back the subscriber.
     * 
     * @param ctx the ctx
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    private void rollbackSubscriber(DelegateContext ctx) throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue("rollbackSubscriber");
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue("rollbackSubscriberDetail");
        SubscriberLocalServiceUtil.rollBackSubscriber(subscriber);
        SubscriberDetailLocalServiceUtil.rollBackSubscriberDetail(subscriberDetail);
        logger.debug("Subscriber and its detail rolled back successfully.");
    }


    /**
     * Rolls back the service transaction.
     * 
     * @param ctx the ctx
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    private void rollbackServiceTransaction(DelegateContext ctx, Long subscriberIndex) throws SystemException, PortalException
    {
        Map<Long, ServicesTransactions> mapOfOldTansactions = (Map) ctx.getValue("rollbackTransaction");
        DynamicQuery queryToFetchAllUserServiceTransactions = DynamicQueryFactoryUtil.forClass(ServicesTransactions.class)
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
        List<ServicesTransactions> listOfServiceTansaction = (List) ServicesTransactionsLocalServiceUtil
                .dynamicQuery(queryToFetchAllUserServiceTransactions);
        for (ServicesTransactions serTansactions : listOfServiceTansaction)
        {
            if (!mapOfOldTansactions.containsKey(serTansactions.getPrimaryKey()))
            {
                ServicesTransactionsLocalServiceUtil.deleteServicesTransactions(serTansactions.getPrimaryKey());
            }
            else
            {
                ServicesTransactionsLocalServiceUtil.rollBackServicesTransactions(mapOfOldTansactions.get(serTansactions.getPrimaryKey()));
            }
        }
        logger.debug("Subscribers service transactions rolled back successfully.");
    }


    /**
     * Rolls back the bank operation.
     * 
     * @param ctx the ctx
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    private void rollbackBankOperation(DelegateContext ctx, Long subscriberIndex) throws SystemException, PortalException
    {
        Map<Long, BankInstances> mapofcurrentAssociatedBank = new ConcurrentHashMap<Long, BankInstances>();
        Map<Long, BankInstances> oldBankInstanceMap = (Map) ctx.getValue("rollbackbankInstance");
        DynamicQuery queyTogetCurrentBank = DynamicQueryFactoryUtil.forClass(BankInstances.class)
                .add(RestrictionsFactoryUtil.eq("crmSystemId", String.valueOf(subscriberIndex)))
                .add(RestrictionsFactoryUtil.isNotNull("associatedServices")).add(RestrictionsFactoryUtil.ne("associatedServices", ""));
        List<BankInstances> currentBankinstance = (List) BankInstancesLocalServiceUtil.dynamicQuery(queyTogetCurrentBank);
        for (BankInstances bankInstance : currentBankinstance)
        {
            mapofcurrentAssociatedBank.put(bankInstance.getBankInstanceIndex(), bankInstance);
            if (oldBankInstanceMap.containsKey(bankInstance.getPrimaryKey()))
            {
                BankInstancesLocalServiceUtil.updateBankInstances(oldBankInstanceMap.get(bankInstance.getPrimaryKey()));
            }
            else
            {
                BankInstancesLocalServiceUtil.deleteBankInstances(bankInstance.getPrimaryKey());
            }
        }
    }


    /**
     * Rolls back the bank mapping service transaction.
     * 
     */
    private void rollbackBankMappingServiceTxn(DelegateContext ctx, Subscriber subscriber) throws SystemException, PortalException
    {
        Map<Long, ServiceTransactionsBankMapping> mapofCurrentServiceTransactionsBankMapping = new ConcurrentHashMap<Long, ServiceTransactionsBankMapping>();
        Map<Long, ServiceTransactionsBankMapping> oldServiceTransactionsBankMapping = (Map) ctx.getValue("rollbackBankMappingServiceTxnInstance");
        /***
         * Getting current bank
         */
        DynamicQuery queyTogetCurrentBank = DynamicQueryFactoryUtil.forClass(BankInstances.class)
                .add(RestrictionsFactoryUtil.eq("crmSystemId", String.valueOf(subscriber.getSubscriberIndex())))
                .add(RestrictionsFactoryUtil.isNotNull("associatedServices")).add(RestrictionsFactoryUtil.ne("associatedServices", ""))
                .setProjection(ProjectionFactoryUtil.property("bankInstanceIndex"));
        DynamicQuery serviceTransactionsBankMappingQuery = DynamicQueryFactoryUtil.forClass(ServiceTransactionsBankMapping.class)
                .add(PropertyFactoryUtil.forName("bankInstanceIndex").in(queyTogetCurrentBank));
        List<ServiceTransactionsBankMapping> currentServiceTransactionsBankMapping = (List) ServiceTransactionsBankMappingLocalServiceUtil
                .dynamicQuery(serviceTransactionsBankMappingQuery);
        for (ServiceTransactionsBankMapping serviceTxnBankMapping : currentServiceTransactionsBankMapping)
        {
            mapofCurrentServiceTransactionsBankMapping.put(serviceTxnBankMapping.getServiceTransactionBankIndex(), serviceTxnBankMapping);
            ServiceTransactionsBankMappingLocalServiceUtil.deleteServiceTransactionsBankMapping(serviceTxnBankMapping.getPrimaryKey());
        }
        for (Entry<Long, ServiceTransactionsBankMapping> entrySet : oldServiceTransactionsBankMapping.entrySet())
        {
            ServiceTransactionsBankMappingLocalServiceUtil.updateServiceTransactionsBankMapping(entrySet.getValue());
        }
    }


    /**
     * Rolls back the inventory operations.
     * 
     * @param ctx the ctx
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     */
    private void rollbackInventoryOperations(DelegateContext ctx, Long subscriberIndex) throws SystemException
    {
        Map<Long, InventoryRepository> oldInventoryMap = (Map) ctx.getValue("rollbackInventoryList");
        DynamicQuery currentInventoryQuery = DynamicQueryFactoryUtil.forClass(InventoryRepository.class)
                .add(PropertyFactoryUtil.forName("status").eq(1)).add(RestrictionsFactoryUtil.eq("userIndex", subscriberIndex));
        List<InventoryRepository> currentInventoryList = (List) InventoryRepositoryLocalServiceUtil.dynamicQuery(currentInventoryQuery);
        logger.debug("old map of inventory ::" + oldInventoryMap);
        for (InventoryRepository invenRepository : currentInventoryList)
        {
            if (oldInventoryMap.containsKey(invenRepository.getPrimaryKey()))
            {
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(oldInventoryMap.get(invenRepository.getPrimaryKey()));
            }
            else
            {
                invenRepository.setDateOfUse(null);
                invenRepository.setUserIndex(0);
                invenRepository.setStatus(0);
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(invenRepository);
            }
        }
        logger.debug("Subscribers inventory rolled back successfully.");
    }


    /**
     * Rolls back the subscriber bank log.
     * 
     * @param ctx the ctx
     * @param subscriber the subscriber
     * @throws SystemException the system exception
     */
    private void rollbackSubscriberBankLog(DelegateContext ctx, Subscriber subscriber) throws SystemException
    {
        // roll over User bank Log when operation fail
        Map<Long, UserBankLog> oldBankLogMap = (Map) ctx.getValue("rollbackSubsciberBankLogList");
        // refetching user bank log
        List<UserBankLog> userBankLogList = UserBankLogLocalServiceUtil.getAuditBankListOfSubscriber(subscriber);
        for (UserBankLog userBankLog : userBankLogList)
        {
            if (!oldBankLogMap.containsKey(userBankLog.getPrimaryKey()))
            {
                UserBankLogLocalServiceUtil.deleteUserBankLog(userBankLog);
            }
        }
        logger.debug("Subscribers Bank log rolled back successfully.");
    }
}
