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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.text.ParseException;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for ServicesTransactions. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface ServicesTransactionsLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.ServicesTransactionsLocalServiceImpl
     * </code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the services transactions local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ServicesTransactionsLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    public void activatServiceTransaction(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws AlepoRollBackException, PortalException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public ServicesTransactions addServicesTransactions(ServicesTransactions servicesTransactions);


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
    public ServicesTransactions addServicesTransactions(Subscriber subscriber, SubscriberDetail subscriberDetail, ServiceOptions serviceOption,
            Map<String, String> inputDataParam, StringJoiner servicesTransactionIndex)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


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
    public List<Long> adjustServiceValidity(String serviceIdentifierName, String serviceIdentifierValue, String transactionType,
            String durationOption, String duration, String maxValidity) throws AlepoRollBackException, PortalException, SystemException;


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
    public ServicesTransactions approveServiceTransaction(ServicesTransactions serviceTransaction, ServiceOptions serviceOption,
            Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    public Date calculateEndDate(ServicesTransactions servicesTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public void cancelServiceTransaction(ServicesTransactions serviceTransactionObj, Subscriber subscriber, ServiceOptions option,
            Date requestDateTime) throws AlepoRollBackException, PortalException, SystemException;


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
    public void cancelServiceTransactionSwitchNow(ServicesTransactions serviceTransactionObj, Subscriber subscriber, ServiceOptions option,
            Date requestDateTime) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Checks and releases the inventory associated with the service transaction object.
     *
     * @param serviceTransaction the service transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public void checkAndReleaseInventories(ServicesTransactions serviceTransaction) throws AlepoRollBackException, PortalException, SystemException;


    public Map<String, Result> compareWithOriginal(ServicesTransactions servicesTransactions);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new services transactions with the primary key. Does not add the services
     * transactions to the database.
     *
     * @param serviceTransactionIndex the primary key for the new services transactions
     * @return the new services transactions
     */
    @Transactional(enabled = false)
    public ServicesTransactions createServicesTransactions(long serviceTransactionIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public ServicesTransactions deleteServicesTransactions(long serviceTransactionIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public ServicesTransactions deleteServicesTransactions(ServicesTransactions servicesTransactions);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    /**
     * Sets the service transaction to expire state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void expireService(ServicesTransactions serviceTransactionObj) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> fetchAllServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName,
            String serviceIdentifierValue) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String fetchParameterInventoryTypeJSON(long serviceTransactionIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServicesTransactions fetchServicesTransactions(long serviceTransactionIndex);


    /**
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException This method is used to fetch 'Active / Expired / Partial
     *             Suspended / Suspended' services.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> fetchServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException;


    /**
     * Sets the service transaction to freeze state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void freezeService(ServicesTransactions serviceTransactionObj, long intervalPeriod, boolean extendValidity)
            throws AlepoRollBackException, PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveAndExpiredServiceTransactions(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    /**
     * Returns the list of active service transactions of a subscriber via service index.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @return Active service transactions
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveServiceTansactionsByServiceIndex(Long subscriberIndex, long planIndex, int serviceIndex)
            throws SystemException;


    /**
     * Returns the list of active service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveServiceTxnsOfSubscriberNotFixedValidity(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Set<String> getAllowedServiceIdentifiers();


    /**
     * Returns the list of block service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getBlockServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public InventoryRepository getExistingInventory(String inventoryTypeIndex, ServicesTransactions subscriberTransactions)
            throws NumberFormatException, SystemException;


    /**
     * Returns the list of expired service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of expire service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getExpiredServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    /**
     * Returns the list of freeze service transactions of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Date getMaxServiceDate(long subscriberIndex, long productIndex, List<Long> serviceIndexes) throws ParseException, SystemException;


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getPendingServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> getServiceIdentifiers(Subscriber subscriber) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Integer getServiceIndexForSelectInv(String inventoryItem, ServicesTransactions subscriberTransaction);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Set<String> getServiceOptions(Subscriber users);


    /**
     * Returns the list of service transactions of a Un approved subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServicesOfSubscriber(Long subscriberIndex, long productIndex) throws PortalException, SystemException;


    /**
     * Cancels the service and retrieves the list of services for a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return the services to cancel
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServicesToCancel(long subscriberIndex, long productIndex) throws PortalException, SystemException;


    /**
     * Returns the services transactions with the primary key.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions
     * @throws PortalException if a services transactions with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServicesTransactions getServicesTransactions(long serviceTransactionIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServicesTransactions(Long subscriberIndex, int serviceOptionIndex, int notEqualState) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServicesTransactionses(int start, int end);


    /**
     * Returns the number of services transactionses.
     *
     * @return the number of services transactionses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getServicesTransactionsesCount();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceToCancel(long subscriberIndex, long productIndex, List<ServiceOptions> serviceOptions)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceOptions> getServiceToPurchase(long subscriberIndex, long productIndex, List<ServiceOptions> serviceOptions)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServiceOptions> getServiceToRenew(long subscriberIndex, long productIndex, List<ServiceOptions> serviceOptions)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServicesTransactions getServiceTransactionFromDB(ServicesTransactions servicesTransactionsObj)
            throws NoSuchServiceOptionsException, NoSuchServicesTransactionsException, PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactions(long serviceIndex) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactions(long subscriberIndex, int serviceIndex, int serviceOptionIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactions(long serviceIndex, long serviceOptionIndex) throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ServicesTransactions getServiceTransactionsBySubscriberAndService(long subscriberIndex, int serviceIndex)
            throws NoSuchServicesTransactionsException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactionsBySubscriberIndex(long subscriberIndex)
            throws NoSuchServicesTransactionsException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
            throws NoSuchServicesTransactionsException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
            throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    /**
     * Returns the list of cancelled services of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber cancel services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getSubscriberCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException;


    /**
     * Returns the list of active services of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber non cancel services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getSubscriberNonCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getSubscriberServiceTransactionsForToken(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException;


    /**
     * Returns the list of suspended services of a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber suspended services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getSubscriberSuspendedServices(long subscriberIndex, long planIndex) throws PortalException, SystemException;


    /**
     * Provide all the subscriptions of the provided subscribers.
     *
     * @param subscriber
     * @return
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Set<String> getSubscriptionToken(Subscriber subscriber);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, ServicesTransactions> getTransactionsForProvisioning(ServicesTransactions currentTransaction)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getTransactionsWithIdentifierAndNotEqualStates(ServicesTransactions currentTransaction, String states)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getTransactionWithSameServiceAndDifferentServiceOption(Subscriber subscriber, int serviceIndex,
            int serviceOptionIndex, Date dateStamp, long subscriptionIdentifierIndex) throws SystemException;


    /**
     * @param subscriber
     * @return
     * @throws PortalException
     * @throws SystemException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getTxnsByDriveAccountValidity(Subscriber subscriber) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, String identifierKey,
            String identifierValue) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isSubscriberHaveThisService(Subscriber subscriber, int serviceIndex, int serviceOptionIndex, Date dateStamp)
            throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isSubscriberHaveThisServiceOption(long subscriberIndex, ServiceOptions serviceOption) throws SystemException;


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
    public boolean processPairedServiceParameter(ServicesTransactions servicesTransaction, Map<String, String> inputDataParam,
            ServiceOptions serviceOption, Subscriber subscriber, SubscriberDetail subscriberDetail, boolean isNewTransaction)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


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
    public void processServiceDepositAmount(ServicesTransactions serviceTransaction, ServiceOptions serviceOptions, String depositWaiverAmount,
            long contractIndex) throws AlepoRollBackException, SystemException;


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
    public void processServiceSetupFeeAmount(ServicesTransactions serviceTransaction, ServiceOptions serviceOptions, String setUpFeeWaiverAmount,
            long contractIndex) throws AlepoRollBackException, SystemException;


    public void processSharedInventory(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws AlepoRollBackException, PortalException, SystemException;


    public ServicesTransactions purchaseService(Subscriber subscriber, SubscriberDetail subscriberDetail, ServiceOptions serviceOption,
            Map<String, String> inputDataParam) throws Exception;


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
    public ServicesTransactions renewServiceTransaction(ServicesTransactions serviceTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Updates the old service transaction object to support roll back services.
     *
     * @param servicesTransactions
     * @return
     * @throws SystemException
     */
    public ServicesTransactions rollBackServicesTransactions(ServicesTransactions servicesTransactions) throws SystemException;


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
    public ServicesTransactions setEndDate(ServicesTransactions servicesTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws AlepoRollBackException, PortalException, SystemException;


    public void setEndDateWithInterval(ServicesTransactions servicesTransactions, long intervalPeriod, String transactionType, String durationOption)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public void setParameterValueInColumn(String inputData, String storeValueIn, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException;


    public void startOnFirstConnect(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @param inputData
     * @param columnName
     * @param tableName
     * @param servicesTransaction
     * @throws AlepoRollBackException
     */
    public void storeParameterValue(String inputData, String columnName, String tableName, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException;


    /**
     * Suspend individual services
     *
     * @param serviceTransaction
     */
    public void suspendService(ServicesTransactions serviceTransaction, Date suspendDate) throws PortalException, SystemException;


    public void suspendSubscriberActionServices(Subscriber subscriber, String dunningAction, Date suspendDate, StringJoiner serviceName,
            StringJoiner serviceOptionName) throws PortalException, SystemException;


    public void suspendSubscriberServices(Subscriber subscriber, Date suspendDate) throws PortalException, SystemException;


    /**
     * Sets the service transaction to freeze state and bar the services.
     *
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void unFreezeService(ServicesTransactions serviceTransactionObj, long intervalPeriod, boolean extendValidity)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * UnSuspend Individual Services.
     *
     * @param serviceTransaction
     */
    public void unSuspendService(ServicesTransactions serviceTransaction) throws AlepoRollBackException, PortalException, SystemException;


    public void unSuspendSubscriberActionServices(Subscriber subscriber, String dunningAction)
            throws AlepoRollBackException, PortalException, SystemException;


    public void unSuspendSubscriberServices(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * updates service validity in priorityTokens JSON of servicesTransactions
     *
     * @param serviceTxn
     * @throws PortalException
     * @throws SystemException
     */
    public void updateEndateInPriorityTokens(ServicesTransactions serviceTxn) throws PortalException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public ServicesTransactions updateServicesTransactions(ServicesTransactions servicesTransactions);


    public void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @param serviceTransactionIndex
     * @param inputDataParam
     * @param subscriber
     * @param subscriberDetail
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail, boolean isDependentRequest) throws AlepoRollBackException, PortalException, SystemException;


    public void validateIfServiceEligibleToCancel(ServicesTransactions servicesTransactions, Date currentDate)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * The method validate if the PLP
     */
    public void validatePLPService(Subscriber subscriber, ServiceOptions serviceOption, Map<String, String> inputParameters)
            throws AlepoRollBackException, PortalException, SystemException;
}