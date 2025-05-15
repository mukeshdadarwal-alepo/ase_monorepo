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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.model.BillsSections;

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
 * The persistence utility for the bills sections service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.BillsSectionsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BillsSectionsPersistence
 * @generated
 */
public class BillsSectionsUtil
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
    public static void clearCache(BillsSections billsSections)
    {
        getPersistence().clearCache(billsSections);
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
    public static Map<Serializable, BillsSections> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BillsSections> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BillsSections> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BillsSections> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BillsSections> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BillsSections update(BillsSections billsSections)
    {
        return getPersistence().update(billsSections);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BillsSections update(BillsSections billsSections, ServiceContext serviceContext)
    {
        return getPersistence().update(billsSections, serviceContext);
    }


    /**
     * Returns all the bills sectionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bills sectionses
     */
    public static List<BillsSections> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of matching bills sectionses
     */
    public static List<BillsSections> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bills sectionses
     */
    public static List<BillsSections> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillsSections> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bills sectionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bills sectionses
     */
    public static List<BillsSections> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillsSections> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills sections
     * @throws NoSuchBillsSectionsException if a matching bills sections could not be
     *             found
     */
    public static BillsSections findByCompanyId_First(long companyId, OrderByComparator<BillsSections> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills sections, or <code>null</code> if a matching bills
     *         sections could not be found
     */
    public static BillsSections fetchByCompanyId_First(long companyId, OrderByComparator<BillsSections> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills sections
     * @throws NoSuchBillsSectionsException if a matching bills sections could not be
     *             found
     */
    public static BillsSections findByCompanyId_Last(long companyId, OrderByComparator<BillsSections> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last bills sections in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills sections, or <code>null</code> if a matching bills
     *         sections could not be found
     */
    public static BillsSections fetchByCompanyId_Last(long companyId, OrderByComparator<BillsSections> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the bills sectionses before and after the current bills sections in the
     * ordered set where companyId = &#63;.
     *
     * @param billsSectionsPK the primary key of the current bills sections
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    public static BillsSections[] findByCompanyId_PrevAndNext(BillsSectionsPK billsSectionsPK, long companyId,
            OrderByComparator<BillsSections> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(billsSectionsPK, companyId, orderByComparator);
    }


    /**
     * Removes all the bills sectionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of bills sectionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bills sectionses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the bills sections in the entity cache if it is enabled.
     *
     * @param billsSections the bills sections
     */
    public static void cacheResult(BillsSections billsSections)
    {
        getPersistence().cacheResult(billsSections);
    }


    /**
     * Caches the bills sectionses in the entity cache if it is enabled.
     *
     * @param billsSectionses the bills sectionses
     */
    public static void cacheResult(List<BillsSections> billsSectionses)
    {
        getPersistence().cacheResult(billsSectionses);
    }


    /**
     * Creates a new bills sections with the primary key. Does not add the bills sections
     * to the database.
     *
     * @param billsSectionsPK the primary key for the new bills sections
     * @return the new bills sections
     */
    public static BillsSections create(BillsSectionsPK billsSectionsPK)
    {
        return getPersistence().create(billsSectionsPK);
    }


    /**
     * Removes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    public static BillsSections remove(BillsSectionsPK billsSectionsPK) throws com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException
    {
        return getPersistence().remove(billsSectionsPK);
    }


    public static BillsSections updateImpl(BillsSections billsSections)
    {
        return getPersistence().updateImpl(billsSections);
    }


    /**
     * Returns the bills sections with the primary key or throws a
     * <code>NoSuchBillsSectionsException</code> if it could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    public static BillsSections findByPrimaryKey(BillsSectionsPK billsSectionsPK)
            throws com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException
    {
        return getPersistence().findByPrimaryKey(billsSectionsPK);
    }


    /**
     * Returns the bills sections with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections, or <code>null</code> if a bills sections with the
     *         primary key could not be found
     */
    public static BillsSections fetchByPrimaryKey(BillsSectionsPK billsSectionsPK)
    {
        return getPersistence().fetchByPrimaryKey(billsSectionsPK);
    }


    /**
     * Returns all the bills sectionses.
     *
     * @return the bills sectionses
     */
    public static List<BillsSections> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of bills sectionses
     */
    public static List<BillsSections> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bills sectionses
     */
    public static List<BillsSections> findAll(int start, int end, OrderByComparator<BillsSections> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bills sectionses
     */
    public static List<BillsSections> findAll(int start, int end, OrderByComparator<BillsSections> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the bills sectionses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of bills sectionses.
     *
     * @return the number of bills sectionses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static BillsSectionsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BillsSectionsPersistence, BillsSectionsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BillsSectionsPersistence.class);
        ServiceTracker<BillsSectionsPersistence, BillsSectionsPersistence> serviceTracker = new ServiceTracker<BillsSectionsPersistence, BillsSectionsPersistence>(
                bundle.getBundleContext(), BillsSectionsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}