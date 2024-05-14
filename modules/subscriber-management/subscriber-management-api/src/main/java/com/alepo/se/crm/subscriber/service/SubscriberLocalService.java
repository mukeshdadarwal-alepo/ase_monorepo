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
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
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
     * Adds the affiliate entry in subscriber table.
     *
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    public Subscriber adjustValidity(Subscriber subscriber, Date expireDate)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Sets and approves the subscriber as active, unbars the subscriber and sets new user
     * flag to 0. Recalculates service and the associated bank service end date.
     *
     * @param subscriber the subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void apporveSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    public void blockInventories(Subscriber subscriber) throws PortalException, SystemException;


    public Subscriber blockSubscriber(Subscriber subscriber, Date blockDate) throws AlepoRollBackException, PortalException, SystemException;


    public void checkIfSubscriberIsMBR(SubscriberDetail subscriberDetail) throws AlepoRollBackException, SystemException;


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


    public Subscriber debitAccount(Subscriber subscriber, double charge) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * This method is used in case of insufficient balance.Charge Amount gets deducted
     * from UPB.
     *
     * @param subscriber
     * @param charge
     * @return
     * @throws NumberFormatException
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public Subscriber debitFromUPB(Subscriber subscriber, double charge)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Deletes all the user entries. The doNotTakeBackUp is a flag to decide whether to
     * store the user history or not.
     *
     * @param subscriberIndex the subscriber index
     * @param doNotTakeBackUp the do not take back up
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Expires the subscriber.
     *
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void expireSubscriber(Subscriber subscriber, ServiceOptions serviceOption) throws AlepoRollBackException, PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber fetchSubscriber(long subscriberIndex);


    public void finalizedSubscriber(Subscriber subscriber) throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * Extend the subscriber expire date with freeze interval.
     *
     * @param subscriber
     * @param intervalPeriod
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @see com.alepo.product.ase.service.SubscriberLocalService#freezeSubscriber
     *      (com.alepo.product.ase.model.Subscriber, int)
     */
    public Subscriber freezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Generates the auto subscriber id and checks for duplicate entry.
     *
     * @param pattern the pattern
     * @param checkForDuplicate the check for duplicate
     * @return the string
     */
    public String generateAutoSubscriberId(String pattern, boolean checkForDuplicate);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the list of active banks of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return List of Subscriber Active banks
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getActiveBankOfSubscriber(String subscriberID) throws AlepoRollBackException, PortalException, SystemException;


    @Deprecated
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveOrPendingServicesOfSubscriber(long subscriberIndex, long productIndex)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Returns the list of active services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of active services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getActiveServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Returns the billing policy name.
     *
     * @param billingPolicyIndex the billing policy index
     * @return subscriber billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String getBillingPolicy(long billingPolicyIndex) throws PortalException, SystemException;


    /**
     * Returns the list of cancelled services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of cancel services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getCancelledServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Returns the list of child subscriber id's which are associated with the parent
     * subscribers.
     *
     * @param subscriberIndex the subscriber index
     * @return the child subscribers for parent subscriber
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public String[] getChildSubscribersForParentSubscriber(int subscriberIndex) throws AlepoRollBackException;


    /**
     * Returns the device type.
     *
     * @param subscriberIndex the subscriber index
     * @return Map of subscriber devices with there categories
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Map<String, String> getDevices(long subscriberIndex) throws PortalException, SystemException;


    /**
     * Returns the list of expired services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of expire services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the plan name.
     *
     * @param productIndex the product index
     * @return subscriber plan name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the subscriber via subscriber id.
     *
     * @param subscriberID the subscriber id
     * @return subscriber
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber getSubscriber(String subscriberID) throws NoSuchSubscriberException, SystemException;


    /**
     * Returns the list of subscribers associated with plan index.
     *
     * @param planIndex the plan index
     * @return list of subscribers
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<Subscriber> getSubscriberAssociatedWithPlan(int planIndex) throws NoSuchSubscriberException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Subscriber getSubscriberAssociatedWithToken(String token) throws NoSuchSubscriberException, SystemException;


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
     * Returns the list of suspended services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of suspended services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ServicesTransactions> getSuspendedServicesOfSubscriber(String subscriberID)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Returns the total count of active subscribers.
     *
     * @return Count of Active total subscribers
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getTotalActiveSubscribers() throws SystemException;


    /**
     * Returns the total count of subscribers.
     *
     * @return Count of total subscribers
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getTotalSubscribers() throws SystemException;


    public void giftPaymentBalance(Subscriber sourceSubscriber, Subscriber destinationSubscriber, float amount, String comments)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Return true when subscriber has active perpetual service available.
     *
     * @param subscriberID
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isActivePerpetualServiceAvailableOfSubscriber(String subscriberID) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public void processUnSuspendChildSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Deletes the tokens of a subscriber.
     *
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void removeSubscriberTokens(Subscriber subscriber, ServiceOptions serviceOption)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Renews the token for the subscriber.
     *
     * @param serviceTransaction the service transaction
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public Subscriber renewSubscriberToken(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    public void revokePaymentPendingInCaseOfOnboarding(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Updates the subscriber and roll back the details.
     *
     * @param subscriber
     * @return
     * @throws SystemException
     * @throws NumberFormatException
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    public Subscriber rollBackSubscriber(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException;


    /**
     * update subscribers state to dunning
     *
     * @param subscriber
     * @throws NumberFormatException
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public void setDunningStatus(Subscriber subscriber) throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;


    /**
     * The setProductIndex has other functional updates on other column that's why it is
     * moved from SubscriberImpl.java
     *
     * @param subscriber
     * @param productIndex
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    @Deprecated
    public void setProductIndex(Subscriber subscriber, long productIndex) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Sets and/or updates the tokens.
     *
     * @param subscriber the new tokens
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Deprecated
    public void setTokens(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Sets and/or updates the tokens.
     *
     * @param subscriber
     * @param serviceOption the new tokens
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void setTokens(Subscriber subscriber, ServiceOptions serviceOption) throws AlepoRollBackException, PortalException, SystemException;


    public void startOnFirstConnect(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    public Subscriber suspendSubscriber(Subscriber subscriber, Date suspendDate) throws AlepoRollBackException, PortalException, SystemException;


    public void unblockInventories(Subscriber subscriber) throws PortalException, SystemException;


    public Subscriber unblockSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Set the subscriber expire date with unfreeze interval.
     *
     * @param subscriber
     * @param intervalPeriod
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @see com.alepo.product.ase.service.SubscriberLocalService#unfreezeSubscriber
     *      (com.alepo.product.ase.model.Subscriber, int)
     */
    public Subscriber unfreezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws AlepoRollBackException, PortalException, SystemException;


    public Subscriber unSuspendSubscriber(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Updates the affiliate entry in subscriber table.
     *
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    public Subscriber updateSubscriberPaymentBalance(Subscriber subscriber, double transactionAmount)
            throws AlepoRollBackException, NumberFormatException, PortalException, SystemException;
}