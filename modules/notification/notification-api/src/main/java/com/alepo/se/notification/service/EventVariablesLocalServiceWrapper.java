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
 * Provides a wrapper for {@link EventVariablesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EventVariablesLocalService
 * @generated
 */
public class EventVariablesLocalServiceWrapper implements EventVariablesLocalService, ServiceWrapper<EventVariablesLocalService>
{

    public EventVariablesLocalServiceWrapper(EventVariablesLocalService eventVariablesLocalService)
    {
        _eventVariablesLocalService = eventVariablesLocalService;
    }


    /**
     * Adds the event variables to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventVariablesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventVariables the event variables
     * @return the event variables that was added
     */
    @Override
    public com.alepo.se.notification.model.EventVariables addEventVariables(com.alepo.se.notification.model.EventVariables eventVariables)
    {
        return _eventVariablesLocalService.addEventVariables(eventVariables);
    }


    /**
     * Creates a new event variables with the primary key. Does not add the event
     * variables to the database.
     *
     * @param variableName the primary key for the new event variables
     * @return the new event variables
     */
    @Override
    public com.alepo.se.notification.model.EventVariables createEventVariables(String variableName)
    {
        return _eventVariablesLocalService.createEventVariables(variableName);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventVariablesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the event variables from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventVariablesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventVariables the event variables
     * @return the event variables that was removed
     */
    @Override
    public com.alepo.se.notification.model.EventVariables deleteEventVariables(com.alepo.se.notification.model.EventVariables eventVariables)
    {
        return _eventVariablesLocalService.deleteEventVariables(eventVariables);
    }


    /**
     * Deletes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventVariablesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param variableName the primary key of the event variables
     * @return the event variables that was removed
     * @throws PortalException if a event variables with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.EventVariables deleteEventVariables(String variableName)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventVariablesLocalService.deleteEventVariables(variableName);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventVariablesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _eventVariablesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _eventVariablesLocalService.dynamicQuery();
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
        return _eventVariablesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.EventVariablesModelImpl</code>.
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
        return _eventVariablesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.EventVariablesModelImpl</code>.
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
        return _eventVariablesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _eventVariablesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _eventVariablesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.EventVariables fetchEventVariables(String variableName)
    {
        return _eventVariablesLocalService.fetchEventVariables(variableName);
    }


    /**
     * Returns the event variables with the primary key.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables
     * @throws PortalException if a event variables with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.EventVariables getEventVariables(String variableName)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventVariablesLocalService.getEventVariables(variableName);
    }


    /**
     * Returns a range of all the event variableses.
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
     * <code>com.alepo.se.notification.model.impl.EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @return the range of event variableses
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.EventVariables> getEventVariableses(int start, int end)
    {
        return _eventVariablesLocalService.getEventVariableses(start, end);
    }


    /**
     * Returns the number of event variableses.
     *
     * @return the number of event variableses
     */
    @Override
    public int getEventVariablesesCount()
    {
        return _eventVariablesLocalService.getEventVariablesesCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _eventVariablesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _eventVariablesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the event variables in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EventVariablesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param eventVariables the event variables
     * @return the event variables that was updated
     */
    @Override
    public com.alepo.se.notification.model.EventVariables updateEventVariables(com.alepo.se.notification.model.EventVariables eventVariables)
    {
        return _eventVariablesLocalService.updateEventVariables(eventVariables);
    }


    @Override
    public EventVariablesLocalService getWrappedService()
    {
        return _eventVariablesLocalService;
    }


    @Override
    public void setWrappedService(EventVariablesLocalService eventVariablesLocalService)
    {
        _eventVariablesLocalService = eventVariablesLocalService;
    }

    private EventVariablesLocalService _eventVariablesLocalService;
}