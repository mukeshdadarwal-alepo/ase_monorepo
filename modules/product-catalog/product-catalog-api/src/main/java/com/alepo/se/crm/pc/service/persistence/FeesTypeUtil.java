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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.FeesType;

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
 * The persistence utility for the fees type service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.FeesTypePersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FeesTypePersistence
 * @generated
 */
public class FeesTypeUtil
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
    public static void clearCache(FeesType feesType)
    {
        getPersistence().clearCache(feesType);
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
    public static Map<Serializable, FeesType> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<FeesType> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<FeesType> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<FeesType> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static FeesType update(FeesType feesType)
    {
        return getPersistence().update(feesType);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static FeesType update(FeesType feesType, ServiceContext serviceContext)
    {
        return getPersistence().update(feesType, serviceContext);
    }


    /**
     * Returns the fees type where name = &#63; and companyId = &#63; or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public static FeesType findByName(String name, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByName(name, companyId);
    }


    /**
     * Returns the fees type where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public static FeesType fetchByName(String name, long companyId)
    {
        return getPersistence().fetchByName(name, companyId);
    }


    /**
     * Returns the fees type where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public static FeesType fetchByName(String name, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByName(name, companyId, useFinderCache);
    }


    /**
     * Removes the fees type where name = &#63; and companyId = &#63; from the database.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the fees type that was removed
     */
    public static FeesType removeByName(String name, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().removeByName(name, companyId);
    }


    /**
     * Returns the number of fees types where name = &#63; and companyId = &#63;.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the number of matching fees types
     */
    public static int countByName(String name, long companyId)
    {
        return getPersistence().countByName(name, companyId);
    }


    /**
     * Returns the fees type where glCode = &#63; and companyId = &#63; or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param glCode the gl code
     * @param companyId the company ID
     * @return the matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public static FeesType findByGLCode(int glCode, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByGLCode(glCode, companyId);
    }


    /**
     * Returns the fees type where glCode = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param glCode the gl code
     * @param companyId the company ID
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public static FeesType fetchByGLCode(int glCode, long companyId)
    {
        return getPersistence().fetchByGLCode(glCode, companyId);
    }


    /**
     * Returns the fees type where glCode = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param glCode the gl code
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching fees type, or <code>null</code> if a matching fees type could
     *         not be found
     */
    public static FeesType fetchByGLCode(int glCode, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByGLCode(glCode, companyId, useFinderCache);
    }


    /**
     * Removes the fees type where glCode = &#63; and companyId = &#63; from the database.
     *
     * @param glCode the gl code
     * @param companyId the company ID
     * @return the fees type that was removed
     */
    public static FeesType removeByGLCode(int glCode, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().removeByGLCode(glCode, companyId);
    }


    /**
     * Returns the number of fees types where glCode = &#63; and companyId = &#63;.
     *
     * @param glCode the gl code
     * @param companyId the company ID
     * @return the number of matching fees types
     */
    public static int countByGLCode(int glCode, long companyId)
    {
        return getPersistence().countByGLCode(glCode, companyId);
    }


    /**
     * Returns all the fees types where feeCategory = &#63; and companyId = &#63;.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @return the matching fees types
     */
    public static List<FeesType> findByFeeCategory(int feeCategory, long companyId)
    {
        return getPersistence().findByFeeCategory(feeCategory, companyId);
    }


    /**
     * Returns a range of all the fees types where feeCategory = &#63; and companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of matching fees types
     */
    public static List<FeesType> findByFeeCategory(int feeCategory, long companyId, int start, int end)
    {
        return getPersistence().findByFeeCategory(feeCategory, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the fees types where feeCategory = &#63; and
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
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching fees types
     */
    public static List<FeesType> findByFeeCategory(int feeCategory, long companyId, int start, int end, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().findByFeeCategory(feeCategory, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the fees types where feeCategory = &#63; and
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
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching fees types
     */
    public static List<FeesType> findByFeeCategory(int feeCategory, long companyId, int start, int end, OrderByComparator<FeesType> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByFeeCategory(feeCategory, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first fees type in the ordered set where feeCategory = &#63; and
     * companyId = &#63;.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public static FeesType findByFeeCategory_First(int feeCategory, long companyId, OrderByComparator<FeesType> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByFeeCategory_First(feeCategory, companyId, orderByComparator);
    }


    /**
     * Returns the first fees type in the ordered set where feeCategory = &#63; and
     * companyId = &#63;.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    public static FeesType fetchByFeeCategory_First(int feeCategory, long companyId, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().fetchByFeeCategory_First(feeCategory, companyId, orderByComparator);
    }


    /**
     * Returns the last fees type in the ordered set where feeCategory = &#63; and
     * companyId = &#63;.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public static FeesType findByFeeCategory_Last(int feeCategory, long companyId, OrderByComparator<FeesType> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByFeeCategory_Last(feeCategory, companyId, orderByComparator);
    }


    /**
     * Returns the last fees type in the ordered set where feeCategory = &#63; and
     * companyId = &#63;.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    public static FeesType fetchByFeeCategory_Last(int feeCategory, long companyId, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().fetchByFeeCategory_Last(feeCategory, companyId, orderByComparator);
    }


    /**
     * Returns the fees types before and after the current fees type in the ordered set
     * where feeCategory = &#63; and companyId = &#63;.
     *
     * @param feeTypeIndex the primary key of the current fees type
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public static FeesType[] findByFeeCategory_PrevAndNext(long feeTypeIndex, int feeCategory, long companyId,
            OrderByComparator<FeesType> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByFeeCategory_PrevAndNext(feeTypeIndex, feeCategory, companyId, orderByComparator);
    }


    /**
     * Removes all the fees types where feeCategory = &#63; and companyId = &#63; from the
     * database.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     */
    public static void removeByFeeCategory(int feeCategory, long companyId)
    {
        getPersistence().removeByFeeCategory(feeCategory, companyId);
    }


    /**
     * Returns the number of fees types where feeCategory = &#63; and companyId = &#63;.
     *
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @return the number of matching fees types
     */
    public static int countByFeeCategory(int feeCategory, long companyId)
    {
        return getPersistence().countByFeeCategory(feeCategory, companyId);
    }


    /**
     * Returns all the fees types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching fees types
     */
    public static List<FeesType> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the fees types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of matching fees types
     */
    public static List<FeesType> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the fees types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching fees types
     */
    public static List<FeesType> findByCompanyId(long companyId, int start, int end, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the fees types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching fees types
     */
    public static List<FeesType> findByCompanyId(long companyId, int start, int end, OrderByComparator<FeesType> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first fees type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public static FeesType findByCompanyId_First(long companyId, OrderByComparator<FeesType> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first fees type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    public static FeesType fetchByCompanyId_First(long companyId, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last fees type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type
     * @throws NoSuchFeesTypeException if a matching fees type could not be found
     */
    public static FeesType findByCompanyId_Last(long companyId, OrderByComparator<FeesType> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last fees type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching fees type, or <code>null</code> if a matching fees type
     *         could not be found
     */
    public static FeesType fetchByCompanyId_Last(long companyId, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the fees types before and after the current fees type in the ordered set
     * where companyId = &#63;.
     *
     * @param feeTypeIndex the primary key of the current fees type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public static FeesType[] findByCompanyId_PrevAndNext(long feeTypeIndex, long companyId, OrderByComparator<FeesType> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(feeTypeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the fees types where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of fees types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching fees types
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the fees type in the entity cache if it is enabled.
     *
     * @param feesType the fees type
     */
    public static void cacheResult(FeesType feesType)
    {
        getPersistence().cacheResult(feesType);
    }


    /**
     * Caches the fees types in the entity cache if it is enabled.
     *
     * @param feesTypes the fees types
     */
    public static void cacheResult(List<FeesType> feesTypes)
    {
        getPersistence().cacheResult(feesTypes);
    }


    /**
     * Creates a new fees type with the primary key. Does not add the fees type to the
     * database.
     *
     * @param feeTypeIndex the primary key for the new fees type
     * @return the new fees type
     */
    public static FeesType create(long feeTypeIndex)
    {
        return getPersistence().create(feeTypeIndex);
    }


    /**
     * Removes the fees type with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type that was removed
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public static FeesType remove(long feeTypeIndex) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().remove(feeTypeIndex);
    }


    public static FeesType updateImpl(FeesType feesType)
    {
        return getPersistence().updateImpl(feesType);
    }


    /**
     * Returns the fees type with the primary key or throws a
     * <code>NoSuchFeesTypeException</code> if it could not be found.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type
     * @throws NoSuchFeesTypeException if a fees type with the primary key could not be
     *             found
     */
    public static FeesType findByPrimaryKey(long feeTypeIndex) throws com.alepo.se.crm.pc.exception.NoSuchFeesTypeException
    {
        return getPersistence().findByPrimaryKey(feeTypeIndex);
    }


    /**
     * Returns the fees type with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param feeTypeIndex the primary key of the fees type
     * @return the fees type, or <code>null</code> if a fees type with the primary key
     *         could not be found
     */
    public static FeesType fetchByPrimaryKey(long feeTypeIndex)
    {
        return getPersistence().fetchByPrimaryKey(feeTypeIndex);
    }


    /**
     * Returns all the fees types.
     *
     * @return the fees types
     */
    public static List<FeesType> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @return the range of fees types
     */
    public static List<FeesType> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of fees types
     */
    public static List<FeesType> findAll(int start, int end, OrderByComparator<FeesType> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the fees types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FeesTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of fees types
     * @param end the upper bound of the range of fees types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of fees types
     */
    public static List<FeesType> findAll(int start, int end, OrderByComparator<FeesType> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the fees types from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of fees types.
     *
     * @return the number of fees types
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static FeesTypePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<FeesTypePersistence, FeesTypePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(FeesTypePersistence.class);
        ServiceTracker<FeesTypePersistence, FeesTypePersistence> serviceTracker = new ServiceTracker<FeesTypePersistence, FeesTypePersistence>(
                bundle.getBundleContext(), FeesTypePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}