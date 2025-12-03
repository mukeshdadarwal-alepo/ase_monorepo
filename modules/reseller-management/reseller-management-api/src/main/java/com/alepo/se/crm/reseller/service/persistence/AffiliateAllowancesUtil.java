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
package com.alepo.se.crm.reseller.service.persistence;

import com.alepo.se.crm.reseller.model.AffiliateAllowances;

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
 * The persistence utility for the affiliate allowances service. This utility wraps
 * <code>com.alepo.se.crm.reseller.service.persistence.impl.AffiliateAllowancesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowancesPersistence
 * @generated
 */
public class AffiliateAllowancesUtil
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
    public static void clearCache(AffiliateAllowances affiliateAllowances)
    {
        getPersistence().clearCache(affiliateAllowances);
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
    public static Map<Serializable, AffiliateAllowances> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AffiliateAllowances> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AffiliateAllowances> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AffiliateAllowances> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AffiliateAllowances update(AffiliateAllowances affiliateAllowances)
    {
        return getPersistence().update(affiliateAllowances);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AffiliateAllowances update(AffiliateAllowances affiliateAllowances, ServiceContext serviceContext)
    {
        return getPersistence().update(affiliateAllowances, serviceContext);
    }


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchAffiliateAllowancesException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public static AffiliateAllowances findByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public static AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
    {
        return getPersistence().fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public static AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId,
            boolean useFinderCache)
    {
        return getPersistence().fetchByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the affiliate allowances that was removed
     */
    public static AffiliateAllowances removeByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().removeByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns the number of affiliate allowanceses where affiliateIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    public static int countByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
    {
        return getPersistence().countByAffiliateIndexAndBankTypeIndex(affiliateIndex, bankTypeIndex, companyId);
    }


    /**
     * Returns all the affiliate allowanceses where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns a range of all the affiliate allowanceses where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByAffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public static AffiliateAllowances findByAffiliateIndex_First(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByAffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public static AffiliateAllowances fetchByAffiliateIndex_First(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().fetchByAffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public static AffiliateAllowances findByAffiliateIndex_Last(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByAffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public static AffiliateAllowances fetchByAffiliateIndex_Last(Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().fetchByAffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate allowanceses before and after the current affiliate
     * allowances in the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current affiliate allowances
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public static AffiliateAllowances[] findByAffiliateIndex_PrevAndNext(long bankInstanceIndex, Long affiliateIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByAffiliateIndex_PrevAndNext(bankInstanceIndex, affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate allowanceses where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public static void removeByAffiliateIndex(Long affiliateIndex, long companyId)
    {
        getPersistence().removeByAffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns the number of affiliate allowanceses where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    public static int countByAffiliateIndex(Long affiliateIndex, long companyId)
    {
        return getPersistence().countByAffiliateIndex(affiliateIndex, companyId);
    }


    /**
     * Returns all the affiliate allowanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate allowanceses
     */
    public static List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public static AffiliateAllowances findByCompanyId_First(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public static AffiliateAllowances fetchByCompanyId_First(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public static AffiliateAllowances findByCompanyId_Last(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public static AffiliateAllowances fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the affiliate allowanceses before and after the current affiliate
     * allowances in the ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current affiliate allowances
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public static AffiliateAllowances[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            OrderByComparator<AffiliateAllowances> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(bankInstanceIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate allowanceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of affiliate allowanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the affiliate allowances in the entity cache if it is enabled.
     *
     * @param affiliateAllowances the affiliate allowances
     */
    public static void cacheResult(AffiliateAllowances affiliateAllowances)
    {
        getPersistence().cacheResult(affiliateAllowances);
    }


    /**
     * Caches the affiliate allowanceses in the entity cache if it is enabled.
     *
     * @param affiliateAllowanceses the affiliate allowanceses
     */
    public static void cacheResult(List<AffiliateAllowances> affiliateAllowanceses)
    {
        getPersistence().cacheResult(affiliateAllowanceses);
    }


    /**
     * Creates a new affiliate allowances with the primary key. Does not add the affiliate
     * allowances to the database.
     *
     * @param bankInstanceIndex the primary key for the new affiliate allowances
     * @return the new affiliate allowances
     */
    public static AffiliateAllowances create(long bankInstanceIndex)
    {
        return getPersistence().create(bankInstanceIndex);
    }


    /**
     * Removes the affiliate allowances with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances that was removed
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public static AffiliateAllowances remove(long bankInstanceIndex) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().remove(bankInstanceIndex);
    }


    public static AffiliateAllowances updateImpl(AffiliateAllowances affiliateAllowances)
    {
        return getPersistence().updateImpl(affiliateAllowances);
    }


    /**
     * Returns the affiliate allowances with the primary key or throws a
     * <code>NoSuchAffiliateAllowancesException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public static AffiliateAllowances findByPrimaryKey(long bankInstanceIndex)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException
    {
        return getPersistence().findByPrimaryKey(bankInstanceIndex);
    }


    /**
     * Returns the affiliate allowances with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances, or <code>null</code> if a affiliate allowances
     *         with the primary key could not be found
     */
    public static AffiliateAllowances fetchByPrimaryKey(long bankInstanceIndex)
    {
        return getPersistence().fetchByPrimaryKey(bankInstanceIndex);
    }


    /**
     * Returns all the affiliate allowanceses.
     *
     * @return the affiliate allowanceses
     */
    public static List<AffiliateAllowances> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of affiliate allowanceses
     */
    public static List<AffiliateAllowances> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate allowanceses
     */
    public static List<AffiliateAllowances> findAll(int start, int end, OrderByComparator<AffiliateAllowances> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate allowanceses
     */
    public static List<AffiliateAllowances> findAll(int start, int end, OrderByComparator<AffiliateAllowances> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the affiliate allowanceses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of affiliate allowanceses.
     *
     * @return the number of affiliate allowanceses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AffiliateAllowancesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AffiliateAllowancesPersistence, AffiliateAllowancesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AffiliateAllowancesPersistence.class);
        ServiceTracker<AffiliateAllowancesPersistence, AffiliateAllowancesPersistence> serviceTracker = new ServiceTracker<AffiliateAllowancesPersistence, AffiliateAllowancesPersistence>(
                bundle.getBundleContext(), AffiliateAllowancesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}