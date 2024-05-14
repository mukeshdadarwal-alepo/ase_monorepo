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
 * Provides a wrapper for {@link ConfFilePathLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ConfFilePathLocalService
 * @generated
 */
public class ConfFilePathLocalServiceWrapper implements ConfFilePathLocalService, ServiceWrapper<ConfFilePathLocalService>
{

    public ConfFilePathLocalServiceWrapper(ConfFilePathLocalService confFilePathLocalService)
    {
        _confFilePathLocalService = confFilePathLocalService;
    }


    /**
     * Adds the conf file path to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfFilePathLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confFilePath the conf file path
     * @return the conf file path that was added
     */
    @Override
    public com.alepo.se.config.management.model.ConfFilePath addConfFilePath(com.alepo.se.config.management.model.ConfFilePath confFilePath)
    {
        return _confFilePathLocalService.addConfFilePath(confFilePath);
    }


    /**
     * Creates a new conf file path with the primary key. Does not add the conf file path
     * to the database.
     *
     * @param recId the primary key for the new conf file path
     * @return the new conf file path
     */
    @Override
    public com.alepo.se.config.management.model.ConfFilePath createConfFilePath(long recId)
    {
        return _confFilePathLocalService.createConfFilePath(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confFilePathLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the conf file path from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfFilePathLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confFilePath the conf file path
     * @return the conf file path that was removed
     */
    @Override
    public com.alepo.se.config.management.model.ConfFilePath deleteConfFilePath(com.alepo.se.config.management.model.ConfFilePath confFilePath)
    {
        return _confFilePathLocalService.deleteConfFilePath(confFilePath);
    }


    /**
     * Deletes the conf file path with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfFilePathLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path that was removed
     * @throws PortalException if a conf file path with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.ConfFilePath deleteConfFilePath(long recId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confFilePathLocalService.deleteConfFilePath(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confFilePathLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _confFilePathLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _confFilePathLocalService.dynamicQuery();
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
        return _confFilePathLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.ConfFilePathModelImpl</code>.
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
        return _confFilePathLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.ConfFilePathModelImpl</code>.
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
        return _confFilePathLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _confFilePathLocalService.dynamicQueryCount(dynamicQuery);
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
        return _confFilePathLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.ConfFilePath fetchConfFilePath(long recId)
    {
        return _confFilePathLocalService.fetchConfFilePath(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _confFilePathLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the conf file path with the primary key.
     *
     * @param recId the primary key of the conf file path
     * @return the conf file path
     * @throws PortalException if a conf file path with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.ConfFilePath getConfFilePath(long recId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confFilePathLocalService.getConfFilePath(recId);
    }


    /**
     * Returns a range of all the conf file paths.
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
     * <code>com.alepo.se.config.management.model.impl.ConfFilePathModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf file paths
     * @param end the upper bound of the range of conf file paths (not inclusive)
     * @return the range of conf file paths
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.ConfFilePath> getConfFilePaths(int start, int end)
    {
        return _confFilePathLocalService.getConfFilePaths(start, end);
    }


    /**
     * Returns the number of conf file paths.
     *
     * @return the number of conf file paths
     */
    @Override
    public int getConfFilePathsCount()
    {
        return _confFilePathLocalService.getConfFilePathsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _confFilePathLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _confFilePathLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confFilePathLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the conf file path in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfFilePathLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confFilePath the conf file path
     * @return the conf file path that was updated
     */
    @Override
    public com.alepo.se.config.management.model.ConfFilePath updateConfFilePath(com.alepo.se.config.management.model.ConfFilePath confFilePath)
    {
        return _confFilePathLocalService.updateConfFilePath(confFilePath);
    }


    @Override
    public ConfFilePathLocalService getWrappedService()
    {
        return _confFilePathLocalService;
    }


    @Override
    public void setWrappedService(ConfFilePathLocalService confFilePathLocalService)
    {
        _confFilePathLocalService = confFilePathLocalService;
    }

    private ConfFilePathLocalService _confFilePathLocalService;
}