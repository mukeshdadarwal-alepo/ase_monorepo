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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.CustomFieldsEntity;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the custom fields entity service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.CustomFieldsEntityPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomFieldsEntityPersistence
 * @generated
 */
public class CustomFieldsEntityUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(CustomFieldsEntity customFieldsEntity)
    {
        getPersistence().clearCache(customFieldsEntity);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, CustomFieldsEntity> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CustomFieldsEntity> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CustomFieldsEntity> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CustomFieldsEntity> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CustomFieldsEntity update(CustomFieldsEntity customFieldsEntity)
    {
        return getPersistence().update(customFieldsEntity);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CustomFieldsEntity update(CustomFieldsEntity customFieldsEntity, ServiceContext serviceContext)
    {
        return getPersistence().update(customFieldsEntity, serviceContext);
    }


    /**
     * Returns all the custom fields entities where entityName = &#63; and companyId =
     * &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @return the matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByEntityName(String entityName, long companyId)
    {
        return getPersistence().findByEntityName(entityName, companyId);
    }


    /**
     * Returns a range of all the custom fields entities where entityName = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end)
    {
        return getPersistence().findByEntityName(entityName, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the custom fields entities where entityName = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().findByEntityName(entityName, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the custom fields entities where entityName = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEntityName(entityName, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    public static CustomFieldsEntity findByEntityName_First(String entityName, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByEntityName_First(entityName, companyId, orderByComparator);
    }


    /**
     * Returns the first custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    public static CustomFieldsEntity fetchByEntityName_First(String entityName, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().fetchByEntityName_First(entityName, companyId, orderByComparator);
    }


    /**
     * Returns the last custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    public static CustomFieldsEntity findByEntityName_Last(String entityName, long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByEntityName_Last(entityName, companyId, orderByComparator);
    }


    /**
     * Returns the last custom fields entity in the ordered set where entityName = &#63;
     * and companyId = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    public static CustomFieldsEntity fetchByEntityName_Last(String entityName, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().fetchByEntityName_Last(entityName, companyId, orderByComparator);
    }


    /**
     * Returns the custom fields entities before and after the current custom fields
     * entity in the ordered set where entityName = &#63; and companyId = &#63;.
     *
     * @param customFieldsEntityPK the primary key of the current custom fields entity
     * @param entityName the entity name
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    public static CustomFieldsEntity[] findByEntityName_PrevAndNext(CustomFieldsEntityPK customFieldsEntityPK, String entityName, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByEntityName_PrevAndNext(customFieldsEntityPK, entityName, companyId, orderByComparator);
    }


    /**
     * Removes all the custom fields entities where entityName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     */
    public static void removeByEntityName(String entityName, long companyId)
    {
        getPersistence().removeByEntityName(entityName, companyId);
    }


    /**
     * Returns the number of custom fields entities where entityName = &#63; and companyId
     * = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @return the number of matching custom fields entities
     */
    public static int countByEntityName(String entityName, long companyId)
    {
        return getPersistence().countByEntityName(entityName, companyId);
    }


    /**
     * Returns all the custom fields entities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the custom fields entities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the custom fields entities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the custom fields entities where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching custom fields entities
     */
    public static List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    public static CustomFieldsEntity findByCompanyId_First(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    public static CustomFieldsEntity fetchByCompanyId_First(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a matching custom fields entity could
     *             not be found
     */
    public static CustomFieldsEntity findByCompanyId_Last(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
            throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    public static CustomFieldsEntity fetchByCompanyId_Last(long companyId, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the custom fields entities before and after the current custom fields
     * entity in the ordered set where companyId = &#63;.
     *
     * @param customFieldsEntityPK the primary key of the current custom fields entity
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    public static CustomFieldsEntity[] findByCompanyId_PrevAndNext(CustomFieldsEntityPK customFieldsEntityPK, long companyId,
            OrderByComparator<CustomFieldsEntity> orderByComparator) throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByCompanyId_PrevAndNext(customFieldsEntityPK, companyId, orderByComparator);
    }


    /**
     * Removes all the custom fields entities where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of custom fields entities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching custom fields entities
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the custom fields entity in the entity cache if it is enabled.
     *
     * @param customFieldsEntity the custom fields entity
     */
    public static void cacheResult(CustomFieldsEntity customFieldsEntity)
    {
        getPersistence().cacheResult(customFieldsEntity);
    }


    /**
     * Caches the custom fields entities in the entity cache if it is enabled.
     *
     * @param customFieldsEntities the custom fields entities
     */
    public static void cacheResult(List<CustomFieldsEntity> customFieldsEntities)
    {
        getPersistence().cacheResult(customFieldsEntities);
    }


    /**
     * Creates a new custom fields entity with the primary key. Does not add the custom
     * fields entity to the database.
     *
     * @param customFieldsEntityPK the primary key for the new custom fields entity
     * @return the new custom fields entity
     */
    public static CustomFieldsEntity create(CustomFieldsEntityPK customFieldsEntityPK)
    {
        return getPersistence().create(customFieldsEntityPK);
    }


    /**
     * Removes the custom fields entity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity that was removed
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    public static CustomFieldsEntity remove(CustomFieldsEntityPK customFieldsEntityPK)
            throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().remove(customFieldsEntityPK);
    }


    public static CustomFieldsEntity updateImpl(CustomFieldsEntity customFieldsEntity)
    {
        return getPersistence().updateImpl(customFieldsEntity);
    }


    /**
     * Returns the custom fields entity with the primary key or throws a
     * <code>NoSuchCustomFieldsEntityException</code> if it could not be found.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    public static CustomFieldsEntity findByPrimaryKey(CustomFieldsEntityPK customFieldsEntityPK)
            throws com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException
    {
        return getPersistence().findByPrimaryKey(customFieldsEntityPK);
    }


    /**
     * Returns the custom fields entity with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity, or <code>null</code> if a custom fields entity
     *         with the primary key could not be found
     */
    public static CustomFieldsEntity fetchByPrimaryKey(CustomFieldsEntityPK customFieldsEntityPK)
    {
        return getPersistence().fetchByPrimaryKey(customFieldsEntityPK);
    }


    /**
     * Returns all the custom fields entities.
     *
     * @return the custom fields entities
     */
    public static List<CustomFieldsEntity> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the custom fields entities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @return the range of custom fields entities
     */
    public static List<CustomFieldsEntity> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the custom fields entities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of custom fields entities
     */
    public static List<CustomFieldsEntity> findAll(int start, int end, OrderByComparator<CustomFieldsEntity> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the custom fields entities.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CustomFieldsEntityModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of custom fields entities
     * @param end the upper bound of the range of custom fields entities (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of custom fields entities
     */
    public static List<CustomFieldsEntity> findAll(int start, int end, OrderByComparator<CustomFieldsEntity> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the custom fields entities from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of custom fields entities.
     *
     * @return the number of custom fields entities
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static CustomFieldsEntityPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CustomFieldsEntityPersistence, CustomFieldsEntityPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CustomFieldsEntityPersistence.class);
        ServiceTracker<CustomFieldsEntityPersistence, CustomFieldsEntityPersistence> serviceTracker = new ServiceTracker<CustomFieldsEntityPersistence, CustomFieldsEntityPersistence>(
                bundle.getBundleContext(), CustomFieldsEntityPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}