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

import com.alepo.se.crm.subscriber.model.ServicesTransactions;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * Provides the local service utility for ServicesTransactions. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.ServicesTransactionsLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsLocalService
 * @generated
 */
public class ServicesTransactionsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.ServicesTransactionsLocalServiceImpl
     * </code> and rerun ServiceBuilder to regenerate this class.
     */
    public static void activatServiceTransaction(ServicesTransactions serviceTransaction, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().activatServiceTransaction(serviceTransaction, subscriber);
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
    public static ServicesTransactions addServicesTransactions(ServicesTransactions servicesTransactions)
    {
        return getService().addServicesTransactions(servicesTransactions);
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
    public static ServicesTransactions addServicesTransactions(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            Map<String, String> inputDataParam, java.util.StringJoiner servicesTransactionIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().addServicesTransactions(subscriber, subscriberDetail, serviceOption, inputDataParam, servicesTransactionIndex);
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
    public static List<Long> adjustServiceValidity(String serviceIdentifierName, String serviceIdentifierValue, String transactionType,
            String durationOption, String duration, String maxValidity)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().adjustServiceValidity(serviceIdentifierName, serviceIdentifierValue, transactionType, durationOption, duration,
                maxValidity);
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
    public static ServicesTransactions approveServiceTransaction(ServicesTransactions serviceTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().approveServiceTransaction(serviceTransaction, serviceOption, subscriber);
    }


    public static java.util.Date calculateEndDate(ServicesTransactions servicesTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().calculateEndDate(servicesTransaction, serviceOption, subscriber);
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
    public static void cancelServiceTransaction(ServicesTransactions serviceTransactionObj, com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.pc.model.ServiceOptions option, java.util.Date requestDateTime)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().cancelServiceTransaction(serviceTransactionObj, subscriber, option, requestDateTime);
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
    public static void cancelServiceTransactionSwitchNow(ServicesTransactions serviceTransactionObj,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions option, java.util.Date requestDateTime)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().cancelServiceTransactionSwitchNow(serviceTransactionObj, subscriber, option, requestDateTime);
    }


    /**
     * Checks and releases the inventory associated with the service transaction object.
     *
     * @param serviceTransaction the service transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static void checkAndReleaseInventories(ServicesTransactions serviceTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().checkAndReleaseInventories(serviceTransaction);
    }


    public static Map<String, com.alepo.se.administrator.utils.Result> compareWithOriginal(ServicesTransactions servicesTransactions)
    {
        return getService().compareWithOriginal(servicesTransactions);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new services transactions with the primary key. Does not add the services
     * transactions to the database.
     *
     * @param serviceTransactionIndex the primary key for the new services transactions
     * @return the new services transactions
     */
    public static ServicesTransactions createServicesTransactions(long serviceTransactionIndex)
    {
        return getService().createServicesTransactions(serviceTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static ServicesTransactions deleteServicesTransactions(long serviceTransactionIndex) throws PortalException
    {
        return getService().deleteServicesTransactions(serviceTransactionIndex);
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
    public static ServicesTransactions deleteServicesTransactions(ServicesTransactions servicesTransactions)
    {
        return getService().deleteServicesTransactions(servicesTransactions);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Sets the service transaction to expire state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void expireService(ServicesTransactions serviceTransactionObj)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().expireService(serviceTransactionObj);
    }


    /**
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException
     */
    public static List<ServicesTransactions> fetchAllServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName,
            String serviceIdentifierValue) throws SystemException
    {
        return getService().fetchAllServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    public static List<ServicesTransactions> fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName,
            String serviceIdentifierValue) throws SystemException
    {
        return getService().fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    public static String fetchParameterInventoryTypeJSON(long serviceTransactionIndex)
    {
        return getService().fetchParameterInventoryTypeJSON(serviceTransactionIndex);
    }


    public static ServicesTransactions fetchServicesTransactions(long serviceTransactionIndex)
    {
        return getService().fetchServicesTransactions(serviceTransactionIndex);
    }


    /**
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException This method is used to fetch 'Active / Expired / Partial
     *             Suspended / Suspended' services.
     */
    public static List<ServicesTransactions> fetchServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName,
            String serviceIdentifierValue) throws SystemException
    {
        return getService().fetchServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    /**
     * Sets the service transaction to freeze state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void freezeService(ServicesTransactions serviceTransactionObj, long intervalPeriod, boolean extendValidity)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().freezeService(serviceTransactionObj, intervalPeriod, extendValidity);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static List<ServicesTransactions> getActiveAndExpiredServiceTransactions(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getActiveAndExpiredServiceTransactions(subscriberIndex, productIndex);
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
    public static List<ServicesTransactions> getActiveServiceTansactionsByServiceIndex(Long subscriberIndex, long planIndex, int serviceIndex)
            throws SystemException
    {
        return getService().getActiveServiceTansactionsByServiceIndex(subscriberIndex, planIndex, serviceIndex);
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
    public static List<ServicesTransactions> getActiveServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getActiveServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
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
    public static List<ServicesTransactions> getActiveServiceTxnsOfSubscriberNotFixedValidity(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getActiveServiceTxnsOfSubscriberNotFixedValidity(subscriberIndex, productIndex);
    }


    public static Set<String> getAllowedServiceIdentifiers()
    {
        return getService().getAllowedServiceIdentifiers();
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
    public static List<ServicesTransactions> getBlockServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getBlockServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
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
    public static com.alepo.se.crm.inventory.model.InventoryRepository getExistingInventory(String inventoryTypeIndex,
            ServicesTransactions subscriberTransactions) throws NumberFormatException, SystemException
    {
        return getService().getExistingInventory(inventoryTypeIndex, subscriberTransactions);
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
    public static List<ServicesTransactions> getExpiredServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getExpiredServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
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
    public static List<ServicesTransactions> getFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getFreezeServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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
    public static java.util.Date getMaxServiceDate(long subscriberIndex, long productIndex, List<Long> serviceIndexes)
            throws java.text.ParseException, SystemException
    {
        return getService().getMaxServiceDate(subscriberIndex, productIndex, serviceIndexes);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    public static List<ServicesTransactions> getPendingServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getPendingServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    public static Map<String, String> getServiceIdentifiers(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws PortalException, SystemException
    {
        return getService().getServiceIdentifiers(subscriber);
    }


    public static Integer getServiceIndexForSelectInv(String inventoryItem, ServicesTransactions subscriberTransaction)
    {
        return getService().getServiceIndexForSelectInv(inventoryItem, subscriberTransaction);
    }


    public static Set<String> getServiceOptions(com.alepo.se.crm.subscriber.model.Subscriber users)
    {
        return getService().getServiceOptions(users);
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
    public static List<ServicesTransactions> getServicesOfSubscriber(Long subscriberIndex, long productIndex) throws PortalException, SystemException
    {
        return getService().getServicesOfSubscriber(subscriberIndex, productIndex);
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
    public static List<ServicesTransactions> getServicesToCancel(long subscriberIndex, long productIndex) throws PortalException, SystemException
    {
        return getService().getServicesToCancel(subscriberIndex, productIndex);
    }


    /**
     * Returns the services transactions with the primary key.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions
     * @throws PortalException if a services transactions with the primary key could not
     *             be found
     */
    public static ServicesTransactions getServicesTransactions(long serviceTransactionIndex) throws PortalException
    {
        return getService().getServicesTransactions(serviceTransactionIndex);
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
    public static List<ServicesTransactions> getServicesTransactions(Long subscriberIndex, int serviceOptionIndex, int notEqualState)
            throws SystemException
    {
        return getService().getServicesTransactions(subscriberIndex, serviceOptionIndex, notEqualState);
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
    public static List<ServicesTransactions> getServicesTransactionses(int start, int end)
    {
        return getService().getServicesTransactionses(start, end);
    }


    /**
     * Returns the number of services transactionses.
     *
     * @return the number of services transactionses
     */
    public static int getServicesTransactionsesCount()
    {
        return getService().getServicesTransactionsesCount();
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
    public static List<ServicesTransactions> getServiceToCancel(long subscriberIndex, long productIndex,
            List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions) throws PortalException, SystemException
    {
        return getService().getServiceToCancel(subscriberIndex, productIndex, serviceOptions);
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
    public static List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceToPurchase(long subscriberIndex, long productIndex,
            List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions) throws PortalException, SystemException
    {
        return getService().getServiceToPurchase(subscriberIndex, productIndex, serviceOptions);
    }


    public static List<com.alepo.se.crm.pc.model.ServiceOptions> getServiceToRenew(long subscriberIndex, long productIndex,
            List<com.alepo.se.crm.pc.model.ServiceOptions> serviceOptions) throws PortalException, SystemException
    {
        return getService().getServiceToRenew(subscriberIndex, productIndex, serviceOptions);
    }


    public static ServicesTransactions getServiceTransactionFromDB(ServicesTransactions servicesTransactionsObj)
            throws com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException,
            com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, PortalException, SystemException
    {
        return getService().getServiceTransactionFromDB(servicesTransactionsObj);
    }


    public static List<ServicesTransactions> getServiceTransactions(long serviceIndex) throws SystemException
    {
        return getService().getServiceTransactions(serviceIndex);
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
    public static List<ServicesTransactions> getServiceTransactions(long subscriberIndex, int serviceIndex, int serviceOptionIndex)
            throws SystemException
    {
        return getService().getServiceTransactions(subscriberIndex, serviceIndex, serviceOptionIndex);
    }


    public static List<ServicesTransactions> getServiceTransactions(long serviceIndex, long serviceOptionIndex) throws SystemException
    {
        return getService().getServiceTransactions(serviceIndex, serviceOptionIndex);
    }


    public static ServicesTransactions getServiceTransactionsBySubscriberAndService(long subscriberIndex, int serviceIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, SystemException
    {
        return getService().getServiceTransactionsBySubscriberAndService(subscriberIndex, serviceIndex);
    }


    public static List<ServicesTransactions> getServiceTransactionsBySubscriberIndex(long subscriberIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, SystemException
    {
        return getService().getServiceTransactionsBySubscriberIndex(subscriberIndex);
    }


    public static List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException, SystemException
    {
        return getService().getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifierIndex);
    }


    public static List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
            throws SystemException
    {
        return getService().getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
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
    public static List<ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getServiceTransactionsOfSubscriber(subscriberIndex, productIndex);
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
    public static List<ServicesTransactions> getSubscriberCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getService().getSubscriberCancelServices(subscriberIndex, planIndex);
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
    public static List<ServicesTransactions> getSubscriberNonCancelServices(long subscriberIndex, long planIndex)
            throws PortalException, SystemException
    {
        return getService().getSubscriberNonCancelServices(subscriberIndex, planIndex);
    }


    public static List<ServicesTransactions> getSubscriberServiceTransactionsForToken(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        return getService().getSubscriberServiceTransactionsForToken(subscriberIndex, productIndex);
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
    public static List<ServicesTransactions> getSubscriberSuspendedServices(long subscriberIndex, long planIndex)
            throws PortalException, SystemException
    {
        return getService().getSubscriberSuspendedServices(subscriberIndex, planIndex);
    }


    /**
     * Provide all the subscriptions of the provided subscribers.
     *
     * @param subscriber
     * @return
     */
    public static Set<String> getSubscriptionToken(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
    {
        return getService().getSubscriptionToken(subscriber);
    }


    public static Map<String, ServicesTransactions> getTransactionsForProvisioning(ServicesTransactions currentTransaction)
            throws PortalException, SystemException
    {
        return getService().getTransactionsForProvisioning(currentTransaction);
    }


    public static List<ServicesTransactions> getTransactionsWithIdentifierAndNotEqualStates(ServicesTransactions currentTransaction, String states)
            throws PortalException, SystemException
    {
        return getService().getTransactionsWithIdentifierAndNotEqualStates(currentTransaction, states);
    }


    public static List<ServicesTransactions> getTransactionWithSameServiceAndDifferentServiceOption(
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, int serviceIndex, int serviceOptionIndex, java.util.Date dateStamp,
            long subscriptionIdentifierIndex) throws SystemException
    {
        return getService().getTransactionWithSameServiceAndDifferentServiceOption(subscriber, serviceIndex, serviceOptionIndex, dateStamp,
                subscriptionIdentifierIndex);
    }


    /**
     * @param subscriber
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    public static List<ServicesTransactions> getTxnsByDriveAccountValidity(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws PortalException, SystemException
    {
        return getService().getTxnsByDriveAccountValidity(subscriber);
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
    public static boolean isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, String identifierKey,
            String identifierValue) throws PortalException, SystemException
    {
        return getService().isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(subscriberIndex, identifierKey,
                identifierValue);
    }


    public static boolean isSubscriberHaveThisService(com.alepo.se.crm.subscriber.model.Subscriber subscriber, int serviceIndex,
            int serviceOptionIndex, java.util.Date dateStamp) throws SystemException
    {
        return getService().isSubscriberHaveThisService(subscriber, serviceIndex, serviceOptionIndex, dateStamp);
    }


    public static boolean isSubscriberHaveThisServiceOption(long subscriberIndex, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws SystemException
    {
        return getService().isSubscriberHaveThisServiceOption(subscriberIndex, serviceOption);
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
    public static boolean processPairedServiceParameter(ServicesTransactions servicesTransaction, Map<String, String> inputDataParam,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, boolean isNewTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().processPairedServiceParameter(servicesTransaction, inputDataParam, serviceOption, subscriber, subscriberDetail,
                isNewTransaction);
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
    public static void processServiceDepositAmount(ServicesTransactions serviceTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOptions,
            String depositWaiverAmount, long contractIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().processServiceDepositAmount(serviceTransaction, serviceOptions, depositWaiverAmount, contractIndex);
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
    public static void processServiceSetupFeeAmount(ServicesTransactions serviceTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOptions,
            String setUpFeeWaiverAmount, long contractIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().processServiceSetupFeeAmount(serviceTransaction, serviceOptions, setUpFeeWaiverAmount, contractIndex);
    }


    public static void processSharedInventory(long serviceTransactionIndex, Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().processSharedInventory(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail);
    }


    public static ServicesTransactions purchaseService(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            Map<String, String> inputDataParam) throws Exception
    {
        return getService().purchaseService(subscriber, subscriberDetail, serviceOption, inputDataParam);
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
    public static ServicesTransactions renewServiceTransaction(ServicesTransactions serviceTransaction,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().renewServiceTransaction(serviceTransaction, serviceOption, subscriber);
    }


    /**
     * Updates the old service transaction object to support roll back services.
     *
     * @param servicesTransactions
     * @return
     * @throws SystemException
     */
    public static ServicesTransactions rollBackServicesTransactions(ServicesTransactions servicesTransactions) throws SystemException
    {
        return getService().rollBackServicesTransactions(servicesTransactions);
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
    public static ServicesTransactions setEndDate(ServicesTransactions servicesTransaction, com.alepo.se.crm.pc.model.ServiceOptions serviceOption,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().setEndDate(servicesTransaction, serviceOption, subscriber);
    }


    public static void setEndDateWithInterval(ServicesTransactions servicesTransactions, long intervalPeriod, String transactionType,
            String durationOption) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().setEndDateWithInterval(servicesTransactions, intervalPeriod, transactionType, durationOption);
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
    public static void setParameterValueInColumn(String inputData, String storeValueIn, ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        getService().setParameterValueInColumn(inputData, storeValueIn, servicesTransaction);
    }


    public static void startOnFirstConnect(ServicesTransactions serviceTransaction, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().startOnFirstConnect(serviceTransaction, subscriber);
    }


    /**
     * @param inputData
     * @param columnName
     * @param tableName
     * @param servicesTransaction
     * @throws AlepoRollBackException
     */
    public static void storeParameterValue(String inputData, String columnName, String tableName, ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        getService().storeParameterValue(inputData, columnName, tableName, servicesTransaction);
    }


    /**
     * Suspend individual services
     *
     * @param serviceTransaction
     */
    public static void suspendService(ServicesTransactions serviceTransaction, java.util.Date suspendDate) throws PortalException, SystemException
    {
        getService().suspendService(serviceTransaction, suspendDate);
    }


    public static void suspendSubscriberActionServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String dunningAction,
            java.util.Date suspendDate, java.util.StringJoiner serviceName, java.util.StringJoiner serviceOptionName)
            throws PortalException, SystemException
    {
        getService().suspendSubscriberActionServices(subscriber, dunningAction, suspendDate, serviceName, serviceOptionName);
    }


    public static void suspendSubscriberServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date suspendDate)
            throws PortalException, SystemException
    {
        getService().suspendSubscriberServices(subscriber, suspendDate);
    }


    /**
     * Sets the service transaction to freeze state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void unFreezeService(ServicesTransactions serviceTransactionObj, long intervalPeriod, boolean extendValidity)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().unFreezeService(serviceTransactionObj, intervalPeriod, extendValidity);
    }


    /**
     * UnSuspend Individual Services.
     *
     * @param serviceTransaction
     */
    public static void unSuspendService(ServicesTransactions serviceTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().unSuspendService(serviceTransaction);
    }


    public static void unSuspendSubscriberActionServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber, String dunningAction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().unSuspendSubscriberActionServices(subscriber, dunningAction);
    }


    public static void unSuspendSubscriberServices(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().unSuspendSubscriberServices(subscriber);
    }


    /**
     * updates service validity in priorityTokens JSON of servicesTransactions
     *
     * @param serviceTxn
     * @throws PortalException
     * @throws SystemException
     */
    public static void updateEndateInPriorityTokens(ServicesTransactions serviceTxn) throws PortalException, SystemException
    {
        getService().updateEndateInPriorityTokens(serviceTxn);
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
    public static ServicesTransactions updateServicesTransactions(ServicesTransactions servicesTransactions)
    {
        return getService().updateServicesTransactions(servicesTransactions);
    }


    public static void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail);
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
    public static void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail,
            boolean isDependentRequest) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail, isDependentRequest);
    }


    public static void validateIfServiceEligibleToCancel(ServicesTransactions servicesTransactions, java.util.Date currentDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().validateIfServiceEligibleToCancel(servicesTransactions, currentDate);
    }


    /**
     * The method validate if the PLP
     */
    public static void validatePLPService(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption, Map<String, String> inputParameters)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().validatePLPService(subscriber, serviceOption, inputParameters);
    }


    public static ServicesTransactionsLocalService getService()
    {
        return _service;
    }

    private static volatile ServicesTransactionsLocalService _service;
}