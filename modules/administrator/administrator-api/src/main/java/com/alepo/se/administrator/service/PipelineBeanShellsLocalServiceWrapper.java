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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PipelineBeanShellsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PipelineBeanShellsLocalService
 * @generated
 */
public class PipelineBeanShellsLocalServiceWrapper implements PipelineBeanShellsLocalService, ServiceWrapper<PipelineBeanShellsLocalService>
{

    public PipelineBeanShellsLocalServiceWrapper(PipelineBeanShellsLocalService pipelineBeanShellsLocalService)
    {
        _pipelineBeanShellsLocalService = pipelineBeanShellsLocalService;
    }


    /**
     * Adds the pipeline bean shells to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineBeanShellsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineBeanShells the pipeline bean shells
     * @return the pipeline bean shells that was added
     */
    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells addPipelineBeanShells(
            com.alepo.se.administrator.model.PipelineBeanShells pipelineBeanShells)
    {
        return _pipelineBeanShellsLocalService.addPipelineBeanShells(pipelineBeanShells);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineBeanShellsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new pipeline bean shells with the primary key. Does not add the pipeline
     * bean shells to the database.
     *
     * @param processorIndex the primary key for the new pipeline bean shells
     * @return the new pipeline bean shells
     */
    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells createPipelineBeanShells(long processorIndex)
    {
        return _pipelineBeanShellsLocalService.createPipelineBeanShells(processorIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineBeanShellsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the pipeline bean shells with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineBeanShellsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells that was removed
     * @throws PortalException if a pipeline bean shells with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells deletePipelineBeanShells(long processorIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineBeanShellsLocalService.deletePipelineBeanShells(processorIndex);
    }


    /**
     * Deletes the pipeline bean shells from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineBeanShellsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineBeanShells the pipeline bean shells
     * @return the pipeline bean shells that was removed
     */
    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells deletePipelineBeanShells(
            com.alepo.se.administrator.model.PipelineBeanShells pipelineBeanShells)
    {
        return _pipelineBeanShellsLocalService.deletePipelineBeanShells(pipelineBeanShells);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _pipelineBeanShellsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _pipelineBeanShellsLocalService.dynamicQuery();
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
        return _pipelineBeanShellsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineBeanShellsModelImpl</code>.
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
        return _pipelineBeanShellsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineBeanShellsModelImpl</code>.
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
        return _pipelineBeanShellsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _pipelineBeanShellsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _pipelineBeanShellsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells fetchPipelineBeanShells(long processorIndex)
    {
        return _pipelineBeanShellsLocalService.fetchPipelineBeanShells(processorIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _pipelineBeanShellsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _pipelineBeanShellsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _pipelineBeanShellsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineBeanShellsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the pipeline bean shells with the primary key.
     *
     * @param processorIndex the primary key of the pipeline bean shells
     * @return the pipeline bean shells
     * @throws PortalException if a pipeline bean shells with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells getPipelineBeanShells(long processorIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineBeanShellsLocalService.getPipelineBeanShells(processorIndex);
    }


    /**
     * Returns a range of all the pipeline bean shellses.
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
     * <code>com.alepo.se.administrator.model.impl.PipelineBeanShellsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline bean shellses
     * @param end the upper bound of the range of pipeline bean shellses (not inclusive)
     * @return the range of pipeline bean shellses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.PipelineBeanShells> getPipelineBeanShellses(int start, int end)
    {
        return _pipelineBeanShellsLocalService.getPipelineBeanShellses(start, end);
    }


    /**
     * Returns the number of pipeline bean shellses.
     *
     * @return the number of pipeline bean shellses
     */
    @Override
    public int getPipelineBeanShellsesCount()
    {
        return _pipelineBeanShellsLocalService.getPipelineBeanShellsesCount();
    }


    /**
     * Updates the pipeline bean shells in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineBeanShellsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineBeanShells the pipeline bean shells
     * @return the pipeline bean shells that was updated
     */
    @Override
    public com.alepo.se.administrator.model.PipelineBeanShells updatePipelineBeanShells(
            com.alepo.se.administrator.model.PipelineBeanShells pipelineBeanShells)
    {
        return _pipelineBeanShellsLocalService.updatePipelineBeanShells(pipelineBeanShells);
    }


    @Override
    public PipelineBeanShellsLocalService getWrappedService()
    {
        return _pipelineBeanShellsLocalService;
    }


    @Override
    public void setWrappedService(PipelineBeanShellsLocalService pipelineBeanShellsLocalService)
    {
        _pipelineBeanShellsLocalService = pipelineBeanShellsLocalService;
    }

    private PipelineBeanShellsLocalService _pipelineBeanShellsLocalService;
}