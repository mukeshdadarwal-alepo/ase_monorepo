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

import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;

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
 * Provides the local service utility for SubscriberHierarchy. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberHierarchyLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchyLocalService
 * @generated
 */
public class SubscriberHierarchyLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.SubscriberHierarchyLocalServiceImpl<
     * /code> and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds the subscriber hierarchy to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberHierarchy the subscriber hierarchy
     * @return the subscriber hierarchy that was added
     */
    public static SubscriberHierarchy addSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy)
    {
        return getService().addSubscriberHierarchy(subscriberHierarchy);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber hierarchy with the primary key. Does not add the
     * subscriber hierarchy to the database.
     *
     * @param subscriberIndex the primary key for the new subscriber hierarchy
     * @return the new subscriber hierarchy
     */
    public static SubscriberHierarchy createSubscriberHierarchy(long subscriberIndex)
    {
        return getService().createSubscriberHierarchy(subscriberIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     * @throws PortalException if a subscriber hierarchy with the primary key could not be
     *             found
     */
    public static SubscriberHierarchy deleteSubscriberHierarchy(long subscriberIndex) throws PortalException
    {
        return getService().deleteSubscriberHierarchy(subscriberIndex);
    }


    /**
     * Deletes the subscriber hierarchy from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberHierarchy the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     */
    public static SubscriberHierarchy deleteSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy)
    {
        return getService().deleteSubscriberHierarchy(subscriberHierarchy);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl</code>.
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


    public static SubscriberHierarchy fetchSubscriberHierarchy(long subscriberIndex)
    {
        return getService().fetchSubscriberHierarchy(subscriberIndex);
    }


    /**
     * Finds and returns a list of SubscriberHierarchy objects that have the specified
     * subscriber index as their parent. This method is typically used to retrieve all
     * direct children in the hierarchy.
     *
     * @param parentSubscriberIndex The subscriber index of the parent for which child
     *            hierarchies are to be found.
     * @return A list of SubscriberHierarchy objects that are children of the specified
     *         parent subscriber.
     * @throws SystemException If there is a system-level error during the
     *             operation. @AIGeneratedComment.
     */
    public static List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex) throws SystemException
    {
        return getService().findByParentSubscriberIndex(parentSubscriberIndex);
    }


    /**
     * Finds and returns the SubscriberHierarchy object associated with the given
     * subscriber ID. This method provides a way to retrieve hierarchy data based on a
     * subscriber's unique identifier.
     *
     * @param subscriberId The unique identifier of the subscriber.
     * @return The SubscriberHierarchy object corresponding to the given subscriber ID, or
     *         null if not found. @AIGeneratedComment.
     */
    public static SubscriberHierarchy findBySubscriberId(String subscriberId)
    {
        return getService().findBySubscriberId(subscriberId);
    }


    /**
     * Retrieves the SubscriberHierarchy object associated with the specified subscriber
     * index. This method is used to fetch the hierarchy information of a single
     * subscriber based on their index.
     *
     * @param SubscriberIndex The index of the subscriber whose hierarchy information is
     *            being requested.
     * @return The SubscriberHierarchy object for the given subscriber index, or null if
     *         it does not exist. @AIGeneratedComment.
     */
    public static SubscriberHierarchy findBySubscriberIndex(long SubscriberIndex)
    {
        return getService().findBySubscriberIndex(SubscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a map of subscriber hierarchy levels and their corresponding
     * SubscriberHierarchy objects for a given subscriber. The map's keys represent the
     * hierarchy levels, and the values are the SubscriberHierarchy objects at each level.
     *
     * @param subscriberIndex The unique index of the subscriber for whom the hierarchy is
     *            to be retrieved.
     * @return A Map where the keys are integers representing hierarchy levels and the
     *         values are SubscriberHierarchy objects. @AIGeneratedComment.
     */
    public static Map<Integer, SubscriberHierarchy> getHierarchyForSubscriber(Long subscriberIndex)
    {
        return getService().getHierarchyForSubscriber(subscriberIndex);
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
     * Returns a range of all the subscriber hierarchies.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of subscriber hierarchies
     */
    public static List<SubscriberHierarchy> getSubscriberHierarchies(int start, int end)
    {
        return getService().getSubscriberHierarchies(start, end);
    }


    /**
     * Returns the number of subscriber hierarchies.
     *
     * @return the number of subscriber hierarchies
     */
    public static int getSubscriberHierarchiesCount()
    {
        return getService().getSubscriberHierarchiesCount();
    }


    /**
     * Returns the subscriber hierarchy with the primary key.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws PortalException if a subscriber hierarchy with the primary key could not be
     *             found
     */
    public static SubscriberHierarchy getSubscriberHierarchy(long subscriberIndex) throws PortalException
    {
        return getService().getSubscriberHierarchy(subscriberIndex);
    }


    /**
     * Updates the subscriber hierarchy in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberHierarchyLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberHierarchy the subscriber hierarchy
     * @return the subscriber hierarchy that was updated
     */
    public static SubscriberHierarchy updateSubscriberHierarchy(SubscriberHierarchy subscriberHierarchy)
    {
        return getService().updateSubscriberHierarchy(subscriberHierarchy);
    }


    public static SubscriberHierarchyLocalService getService()
    {
        return _service;
    }

    private static volatile SubscriberHierarchyLocalService _service;
}