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
     * This method persist the service transaction to database.
     *
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @param inputDataParam the input data param
     * @return the services transactions
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Adjusts the validity of a service.
     *
     * @param subscriber the subscriber
     * @param transactionType the transaction type
     * @param durationOption the duration option
     * @param duration the duration
     * @return the list
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the renewed service transaction object.
     *
     * @param serviceTransaction the service transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @return the services transactions
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions approveServiceTransaction(
            com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.approveServiceTransaction(serviceTransaction, serviceOption, subscriber);
    }


    @Override
    public java.util.Date calculateEndDate(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.calculateEndDate(servicesTransaction, serviceOption, subscriber);
    }


    /**
     * Cancels the service transactions of a subscriber.
     *
     * @param serviceTransaction the service transaction
     * @param subscriber the subscriber
     * @param option the option
     * @param requestDateTime the request date time
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * cancelServiceTransaction method copied to skip setting endDate as billing will
     * handle it.
     *
     * @param serviceTransactionObj
     * @param subscriber
     * @param option
     * @param requestDateTime
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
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
     * Checks and releases the inventory associated with the service transaction object.
     *
     * @param serviceTransaction the service transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public void checkAndReleaseInventories(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.checkAndReleaseInventories(serviceTransaction);
    }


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
     * Sets the service transaction to expire state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void expireService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.expireService(serviceTransactionObj);
    }


    /**
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> fetchAllServiceTrasnactionUsingServiceIdentifier(
            String serviceIdentifierName, String serviceIdentifierValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.fetchAllServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(
            String serviceIdentifierName, String serviceIdentifierValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName,
                serviceIdentifierValue);
    }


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
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException This method is used to fetch 'Active / Expired / Partial
     *             Suspended / Suspended' services.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> fetchServiceTrasnactionUsingServiceIdentifier(
            String serviceIdentifierName, String serviceIdentifierValue) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.fetchServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    /**
     * Sets the service transaction to freeze state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveAndExpiredServiceTransactions(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveAndExpiredServiceTransactions(subscriberIndex, productIndex);
    }


    /**
     * Returns the list of active service transactions of a subscriber via service index.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @return Active service transactions
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServiceTansactionsByServiceIndex(Long subscriberIndex,
            long planIndex, int serviceIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveServiceTansactionsByServiceIndex(subscriberIndex, planIndex, serviceIndex);
    }


    /**
     * Returns the list of active service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Returns the list of active service transactions of a subscriber which are not fixed
     * validity services.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServiceTxnsOfSubscriberNotFixedValidity(
            Long subscriberIndex, long productIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getActiveServiceTxnsOfSubscriberNotFixedValidity(subscriberIndex, productIndex);
    }


    @Override
    public java.util.Set<String> getAllowedServiceIdentifiers()
    {
        return _servicesTransactionsLocalService.getAllowedServiceIdentifiers();
    }


    /**
     * Returns the list of block service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getBlockServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getBlockServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Returns the existing inventory repository associated with the service transaction.
     * Returns null, if no inventory is associated with the service transaction.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param subscriberTransactions the subscriber transactions
     * @return the existing inventory
     * @throws NumberFormatException the number format exception
     * @throws SystemException the system exception
     */
    @Override
    public com.alepo.se.crm.inventory.model.InventoryRepository getExistingInventory(String inventoryTypeIndex,
            com.alepo.se.crm.subscriber.model.ServicesTransactions subscriberTransactions)
            throws com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _servicesTransactionsLocalService.getExistingInventory(inventoryTypeIndex, subscriberTransactions);
    }


    /**
     * Returns the list of expired service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of expire service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getExpiredServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getExpiredServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Returns the list of freeze service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the maximum service end date.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param serviceIndexes the service indexes
     * @return the max service date
     * @throws SystemException the system exception
     * @throws ParseException the parse exception
     * @throws ParseException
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


    @Override
    public java.util.Map<String, String> getServiceIdentifiers(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceIdentifiers(subscriber);
    }


    @Override
    public Integer getServiceIndexForSelectInv(String inventoryItem, com.alepo.se.crm.subscriber.model.ServicesTransactions subscriberTransaction)
    {
        return _servicesTransactionsLocalService.getServiceIndexForSelectInv(inventoryItem, subscriberTransaction);
    }


    @Override
    public java.util.Set<String> getServiceOptions(com.alepo.se.crm.subscriber.model.Subscriber users)
    {
        return _servicesTransactionsLocalService.getServiceOptions(users);
    }


    /**
     * Returns the list of service transactions of a Un approved subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServicesOfSubscriber(Long subscriberIndex, long productIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServicesOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Cancels the service and retrieves the list of services for a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return the services to cancel
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the list of service transactions based on service option index and
     * subscriber index.
     *
     * @param subscriberIndex the subscriber index
     * @param serviceOptionIndex the service option index
     * @param notEqualState the not equal state
     * @return Active service transactions
     * @throws SystemException the system exception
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
     * Returns the list of services that belongs to a specific product and subscriber and
     * that are not in cancelled state. It also filters the list of service transactions
     * which belongs to a specific service option.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param serviceOptions the service options
     * @return the service to cancel
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceToCancel(long subscriberIndex, long productIndex,
            java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceToCancel(subscriberIndex, productIndex, serviceOptions);
    }


    /**
     * Allows the subscriber to purchase a service from the available services.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param serviceOptions the service options
     * @return the service to purchase
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceToPurchase(long subscriberIndex, long productIndex,
            java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceToPurchase(subscriberIndex, productIndex, serviceOptions);
    }


    @Override
    public java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceToRenew(long subscriberIndex, long productIndex,
            java.util.List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceToRenew(subscriberIndex, productIndex, serviceOptions);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions getServiceTransactionFromDB(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactionsObj)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException,
            com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionFromDB(servicesTransactionsObj);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactions(long serviceIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactions(serviceIndex);
    }


    /**
     * Returns the service transaction of a subscriber based on subscriber index, service
     * index and service option index.
     *
     * @param subscriberIndex the subscriber index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the service transactions
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactions(long subscriberIndex, int serviceIndex,
            int serviceOptionIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactions(subscriberIndex, serviceIndex, serviceOptionIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactions(long serviceIndex, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactions(serviceIndex, serviceOptionIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions getServiceTransactionsBySubscriberAndService(long subscriberIndex, int serviceIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriberAndService(subscriberIndex, serviceIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsBySubscriberIndex(long subscriberIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriberIndex(subscriberIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndex(
            long subscriptionIdentifierIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndexAndState(
            long subscriptionIdentifierIndex, int state) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
    }


    /**
     * Returns the list of service transactions for a subscriber based on the parameter
     * passed.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param state the state
     * @return list of suspended service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Returns the list of cancelled services of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber cancel services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberCancelServices(long subscriberIndex, long planIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberCancelServices(subscriberIndex, planIndex);
    }


    /**
     * Returns the list of active services of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber non cancel services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberNonCancelServices(long subscriberIndex, long planIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberNonCancelServices(subscriberIndex, planIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberServiceTransactionsForToken(Long subscriberIndex,
            long productIndex) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberServiceTransactionsForToken(subscriberIndex, productIndex);
    }


    /**
     * Returns the list of suspended services of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber suspended services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSubscriberSuspendedServices(long subscriberIndex, long planIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getSubscriberSuspendedServices(subscriberIndex, planIndex);
    }


    /**
     * Provide all the subscriptions of the provided subscribers.
     *
     * @param subscriber
     * @return
     */
    @Override
    public java.util.Set<String> getSubscriptionToken(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
    {
        return _servicesTransactionsLocalService.getSubscriptionToken(subscriber);
    }


    @Override
    public java.util.Map<String, com.alepo.se.crm.subscriber.model.ServicesTransactions> getTransactionsForProvisioning(
            com.alepo.se.crm.subscriber.model.ServicesTransactions currentTransaction)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTransactionsForProvisioning(currentTransaction);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getTransactionsWithIdentifierAndNotEqualStates(
            com.alepo.se.crm.subscriber.model.ServicesTransactions currentTransaction, String states)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTransactionsWithIdentifierAndNotEqualStates(currentTransaction, states);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getTransactionWithSameServiceAndDifferentServiceOption(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, int serviceIndex, int serviceOptionIndex, java.util.Date dateStamp,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTransactionWithSameServiceAndDifferentServiceOption(subscriber, serviceIndex, serviceOptionIndex,
                dateStamp, subscriptionIdentifierIndex);
    }


    /**
     * @param subscriber
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getTxnsByDriveAccountValidity(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.getTxnsByDriveAccountValidity(subscriber);
    }


    /**
     * Returns drive account validity for blocked,freeze and cancel service transactions
     * of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return is Exist drive Account validity of subscriber service
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public boolean isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, String identifierKey,
            String identifierValue) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(subscriberIndex,
                identifierKey, identifierValue);
    }


    @Override
    public boolean isSubscriberHaveThisService(com.alepo.se.crm.subscriber.model.Subscriber subscriber, int serviceIndex, int serviceOptionIndex,
            java.util.Date dateStamp) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.isSubscriberHaveThisService(subscriber, serviceIndex, serviceOptionIndex, dateStamp);
    }


    @Override
    public boolean isSubscriberHaveThisServiceOption(long subscriberIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.isSubscriberHaveThisServiceOption(subscriberIndex, serviceOption);
    }


    /**
     * Maps the service parameters with service transaction column based on the values
     * stored in it.
     *
     * @param servicesTransaction the services transaction
     * @param inputDataParam the input data param
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Processes deposit waiver amount for service transactions.
     *
     * @param serviceTransaction The service transaction object to be processed.
     * @param serviceOptions The associated service options.
     * @param depositWaiverAmount The deposit waiver amount as a String.
     * @param contractIndex The contract index associated with the user.
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception This method validates
     *             and compares the waiver amount against the actual deposit fees, setting
     *             the deposit waiver amount within the service transaction if valid.
     */
    @Override
    public void processServiceDepositAmount(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String depositWaiverAmount, long contractIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.processServiceDepositAmount(serviceTransaction, serviceOptions, depositWaiverAmount, contractIndex);
    }


    /**
     * Processes setup fee waiver amount for service transactions.
     *
     * @param serviceTransaction The service transaction object to be processed.
     * @param serviceOptions The associated service options.
     * @param setUpFeeWaiverAmount The setup fee waiver amount as a String.
     * @param contractIndex The contract index associated with the user.
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo rollback exception This method validates
     *             and compares the waiver amount against the actual setup fees, setting
     *             the setup fee waiver amount within the service transaction if valid.
     */
    @Override
    public void processServiceSetupFeeAmount(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOptions, String setUpFeeWaiverAmount, long contractIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.processServiceSetupFeeAmount(serviceTransaction, serviceOptions, setUpFeeWaiverAmount, contractIndex);
    }


    @Override
    public void processSharedInventory(long serviceTransactionIndex, java.util.Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.processSharedInventory(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions purchaseService(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            java.util.Map<String, String> inputDataParam) throws Exception
    {
        return _servicesTransactionsLocalService.purchaseService(subscriber, subscriberDetail, serviceOption, inputDataParam);
    }


    /**
     * Returns the renewed service transaction object.
     *
     * @param serviceTransaction the service transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @return the services transactions
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Updates the old service transaction object to support roll back services.
     *
     * @param servicesTransactions
     * @return
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions rollBackServicesTransactions(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.rollBackServicesTransactions(servicesTransactions);
    }


    /**
     * Sets the service transaction end date.
     *
     * @param servicesTransaction the services transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @return the services transactions
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public com.alepo.se.crm.subscriber.model.ServicesTransactions setEndDate(
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _servicesTransactionsLocalService.setEndDate(servicesTransaction, serviceOption, subscriber);
    }


    @Override
    public void setEndDateWithInterval(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions, long intervalPeriod,
            String transactionType, String durationOption) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.setEndDateWithInterval(servicesTransactions, intervalPeriod, transactionType, durationOption);
    }


    /**
     * Sets the parameter value in column.
     *
     * @param inputData the input data
     * @param storeValueIn the store value in
     * @param subscriber the subscriber
     * @param servicesTransaction the services transaction
     * @param parameterName
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void setParameterValueInColumn(String inputData, String storeValueIn,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _servicesTransactionsLocalService.setParameterValueInColumn(inputData, storeValueIn, servicesTransaction);
    }


    @Override
    public void startOnFirstConnect(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.startOnFirstConnect(serviceTransaction, subscriber);
    }


    /**
     * @param inputData
     * @param columnName
     * @param tableName
     * @param servicesTransaction
     * @throws AlepoRollBackException
     */
    @Override
    public void storeParameterValue(String inputData, String columnName, String tableName,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        _servicesTransactionsLocalService.storeParameterValue(inputData, columnName, tableName, servicesTransaction);
    }


    /**
     * Suspend individual services
     *
     * @param serviceTransaction
     */
    @Override
    public void suspendService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, java.util.Date suspendDate)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.suspendService(serviceTransaction, suspendDate);
    }


    @Override
    public void suspendSubscriberActionServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String dunningAction,
            java.util.Date suspendDate, java.util.StringJoiner serviceName, java.util.StringJoiner serviceOptionName)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.suspendSubscriberActionServices(subscriber, dunningAction, suspendDate, serviceName, serviceOptionName);
    }


    @Override
    public void suspendSubscriberServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date suspendDate)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.suspendSubscriberServices(subscriber, suspendDate);
    }


    /**
     * Sets the service transaction to freeze state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public void unFreezeService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransactionObj, long intervalPeriod,
            boolean extendValidity) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unFreezeService(serviceTransactionObj, intervalPeriod, extendValidity);
    }


    /**
     * UnSuspend Individual Services.
     *
     * @param serviceTransaction
     */
    @Override
    public void unSuspendService(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unSuspendService(serviceTransaction);
    }


    @Override
    public void unSuspendSubscriberActionServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String dunningAction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unSuspendSubscriberActionServices(subscriber, dunningAction);
    }


    @Override
    public void unSuspendSubscriberServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.unSuspendSubscriberServices(subscriber);
    }


    /**
     * updates service validity in priorityTokens JSON of servicesTransactions
     *
     * @param serviceTxn
     * @throws PortalException
     * @throws SystemException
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


    @Override
    public void updateServiceTransaction(long serviceTransactionIndex, java.util.Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail);
    }


    /**
     * @param serviceTransactionIndex
     * @param inputDataParam
     * @param subscriber
     * @param subscriberDetail
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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


    @Override
    public void validateIfServiceEligibleToCancel(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions,
            java.util.Date currentDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _servicesTransactionsLocalService.validateIfServiceEligibleToCancel(servicesTransactions, currentDate);
    }


    /**
     * The method validate if the PLP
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