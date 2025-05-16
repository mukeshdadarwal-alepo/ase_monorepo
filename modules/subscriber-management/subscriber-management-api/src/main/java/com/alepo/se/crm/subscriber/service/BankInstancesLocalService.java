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
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;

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

import java.util.Date;
import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for BankInstances. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface BankInstancesLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.BankInstancesLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the bank instances local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * BankInstancesLocalServiceUtil} if injection and service tracking are not available.
     */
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
    @Indexable(type = IndexableType.REINDEX)
    public BankInstances addBankInstances(BankInstances bankInstances);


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
    public BankInstances addBankInstances(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate, ServicesTransactions transaction)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances addBankInstances(ServiceAllowance serviceBank, Subscriber subscriber, Date serviceEndDate, ServicesTransactions transaction)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances addBankInstancesForMigration(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate,
            ServicesTransactions transaction) throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances adjustBank(BankInstances subscriberBank, Long subscriberIndex, String transactionType, double transactionValue)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws AlepoRollBackException, NoSuchBankTypesException, NoSuchOperationsEventException, NoSuchUserAccumulateDaysException,
            SystemException;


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
    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration,
            String serviceIdentifierName, String serviceIdentifierValue) throws AlepoRollBackException, NoSuchBankTypesException,
            NoSuchOperationsEventException, NoSuchUserAccumulateDaysException, SystemException;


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
    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex, Date serviceEndDate)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Subscriber subscriber, Date serviceEndDate)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public long allocateSubscriberBankForMigration(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex,
            Date serviceEndDate) throws AlepoRollBackException, PortalException, SystemException;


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
    public void cancelBank(ServiceTransactionsBankMapping mappingObj) throws PortalException, SystemException;


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    @Transactional(enabled = false)
    public BankInstances createBankInstances(long bankInstanceIndex);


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
    public BankInstances createNewBankFromRefill(long subscriberIndex, RefillBank refillBank)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    public void debitWalletBalance(Subscriber subscriber, double charge) throws AlepoRollBackException, PortalException, SystemException;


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
    @Indexable(type = IndexableType.DELETE)
    public BankInstances deleteBankInstances(BankInstances bankInstances);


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
    @Indexable(type = IndexableType.DELETE)
    public BankInstances deleteBankInstances(long bankInstanceIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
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
    public void expireBank(ServiceAllowance serviceAllowance, ServicesTransactions servicesTransactions) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances fetchBankInstances(long bankInstanceIndex);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> fetchSubscriberAllBankUsingIndetifier(String identifierKey, String identifierValue, long subscriberIndex)
            throws AlepoRollBackException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException;


    /**
     * Retrieves all BankInstances associated with a given subscriber, regardless of
     * status. This method provides a comprehensive list of all bank instances tied to a
     * subscriber, which can be used for auditing or comprehensive account review
     * purposes.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A complete list of BankInstances for the subscriber. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getAllBanksOfSubscriber(Long subscriberIndex);


    /**
     * Returns the bank instances with the primary key.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getBankInstances(long bankInstanceIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getBankInstancesByBankTypeName(String bankName, long subscriberIndex) throws AlepoRollBackException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getBankInstanceses(int start, int end);


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getBankInstancesesCount();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getBanksByIdentifers(String subscriberIndex, String identifierKey, String identifierValue)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getBanksSubscriptionIndex(RefillBank refillBank) throws AlepoRollBackException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Date getMaxEndDateOfSubscriberBank(long serviceTransactionIndex, Date adjustValidity) throws PortalException, SystemException;


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public StringBuilder getOverageCharge(long subscriberIndex) throws PortalException, SystemException;


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Double getRollOveredBanks(BankInstances bankInstance, long serviceOptionIndex) throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, long subscriptionIdentifierIndex)
            throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, ServicesTransactions transaction)
            throws PortalException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByNameAndIndentifier(String bankName, long subscriberIndex, String identifierKey, String identifierValue)
            throws AlepoRollBackException, NoSuchBankTypesException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex, Long bankTypeIndex,
            long serviceTransactionIndex);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex, long serviceTransactionIndex,
            long subscriptionIdentifierIndex) throws SystemException;


    /**
     * Retrieves a list of BankInstances for a subscriber with a negative balance. This
     * method is used to identify all bank instances associated with a subscriber that
     * have a balance less than zero, indicating a debt or credit situation.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of BankInstances with negative balances for the specified
     *         subscriber. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getWalletBalance(Long subscriberIndex);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isBankNameExist(Long subscriberIndex, RefillBank refillBank)
            throws AlepoRollBackException, NoSuchBankTypesException, SystemException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isSubscriberBankExist(Long subscriberIndex, RefillBank refilBank) throws SystemException;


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
    public void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex) throws PortalException, SystemException;


    /**
     * Posts a new credit line to a given bank instance. This method records a new credit
     * line for the specified bank instance, potentially affecting the available balance.
     *
     * @param bankInstance The bank instance to post the new credit line to.
     * @param creditLine The credit line amount to post.
     * @return The BankInstances object with the updated credit line.
     * @throws SystemException If there is a system-level failure. @AIGeneratedComment.
     */
    public BankInstances postCreditLine(BankInstances bankInstance, double creditLine) throws SystemException;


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
    public BankInstances refillExistingBank(long subscriberIndex, RefillBank refillBank, BankInstances existingBank)
            throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances resetCreditLine(long bankInstanceIndex, double creditLine) throws PortalException, SystemException;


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
    public void setBalanceToZero(List<Long> BankInstanceIndes) throws PortalException, SystemException;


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
    public void setBankInstancesEndDate(long serviceTransactionIndex, Date serviceEndDate) throws PortalException, SystemException;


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
    public void transferBanks(BankInstances sourceInstance, BankInstances destinationInstance, float valueToTransfer, String comments)
            throws AlepoRollBackException, NoSuchOperationsEventException, SystemException;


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
    public void updateAccumulatedUsage(long subscriberIndex) throws SystemException;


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
    public void updateAccumulatedUsage(ServicesTransactions servicetxn, ServiceOptions serviceOption) throws SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public BankInstances updateBankInstances(BankInstances bankInstances);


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
    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction) throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction, Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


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
    public BankInstances updateBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws AlepoRollBackException, NoSuchBankTypesException, NoSuchOperationsEventException, NoSuchUserAccumulateDaysException,
            SystemException;
}