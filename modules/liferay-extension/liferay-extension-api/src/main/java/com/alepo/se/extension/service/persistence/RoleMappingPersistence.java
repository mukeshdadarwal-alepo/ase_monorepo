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
package com.alepo.se.extension.service.persistence;

import com.alepo.se.extension.exception.NoSuchRoleMappingException;
import com.alepo.se.extension.model.RoleMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the role mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RoleMappingUtil
 * @generated
 */
@ProviderType
public interface RoleMappingPersistence extends BasePersistence<RoleMapping>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RoleMappingUtil} to access the role mapping persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching role mappings
     */
    public java.util.List<RoleMapping> findByCompanyId(long companyId);


    /**
     * Returns a range of all the role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @return the range of matching role mappings
     */
    public java.util.List<RoleMapping> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching role mappings
     */
    public java.util.List<RoleMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator);


    /**
     * Returns an ordered range of all the role mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching role mappings
     */
    public java.util.List<RoleMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching role mapping
     * @throws NoSuchRoleMappingException if a matching role mapping could not be found
     */
    public RoleMapping findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator)
            throws NoSuchRoleMappingException;


    /**
     * Returns the first role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching role mapping, or <code>null</code> if a matching role
     *         mapping could not be found
     */
    public RoleMapping fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator);


    /**
     * Returns the last role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching role mapping
     * @throws NoSuchRoleMappingException if a matching role mapping could not be found
     */
    public RoleMapping findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator)
            throws NoSuchRoleMappingException;


    /**
     * Returns the last role mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching role mapping, or <code>null</code> if a matching role
     *         mapping could not be found
     */
    public RoleMapping fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator);


    /**
     * Returns the role mappings before and after the current role mapping in the ordered
     * set where companyId = &#63;.
     *
     * @param mappingIndex the primary key of the current role mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next role mapping
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    public RoleMapping[] findByCompanyId_PrevAndNext(long mappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator) throws NoSuchRoleMappingException;


    /**
     * Removes all the role mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of role mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching role mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the role mapping in the entity cache if it is enabled.
     *
     * @param roleMapping the role mapping
     */
    public void cacheResult(RoleMapping roleMapping);


    /**
     * Caches the role mappings in the entity cache if it is enabled.
     *
     * @param roleMappings the role mappings
     */
    public void cacheResult(java.util.List<RoleMapping> roleMappings);


    /**
     * Creates a new role mapping with the primary key. Does not add the role mapping to
     * the database.
     *
     * @param mappingIndex the primary key for the new role mapping
     * @return the new role mapping
     */
    public RoleMapping create(long mappingIndex);


    /**
     * Removes the role mapping with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping that was removed
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    public RoleMapping remove(long mappingIndex) throws NoSuchRoleMappingException;


    public RoleMapping updateImpl(RoleMapping roleMapping);


    /**
     * Returns the role mapping with the primary key or throws a
     * <code>NoSuchRoleMappingException</code> if it could not be found.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping
     * @throws NoSuchRoleMappingException if a role mapping with the primary key could not
     *             be found
     */
    public RoleMapping findByPrimaryKey(long mappingIndex) throws NoSuchRoleMappingException;


    /**
     * Returns the role mapping with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param mappingIndex the primary key of the role mapping
     * @return the role mapping, or <code>null</code> if a role mapping with the primary
     *         key could not be found
     */
    public RoleMapping fetchByPrimaryKey(long mappingIndex);


    /**
     * Returns all the role mappings.
     *
     * @return the role mappings
     */
    public java.util.List<RoleMapping> findAll();


    /**
     * Returns a range of all the role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @return the range of role mappings
     */
    public java.util.List<RoleMapping> findAll(int start, int end);


    /**
     * Returns an ordered range of all the role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of role mappings
     */
    public java.util.List<RoleMapping> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator);


    /**
     * Returns an ordered range of all the role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of role mappings
     * @param end the upper bound of the range of role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of role mappings
     */
    public java.util.List<RoleMapping> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RoleMapping> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the role mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of role mappings.
     *
     * @return the number of role mappings
     */
    public int countAll();
}