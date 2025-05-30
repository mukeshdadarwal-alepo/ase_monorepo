/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BankInstancesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesLocalService
 * @generated
 */
public class BankInstancesLocalServiceWrapper implements BankInstancesLocalService, ServiceWrapper<BankInstancesLocalService>
{

    public BankInstancesLocalServiceWrapper(BankInstancesLocalService bankInstancesLocalService)
    {
        _bankInstancesLocalService = bankInstancesLocalService;
    }


    /**
     * Adds the bank instances to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstances the bank instances
     * @return the bank instances that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances)
    {
        return _bankInstancesLocalService.addBankInstances(bankInstances);
    }


    /**
     * Creates and adds new bank instances for a subscriber identified by index, with
     * specified service allowance and transaction details. The bank instance's validity
     * is determined by the service end date provided.
     *
     * @param serviceBank The service allowance that dictates the terms of the new bank
     *            instance.
     * @param subscriberIndex The index identifying the subscriber for whom the bank
     *            instance is being created.
     * @param serviceEndDate The end date of the service which impacts the validity of the
     *            bank instance.
     * @param transaction The transaction details that may include the creation of the
     *            bank instance.
     * @return The newly created bank instance. @AIGeneratedComment.
     */
    @Deprecated
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstances(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            Long subscriberIndex, java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.addBankInstances(serviceBank, subscriberIndex, serviceEndDate, transaction);
    }


