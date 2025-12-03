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
package com.alepo.se.config.management.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link LogPathLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see LogPathLocalService
 * @generated
 */
public class LogPathLocalServiceWrapper implements LogPathLocalService, ServiceWrapper<LogPathLocalService>
{

    public LogPathLocalServiceWrapper(LogPathLocalService logPathLocalService)
    {
        _logPathLocalService = logPathLocalService;
    }


    /**
     * Adds the log path to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogPathLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logPath the log path
     * @return the log path that was added
     */
    @Override
    public com.alepo.se.config.management.model.LogPath addLogPath(com.alepo.se.config.management.model.LogPath logPath)
    {
        return _logPathLocalService.addLogPath(logPath);
    }


    /**
     * Creates a new log path with the primary key. Does not add the log path to the
     * database.
     *
     * @param recId the primary key for the new log path
     * @return the new log path
     */
    @Override
    public com.alepo.se.config.management.model.LogPath createLogPath(long recId)
    {
        return _logPathLocalService.createLogPath(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logPathLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the log path from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogPathLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logPath the log path
     * @return the log path that was removed
     */
    @Override
    public com.alepo.se.config.management.model.LogPath deleteLogPath(com.alepo.se.config.management.model.LogPath logPath)
    {
        return _logPathLocalService.deleteLogPath(logPath);
    }


    /**
     * Deletes the log path with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogPathLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the log path
     * @return the log path that was removed
     * @throws PortalException if a log path with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.LogPath deleteLogPath(long recId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logPathLocalService.deleteLogPath(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logPathLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _logPathLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _logPathLocalService.dynamicQuery();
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
        return _logPathLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.LogPathModelImpl</code>.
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
        return _logPathLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.LogPathModelImpl</code>.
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
        return _logPathLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _logPathLocalService.dynamicQueryCount(dynamicQuery);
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
        return _logPathLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.LogPath fetchLogPath(long recId)
    {
        return _logPathLocalService.fetchLogPath(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _logPathLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _logPathLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the log path with the primary key.
     *
     * @param recId the primary key of the log path
     * @return the log path
     * @throws PortalException if a log path with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.LogPath getLogPath(long recId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logPathLocalService.getLogPath(recId);
    }


    /**
     * Returns a range of all the log paths.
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
     * <code>com.alepo.se.config.management.model.impl.LogPathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of log paths
     * @param end the upper bound of the range of log paths (not inclusive)
     * @return the range of log paths
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.LogPath> getLogPaths(int start, int end)
    {
        return _logPathLocalService.getLogPaths(start, end);
    }


    /**
     * Returns the number of log paths.
     *
     * @return the number of log paths
     */
    @Override
    public int getLogPathsCount()
    {
        return _logPathLocalService.getLogPathsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _logPathLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logPathLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the log path in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogPathLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logPath the log path
     * @return the log path that was updated
     */
    @Override
    public com.alepo.se.config.management.model.LogPath updateLogPath(com.alepo.se.config.management.model.LogPath logPath)
    {
        return _logPathLocalService.updateLogPath(logPath);
    }


    @Override
    public LogPathLocalService getWrappedService()
    {
        return _logPathLocalService;
    }


    @Override
    public void setWrappedService(LogPathLocalService logPathLocalService)
    {
        _logPathLocalService = logPathLocalService;
    }

    private LogPathLocalService _logPathLocalService;
}