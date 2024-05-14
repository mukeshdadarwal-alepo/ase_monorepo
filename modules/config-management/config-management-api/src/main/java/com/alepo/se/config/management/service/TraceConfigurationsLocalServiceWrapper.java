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
 * Provides a wrapper for {@link TraceConfigurationsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TraceConfigurationsLocalService
 * @generated
 */
public class TraceConfigurationsLocalServiceWrapper implements ServiceWrapper<TraceConfigurationsLocalService>, TraceConfigurationsLocalService
{

    public TraceConfigurationsLocalServiceWrapper(TraceConfigurationsLocalService traceConfigurationsLocalService)
    {
        _traceConfigurationsLocalService = traceConfigurationsLocalService;
    }


    /**
     * Adds the trace configurations to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TraceConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param traceConfigurations the trace configurations
     * @return the trace configurations that was added
     */
    @Override
    public com.alepo.se.config.management.model.TraceConfigurations addTraceConfigurations(
            com.alepo.se.config.management.model.TraceConfigurations traceConfigurations)
    {
        return _traceConfigurationsLocalService.addTraceConfigurations(traceConfigurations);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _traceConfigurationsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new trace configurations with the primary key. Does not add the trace
     * configurations to the database.
     *
     * @param recId the primary key for the new trace configurations
     * @return the new trace configurations
     */
    @Override
    public com.alepo.se.config.management.model.TraceConfigurations createTraceConfigurations(long recId)
    {
        return _traceConfigurationsLocalService.createTraceConfigurations(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _traceConfigurationsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the trace configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TraceConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations that was removed
     * @throws PortalException if a trace configurations with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.TraceConfigurations deleteTraceConfigurations(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _traceConfigurationsLocalService.deleteTraceConfigurations(recId);
    }


    /**
     * Deletes the trace configurations from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TraceConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param traceConfigurations the trace configurations
     * @return the trace configurations that was removed
     */
    @Override
    public com.alepo.se.config.management.model.TraceConfigurations deleteTraceConfigurations(
            com.alepo.se.config.management.model.TraceConfigurations traceConfigurations)
    {
        return _traceConfigurationsLocalService.deleteTraceConfigurations(traceConfigurations);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _traceConfigurationsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _traceConfigurationsLocalService.dynamicQuery();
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
        return _traceConfigurationsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.TraceConfigurationsModelImpl</code>.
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
        return _traceConfigurationsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.TraceConfigurationsModelImpl</code>.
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
        return _traceConfigurationsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _traceConfigurationsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _traceConfigurationsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.TraceConfigurations fetchTraceConfigurations(long recId)
    {
        return _traceConfigurationsLocalService.fetchTraceConfigurations(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _traceConfigurationsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _traceConfigurationsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _traceConfigurationsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _traceConfigurationsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the trace configurations with the primary key.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations
     * @throws PortalException if a trace configurations with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.TraceConfigurations getTraceConfigurations(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _traceConfigurationsLocalService.getTraceConfigurations(recId);
    }


    /**
     * Returns a range of all the trace configurationses.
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
     * <code>com.alepo.se.config.management.model.impl.TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of trace configurationses
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.TraceConfigurations> getTraceConfigurationses(int start, int end)
    {
        return _traceConfigurationsLocalService.getTraceConfigurationses(start, end);
    }


    /**
     * Returns the number of trace configurationses.
     *
     * @return the number of trace configurationses
     */
    @Override
    public int getTraceConfigurationsesCount()
    {
        return _traceConfigurationsLocalService.getTraceConfigurationsesCount();
    }


    /**
     * Updates the trace configurations in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect TraceConfigurationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param traceConfigurations the trace configurations
     * @return the trace configurations that was updated
     */
    @Override
    public com.alepo.se.config.management.model.TraceConfigurations updateTraceConfigurations(
            com.alepo.se.config.management.model.TraceConfigurations traceConfigurations)
    {
        return _traceConfigurationsLocalService.updateTraceConfigurations(traceConfigurations);
    }


    @Override
    public TraceConfigurationsLocalService getWrappedService()
    {
        return _traceConfigurationsLocalService;
    }


    @Override
    public void setWrappedService(TraceConfigurationsLocalService traceConfigurationsLocalService)
    {
        _traceConfigurationsLocalService = traceConfigurationsLocalService;
    }

    private TraceConfigurationsLocalService _traceConfigurationsLocalService;
}