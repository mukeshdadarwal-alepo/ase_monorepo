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
package com.alepo.se.notification.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link EventTypeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EventTypeLocalService
 * @generated
 */
public class EventTypeLocalServiceWrapper implements EventTypeLocalService, ServiceWrapper<EventTypeLocalService>
{

    public EventTypeLocalServiceWrapper(EventTypeLocalService eventTypeLocalService)
    {
        _eventTypeLocalService = eventTypeLocalService;
    }


    /**
     * Adds the event type to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventType the event type
     * @return the event type that was added
     */
    @Override
    public com.alepo.se.notification.model.EventType addEventType(com.alepo.se.notification.model.EventType eventType)
    {
        return _eventTypeLocalService.addEventType(eventType);
    }


    /**
     * Creates a new event type with the primary key. Does not add the event type to the
     * database.
     *
     * @param eventtypeid the primary key for the new event type
     * @return the new event type
     */
    @Override
    public com.alepo.se.notification.model.EventType createEventType(int eventtypeid)
    {
        return _eventTypeLocalService.createEventType(eventtypeid);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventTypeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the event type from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventType the event type
     * @return the event type that was removed
     */
    @Override
    public com.alepo.se.notification.model.EventType deleteEventType(com.alepo.se.notification.model.EventType eventType)
    {
        return _eventTypeLocalService.deleteEventType(eventType);
    }


    /**
     * Deletes the event type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type that was removed
     * @throws PortalException if a event type with the primary key could not be found
     */
    @Override
    public com.alepo.se.notification.model.EventType deleteEventType(int eventtypeid) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventTypeLocalService.deleteEventType(eventtypeid);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventTypeLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _eventTypeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _eventTypeLocalService.dynamicQuery();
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
        return _eventTypeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.EventTypeModelImpl</code>.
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
        return _eventTypeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.EventTypeModelImpl</code>.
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
        return _eventTypeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _eventTypeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _eventTypeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.EventType fetchEventType(int eventtypeid)
    {
        return _eventTypeLocalService.fetchEventType(eventtypeid);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _eventTypeLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the event type with the primary key.
     *
     * @param eventtypeid the primary key of the event type
     * @return the event type
     * @throws PortalException if a event type with the primary key could not be found
     */
    @Override
    public com.alepo.se.notification.model.EventType getEventType(int eventtypeid) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventTypeLocalService.getEventType(eventtypeid);
    }


    /**
     * Returns a range of all the event types.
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
     * <code>com.alepo.se.notification.model.impl.EventTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event types
     * @param end the upper bound of the range of event types (not inclusive)
     * @return the range of event types
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.EventType> getEventTypes(int start, int end)
    {
        return _eventTypeLocalService.getEventTypes(start, end);
    }


    /**
     * Returns the number of event types.
     *
     * @return the number of event types
     */
    @Override
    public int getEventTypesCount()
    {
        return _eventTypeLocalService.getEventTypesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _eventTypeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _eventTypeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventTypeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the event type in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventType the event type
     * @return the event type that was updated
     */
    @Override
    public com.alepo.se.notification.model.EventType updateEventType(com.alepo.se.notification.model.EventType eventType)
    {
        return _eventTypeLocalService.updateEventType(eventType);
    }


    @Override
    public EventTypeLocalService getWrappedService()
    {
        return _eventTypeLocalService;
    }


    @Override
    public void setWrappedService(EventTypeLocalService eventTypeLocalService)
    {
        _eventTypeLocalService = eventTypeLocalService;
    }

    private EventTypeLocalService _eventTypeLocalService;
}