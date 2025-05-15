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
 * Provides a wrapper for {@link CustomFieldsEntityLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CustomFieldsEntityLocalService
 * @generated
 */
public class CustomFieldsEntityLocalServiceWrapper implements CustomFieldsEntityLocalService, ServiceWrapper<CustomFieldsEntityLocalService>
{

    public CustomFieldsEntityLocalServiceWrapper(CustomFieldsEntityLocalService customFieldsEntityLocalService)
    {
        _customFieldsEntityLocalService = customFieldsEntityLocalService;
    }


    /**
     * Adds the custom fields entity to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomFieldsEntityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customFieldsEntity the custom fields entity
     * @return the custom fields entity that was added
     */
    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity addCustomFieldsEntity(
            com.alepo.se.administrator.model.CustomFieldsEntity customFieldsEntity)
    {
        return _customFieldsEntityLocalService.addCustomFieldsEntity(customFieldsEntity);
    }


    /**
     * Creates a new custom fields entity with the primary key. Does not add the custom
     * fields entity to the database.
     *
     * @param customFieldsEntityPK the primary key for the new custom fields entity
     * @return the new custom fields entity
     */
    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity createCustomFieldsEntity(
            com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
    {
        return _customFieldsEntityLocalService.createCustomFieldsEntity(customFieldsEntityPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customFieldsEntityLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the custom fields entity from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomFieldsEntityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customFieldsEntity the custom fields entity
     * @return the custom fields entity that was removed
     */
    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity deleteCustomFieldsEntity(
            com.alepo.se.administrator.model.CustomFieldsEntity customFieldsEntity)
    {
        return _customFieldsEntityLocalService.deleteCustomFieldsEntity(customFieldsEntity);
    }


    /**
     * Deletes the custom fields entity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomFieldsEntityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity that was removed
     * @throws PortalException if a custom fields entity with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity deleteCustomFieldsEntity(
            com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customFieldsEntityLocalService.deleteCustomFieldsEntity(customFieldsEntityPK);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customFieldsEntityLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _customFieldsEntityLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _customFieldsEntityLocalService.dynamicQuery();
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
        return _customFieldsEntityLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.CustomFieldsEntityModelImpl</code>.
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
        return _customFieldsEntityLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.CustomFieldsEntityModelImpl</code>.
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
        return _customFieldsEntityLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _customFieldsEntityLocalService.dynamicQueryCount(dynamicQuery);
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
        return _customFieldsEntityLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity fetchCustomFieldsEntity(
            com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
    {
        return _customFieldsEntityLocalService.fetchCustomFieldsEntity(customFieldsEntityPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _customFieldsEntityLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the custom fields entities.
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
     * <code>com.alepo.se.administrator.model.impl.CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of custom fields entities
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.CustomFieldsEntity> getCustomFieldsEntities(int start, int end)
    {
        return _customFieldsEntityLocalService.getCustomFieldsEntities(start, end);
    }


    /**
     * Returns the number of custom fields entities.
     *
     * @return the number of custom fields entities
     */
    @Override
    public int getCustomFieldsEntitiesCount()
    {
        return _customFieldsEntityLocalService.getCustomFieldsEntitiesCount();
    }


    /**
     * Returns the custom fields entity with the primary key.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity
     * @throws PortalException if a custom fields entity with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity getCustomFieldsEntity(
            com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customFieldsEntityLocalService.getCustomFieldsEntity(customFieldsEntityPK);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _customFieldsEntityLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _customFieldsEntityLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _customFieldsEntityLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the custom fields entity in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CustomFieldsEntityLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param customFieldsEntity the custom fields entity
     * @return the custom fields entity that was updated
     */
    @Override
    public com.alepo.se.administrator.model.CustomFieldsEntity updateCustomFieldsEntity(
            com.alepo.se.administrator.model.CustomFieldsEntity customFieldsEntity)
    {
        return _customFieldsEntityLocalService.updateCustomFieldsEntity(customFieldsEntity);
    }


    @Override
    public CustomFieldsEntityLocalService getWrappedService()
    {
        return _customFieldsEntityLocalService;
    }


    @Override
    public void setWrappedService(CustomFieldsEntityLocalService customFieldsEntityLocalService)
    {
        _customFieldsEntityLocalService = customFieldsEntityLocalService;
    }

    private CustomFieldsEntityLocalService _customFieldsEntityLocalService;
}