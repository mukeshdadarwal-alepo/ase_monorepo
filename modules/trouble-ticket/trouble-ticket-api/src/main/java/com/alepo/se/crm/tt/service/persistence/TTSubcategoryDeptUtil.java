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

import com.alepo.se.crm.tt.model.TTSubcategoryDept;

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
 * The persistence utility for the tt subcategory dept service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TTSubcategoryDeptPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTSubcategoryDeptPersistence
 * @generated
 */
public class TTSubcategoryDeptUtil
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
    public static void clearCache(TTSubcategoryDept ttSubcategoryDept)
    {
        getPersistence().clearCache(ttSubcategoryDept);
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
    public static Map<Serializable, TTSubcategoryDept> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TTSubcategoryDept> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TTSubcategoryDept> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TTSubcategoryDept> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TTSubcategoryDept update(TTSubcategoryDept ttSubcategoryDept)
    {
        return getPersistence().update(ttSubcategoryDept);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TTSubcategoryDept update(TTSubcategoryDept ttSubcategoryDept, ServiceContext serviceContext)
    {
        return getPersistence().update(ttSubcategoryDept, serviceContext);
    }


    /**
     * Returns all the tt subcategory depts where ttSubcategoryIndex = &#63; and companyId
     * = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    public static List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId)
    {
        return getPersistence().findBySubCategoryDepartment(ttSubcategoryIndex, companyId);
    }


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
    public static List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end)
    {
        return getPersistence().findBySubCategoryDepartment(ttSubcategoryIndex, companyId, start, end);
    }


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
    public static List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().findBySubCategoryDepartment(ttSubcategoryIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<TTSubcategoryDept> findBySubCategoryDepartment(long ttSubcategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubCategoryDepartment(ttSubcategoryIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static TTSubcategoryDept findBySubCategoryDepartment_First(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findBySubCategoryDepartment_First(ttSubcategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept fetchBySubCategoryDepartment_First(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().fetchBySubCategoryDepartment_First(ttSubcategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept findBySubCategoryDepartment_Last(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findBySubCategoryDepartment_Last(ttSubcategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept fetchBySubCategoryDepartment_Last(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().fetchBySubCategoryDepartment_Last(ttSubcategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept[] findBySubCategoryDepartment_PrevAndNext(long ttSubcategoryDeptIndex, long ttSubcategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findBySubCategoryDepartment_PrevAndNext(ttSubcategoryDeptIndex, ttSubcategoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tt subcategory depts where ttSubcategoryIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     */
    public static void removeBySubCategoryDepartment(long ttSubcategoryIndex, long companyId)
    {
        getPersistence().removeBySubCategoryDepartment(ttSubcategoryIndex, companyId);
    }


    /**
     * Returns the number of tt subcategory depts where ttSubcategoryIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttSubcategoryIndex the tt subcategory index
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    public static int countBySubCategoryDepartment(long ttSubcategoryIndex, long companyId)
    {
        return getPersistence().countBySubCategoryDepartment(ttSubcategoryIndex, companyId);
    }


    /**
     * Returns all the tt subcategory depts where ttCategoryIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    public static List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId)
    {
        return getPersistence().findByCategoryDepartment(ttCategoryIndex, companyId);
    }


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
    public static List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end)
    {
        return getPersistence().findByCategoryDepartment(ttCategoryIndex, companyId, start, end);
    }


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
    public static List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().findByCategoryDepartment(ttCategoryIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<TTSubcategoryDept> findByCategoryDepartment(long ttCategoryIndex, long companyId, int start, int end,
            OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCategoryDepartment(ttCategoryIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static TTSubcategoryDept findByCategoryDepartment_First(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByCategoryDepartment_First(ttCategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept fetchByCategoryDepartment_First(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().fetchByCategoryDepartment_First(ttCategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept findByCategoryDepartment_Last(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByCategoryDepartment_Last(ttCategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept fetchByCategoryDepartment_Last(long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().fetchByCategoryDepartment_Last(ttCategoryIndex, companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept[] findByCategoryDepartment_PrevAndNext(long ttSubcategoryDeptIndex, long ttCategoryIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByCategoryDepartment_PrevAndNext(ttSubcategoryDeptIndex, ttCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tt subcategory depts where ttCategoryIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     */
    public static void removeByCategoryDepartment(long ttCategoryIndex, long companyId)
    {
        getPersistence().removeByCategoryDepartment(ttCategoryIndex, companyId);
    }


    /**
     * Returns the number of tt subcategory depts where ttCategoryIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    public static int countByCategoryDepartment(long ttCategoryIndex, long companyId)
    {
        return getPersistence().countByCategoryDepartment(ttCategoryIndex, companyId);
    }


    /**
     * Returns all the tt subcategory depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt subcategory depts
     */
    public static List<TTSubcategoryDept> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<TTSubcategoryDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static TTSubcategoryDept findByCompanyId_First(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public static TTSubcategoryDept fetchByCompanyId_First(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept findByCompanyId_Last(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tt subcategory dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt subcategory dept, or <code>null</code> if a matching
     *         tt subcategory dept could not be found
     */
    public static TTSubcategoryDept fetchByCompanyId_Last(long companyId, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static TTSubcategoryDept[] findByCompanyId_PrevAndNext(long ttSubcategoryDeptIndex, long companyId,
            OrderByComparator<TTSubcategoryDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ttSubcategoryDeptIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tt subcategory depts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tt subcategory depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt subcategory depts
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tt subcategory dept in the entity cache if it is enabled.
     *
     * @param ttSubcategoryDept the tt subcategory dept
     */
    public static void cacheResult(TTSubcategoryDept ttSubcategoryDept)
    {
        getPersistence().cacheResult(ttSubcategoryDept);
    }


    /**
     * Caches the tt subcategory depts in the entity cache if it is enabled.
     *
     * @param ttSubcategoryDepts the tt subcategory depts
     */
    public static void cacheResult(List<TTSubcategoryDept> ttSubcategoryDepts)
    {
        getPersistence().cacheResult(ttSubcategoryDepts);
    }


    /**
     * Creates a new tt subcategory dept with the primary key. Does not add the tt
     * subcategory dept to the database.
     *
     * @param ttSubcategoryDeptIndex the primary key for the new tt subcategory dept
     * @return the new tt subcategory dept
     */
    public static TTSubcategoryDept create(long ttSubcategoryDeptIndex)
    {
        return getPersistence().create(ttSubcategoryDeptIndex);
    }


    /**
     * Removes the tt subcategory dept with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept that was removed
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public static TTSubcategoryDept remove(long ttSubcategoryDeptIndex) throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().remove(ttSubcategoryDeptIndex);
    }


    public static TTSubcategoryDept updateImpl(TTSubcategoryDept ttSubcategoryDept)
    {
        return getPersistence().updateImpl(ttSubcategoryDept);
    }


    /**
     * Returns the tt subcategory dept with the primary key or throws a
     * <code>NoSuchTTSubcategoryDeptException</code> if it could not be found.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept
     * @throws NoSuchTTSubcategoryDeptException if a tt subcategory dept with the primary
     *             key could not be found
     */
    public static TTSubcategoryDept findByPrimaryKey(long ttSubcategoryDeptIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchTTSubcategoryDeptException
    {
        return getPersistence().findByPrimaryKey(ttSubcategoryDeptIndex);
    }


    /**
     * Returns the tt subcategory dept with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param ttSubcategoryDeptIndex the primary key of the tt subcategory dept
     * @return the tt subcategory dept, or <code>null</code> if a tt subcategory dept with
     *         the primary key could not be found
     */
    public static TTSubcategoryDept fetchByPrimaryKey(long ttSubcategoryDeptIndex)
    {
        return getPersistence().fetchByPrimaryKey(ttSubcategoryDeptIndex);
    }


    /**
     * Returns all the tt subcategory depts.
     *
     * @return the tt subcategory depts
     */
    public static List<TTSubcategoryDept> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<TTSubcategoryDept> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<TTSubcategoryDept> findAll(int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<TTSubcategoryDept> findAll(int start, int end, OrderByComparator<TTSubcategoryDept> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tt subcategory depts from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tt subcategory depts.
     *
     * @return the number of tt subcategory depts
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TTSubcategoryDeptPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TTSubcategoryDeptPersistence, TTSubcategoryDeptPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TTSubcategoryDeptPersistence.class);
        ServiceTracker<TTSubcategoryDeptPersistence, TTSubcategoryDeptPersistence> serviceTracker = new ServiceTracker<TTSubcategoryDeptPersistence, TTSubcategoryDeptPersistence>(
                bundle.getBundleContext(), TTSubcategoryDeptPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}