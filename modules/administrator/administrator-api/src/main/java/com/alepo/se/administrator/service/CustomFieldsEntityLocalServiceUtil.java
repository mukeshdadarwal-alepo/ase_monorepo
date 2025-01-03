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

import com.alepo.se.administrator.model.CustomFieldsEntity;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for CustomFieldsEntity. This utility wraps
 * <code>com.alepo.se.administrator.service.impl.CustomFieldsEntityLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CustomFieldsEntityLocalService
 * @generated
 */
public class CustomFieldsEntityLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.administrator.service.impl.CustomFieldsEntityLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static CustomFieldsEntity addCustomFieldsEntity(CustomFieldsEntity customFieldsEntity)
    {
        return getService().addCustomFieldsEntity(customFieldsEntity);
    }


    /**
     * Creates a new custom fields entity with the primary key. Does not add the custom
     * fields entity to the database.
     *
     * @param customFieldsEntityPK the primary key for the new custom fields entity
     * @return the new custom fields entity
     */
    public static CustomFieldsEntity createCustomFieldsEntity(
            com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
    {
        return getService().createCustomFieldsEntity(customFieldsEntityPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static CustomFieldsEntity deleteCustomFieldsEntity(CustomFieldsEntity customFieldsEntity)
    {
        return getService().deleteCustomFieldsEntity(customFieldsEntity);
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
    public static CustomFieldsEntity deleteCustomFieldsEntity(
            com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK) throws PortalException
    {
        return getService().deleteCustomFieldsEntity(customFieldsEntityPK);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static CustomFieldsEntity fetchCustomFieldsEntity(com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
    {
        return getService().fetchCustomFieldsEntity(customFieldsEntityPK);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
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
    public static List<CustomFieldsEntity> getCustomFieldsEntities(int start, int end)
    {
        return getService().getCustomFieldsEntities(start, end);
    }


    /**
     * Returns the number of custom fields entities.
     *
     * @return the number of custom fields entities
     */
    public static int getCustomFieldsEntitiesCount()
    {
        return getService().getCustomFieldsEntitiesCount();
    }


    /**
     * Returns the custom fields entity with the primary key.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity
     * @throws PortalException if a custom fields entity with the primary key could not be
     *             found
     */
    public static CustomFieldsEntity getCustomFieldsEntity(com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK customFieldsEntityPK)
            throws PortalException
    {
        return getService().getCustomFieldsEntity(customFieldsEntityPK);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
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
    public static CustomFieldsEntity updateCustomFieldsEntity(CustomFieldsEntity customFieldsEntity)
    {
        return getService().updateCustomFieldsEntity(customFieldsEntity);
    }


    public static CustomFieldsEntityLocalService getService()
    {
        return _service;
    }

    private static volatile CustomFieldsEntityLocalService _service;
}