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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.RatePlanPeriod;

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
 * The persistence utility for the rate plan period service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.RatePlanPeriodPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RatePlanPeriodPersistence
 * @generated
 */
public class RatePlanPeriodUtil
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
    public static void clearCache(RatePlanPeriod ratePlanPeriod)
    {
        getPersistence().clearCache(ratePlanPeriod);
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
    public static Map<Serializable, RatePlanPeriod> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RatePlanPeriod> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RatePlanPeriod> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RatePlanPeriod> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RatePlanPeriod update(RatePlanPeriod ratePlanPeriod)
    {
        return getPersistence().update(ratePlanPeriod);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RatePlanPeriod update(RatePlanPeriod ratePlanPeriod, ServiceContext serviceContext)
    {
        return getPersistence().update(ratePlanPeriod, serviceContext);
    }


    /**
     * Returns all the rate plan periods where ratePlanIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @return the matching rate plan periods
     */
    public static List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId)
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId);
    }


    /**
     * Returns a range of all the rate plan periods where ratePlanIndex = &#63; and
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
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of matching rate plan periods
     */
    public static List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end)
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the rate plan periods where ratePlanIndex = &#63;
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
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plan periods
     */
    public static List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rate plan periods where ratePlanIndex = &#63;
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
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plan periods
     */
    public static List<RatePlanPeriod> findByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId, int start, int end,
            OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public static RatePlanPeriod findByRatePlanPeriodByRatePlanIndex_First(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex_First(ratePlanIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period, or <code>null</code> if a matching
     *         rate plan period could not be found
     */
    public static RatePlanPeriod fetchByRatePlanPeriodByRatePlanIndex_First(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().fetchByRatePlanPeriodByRatePlanIndex_First(ratePlanIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public static RatePlanPeriod findByRatePlanPeriodByRatePlanIndex_Last(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex_Last(ratePlanIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last rate plan period in the ordered set where ratePlanIndex = &#63;
     * and companyId = &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period, or <code>null</code> if a matching rate
     *         plan period could not be found
     */
    public static RatePlanPeriod fetchByRatePlanPeriodByRatePlanIndex_Last(int ratePlanIndex, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().fetchByRatePlanPeriodByRatePlanIndex_Last(ratePlanIndex, companyId, orderByComparator);
    }


    /**
     * Returns the rate plan periods before and after the current rate plan period in the
     * ordered set where ratePlanIndex = &#63; and companyId = &#63;.
     *
     * @param ratePlanPeriodPK the primary key of the current rate plan period
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public static RatePlanPeriod[] findByRatePlanPeriodByRatePlanIndex_PrevAndNext(RatePlanPeriodPK ratePlanPeriodPK, int ratePlanIndex,
            long companyId, OrderByComparator<RatePlanPeriod> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByRatePlanPeriodByRatePlanIndex_PrevAndNext(ratePlanPeriodPK, ratePlanIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the rate plan periods where ratePlanIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     */
    public static void removeByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId)
    {
        getPersistence().removeByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId);
    }


    /**
     * Returns the number of rate plan periods where ratePlanIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ratePlanIndex the rate plan index
     * @param companyId the company ID
     * @return the number of matching rate plan periods
     */
    public static int countByRatePlanPeriodByRatePlanIndex(int ratePlanIndex, long companyId)
    {
        return getPersistence().countByRatePlanPeriodByRatePlanIndex(ratePlanIndex, companyId);
    }


    /**
     * Returns all the rate plan periods where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rate plan periods
     */
    public static List<RatePlanPeriod> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of matching rate plan periods
     */
    public static List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rate plan periods
     */
    public static List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rate plan periods where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rate plan periods
     */
    public static List<RatePlanPeriod> findByCompanyId(long companyId, int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public static RatePlanPeriod findByCompanyId_First(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rate plan period, or <code>null</code> if a matching
     *         rate plan period could not be found
     */
    public static RatePlanPeriod fetchByCompanyId_First(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period
     * @throws NoSuchRatePlanPeriodException if a matching rate plan period could not be
     *             found
     */
    public static RatePlanPeriod findByCompanyId_Last(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last rate plan period in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rate plan period, or <code>null</code> if a matching rate
     *         plan period could not be found
     */
    public static RatePlanPeriod fetchByCompanyId_Last(long companyId, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the rate plan periods before and after the current rate plan period in the
     * ordered set where companyId = &#63;.
     *
     * @param ratePlanPeriodPK the primary key of the current rate plan period
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public static RatePlanPeriod[] findByCompanyId_PrevAndNext(RatePlanPeriodPK ratePlanPeriodPK, long companyId,
            OrderByComparator<RatePlanPeriod> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ratePlanPeriodPK, companyId, orderByComparator);
    }


    /**
     * Removes all the rate plan periods where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of rate plan periods where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rate plan periods
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the rate plan period in the entity cache if it is enabled.
     *
     * @param ratePlanPeriod the rate plan period
     */
    public static void cacheResult(RatePlanPeriod ratePlanPeriod)
    {
        getPersistence().cacheResult(ratePlanPeriod);
    }


    /**
     * Caches the rate plan periods in the entity cache if it is enabled.
     *
     * @param ratePlanPeriods the rate plan periods
     */
    public static void cacheResult(List<RatePlanPeriod> ratePlanPeriods)
    {
        getPersistence().cacheResult(ratePlanPeriods);
    }


    /**
     * Creates a new rate plan period with the primary key. Does not add the rate plan
     * period to the database.
     *
     * @param ratePlanPeriodPK the primary key for the new rate plan period
     * @return the new rate plan period
     */
    public static RatePlanPeriod create(RatePlanPeriodPK ratePlanPeriodPK)
    {
        return getPersistence().create(ratePlanPeriodPK);
    }


    /**
     * Removes the rate plan period with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period that was removed
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public static RatePlanPeriod remove(RatePlanPeriodPK ratePlanPeriodPK) throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().remove(ratePlanPeriodPK);
    }


    public static RatePlanPeriod updateImpl(RatePlanPeriod ratePlanPeriod)
    {
        return getPersistence().updateImpl(ratePlanPeriod);
    }


    /**
     * Returns the rate plan period with the primary key or throws a
     * <code>NoSuchRatePlanPeriodException</code> if it could not be found.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period
     * @throws NoSuchRatePlanPeriodException if a rate plan period with the primary key
     *             could not be found
     */
    public static RatePlanPeriod findByPrimaryKey(RatePlanPeriodPK ratePlanPeriodPK)
            throws com.alepo.se.crm.rc.exception.NoSuchRatePlanPeriodException
    {
        return getPersistence().findByPrimaryKey(ratePlanPeriodPK);
    }


    /**
     * Returns the rate plan period with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ratePlanPeriodPK the primary key of the rate plan period
     * @return the rate plan period, or <code>null</code> if a rate plan period with the
     *         primary key could not be found
     */
    public static RatePlanPeriod fetchByPrimaryKey(RatePlanPeriodPK ratePlanPeriodPK)
    {
        return getPersistence().fetchByPrimaryKey(ratePlanPeriodPK);
    }


    /**
     * Returns all the rate plan periods.
     *
     * @return the rate plan periods
     */
    public static List<RatePlanPeriod> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @return the range of rate plan periods
     */
    public static List<RatePlanPeriod> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rate plan periods
     */
    public static List<RatePlanPeriod> findAll(int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the rate plan periods.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RatePlanPeriodModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rate plan periods
     * @param end the upper bound of the range of rate plan periods (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rate plan periods
     */
    public static List<RatePlanPeriod> findAll(int start, int end, OrderByComparator<RatePlanPeriod> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the rate plan periods from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of rate plan periods.
     *
     * @return the number of rate plan periods
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static RatePlanPeriodPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RatePlanPeriodPersistence, RatePlanPeriodPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RatePlanPeriodPersistence.class);
        ServiceTracker<RatePlanPeriodPersistence, RatePlanPeriodPersistence> serviceTracker = new ServiceTracker<RatePlanPeriodPersistence, RatePlanPeriodPersistence>(
                bundle.getBundleContext(), RatePlanPeriodPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}