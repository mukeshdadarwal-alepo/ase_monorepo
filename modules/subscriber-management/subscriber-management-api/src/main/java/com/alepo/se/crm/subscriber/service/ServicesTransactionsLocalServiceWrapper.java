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
 * Provides a wrapper for {@link ServicesTransactionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsLocalService
 * @generated
 */
public class ServicesTransactionsLocalServiceWrapper implements ServicesTransactionsLocalService, ServiceWrapper<ServicesTransactionsLocalService>
{

    public ServicesTransactionsLocalServiceWrapper(ServicesTransactionsLocalService servicesTransactionsLocalService)
    {
        _servicesTransactionsLocalService = servicesTransactionsLocalService;
    }


    /**
     * Activates a specific service transaction for a given subscriber. This method is
     * typically used to enable services that have been previously set up or resumed from
     * a frozen state.
     *
     * @param serviceTransaction The service transaction to be activated.
     * @param subscriber The subscriber for whom the service transaction is to be
     *            activated. @AIGeneratedComment.
     */
    @Override
    public void activatServiceTransaction(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.activatServiceTransaction(serviceTransaction, subscriber);
    }


    /**
     * Adds the services transactions to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param servicesTransactions the services transactions
     * @return the services transactions that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions addServicesTransactions(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions)
    {
        return _servicesTransactionsLocalService.addServicesTransactions(servicesTransactions);
    }


    /**
     * Adds a new service transaction for a subscriber with the specified details and
     * service options. This method creates a record of a service transaction, capturing
     * all relevant data such as subscriber information, service option details, and any
     * additional input parameters. It also updates the services transaction index
     * accordingly.
     *
     * @param subscriber The subscriber for whom the service transaction is being added.
     * @param subscriberDetail Additional details about the subscriber that may be
     *            relevant to the transaction.
     * @param serviceOption The service option that is being transacted.
     * @param inputDataParam A map containing any other input parameters for the
     *            transaction.
     * @param servicesTransactionIndex A StringJoiner that is used to keep track of
     *            service transaction indices.
     * @return The newly created ServicesTransactions object representing the
     *         transaction. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions addServicesTransactions(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            java.util.Map<String, String> inputDataParam, java.util.StringJoiner servicesTransactionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _servicesTransactionsLocalService.addServicesTransactions(subscriber, subscriberDetail, serviceOption, inputDataParam,
                servicesTransactionIndex);
    }


    /**
     * Adjust the validity period of services based on various parameters such as service
     * identifier, transaction type, and duration. This method is used to modify the
     * validity of service transactions, which can be useful in scenarios like promotional
     * offers or penalties.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @param transactionType The type of transaction to filter by.
     * @param durationOption The option indicating how to apply the duration change.
     * @param duration The duration to apply to the service's validity.
     * @param maxValidity The maximum allowed validity to enforce.
     * @return A list of transaction IDs that have been adjusted.
     * @throws PortalException If the adjustment process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the adjustment
     *             process.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public java.util.List<Long> adjustServiceValidity(String serviceIdentifierName, String serviceIdentifierValue, String transactionType,
            String durationOption, String duration, String maxValidity) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.adjustServiceValidity(serviceIdentifierName, serviceIdentifierValue, transactionType, durationOption,
                duration, maxValidity);
    }


    /**
     * Approves a service transaction and applies the service options to the subscriber's
     * account. This method is used to finalize the approval process for a service
     * transaction, updating the subscriber's services as specified by the service
     * options.
     *
     * @param serviceTransaction The ServicesTransactions object to approve.
     * @param serviceOption The ServiceOptions to apply to the transaction.
     * @param subscriber The Subscriber associated with the transaction.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             error.
     * @return The updated ServicesTransactions object after
     *         approval. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions approveServiceTransaction(
            com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.approveServiceTransaction(serviceTransaction, serviceOption, subscriber);
    }


    /**
     * Calculates the end date of a service transaction based on the service option and
     * subscriber details. This method determines when the service provided to a
     * subscriber will expire by taking into account the duration of the service option
     * and any subscriber-specific factors that may influence the end date.
     *
     * @param servicesTransaction The service transaction for which the end date is being
     *            calculated.
     * @param serviceOption The service option that defines the duration of the service.
     * @param subscriber The subscriber to whom the service is provided.
     * @return The calculated end date for the service transaction. @AIGeneratedComment.
     */
    @Override
    public java.util.Date calculateEndDate(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.calculateEndDate(servicesTransaction, serviceOption, subscriber);
    }


    /**
     * Cancels a service transaction, allowing for any necessary cleanup or rollback
     * procedures. This method is invoked to safely terminate a service transaction,
     * ensuring that any related resources are released and system state remains
     * consistent.
     *
     * @param serviceTransactionObj The service transaction to cancel.
     * @param subscriber The subscriber associated with the transaction.
     * @param option The service options that were in effect for the transaction.
     * @param requestDateTime The date and time at which the cancellation request was
     *            made.
     * @throws SystemException If a system-level error is encountered during cancellation.
     * @throws PortalException If an error related to the portal occurs during
     *             cancellation.
     * @throws AlepoRollBackException If an error occurs during the rollback phase of the
     *             cancellation. @AIGeneratedComment.
     */
    @Override
    public void cancelServiceTransaction(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions option, java.util.Date requestDateTime)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.cancelServiceTransaction(serviceTransactionObj, subscriber, option, requestDateTime);
    }


    /**
     * Immediately cancels a service transaction and reverts any changes made by it. This
     * method is used for immediate rollback of a service transaction in case of errors or
     * user-initiated cancellations.
     *
     * @param serviceTransactionObj The service transaction to cancel.
     * @param subscriber The subscriber who owns the service transaction.
     * @param option The service options that were applied to the transaction.
     * @param requestDateTime The date and time when the cancellation was requested.
     * @throws SystemException If a system-level error occurs during the cancellation
     *             process.
     * @throws PortalException If there is an issue with portal integration during the
     *             cancellation.
     * @throws AlepoRollBackException If there is an error during the rollback of the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public void cancelServiceTransactionSwitchNow(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions option, java.util.Date requestDateTime)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.cancelServiceTransactionSwitchNow(serviceTransactionObj, subscriber, option, requestDateTime);
    }


    /**
     * Verifies and releases any inventories associated with a given service transaction.
     * This method is part of the cleanup process where resources are freed once a service
     * transaction is completed or cancelled.
     *
     * @param serviceTransaction The service transaction whose associated inventories need
     *            to be released.
     * @throws PortalException If there is a portal-level issue during the inventory
     *             release.
     * @throws SystemException If there is a system-level issue during the inventory
     *             release.
     * @throws AlepoRollBackException If there is an error that requires reversing the
     *             inventory release. @AIGeneratedComment.
     */
    @Override
    public void checkAndReleaseInventories(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.checkAndReleaseInventories(serviceTransaction);
    }


    /**
     * Compares the given ServicesTransactions object with the original transaction data.
     * This method is used to identify differences between the current state of a
     * transaction and its original state. It returns a map where each key represents a
     * field name and the associated value is the Result of comparison.
     *
     * @param servicesTransactions The ServicesTransactions object to compare with the
     *            original.
     * @return A map of field names to Result objects, indicating the
     *         differences. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, com.alepo.se.administrator.utils.Result> compareWithOriginal(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions)
    {
        return _servicesTransactionsLocalService.compareWithOriginal(servicesTransactions);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new services transactions with the primary key. Does not add the services
     * transactions to the database.
     *
     * @param serviceTransactionIndex the primary key for the new services transactions
     * @return the new services transactions
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions createServicesTransactions(long serviceTransactionIndex)
    {
        return _servicesTransactionsLocalService.createServicesTransactions(serviceTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the services transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions that was removed
     * @throws PortalException if a services transactions with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions deleteServicesTransactions(long serviceTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsLocalService.deleteServicesTransactions(serviceTransactionIndex);
    }


    /**
     * Deletes the services transactions from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param servicesTransactions the services transactions
     * @return the services transactions that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions deleteServicesTransactions(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions)
    {
        return _servicesTransactionsLocalService.deleteServicesTransactions(servicesTransactions);
    }


    @Override
    public int determineRenewalOptionValue(com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
    {
        return _servicesTransactionsLocalService.determineRenewalOptionValue(serviceOption);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _servicesTransactionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _servicesTransactionsLocalService.dynamicQuery();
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
        return _servicesTransactionsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsModelImpl</code>.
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
        return _servicesTransactionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsModelImpl</code>.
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
        return _servicesTransactionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _servicesTransactionsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _servicesTransactionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Marks a service transaction as expired, effectively ending the service's active
     * status. This method is used to manage the lifecycle of services, ensuring that
     * services that have reached their end-of-life or are no longer valid are properly
     * transitioned to an expired state.
     *
     * @param serviceTransactionObj The ServicesTransactions object representing the
     *            service to be expired.
     * @throws SystemException If there is an issue accessing the system's data.
     * @throws PortalException If there is a portal-related exception.
     * @throws AlepoRollBackException If there is an exception that necessitates a
     *             rollback of the transaction. @AIGeneratedComment.
     */
    @Override
    public void expireService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.expireService(serviceTransactionObj);
    }


    /**
     * Retrieves a list of all service transactions that match the given service
     * identifier name and value. This method is useful for obtaining a comprehensive list
     * of transactions across all services that share a common identifier, such as a
     * customer ID or account number.
     *
     * @param serviceIdentifierName The name of the service identifier to match against.
     * @param serviceIdentifierValue The value of the service identifier to match against.
     * @return A list of ServicesTransactions that match the specified service identifier
     *         criteria. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> fetchAllServiceTrasnactionUsingServiceIdentifier(
            String serviceIdentifierName, String serviceIdentifierValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.fetchAllServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    /**
     * Fetches service transactions that are compulsory based on a specific service
     * identifier. This method is used to enforce mandatory services by identifying them
     * through unique service identifiers.
     *
     * @param serviceIdentifierName The name of the service identifier to use for fetching
     *            transactions.
     * @param serviceIdentifierValue The value of the service identifier to match against
     *            service transactions.
     * @return A list of compulsory ServicesTransactions that match the given identifier
     *         name and value.
     * @throws SystemException If a system error occurs during the fetch
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(
            String serviceIdentifierName, String serviceIdentifierValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName,
                serviceIdentifierValue);
    }


    /**
     * Fetches the inventory type parameters in JSON format for a given service
     * transaction index. This method is used to serialize the parameters associated with
     * a specific inventory type into a JSON string.
     *
     * @param serviceTransactionIndex The index of the service transaction for which to
     *            fetch parameters.
     * @return A JSON string representing the inventory type
     *         parameters. @AIGeneratedComment.
     */
    @Override
    public String fetchParameterInventoryTypeJSON(long serviceTransactionIndex)
    {
        return _servicesTransactionsLocalService.fetchParameterInventoryTypeJSON(serviceTransactionIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions fetchServicesTransactions(long serviceTransactionIndex)
    {
        return _servicesTransactionsLocalService.fetchServicesTransactions(serviceTransactionIndex);
    }


    /**
     * Fetches a list of service transactions based on a specific service identifier name
     * and value. This method is typically used for targeted retrieval of transaction
     * records associated with a particular service attribute, such as a subscription ID
     * or user identifier.
     *
     * @param serviceIdentifierName The name of the service identifier to filter
     *            transactions.
     * @param serviceIdentifierValue The corresponding value of the service identifier for
     *            filtering.
     * @return A list of ServicesTransactions filtered by the given service
     *         identifier. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> fetchServiceTrasnactionUsingServiceIdentifier(
            String serviceIdentifierName, String serviceIdentifierValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.fetchServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    /**
     * Temporarily suspends a service transaction for a specified interval period. If the
     * extendValidity flag is set to true, the service validity is extended by the
     * interval period.
     *
     * @param serviceTransactionObj The service transaction object to be frozen.
     * @param intervalPeriod The period in milliseconds for which the service is to be
     *            suspended.
     * @param extendValidity A boolean flag indicating whether to extend the service's
     *            validity period. @AIGeneratedComment.
     */
    @Override
    public void freezeService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj, long intervalPeriod,
            boolean extendValidity) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.freezeService(serviceTransactionObj, intervalPeriod, extendValidity);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _servicesTransactionsLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of active and expired service transactions for a given subscriber
     * and product. This method is used to obtain a comprehensive list of all service
     * transactions, including those that are currently active and those that have
     * expired.
     *
     * @param subscriberIndex The index of the subscriber for whom to retrieve
     *            transactions.
     * @param productIndex The index of the product associated with the transactions.
     * @return A list of ServicesTransactions representing active and expired transactions
     *         for the specified subscriber and product. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveAndExpiredServiceTransactions(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveAndExpiredServiceTransactions(subscriberIndex, productIndex);
    }


    /**
     * Fetches all active service transactions for a subscriber based on a specific
     * service index. This method is useful for identifying all currently active
     * transactions associated with a given service, typically for management or reporting
     * purposes.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param planIndex The index of the plan under which the service falls.
     * @param serviceIndex The index of the service in question.
     * @return A list of active ServicesTransactions for the specified service
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServiceTansactionsByServiceIndex(Long subscriberIndex,
            long planIndex, int serviceIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveServiceTansactionsByServiceIndex(subscriberIndex, planIndex, serviceIndex);
    }


    /**
     * Fetches a list of active service transactions for a given subscriber and product.
     * This method is used to retrieve all transactions that are currently in effect and
     * have not expired or been terminated.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that are currently
     *         active @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Obtains a list of active service transactions for a subscriber and product that do
     * not have a fixed validity period. This method is used for services that are ongoing
     * without a predetermined end date.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of active ServicesTransactions without a fixed
     *         validity @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServiceTxnsOfSubscriberNotFixedValidity(
            Long subscriberIndex, long productIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveServiceTxnsOfSubscriberNotFixedValidity(subscriberIndex, productIndex);
    }


    /**
     * Obtains a set of allowed service identifier names that can be used to filter
     * service transactions. This method provides a way to retrieve all valid identifiers
     * which can be used in various transaction-related operations and validations.
     *
     * @return A Set of strings containing the names of allowed service
     *         identifiers. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getAllowedServiceIdentifiers()
    {
        return _servicesTransactionsLocalService.getAllowedServiceIdentifiers();
    }


    /**
     * Retrieves a list of blocked service transactions for a subscriber and product. This
     * method is used to list transactions that have been blocked due to various reasons
     * such as non-payment or fraud.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that are currently
     *         blocked @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getBlockServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getBlockServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Retrieves the existing inventory repository based on the inventory type and
     * associated service transactions. This method is used to fetch the inventory records
     * that match the given criteria for further processing or validation.
     *
     * @param inventoryTypeIndex The index representing the type of inventory to retrieve.
     * @param subscriberTransactions The service transactions associated with the
     *            subscriber.
     * @return The InventoryRepository instance containing the matched inventory
     *         records. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getExistingInventory(String inventoryTypeIndex,
            com.alepo.se.crm.subscriber.model.ServicesTransactions subscriberTransactions)
            throws com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _servicesTransactionsLocalService.getExistingInventory(inventoryTypeIndex, subscriberTransactions);
    }


    /**
     * Retrieves a list of expired service transactions for a given subscriber and
     * product. This method is used to fetch all transactions that have passed their
     * validity date and are no longer active.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that have expired @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getExpiredServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getExpiredServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Retrieves a list of frozen service transactions for a specific subscriber and
     * product.
     *
     * @param subscriberIndex The index of the subscriber whose frozen service
     *            transactions are to be retrieved.
     * @param productIndex The index of the product associated with the service
     *            transactions.
     * @return A list of ServicesTransactions that are currently frozen for the given
     *         subscriber and product. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getFreezeServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getFreezeServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _servicesTransactionsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Calculate the latest date until which services are valid for a given subscriber and
     * product, considering a list of service indexes. This method is typically used to
     * determine the end date of a service bundle or package for a subscriber.
     *
     * @param subscriberIndex The index of the subscriber in question.
     * @param productIndex The index of the product associated with the subscriber.
     * @param serviceIndexes A list of indexes representing the services for which the
     *            maximum date is to be calculated.
     * @return The latest valid date for the services.
     * @throws SystemException If there is a system-level failure during the calculation
     *             process.
     * @throws ParseException If there is an error parsing the date during the
     *             calculation. @AIGeneratedComment.
     */
    @Override
    public java.util.Date getMaxServiceDate(long subscriberIndex, long productIndex, java.util.List<Long> serviceIndexes)
            throws com.liferay.portal.kernel.exception.SystemException, java.text.ParseException
    {
        return _servicesTransactionsLocalService.getMaxServiceDate(subscriberIndex, productIndex, serviceIndexes);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _servicesTransactionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Fetches a list of pending service transactions for a subscriber and product. This
     * method is used to retrieve transactions that have been initiated but not yet
     * completed or confirmed.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that are in a pending
     *         state @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getPendingServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getPendingServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Retrieves a map of service identifiers for a given subscriber. This method is used
     * to obtain service-related identifiers that are unique to the subscriber, which may
     * be required for processing.
     *
     * @param subscriber The subscriber whose service identifiers are to be retrieved.
     * @return A map where keys are identifier names and values are the corresponding
     *         identifier values for the subscriber.
     * @throws PortalException If an issue occurs within the portal framework.
     * @throws SystemException If a system error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, String> getServiceIdentifiers(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceIdentifiers(subscriber);
    }


    /**
     * Determines the service index for a selected inventory item in relation to a
     * subscriber's transaction. This method is used to map an inventory item to a service
     * index that is relevant to a particular service transaction.
     *
     * @param inventoryItem The inventory item to find the service index for.
     * @param subscriberTransaction The subscriber's service transaction that is
     *            associated with the inventory item.
     * @return The service index that corresponds to the selected inventory item, or null
     *         if not found. @AIGeneratedComment.
     */
    @Override
    public Integer getServiceIndexForSelectInv(String inventoryItem, com.alepo.se.crm.subscriber.model.ServicesTransactions subscriberTransaction)
    {
        return _servicesTransactionsLocalService.getServiceIndexForSelectInv(inventoryItem, subscriberTransaction);
    }


    /**
     * Obtains a set of service options associated with a given subscriber. This method is
     * used to identify all the possible service options a subscriber is entitled to or is
     * currently using.
     *
     * @param users The subscriber whose service options are to be retrieved.
     * @return A set of strings representing the service options of the
     *         subscriber. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getServiceOptions(com.alepo.se.crm.subscriber.model.Subscriber users)
    {
        return _servicesTransactionsLocalService.getServiceOptions(users);
    }


    /**
     * Retrieves the value of a specific service parameter for a subscriber by searching
     * their active services.
     *
     * This method iterates through the subscriber's active service transactions, checks
     * for a parameter with the given name, and returns the value from the first
     * transaction where it is found.
     *
     * @param subscriber The subscriber object.
     * @param parameterName The name of the parameter to retrieve (e.g., "MSISDN").
     * @return The parameter value as a String, or null if not found.
     */
    @Override
    public String getServiceParameterValue(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String parameterName)
    {
        return _servicesTransactionsLocalService.getServiceParameterValue(subscriber, parameterName);
    }


    /**
     * Retrieves all service transactions associated with a subscriber and product. This
     * method includes all states of transactions, whether active, pending, expired, or
     * otherwise.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a comprehensive list of ServicesTransactions for the subscriber and product
     * @throws PortalException if a portal-specific error occurs
     * @throws SystemException if a system-level error occurs @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServicesOfSubscriber(Long subscriberIndex, long productIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServicesOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Fetches a list of service transactions that are candidates for cancellation for a
     * specific subscriber and product. This method is typically used to identify services
     * that a subscriber no longer wishes to maintain or that are no longer valid.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param productIndex The unique identifier for the product.
     * @return A list of service transactions that can be cancelled.
     * @throws PortalException If there is a portal-level exception encountered while
     *             processing.
     * @throws SystemException If there is a system-level exception encountered while
     *             processing. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServicesToCancel(long subscriberIndex, long productIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServicesToCancel(subscriberIndex, productIndex);
    }


    /**
     * Returns the services transactions with the primary key.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions
     * @throws PortalException if a services transactions with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions getServicesTransactions(long serviceTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _servicesTransactionsLocalService.getServicesTransactions(serviceTransactionIndex);
    }


    /**
     * Retrieves a list of service transactions for a subscriber that do not match a
     * specific state. This method is used to filter transactions based on their current
     * state, excluding those that are in the specified 'notEqualState'.
     *
     * @param subscriberIndex The index of the subscriber whose transactions are to be
     *            retrieved.
     * @param serviceOptionIndex The index of the service option applied to the
     *            transactions.
     * @param notEqualState The state that the transactions should not be in.
     * @return A list of ServicesTransactions that meet the specified criteria.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServicesTransactions(Long subscriberIndex,
            int serviceOptionIndex, int notEqualState) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServicesTransactions(subscriberIndex, serviceOptionIndex, notEqualState);
    }


    /**
     * Returns a range of all the services transactionses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of services transactionses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServicesTransactionses(int start, int end)
    {
        return _servicesTransactionsLocalService.getServicesTransactionses(start, end);
    }


    /**
     * Returns the number of services transactionses.
     *
     * @return the number of services transactionses
     */
    @Override
    public int getServicesTransactionsesCount()
    {
        return _servicesTransactionsLocalService.getServicesTransactionsesCount();
    }


    /**
     * Identifies service transactions for cancellation based on the provided subscriber
     * index, product index, and service options. This method filters the transactions
     * that match the given criteria and prepares them for cancellation.
     *
     * @param subscriberIndex The unique identifier of the subscriber.
     * @param productIndex The unique identifier of the product.
     * @param serviceOptions A list of service options that may be associated with the
     *            transactions to cancel.
     * @return A list of service transactions that are eligible for
     *         cancellation. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceToCancel(long subscriberIndex, long productIndex,
            java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceToCancel(subscriberIndex, productIndex, serviceOptions);
    }


    /**
     * Obtains a list of service options that a subscriber can purchase for a given
     * product. This method determines which service options are available for purchase by
     * comparing the provided options with the subscriber's existing services.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param productIndex The unique identifier for the product.
     * @param serviceOptions A list of potential service options to be considered for
     *            purchase.
     * @return A list of service options that the subscriber can
     *         purchase. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceToPurchase(long subscriberIndex, long productIndex,
            java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceToPurchase(subscriberIndex, productIndex, serviceOptions);
    }


    /**
     * Retrieves a list of service options available for renewal for a given subscriber
     * and product. This method filters through all service options and identifies which
     * ones are eligible for renewal based on the subscriber's current subscriptions.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param productIndex The unique identifier for the product.
     * @param serviceOptions A list of potential service options to be considered for
     *            renewal.
     * @return A list of service options that are eligible for
     *         renewal. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceToRenew(long subscriberIndex, long productIndex,
            java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceToRenew(subscriberIndex, productIndex, serviceOptions);
    }


    /**
     * Retrieves a service transaction record from the database based on the provided
     * ServicesTransactions object. This method is used for fetching the persisted state
     * of a service transaction, often for verification or update purposes.
     *
     * @param servicesTransactionsObj The ServicesTransactions object containing the
     *            identifiers used to locate the transaction in the database.
     * @return The retrieved ServicesTransactions record from the
     *         database. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions getServiceTransactionFromDB(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactionsObj)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException,
            com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionFromDB(servicesTransactionsObj);
    }


    /**
     * Retrieves a list of service transactions for a particular service index. This
     * method simplifies the process of obtaining all transactions associated with a
     * specific service identified by the service index.
     *
     * @param serviceIndex The index of the service for which transactions are to be
     *            retrieved.
     * @return A list of service transactions associated with the specified service index.
     * @throws SystemException if there is an issue accessing the
     *             transactions. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactions(long serviceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactions(serviceIndex);
    }


    /**
     * Retrieves a list of service transactions for a specific subscriber, service, and
     * service option combination. This method is commonly used to audit or manage a
     * subscriber's service transactions.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param serviceIndex The index representing the service.
     * @param serviceOptionIndex The index representing the service option.
     * @return A list of matching service transactions.
     * @throws SystemException If there is a system-level exception encountered while
     *             processing. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactions(long subscriberIndex, int serviceIndex,
            int serviceOptionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactions(subscriberIndex, serviceIndex, serviceOptionIndex);
    }


    /**
     * Fetches a list of service transactions based on a given service index and service
     * option index. This method is used to retrieve specific transactions that match the
     * provided indices, which represent particular service configurations.
     *
     * @param serviceIndex The index representing a specific service.
     * @param serviceOptionIndex The index representing a specific option within the
     *            service.
     * @return A list of service transactions that match the given indices.
     * @throws SystemException if there is an issue retrieving the transactions from the
     *             system. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactions(long serviceIndex, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactions(serviceIndex, serviceOptionIndex);
    }


    /**
     * Retrieves a specific service transaction for a subscriber based on the subscriber
     * index and service index. This method is used to fetch a particular service
     * transaction in scenarios where the exact service is known.
     *
     * @param subscriberIndex The index of the subscriber whose service transaction is to
     *            be retrieved.
     * @param serviceIndex The index of the service associated with the transaction.
     * @return The ServicesTransactions object corresponding to the specified
     *         indices. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions getServiceTransactionsBySubscriberAndService(long subscriberIndex, int serviceIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriberAndService(subscriberIndex, serviceIndex);
    }


    /**
     * Retrieves all service transactions associated with a given subscriber index. This
     * method is useful for obtaining the full list of services that a subscriber is
     * using.
     *
     * @param subscriberIndex The index of the subscriber whose service transactions are
     *            to be fetched.
     * @return A list of ServicesTransactions associated with the specified subscriber
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsBySubscriberIndex(long subscriberIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriberIndex(subscriberIndex);
    }


    /**
     * Retrieves a list of service transactions associated with a specific subscription
     * identifier index. This method is used to gather all service transactions linked to
     * a particular subscription identifier, regardless of their state.
     *
     * @param subscriptionIdentifierIndex The index of the subscription identifier for
     *            which to retrieve transactions.
     * @return A list of ServicesTransactions associated with the given subscription
     *         identifier index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndex(
            long subscriptionIdentifierIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a list of service transactions for a given subscription identifier index
     * and transaction state. This method filters service transactions based on the
     * subscription identifier and a specific state (e.g., active, suspended).
     *
     * @param subscriptionIdentifierIndex The index of the subscription identifier to
     *            filter by.
     * @param state The state of the service transactions to retrieve.
     * @return A list of ServicesTransactions matching the specified
     *         criteria. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndexAndState(
            long subscriptionIdentifierIndex, int state) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
    }


    /**
     * Retrieves all service transactions for a subscriber related to a particular product
     * index. This method is used to gather a comprehensive list of transactions for a
     * subscriber, which can then be used for analysis, reporting, or further processing.
     *
     * @param subscriberIndex The index of the subscriber whose transactions are to be
     *            retrieved.
     * @param productIndex The product index for which transactions are being sought.
     * @return A list of all ServicesTransactions associated with the specified product
     *         index. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Retrieves a list of service transactions representing services that have been
     * cancelled for a given subscriber. This method is used to audit and manage service
     * cancellations, ensuring that subscribers are not billed for services they have
     * elected to discontinue.
     *
     * @param subscriberIndex The index of the subscriber to retrieve cancelled services
     *            for.
     * @param planIndex The index of the plan to filter the cancelled services.
     * @return A list of ServicesTransactions corresponding to cancelled services.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is an issue accessing the system's
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberCancelServices(long subscriberIndex, long planIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberCancelServices(subscriberIndex, planIndex);
    }


    /**
     * Retrieves a list of service transactions for services that have not been cancelled
     * for a subscriber. This method is important for understanding the active service
     * portfolio of a subscriber and ensuring that only active services are considered for
     * billing and service delivery.
     *
     * @param subscriberIndex The index of the subscriber to retrieve non-cancelled
     *            services for.
     * @param planIndex The index of the plan to filter the non-cancelled services.
     * @return A list of ServicesTransactions for non-cancelled services.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is an issue accessing the system's
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberNonCancelServices(long subscriberIndex, long planIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberNonCancelServices(subscriberIndex, planIndex);
    }


    /**
     * Obtains service transactions associated with a particular subscriber and product
     * that are linked to a specific token. This method is typically used to identify
     * transactions that are part of a session or temporary operation.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions associated with the specified
     *         token @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberServiceTransactionsForToken(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberServiceTransactionsForToken(subscriberIndex, productIndex);
    }


    /**
     * Retrieves a list of service transactions for services that are currently suspended
     * for a subscriber. This method is vital for managing subscriber services that may be
     * temporarily inactive due to various reasons, such as non-payment or service
     * migration.
     *
     * @param subscriberIndex The index of the subscriber to retrieve suspended services
     *            for.
     * @param planIndex The index of the plan to filter the suspended services.
     * @return A list of ServicesTransactions for suspended services.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is an issue accessing the system's
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberSuspendedServices(long subscriberIndex, long planIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberSuspendedServices(subscriberIndex, planIndex);
    }


    /**
     * Retrieves a set of subscription tokens associated with a given subscriber. This
     * method is used to obtain all tokens that represent the subscriber's current
     * subscriptions.
     *
     * @param subscriber The Subscriber object for whom to retrieve subscription tokens.
     * @return A set of strings representing the subscriber's subscription
     *         tokens. @AIGeneratedComment.
     */
    @Override
    public java.util.Set<String> getSubscriptionToken(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
    {
        return _servicesTransactionsLocalService.getSubscriptionToken(subscriber);
    }


    /**
     * Retrieves a map of service transactions that are ready for provisioning based on
     * the current transaction. This method filters and organizes transactions that need
     * to be provisioned next based on business logic.
     *
     * @param currentTransaction The current service transaction used as a basis for
     *            determining which transactions are ready for provisioning.
     * @return A map of service transactions keyed by a unique identifier, ready for
     *         provisioning. @AIGeneratedComment.
     */
    @Override
    public java.util.Map<String, com.alepo.se.crm.subscriber.model.ServicesTransactions> getTransactionsForProvisioning(
            com.alepo.se.crm.subscriber.model.ServicesTransactions currentTransaction)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTransactionsForProvisioning(currentTransaction);
    }


    /**
     * Retrieves a list of service transactions that have the same identifier as the
     * current transaction but are not in the specified states. This method is useful for
     * identifying related transactions that are in different stages of processing.
     *
     * @param currentTransaction The current service transaction to use as a reference for
     *            the identifier.
     * @param states A string representing the states that the retrieved transactions
     *            should not be in.
     * @return A list of service transactions matching the criteria. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getTransactionsWithIdentifierAndNotEqualStates(
            com.alepo.se.crm.subscriber.model.ServicesTransactions currentTransaction, String states)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTransactionsWithIdentifierAndNotEqualStates(currentTransaction, states);
    }


    /**
     * Retrieves transactions for a subscriber that have the same service but different
     * service options. This method is used to identify transactions within the same
     * service category but with variations in the options they include, which may affect
     * billing or service delivery.
     *
     * @param subscriber The subscriber for whom the transactions are to be retrieved.
     * @param serviceIndex The index of the service to match transactions against.
     * @param serviceOptionIndex The index of the service option to differentiate
     *            transactions.
     * @param dateStamp The date stamp to filter transactions that occurred on or after
     *            this date.
     * @param subscriptionIdentifierIndex The index of the subscription identifier to
     *            narrow down the search.
     * @return A list of ServicesTransactions that meet the criteria.
     * @throws SystemException If there is an issue accessing the system's
     *             data. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getTransactionWithSameServiceAndDifferentServiceOption(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, int serviceIndex, int serviceOptionIndex, java.util.Date dateStamp,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTransactionWithSameServiceAndDifferentServiceOption(subscriber, serviceIndex, serviceOptionIndex,
                dateStamp, subscriptionIdentifierIndex);
    }


    /**
     * Retrieves a list of service transactions based on the validity of the drive account
     * associated with a subscriber. This method is used to fetch transactions that are
     * within the valid date range of a subscriber's drive account, which is essential for
     * maintaining accurate service records.
     *
     * @param subscriber The subscriber whose transactions are to be retrieved.
     * @return A list of valid service transactions associated with the subscriber's drive
     *         account.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getTxnsByDriveAccountValidity(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTxnsByDriveAccountValidity(subscriber);
    }


    /**
     * Determines if it is appropriate to drive the account validity for operations like
     * canceling, blocking, or freezing service transactions of a subscriber. This method
     * checks certain conditions based on the provided identifiers to make such a
     * decision.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param identifierKey the key used to identify the specific condition or rule
     * @param identifierValue the value associated with the identifierKey
     * @return true if the account validity should be driven, false otherwise
     * @throws PortalException if a portal-specific error occurs
     * @throws SystemException if a system-level error occurs @AIGeneratedComment.
     */
    @Override
    public boolean isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, String identifierKey,
            String identifierValue) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(subscriberIndex,
                identifierKey, identifierValue);
    }


    /**
     * Checks whether a subscriber has a specific service with a particular service
     * option. This method is useful for validating a subscriber's service enrollment and
     * eligibility for certain operations or promotions based on their service portfolio.
     *
     * @param subscriber The subscriber to check for service enrollment.
     * @param serviceIndex The index of the service to check against.
     * @param serviceOptionIndex The index of the service option to check against.
     * @param dateStamp The date stamp to consider for the service enrollment check.
     * @return true if the subscriber has the service and service option; false otherwise.
     * @throws SystemException If there is an issue accessing the system's
     *             data. @AIGeneratedComment.
     */
    @Override
    public boolean isSubscriberHaveThisService(com.alepo.se.crm.subscriber.model.Subscriber subscriber, int serviceIndex, int serviceOptionIndex,
            java.util.Date dateStamp) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.isSubscriberHaveThisService(subscriber, serviceIndex, serviceOptionIndex, dateStamp);
    }


    /**
     * Checks if the specified subscriber currently has the given service option. This
     * method is used to verify whether a service option is already associated with a
     * subscriber, typically before attempting to add or renew the service option.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param serviceOption The service option to check against the subscriber's services.
     * @return True if the subscriber has the service option, false otherwise.
     * @throws SystemException If there is a system-level exception encountered while
     *             processing. @AIGeneratedComment.
     */
    @Override
    public boolean isSubscriberHaveThisServiceOption(long subscriberIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.isSubscriberHaveThisServiceOption(subscriberIndex, serviceOption);
    }


    /**
     * Processes paired service parameters for a given transaction and updates the
     * transaction accordingly. This method is crucial for handling service options that
     * are paired with specific parameters, ensuring that the transaction reflects the
     * correct service state.
     *
     * @param servicesTransaction The services transaction to be updated.
     * @param inputDataParam A map containing the input data parameters.
     * @param serviceOption The service option related to the parameter.
     * @param subscriber The subscriber associated with the service transaction.
     * @param subscriberDetail Additional details about the subscriber.
     * @param isNewTransaction Indicates if the transaction is new or existing.
     * @return true if the paired service parameter was processed successfully, false
     *         otherwise. @AIGeneratedComment.
     */
    @Override
    public boolean processPairedServiceParameter(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction,
            java.util.Map<String, String> inputDataParam, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail,
            boolean isNewTransaction) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _servicesTransactionsLocalService.processPairedServiceParameter(servicesTransaction, inputDataParam, serviceOption, subscriber,
                subscriberDetail, isNewTransaction);
    }


    /**
     * Processes the deposit amount for a service transaction, applying any deposit
     * waivers. Throws exceptions if the processing fails due to system issues or rollback
     * conditions.
     *
     * @param serviceTransaction The service transaction for which the deposit amount is
     *            to be processed.
     * @param serviceOptions The service options that may influence the deposit
     *            processing.
     * @param depositWaiverAmount The amount of deposit to be waived, if applicable.
     * @param contractIndex The index of the contract under which the service transaction
     *            falls.
     * @throws SystemException If a system error occurs during processing.
     * @throws AlepoRollBackException If conditions require the transaction to be rolled
     *             back. @AIGeneratedComment.
     */
    @Override
    public void processServiceDepositAmount(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String depositWaiverAmount, long contractIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.processServiceDepositAmount(serviceTransaction, serviceOptions, depositWaiverAmount, contractIndex);
    }


    /**
     * Processes the setup fee for a service transaction, applying any applicable waivers.
     * Throws exceptions if the processing fails due to system issues or rollback
     * conditions.
     *
     * @param serviceTransaction The service transaction for which the setup fee is to be
     *            processed.
     * @param serviceOptions The service options that may influence the setup fee
     *            processing.
     * @param setUpFeeWaiverAmount The amount of setup fee to be waived, if applicable.
     * @param contractIndex The index of the contract under which the service transaction
     *            falls.
     * @throws SystemException If a system error occurs during processing.
     * @throws AlepoRollBackException If conditions require the transaction to be rolled
     *             back. @AIGeneratedComment.
     */
    @Override
    public void processServiceSetupFeeAmount(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String setUpFeeWaiverAmount, long contractIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.processServiceSetupFeeAmount(serviceTransaction, serviceOptions, setUpFeeWaiverAmount, contractIndex);
    }


    /**
     * Processes the shared inventory for a given subscriber based on the transaction
     * index and input parameters. This method is used to handle inventory that is shared
     * across multiple subscribers or services. It updates the inventory records and
     * subscriber details accordingly.
     *
     * @param serviceTransactionIndex The index of the service transaction.
     * @param inputDataParam A map containing input parameters required for processing.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public void processSharedInventory(long serviceTransactionIndex, java.util.Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.processSharedInventory(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail);
    }


    /**
     * Executes the purchase of a service for a given subscriber. This method handles the
     * entire process of service acquisition including validation of subscriber details,
     * application of service options, and updating the system with the transaction data.
     *
     * @param subscriber The subscriber who is purchasing the service.
     * @param subscriberDetail Detailed information about the subscriber.
     * @param serviceOption The service options to apply to the purchase.
     * @param inputDataParam Additional input parameters required for processing the
     *            service purchase.
     * @return A ServicesTransactions object representing the completed transaction.
     * @throws Exception If there is a failure during the service purchase
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions purchaseService(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            java.util.Map<String, String> inputDataParam) throws Exception
    {
        return _servicesTransactionsLocalService.purchaseService(subscriber, subscriberDetail, serviceOption, inputDataParam);
    }


    /**
     * Renews an existing service transaction for a subscriber using the specified service
     * options. This method updates the service transaction to reflect the new state after
     * renewal. It is typically called when a subscription service period has ended, and
     * the subscriber wishes to continue the service.
     *
     * @param serviceTransaction The current service transaction that needs to be renewed.
     * @param serviceOption The service options to apply to the renewal transaction.
     * @param subscriber The subscriber who owns the service transaction.
     * @return The updated service transaction post renewal. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions renewServiceTransaction(
            com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.renewServiceTransaction(serviceTransaction, serviceOption, subscriber);
    }


    /**
     * Reverts changes made by a service transaction. This method is used to undo a
     * transaction, typically in the event of a failure or cancellation.
     *
     * @param servicesTransactions the ServicesTransactions object to be rolled back
     * @return the rolled-back ServicesTransactions object
     * @throws SystemException if a system-level error occurs during the
     *             rollback @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions rollBackServicesTransactions(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.rollBackServicesTransactions(servicesTransactions);
    }


    /**
     * Sets the end date for a service transaction based on the associated service option
     * and subscriber. This method calculates the appropriate end date for a service
     * transaction and applies it, which is essential for tracking service durations and
     * expirations.
     *
     * @param servicesTransaction The transaction to be updated with an end date.
     * @param serviceOption The service option that influences the end date calculation.
     * @param subscriber The subscriber related to the transaction.
     * @return The updated services transaction with the new end date
     *         set. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions setEndDate(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.setEndDate(servicesTransaction, serviceOption, subscriber);
    }


    /**
     * Sets the end date for a transaction with a specified interval period. This method
     * is responsible for calculating and setting the end date of a service transaction,
     * taking into account the interval period and the type of transaction.
     *
     * @param servicesTransactions The transaction for which the end date is to be set.
     * @param intervalPeriod The period of time (in milliseconds) to be added to the
     *            current date to calculate the end date.
     * @param transactionType The type of transaction being processed.
     * @param durationOption The duration option that affects how the interval is
     *            applied. @AIGeneratedComment.
     */
    @Override
    public void setEndDateWithInterval(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions, long intervalPeriod,
            String transactionType, String durationOption) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.setEndDateWithInterval(servicesTransactions, intervalPeriod, transactionType, durationOption);
    }


    /**
     * Sets a parameter value in a specified column for a given service transaction. This
     * method is used to update a specific column in a database table with the value
     * provided in the input data for the associated service transaction.
     *
     * @param inputData The data to be set as a parameter value.
     * @param storeValueIn The name of the column where the input data will be set.
     * @param servicesTransaction The service transaction associated with this parameter
     *            value. @AIGeneratedComment.
     */
    @Override
    public void setParameterValueInColumn(String inputData, String storeValueIn,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _servicesTransactionsLocalService.setParameterValueInColumn(inputData, storeValueIn, servicesTransaction);
    }


    /**
     * Initiates the services associated with a transaction when a subscriber connects for
     * the first time. This method is typically called to activate services when a new
     * subscriber initially connects to the network.
     *
     * @param serviceTransaction The ServicesTransactions object representing the services
     *            to start.
     * @param subscriber The Subscriber object representing the subscriber initiating the
     *            connection. @AIGeneratedComment.
     */
    @Override
    public void startOnFirstConnect(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.startOnFirstConnect(serviceTransaction, subscriber);
    }


    /**
     * Stores the input data as a parameter value in the specified column and table,
     * associated with a service transaction. This method is typically used to persist
     * transaction-specific parameters to the database for record-keeping and further
     * processing.
     *
     * @param inputData The data to be stored as a parameter value.
     * @param columnName The name of the column where the input data will be stored.
     * @param tableName The name of the table where the column resides.
     * @param servicesTransaction The service transaction associated with this parameter
     *            value. @AIGeneratedComment.
     */
    @Override
    public void storeParameterValue(String inputData, String columnName, String tableName,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _servicesTransactionsLocalService.storeParameterValue(inputData, columnName, tableName, servicesTransaction);
    }


    /**
     * Suspends a service transaction as of the specified suspend date. This method
     * updates the transaction's status to suspended and records the date of suspension,
     * which can be used for billing or service resumption purposes.
     *
     * @param serviceTransaction The service transaction to suspend.
     * @param suspendDate The date on which the service is to be suspended.
     * @throws PortalException if there are issues with the portal's operations during
     *             suspension.
     * @throws SystemException if there is a system-level error preventing the
     *             suspension. @AIGeneratedComment.
     */
    @Override
    public void suspendService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, java.util.Date suspendDate)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.suspendService(serviceTransaction, suspendDate);
    }


    /**
     * Suspend specific services and service options for a subscriber based on a dunning
     * action. This method allows for targeted suspension of services by specifying names
     * and options of the services to be suspended. It is typically used in response to
     * non-compliance with billing or service policies.
     *
     * @param subscriber The subscriber whose services are to be suspended.
     * @param dunningAction The dunning action that triggered the suspension.
     * @param suspendDate The date when the suspension should take effect.
     * @param serviceName A StringJoiner containing the names of the services to suspend.
     * @param serviceOptionName A StringJoiner containing the names of the service options
     *            to suspend.
     * @throws PortalException If the suspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the suspension
     *             process. @AIGeneratedComment.
     */
    @Override
    public void suspendSubscriberActionServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String dunningAction,
            java.util.Date suspendDate, java.util.StringJoiner serviceName, java.util.StringJoiner serviceOptionName)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.suspendSubscriberActionServices(subscriber, dunningAction, suspendDate, serviceName, serviceOptionName);
    }


    /**
     * Suspend all services for a given subscriber as of a specified date. This method is
     * used to temporarily disable access to all services for a subscriber, typically in
     * the case of overdue payments or other compliance issues.
     *
     * @param subscriber The subscriber whose services are to be suspended.
     * @param suspendDate The date when the suspension should take effect.
     * @throws PortalException If the suspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the suspension
     *             process. @AIGeneratedComment.
     */
    @Override
    public void suspendSubscriberServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date suspendDate)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.suspendSubscriberServices(subscriber, suspendDate);
    }


    /**
     * Unfreezes a service transaction and optionally extends its validity period. This
     * method is used to reactivate a previously frozen service, with the option to extend
     * the service's validity based on the interval period provided.
     *
     * @param serviceTransactionObj The ServicesTransactions object representing the
     *            service to unfreeze.
     * @param intervalPeriod The period in milliseconds by which to extend the service's
     *            validity, if applicable.
     * @param extendValidity A boolean indicating whether to extend the service's validity
     *            period. @AIGeneratedComment.
     */
    @Override
    public void unFreezeService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj, long intervalPeriod,
            boolean extendValidity) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unFreezeService(serviceTransactionObj, intervalPeriod, extendValidity);
    }


    /**
     * Re-activate a previously suspended service transaction. This method is used to lift
     * the suspension on a service, allowing the subscriber to use it again. It is
     * typically called after a subscriber has resolved the issues that led to the
     * suspension.
     *
     * @param serviceTransaction The service transaction that is to be unsuspended.
     * @throws PortalException If the unsuspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the unsuspension
     *             process.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public void unSuspendService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unSuspendService(serviceTransaction);
    }


    /**
     * Lift the suspension on specific services for a subscriber based on a dunning
     * action. This method reverses the suspension applied by the
     * suspendSubscriberActionServices method, typically after the subscriber has taken
     * corrective action.
     *
     * @param subscriber The subscriber whose service suspensions are to be lifted.
     * @param dunningAction The dunning action associated with the services to be
     *            unsuspended. @AIGeneratedComment.
     */
    @Override
    public void unSuspendSubscriberActionServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String dunningAction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unSuspendSubscriberActionServices(subscriber, dunningAction);
    }


    /**
     * Re-activate all services for a given subscriber. This method is used to remove the
     * suspension from all services of a subscriber, typically after the subscriber has
     * addressed the reasons for the original suspension, such as settling an overdue
     * bill.
     *
     * @param subscriber The subscriber whose service suspensions are to be lifted.
     * @throws PortalException If the unsuspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the unsuspension
     *             process.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    @Override
    public void unSuspendSubscriberServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unSuspendSubscriberServices(subscriber);
    }


    /**
     * Updates the end date in priority tokens associated with a given
     * ServicesTransactions object. This method ensures that the priority tokens reflect
     * the correct end date as per the latest updates in the service transaction.
     *
     * @param serviceTxn The ServicesTransactions object containing the priority tokens to
     *            update.
     * @throws PortalException If there is an issue with the portal's internal operations.
     * @throws SystemException If there is a system-level error preventing the
     *             update. @AIGeneratedComment.
     */
    @Override
    public void updateEndateInPriorityTokens(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTxn)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.updateEndateInPriorityTokens(serviceTxn);
    }


    /**
     * Updates the services transactions in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ServicesTransactionsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param servicesTransactions the services transactions
     * @return the services transactions that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions updateServicesTransactions(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions)
    {
        return _servicesTransactionsLocalService.updateServicesTransactions(servicesTransactions);
    }


    /**
     * Updates a service transaction with the provided input parameters and subscriber
     * details. This method is used to modify the existing records of a service
     * transaction to reflect changes in subscriber details or other transaction-related
     * parameters.
     *
     * @param serviceTransactionIndex The index of the service transaction to update.
     * @param inputDataParam A map containing input parameters for the update.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public void updateServiceTransaction(long serviceTransactionIndex, java.util.Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail);
    }


    /**
     * Updates a service transaction with additional input parameters and subscriber
     * details, taking into account if the request is a dependent one. This method is
     * responsible for updating the records of a service transaction that might be
     * affected by other transactions or dependencies.
     *
     * @param serviceTransactionIndex The index of the service transaction to update.
     * @param inputDataParam A map containing input parameters for the update.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     * @param isDependentRequest A flag indicating if the request is dependent on other
     *            transactions.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public void updateServiceTransaction(long serviceTransactionIndex, java.util.Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail,
            boolean isDependentRequest) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail,
                isDependentRequest);
    }


    /**
     * Checks if a service transaction is eligible for cancellation as of the provided
     * current date. This method may involve checking the service's status, duration, and
     * other conditions that affect its eligibility for cancellation.
     *
     * @param servicesTransactions The service transactions to evaluate for cancellation
     *            eligibility.
     * @param currentDate The date against which the eligibility is to be
     *            checked. @AIGeneratedComment.
     */
    @Override
    public void validateIfServiceEligibleToCancel(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions,
            java.util.Date currentDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.validateIfServiceEligibleToCancel(servicesTransactions, currentDate);
    }


    /**
     * Validates the provisioning of a service based on predefined loyalty program
     * parameters. This method checks the eligibility of the subscriber for a particular
     * service option according to the input parameters.
     *
     * @param subscriber The subscriber whose service is being validated.
     * @param serviceOption The service option to be validated against the subscriber's
     *            eligibility.
     * @param inputParameters A map containing key-value pairs of parameters required for
     *            validation. @AIGeneratedComment.
     */
    @Override
    public void validatePLPService(com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            java.util.Map<String, String> inputParameters) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.validatePLPService(subscriber, serviceOption, inputParameters);
    }


    @Override
    public ServicesTransactionsLocalService getWrappedService()
    {
        return _servicesTransactionsLocalService;
    }


    @Override
    public void setWrappedService(ServicesTransactionsLocalService servicesTransactionsLocalService)
    {
        _servicesTransactionsLocalService = servicesTransactionsLocalService;
    }

    private ServicesTransactionsLocalService _servicesTransactionsLocalService;
}