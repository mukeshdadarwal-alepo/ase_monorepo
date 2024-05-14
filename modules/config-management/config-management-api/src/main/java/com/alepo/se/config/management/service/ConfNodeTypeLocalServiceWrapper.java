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
 * Provides a wrapper for {@link ConfNodeTypeLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ConfNodeTypeLocalService
 * @generated
 */
public class ConfNodeTypeLocalServiceWrapper implements ConfNodeTypeLocalService, ServiceWrapper<ConfNodeTypeLocalService>
{

    public ConfNodeTypeLocalServiceWrapper(ConfNodeTypeLocalService confNodeTypeLocalService)
    {
        _confNodeTypeLocalService = confNodeTypeLocalService;
    }


    /**
     * Adds the conf node type to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfNodeTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confNodeType the conf node type
     * @return the conf node type that was added
     */
    @Override
    public com.alepo.se.config.management.model.ConfNodeType addConfNodeType(com.alepo.se.config.management.model.ConfNodeType confNodeType)
    {
        return _confNodeTypeLocalService.addConfNodeType(confNodeType);
    }


    /**
     * Creates a new conf node type with the primary key. Does not add the conf node type
     * to the database.
     *
     * @param recId the primary key for the new conf node type
     * @return the new conf node type
     */
    @Override
    public com.alepo.se.config.management.model.ConfNodeType createConfNodeType(long recId)
    {
        return _confNodeTypeLocalService.createConfNodeType(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confNodeTypeLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the conf node type from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfNodeTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confNodeType the conf node type
     * @return the conf node type that was removed
     */
    @Override
    public com.alepo.se.config.management.model.ConfNodeType deleteConfNodeType(com.alepo.se.config.management.model.ConfNodeType confNodeType)
    {
        return _confNodeTypeLocalService.deleteConfNodeType(confNodeType);
    }


    /**
     * Deletes the conf node type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfNodeTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type that was removed
     * @throws PortalException if a conf node type with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.ConfNodeType deleteConfNodeType(long recId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confNodeTypeLocalService.deleteConfNodeType(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confNodeTypeLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _confNodeTypeLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _confNodeTypeLocalService.dynamicQuery();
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
        return _confNodeTypeLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.config.management.model.impl.ConfNodeTypeModelImpl</code>.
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
        return _confNodeTypeLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.config.management.model.impl.ConfNodeTypeModelImpl</code>.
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
        return _confNodeTypeLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _confNodeTypeLocalService.dynamicQueryCount(dynamicQuery);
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
        return _confNodeTypeLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.config.management.model.ConfNodeType fetchConfNodeType(long recId)
    {
        return _confNodeTypeLocalService.fetchConfNodeType(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _confNodeTypeLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the conf node type with the primary key.
     *
     * @param recId the primary key of the conf node type
     * @return the conf node type
     * @throws PortalException if a conf node type with the primary key could not be found
     */
    @Override
    public com.alepo.se.config.management.model.ConfNodeType getConfNodeType(long recId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confNodeTypeLocalService.getConfNodeType(recId);
    }


    /**
     * Returns a range of all the conf node types.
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
     * <code>com.alepo.se.config.management.model.impl.ConfNodeTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf node types
     * @param end the upper bound of the range of conf node types (not inclusive)
     * @return the range of conf node types
     */
    @Override
    public java.util.List<com.alepo.se.config.management.model.ConfNodeType> getConfNodeTypes(int start, int end)
    {
        return _confNodeTypeLocalService.getConfNodeTypes(start, end);
    }


    /**
     * Returns the number of conf node types.
     *
     * @return the number of conf node types
     */
    @Override
    public int getConfNodeTypesCount()
    {
        return _confNodeTypeLocalService.getConfNodeTypesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _confNodeTypeLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _confNodeTypeLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _confNodeTypeLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the conf node type in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ConfNodeTypeLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param confNodeType the conf node type
     * @return the conf node type that was updated
     */
    @Override
    public com.alepo.se.config.management.model.ConfNodeType updateConfNodeType(com.alepo.se.config.management.model.ConfNodeType confNodeType)
    {
        return _confNodeTypeLocalService.updateConfNodeType(confNodeType);
    }


    @Override
    public ConfNodeTypeLocalService getWrappedService()
    {
        return _confNodeTypeLocalService;
    }


    @Override
    public void setWrappedService(ConfNodeTypeLocalService confNodeTypeLocalService)
    {
        _confNodeTypeLocalService = confNodeTypeLocalService;
    }

    private ConfNodeTypeLocalService _confNodeTypeLocalService;
}