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
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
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

import java.util.List;
import java.util.Map;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for SubscriberDetail. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface SubscriberDetailLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberDetailLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the subscriber detail local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * SubscriberDetailLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the subscriber detail to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetail the subscriber detail
     * @return the subscriber detail that was added
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberDetail addSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException;


    /**
     * Adds a new subscriber's details as an affiliate in the system. This method creates
     * a new affiliate record for the subscriber, which can be used for managing affiliate
     * relationships, tracking commissions, or other affiliate-related activities.
     *
     * @param subscriberDetail The SubscriberDetail object to be added as an affiliate.
     * @return The SubscriberDetail object after it has been successfully added as an
     *         affiliate.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the addition.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the addition. @AIGeneratedComment.
     */
    public SubscriberDetail addSubscriberDetailAsAffiliate(SubscriberDetail subscriberDetail) throws PortalException, SystemException;


    /**
     * Compares the given SubscriberDetail object with its original data in the system.
     * This method is used to identify any discrepancies or changes between the current
     * state of the subscriber's details and the original state when first recorded.
     *
     * @param subscriberDetail The SubscriberDetail object to compare with the original.
     * @return A map with keys representing the fields compared and values as Result
     *         objects indicating the comparison outcome. @AIGeneratedComment.
     */
    public Map<String, Result> compareWithOriginal(SubscriberDetail subscriberDetail);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new subscriber detail with the primary key. Does not add the subscriber
     * detail to the database.
     *
     * @param userIndex the primary key for the new subscriber detail
     * @return the new subscriber detail
     */
    @Transactional(enabled = false)
    public SubscriberDetail createSubscriberDetail(long userIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the subscriber detail with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail that was removed
     * @throws PortalException if a subscriber detail with the primary key could not be
     *             found
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriberDetail deleteSubscriberDetail(long userIndex) throws PortalException;


    /**
     * Deletes the subscriber detail from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetail the subscriber detail
     * @return the subscriber detail that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public SubscriberDetail deleteSubscriberDetail(SubscriberDetail subscriberDetail);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl</code>.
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


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberDetail fetchSubscriberDetail(long userIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Retrieves a list of subscribers associated with a given affiliate index. This
     * method is used to obtain all subscribers that are linked to a specific affiliate,
     * which may be necessary for reporting, commission calculations, or tracking
     * affiliate performance.
     *
     * @param affiliateIndex The index of the affiliate whose subscribers are to be
     *            retrieved.
     * @return A list of SubscriberDetail objects representing the subscribers associated
     *         with the affiliate.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberDetail> getAffiliateSubscribers(Long affiliateIndex) throws SystemException;


    /**
     * Retrieves a list of SubscriberDetail objects that represent the child accounts of a
     * given parent subscriber. This method is used in scenarios where subscriber accounts
     * are hierarchically organized and it is necessary to obtain the details of all child
     * accounts under a specific parent account.
     *
     * @param parentSubscriberIndex The index of the parent subscriber whose child account
     *            details are to be retrieved.
     * @return A list of SubscriberDetail objects corresponding to the child subscribers.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the retrieval. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberDetail> getChlidSubscriberDetails(int parentSubscriberIndex) throws SystemException;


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
     * Returns the subscriber detail with the primary key.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws PortalException if a subscriber detail with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberDetail getSubscriberDetail(long userIndex) throws PortalException;


    /**
     * Returns a range of all the subscriber details.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of subscriber details
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<SubscriberDetail> getSubscriberDetails(int start, int end);


    /**
     * Fetches subscriber details using the subscriber ID as a key. This method retrieves
     * the details of a subscriber from the system using their unique subscriber ID. If
     * the subscriber ID does not exist in the system, a NoSuchSubscriberException is
     * thrown.
     *
     * @param subscriberID The unique identifier for the subscriber.
     * @return The SubscriberDetail object containing the subscriber's information.
     * @throws NoSuchSubscriberException If the subscriber ID is not found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberDetail getSubscriberDetails(String subscriberID) throws NoSuchSubscriberException, PortalException, SystemException;


    /**
     * Retrieves subscriber details based on the provided email address. This method looks
     * up the subscriber in the system using their email and returns the associated
     * details. If no subscriber is found with the given email, a
     * NoSuchSubscriberException is thrown.
     *
     * @param email The email address associated with the subscriber's account.
     * @return The SubscriberDetail object containing the subscriber's information.
     * @throws NoSuchSubscriberException If the subscriber cannot be found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberDetail getSubscriberDetailsByEmail(String email) throws NoSuchSubscriberException, PortalException, SystemException;


    /**
     * Retrieves subscriber details based on the provided mobile number. This method
     * searches for a subscriber by their mobile number and returns the corresponding
     * details. If the mobile number does not match any subscriber, a
     * NoSuchSubscriberException is thrown.
     *
     * @param mobile The mobile number associated with the subscriber's account.
     * @return The SubscriberDetail object containing the subscriber's information.
     * @throws NoSuchSubscriberException If the subscriber cannot be found.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public SubscriberDetail getSubscriberDetailsByMobile(String mobile) throws NoSuchSubscriberException, PortalException, SystemException;


    /**
     * Returns the number of subscriber details.
     *
     * @return the number of subscriber details
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getSubscriberDetailsCount();


    /**
     * Retrieves the type of user account based on the subscriber index provided. This
     * method is used to determine the category or classification of a user's account such
     * as personal, business, or any other predefined type within the system.
     *
     * @param subscriberIndex The unique index of the subscriber to find the account type
     *            for.
     * @return The account type as a String. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getUserAccountType(long subscriberIndex);


    /**
     * Performs the necessary reset actions on a subscriber's account when it reaches
     * expiration. This method may involve resetting account balances, usage counters, or
     * other relevant data that needs to be cleared or set to a default state at the end
     * of a billing cycle or subscription period.
     *
     * @param subscriberIndex The unique index of the subscriber whose account needs to be
     *            reset upon expiration.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the reset action.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the reset action. @AIGeneratedComment.
     */
    public void resetOnExpirationAction(long subscriberIndex) throws PortalException, SystemException;


    /**
     * Reverts changes to a subscriber's details in the event of a transaction failure.
     * This method is used to roll back any changes made to a subscriber's details if a
     * part of the transaction cannot be completed successfully. It helps maintain data
     * integrity by ensuring that partial updates do not persist.
     *
     * @param subscriberDetail The SubscriberDetail object containing the subscriber's
     *            information to revert.
     * @return The original SubscriberDetail object before the changes were applied.
     * @throws SystemException If a system-level error occurs during the rollback
     *             process. @AIGeneratedComment.
     */
    public SubscriberDetail rollBackSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException;


    /**
     * Sets the affiliate index for a given subscriber's details. This method updates the
     * subscriber's detail record to associate it with an affiliate, which may be used for
     * tracking referrals, commissions, or other affiliate-related activities.
     *
     * @param subscriberDetail The SubscriberDetail object to update with an affiliate
     *            index.
     * @throws AlepoRollBackException If there is a transaction rollback due to an error
     *             during the update process.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the update.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the update. @AIGeneratedComment.
     */
    public void setAffiliateIndex(SubscriberDetail subscriberDetail) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Sets a new product plan index for a subscriber at the end of the current plan
     * (EOP). This method is typically called to transition a subscriber to a new plan
     * upon the completion or expiration of their current plan. It handles the necessary
     * updates to the subscriber's plan index.
     *
     * @param subscriberIndex The unique index of the subscriber whose plan index is to be
     *            updated.
     * @param productIndex The index of the new product plan to assign to the subscriber.
     * @throws PortalException If there is an issue with the portal's internal processes
     *             during the plan update.
     * @throws SystemException If there is an issue with the system's internal processes
     *             during the plan update.
     * @throws AlepoRollBackException If there is a transaction rollback due to an error
     *             during the update process. @AIGeneratedComment.
     */
    public void setNewPlanIndexForEOP(long subscriberIndex, int productIndex) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Updates the subscriber detail in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetail the subscriber detail
     * @return the subscriber detail that was updated
     * @throws SystemException
     */
    @Indexable(type = IndexableType.REINDEX)
    public SubscriberDetail updateSubscriberDetail(SubscriberDetail subscriberDetail) throws SystemException;
}