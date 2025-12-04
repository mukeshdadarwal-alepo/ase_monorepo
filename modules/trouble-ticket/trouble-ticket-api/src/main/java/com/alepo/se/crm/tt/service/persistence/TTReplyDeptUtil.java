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

import com.alepo.se.crm.tt.model.TTReplyDept;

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
 * The persistence utility for the tt reply dept service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TTReplyDeptPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTReplyDeptPersistence
 * @generated
 */
public class TTReplyDeptUtil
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
    public static void clearCache(TTReplyDept ttReplyDept)
    {
        getPersistence().clearCache(ttReplyDept);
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
    public static Map<Serializable, TTReplyDept> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TTReplyDept> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TTReplyDept> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TTReplyDept> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TTReplyDept update(TTReplyDept ttReplyDept)
    {
        return getPersistence().update(ttReplyDept);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TTReplyDept update(TTReplyDept ttReplyDept, ServiceContext serviceContext)
    {
        return getPersistence().update(ttReplyDept, serviceContext);
    }


    /**
     * Returns all the tt reply depts where ttStandardReplyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @return the matching tt reply depts
     */
    public static List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId)
    {
        return getPersistence().findByttStandardReplyIndex(ttStandardReplyIndex, companyId);
    }


    /**
     * Returns a range of all the tt reply depts where ttStandardReplyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of matching tt reply depts
     */
    public static List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end)
    {
        return getPersistence().findByttStandardReplyIndex(ttStandardReplyIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tt reply depts where ttStandardReplyIndex =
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt reply depts
     */
    public static List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end,
            OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().findByttStandardReplyIndex(ttStandardReplyIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tt reply depts where ttStandardReplyIndex =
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt reply depts
     */
    public static List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end,
            OrderByComparator<TTReplyDept> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByttStandardReplyIndex(ttStandardReplyIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public static TTReplyDept findByttStandardReplyIndex_First(long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByttStandardReplyIndex_First(ttStandardReplyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public static TTReplyDept fetchByttStandardReplyIndex_First(long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().fetchByttStandardReplyIndex_First(ttStandardReplyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public static TTReplyDept findByttStandardReplyIndex_Last(long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByttStandardReplyIndex_Last(ttStandardReplyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public static TTReplyDept fetchByttStandardReplyIndex_Last(long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().fetchByttStandardReplyIndex_Last(ttStandardReplyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the tt reply depts before and after the current tt reply dept in the
     * ordered set where ttStandardReplyIndex = &#63; and companyId = &#63;.
     *
     * @param ttReplyDeptIndex the primary key of the current tt reply dept
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public static TTReplyDept[] findByttStandardReplyIndex_PrevAndNext(long ttReplyDeptIndex, long ttStandardReplyIndex, long companyId,
            OrderByComparator<TTReplyDept> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByttStandardReplyIndex_PrevAndNext(ttReplyDeptIndex, ttStandardReplyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tt reply depts where ttStandardReplyIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     */
    public static void removeByttStandardReplyIndex(long ttStandardReplyIndex, long companyId)
    {
        getPersistence().removeByttStandardReplyIndex(ttStandardReplyIndex, companyId);
    }


    /**
     * Returns the number of tt reply depts where ttStandardReplyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @return the number of matching tt reply depts
     */
    public static int countByttStandardReplyIndex(long ttStandardReplyIndex, long companyId)
    {
        return getPersistence().countByttStandardReplyIndex(ttStandardReplyIndex, companyId);
    }


    /**
     * Returns all the tt reply depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt reply depts
     */
    public static List<TTReplyDept> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of matching tt reply depts
     */
    public static List<TTReplyDept> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt reply depts
     */
    public static List<TTReplyDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt reply depts
     */
    public static List<TTReplyDept> findByCompanyId(long companyId, int start, int end, OrderByComparator<TTReplyDept> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public static TTReplyDept findByCompanyId_First(long companyId, OrderByComparator<TTReplyDept> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public static TTReplyDept fetchByCompanyId_First(long companyId, OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public static TTReplyDept findByCompanyId_Last(long companyId, OrderByComparator<TTReplyDept> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public static TTReplyDept fetchByCompanyId_Last(long companyId, OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the tt reply depts before and after the current tt reply dept in the
     * ordered set where companyId = &#63;.
     *
     * @param ttReplyDeptIndex the primary key of the current tt reply dept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public static TTReplyDept[] findByCompanyId_PrevAndNext(long ttReplyDeptIndex, long companyId, OrderByComparator<TTReplyDept> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ttReplyDeptIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tt reply depts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tt reply depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt reply depts
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tt reply dept in the entity cache if it is enabled.
     *
     * @param ttReplyDept the tt reply dept
     */
    public static void cacheResult(TTReplyDept ttReplyDept)
    {
        getPersistence().cacheResult(ttReplyDept);
    }


    /**
     * Caches the tt reply depts in the entity cache if it is enabled.
     *
     * @param ttReplyDepts the tt reply depts
     */
    public static void cacheResult(List<TTReplyDept> ttReplyDepts)
    {
        getPersistence().cacheResult(ttReplyDepts);
    }


    /**
     * Creates a new tt reply dept with the primary key. Does not add the tt reply dept to
     * the database.
     *
     * @param ttReplyDeptIndex the primary key for the new tt reply dept
     * @return the new tt reply dept
     */
    public static TTReplyDept create(long ttReplyDeptIndex)
    {
        return getPersistence().create(ttReplyDeptIndex);
    }


    /**
     * Removes the tt reply dept with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept that was removed
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public static TTReplyDept remove(long ttReplyDeptIndex) throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().remove(ttReplyDeptIndex);
    }


    public static TTReplyDept updateImpl(TTReplyDept ttReplyDept)
    {
        return getPersistence().updateImpl(ttReplyDept);
    }


    /**
     * Returns the tt reply dept with the primary key or throws a
     * <code>NoSuchTTReplyDeptException</code> if it could not be found.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public static TTReplyDept findByPrimaryKey(long ttReplyDeptIndex) throws com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException
    {
        return getPersistence().findByPrimaryKey(ttReplyDeptIndex);
    }


    /**
     * Returns the tt reply dept with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept, or <code>null</code> if a tt reply dept with the primary
     *         key could not be found
     */
    public static TTReplyDept fetchByPrimaryKey(long ttReplyDeptIndex)
    {
        return getPersistence().fetchByPrimaryKey(ttReplyDeptIndex);
    }


    /**
     * Returns all the tt reply depts.
     *
     * @return the tt reply depts
     */
    public static List<TTReplyDept> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of tt reply depts
     */
    public static List<TTReplyDept> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt reply depts
     */
    public static List<TTReplyDept> findAll(int start, int end, OrderByComparator<TTReplyDept> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt reply depts
     */
    public static List<TTReplyDept> findAll(int start, int end, OrderByComparator<TTReplyDept> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tt reply depts from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tt reply depts.
     *
     * @return the number of tt reply depts
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TTReplyDeptPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TTReplyDeptPersistence, TTReplyDeptPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TTReplyDeptPersistence.class);
        ServiceTracker<TTReplyDeptPersistence, TTReplyDeptPersistence> serviceTracker = new ServiceTracker<TTReplyDeptPersistence, TTReplyDeptPersistence>(
                bundle.getBundleContext(), TTReplyDeptPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}