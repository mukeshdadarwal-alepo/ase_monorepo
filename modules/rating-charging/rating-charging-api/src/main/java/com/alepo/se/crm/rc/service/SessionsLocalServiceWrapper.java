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
 * Provides a wrapper for {@link SessionsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SessionsLocalService
 * @generated
 */
public class SessionsLocalServiceWrapper implements ServiceWrapper<SessionsLocalService>, SessionsLocalService
{

    public SessionsLocalServiceWrapper(SessionsLocalService sessionsLocalService)
    {
        _sessionsLocalService = sessionsLocalService;
    }


    /**
     * Adds the sessions to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SessionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sessions the sessions
     * @return the sessions that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.Sessions addSessions(com.alepo.se.crm.rc.model.Sessions sessions)
    {
        return _sessionsLocalService.addSessions(sessions);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sessionsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new sessions with the primary key. Does not add the sessions to the
     * database.
     *
     * @param sessionId the primary key for the new sessions
     * @return the new sessions
     */
    @Override
    public com.alepo.se.crm.rc.model.Sessions createSessions(String sessionId)
    {
        return _sessionsLocalService.createSessions(sessionId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sessionsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the sessions from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SessionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sessions the sessions
     * @return the sessions that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.Sessions deleteSessions(com.alepo.se.crm.rc.model.Sessions sessions)
    {
        return _sessionsLocalService.deleteSessions(sessions);
    }


    /**
     * Deletes the sessions with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SessionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions that was removed
     * @throws PortalException if a sessions with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.Sessions deleteSessions(String sessionId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sessionsLocalService.deleteSessions(sessionId);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _sessionsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _sessionsLocalService.dynamicQuery();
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
        return _sessionsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.SessionsModelImpl</code>.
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
        return _sessionsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.SessionsModelImpl</code>.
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
        return _sessionsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _sessionsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _sessionsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.Sessions fetchSessions(String sessionId)
    {
        return _sessionsLocalService.fetchSessions(sessionId);
    }


    /**
     * Retrieves the count of active online sessions.
     *
     * This method queries the session management system to determine the number of
     * sessions that are currently active and considered online.
     *
     * @return The number of online sessions. @AIGeneratedComment.
     */
    @Override
    public long getOnlineSessions()
    {
        return _sessionsLocalService.getOnlineSessions();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _sessionsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sessionsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the sessions with the primary key.
     *
     * @param sessionId the primary key of the sessions
     * @return the sessions
     * @throws PortalException if a sessions with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.rc.model.Sessions getSessions(String sessionId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _sessionsLocalService.getSessions(sessionId);
    }


    /**
     * Returns a range of all the sessionses.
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
     * <code>com.alepo.se.crm.rc.model.impl.SessionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of sessionses
     * @param end the upper bound of the range of sessionses (not inclusive)
     * @return the range of sessionses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.Sessions> getSessionses(int start, int end)
    {
        return _sessionsLocalService.getSessionses(start, end);
    }


    /**
     * Returns the number of sessionses.
     *
     * @return the number of sessionses
     */
    @Override
    public int getSessionsesCount()
    {
        return _sessionsLocalService.getSessionsesCount();
    }


    /**
     * Updates the sessions in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SessionsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param sessions the sessions
     * @return the sessions that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.Sessions updateSessions(com.alepo.se.crm.rc.model.Sessions sessions)
    {
        return _sessionsLocalService.updateSessions(sessions);
    }


    @Override
    public SessionsLocalService getWrappedService()
    {
        return _sessionsLocalService;
    }


    @Override
    public void setWrappedService(SessionsLocalService sessionsLocalService)
    {
        _sessionsLocalService = sessionsLocalService;
    }

    private SessionsLocalService _sessionsLocalService;
}