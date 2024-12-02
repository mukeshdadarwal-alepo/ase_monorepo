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
 * Provides a wrapper for {@link SubscriberHierarchyLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberHierarchyLocalService
 * @generated
 */
public class SubscriberHierarchyLocalServiceWrapper implements ServiceWrapper<SubscriberHierarchyLocalService>, SubscriberHierarchyLocalService
{

    public SubscriberHierarchyLocalServiceWrapper(SubscriberHierarchyLocalService subscriberHierarchyLocalService)
    {
        _subscriberHierarchyLocalService = subscriberHierarchyLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy addSubscriberHierarchy(
            com.alepo.se.crm.subscriber.model.SubscriberHierarchy subscriberHierarchy)
    {
        return _subscriberHierarchyLocalService.addSubscriberHierarchy(subscriberHierarchy);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberHierarchyLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber hierarchy with the primary key. Does not add the
     * subscriber hierarchy to the database.
     *
     * @param subscriberIndex the primary key for the new subscriber hierarchy
     * @return the new subscriber hierarchy
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy createSubscriberHierarchy(long subscriberIndex)
    {
        return _subscriberHierarchyLocalService.createSubscriberHierarchy(subscriberIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberHierarchyLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy deleteSubscriberHierarchy(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberHierarchyLocalService.deleteSubscriberHierarchy(subscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy deleteSubscriberHierarchy(
            com.alepo.se.crm.subscriber.model.SubscriberHierarchy subscriberHierarchy)
    {
        return _subscriberHierarchyLocalService.deleteSubscriberHierarchy(subscriberHierarchy);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberHierarchyLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberHierarchyLocalService.dynamicQuery();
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
        return _subscriberHierarchyLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _subscriberHierarchyLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _subscriberHierarchyLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberHierarchyLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberHierarchyLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy fetchSubscriberHierarchy(long subscriberIndex)
    {
        return _subscriberHierarchyLocalService.fetchSubscriberHierarchy(subscriberIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _subscriberHierarchyLocalService.findByParentSubscriberIndex(parentSubscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy findBySubscriberId(String subscriberId)
    {
        return _subscriberHierarchyLocalService.findBySubscriberId(subscriberId);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy findBySubscriberIndex(long SubscriberIndex)
    {
        return _subscriberHierarchyLocalService.findBySubscriberIndex(SubscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberHierarchyLocalService.getActionableDynamicQuery();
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
    @Override
    public java.util.Map<Integer, com.alepo.se.crm.subscriber.model.SubscriberHierarchy> getHierarchyForSubscriber(Long subscriberIndex)
    {
        return _subscriberHierarchyLocalService.getHierarchyForSubscriber(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberHierarchyLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberHierarchyLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberHierarchyLocalService.getPersistedModel(primaryKeyObj);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberHierarchy> getSubscriberHierarchies(int start, int end)
    {
        return _subscriberHierarchyLocalService.getSubscriberHierarchies(start, end);
    }


    /**
     * Returns the number of subscriber hierarchies.
     *
     * @return the number of subscriber hierarchies
     */
    @Override
    public int getSubscriberHierarchiesCount()
    {
        return _subscriberHierarchyLocalService.getSubscriberHierarchiesCount();
    }


    /**
     * Returns the subscriber hierarchy with the primary key.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws PortalException if a subscriber hierarchy with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy getSubscriberHierarchy(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberHierarchyLocalService.getSubscriberHierarchy(subscriberIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberHierarchy updateSubscriberHierarchy(
            com.alepo.se.crm.subscriber.model.SubscriberHierarchy subscriberHierarchy)
    {
        return _subscriberHierarchyLocalService.updateSubscriberHierarchy(subscriberHierarchy);
    }


    @Override
    public SubscriberHierarchyLocalService getWrappedService()
    {
        return _subscriberHierarchyLocalService;
    }


    @Override
    public void setWrappedService(SubscriberHierarchyLocalService subscriberHierarchyLocalService)
    {
        _subscriberHierarchyLocalService = subscriberHierarchyLocalService;
    }

    private SubscriberHierarchyLocalService _subscriberHierarchyLocalService;
}