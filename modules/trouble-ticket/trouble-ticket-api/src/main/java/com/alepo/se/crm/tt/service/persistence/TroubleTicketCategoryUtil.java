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

import com.alepo.se.crm.tt.model.TroubleTicketCategory;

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
 * The persistence utility for the trouble ticket category service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TroubleTicketCategoryPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketCategoryPersistence
 * @generated
 */
public class TroubleTicketCategoryUtil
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
    public static void clearCache(TroubleTicketCategory troubleTicketCategory)
    {
        getPersistence().clearCache(troubleTicketCategory);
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
    public static Map<Serializable, TroubleTicketCategory> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TroubleTicketCategory> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TroubleTicketCategory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TroubleTicketCategory> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TroubleTicketCategory update(TroubleTicketCategory troubleTicketCategory)
    {
        return getPersistence().update(troubleTicketCategory);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TroubleTicketCategory update(TroubleTicketCategory troubleTicketCategory, ServiceContext serviceContext)
    {
        return getPersistence().update(troubleTicketCategory, serviceContext);
    }


    /**
     * Returns all the trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @return the matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId)
    {
        return getPersistence().findByTroubleTicketApplicableFor(ttApplicableFor, companyId);
    }


    /**
     * Returns a range of all the trouble ticket categories where ttApplicableFor = &#63;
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
     * include the default ORDER BY logic from
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end)
    {
        return getPersistence().findByTroubleTicketApplicableFor(ttApplicableFor, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where ttApplicableFor
     * = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().findByTroubleTicketApplicableFor(ttApplicableFor, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where ttApplicableFor
     * = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByTroubleTicketApplicableFor(String ttApplicableFor, long companyId, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByTroubleTicketApplicableFor(ttApplicableFor, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trouble ticket category in the ordered set where ttApplicableFor
     * = &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public static TroubleTicketCategory findByTroubleTicketApplicableFor_First(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByTroubleTicketApplicableFor_First(ttApplicableFor, companyId, orderByComparator);
    }


    /**
     * Returns the first trouble ticket category in the ordered set where ttApplicableFor
     * = &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public static TroubleTicketCategory fetchByTroubleTicketApplicableFor_First(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().fetchByTroubleTicketApplicableFor_First(ttApplicableFor, companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket category in the ordered set where ttApplicableFor =
     * &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public static TroubleTicketCategory findByTroubleTicketApplicableFor_Last(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByTroubleTicketApplicableFor_Last(ttApplicableFor, companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket category in the ordered set where ttApplicableFor =
     * &#63; and companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public static TroubleTicketCategory fetchByTroubleTicketApplicableFor_Last(String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().fetchByTroubleTicketApplicableFor_Last(ttApplicableFor, companyId, orderByComparator);
    }


    /**
     * Returns the trouble ticket categories before and after the current trouble ticket
     * category in the ordered set where ttApplicableFor = &#63; and companyId = &#63;.
     *
     * @param ttCategoryIndex the primary key of the current trouble ticket category
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public static TroubleTicketCategory[] findByTroubleTicketApplicableFor_PrevAndNext(long ttCategoryIndex, String ttApplicableFor, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByTroubleTicketApplicableFor_PrevAndNext(ttCategoryIndex, ttApplicableFor, companyId, orderByComparator);
    }


    /**
     * Removes all the trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63; from the database.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     */
    public static void removeByTroubleTicketApplicableFor(String ttApplicableFor, long companyId)
    {
        getPersistence().removeByTroubleTicketApplicableFor(ttApplicableFor, companyId);
    }


    /**
     * Returns the number of trouble ticket categories where ttApplicableFor = &#63; and
     * companyId = &#63;.
     *
     * @param ttApplicableFor the tt applicable for
     * @param companyId the company ID
     * @return the number of matching trouble ticket categories
     */
    public static int countByTroubleTicketApplicableFor(String ttApplicableFor, long companyId)
    {
        return getPersistence().countByTroubleTicketApplicableFor(ttApplicableFor, companyId);
    }


    /**
     * Returns all the trouble ticket categories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the trouble ticket categories where companyId = &#63;.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where companyId =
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories where companyId =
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket categories
     */
    public static List<TroubleTicketCategory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketCategory> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public static TroubleTicketCategory findByCompanyId_First(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public static TroubleTicketCategory fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a matching trouble ticket category
     *             could not be found
     */
    public static TroubleTicketCategory findByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket category in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket category, or <code>null</code> if a
     *         matching trouble ticket category could not be found
     */
    public static TroubleTicketCategory fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the trouble ticket categories before and after the current trouble ticket
     * category in the ordered set where companyId = &#63;.
     *
     * @param ttCategoryIndex the primary key of the current trouble ticket category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public static TroubleTicketCategory[] findByCompanyId_PrevAndNext(long ttCategoryIndex, long companyId,
            OrderByComparator<TroubleTicketCategory> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ttCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the trouble ticket categories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of trouble ticket categories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket categories
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the trouble ticket category in the entity cache if it is enabled.
     *
     * @param troubleTicketCategory the trouble ticket category
     */
    public static void cacheResult(TroubleTicketCategory troubleTicketCategory)
    {
        getPersistence().cacheResult(troubleTicketCategory);
    }


    /**
     * Caches the trouble ticket categories in the entity cache if it is enabled.
     *
     * @param troubleTicketCategories the trouble ticket categories
     */
    public static void cacheResult(List<TroubleTicketCategory> troubleTicketCategories)
    {
        getPersistence().cacheResult(troubleTicketCategories);
    }


    /**
     * Creates a new trouble ticket category with the primary key. Does not add the
     * trouble ticket category to the database.
     *
     * @param ttCategoryIndex the primary key for the new trouble ticket category
     * @return the new trouble ticket category
     */
    public static TroubleTicketCategory create(long ttCategoryIndex)
    {
        return getPersistence().create(ttCategoryIndex);
    }


    /**
     * Removes the trouble ticket category with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category that was removed
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public static TroubleTicketCategory remove(long ttCategoryIndex) throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().remove(ttCategoryIndex);
    }


    public static TroubleTicketCategory updateImpl(TroubleTicketCategory troubleTicketCategory)
    {
        return getPersistence().updateImpl(troubleTicketCategory);
    }


    /**
     * Returns the trouble ticket category with the primary key or throws a
     * <code>NoSuchTroubleTicketCategoryException</code> if it could not be found.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category
     * @throws NoSuchTroubleTicketCategoryException if a trouble ticket category with the
     *             primary key could not be found
     */
    public static TroubleTicketCategory findByPrimaryKey(long ttCategoryIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketCategoryException
    {
        return getPersistence().findByPrimaryKey(ttCategoryIndex);
    }


    /**
     * Returns the trouble ticket category with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param ttCategoryIndex the primary key of the trouble ticket category
     * @return the trouble ticket category, or <code>null</code> if a trouble ticket
     *         category with the primary key could not be found
     */
    public static TroubleTicketCategory fetchByPrimaryKey(long ttCategoryIndex)
    {
        return getPersistence().fetchByPrimaryKey(ttCategoryIndex);
    }


    /**
     * Returns all the trouble ticket categories.
     *
     * @return the trouble ticket categories
     */
    public static List<TroubleTicketCategory> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @return the range of trouble ticket categories
     */
    public static List<TroubleTicketCategory> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket categories
     */
    public static List<TroubleTicketCategory> findAll(int start, int end, OrderByComparator<TroubleTicketCategory> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket categories.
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
     * <code>TroubleTicketCategoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket categories
     * @param end the upper bound of the range of trouble ticket categories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket categories
     */
    public static List<TroubleTicketCategory> findAll(int start, int end, OrderByComparator<TroubleTicketCategory> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the trouble ticket categories from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of trouble ticket categories.
     *
     * @return the number of trouble ticket categories
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TroubleTicketCategoryPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TroubleTicketCategoryPersistence, TroubleTicketCategoryPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TroubleTicketCategoryPersistence.class);
        ServiceTracker<TroubleTicketCategoryPersistence, TroubleTicketCategoryPersistence> serviceTracker = new ServiceTracker<TroubleTicketCategoryPersistence, TroubleTicketCategoryPersistence>(
                bundle.getBundleContext(), TroubleTicketCategoryPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}