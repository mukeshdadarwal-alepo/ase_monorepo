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
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.BankInstances;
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

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for Subscriber. Methods of this service will not
 * have security checks based on the propagated JAAS credentials because this service can
 * only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SubscriberLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the subscriber local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriberLocalServiceUtil} if injection and service tracking are not available.
     */
    /**
     * Adds a new affiliate as a subscriber to the system. This method is responsible for
     * creating a new subscriber record from an affiliate's information.
     *
     * @param subscriber The Subscriber object to add to the system.
     * @return The newly created Subscriber object.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs. @AIGeneratedComment.
     */
    public Subscriber addAffiliateAsSubscriber(Subscriber subscriber) throws PortalException, SystemException;


    /**
     * Adds the subscriber to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriber the subscriber
     * @return the subscriber that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public Subscriber addSubscriber(Subscriber subscriber) throws SystemException;


    /**
     * The method adjustValidity, updates the expiration date of a subscriber's account to
     * the provided expireDate. This is used to change the validity period of a
     * subscriber's account, either extending or reducing it.
     *
     * @param subscriber The subscriber whose validity is to be adjusted.
     * @param expireDate The new expiration date for the subscriber's account.
     * @return The Subscriber object with the updated expiration
     *         date. @AIGeneratedComment.
     */
    public Subscriber adjustValidity(Subscriber subscriber, Date expireDate)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Approves a subscriber for service activation. This method is used to confirm that a
     * subscriber has met all necessary criteria and can be activated in the system. It
     * may throw exceptions if there are issues with approving the subscriber.
     *
     * @param subscriber The Subscriber object to approve.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void apporveSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Blocks the inventories associated with a given subscriber. This method is used when
     * a subscriber is blocked or suspended, to restrict access to their associated
     * inventories.
     *
     * @param subscriber The Subscriber object whose inventories are to be blocked.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs. @AIGeneratedComment.
     */
    public void blockInventories(Subscriber subscriber) throws PortalException, SystemException;


    /**
     * Blocks a subscriber in the system as of a specified block date. This method sets
     * the subscriber's status to blocked and records the date of the action. It may also
     * involve blocking associated inventories.
     *
     * @param subscriber The Subscriber object to be blocked.
     * @param blockDate The date on which the subscriber is to be blocked.
     * @return The Subscriber object with updated status and block date.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the blocking process. @AIGeneratedComment.
     */
    public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Checks if the given subscriber is a member of a Multi-Bill Relationship (MBR). This
     * method throws an exception if the subscriber is not an MBR or if any system-related
     * checks fail.
     *
     * @param subscriberDetail The details of the subscriber to be checked.
     * @throws SystemException If there is a system-related error during the check.
     * @throws AlepoRollBackException If the subscriber is not an MBR and rollback is
     *             required. @AIGeneratedComment.
     */
    public void checkIfSubscriberIsMBR(SubscriberDetail subscriberDetail) throws AlepoRollBackException, SystemException;


    /**
     * Compares the current state of a Subscriber object with its original state in the
     * system. This method is useful for identifying changes made to a subscriber's data
     * over time. It returns a map with keys representing the fields of the Subscriber and
     * values as Result objects indicating the comparison outcome.
     *
     * @param subscriber The Subscriber object to compare with its original state.
     * @return A map containing the comparison results for each field of the Subscriber
     *         object. @AIGeneratedComment.
     */
    public Map<String, Result> compareWithOriginal(Subscriber subscriber);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscriber with the primary key. Does not add the subscriber to the
     * database.
     *
     * @param subscriberIndex the primary key for the new subscriber
     * @return the new subscriber
     */
    @Transactional(enabled = false)
    public Subscriber createSubscriber(long subscriberIndex);


    /**
     * Debits a specified amount from a subscriber's account. This method is used to
     * process payments or apply charges against a subscriber's balance. It may throw
     * exceptions if there are issues with the debit operation. It returns the updated
     * Subscriber object reflecting the new account balance.
     *
     * @param subscriber The Subscriber object to debit.
     * @param charge The amount to be debited from the account.
     * @return The updated Subscriber object after the debit operation.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public Subscriber debitAccount(Subscriber subscriber, double charge) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Deducts a specified charge from the subscriber's Universal Prepaid Balance (UPB).
     * This method updates the subscriber's balance after a charge for a service or
     * product has been incurred. It returns the updated Subscriber object reflecting the
     * new balance.
     *
     * @param subscriber The Subscriber object to debit from.
     * @param charge The amount to be deducted from the UPB.
     * @return The updated Subscriber object after the debit
     *         operation. @AIGeneratedComment.
     */
    public Subscriber debitFromUPB(Subscriber subscriber, double charge)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Deletes Alepo users associated with the given subscriber index. An option is
     * provided to skip backup before deletion. Exceptions are thrown for any portal or
     * system errors, or if a rollback is required due to a failed deletion process.
     *
     * @param subscriberIndex The index of the subscriber whose Alepo users are to be
     *            deleted.
     * @param doNotTakeBackUp Flag indicating whether to skip backup before deletion.
     * @throws PortalException If a portal-related error occurs during deletion.
     * @throws SystemException If a system-related error occurs during deletion.
     * @throws AlepoRollBackException If deletion fails and a rollback is
     *             necessary. @AIGeneratedComment.
     */
    public void deleteAlepoUsers(long subscriberIndex, Boolean doNotTakeBackUp) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the subscriber with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber that was removed
     * @throws PortalException if a subscriber with the primary key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public Subscriber deleteSubscriber(long subscriberIndex) throws PortalException;


    /**
     * Deletes the subscriber from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriber the subscriber
     * @return the subscriber that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public Subscriber deleteSubscriber(Subscriber subscriber);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberModelImpl</code>.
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
     * Marks a subscriber as expired based on the provided service options. This method
     * may be used when a subscriber's service period has ended or when a subscriber is no
     * longer eligible for services. It may throw exceptions if there are issues expiring
     * the subscriber.
     *
     * @param subscriber The Subscriber object to expire.
     * @param serviceOption The service options that dictate the expiration logic.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void expireSubscriber(Subscriber subscriber, ServiceOptions serviceOption) throws AlepoRollBackException, PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber fetchSubscriber(long subscriberIndex);


    /**
     * Finalizes the subscriber's data after all processing is complete. This method may
     * involve updating the subscriber's status, billing information, or other final steps
     * in the subscriber lifecycle. It may throw exceptions if there are issues finalizing
     * the subscriber.
     *
     * @param subscriber The Subscriber object to finalize.
     * @throws NumberFormatException If there is an error in number formatting.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void finalizedSubscriber(Subscriber subscriber) throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * The method freezeSubscriber, changes a subscriber's status to frozen, temporarily
     * suspending their account. It can also extend the validity of the account for a
     * specified intervalPeriod if extendValidity is true.
     *
     * @param subscriber The subscriber whose account is to be frozen.
     * @param intervalPeriod The period of time for which to extend the subscriber's
     *            validity, if applicable.
     * @param extendValidity A boolean indicating whether to extend the subscriber's
     *            validity.
     * @return The Subscriber object with the status set to frozen and potentially
     *         extended validity. @AIGeneratedComment.
     */
    public Subscriber freezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Generates an automatic subscriber ID based on a specified pattern. If
     * checkForDuplicate is true, the method also ensures that the generated ID is unique
     * by checking against existing subscriber IDs.
     *
     * @param pattern The pattern to use for generating the subscriber ID.
     * @param checkForDuplicate A boolean flag indicating whether to check for an existing
     *            subscriber with the same ID.
     * @return The generated subscriber ID. @AIGeneratedComment.
     */
    public String generateAutoSubscriberId(String pattern, boolean checkForDuplicate);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of active bank instances associated with a given subscriber ID.
     * This method queries the database for bank instances that are marked as active for
     * the subscriber. If there are issues with the portal or system, or if a rollback is
     * required, the method may throw relevant exceptions.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of BankInstances that are active for the specified subscriber.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If a rollback is required. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getActiveBankOfSubscriber(String subscriberID) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Retrieves a list of service transactions for active or pending services associated
     * with a subscriber and product. This method is useful for identifying services that
     * are either currently in use or awaiting activation.
     *
     * @param subscriberIndex The database index of the subscriber.
     * @param productIndex The database index of the product.
     * @return A list of ServicesTransactions representing the active or pending
     *         services. @AIGeneratedComment.
     */
    @Deprecated
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveOrPendingServicesOfSubscriber(long subscriberIndex, long productIndex)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Gathers a list of service transactions that represent active services for a
     * subscriber. This method is intended to provide an overview of all services that the
     * subscriber is currently using.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the active
     *         services. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Retrieves the billing policy information for a given billing policy index. The
     * method throws exceptions for any portal or system errors encountered during the
     * retrieval process.
     *
     * @param billingPolicyIndex The index of the billing policy to retrieve.
     * @return A string representing the billing policy information.
     * @throws PortalException If a portal-related error occurs during retrieval.
     * @throws SystemException If a system-related error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getBillingPolicy(long billingPolicyIndex) throws PortalException, SystemException;


    /**
     * Fetches a list of service transactions that have been cancelled for a subscriber.
     * This method is responsible for gathering information about services that the
     * subscriber has previously cancelled.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the cancelled
     *         services. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getCancelledServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Fetches an array of child subscriber IDs associated with a parent subscriber,
     * identified by the subscriber index. This is useful for operations that require
     * knowledge of a subscriber's dependencies, such as when managing family plans or
     * group accounts. If an error occurs during the operation, an AlepoRollBackException
     * is thrown.
     *
     * @param subscriberIndex The index representing the parent subscriber.
     * @return An array of child subscriber IDs.
     * @throws AlepoRollBackException If an error occurs that necessitates a rollback of
     *             the operation. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String[] getChildSubscribersForParentSubscriber(int subscriberIndex) throws AlepoRollBackException;


    /**
     * Retrieves a map of device details for the specified subscriber index. The method
     * may throw exceptions if there are portal or system errors encountered while
     * fetching the data.
     *
     * @param subscriberIndex The index of the subscriber whose devices are to be
     *            retrieved.
     * @return A map where the keys represent device identifiers and the values represent
     *         device details.
     * @throws PortalException If a portal-related error occurs during retrieval.
     * @throws SystemException If a system-related error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> getDevices(long subscriberIndex) throws PortalException, SystemException;


    /**
     * Retrieves a list of service transactions for services that have expired for a given
     * subscriber. This method assists in identifying services that are no longer valid
     * because their validity period has ended.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the expired
     *         services. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getExpireServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Retrieves the plan information associated with the given product index. This method
     * throws exceptions if portal or system errors are encountered during the retrieval.
     *
     * @param productIndex The index of the product for which the plan information is to
     *            be retrieved.
     * @return A string representing the plan information.
     * @throws PortalException If a portal-related error occurs during retrieval.
     * @throws SystemException If a system-related error occurs during
     *             retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getPlan(long productIndex) throws PortalException, SystemException;


    /**
     * Returns the subscriber with the primary key.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber
     * @throws PortalException if a subscriber with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber getSubscriber(long subscriberIndex) throws PortalException;


    /**
     * Retrieves a Subscriber object based on the provided subscriber ID. If the
     * subscriber does not exist, a NoSuchSubscriberException is thrown. This method is
     * typically used to access subscriber details within the system's subscriber
     * management functionalities.
     *
     * @param subscriberID The unique identifier of the subscriber to retrieve.
     * @return The Subscriber object corresponding to the provided ID.
     * @throws SystemException If a system-level error occurs.
     * @throws NoSuchSubscriberException If the subscriber with the given ID does not
     *             exist. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber getSubscriber(String subscriberID) throws NoSuchSubscriberException, SystemException;


    /**
     * Retrieves a list of subscribers associated with a particular plan index. This
     * method is useful for identifying all subscribers that are subscribed to a specific
     * plan within the system.
     *
     * @param planIndex The index of the plan in the database.
     * @return A list of Subscriber objects that are associated with the specified plan.
     * @throws SystemException If there is a system-level error.
     * @throws NoSuchSubscriberException If no subscribers are associated with the given
     *             plan index. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Subscriber> getSubscriberAssociatedWithPlan(int planIndex) throws NoSuchSubscriberException, SystemException;


    /**
     * Retrieves the subscriber associated with a specific token. This method is used to
     * link a token, typically from an authentication or session process, to a
     * subscriber's account.
     *
     * @param token The token associated with the subscriber.
     * @return The Subscriber object linked to the given token.
     * @throws SystemException If there is a system-level error.
     * @throws NoSuchSubscriberException If no subscriber is associated with the provided
     *             token. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber getSubscriberAssociatedWithToken(String token) throws NoSuchSubscriberException, SystemException;


    /**
     * Retrieves a subscriber based on a specific service identifier. This method is
     * commonly used to find a subscriber's information using a unique identifier such as
     * a phone number or account ID.
     *
     * @param identifierKey The key representing the type of identifier, such as 'phone
     *            number'.
     * @param identifierValue The value of the identifier to search for.
     * @return The Subscriber object that matches the given service identifier, or null if
     *         not found. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber getSubscriberByServiceIdentifier(String identifierKey, String identifierValue)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Returns a range of all the subscribers.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscribers
     * @param end the upper bound of the range of subscribers (not inclusive)
     * @return the range of subscribers
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Subscriber> getSubscribers(int start, int end);


    /**
     * Returns the number of subscribers.
     *
     * @return the number of subscribers
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscribersCount();


    /**
     * Obtains a list of service transactions representing services that have been
     * suspended for a subscriber. This method is used to keep track of services that are
     * currently not active due to suspension.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return A list of ServicesTransactions representing the suspended
     *         services. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getSuspendedServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Calculates the total number of active subscribers in the system. This method throws
     * a SystemException if there is a failure in retrieving the information.
     *
     * @return The total number of active subscribers as a Long.
     * @throws SystemException If there is an error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getTotalActiveSubscribers() throws SystemException;


    /**
     * Retrieves the total number of subscribers in the system. This method throws a
     * SystemException if there is an error in obtaining the count.
     *
     * @return The total number of subscribers as a Long.
     * @throws SystemException If there is an error during the retrieval
     *             process. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getTotalSubscribers() throws SystemException;


    /**
     * Facilitates the transfer of a payment balance from one subscriber to another as a
     * gift. This method is responsible for debiting the source subscriber's account and
     * crediting the destination subscriber's account by the specified amount.
     *
     * @param sourceSubscriber The subscriber who is gifting the balance.
     * @param destinationSubscriber The subscriber who is receiving the balance.
     * @param amount The amount of balance to be transferred.
     * @param comments Additional comments regarding the transaction. @AIGeneratedComment.
     */
    public void giftPaymentBalance(Subscriber sourceSubscriber, Subscriber destinationSubscriber, float amount, String comments)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Checks whether there is an active perpetual service available for a subscriber.
     * This method determines if the subscriber has any service that does not have an
     * expiration date and is currently active.
     *
     * @param subscriberID The unique identifier of the subscriber.
     * @return True if an active perpetual service is available, otherwise false.
     * @throws PortalException If there is an issue with the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If a rollback is required. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isActivePerpetualServiceAvailableOfSubscriber(String subscriberID) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Processes the unsuspension of a child subscriber in the system. This method is
     * responsible for updating the status of a child subscriber from suspended to active.
     * It may include additional steps such as reactivating associated inventories and
     * services.
     *
     * @param subscriber The child Subscriber object to unsuspend.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the unsuspension process. @AIGeneratedComment.
     */
    public void processUnSuspendChildSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * The method removeSubscriberTokens, removes any authentication tokens or session
     * identifiers associated with the subscriber's account for the specified service
     * option. This is typically used to log out a subscriber from a particular service or
     * to clear session data.
     *
     * @param subscriber The subscriber whose tokens are to be removed.
     * @param serviceOption The service option for which the subscriber's tokens are to be
     *            cleared. @AIGeneratedComment.
     */
    public void removeSubscriberTokens(Subscriber subscriber, ServiceOptions serviceOption)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * The method renewSubscriberToken, renews the authentication token associated with
     * the subscriber's account using the given service transaction. This is typically
     * used to refresh session tokens to maintain an active session for the subscriber.
     *
     * @param serviceTransaction The service transaction used to renew the subscriber's
     *            token.
     * @param subscriber The subscriber whose token is to be renewed.
     * @return The Subscriber object with the renewed token. @AIGeneratedComment.
     */
    public Subscriber renewSubscriberToken(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * The method revokePaymentPendingInCaseOfOnboarding, revokes the payment pending
     * status during the onboarding process. This is particularly useful when the
     * onboarding process is interrupted and the payment status needs to be reset.
     *
     * @param subscriber The subscriber whose payment pending status needs to be revoked.
     * @throws AlepoRollBackException If there is a rollback error during the operation.
     * @throws PortalException If there is a portal-level error during the operation.
     * @throws SystemException If there is a system-level error during the
     *             operation. @AIGeneratedComment.
     */
    public void revokePaymentPendingInCaseOfOnboarding(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * The method rollBackSubscriber, reverts the changes made to a subscriber's account
     * in the event of an error or transaction failure. It ensures that the subscriber's
     * account is restored to its previous state before the failed operation.
     *
     * @param subscriber The subscriber whose changes are to be rolled back.
     * @return The Subscriber object with its state restored to the pre-operation
     *         condition.
     * @throws SystemException If there is a system-level error during the rollback.
     * @throws NumberFormatException If there is an error in number formatting during the
     *             rollback.
     * @throws PortalException If there is a portal-level error during the
     *             rollback. @AIGeneratedComment.
     */
    public Subscriber rollBackSubscriber(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException;


    /**
     * Sets the dunning status of a subscriber based on certain criteria. The dunning
     * process involves the steps taken to collect debts from subscribers who are overdue
     * on payments. This method may throw exceptions if there are issues updating the
     * dunning status.
     *
     * @param subscriber The Subscriber object whose dunning status needs to be updated.
     * @throws NumberFormatException If there is an error in number formatting.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void setDunningStatus(Subscriber subscriber) throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Updates the product index associated with a subscriber. The product index may be
     * used to track the subscriber's current product or service package. This method may
     * throw exceptions if there are issues updating the product index.
     *
     * @param subscriber The Subscriber object to update.
     * @param productIndex The new product index to assign to the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    @Deprecated
    public void setProductIndex(Subscriber subscriber, long productIndex) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Sets tokens for a subscriber based on default service options. This method can
     * throw exceptions due to portal or system errors, or if a rollback is needed after a
     * failure.
     *
     * @param subscriber The subscriber object to which the tokens are to be set.
     * @throws PortalException If a portal-related error occurs during the token setting
     *             process.
     * @throws SystemException If a system-related error occurs during the token setting
     *             process.
     * @throws AlepoRollBackException If the token setting process fails and a rollback is
     *             required. @AIGeneratedComment.
     */
    @Deprecated
    public void setTokens(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Sets tokens for a subscriber based on the provided service options. This method may
     * throw exceptions if there are errors related to the portal, system, or if a
     * rollback is required.
     *
     * @param subscriber The subscriber object to which the tokens are to be set.
     * @param serviceOption The service options that determine the tokens to be set.
     * @throws PortalException If a portal-related error occurs during the process.
     * @throws SystemException If a system-related error occurs during the process.
     * @throws AlepoRollBackException If the process fails and a rollback is
     *             necessary. @AIGeneratedComment.
     */
    public void setTokens(Subscriber subscriber, ServiceOptions serviceOption) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Initiates services for a subscriber upon their first connection to the network.
     * This method is typically called as part of the subscriber onboarding process when a
     * new connection is detected. It may throw exceptions if there are issues starting
     * the services.
     *
     * @param subscriber The Subscriber object for which services are to be started.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void startOnFirstConnect(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Suspends a subscriber in the system as of a specified suspension date. This method
     * changes the subscriber's status to suspended and logs the suspension date. It may
     * also involve suspending associated inventories.
     *
     * @param subscriber The Subscriber object to be suspended.
     * @param suspendDate The date on which the subscriber is to be suspended.
     * @return The Subscriber object with updated status and suspension date.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the suspension process. @AIGeneratedComment.
     */
    public Subscriber suspendSubscriber(Subscriber subscriber, Date suspendDate) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Unblocks the inventories associated with a given subscriber. This method is
     * typically called when a subscriber is no longer blocked or suspended, and access to
     * their associated inventories should be restored.
     *
     * @param subscriber The Subscriber object whose inventories are to be unblocked.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs. @AIGeneratedComment.
     */
    public void unblockInventories(Subscriber subscriber) throws PortalException, SystemException;


    /**
     * Unblocks a previously blocked subscriber in the system. This method changes the
     * subscriber's status to active and may involve additional steps such as unblocking
     * associated inventories.
     *
     * @param subscriber The Subscriber object to be unblocked.
     * @return The Subscriber object with updated status.
     * @throws PortalException If a portal-level error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the unblocking process. @AIGeneratedComment.
     */
    public Subscriber unblockSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * The method unfreezeSubscriber, restores a subscriber's account from a frozen state
     * to active status. It optionally extends the validity of the subscriber's account
     * based on the intervalPeriod provided.
     *
     * @param subscriber The subscriber to be unfrozen.
     * @param intervalPeriod The period of time for which to extend the subscriber's
     *            validity, if applicable.
     * @param extendValidity A boolean indicating whether to extend the subscriber's
     *            validity.
     * @return The Subscriber object with updated status and potentially extended
     *         validity. @AIGeneratedComment.
     */
    public Subscriber unfreezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * The method unSuspendSubscriber, reactivates a previously suspended subscriber in
     * the system. It ensures that the subscriber's account is active and can utilize
     * services again.
     *
     * @param subscriber The subscriber to be unsuspended.
     * @return The Subscriber object with updated status after unsuspension.
     * @throws PortalException If there is a portal-level error during the operation.
     * @throws SystemException If there is a system-level error during the operation.
     * @throws AlepoRollBackException If there is a rollback error during the
     *             operation. @AIGeneratedComment.
     */
    public Subscriber unSuspendSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Updates an existing affiliate's information in the system to that of a standard
     * subscriber. This method may involve updating various fields and statuses associated
     * with the Subscriber object.
     *
     * @param subscriber The Subscriber object containing updated information.
     * @return The updated Subscriber object after saving changes to the database.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-level error occurs. @AIGeneratedComment.
     */
    public Subscriber updateAffiliateAsSubscriber(Subscriber subscriber) throws PortalException, SystemException;


    /**
     * Updates the subscriber in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriber the subscriber
     * @return the subscriber that was updated
     * @throws NumberFormatException
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public Subscriber updateSubscriber(Subscriber subscriber) throws NumberFormatException, SystemException;


    /**
     * The method updateSubscriberPaymentBalance, updates the payment balance of a
     * subscriber based on a transaction amount. This could be used for adding credit to a
     * subscriber's account or deducting charges.
     *
     * @param subscriber The subscriber whose payment balance is to be updated.
     * @param transactionAmount The amount by which the subscriber's balance will be
     *            updated.
     * @return The Subscriber object with the updated payment
     *         balance. @AIGeneratedComment.
     */
    public Subscriber updateSubscriberPaymentBalance(Subscriber subscriber, double transactionAmount)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;
}