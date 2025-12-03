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

import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;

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
 * The persistence utility for the trouble ticket subcategory service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TroubleTicketSubcategoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketSubcategoryPersistence
 * @generated
 */
public class TroubleTicketSubcategoryUtil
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
    public static void clearCache(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        getPersistence().clearCache(troubleTicketSubcategory);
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
    public static Map<Serializable, TroubleTicketSubcategory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TroubleTicketSubcategory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TroubleTicketSubcategory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TroubleTicketSubcategory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TroubleTicketSubcategory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TroubleTicketSubcategory update(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        return getPersistence().update(troubleTicketSubcategory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TroubleTicketSubcategory update(TroubleTicketSubcategory troubleTicketSubcategory, ServiceContext serviceContext)
    {
        return getPersistence().update(troubleTicketSubcategory, serviceContext);
    }


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTroubleTicketSubcategoryException</code> if it could not be found.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    public static TroubleTicketSubcategory findByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().findByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex, companyId);
    }


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the matching trouble ticket subcategory, or <code>null</code> if a matching
     *         trouble ticket subcategory could not be found
     */
    public static TroubleTicketSubcategory fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId)
    {
        return getPersistence().fetchByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex, companyId);
    }


    /**
     * Returns the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching trouble ticket subcategory, or <code>null</code> if a matching
     *         trouble ticket subcategory could not be found
     */
    public static TroubleTicketSubcategory fetchByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex, companyId, useFinderCache);
    }


    /**
     * Removes the trouble ticket subcategory where ttSubcategoryName = &#63; and
     * ttCategoryIndex = &#63; and companyId = &#63; from the database.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the trouble ticket subcategory that was removed
     */
    public static TroubleTicketSubcategory removeByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex,
            long companyId) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().removeByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex, companyId);
    }


    /**
     * Returns the number of trouble ticket subcategories where ttSubcategoryName = &#63;
     * and ttCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param ttSubcategoryName the tt subcategory name
     * @param ttCategoryIndex the tt category index
     * @param companyId the company ID
     * @return the number of matching trouble ticket subcategories
     */
    public static int countByTroubleTicketSubcategoryNameAndCategoryIndex(String ttSubcategoryName, long ttCategoryIndex, long companyId)
    {
        return getPersistence().countByTroubleTicketSubcategoryNameAndCategoryIndex(ttSubcategoryName, ttCategoryIndex, companyId);
    }


    /**
     * Returns all the trouble ticket subcategories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the trouble ticket subcategories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @return the range of matching trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket subcategories where companyId =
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
     * include the default ORDER BY logic from
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketSubcategory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket subcategories where companyId =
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
     * include the default ORDER BY logic from
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketSubcategory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    public static TroubleTicketSubcategory findByCompanyId_First(long companyId, OrderByComparator<TroubleTicketSubcategory> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket subcategory, or <code>null</code> if a
     *         matching trouble ticket subcategory could not be found
     */
    public static TroubleTicketSubcategory fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTicketSubcategory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a matching trouble ticket
     *             subcategory could not be found
     */
    public static TroubleTicketSubcategory findByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketSubcategory> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket subcategory in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket subcategory, or <code>null</code> if a
     *         matching trouble ticket subcategory could not be found
     */
    public static TroubleTicketSubcategory fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketSubcategory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the trouble ticket subcategories before and after the current trouble
     * ticket subcategory in the ordered set where companyId = &#63;.
     *
     * @param ttSubcategoryIndex the primary key of the current trouble ticket subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    public static TroubleTicketSubcategory[] findByCompanyId_PrevAndNext(long ttSubcategoryIndex, long companyId,
            OrderByComparator<TroubleTicketSubcategory> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ttSubcategoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the trouble ticket subcategories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of trouble ticket subcategories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket subcategories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the trouble ticket subcategory in the entity cache if it is enabled.
     *
     * @param troubleTicketSubcategory the trouble ticket subcategory
     */
    public static void cacheResult(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        getPersistence().cacheResult(troubleTicketSubcategory);
    }


    /**
     * Caches the trouble ticket subcategories in the entity cache if it is enabled.
     *
     * @param troubleTicketSubcategories the trouble ticket subcategories
     */
    public static void cacheResult(List<TroubleTicketSubcategory> troubleTicketSubcategories)
    {
        getPersistence().cacheResult(troubleTicketSubcategories);
    }


    /**
     * Creates a new trouble ticket subcategory with the primary key. Does not add the
     * trouble ticket subcategory to the database.
     *
     * @param ttSubcategoryIndex the primary key for the new trouble ticket subcategory
     * @return the new trouble ticket subcategory
     */
    public static TroubleTicketSubcategory create(long ttSubcategoryIndex)
    {
        return getPersistence().create(ttSubcategoryIndex);
    }


    /**
     * Removes the trouble ticket subcategory with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory that was removed
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    public static TroubleTicketSubcategory remove(long ttSubcategoryIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().remove(ttSubcategoryIndex);
    }


    public static TroubleTicketSubcategory updateImpl(TroubleTicketSubcategory troubleTicketSubcategory)
    {
        return getPersistence().updateImpl(troubleTicketSubcategory);
    }


    /**
     * Returns the trouble ticket subcategory with the primary key or throws a
     * <code>NoSuchTroubleTicketSubcategoryException</code> if it could not be found.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory
     * @throws NoSuchTroubleTicketSubcategoryException if a trouble ticket subcategory
     *             with the primary key could not be found
     */
    public static TroubleTicketSubcategory findByPrimaryKey(long ttSubcategoryIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketSubcategoryException
    {
        return getPersistence().findByPrimaryKey(ttSubcategoryIndex);
    }


    /**
     * Returns the trouble ticket subcategory with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param ttSubcategoryIndex the primary key of the trouble ticket subcategory
     * @return the trouble ticket subcategory, or <code>null</code> if a trouble ticket
     *         subcategory with the primary key could not be found
     */
    public static TroubleTicketSubcategory fetchByPrimaryKey(long ttSubcategoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(ttSubcategoryIndex);
    }


    /**
     * Returns all the trouble ticket subcategories.
     *
     * @return the trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the trouble ticket subcategories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @return the range of trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket subcategories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findAll(int start, int end, OrderByComparator<TroubleTicketSubcategory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket subcategories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>TroubleTicketSubcategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket subcategories
     * @param end the upper bound of the range of trouble ticket subcategories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket subcategories
     */
    public static List<TroubleTicketSubcategory> findAll(int start, int end, OrderByComparator<TroubleTicketSubcategory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the trouble ticket subcategories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of trouble ticket subcategories.
     *
     * @return the number of trouble ticket subcategories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TroubleTicketSubcategoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TroubleTicketSubcategoryPersistence, TroubleTicketSubcategoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TroubleTicketSubcategoryPersistence.class);
        ServiceTracker<TroubleTicketSubcategoryPersistence, TroubleTicketSubcategoryPersistence> serviceTracker = new ServiceTracker<TroubleTicketSubcategoryPersistence, TroubleTicketSubcategoryPersistence>(
                bundle.getBundleContext(), TroubleTicketSubcategoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}