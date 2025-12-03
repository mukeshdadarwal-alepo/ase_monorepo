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
 * Provides a wrapper for {@link BatchImportedRecordsLocalService}.
 *
 * @author Jitendra Jaware
 * @see BatchImportedRecordsLocalService
 * @generated
 */
public class BatchImportedRecordsLocalServiceWrapper implements BatchImportedRecordsLocalService, ServiceWrapper<BatchImportedRecordsLocalService>
{

    public BatchImportedRecordsLocalServiceWrapper(BatchImportedRecordsLocalService batchImportedRecordsLocalService)
    {
        _batchImportedRecordsLocalService = batchImportedRecordsLocalService;
    }


    /**
     * Adds the batch imported records to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportedRecordsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportedRecords the batch imported records
     * @return the batch imported records that was added
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords addBatchImportedRecords(
            com.alepo.se.batchjob.model.BatchImportedRecords batchImportedRecords)
    {
        return _batchImportedRecordsLocalService.addBatchImportedRecords(batchImportedRecords);
    }


    /**
     * Creates a new batch imported records with the primary key. Does not add the batch
     * imported records to the database.
     *
     * @param recordIndex the primary key for the new batch imported records
     * @return the new batch imported records
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords createBatchImportedRecords(long recordIndex)
    {
        return _batchImportedRecordsLocalService.createBatchImportedRecords(recordIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportedRecordsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the batch imported records from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportedRecordsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportedRecords the batch imported records
     * @return the batch imported records that was removed
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords deleteBatchImportedRecords(
            com.alepo.se.batchjob.model.BatchImportedRecords batchImportedRecords)
    {
        return _batchImportedRecordsLocalService.deleteBatchImportedRecords(batchImportedRecords);
    }


    /**
     * Deletes the batch imported records with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportedRecordsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records that was removed
     * @throws PortalException if a batch imported records with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords deleteBatchImportedRecords(long recordIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportedRecordsLocalService.deleteBatchImportedRecords(recordIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportedRecordsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _batchImportedRecordsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _batchImportedRecordsLocalService.dynamicQuery();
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
        return _batchImportedRecordsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.batchjob.model.impl.BatchImportedRecordsModelImpl</code>.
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
        return _batchImportedRecordsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.batchjob.model.impl.BatchImportedRecordsModelImpl</code>.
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
        return _batchImportedRecordsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _batchImportedRecordsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _batchImportedRecordsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords fetchBatchImportedRecords(long recordIndex)
    {
        return _batchImportedRecordsLocalService.fetchBatchImportedRecords(recordIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _batchImportedRecordsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the batch imported records with the primary key.
     *
     * @param recordIndex the primary key of the batch imported records
     * @return the batch imported records
     * @throws PortalException if a batch imported records with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords getBatchImportedRecords(long recordIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportedRecordsLocalService.getBatchImportedRecords(recordIndex);
    }


    /**
     * Returns a range of all the batch imported recordses.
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
     * <code>com.alepo.se.batchjob.model.impl.BatchImportedRecordsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch imported recordses
     * @param end the upper bound of the range of batch imported recordses (not inclusive)
     * @return the range of batch imported recordses
     */
    @Override
    public java.util.List<com.alepo.se.batchjob.model.BatchImportedRecords> getBatchImportedRecordses(int start, int end)
    {
        return _batchImportedRecordsLocalService.getBatchImportedRecordses(start, end);
    }


    /**
     * Returns the number of batch imported recordses.
     *
     * @return the number of batch imported recordses
     */
    @Override
    public int getBatchImportedRecordsesCount()
    {
        return _batchImportedRecordsLocalService.getBatchImportedRecordsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _batchImportedRecordsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _batchImportedRecordsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _batchImportedRecordsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the batch imported records in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BatchImportedRecordsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param batchImportedRecords the batch imported records
     * @return the batch imported records that was updated
     */
    @Override
    public com.alepo.se.batchjob.model.BatchImportedRecords updateBatchImportedRecords(
            com.alepo.se.batchjob.model.BatchImportedRecords batchImportedRecords)
    {
        return _batchImportedRecordsLocalService.updateBatchImportedRecords(batchImportedRecords);
    }


    @Override
    public BatchImportedRecordsLocalService getWrappedService()
    {
        return _batchImportedRecordsLocalService;
    }


    @Override
    public void setWrappedService(BatchImportedRecordsLocalService batchImportedRecordsLocalService)
    {
        _batchImportedRecordsLocalService = batchImportedRecordsLocalService;
    }

    private BatchImportedRecordsLocalService _batchImportedRecordsLocalService;
}