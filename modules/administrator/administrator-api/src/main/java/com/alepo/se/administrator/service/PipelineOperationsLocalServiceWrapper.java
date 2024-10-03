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
 * Provides a wrapper for {@link PipelineOperationsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PipelineOperationsLocalService
 * @generated
 */
public class PipelineOperationsLocalServiceWrapper implements PipelineOperationsLocalService, ServiceWrapper<PipelineOperationsLocalService>
{

    public PipelineOperationsLocalServiceWrapper(PipelineOperationsLocalService pipelineOperationsLocalService)
    {
        _pipelineOperationsLocalService = pipelineOperationsLocalService;
    }


    /**
     * Adds the pipeline operations to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineOperations the pipeline operations
     * @return the pipeline operations that was added
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations addPipelineOperations(
            com.alepo.se.administrator.model.PipelineOperations pipelineOperations)
    {
        return _pipelineOperationsLocalService.addPipelineOperations(pipelineOperations);
    }


    /**
     * Cleans the pipeline operation data.
     *
     * @param operationIndex the operation index
     * @throws SystemException the system exception
     */
    @Override
    public void cleanPipelineOperationsData(long operationIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _pipelineOperationsLocalService.cleanPipelineOperationsData(operationIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineOperationsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new pipeline operations with the primary key. Does not add the pipeline
     * operations to the database.
     *
     * @param operationIndex the primary key for the new pipeline operations
     * @return the new pipeline operations
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations createPipelineOperations(long operationIndex)
    {
        return _pipelineOperationsLocalService.createPipelineOperations(operationIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineOperationsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the pipeline operations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations that was removed
     * @throws PortalException if a pipeline operations with the primary key could not be
     *             found
     * @throws SystemException
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations deletePipelineOperations(long operationIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _pipelineOperationsLocalService.deletePipelineOperations(operationIndex);
    }


    /**
     * Deletes the pipeline operations from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineOperations the pipeline operations
     * @return the pipeline operations that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations deletePipelineOperations(
            com.alepo.se.administrator.model.PipelineOperations pipelineOperations) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _pipelineOperationsLocalService.deletePipelineOperations(pipelineOperations);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _pipelineOperationsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _pipelineOperationsLocalService.dynamicQuery();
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
        return _pipelineOperationsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl</code>.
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
        return _pipelineOperationsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl</code>.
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
        return _pipelineOperationsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _pipelineOperationsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _pipelineOperationsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.PipelineOperations fetchPipelineOperations(long operationIndex)
    {
        return _pipelineOperationsLocalService.fetchPipelineOperations(operationIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _pipelineOperationsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _pipelineOperationsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _pipelineOperationsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineOperationsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the pipeline operation.
     *
     * @param operationName the operation name
     * @return the pipeline operation
     * @throws SystemException the system exception
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations getPipelineOperation(String operationName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _pipelineOperationsLocalService.getPipelineOperation(operationName);
    }


    /**
     * Returns the pipeline operations with the primary key.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws PortalException if a pipeline operations with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations getPipelineOperations(long operationIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _pipelineOperationsLocalService.getPipelineOperations(operationIndex);
    }


    /**
     * Returns a range of all the pipeline operationses.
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
     * <code>com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @return the range of pipeline operationses
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.PipelineOperations> getPipelineOperationses(int start, int end)
    {
        return _pipelineOperationsLocalService.getPipelineOperationses(start, end);
    }


    /**
     * Returns the number of pipeline operationses.
     *
     * @return the number of pipeline operationses
     */
    @Override
    public int getPipelineOperationsesCount()
    {
        return _pipelineOperationsLocalService.getPipelineOperationsesCount();
    }


    /**
     * Saves the pipeline operation.
     *
     * @param pipelineOperations the pipeline operations
     * @param addMode the add mode
     * @param processorData the processor data
     * @return the pipeline operations
     * @throws SystemException the system exception
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations savePipelineOperations(
            com.alepo.se.administrator.model.PipelineOperations pipelineOperations, boolean addMode,
            com.liferay.portal.kernel.json.JSONObject processorData) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _pipelineOperationsLocalService.savePipelineOperations(pipelineOperations, addMode, processorData);
    }


    /**
     * Saves the pipeline operation.
     *
     * @param pipelineOperations the pipeline operations
     * @param addMode the add mode
     * @param processorData the processor data
     * @param exportMode the export mode
     * @return the pipeline operations
     * @throws SystemException the system exception
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations savePipelineOperations(
            com.alepo.se.administrator.model.PipelineOperations pipelineOperations, boolean addMode,
            com.liferay.portal.kernel.json.JSONObject processorData, boolean exportMode) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _pipelineOperationsLocalService.savePipelineOperations(pipelineOperations, addMode, processorData, exportMode);
    }


    /**
     * Updates the pipeline operations in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PipelineOperationsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param pipelineOperations the pipeline operations
     * @return the pipeline operations that was updated
     */
    @Override
    public com.alepo.se.administrator.model.PipelineOperations updatePipelineOperations(
            com.alepo.se.administrator.model.PipelineOperations pipelineOperations)
    {
        return _pipelineOperationsLocalService.updatePipelineOperations(pipelineOperations);
    }


    @Override
    public PipelineOperationsLocalService getWrappedService()
    {
        return _pipelineOperationsLocalService;
    }


    @Override
    public void setWrappedService(PipelineOperationsLocalService pipelineOperationsLocalService)
    {
        _pipelineOperationsLocalService = pipelineOperationsLocalService;
    }

    private PipelineOperationsLocalService _pipelineOperationsLocalService;
}