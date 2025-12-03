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
package com.alepo.se.batchjob.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BatchImportFilesLocalService}.
 *
 * @author Jitendra Jaware
 * @see BatchImportFilesLocalService
 * @generated
 */
public class BatchImportFilesLocalServiceWrapper implements BatchImportFilesLocalService, ServiceWrapper<BatchImportFilesLocalService>
{

    public BatchImportFilesLocalServiceWrapper(BatchImportFilesLocalService batchImportFilesLocalService)
    {
        _batchImportFilesLocalService = batchImportFilesLocalService;
    }


    /**
     * Adds the batch import files to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportFilesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportFiles the batch import files
     * @return the batch import files that was added
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles addBatchImportFiles(com.alepo.se.batchjob.model.BatchImportFiles batchImportFiles)
    {
        return _batchImportFilesLocalService.addBatchImportFiles(batchImportFiles);
    }


    /**
     * Creates a new batch import files with the primary key. Does not add the batch
     * import files to the database.
     *
     * @param batchImportLogIndex the primary key for the new batch import files
     * @return the new batch import files
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles createBatchImportFiles(long batchImportLogIndex)
    {
        return _batchImportFilesLocalService.createBatchImportFiles(batchImportLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportFilesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the batch import files from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportFilesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportFiles the batch import files
     * @return the batch import files that was removed
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles deleteBatchImportFiles(com.alepo.se.batchjob.model.BatchImportFiles batchImportFiles)
    {
        return _batchImportFilesLocalService.deleteBatchImportFiles(batchImportFiles);
    }


    /**
     * Deletes the batch import files with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportFilesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files that was removed
     * @throws PortalException if a batch import files with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles deleteBatchImportFiles(long batchImportLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportFilesLocalService.deleteBatchImportFiles(batchImportLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportFilesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _batchImportFilesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _batchImportFilesLocalService.dynamicQuery();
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
        return _batchImportFilesLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.batchjob.model.impl.BatchImportFilesModelImpl</code>.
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
        return _batchImportFilesLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.batchjob.model.impl.BatchImportFilesModelImpl</code>.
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
        return _batchImportFilesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _batchImportFilesLocalService.dynamicQueryCount(dynamicQuery);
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
        return _batchImportFilesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles fetchBatchImportFiles(long batchImportLogIndex)
    {
        return _batchImportFilesLocalService.fetchBatchImportFiles(batchImportLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _batchImportFilesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the batch import files with the primary key.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files
     * @throws PortalException if a batch import files with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles getBatchImportFiles(long batchImportLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportFilesLocalService.getBatchImportFiles(batchImportLogIndex);
    }


    /**
     * Returns a range of all the batch import fileses.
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
     * <code>com.alepo.se.batchjob.model.impl.BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @return the range of batch import fileses
     */
    @Override
    public java.util.List<com.alepo.se.batchjob.model.BatchImportFiles> getBatchImportFileses(int start, int end)
    {
        return _batchImportFilesLocalService.getBatchImportFileses(start, end);
    }


    /**
     * Returns the number of batch import fileses.
     *
     * @return the number of batch import fileses
     */
    @Override
    public int getBatchImportFilesesCount()
    {
        return _batchImportFilesLocalService.getBatchImportFilesesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _batchImportFilesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _batchImportFilesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportFilesLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the batch import files in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportFilesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportFiles the batch import files
     * @return the batch import files that was updated
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportFiles updateBatchImportFiles(com.alepo.se.batchjob.model.BatchImportFiles batchImportFiles)
    {
        return _batchImportFilesLocalService.updateBatchImportFiles(batchImportFiles);
    }


    @Override
    public BatchImportFilesLocalService getWrappedService()
    {
        return _batchImportFilesLocalService;
    }


    @Override
    public void setWrappedService(BatchImportFilesLocalService batchImportFilesLocalService)
    {
        _batchImportFilesLocalService = batchImportFilesLocalService;
    }

    private BatchImportFilesLocalService _batchImportFilesLocalService;
}