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

import com.alepo.se.crm.reseller.model.AffiliateCommission;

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
 * The persistence utility for the affiliate commission service. This utility wraps
 * <code>com.alepo.se.crm.reseller.service.persistence.impl.AffiliateCommissionPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateCommissionPersistence
 * @generated
 */
public class AffiliateCommissionUtil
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
    public static void clearCache(AffiliateCommission affiliateCommission)
    {
        getPersistence().clearCache(affiliateCommission);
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
    public static Map<Serializable, AffiliateCommission> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AffiliateCommission> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AffiliateCommission> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AffiliateCommission> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AffiliateCommission update(AffiliateCommission affiliateCommission)
    {
        return getPersistence().update(affiliateCommission);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AffiliateCommission update(AffiliateCommission affiliateCommission, ServiceContext serviceContext)
    {
        return getPersistence().update(affiliateCommission, serviceContext);
    }


    /**
     * Returns all the affiliate commissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate commissions
     */
    public static List<AffiliateCommission> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of matching affiliate commissions
     */
    public static List<AffiliateCommission> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate commissions
     */
    public static List<AffiliateCommission> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate commissions
     */
    public static List<AffiliateCommission> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AffiliateCommission> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate commission
     * @throws NoSuchAffiliateCommissionException if a matching affiliate commission could
     *             not be found
     */
    public static AffiliateCommission findByCompanyId_First(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate commission, or <code>null</code> if a matching
     *         affiliate commission could not be found
     */
    public static AffiliateCommission fetchByCompanyId_First(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate commission
     * @throws NoSuchAffiliateCommissionException if a matching affiliate commission could
     *             not be found
     */
    public static AffiliateCommission findByCompanyId_Last(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate commission, or <code>null</code> if a matching
     *         affiliate commission could not be found
     */
    public static AffiliateCommission fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the affiliate commissions before and after the current affiliate commission
     * in the ordered set where companyId = &#63;.
     *
     * @param affiliateCommissionIndex the primary key of the current affiliate commission
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    public static AffiliateCommission[] findByCompanyId_PrevAndNext(long affiliateCommissionIndex, long companyId,
            OrderByComparator<AffiliateCommission> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException
    {
        return getPersistence().findByCompanyId_PrevAndNext(affiliateCommissionIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate commissions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of affiliate commissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate commissions
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the affiliate commission in the entity cache if it is enabled.
     *
     * @param affiliateCommission the affiliate commission
     */
    public static void cacheResult(AffiliateCommission affiliateCommission)
    {
        getPersistence().cacheResult(affiliateCommission);
    }


    /**
     * Caches the affiliate commissions in the entity cache if it is enabled.
     *
     * @param affiliateCommissions the affiliate commissions
     */
    public static void cacheResult(List<AffiliateCommission> affiliateCommissions)
    {
        getPersistence().cacheResult(affiliateCommissions);
    }


    /**
     * Creates a new affiliate commission with the primary key. Does not add the affiliate
     * commission to the database.
     *
     * @param affiliateCommissionIndex the primary key for the new affiliate commission
     * @return the new affiliate commission
     */
    public static AffiliateCommission create(long affiliateCommissionIndex)
    {
        return getPersistence().create(affiliateCommissionIndex);
    }


    /**
     * Removes the affiliate commission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission that was removed
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    public static AffiliateCommission remove(long affiliateCommissionIndex)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException
    {
        return getPersistence().remove(affiliateCommissionIndex);
    }


    public static AffiliateCommission updateImpl(AffiliateCommission affiliateCommission)
    {
        return getPersistence().updateImpl(affiliateCommission);
    }


    /**
     * Returns the affiliate commission with the primary key or throws a
     * <code>NoSuchAffiliateCommissionException</code> if it could not be found.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    public static AffiliateCommission findByPrimaryKey(long affiliateCommissionIndex)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException
    {
        return getPersistence().findByPrimaryKey(affiliateCommissionIndex);
    }


    /**
     * Returns the affiliate commission with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission, or <code>null</code> if a affiliate commission
     *         with the primary key could not be found
     */
    public static AffiliateCommission fetchByPrimaryKey(long affiliateCommissionIndex)
    {
        return getPersistence().fetchByPrimaryKey(affiliateCommissionIndex);
    }


    /**
     * Returns all the affiliate commissions.
     *
     * @return the affiliate commissions
     */
    public static List<AffiliateCommission> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of affiliate commissions
     */
    public static List<AffiliateCommission> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate commissions
     */
    public static List<AffiliateCommission> findAll(int start, int end, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate commissions
     */
    public static List<AffiliateCommission> findAll(int start, int end, OrderByComparator<AffiliateCommission> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the affiliate commissions from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of affiliate commissions.
     *
     * @return the number of affiliate commissions
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AffiliateCommissionPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AffiliateCommissionPersistence, AffiliateCommissionPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AffiliateCommissionPersistence.class);
        ServiceTracker<AffiliateCommissionPersistence, AffiliateCommissionPersistence> serviceTracker = new ServiceTracker<AffiliateCommissionPersistence, AffiliateCommissionPersistence>(
                bundle.getBundleContext(), AffiliateCommissionPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}