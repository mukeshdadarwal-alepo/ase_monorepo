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
 * Provides a wrapper for {@link ConfOperationsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ConfOperationsLocalService
 * @generated
 */
public class ConfOperationsLocalServiceWrapper implements ConfOperationsLocalService, ServiceWrapper<ConfOperationsLocalService>
{

    public ConfOperationsLocalServiceWrapper(ConfOperationsLocalService confOperationsLocalService)
    {
        _confOperationsLocalService = confOperationsLocalService;
    }


    /**
     * Adds the conf operations to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfOperationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confOperations the conf operations
     * @return the conf operations that was added
     */
    @Override
    public com.alepo.se.config.management.model.ConfOperations addConfOperations(com.alepo.se.config.management.model.ConfOperations confOperations)
    {
        return _confOperationsLocalService.addConfOperations(confOperations);
    }


    /**
     * Creates a new conf operations with the primary key. Does not add the conf
     * operations to the database.
     *
     * @param recId the primary key for the new conf operations
     * @return the new conf operations
     */
    @Override
    public com.alepo.se.config.management.model.ConfOperations createConfOperations(long recId)
    {
        return _confOperationsLocalService.createConfOperations(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confOperationsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the conf operations from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfOperationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confOperations the conf operations
     * @return the conf operations that was removed
     */
    @Override
    public com.alepo.se.config.management.model.ConfOperations deleteConfOperations(
            com.alepo.se.config.management.model.ConfOperations confOperations)
    {
        return _confOperationsLocalService.deleteConfOperations(confOperations);
    }


    /**
     * Deletes the conf operations with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfOperationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the conf operations
     * @return the conf operations that was removed
     * @throws PortalException if a conf operations with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.ConfOperations deleteConfOperations(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confOperationsLocalService.deleteConfOperations(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confOperationsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _confOperationsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _confOperationsLocalService.dynamicQuery();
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
        return _confOperationsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.ConfOperationsModelImpl</code>.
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
        return _confOperationsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.ConfOperationsModelImpl</code>.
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
        return _confOperationsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _confOperationsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _confOperationsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.ConfOperations fetchConfOperations(long recId)
    {
        return _confOperationsLocalService.fetchConfOperations(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _confOperationsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the conf operations with the primary key.
     *
     * @param recId the primary key of the conf operations
     * @return the conf operations
     * @throws PortalException if a conf operations with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.config.management.model.ConfOperations getConfOperations(long recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confOperationsLocalService.getConfOperations(recId);
    }


    /**
     * Returns a range of all the conf operationses.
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
     * <code>com.alepo.se.config.management.model.impl.ConfOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf operationses
     * @param end the upper bound of the range of conf operationses (not inclusive)
     * @return the range of conf operationses
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.ConfOperations> getConfOperationses(int start, int end)
    {
        return _confOperationsLocalService.getConfOperationses(start, end);
    }


    /**
     * Returns the number of conf operationses.
     *
     * @return the number of conf operationses
     */
    @Override
    public int getConfOperationsesCount()
    {
        return _confOperationsLocalService.getConfOperationsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _confOperationsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _confOperationsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confOperationsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the conf operations in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfOperationsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confOperations the conf operations
     * @return the conf operations that was updated
     */
    @Override
    public com.alepo.se.config.management.model.ConfOperations updateConfOperations(
            com.alepo.se.config.management.model.ConfOperations confOperations)
    {
        return _confOperationsLocalService.updateConfOperations(confOperations);
    }


    @Override
    public ConfOperationsLocalService getWrappedService()
    {
        return _confOperationsLocalService;
    }


    @Override
    public void setWrappedService(ConfOperationsLocalService confOperationsLocalService)
    {
        _confOperationsLocalService = confOperationsLocalService;
    }

    private ConfOperationsLocalService _confOperationsLocalService;
}