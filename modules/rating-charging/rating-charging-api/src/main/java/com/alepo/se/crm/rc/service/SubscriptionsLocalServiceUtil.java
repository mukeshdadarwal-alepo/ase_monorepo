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

import com.alepo.se.crm.rc.model.Subscriptions;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for Subscriptions. This utility wraps
 * <code>com.alepo.se.crm.rc.service.impl.SubscriptionsLocalServiceImpl</code> and is an
 * access point for service operations in application layer code running on the local
 * server. Methods of this service will not have security checks based on the propagated
 * JAAS credentials because this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriptionsLocalService
 * @generated
 */
public class SubscriptionsLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.rc.service.impl.SubscriptionsLocalServiceImpl</code> and
     * rerun ServiceBuilder to regenerate this class.
     */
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
    public static Subscriptions addSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        return getService().addSubscriptions(subscriptions);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriptions with the primary key. Does not add the subscriptions to
     * the database.
     *
     * @param subscriptionIndex the primary key for the new subscriptions
     * @return the new subscriptions
     */
    public static Subscriptions createSubscriptions(long subscriptionIndex)
    {
        return getService().createSubscriptions(subscriptionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static Subscriptions deleteSubscriptions(long subscriptionIndex) throws PortalException
    {
        return getService().deleteSubscriptions(subscriptionIndex);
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
    public static Subscriptions deleteSubscriptions(Subscriptions subscriptions) throws SystemException
    {
        return getService().deleteSubscriptions(subscriptions);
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
     * <code>com.alepo.se.crm.rc.model.impl.SubscriptionsModelImpl</code>.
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
     * Fetches a subscription from the database using the provided Subscriptions object.
     * This method uses the details in the provided subscriptions object to query the
     * database and populate the object with additional details as retrieved.
     *
     * @param subscriptions The Subscriptions object to use for the database query.
     * @return The Subscriptions object populated with data from the database.
     * @throws SystemException If there is a system-level error during the database
     *             operation. @AIGeneratedComment.
     */
    public static Subscriptions fetchFromDatabase(Subscriptions subscriptions) throws SystemException
    {
        return getService().fetchFromDatabase(subscriptions);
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
    public static Subscriptions fetchSubscriptionByIdentifier(Subscriptions subscriptions)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().fetchSubscriptionByIdentifier(subscriptions);
    }


    public static Subscriptions fetchSubscriptions(long subscriptionIndex)
    {
        return getService().fetchSubscriptions(subscriptionIndex);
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
    public static Subscriptions fetchSubscriptionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().fetchSubscriptionUsingServiceIdentifier(serviceIdentifierName, serviceIdentifierValue);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
     * Returns the subscriptions with the primary key.
     *
     * @param subscriptionIndex the primary key of the subscriptions
     * @return the subscriptions
     * @throws PortalException if a subscriptions with the primary key could not be found
     */
    public static Subscriptions getSubscriptions(long subscriptionIndex) throws PortalException
    {
        return getService().getSubscriptions(subscriptionIndex);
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
    public static Subscriptions getSubscriptionsBySubscriberIndex(String subscriberIndex)
    {
        return getService().getSubscriptionsBySubscriberIndex(subscriberIndex);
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
    public static List<Subscriptions> getSubscriptionses(int start, int end)
    {
        return getService().getSubscriptionses(start, end);
    }


    /**
     * Returns the number of subscriptionses.
     *
     * @return the number of subscriptionses
     */
    public static int getSubscriptionsesCount()
    {
        return getService().getSubscriptionsesCount();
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
    public static Subscriptions updateSubscriptions(Subscriptions subscriptions)
    {
        return getService().updateSubscriptions(subscriptions);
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
    public static Subscriptions updateSubscriptions(Subscriptions subscriptions, boolean merge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().updateSubscriptions(subscriptions, merge);
    }


    public static SubscriptionsLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriptionsLocalService _service;
}