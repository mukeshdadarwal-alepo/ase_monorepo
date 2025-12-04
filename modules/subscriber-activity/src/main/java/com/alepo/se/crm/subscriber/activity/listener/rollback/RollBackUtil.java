package com.alepo.se.crm.subscriber.activity.listener.rollback;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;

import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.FreezeRequestsLocalServiceUtil;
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

import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;


/**
 * The RollBackUtil class provides methods to handle rollback operations for transactions.
 *
 * This class includes methods to reverse changes made during various operations such as
 * subscriber modifications, bank transactions, service transactions, and inventory
 * transfers. It ensures data consistency and integrity in the event of operation
 * failures.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RollBackUtil
{

    private static Log logger = LogFactoryUtil.getLog(RollBackListener.class);


    /**
     * Initiates a rollback sequence within the delegate context based on the response.
     * This method is a general entry point for rolling back transactions and operations
     * that have failed.
     *
     * @param ctx The delegate context in which the rollback is to be executed.
     * @param response The delegate response that may contain information on what needs to
     *            be rolled back.
     *
     * @AIGeneratedComment.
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
     * Clears the cache for entities managed within the specified delegate context. This
     * method is used to ensure that stale data is not used after a rollback or other
     * significant operation.
     *
     * @param ctx The delegate context whose entity cache is to be cleared.
     *
     * @AIGeneratedComment.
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
                    // TODO: resolve the compilation issue with proper impl
                    // CustomEntityReloader
                    // .reloadEntitySession(new CustomEntity(returnEntityIMPL.getName(),
                    // "Update", UUID.randomUUID().toString(), 0L));
                }
                catch (Exception e)
                {
                    logger.debug("Error occured in cleaning the cache .." + e.getMessage());
                }
            }
        }
    }


    /**
     * Cancels an inventory transfer operation within the given delegate context. This
     * method ensures that any partial inventory transfers are negated to prevent
     * inconsistencies.
     *
     * @param ctx The context in which the inventory transfer took place.
     * @throws SystemException if a system-level issue occurs during the rollback.
     * @throws PortalException if portal-specific issues arise during the rollback.
     * @throws IOException if there is an I/O problem encountered while rolling back the
     *             transfer.
     * @throws SQLException if a database access error occurs during the rollback.
     *
     * @AIGeneratedComment.
     */
    public void rollbackInventoryTransfer(DelegateContext ctx) throws SystemException, PortalException, IOException, SQLException
    {
        if (ctx.containsKey("Old_InventoryRepositoryList") && ctx.containsKey("noteIndex") && ctx.containsKey("delete_deleteStockTransferItemList"))
        {
            List<InventoryRepository> iRepoList = (List<InventoryRepository>) ctx.getValue("Old_InventoryRepositoryList");
            // TODO: resolve the compilation issue
            // PortalUtil.runSQL("Delete from StockTransferItems where Noteindex= " +
            // ctx.getStringValue("noteIndex"));
            logger.info("rollback called rollbackInventoryTransfer");
            for (int i = 0; i < iRepoList.size(); i++)
            {
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(iRepoList.get(i));
            }
        }
    }


    /**
     * Reverts any changes made to the subscriber in the current delegate context. This
     * method is invoked to rollback the subscriber to a previous state after an operation
     * failure.
     *
     * @param ctx The delegate context within which the subscriber was modified.
     * @throws SystemException if a system-level error occurs during the rollback.
     * @throws NumberFormatException if there is an error in parsing numeric values during
     *             rollback.
     * @throws PortalException if portal-related exceptions are encountered during
     *             rollback.
     * @throws AlepoRollBackException if rollback-specific exceptions are thrown by Alepo
     *             systems.
     *
     * @AIGeneratedComment.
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
     * Reverses a service transaction for a subscriber based on their index within a
     * delegate context. It is used to maintain the integrity of service transactions when
     * an operation cannot be completed.
     *
     * @param ctx The delegate context in which the service transaction was performed.
     * @param subscriberIndex The index of the subscriber for whom the service transaction
     *            is being rolled back.
     * @throws SystemException if an error occurs that affects the system's stability
     *             during rollback.
     * @throws PortalException if there are portal-specific issues that prevent the
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private void rollbackServiceTransaction(DelegateContext ctx, Long subscriberIndex) throws SystemException, PortalException
    {
        Map<Long, ServicesTransactions> mapOfOldTansactions = (Map) ctx.getValue("rollbackTransaction");
        DynamicQuery queryToFetchAllUserServiceTransactions = ServicesTransactionsLocalServiceUtil.dynamicQuery()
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
     * Undoes a bank operation for a subscriber identified by the index within the
     * delegate context. This method ensures that any non-committed bank transactions are
     * rolled back in case of errors.
     *
     * @param ctx The delegate context where the bank operation was performed.
     * @param subscriberIndex The index of the subscriber whose bank operation needs to be
     *            undone.
     * @throws SystemException if there is a failure during the rollback process.
     * @throws PortalException if portal-specific exceptions occur during rollback.
     *
     * @AIGeneratedComment.
     */
    private void rollbackBankOperation(DelegateContext ctx, Long subscriberIndex) throws SystemException, PortalException
    {
        Map<Long, BankInstances> mapofcurrentAssociatedBank = new ConcurrentHashMap<Long, BankInstances>();
        Map<Long, BankInstances> oldBankInstanceMap = (Map) ctx.getValue("rollbackbankInstance");
        DynamicQuery queyTogetCurrentBank = BankInstancesLocalServiceUtil.dynamicQuery()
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
     * Reverses the bank mapping service transaction for a given subscriber. This method
     * is used to maintain data integrity by undoing changes made during a failed service
     * transaction.
     *
     * @param ctx The context of the delegate in which the transaction occurred.
     * @param subscriber The subscriber whose bank mapping service transaction is to be
     *            rolled back.
     * @throws SystemException if a system-level error occurs during rollback.
     * @throws PortalException if there are issues specific to the portal during rollback.
     *
     * @AIGeneratedComment.
     */
    private void rollbackBankMappingServiceTxn(DelegateContext ctx, Subscriber subscriber) throws SystemException, PortalException
    {
        Map<Long, ServiceTransactionsBankMapping> mapofCurrentServiceTransactionsBankMapping = new ConcurrentHashMap<Long, ServiceTransactionsBankMapping>();
        Map<Long, ServiceTransactionsBankMapping> oldServiceTransactionsBankMapping = (Map) ctx.getValue("rollbackBankMappingServiceTxnInstance");
        DynamicQuery queyTogetCurrentBank = BankInstancesLocalServiceUtil.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("crmSystemId", String.valueOf(subscriber.getSubscriberIndex())))
                .add(RestrictionsFactoryUtil.isNotNull("associatedServices")).add(RestrictionsFactoryUtil.ne("associatedServices", ""))
                .setProjection(ProjectionFactoryUtil.property("bankInstanceIndex"));
        DynamicQuery serviceTransactionsBankMappingQuery = ServiceTransactionsBankMappingLocalServiceUtil.dynamicQuery()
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
     * Reverts inventory operations associated with a subscriber index within the delegate
     * context. This is typically called during a transaction rollback to ensure inventory
     * consistency.
     *
     * @param ctx The delegate context for the current operation.
     * @param subscriberIndex The index of the subscriber for whom to rollback inventory
     *            operations.
     * @throws SystemException if the rollback cannot be completed successfully.
     *
     * @AIGeneratedComment.
     */
    private void rollbackInventoryOperations(DelegateContext ctx, Long subscriberIndex) throws SystemException
    {
        Map<Long, InventoryRepository> oldInventoryMap = (Map) ctx.getValue("rollbackInventoryList");
        DynamicQuery currentInventoryQuery = InventoryRepositoryLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("status").eq(1))
                .add(RestrictionsFactoryUtil.eq("userIndex", subscriberIndex));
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
     * Rolls back the bank log for a subscriber within the given delegate context. This
     * method is used to undo bank log entries in case of a transaction failure.
     *
     * @param ctx The delegate context in which the rollback is performed.
     * @param subscriber The subscriber whose bank log needs to be rolled back.
     * @throws SystemException if there is an error during the rollback process.
     *
     * @AIGeneratedComment.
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


    /**
     * Reverses the freeze request operation within the given delegate context. This
     * method is typically called during a rollback scenario where a freeze request needs
     * to be undone to maintain system consistency.
     *
     * @param ctx The delegate context in which the rollback is to be performed.
     *
     * @AIGeneratedComment.
     */
    public void rollBackFreezeRequest(DelegateContext ctx)
    {
        OperationsEvent operationsEvent = ctx.getOperationEvent();
        if (operationsEvent != null && operationsEvent.isRollBackSupported())
        {
            FreezeRequests freezeRequest = (FreezeRequests) ctx.getValue("rollbackFreezeRequests");
            FreezeRequestsLocalServiceUtil.rollBackFreezeRequests(freezeRequest);
            logger.debug("Rolled back freeze request for schedule unfreeze job.");
        }
        else
        {
            logger.debug("Skipped rollback for freeze request. A rollback is not supported");
        }
    }
}
