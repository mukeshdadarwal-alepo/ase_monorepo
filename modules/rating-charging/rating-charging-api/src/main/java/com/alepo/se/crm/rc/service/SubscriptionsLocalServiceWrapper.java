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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriptionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionsLocalService
 * @generated
 */
public class SubscriptionsLocalServiceWrapper implements ServiceWrapper<SubscriptionsLocalService>, SubscriptionsLocalService
{

    public SubscriptionsLocalServiceWrapper(SubscriptionsLocalService subscriptionsLocalService)
    {
        _subscriptionsLocalService = subscriptionsLocalService;
    }


    /**
     * Adds the subscriptions to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptions the subscriptions
     * @return the subscriptions that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions addSubscriptions(com.alepo.se.crm.rc.model.Subscriptions subscriptions)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionsLocalService.addSubscriptions(subscriptions);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriptions with the primary key. Does not add the subscriptions to
     * the database.
     *
     * @param subscriptionIndex the primary key for the new subscriptions
     * @return the new subscriptions
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions createSubscriptions(long subscriptionIndex)
    {
        return _subscriptionsLocalService.createSubscriptions(subscriptionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriptions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions that was removed
     * @throws PortalException if a subscriptions with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions deleteSubscriptions(long subscriptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionsLocalService.deleteSubscriptions(subscriptionIndex);
    }


    /**
     * Deletes the subscriptions from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptions the subscriptions
     * @return the subscriptions that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions deleteSubscriptions(com.alepo.se.crm.rc.model.Subscriptions subscriptions)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionsLocalService.deleteSubscriptions(subscriptions);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriptionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriptionsLocalService.dynamicQuery();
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
        return _subscriptionsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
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
        return _subscriptionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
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
        return _subscriptionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriptionsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriptionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Fetches a subscription from the database using the provided Subscriptions object.
     * This method uses the details in the provided subscriptions object to query the
     * database and populate the object with additional details as retrieved.
     *
     * @param subscriptions The Subscriptions object to use for the database query.
     * @return The Subscriptions object populated with data from the database.
     * @throws SystemException If there is a system-level error during the database
     *             operation. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions fetchFromDatabase(com.alepo.se.crm.rc.model.Subscriptions subscriptions)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionsLocalService.fetchFromDatabase(subscriptions);
    }


    /**
     * Fetches a subscription using its unique identifier encapsulated within the provided
     * Subscriptions object. This method is used to retrieve a subscription record from
     * the system using the identifier that is already a part of the subscriptions object
     * passed to it.
     *
     * @param subscriptions The Subscriptions object containing the unique identifier.
     * @return The retrieved Subscriptions object with full details from the database.
     * @throws SystemException If there is a system-level failure.
     * @throws AlepoRollBackException If there is a failure that requires transaction
     *             rollback. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions fetchSubscriptionByIdentifier(com.alepo.se.crm.rc.model.Subscriptions subscriptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionsLocalService.fetchSubscriptionByIdentifier(subscriptions);
    }


    @Override
    public com.alepo.se.crm.rc.model.Subscriptions fetchSubscriptions(long subscriptionIndex)
    {
        return _subscriptionsLocalService.fetchSubscriptions(subscriptionIndex);
    }


    /**
     * Retrieves a subscription based on the service identifier name and value. This
     * method searches for a subscription that matches the given service identifier name
     * and value pair.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @return The matching Subscriptions object, or null if no match is
     *         found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions fetchSubscriptionUsingServiceIdentifier(String serviceIdentifierName,
            String serviceIdentifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionsLocalService.fetchSubscriptionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriptionsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriptionsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriptionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the subscriptions with the primary key.
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions
     * @throws PortalException if a subscriptions with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions getSubscriptions(long subscriptionIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriptionsLocalService.getSubscriptions(subscriptionIndex);
    }


    /**
     * Retrieves a subscription by the subscriber index. This method queries the database
     * for a subscription associated with the provided subscriber index. The subscriber
     * index is a unique identifier for the subscriber within the system.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return The Subscriptions object associated with the specified subscriber index, or
     *         null if not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions getSubscriptionsBySubscriberIndex(String subscriberIndex)
    {
        return _subscriptionsLocalService.getSubscriptionsBySubscriberIndex(subscriberIndex);
    }


    /**
     * Returns a range of all the subscriptionses.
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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriptionses
     * @param end the upper bound of the range of subscriptionses (not inclusive)
     * @return the range of subscriptionses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.Subscriptions> getSubscriptionses(int start, int end)
    {
        return _subscriptionsLocalService.getSubscriptionses(start, end);
    }


    /**
     * Returns the number of subscriptionses.
     *
     * @return the number of subscriptionses
     */
    @Override
    public int getSubscriptionsesCount()
    {
        return _subscriptionsLocalService.getSubscriptionsesCount();
    }


    /**
     * Updates the subscriptions in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriptionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriptions the subscriptions
     * @return the subscriptions that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions updateSubscriptions(com.alepo.se.crm.rc.model.Subscriptions subscriptions)
    {
        return _subscriptionsLocalService.updateSubscriptions(subscriptions);
    }


    /**
     * Updates the subscription details in the system. This method updates the record of a
     * subscription in the database. The merge parameter determines whether the update
     * should be a full replacement or a merge with existing data.
     *
     * @param subscriptions The Subscriptions object containing the updated details.
     * @param merge A boolean flag indicating if the update should be merged with the
     *            existing record.
     * @return The updated Subscriptions object.
     * @throws SystemException If there is a system-level error during the update process.
     * @throws AlepoRollBackException If the update cannot be completed and requires a
     *             transaction rollback. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.rc.model.Subscriptions updateSubscriptions(com.alepo.se.crm.rc.model.Subscriptions subscriptions, boolean merge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriptionsLocalService.updateSubscriptions(subscriptions, merge);
    }


    @Override
    public SubscriptionsLocalService getWrappedService()
    {
        return _subscriptionsLocalService;
    }


    @Override
    public void setWrappedService(SubscriptionsLocalService subscriptionsLocalService)
    {
        _subscriptionsLocalService = subscriptionsLocalService;
    }

    private SubscriptionsLocalService _subscriptionsLocalService;
}