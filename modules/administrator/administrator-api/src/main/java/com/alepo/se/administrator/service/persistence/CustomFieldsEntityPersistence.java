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

import com.alepo.se.administrator.exception.NoSuchCustomFieldsEntityException;
import com.alepo.se.administrator.model.CustomFieldsEntity;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the custom fields entity service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CustomFieldsEntityUtil
 * @generated
 */
@ProviderType
public interface CustomFieldsEntityPersistence extends BasePersistence<CustomFieldsEntity>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CustomFieldsEntityUtil} to access the custom fields entity persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns all the custom fields entities where entityName = &#63; and companyId =
     * &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @return the matching custom fields entities
     */
    public java.util.List<CustomFieldsEntity> findByEntityName(String entityName, long companyId);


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
    public java.util.List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end);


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
    public java.util.List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public java.util.List<CustomFieldsEntity> findByEntityName(String entityName, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache);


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
    public CustomFieldsEntity findByEntityName_First(String entityName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException;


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
    public CustomFieldsEntity fetchByEntityName_First(String entityName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public CustomFieldsEntity findByEntityName_Last(String entityName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException;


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
    public CustomFieldsEntity fetchByEntityName_Last(String entityName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public CustomFieldsEntity[] findByEntityName_PrevAndNext(CustomFieldsEntityPK customFieldsEntityPK, String entityName, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException;


    /**
     * Removes all the custom fields entities where entityName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     */
    public void removeByEntityName(String entityName, long companyId);


    /**
     * Returns the number of custom fields entities where entityName = &#63; and companyId
     * = &#63;.
     *
     * @param entityName the entity name
     * @param companyId the company ID
     * @return the number of matching custom fields entities
     */
    public int countByEntityName(String entityName, long companyId);


    /**
     * Returns all the custom fields entities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching custom fields entities
     */
    public java.util.List<CustomFieldsEntity> findByCompanyId(long companyId);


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
    public java.util.List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public java.util.List<CustomFieldsEntity> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache);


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
    public CustomFieldsEntity findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException;


    /**
     * Returns the first custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    public CustomFieldsEntity fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public CustomFieldsEntity findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException;


    /**
     * Returns the last custom fields entity in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching custom fields entity, or <code>null</code> if a matching
     *         custom fields entity could not be found
     */
    public CustomFieldsEntity fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public CustomFieldsEntity[] findByCompanyId_PrevAndNext(CustomFieldsEntityPK customFieldsEntityPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator) throws NoSuchCustomFieldsEntityException;


    /**
     * Removes all the custom fields entities where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of custom fields entities where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching custom fields entities
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the custom fields entity in the entity cache if it is enabled.
     *
     * @param customFieldsEntity the custom fields entity
     */
    public void cacheResult(CustomFieldsEntity customFieldsEntity);


    /**
     * Caches the custom fields entities in the entity cache if it is enabled.
     *
     * @param customFieldsEntities the custom fields entities
     */
    public void cacheResult(java.util.List<CustomFieldsEntity> customFieldsEntities);


    /**
     * Creates a new custom fields entity with the primary key. Does not add the custom
     * fields entity to the database.
     *
     * @param customFieldsEntityPK the primary key for the new custom fields entity
     * @return the new custom fields entity
     */
    public CustomFieldsEntity create(CustomFieldsEntityPK customFieldsEntityPK);


    /**
     * Removes the custom fields entity with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity that was removed
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    public CustomFieldsEntity remove(CustomFieldsEntityPK customFieldsEntityPK) throws NoSuchCustomFieldsEntityException;


    public CustomFieldsEntity updateImpl(CustomFieldsEntity customFieldsEntity);


    /**
     * Returns the custom fields entity with the primary key or throws a
     * <code>NoSuchCustomFieldsEntityException</code> if it could not be found.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity
     * @throws NoSuchCustomFieldsEntityException if a custom fields entity with the
     *             primary key could not be found
     */
    public CustomFieldsEntity findByPrimaryKey(CustomFieldsEntityPK customFieldsEntityPK) throws NoSuchCustomFieldsEntityException;


    /**
     * Returns the custom fields entity with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param customFieldsEntityPK the primary key of the custom fields entity
     * @return the custom fields entity, or <code>null</code> if a custom fields entity
     *         with the primary key could not be found
     */
    public CustomFieldsEntity fetchByPrimaryKey(CustomFieldsEntityPK customFieldsEntityPK);


    /**
     * Returns all the custom fields entities.
     *
     * @return the custom fields entities
     */
    public java.util.List<CustomFieldsEntity> findAll();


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
    public java.util.List<CustomFieldsEntity> findAll(int start, int end);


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
    public java.util.List<CustomFieldsEntity> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator);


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
    public java.util.List<CustomFieldsEntity> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CustomFieldsEntity> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the custom fields entities from the database.
     */
    public void removeAll();


    /**
     * Returns the number of custom fields entities.
     *
     * @return the number of custom fields entities
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}