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
 * Provides a wrapper for {@link SubscriptionIdentifierLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionIdentifierLocalService
 * @generated
 */
public class SubscriptionIdentifierLocalServiceWrapper
        implements
            ServiceWrapper<SubscriptionIdentifierLocalService>,
            SubscriptionIdentifierLocalService
{

    public SubscriptionIdentifierLocalServiceWrapper(SubscriptionIdentifierLocalService subscriptionIdentifierLocalService)
    {
        _subscriptionIdentifierLocalService = subscriptionIdentifierLocalService;
    }


    /**
     * Adds the subscription identifier to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifier the subscription identifier
     * @return the subscription identifier that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier addSubscriptionIdentifier(
            com.alepo.se.crm.subscriber.model.SubscriptionIdentifier subscriptionIdentifier)
    {
        return _subscriptionIdentifierLocalService.addSubscriptionIdentifier(subscriptionIdentifier);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier createSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        return _subscriptionIdentifierLocalService.createSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscription identifier with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier that was removed
     * @throws PortalException if a subscription identifier with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier deleteSubscriptionIdentifier(long subscriptionIdentifierIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.deleteSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    /**
     * Deletes the subscription identifier from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifier the subscription identifier
     * @return the subscription identifier that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier deleteSubscriptionIdentifier(
            com.alepo.se.crm.subscriber.model.SubscriptionIdentifier subscriptionIdentifier)
    {
        return _subscriptionIdentifierLocalService.deleteSubscriptionIdentifier(subscriptionIdentifier);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriptionIdentifierLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriptionIdentifierLocalService.dynamicQuery();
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
        return _subscriptionIdentifierLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl</code>.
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
        return _subscriptionIdentifierLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl</code>.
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
        return _subscriptionIdentifierLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriptionIdentifierLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriptionIdentifierLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier fetchSubscriptionIdentifier(long subscriptionIdentifierIndex)
    {
        return _subscriptionIdentifierLocalService.fetchSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    @Override
    public java.util.Map<Long, String> fetchUnqiueSubscriptionIdentifierIndexValueMap(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.fetchUnqiueSubscriptionIdentifierIndexValueMap(subscriberIndex);
    }


    @Override
    public java.util.Map<String, String> fetchUnqiueSubscriptionIdentifierKeyValueMap(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.fetchUnqiueSubscriptionIdentifierKeyValueMap(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriptionIdentifierLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(long subscriberIndex,
            String identifierKey, String identifierValue, String subscriptionType)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _subscriptionIdentifierLocalService.getAnySubscriberIdentifierIfNotPresentAndSubscriptionType(subscriberIndex, identifierKey,
                identifierValue, subscriptionType);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getBySubscriberAndIdentifier(long subscriberIndex, String identifierKey,
            String identifierValue)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberAndIdentifierKey(long subscriberIndex,
            String identifierKey)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberAndIdentifierKey(subscriberIndex, identifierKey);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberIndex(long subscriberIndex)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberIndex(subscriberIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberTypeAndIdentifier(long subscriberIndex,
            String identifierKey, String subscriptionType)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getBySubscriberTypeAndIdentifierWithDescOrder(
            long subscriberIndex, String identifierKey, String subscriptionType)
    {
        return _subscriptionIdentifierLocalService.getBySubscriberTypeAndIdentifierWithDescOrder(subscriberIndex, identifierKey, subscriptionType);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriptionIdentifierLocalService.getIndexableActionableDynamicQuery();
    }


    @Override
    public java.util.Map<String, java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier>> getOrderedSubscriptionTypeIdentifierMap(
            long subscriberIndex)
    {
        return _subscriptionIdentifierLocalService.getOrderedSubscriptionTypeIdentifierMap(subscriberIndex);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriptionIdentifierLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public long getServiceRequestSubscriptionIdentifier(long userIndex, com.alepo.se.crm.subscriber.pojo.ServiceRequest serviceRequest,
            String subscriptionType)
    {
        return _subscriptionIdentifierLocalService.getServiceRequestSubscriptionIdentifier(userIndex, serviceRequest, subscriptionType);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(long subscriberIndex,
            String identifierKey, String identifierValue, String subscriptionType)
            throws com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException
    {
        return _subscriptionIdentifierLocalService.getSubscriberIdentifierAndSubscriptionTypeWithDescOrder(subscriberIndex, identifierKey,
                identifierValue, subscriptionType);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriberIdentifierByIDKeyAndType(long subscriberIndex, String identifierKey,
            String identifierValue, String subscriptionType) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        return _subscriptionIdentifierLocalService.getSubscriberIdentifierByIDKeyAndType(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
    }


    /**
     * Returns the subscription identifier with the primary key.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws PortalException if a subscription identifier with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriptionIdentifier(long subscriptionIdentifierIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifier(subscriptionIdentifierIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriptionIdentifierByIdentifierKeyAndValue(String identifierKey,
            String identifierValue)
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier getSubscriptionIdentifierByIdentifierValue(String IdentifierValue)
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifierByIdentifierValue(IdentifierValue);
    }


    /**
     * Returns a range of all the subscription identifiers.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of subscription identifiers
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriptionIdentifier> getSubscriptionIdentifiers(int start, int end)
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifiers(start, end);
    }


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
     */
    @Override
    public int getSubscriptionIdentifiersCount()
    {
        return _subscriptionIdentifierLocalService.getSubscriptionIdentifiersCount();
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierEntity(
            com.alepo.se.crm.pc.model.ServiceParameters serviceParameter, String identifierValue,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction);
    }


    /**
     * This method configures subscriberIdentifierindex to servicesTransactions.
     *
     * @param serviceParameter
     * @param identifierValue
     * @param servicesTransaction
     * @param isDependentRequest
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierEntity(
            com.alepo.se.crm.pc.model.ServiceParameters serviceParameter, String identifierValue,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction, boolean isDependentRequest)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierEntity(serviceParameter, identifierValue, servicesTransaction,
                isDependentRequest);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier manageSubscriptionIdentifierForAddon(
            com.alepo.se.crm.pc.model.ServiceParameters serviceParameter, String identifierValue,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionIdentifierLocalService.manageSubscriptionIdentifierForAddon(serviceParameter, identifierValue, servicesTransaction);
    }


    @Override
    public void resetSubscriptionIdentifier(com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransaction)
    {
        _subscriptionIdentifierLocalService.resetSubscriptionIdentifier(servicesTransaction);
    }


    /**
     * Updates the subscription identifier in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionIdentifierLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIdentifier the subscription identifier
     * @return the subscription identifier that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriptionIdentifier updateSubscriptionIdentifier(
            com.alepo.se.crm.subscriber.model.SubscriptionIdentifier subscriptionIdentifier)
    {
        return _subscriptionIdentifierLocalService.updateSubscriptionIdentifier(subscriptionIdentifier);
    }


    @Override
    public SubscriptionIdentifierLocalService getWrappedService()
    {
        return _subscriptionIdentifierLocalService;
    }


    @Override
    public void setWrappedService(SubscriptionIdentifierLocalService subscriptionIdentifierLocalService)
    {
        _subscriptionIdentifierLocalService = subscriptionIdentifierLocalService;
    }

    private SubscriptionIdentifierLocalService _subscriptionIdentifierLocalService;
}