    /**
     * Creates and adds new bank instances for a subscriber based on the service allowance
     * and transaction details. The method takes into account the service end date to
     * determine the validity of the bank instance.
     *
     * @param serviceBank The service allowance that dictates the terms of the new bank
     *            instance.
     * @param subscriber The subscriber for whom the bank instance is being created.
     * @param serviceEndDate The end date of the service which impacts the validity of the
     *            bank instance.
     * @param transaction The transaction details that may include the creation of the
     *            bank instance.
     * @return The newly created bank instance. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstances(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.addBankInstances(serviceBank, subscriber, serviceEndDate, transaction);
    }


    /**
     * Adds a new bank instance for a subscriber as part of the migration process. This
     * method creates a bank instance based on the provided service allowance and
     * associates it with the subscriber. It also sets the service end date and links the
     * bank instance to a specific transaction.
     *
     * @param serviceBank The service allowance details for the bank instance.
     * @param subscriberIndex The index of the subscriber for whom the bank is being
     *            added.
     * @param serviceEndDate The end date for the service associated with the bank
     *            instance.
     * @param transaction The transaction to link with the bank instance.
     * @return The newly created BankInstances object.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure.
     * @throws AlepoRollBackException If there is a failure that requires a
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstancesForMigration(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            Long subscriberIndex, java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.addBankInstancesForMigration(serviceBank, subscriberIndex, serviceEndDate, transaction);
    }


    /**
     * Adjusts the attributes of a bank instance based on a transaction value.
     *
     * This method applies a transaction value to a subscriber's bank instance,
     * potentially altering its balance or other attributes depending on the transaction
     * type. It is used to process transactions like credits, debits, or adjustments.
     *
     * @param subscriberBank The BankInstances object representing the subscriber's bank
     *            to adjust.
     * @param subscriberIndex The index of the subscriber whose bank is being adjusted.
     * @param transactionType The type of transaction to apply.
     * @param transactionValue The value of the transaction to apply to the bank.
     * @return The updated BankInstances object after the transaction has been
     *         applied. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances adjustBank(com.alepo.se.crm.subscriber.model.BankInstances subscriberBank,
            Long subscriberIndex, String transactionType, double transactionValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.adjustBank(subscriberBank, subscriberIndex, transactionType, transactionValue);
    }


    /**
     * Adjusts the validity of a bank instance based on the specified duration and option.
     *
     * This method is similar to updateBankValidity but intended for more general cases
     * where service-specific identifiers are not required. It updates the bank's validity
     * for the subscriber without targeting a specific service.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            adjusted.
     * @param bankName The name of the bank to adjust.
     * @param transactionType The type of transaction affecting the validity.
     * @param durationOption The unit of the duration (e.g., 'Days', 'Months').
     * @param duration The duration amount by which to adjust the validity.
     * @return The updated BankInstances object reflecting the adjusted
     *         validity. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType,
            String durationOption, String duration) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    /**
     * Adjusts the validity of a bank instance for a specific service based on the
     * provided parameters.
     *
     * This method is an extension of the updateBankValidity method with additional
     * parameters for service identification. It allows for fine-tuned adjustments of bank
     * validity in relation to specific services tied to the subscriber's account.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            adjusted.
     * @param bankName The name of the bank to adjust.
     * @param transactionType The type of transaction affecting the validity.
     * @param durationOption The unit of the duration (e.g., 'Days', 'Months').
     * @param duration The duration amount by which to adjust the validity.
     * @param serviceIdentifierName The name of the service identifier for targeted
     *            adjustment.
     * @param serviceIdentifierValue The value of the service identifier for targeted
     *            adjustment.
     * @return The updated BankInstances object reflecting the adjusted validity.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType,
            String durationOption, String duration, String serviceIdentifierName, String serviceIdentifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration,
                serviceIdentifierName, serviceIdentifierValue);
    }


    /**
     * Allocates a bank to a subscriber identified by index, with a given service
     * allowance, transaction index, and service end date. This method handles the
     * creation or update of a bank instance and returns the index of the allocated bank
     * for record-keeping.
     *
     * @param serviceBank The service allowance dictating the terms of the bank
     *            allocation.
     * @param serviceTransactionIndex The index of the service transaction during which
     *            the bank is allocated.
     * @param subscriberIndex The index identifying the subscriber to whom the bank is
     *            allocated.
     * @param serviceEndDate The end date of the service affecting the bank's validity
     *            period.
     * @return The index of the allocated bank instance. @AIGeneratedComment.
     */
    @Deprecated
    @Override
    public long allocateSubscriberBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex,
            java.util.Date serviceEndDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriberIndex, serviceEndDate);
    }


    /**
     * Allocates a bank to a subscriber based on the service allowance, transaction index,
     * and service end date. This method is responsible for creating or updating a bank
     * instance for a subscriber and returning the index of the allocated bank.
     *
     * @param serviceBank The service allowance based on which the bank is to be
     *            allocated.
     * @param serviceTransactionIndex The index of the service transaction under which the
     *            bank is allocated.
     * @param subscriber The subscriber to whom the bank is allocated.
     * @param serviceEndDate The end date of the service which may affect the validity of
     *            the bank.
     * @return The index of the allocated bank instance. @AIGeneratedComment.
     */
    @Override
    public long allocateSubscriberBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date serviceEndDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriber, serviceEndDate);
    }


    /**
     * Allocates a bank for a subscriber during the migration process. This method
     * reserves a bank for the subscriber based on the provided service allowance and
     * transaction index. It sets the service end date for the bank and returns the index
     * of the allocated bank.
     *
     * @param serviceBank The service allowance details for the bank allocation.
     * @param serviceTransactionIndex The index of the service transaction for the bank
     *            allocation.
     * @param subscriberIndex The index of the subscriber for whom the bank is being
     *            allocated.
     * @param serviceEndDate The end date for the service associated with the bank
     *            allocation.
     * @return The index of the allocated bank.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure.
     * @throws AlepoRollBackException If there is a failure that requires a
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public long allocateSubscriberBankForMigration(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            Long subscriberIndex, java.util.Date serviceEndDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.allocateSubscriberBankForMigration(serviceBank, serviceTransactionIndex, subscriberIndex, serviceEndDate);
    }


    /**
     * Cancels a bank instance based on a service transaction bank mapping. This method is
     * used to mark a bank as cancelled and reverse any associated balances or allowances.
     * It is typically called during service cancellations or when reverting a
     * transaction.
     *
     * @param mappingObj The service transaction bank mapping object which contains the
     *            reference to the bank to be cancelled.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal
     *             operations. @AIGeneratedComment.
     */
    @Override
    public void cancelBank(com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping mappingObj)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.cancelBank(mappingObj);
    }


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances createBankInstances(long bankInstanceIndex)
    {
        return _bankInstancesLocalService.createBankInstances(bankInstanceIndex);
    }


    /**
     * Creates a new bank instance from a refill operation for a given subscriber. This
     * method is used when a subscriber refills their account, resulting in the creation
     * of a new bank instance that is associated with the subscriber and populated with
     * the refill information.
     *
     * @param subscriberIndex The index of the subscriber for whom the new bank is being
     *            created.
     * @param refillBank The refill bank containing the information to populate the new
     *            bank instance.
     * @return The newly created BankInstances object. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances createNewBankFromRefill(long subscriberIndex,
            com.alepo.se.crm.subscriber.pojo.RefillBank refillBank) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.createNewBankFromRefill(subscriberIndex, refillBank);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Debits a specified charge from a subscriber's wallet balance. This method is
     * responsible for deducting a given amount from the subscriber's wallet. It ensures
     * that the balance is not reduced below any minimum required balance and handles
     * rollback if necessary.
     *
     * @param subscriber The subscriber whose wallet balance is to be debited.
     * @param charge The amount to be debited from the wallet balance.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates rolling back
     *             the transaction. @AIGeneratedComment.
     */
    @Override
    public void debitWalletBalance(com.alepo.se.crm.subscriber.model.Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.debitWalletBalance(subscriber, charge);
    }


    /**
     * Deletes the bank instances from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstances the bank instances
     * @return the bank instances that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances deleteBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances)
    {
        return _bankInstancesLocalService.deleteBankInstances(bankInstances);
    }


    /**
     * Deletes the bank instances with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances that was removed
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances deleteBankInstances(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.deleteBankInstances(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _bankInstancesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _bankInstancesLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _bankInstancesLocalService.dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _bankInstancesLocalService.dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _bankInstancesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _bankInstancesLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _bankInstancesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Expires a bank associated with a service allowance. This method is called to mark a
     * bank as expired based on the service allowance details. It is used when a service
     * allowance period ends or when a subscriber's service is terminated.
     *
     * @param serviceAllowance The service allowance associated with the bank to be
     *            expired.
     * @param servicesTransactions The transactions associated with the service allowance.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal
     *             operations. @AIGeneratedComment.
     */
    @Override
    public void expireBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.expireBank(serviceAllowance, servicesTransactions);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances fetchBankInstances(long bankInstanceIndex)
    {
        return _bankInstancesLocalService.fetchBankInstances(bankInstanceIndex);
    }


    /**
     * Retrieves all bank instances for a subscriber based on a specific identifier key
     * and value. This method is used to fetch a list of BankInstances objects that match
     * the given identifierKey and identifierValue for a particular subscriber, identified
     * by subscriberIndex.
     *
     * @param identifierKey The key used to identify the bank instances.
     * @param identifierValue The value corresponding to the identifierKey.
     * @param subscriberIndex The index of the subscriber whose bank instances are to be
     *            fetched.
     * @return A list of BankInstances objects that match the
     *         criteria. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> fetchSubscriberAllBankUsingIndetifier(String identifierKey,
            String identifierValue, long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.fetchSubscriberAllBankUsingIndetifier(identifierKey, identifierValue, subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _bankInstancesLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of active BankInstances for a subscriber. This method is used to
     * obtain all current and operational bank instances associated with a subscriber,
     * excluding any that are expired or inactive.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of active BankInstances for the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getActiveBanksOfSubscriber(subscriberIndex);
    }


    /**
     * Retrieves all BankInstances associated with a given subscriber, regardless of
     * status. This method provides a comprehensive list of all bank instances tied to a
     * subscriber, which can be used for auditing or comprehensive account review
     * purposes.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A complete list of BankInstances for the subscriber. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getAllBanksOfSubscriber(Long subscriberIndex)
    {
        return _bankInstancesLocalService.getAllBanksOfSubscriber(subscriberIndex);
    }


    /**
     * Returns the bank instances with the primary key.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getBankInstances(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.getBankInstances(bankInstanceIndex);
    }


    /**
     * Fetches the bank instance associated with a given bank type name for a subscriber.
     *
     * This method is used to retrieve the bank instance for a subscriber based on the
     * bank type name. It is essential for operations where bank instances need to be
     * identified and manipulated based on their types.
     *
     * @param bankName The bank type name to use for the search.
     * @param subscriberIndex The index of the subscriber whose bank instance is to be
     *            retrieved.
     * @return The retrieved BankInstances object, or null if not found.
     * @throws AlepoRollBackException If a rollback is required due to an error during the
     *             process.
     * @throws SystemException If there is a system-level error
     *             encountered. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getBankInstancesByBankTypeName(String bankName, long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getBankInstancesByBankTypeName(bankName, subscriberIndex);
    }


    /**
     * Returns a range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of bank instanceses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getBankInstanceses(int start, int end)
    {
        return _bankInstancesLocalService.getBankInstanceses(start, end);
    }


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    @Override
    public int getBankInstancesesCount()
    {
        return _bankInstancesLocalService.getBankInstancesesCount();
    }


    /**
     * Retrieves a list of BankInstances for a subscriber based on a pair of identifiers.
     * This method allows for the retrieval of bank instances by matching against
     * custom-defined identifier keys and values, providing a flexible search mechanism.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key used for identifying the bank instances.
     * @param identifierValue The value associated with the identifier key.
     * @return A list of BankInstances that match the given identifiers for the
     *         subscriber. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getBanksByIdentifers(String subscriberIndex, String identifierKey,
            String identifierValue) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getBanksByIdentifers(subscriberIndex, identifierKey, identifierValue);
    }


    /**
     * Retrieves the subscription index associated with a given refill bank. This method
     * is used to obtain the index that uniquely identifies the subscription to which the
     * refill bank belongs.
     *
     * @param refillBank The refill bank from which to retrieve the subscription index.
     * @return The subscription index associated with the refill bank, or null if not
     *         found.
     * @throws SystemException If there is a system-level failure.
     * @throws AlepoRollBackException If there is a failure that requires a
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public Long getBanksSubscriptionIndex(com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getBanksSubscriptionIndex(refillBank);
    }


    /**
     * Retrieves a list of BankInstances for a subscriber that are set to expire. This
     * method is used to manage and monitor bank accounts or financial instruments that
     * have an expiry date, ensuring timely updates or renewals.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of expiring BankInstances for the specified subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getExpireBanksOfSubscriber(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _bankInstancesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Calculates the maximum end date of a subscriber's bank based on service transaction
     * index and validity adjustment. This method determines the farthest end date
     * possible for a subscriber's bank by considering the existing bank instances and an
     * optional validity adjustment date.
     *
     * @param serviceTransactionIndex The index of the service transaction to query.
     * @param adjustValidity An optional Date to adjust the validity period of the bank
     *            instances.
     * @return The latest possible end date among the subscriber's bank instances.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.Date getMaxEndDateOfSubscriberBank(long serviceTransactionIndex, java.util.Date adjustValidity)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getMaxEndDateOfSubscriberBank(serviceTransactionIndex, adjustValidity);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _bankInstancesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Calculates and retrieves the overage charges for a subscriber based on their usage.
     *
     * This method is responsible for determining any additional charges a subscriber may
     * incur for exceeding their service allowances. It is an essential part of the
     * billing process, ensuring subscribers are charged correctly for their usage.
     *
     * @param subscriberIndex The index of the subscriber for whom to calculate overage
     *            charges.
     * @return A StringBuilder containing the details of the overage charges.
     * @throws SystemException If there is an error calculating the overage charges.
     * @throws PortalException If there is an issue accessing necessary portal
     *             resources. @AIGeneratedComment.
     */
    @Override
    public StringBuilder getOverageCharge(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getOverageCharge(subscriberIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Calculates the prorate coefficient based on the billing policy and the service end
     * date. This method is used to determine the proration factor for partial service
     * periods when applying charges or credits. It takes into account the billing policy
     * and service options to compute the coefficient.
     *
     * @param billingPolicyIndex The index of the billing policy to use in the
     *            calculation.
     * @param servicEndDate The end date of the service period.
     * @param serviceOptionIndex The index of the service option associated with the
     *            proration.
     * @return The prorate coefficient for the given parameters.
     * @throws PortalException If there are issues related to the portal operations.
     * @throws SystemException If there is a system-level failure. @AIGeneratedComment.
     */
    @Override
    public double getProrateCoefficient(long billingPolicyIndex, java.util.Date servicEndDate, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
    }


    /**
     * Retrieves the amount of balance rolled over from a previous service cycle for a
     * given bank instance. This method is used to calculate and return the amount of
     * balance that can be carried over to the next billing cycle. It is essential for
     * services with rollover policies.
     *
     * @param bankInstance The bank instance for which the rollover amount is to be
     *            calculated.
     * @param serviceOptionIndex The service option index associated with the bank
     *            instance.
     * @return The amount of rolled over balance as a Double.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal
     *             operations. @AIGeneratedComment.
     */
    @Override
    public Double getRollOveredBanks(com.alepo.se.crm.subscriber.model.BankInstances bankInstance, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getRollOveredBanks(bankInstance, serviceOptionIndex);
    }


    /**
     * Retrieves all active bank instances for a subscriber based on the subscription
     * identifier index. This method is intended to collect all active banks associated
     * with a particular subscription.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return A list of active BankInstances objects for the subscriber, which may be
     *         empty if no active banks are found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberActiveBankBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    /**
     * Retrieves the active bank instance for a subscriber based on the subscription
     * identifier index. This method is used to fetch the bank instance that is currently
     * active for a given bank type and subscription.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param bankTypeIndex The index of the bank type to retrieve.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return The active BankInstances object for the given parameters, or null if not
     *         found.
     * @throws SystemException If there is a system-level failure. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberActiveBankBySubscriptionIdentifierIndex(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex);
    }


    /**
     * Retrieves the BankInstance associated with a subscriber for a specific bank type.
     * This method is used to find the financial account information for a subscriber
     * based on the type of bank account they have.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param bankTypeIndex The index representing the type of bank.
     * @return The BankInstance with the specified bank type for the subscriber, or null
     *         if it does not exist. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex)
    {
        return _bankInstancesLocalService.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex);
    }


    /**
     * Retrieves a subscriber's bank instance by bank type and subscription identifier
     * indexes. This method searches for the bank instance that matches the provided
     * criteria and returns it.
     *
     * @param subscriberIndex The index of the subscriber whose bank instance is to be
     *            retrieved.
     * @param bankTypeIndex The index of the bank type to filter the bank instances.
     * @param subscriptionIdentifierIndex The index of the subscription identifier to
     *            further filter the bank instances.
     * @return The bank instance matching the criteria, or null if no such instance
     *         exists. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a subscriber's bank instance by bank type and associates it with a
     * specific transaction. This method is used when a transaction needs to be linked to
     * a specific bank instance of a subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose bank instance is to be
     *            retrieved.
     * @param bankTypeIndex The index of the bank type to filter the bank instances.
     * @param transaction The transaction that is to be associated with the bank instance.
     * @return The bank instance matching the criteria and associated with the
     *         transaction, or null if no such instance exists. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, transaction);
    }


    /**
     * Retrieves a specific bank instance for a subscriber based on bank type and
     * subscription identifier index. This method locates the bank instance for a given
     * bank type and subscription, which may or may not be active.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param bankTypeIndex The index of the bank type to retrieve.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return The BankInstances object matching the given parameters, or null if not
     *         found.
     * @throws SystemException If there is a system-level failure. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a subscriber's bank instance by bank name and an additional identifier.
     *
     * This method is used to fetch a specific bank instance from a subscriber's account
     * using the bank's name and an identifier key-value pair for more precise retrieval.
     * It is useful when multiple banks with the same name exist but are differentiated by
     * identifiers.
     *
     * @param bankName The name of the bank to retrieve.
     * @param subscriberIndex The index of the subscriber whose bank is to be retrieved.
     * @param identifierKey The key of the identifier used for bank retrieval.
     * @param identifierValue The value of the identifier key to match.
     * @return The BankInstances object matching the criteria, or null if not
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByNameAndIndentifier(String bankName, long subscriberIndex,
            String identifierKey, String identifierValue) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByNameAndIndentifier(bankName, subscriberIndex, identifierKey, identifierValue);
    }


    /**
     * Retrieves all bank instances for a subscriber based on the subscription identifier
     * index. This method fetches both active and inactive banks that are linked to a
     * specific subscription.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return A list of BankInstances objects for the subscriber, which may be empty if
     *         no banks are found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a specific BankInstance for a subscriber based on the bank type and
     * service transaction index. This method is useful for identifying a particular
     * financial account or ledger entry that corresponds to a certain type of bank
     * account and a specific service transaction.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param bankTypeIndex The index representing the type of bank.
     * @param serviceTransactionIndex The index of the service transaction.
     * @return The BankInstance that matches the criteria, or null if no match is
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex,
            Long bankTypeIndex, long serviceTransactionIndex)
    {
        return _bankInstancesLocalService.getSubscriberBankWithBankTypeAndServiceTransactionIndex(subscriberIndex, bankTypeIndex,
                serviceTransactionIndex);
    }


    /**
     * Retrieves a list of BankInstances for a subscriber that are associated with a
     * specific service transaction. This method filters the bank instances by a service
     * transaction index and subscription identifier index. It is useful for tracking
     * financial transactions related to a particular service.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return A list of BankInstances associated with the given transaction and
     *         subscription indices.
     * @throws SystemException If there is a system-level error during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex,
            long serviceTransactionIndex, long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankWithServiceTransactionIndex(subscriberIndex, serviceTransactionIndex,
                subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a list of BankInstances for a subscriber with a negative balance. This
     * method is used to identify all bank instances associated with a subscriber that
     * have a balance less than zero, indicating a debt or credit situation.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of BankInstances with negative balances for the specified
     *         subscriber. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex)
    {
        return _bankInstancesLocalService.getSubscriberNegativeBalanceBank(subscriberIndex);
    }


    /**
     * Retrieves the current balance of a subscriber's wallet. This method fetches the
     * total available balance from all bank instances associated with the subscriber. It
     * is used to display the subscriber's total balance or for calculations in other
     * operations.
     *
     * @param subscriberIndex The index of the subscriber whose wallet balance is to be
     *            retrieved.
     * @return The total balance available in the subscriber's
     *         wallet. @AIGeneratedComment.
     */
    @Override
    public double getWalletBalance(Long subscriberIndex)
    {
        return _bankInstancesLocalService.getWalletBalance(subscriberIndex);
    }


    /**
     * Checks whether a bank name already exists for a given subscriber index.
     *
     * This method is used to ensure that each subscriber has unique bank names associated
     * with their account. It is used to prevent duplication of bank names which could
     * lead to inconsistencies.
     *
     * @param subscriberIndex The index of the subscriber to check the bank name against.
     * @param refillBank The RefillBank object containing the bank name to check.
     * @return true if the bank name exists, false otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean isBankNameExist(Long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.alepo.se.crm.rc.exception.NoSuchBankTypesException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.isBankNameExist(subscriberIndex, refillBank);
    }


    /**
     * Checks if a bank instance exists for a subscriber based on a refill bank. This
     * method determines whether a specific refill bank is already associated with a given
     * subscriber.
     *
     * @param subscriberIndex The index of the subscriber to check for the bank existence.
     * @param refilBank The refill bank to check against the subscriber.
     * @return true if the bank instance exists for the subscriber, false otherwise.
     * @throws SystemException If there is a system-level failure. @AIGeneratedComment.
     */
    @Override
    public boolean isSubscriberBankExist(Long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refilBank)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.isSubscriberBankExist(subscriberIndex, refilBank);
    }


    /**
     * Maps bank instance indexes to a subscription and service transaction. This method
     * is responsible for associating a given subscription index with a service
     * transaction index within the context of bank instance management.
     *
     * @param subscriptionIndex The index of the subscription to be mapped.
     * @param serviceTransactionIndex The index of the service transaction to be
     *            associated with the subscription.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.mapBankInstanceIndexes(subscriptionIndex, serviceTransactionIndex);
    }


    /**
     * Posts a new credit line to a given bank instance. This method records a new credit
     * line for the specified bank instance, potentially affecting the available balance.
     *
     * @param bankInstance The bank instance to post the new credit line to.
     * @param creditLine The credit line amount to post.
     * @return The BankInstances object with the updated credit line.
     * @throws SystemException If there is a system-level failure. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances postCreditLine(com.alepo.se.crm.subscriber.model.BankInstances bankInstance,
            double creditLine) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.postCreditLine(bankInstance, creditLine);
    }


    /**
     * Refills the existing bank instance for a subscriber with the specified refill
     * details. This method updates the existing bank instance's balance based on the
     * refillBank information. It is used to add credit to a subscriber's bank without
     * creating a new bank instance.
     *
     * @param subscriberIndex The index of the subscriber whose bank is to be refilled.
     * @param refillBank The refill details including the amount to add.
     * @param existingBank The existing bank instance to be refilled.
     * @return The updated BankInstances object after the refill
     *         operation. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances refillExistingBank(long subscriberIndex,
            com.alepo.se.crm.subscriber.pojo.RefillBank refillBank, com.alepo.se.crm.subscriber.model.BankInstances existingBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.refillExistingBank(subscriberIndex, refillBank, existingBank);
    }


    /**
     * Resets the credit line for a specific bank instance to a new value. This method
     * updates the credit line for a bank instance identified by its index and applies the
     * new credit line amount.
     *
     * @param bankInstanceIndex The index of the bank instance to reset the credit line
     *            for.
     * @param creditLine The new credit line amount to set.
     * @return The updated BankInstances object with the new credit line amount.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances resetCreditLine(long bankInstanceIndex, double creditLine)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.resetCreditLine(bankInstanceIndex, creditLine);
    }


    /**
     * Sets the balance of specified bank instances to zero. This method is used to reset
     * the balance of a list of bank instances, identified by their indexes, to zero. It
     * is commonly used in scenarios where the bank balances need to be cleared or reset.
     *
     * @param BankInstanceIndes A list of indexes corresponding to the bank instances
     *            whose balances are to be reset.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs. @AIGeneratedComment.
     */
    @Override
    public void setBalanceToZero(java.util.List<Long> BankInstanceIndes)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.setBalanceToZero(BankInstanceIndes);
    }


    /**
     * Sets the end date for bank instances associated with a given service transaction.
     * This method is used to update the expiration date of bank instances when a service
     * period is modified or extended. It ensures that bank instances reflect the correct
     * validity period.
     *
     * @param serviceTransactionIndex The index of the service transaction whose
     *            associated bank instances need updating.
     * @param serviceEndDate The new end date to be set for the bank instances.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal
     *             operations. @AIGeneratedComment.
     */
    @Override
    public void setBankInstancesEndDate(long serviceTransactionIndex, java.util.Date serviceEndDate)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.setBankInstancesEndDate(serviceTransactionIndex, serviceEndDate);
    }


    /**
     * Transfers a specified value from one bank instance to another. This method is used
     * to move a portion of balance from a source bank instance to a destination bank
     * instance. It is typically used in scenarios such as service migrations or
     * adjustments.
     *
     * @param sourceInstance The bank instance from which the value is to be deducted.
     * @param destinationInstance The bank instance to which the value is to be added.
     * @param valueToTransfer The amount of value to transfer between the bank instances.
     * @param comments Additional comments or notes about the
     *            transfer. @AIGeneratedComment.
     */
    @Override
    public void transferBanks(com.alepo.se.crm.subscriber.model.BankInstances sourceInstance,
            com.alepo.se.crm.subscriber.model.BankInstances destinationInstance, float valueToTransfer, String comments)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.transferBanks(sourceInstance, destinationInstance, valueToTransfer, comments);
    }


    /**
     * Updates the accumulated usage metrics for all service options associated with a
     * subscriber.
     *
     * This method is a bulk operation that refreshes the usage statistics across all
     * services for a subscriber. It is used when a comprehensive update of usage data is
     * required, such as at the end of a billing cycle or after a batch of transactions.
     *
     * @param subscriberIndex The index of the subscriber whose usage is to be updated.
     * @throws SystemException If there is an error during the update
     *             process. @AIGeneratedComment.
     */
    @Override
    public void updateAccumulatedUsage(long subscriberIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.updateAccumulatedUsage(subscriberIndex);
    }


    /**
     * Updates the accumulated usage metrics for a given service option based on a service
     * transaction.
     *
     * This method is used to track and update the usage statistics for services, such as
     * data or voice services, based on transactions. It is crucial for maintaining
     * accurate records of subscriber usage for billing and monitoring purposes.
     *
     * @param servicetxn The ServicesTransactions object containing the usage details.
     * @param serviceOption The ServiceOptions object to update with the new usage data.
     * @throws SystemException If there is an error updating the usage
     *             data. @AIGeneratedComment.
     */
    @Override
    public void updateAccumulatedUsage(com.alepo.se.crm.subscriber.model.ServicesTransactions servicetxn,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption) throws com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.updateAccumulatedUsage(servicetxn, serviceOption);
    }


    /**
     * Updates the bank instances in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstances the bank instances
     * @return the bank instances that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances)
    {
        return _bankInstancesLocalService.updateBankInstances(bankInstances);
    }


    /**
     * Updates bank instances with new service allowance, end date, and transaction
     * details. This method may throw exceptions if the update process encounters system
     * errors or if the operation must be rolled back.
     *
     * @param bankInstances The bank instances to be updated.
     * @param serviceBank The new service allowance to apply to the bank instances.
     * @param serviceEndDate The new end date for the service.
     * @param transaction The transaction details associated with the service update.
     * @throws SystemException If a system error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If the transaction must be rolled
     *             back. @AIGeneratedComment.
     */
    @Deprecated
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances,
            com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction);
    }


    /**
     * Updates bank instances with new service allowance, end date, transaction details,
     * and subscriber information. This method may throw exceptions if the update process
     * encounters system errors or if the operation must be rolled back.
     *
     * @param bankInstances The bank instances to be updated.
     * @param serviceBank The new service allowance to apply to the bank instances.
     * @param serviceEndDate The new end date for the service.
     * @param transaction The transaction details associated with the service update.
     * @param subscriber The subscriber associated with the bank instances.
     * @throws SystemException If a system error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If the transaction must be rolled
     *             back. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances,
            com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction, subscriber);
    }


    /**
     * Updates the validity of a bank instance based on the specified duration and option.
     *
     * This method is used to extend or reduce the validity of a bank instance for a
     * subscriber based on a given duration and the type of transaction. The duration
     * option specifies the unit (e.g., days, months) of the duration.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            updated.
     * @param bankName The name of the bank to update.
     * @param transactionType The type of transaction affecting the validity.
     * @param durationOption The unit of the duration (e.g., 'Days', 'Months').
     * @param duration The duration amount by which to extend or reduce the validity.
     * @return The updated BankInstances object reflecting the new
     *         validity. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankValidity(long subscriberIndex, String bankName, String transactionType,
            String durationOption, String duration) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.updateBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    @Override
    public BankInstancesLocalService getWrappedService()
    {
        return _bankInstancesLocalService;
    }


    @Override
    public void setWrappedService(BankInstancesLocalService bankInstancesLocalService)
    {
        _bankInstancesLocalService = bankInstancesLocalService;
    }

    private BankInstancesLocalService _bankInstancesLocalService;
}