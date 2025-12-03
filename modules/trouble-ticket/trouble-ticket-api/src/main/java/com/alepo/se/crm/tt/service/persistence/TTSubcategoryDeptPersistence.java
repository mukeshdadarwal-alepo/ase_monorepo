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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tt subcategory dept service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDeptUtil
 * @generated
 */
@ProviderType
public interface TTSubcategoryDeptPersistence extends BasePersistence<TTSubcategoryDept>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TTSubcategoryDeptUtil} to access the tt subcategory dept persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the tt subcategory depts where ttSubcategoryIndex = &#63; and companyId
     * = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId);


    /**
     * Returns a range of all the tt subcategory depts where ttSubcategoryIndex = &#63;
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tt subcategory depts where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt subcategory depts where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    public TTSubcategoryDept findBySubCategoryDepartment_First(long ttSubcategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the first tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public TTSubcategoryDept fetchBySubCategoryDepartment_First(long ttSubcategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns the last tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    public TTSubcategoryDept findBySubCategoryDepartment_Last(long ttSubcategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the last tt subcategory dept in the ordered set where ttSubcategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public TTSubcategoryDept fetchBySubCategoryDepartment_Last(long ttSubcategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns the tt subcategory depts before and after the current tt subcategory dept
     * in the ordered set where ttSubcategoryIndex = &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryDeptIndex the primary key of the current tt subcategory dept
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public TTSubcategoryDept[] findBySubCategoryDepartment_PrevAndNext(long ttSubcategoryDeptIndex, long ttSubcategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Removes all the tt subcategory depts where ttSubcategoryIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     */
    public void removeBySubCategoryDepartment(long ttSubcategoryIndex, long companyId);


    /**
     * Returns the number of tt subcategory depts where ttSubcategoryIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    public int countBySubCategoryDepartment(long ttSubcategoryIndex, long companyId);


    /**
     * Returns all the tt subcategory depts where ttCategoryIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId);


    /**
     * Returns a range of all the tt subcategory depts where ttCategoryIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tt subcategory depts where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt subcategory depts where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    public TTSubcategoryDept findByCategoryDepartment_First(long ttCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the first tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public TTSubcategoryDept fetchByCategoryDepartment_First(long ttCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns the last tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    public TTSubcategoryDept findByCategoryDepartment_Last(long ttCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the last tt subcategory dept in the ordered set where ttCategoryIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public TTSubcategoryDept fetchByCategoryDepartment_Last(long ttCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns the tt subcategory depts before and after the current tt subcategory dept
     * in the ordered set where ttCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryDeptIndex the primary key of the current tt subcategory dept
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public TTSubcategoryDept[] findByCategoryDepartment_PrevAndNext(long ttSubcategoryDeptIndex, long ttCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Removes all the tt subcategory depts where ttCategoryIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     */
    public void removeByCategoryDepartment(long ttCategoryIndex, long companyId);


    /**
     * Returns the number of tt subcategory depts where ttCategoryIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    public int countByCategoryDepartment(long ttCategoryIndex, long companyId);


    /**
     * Returns all the tt subcategory depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCompanyId(long companyId);


    /**
     * Returns a range of all the tt subcategory depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tt subcategory depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt subcategory depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    public TTSubcategoryDept findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the first tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public TTSubcategoryDept fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns the last tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a matching tt subcategory dept could
     *             not be found
     */
    public TTSubcategoryDept findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the last tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public TTSubcategoryDept fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns the tt subcategory depts before and after the current tt subcategory dept
     * in the ordered set where companyId = &#63;.
     *
     * @param ttSubcategoryDeptIndex the primary key of the current tt subcategory dept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public TTSubcategoryDept[] findByCompanyId_PrevAndNext(long ttSubcategoryDeptIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator) throws NoSuchTTSubcategoryDeptException;


    /**
     * Removes all the tt subcategory depts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of tt subcategory depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the tt subcategory dept in the entity cache if it is enabled.
     *
     * @param ttSubcategoryDept the tt subcategory dept
     */
    public void cacheResult(TTSubcategoryDept ttSubcategoryDept);


    /**
     * Caches the tt subcategory depts in the entity cache if it is enabled.
     *
     * @param ttSubcategoryDepts the tt subcategory depts
     */
    public void cacheResult(java.util.List<TTSubcategoryDept> ttSubcategoryDepts);


    /**
     * Creates a new tt subcategory dept with the primary key. Does not add the tt
     * subcategory dept to the database.
     *
     * @param ttSubcategoryDeptIndex the primary key for the new tt subcategory dept
     * @return the new tt subcategory dept
     */
    public TTSubcategoryDept create(long ttSubcategoryDeptIndex);


    /**
     * Removes the tt subcategory dept with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept that was removed
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public TTSubcategoryDept remove(long ttSubcategoryDeptIndex) throws NoSuchTTSubcategoryDeptException;


    public TTSubcategoryDept updateImpl(TTSubcategoryDept ttSubcategoryDept);


    /**
     * Returns the tt subcategory dept with the primary key or throws a
     * <code>NoSuchTTSubcategoryDeptException</code> if it could not be found.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public TTSubcategoryDept findByPrimaryKey(long ttSubcategoryDeptIndex) throws NoSuchTTSubcategoryDeptException;


    /**
     * Returns the tt subcategory dept with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept, or <code>null</code> if a tt subcategory dept with
     *         the primary key could not be found
     */
    public TTSubcategoryDept fetchByPrimaryKey(long ttSubcategoryDeptIndex);


    /**
     * Returns all the tt subcategory depts.
     *
     * @return the tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findAll();


    /**
     * Returns a range of all the tt subcategory depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @return the range of tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tt subcategory depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt subcategory depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTSubcategoryDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt subcategory depts
     * @param end the upper bound of the range of tt subcategory depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt subcategory depts
     */
    public java.util.List<TTSubcategoryDept> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the tt subcategory depts from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tt subcategory depts.
     *
     * @return the number of tt subcategory depts
     */
    public int countAll();
}