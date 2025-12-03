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
package com.alepo.se.crm.inventory.service.persistence;

import com.alepo.se.crm.inventory.model.AirtimeReversals;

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
 * The persistence utility for the airtime reversals service. This utility wraps
 * <code>com.alepo.se.crm.inventory.service.persistence.impl.AirtimeReversalsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeReversalsPersistence
 * @generated
 */
public class AirtimeReversalsUtil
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
    public static void clearCache(AirtimeReversals airtimeReversals)
    {
        getPersistence().clearCache(airtimeReversals);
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
    public static Map<Serializable, AirtimeReversals> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AirtimeReversals> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AirtimeReversals> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AirtimeReversals> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AirtimeReversals update(AirtimeReversals airtimeReversals)
    {
        return getPersistence().update(airtimeReversals);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AirtimeReversals update(AirtimeReversals airtimeReversals, ServiceContext serviceContext)
    {
        return getPersistence().update(airtimeReversals, serviceContext);
    }


    /**
     * Returns all the airtime reversalses where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching airtime reversalses
     */
    public static List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId)
    {
        return getPersistence().findByaffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns a range of all the airtime reversalses where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of matching airtime reversalses
     */
    public static List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end)
    {
        return getPersistence().findByaffiliateIndex(affiliateIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime reversalses
     */
    public static List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().findByaffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime reversalses
     */
    public static List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByaffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public static AirtimeReversals findByaffiliateIndex_First(long affiliateIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByaffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public static AirtimeReversals fetchByaffiliateIndex_First(long affiliateIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().fetchByaffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public static AirtimeReversals findByaffiliateIndex_Last(long affiliateIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByaffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public static AirtimeReversals fetchByaffiliateIndex_Last(long affiliateIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().fetchByaffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the airtime reversalses before and after the current airtime reversals in
     * the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param airtimeReversalIndex the primary key of the current airtime reversals
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public static AirtimeReversals[] findByaffiliateIndex_PrevAndNext(long airtimeReversalIndex, long affiliateIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByaffiliateIndex_PrevAndNext(airtimeReversalIndex, affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the airtime reversalses where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public static void removeByaffiliateIndex(long affiliateIndex, long companyId)
    {
        getPersistence().removeByaffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns the number of airtime reversalses where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    public static int countByaffiliateIndex(long affiliateIndex, long companyId)
    {
        return getPersistence().countByaffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or throws a <code>NoSuchAirtimeReversalsException</code> if it could not be
     * found.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public static AirtimeReversals findBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId);
    }


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the matching airtime reversals, or <code>null</code> if a matching airtime
     *         reversals could not be found
     */
    public static AirtimeReversals fetchBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId)
    {
        return getPersistence().fetchBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId);
    }


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime reversals, or <code>null</code> if a matching airtime
     *         reversals could not be found
     */
    public static AirtimeReversals fetchBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId, useFinderCache);
    }


    /**
     * Removes the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the airtime reversals that was removed
     */
    public static AirtimeReversals removeBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().removeBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId);
    }


    /**
     * Returns the number of airtime reversalses where dispatchOrderDetailIndex = &#63;
     * and companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    public static int countBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId)
    {
        return getPersistence().countBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId);
    }


    /**
     * Returns all the airtime reversalses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching airtime reversalses
     */
    public static List<AirtimeReversals> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of matching airtime reversalses
     */
    public static List<AirtimeReversals> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime reversalses
     */
    public static List<AirtimeReversals> findByCompanyId(long companyId, int start, int end, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime reversalses
     */
    public static List<AirtimeReversals> findByCompanyId(long companyId, int start, int end, OrderByComparator<AirtimeReversals> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public static AirtimeReversals findByCompanyId_First(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public static AirtimeReversals fetchByCompanyId_First(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    public static AirtimeReversals findByCompanyId_Last(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    public static AirtimeReversals fetchByCompanyId_Last(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the airtime reversalses before and after the current airtime reversals in
     * the ordered set where companyId = &#63;.
     *
     * @param airtimeReversalIndex the primary key of the current airtime reversals
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public static AirtimeReversals[] findByCompanyId_PrevAndNext(long airtimeReversalIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator) throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(airtimeReversalIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the airtime reversalses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of airtime reversalses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the airtime reversals in the entity cache if it is enabled.
     *
     * @param airtimeReversals the airtime reversals
     */
    public static void cacheResult(AirtimeReversals airtimeReversals)
    {
        getPersistence().cacheResult(airtimeReversals);
    }


    /**
     * Caches the airtime reversalses in the entity cache if it is enabled.
     *
     * @param airtimeReversalses the airtime reversalses
     */
    public static void cacheResult(List<AirtimeReversals> airtimeReversalses)
    {
        getPersistence().cacheResult(airtimeReversalses);
    }


    /**
     * Creates a new airtime reversals with the primary key. Does not add the airtime
     * reversals to the database.
     *
     * @param airtimeReversalIndex the primary key for the new airtime reversals
     * @return the new airtime reversals
     */
    public static AirtimeReversals create(long airtimeReversalIndex)
    {
        return getPersistence().create(airtimeReversalIndex);
    }


    /**
     * Removes the airtime reversals with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals that was removed
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public static AirtimeReversals remove(long airtimeReversalIndex) throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().remove(airtimeReversalIndex);
    }


    public static AirtimeReversals updateImpl(AirtimeReversals airtimeReversals)
    {
        return getPersistence().updateImpl(airtimeReversals);
    }


    /**
     * Returns the airtime reversals with the primary key or throws a
     * <code>NoSuchAirtimeReversalsException</code> if it could not be found.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    public static AirtimeReversals findByPrimaryKey(long airtimeReversalIndex)
            throws com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException
    {
        return getPersistence().findByPrimaryKey(airtimeReversalIndex);
    }


    /**
     * Returns the airtime reversals with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals, or <code>null</code> if a airtime reversals with the
     *         primary key could not be found
     */
    public static AirtimeReversals fetchByPrimaryKey(long airtimeReversalIndex)
    {
        return getPersistence().fetchByPrimaryKey(airtimeReversalIndex);
    }


    /**
     * Returns all the airtime reversalses.
     *
     * @return the airtime reversalses
     */
    public static List<AirtimeReversals> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of airtime reversalses
     */
    public static List<AirtimeReversals> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime reversalses
     */
    public static List<AirtimeReversals> findAll(int start, int end, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime reversalses
     */
    public static List<AirtimeReversals> findAll(int start, int end, OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the airtime reversalses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of airtime reversalses.
     *
     * @return the number of airtime reversalses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AirtimeReversalsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AirtimeReversalsPersistence, AirtimeReversalsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AirtimeReversalsPersistence.class);
        ServiceTracker<AirtimeReversalsPersistence, AirtimeReversalsPersistence> serviceTracker = new ServiceTracker<AirtimeReversalsPersistence, AirtimeReversalsPersistence>(
                bundle.getBundleContext(), AirtimeReversalsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}