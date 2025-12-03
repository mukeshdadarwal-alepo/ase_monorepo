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
 * Provides a wrapper for {@link PipelineProcessorsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PipelineProcessorsLocalService
 * @generated
 */
public class PipelineProcessorsLocalServiceWrapper implements PipelineProcessorsLocalService, ServiceWrapper<PipelineProcessorsLocalService>
{

    public PipelineProcessorsLocalServiceWrapper(PipelineProcessorsLocalService pipelineProcessorsLocalService)
    {
        _pipelineProcessorsLocalService = pipelineProcessorsLocalService;
    }


    /**
     * Adds the pipeline processors to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineProcessorsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineProcessors the pipeline processors
     * @return the pipeline processors that was added
     */
    @Override
    public com.alepo.se.administrator.model.PipelineProcessors addPipelineProcessors(
            com.alepo.se.administrator.model.PipelineProcessors pipelineProcessors)
    {
        return _pipelineProcessorsLocalService.addPipelineProcessors(pipelineProcessors);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineProcessorsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new pipeline processors with the primary key. Does not add the pipeline
     * processors to the database.
     *
     * @param processorIndex the primary key for the new pipeline processors
     * @return the new pipeline processors
     */
    @Override
    public com.alepo.se.administrator.model.PipelineProcessors createPipelineProcessors(long processorIndex)
    {
        return _pipelineProcessorsLocalService.createPipelineProcessors(processorIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineProcessorsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the pipeline processors with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineProcessorsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors that was removed
     * @throws PortalException if a pipeline processors with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.PipelineProcessors deletePipelineProcessors(long processorIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineProcessorsLocalService.deletePipelineProcessors(processorIndex);
    }


    /**
     * Deletes the pipeline processors from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineProcessorsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineProcessors the pipeline processors
     * @return the pipeline processors that was removed
     */
    @Override
    public com.alepo.se.administrator.model.PipelineProcessors deletePipelineProcessors(
            com.alepo.se.administrator.model.PipelineProcessors pipelineProcessors)
    {
        return _pipelineProcessorsLocalService.deletePipelineProcessors(pipelineProcessors);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _pipelineProcessorsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _pipelineProcessorsLocalService.dynamicQuery();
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
        return _pipelineProcessorsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineProcessorsModelImpl</code>.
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
        return _pipelineProcessorsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineProcessorsModelImpl</code>.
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
        return _pipelineProcessorsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _pipelineProcessorsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _pipelineProcessorsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.PipelineProcessors fetchPipelineProcessors(long processorIndex)
    {
        return _pipelineProcessorsLocalService.fetchPipelineProcessors(processorIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _pipelineProcessorsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _pipelineProcessorsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _pipelineProcessorsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineProcessorsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the pipeline processors with the primary key.
     *
     * @param processorIndex the primary key of the pipeline processors
     * @return the pipeline processors
     * @throws PortalException if a pipeline processors with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.PipelineProcessors getPipelineProcessors(long processorIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineProcessorsLocalService.getPipelineProcessors(processorIndex);
    }


    /**
     * Returns a range of all the pipeline processorses.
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
     * <code>com.alepo.se.administrator.model.impl.PipelineProcessorsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline processorses
     * @param end the upper bound of the range of pipeline processorses (not inclusive)
     * @return the range of pipeline processorses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.PipelineProcessors> getPipelineProcessorses(int start, int end)
    {
        return _pipelineProcessorsLocalService.getPipelineProcessorses(start, end);
    }


    /**
     * Returns the number of pipeline processorses.
     *
     * @return the number of pipeline processorses
     */
    @Override
    public int getPipelineProcessorsesCount()
    {
        return _pipelineProcessorsLocalService.getPipelineProcessorsesCount();
    }


    /**
     * Updates the pipeline processors in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineProcessorsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineProcessors the pipeline processors
     * @return the pipeline processors that was updated
     */
    @Override
    public com.alepo.se.administrator.model.PipelineProcessors updatePipelineProcessors(
            com.alepo.se.administrator.model.PipelineProcessors pipelineProcessors)
    {
        return _pipelineProcessorsLocalService.updatePipelineProcessors(pipelineProcessors);
    }


    @Override
    public PipelineProcessorsLocalService getWrappedService()
    {
        return _pipelineProcessorsLocalService;
    }


    @Override
    public void setWrappedService(PipelineProcessorsLocalService pipelineProcessorsLocalService)
    {
        _pipelineProcessorsLocalService = pipelineProcessorsLocalService;
    }

    private PipelineProcessorsLocalService _pipelineProcessorsLocalService;
}