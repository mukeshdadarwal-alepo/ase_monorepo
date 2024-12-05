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

import com.alepo.se.crm.pc.model.DiscountPolicies;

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
 * The persistence utility for the discount policies service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.DiscountPoliciesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see DiscountPoliciesPersistence
 * @generated
 */
public class DiscountPoliciesUtil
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
    public static void clearCache(DiscountPolicies discountPolicies)
    {
        getPersistence().clearCache(discountPolicies);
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
    public static Map<Serializable, DiscountPolicies> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<DiscountPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<DiscountPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<DiscountPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static DiscountPolicies update(DiscountPolicies discountPolicies)
    {
        return getPersistence().update(discountPolicies);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static DiscountPolicies update(DiscountPolicies discountPolicies, ServiceContext serviceContext)
    {
        return getPersistence().update(discountPolicies, serviceContext);
    }


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or throws a <code>NoSuchDiscountPoliciesException</code> if it could not be
     * found.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public static DiscountPolicies findBydiscountPolicyName(String discountPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().findBydiscountPolicyName(discountPolicyName, companyId);
    }


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public static DiscountPolicies fetchBydiscountPolicyName(String discountPolicyName, long companyId)
    {
        return getPersistence().fetchBydiscountPolicyName(discountPolicyName, companyId);
    }


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public static DiscountPolicies fetchBydiscountPolicyName(String discountPolicyName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBydiscountPolicyName(discountPolicyName, companyId, useFinderCache);
    }


    /**
     * Removes the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the discount policies that was removed
     */
    public static DiscountPolicies removeBydiscountPolicyName(String discountPolicyName, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().removeBydiscountPolicyName(discountPolicyName, companyId);
    }


    /**
     * Returns the number of discount policieses where discountPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    public static int countBydiscountPolicyName(String discountPolicyName, long companyId)
    {
        return getPersistence().countBydiscountPolicyName(discountPolicyName, companyId);
    }


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * throws a <code>NoSuchDiscountPoliciesException</code> if it could not be found.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public static DiscountPolicies findBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().findBydiscountPoliciesByNoOfRentals(noOfRentals, companyId);
    }


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public static DiscountPolicies fetchBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId)
    {
        return getPersistence().fetchBydiscountPoliciesByNoOfRentals(noOfRentals, companyId);
    }


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    public static DiscountPolicies fetchBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBydiscountPoliciesByNoOfRentals(noOfRentals, companyId, useFinderCache);
    }


    /**
     * Removes the discount policies where noOfRentals = &#63; and companyId = &#63; from
     * the database.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the discount policies that was removed
     */
    public static DiscountPolicies removeBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().removeBydiscountPoliciesByNoOfRentals(noOfRentals, companyId);
    }


    /**
     * Returns the number of discount policieses where noOfRentals = &#63; and companyId =
     * &#63;.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    public static int countBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId)
    {
        return getPersistence().countBydiscountPoliciesByNoOfRentals(noOfRentals, companyId);
    }


    /**
     * Returns all the discount policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching discount policieses
     */
    public static List<DiscountPolicies> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of matching discount policieses
     */
    public static List<DiscountPolicies> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching discount policieses
     */
    public static List<DiscountPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching discount policieses
     */
    public static List<DiscountPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<DiscountPolicies> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public static DiscountPolicies findByCompanyId_First(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching discount policies, or <code>null</code> if a matching
     *         discount policies could not be found
     */
    public static DiscountPolicies fetchByCompanyId_First(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    public static DiscountPolicies findByCompanyId_Last(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching discount policies, or <code>null</code> if a matching
     *         discount policies could not be found
     */
    public static DiscountPolicies fetchByCompanyId_Last(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the discount policieses before and after the current discount policies in
     * the ordered set where companyId = &#63;.
     *
     * @param discountPolicyIndex the primary key of the current discount policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    public static DiscountPolicies[] findByCompanyId_PrevAndNext(long discountPolicyIndex, long companyId,
            OrderByComparator<DiscountPolicies> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(discountPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the discount policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of discount policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the discount policies in the entity cache if it is enabled.
     *
     * @param discountPolicies the discount policies
     */
    public static void cacheResult(DiscountPolicies discountPolicies)
    {
        getPersistence().cacheResult(discountPolicies);
    }


    /**
     * Caches the discount policieses in the entity cache if it is enabled.
     *
     * @param discountPolicieses the discount policieses
     */
    public static void cacheResult(List<DiscountPolicies> discountPolicieses)
    {
        getPersistence().cacheResult(discountPolicieses);
    }


    /**
     * Creates a new discount policies with the primary key. Does not add the discount
     * policies to the database.
     *
     * @param discountPolicyIndex the primary key for the new discount policies
     * @return the new discount policies
     */
    public static DiscountPolicies create(long discountPolicyIndex)
    {
        return getPersistence().create(discountPolicyIndex);
    }


    /**
     * Removes the discount policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies that was removed
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    public static DiscountPolicies remove(long discountPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().remove(discountPolicyIndex);
    }


    public static DiscountPolicies updateImpl(DiscountPolicies discountPolicies)
    {
        return getPersistence().updateImpl(discountPolicies);
    }


    /**
     * Returns the discount policies with the primary key or throws a
     * <code>NoSuchDiscountPoliciesException</code> if it could not be found.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    public static DiscountPolicies findByPrimaryKey(long discountPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException
    {
        return getPersistence().findByPrimaryKey(discountPolicyIndex);
    }


    /**
     * Returns the discount policies with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies, or <code>null</code> if a discount policies with the
     *         primary key could not be found
     */
    public static DiscountPolicies fetchByPrimaryKey(long discountPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(discountPolicyIndex);
    }


    /**
     * Returns all the discount policieses.
     *
     * @return the discount policieses
     */
    public static List<DiscountPolicies> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of discount policieses
     */
    public static List<DiscountPolicies> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of discount policieses
     */
    public static List<DiscountPolicies> findAll(int start, int end, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of discount policieses
     */
    public static List<DiscountPolicies> findAll(int start, int end, OrderByComparator<DiscountPolicies> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the discount policieses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of discount policieses.
     *
     * @return the number of discount policieses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static DiscountPoliciesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<DiscountPoliciesPersistence, DiscountPoliciesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(DiscountPoliciesPersistence.class);
        ServiceTracker<DiscountPoliciesPersistence, DiscountPoliciesPersistence> serviceTracker = new ServiceTracker<DiscountPoliciesPersistence, DiscountPoliciesPersistence>(
                bundle.getBundleContext(), DiscountPoliciesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}