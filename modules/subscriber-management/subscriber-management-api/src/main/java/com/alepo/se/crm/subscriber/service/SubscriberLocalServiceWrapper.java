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
 * Provides a wrapper for {@link SubscriberLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberLocalService
 * @generated
 */
public class SubscriberLocalServiceWrapper implements ServiceWrapper<SubscriberLocalService>, SubscriberLocalService
{

    public SubscriberLocalServiceWrapper(SubscriberLocalService subscriberLocalService)
    {
        _subscriberLocalService = subscriberLocalService;
    }


    /**
     * Adds the affiliate entry in subscriber table.
     *
     * @param subscriber the subscriber
     * @return the subscriber
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber addAffiliateAsSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.addAffiliateAsSubscriber(subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber addSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.addSubscriber(subscriber);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber adjustValidity(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            java.util.Date expireDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _subscriberLocalService.adjustValidity(subscriber, expireDate);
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
    @Override
    public void apporveSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.apporveSubscriber(subscriber);
    }


    @Override
    public void blockInventories(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.blockInventories(subscriber);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber blockSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            java.util.Date blockDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.blockSubscriber(subscriber, blockDate);
    }


    @Override
    public void checkIfSubscriberIsMBR(com.alepo.se.crm.subscriber.model.SubscriberDetail subscriberDetail)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.checkIfSubscriberIsMBR(subscriberDetail);
    }


    @Override
    public java.util.Map<String, com.alepo.se.administrator.utils.Result> compareWithOriginal(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
    {
        return _subscriberLocalService.compareWithOriginal(subscriber);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber with the primary key. Does not add the subscriber to the
     * database.
     *
     * @param subscriberIndex the primary key for the new subscriber
     * @return the new subscriber
     */
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber createSubscriber(long subscriberIndex)
    {
        return _subscriberLocalService.createSubscriber(subscriberIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber debitAccount(com.alepo.se.crm.subscriber.model.Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.debitAccount(subscriber, charge);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber debitFromUPB(com.alepo.se.crm.subscriber.model.Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _subscriberLocalService.debitFromUPB(subscriber, charge);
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
    @Override
    public void deleteAlepoUsers(long subscriberIndex, Boolean doNotTakeBackUp)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.deleteAlepoUsers(subscriberIndex, doNotTakeBackUp);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber deleteSubscriber(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberLocalService.deleteSubscriber(subscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber deleteSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
    {
        return _subscriberLocalService.deleteSubscriber(subscriber);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberLocalService.dynamicQuery();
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
        return _subscriberLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _subscriberLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _subscriberLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberLocalService.dynamicQueryCount(dynamicQuery, projection);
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
    @Override
    public void expireSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.expireSubscriber(subscriber, serviceOption);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber fetchSubscriber(long subscriberIndex)
    {
        return _subscriberLocalService.fetchSubscriber(subscriberIndex);
    }


    @Override
    public void finalizedSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        _subscriberLocalService.finalizedSubscriber(subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber freezeSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber, long intervalPeriod,
            boolean extendValidity) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.freezeSubscriber(subscriber, intervalPeriod, extendValidity);
    }


    /**
     * Generates the auto subscriber id and checks for duplicate entry.
     *
     * @param pattern the pattern
     * @param checkForDuplicate the check for duplicate
     * @return the string
     */
    @Override
    public String generateAutoSubscriberId(String pattern, boolean checkForDuplicate)
    {
        return _subscriberLocalService.generateAutoSubscriberId(pattern, checkForDuplicate);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberLocalService.getActionableDynamicQuery();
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getActiveBankOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getActiveBankOfSubscriber(subscriberID);
    }


    @Deprecated
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveOrPendingServicesOfSubscriber(long subscriberIndex,
            long productIndex) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getActiveOrPendingServicesOfSubscriber(subscriberIndex, productIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getActiveServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getActiveServicesOfSubscriber(subscriberID);
    }


    /**
     * Returns the billing policy name.
     *
     * @param billingPolicyIndex the billing policy index
     * @return subscriber billing policy name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public String getBillingPolicy(long billingPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getBillingPolicy(billingPolicyIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getCancelledServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getCancelledServicesOfSubscriber(subscriberID);
    }


    /**
     * Returns the list of child subscriber id's which are associated with the parent
     * subscribers.
     *
     * @param subscriberIndex the subscriber index
     * @return the child subscribers for parent subscriber
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public String[] getChildSubscribersForParentSubscriber(int subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _subscriberLocalService.getChildSubscribersForParentSubscriber(subscriberIndex);
    }


    /**
     * Returns the device type.
     *
     * @param subscriberIndex the subscriber index
     * @return Map of subscriber devices with there categories
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.Map<String, String> getDevices(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getDevices(subscriberIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getExpireServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getExpireServicesOfSubscriber(subscriberID);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the plan name.
     *
     * @param productIndex the product index
     * @return subscriber plan name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public String getPlan(long productIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getPlan(productIndex);
    }


    /**
     * Returns the subscriber with the primary key.
     *
     * @param subscriberIndex the primary key of the subscriber
     * @return the subscriber
     * @throws PortalException if a subscriber with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber getSubscriber(long subscriberIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberLocalService.getSubscriber(subscriberIndex);
    }


    /**
     * Returns the subscriber via subscriber id.
     *
     * @param subscriberID the subscriber id
     * @return subscriber
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber getSubscriber(String subscriberID)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getSubscriber(subscriberID);
    }


    /**
     * Returns the list of subscribers associated with plan index.
     *
     * @param planIndex the plan index
     * @return list of subscribers
     * @throws SystemException the system exception
     * @throws NoSuchSubscriberException the no such subscriber exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.Subscriber> getSubscriberAssociatedWithPlan(int planIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getSubscriberAssociatedWithPlan(planIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber getSubscriberAssociatedWithToken(String token)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getSubscriberAssociatedWithToken(token);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber getSubscriberByServiceIdentifier(String identifierKey, String identifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getSubscriberByServiceIdentifier(identifierKey, identifierValue);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.Subscriber> getSubscribers(int start, int end)
    {
        return _subscriberLocalService.getSubscribers(start, end);
    }


    /**
     * Returns the number of subscribers.
     *
     * @return the number of subscribers
     */
    @Override
    public int getSubscribersCount()
    {
        return _subscriberLocalService.getSubscribersCount();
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.ServicesTransactions> getSuspendedServicesOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getSuspendedServicesOfSubscriber(subscriberID);
    }


    /**
     * Returns the total count of active subscribers.
     *
     * @return Count of Active total subscribers
     * @throws SystemException the system exception
     */
    @Override
    public Long getTotalActiveSubscribers() throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getTotalActiveSubscribers();
    }


    /**
     * Returns the total count of subscribers.
     *
     * @return Count of total subscribers
     * @throws SystemException the system exception
     */
    @Override
    public Long getTotalSubscribers() throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.getTotalSubscribers();
    }


    @Override
    public void giftPaymentBalance(com.alepo.se.crm.subscriber.model.Subscriber sourceSubscriber,
            com.alepo.se.crm.subscriber.model.Subscriber destinationSubscriber, float amount, String comments)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.giftPaymentBalance(sourceSubscriber, destinationSubscriber, amount, comments);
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
    @Override
    public boolean isActivePerpetualServiceAvailableOfSubscriber(String subscriberID)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.isActivePerpetualServiceAvailableOfSubscriber(subscriberID);
    }


    /**
     * @param subscriber
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    @Override
    public void processUnSuspendChildSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.processUnSuspendChildSubscriber(subscriber);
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
    @Override
    public void removeSubscriberTokens(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.removeSubscriberTokens(subscriber, serviceOption);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber renewSubscriberToken(
            com.alepo.se.crm.subscriber.model.ServicesTransactions serviceTransaction, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _subscriberLocalService.renewSubscriberToken(serviceTransaction, subscriber);
    }


    @Override
    public void revokePaymentPendingInCaseOfOnboarding(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.revokePaymentPendingInCaseOfOnboarding(subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber rollBackSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _subscriberLocalService.rollBackSubscriber(subscriber);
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
    @Override
    public void setDunningStatus(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        _subscriberLocalService.setDunningStatus(subscriber);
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
    @Override
    public void setProductIndex(com.alepo.se.crm.subscriber.model.Subscriber subscriber, long productIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.setProductIndex(subscriber, productIndex);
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
    @Override
    public void setTokens(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.setTokens(subscriber);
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
    @Override
    public void setTokens(com.alepo.se.crm.subscriber.model.Subscriber subscriber, com.alepo.se.crm.pc.model.ServiceOptions serviceOption)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.setTokens(subscriber, serviceOption);
    }


    @Override
    public void startOnFirstConnect(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.startOnFirstConnect(subscriber);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber suspendSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            java.util.Date suspendDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.suspendSubscriber(subscriber, suspendDate);
    }


    @Override
    public void unblockInventories(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _subscriberLocalService.unblockInventories(subscriber);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber unblockSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.unblockSubscriber(subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber unfreezeSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            long intervalPeriod, boolean extendValidity) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.unfreezeSubscriber(subscriber, intervalPeriod, extendValidity);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber unSuspendSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.unSuspendSubscriber(subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber updateAffiliateAsSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberLocalService.updateAffiliateAsSubscriber(subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber updateSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _subscriberLocalService.updateSubscriber(subscriber);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.Subscriber updateSubscriberPaymentBalance(com.alepo.se.crm.subscriber.model.Subscriber subscriber,
            double transactionAmount) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException, NumberFormatException
    {
        return _subscriberLocalService.updateSubscriberPaymentBalance(subscriber, transactionAmount);
    }


    @Override
    public SubscriberLocalService getWrappedService()
    {
        return _subscriberLocalService;
    }


    @Override
    public void setWrappedService(SubscriberLocalService subscriberLocalService)
    {
        _subscriberLocalService = subscriberLocalService;
    }

    private SubscriberLocalService _subscriberLocalService;
}