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

import com.alepo.se.crm.subscriber.model.Subscriber;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;


/**
 * Provides the local service utility for Subscriber. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberLocalServiceImpl</code> and is
 * an access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberLocalService
 * @generated
 */
public class SubscriberLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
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
    public static Subscriber addAffiliateAsSubscriber(Subscriber subscriber) throws PortalException, SystemException
    {
        return getService().addAffiliateAsSubscriber(subscriber);
    }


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
    public static Subscriber addSubscriber(Subscriber subscriber) throws SystemException
    {
        return getService().addSubscriber(subscriber);
    }


    public static Subscriber adjustValidity(Subscriber subscriber, java.util.Date expireDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().adjustValidity(subscriber, expireDate);
    }


    /**
     * Sets and approves the subscriber as active, unbars the subscriber and sets new user
     * flag to 0. Recalculates service and the associated bank service end date.
     *
     * @param subscriber the subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void apporveSubscriber(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().apporveSubscriber(subscriber);
    }


    public static void blockInventories(Subscriber subscriber) throws PortalException, SystemException
    {
        getService().blockInventories(subscriber);
    }


    public static Subscriber blockSubscriber(Subscriber subscriber, java.util.Date blockDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().blockSubscriber(subscriber, blockDate);
    }


    public static void checkIfSubscriberIsMBR(com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        getService().checkIfSubscriberIsMBR(subscriberDetail);
    }


    public static Map<String, com.alepo.se.administrator.utils.Result> compareWithOriginal(Subscriber subscriber)
    {
        return getService().compareWithOriginal(subscriber);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber with the primary key. Does not add the subscriber to the
     * database.
     *
     * @param subscriberIndex the primary key for the new subscriber
     * @return the new subscriber
     */
    public static Subscriber createSubscriber(long subscriberIndex)
    {
        return getService().createSubscriber(subscriberIndex);
    }


    public static Subscriber debitAccount(Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().debitAccount(subscriber, charge);
    }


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
    public static Subscriber debitFromUPB(Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().debitFromUPB(subscriber, charge);
    }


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
    public static void deleteAlepoUsers(long subscriberIndex, Boolean doNotTakeBackUp)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().deleteAlepoUsers(subscriberIndex, doNotTakeBackUp);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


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
    public static Subscriber deleteSubscriber(long subscriberIndex) throws PortalException
    {
        return getService().deleteSubscriber(subscriberIndex);
    }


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
    public static Subscriber deleteSubscriber(Subscriber subscriber)
    {
        return getService().deleteSubscriber(subscriber);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberModelImpl</code>.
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
     * Expires the subscriber.
     *
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void expireSubscriber(Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().expireSubscriber(subscriber, serviceOption);
    }


    public static Subscriber fetchSubscriber(long subscriberIndex)
    {
        return getService().fetchSubscriber(subscriberIndex);
    }


    public static void finalizedSubscriber(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        getService().finalizedSubscriber(subscriber);
    }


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
    public static Subscriber freezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().freezeSubscriber(subscriber, intervalPeriod, extendValidity);
    }


    /**
     * Generates the auto subscriber id and checks for duplicate entry.
     *
     * @param pattern the pattern
     * @param checkForDuplicate the check for duplicate
     * @return the string
     */
    public static String generateAutoSubscriberId(String pattern, boolean checkForDuplicate)
    {
        return getService().generateAutoSubscriberId(pattern, checkForDuplicate);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the list of active banks of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return List of Subscriber Active banks
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static List<com.alepo.se.crm.subscriber.model.BankInstances> getActiveBankOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getActiveBankOfSubscriber(subscriberID);
    }


    @Deprecated
    public static List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveOrPendingServicesOfSubscriber(long subscriberIndex,
            long productIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getActiveOrPendingServicesOfSubscriber(subscriberIndex, productIndex);
    }


    /**
     * Returns the list of active services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of active services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getActiveServicesOfSubscriber(subscriberID);
    }


    /**
     * Returns the billing policy name.
     *
     * @param billingPolicyIndex the billing policy index
     * @return subscriber billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static String getBillingPolicy(long billingPolicyIndex) throws PortalException, SystemException
    {
        return getService().getBillingPolicy(billingPolicyIndex);
    }


    /**
     * Returns the list of cancelled services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of cancel services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getCancelledServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getCancelledServicesOfSubscriber(subscriberID);
    }


    /**
     * Returns the list of child subscriber id's which are associated with the parent
     * subscribers.
     *
     * @param subscriberIndex the subscriber index
     * @return the child subscribers for parent subscriber
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static String[] getChildSubscribersForParentSubscriber(int subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return getService().getChildSubscribersForParentSubscriber(subscriberIndex);
    }


    /**
     * Returns the device type.
     *
     * @param subscriberIndex the subscriber index
     * @return Map of subscriber devices with there categories
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static Map<String, String> getDevices(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().getDevices(subscriberIndex);
    }


    /**
     * Returns the list of expired services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of expire services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getExpireServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getExpireServicesOfSubscriber(subscriberID);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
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


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plan name.
     *
     * @param productIndex the product index
     * @return subscriber plan name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static String getPlan(long productIndex) throws PortalException, SystemException
    {
        return getService().getPlan(productIndex);
    }


    /**
     * Returns the subscriber with the primary key.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber
     * @throws PortalException if a subscriber with the primary key could not be found
     */
    public static Subscriber getSubscriber(long subscriberIndex) throws PortalException
    {
        return getService().getSubscriber(subscriberIndex);
    }


    /**
     * Returns the subscriber via subscriber id.
     *
     * @param subscriberID the subscriber id
     * @return subscriber
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    public static Subscriber getSubscriber(String subscriberID)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, SystemException
    {
        return getService().getSubscriber(subscriberID);
    }


    /**
     * Returns the list of subscribers associated with plan index.
     *
     * @param planIndex the plan index
     * @return list of subscribers
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    public static List<Subscriber> getSubscriberAssociatedWithPlan(int planIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, SystemException
    {
        return getService().getSubscriberAssociatedWithPlan(planIndex);
    }


    public static Subscriber getSubscriberAssociatedWithToken(String token)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, SystemException
    {
        return getService().getSubscriberAssociatedWithToken(token);
    }


    public static Subscriber getSubscriberByServiceIdentifier(String identifierKey, String identifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getSubscriberByServiceIdentifier(identifierKey, identifierValue);
    }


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
    public static List<Subscriber> getSubscribers(int start, int end)
    {
        return getService().getSubscribers(start, end);
    }


    /**
     * Returns the number of subscribers.
     *
     * @return the number of subscribers
     */
    public static int getSubscribersCount()
    {
        return getService().getSubscribersCount();
    }


    /**
     * Returns the list of suspended services of a subscriber.
     *
     * @param subscriberID the subscriber id
     * @return list of suspended services of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSuspendedServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().getSuspendedServicesOfSubscriber(subscriberID);
    }


    /**
     * Returns the total count of active subscribers.
     *
     * @return Count of Active total subscribers
     * @throws SystemException the system exception
     */
    public static Long getTotalActiveSubscribers() throws SystemException
    {
        return getService().getTotalActiveSubscribers();
    }


    /**
     * Returns the total count of subscribers.
     *
     * @return Count of total subscribers
     * @throws SystemException the system exception
     */
    public static Long getTotalSubscribers() throws SystemException
    {
        return getService().getTotalSubscribers();
    }


    public static void giftPaymentBalance(Subscriber sourceSubscriber, Subscriber destinationSubscriber, float amount, String comments)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().giftPaymentBalance(sourceSubscriber, destinationSubscriber, amount, comments);
    }


    /**
     * Return true when subscriber has active perpetual service available.
     *
     * @param subscriberID
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public static boolean isActivePerpetualServiceAvailableOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().isActivePerpetualServiceAvailableOfSubscriber(subscriberID);
    }


    /**
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public static void processUnSuspendChildSubscriber(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().processUnSuspendChildSubscriber(subscriber);
    }


    /**
     * Deletes the tokens of a subscriber.
     *
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void removeSubscriberTokens(Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().removeSubscriberTokens(subscriber, serviceOption);
    }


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
    public static Subscriber renewSubscriberToken(com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().renewSubscriberToken(serviceTransaction, subscriber);
    }


    public static void revokePaymentPendingInCaseOfOnboarding(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().revokePaymentPendingInCaseOfOnboarding(subscriber);
    }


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
    public static Subscriber rollBackSubscriber(Subscriber subscriber) throws NumberFormatException, PortalException, SystemException
    {
        return getService().rollBackSubscriber(subscriber);
    }


    /**
     * update subscribers state to dunning
     *
     * @param subscriber
     * @throws NumberFormatException
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    public static void setDunningStatus(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        getService().setDunningStatus(subscriber);
    }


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
    public static void setProductIndex(Subscriber subscriber, long productIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().setProductIndex(subscriber, productIndex);
    }


    /**
     * Sets and/or updates the tokens.
     *
     * @param subscriber the new tokens
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Deprecated
    public static void setTokens(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().setTokens(subscriber);
    }


    /**
     * Sets and/or updates the tokens.
     *
     * @param subscriber
     * @param serviceOption the new tokens
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static void setTokens(Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().setTokens(subscriber, serviceOption);
    }


    public static void startOnFirstConnect(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().startOnFirstConnect(subscriber);
    }


    public static Subscriber suspendSubscriber(Subscriber subscriber, java.util.Date suspendDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().suspendSubscriber(subscriber, suspendDate);
    }


    public static void unblockInventories(Subscriber subscriber) throws PortalException, SystemException
    {
        getService().unblockInventories(subscriber);
    }


    public static Subscriber unblockSubscriber(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().unblockSubscriber(subscriber);
    }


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
    public static Subscriber unfreezeSubscriber(Subscriber subscriber, long intervalPeriod, boolean extendValidity)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().unfreezeSubscriber(subscriber, intervalPeriod, extendValidity);
    }


    public static Subscriber unSuspendSubscriber(Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().unSuspendSubscriber(subscriber);
    }


    /**
     * Updates the affiliate entry in subscriber table.
     *
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public static Subscriber updateAffiliateAsSubscriber(Subscriber subscriber) throws PortalException, SystemException
    {
        return getService().updateAffiliateAsSubscriber(subscriber);
    }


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
    public static Subscriber updateSubscriber(Subscriber subscriber) throws NumberFormatException, SystemException
    {
        return getService().updateSubscriber(subscriber);
    }


    public static Subscriber updateSubscriberPaymentBalance(Subscriber subscriber, double transactionAmount)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, NumberFormatException, PortalException, SystemException
    {
        return getService().updateSubscriberPaymentBalance(subscriber, transactionAmount);
    }


    public static SubscriberLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriberLocalService _service;
}