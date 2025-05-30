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

import com.alepo.se.crm.pc.model.TaxTypes;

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
 * The persistence utility for the tax types service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.TaxTypesPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesPersistence
 * @generated
 */
public class TaxTypesUtil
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
    public static void clearCache(TaxTypes taxTypes)
    {
        getPersistence().clearCache(taxTypes);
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
    public static Map<Serializable, TaxTypes> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TaxTypes> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TaxTypes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TaxTypes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<TaxTypes> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TaxTypes update(TaxTypes taxTypes)
    {
        return getPersistence().update(taxTypes);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TaxTypes update(TaxTypes taxTypes, ServiceContext serviceContext)
    {
        return getPersistence().update(taxTypes, serviceContext);
    }


    /**
     * Returns the tax types where name = &#63; and companyId = &#63; or throws a
     * <code>NoSuchTaxTypesException</code> if it could not be found.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    public static TaxTypes findByName(String name, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().findByName(name, companyId);
    }


    /**
     * Returns the tax types where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching tax types, or <code>null</code> if a matching tax types could
     *         not be found
     */
    public static TaxTypes fetchByName(String name, long companyId)
    {
        return getPersistence().fetchByName(name, companyId);
    }


    /**
     * Returns the tax types where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tax types, or <code>null</code> if a matching tax types could
     *         not be found
     */
    public static TaxTypes fetchByName(String name, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByName(name, companyId, useFinderCache);
    }


    /**
     * Removes the tax types where name = &#63; and companyId = &#63; from the database.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the tax types that was removed
     */
    public static TaxTypes removeByName(String name, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().removeByName(name, companyId);
    }


    /**
     * Returns the number of tax typeses where name = &#63; and companyId = &#63;.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the number of matching tax typeses
     */
    public static int countByName(String name, long companyId)
    {
        return getPersistence().countByName(name, companyId);
    }


    /**
     * Returns all the tax typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tax typeses
     */
    public static List<TaxTypes> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the tax typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @return the range of matching tax typeses
     */
    public static List<TaxTypes> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tax typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tax typeses
     */
    public static List<TaxTypes> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypes> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tax typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tax typeses
     */
    public static List<TaxTypes> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypes> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    public static TaxTypes findByCompanyId_First(long companyId, OrderByComparator<TaxTypes> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types, or <code>null</code> if a matching tax types
     *         could not be found
     */
    public static TaxTypes fetchByCompanyId_First(long companyId, OrderByComparator<TaxTypes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types
     * @throws NoSuchTaxTypesException if a matching tax types could not be found
     */
    public static TaxTypes findByCompanyId_Last(long companyId, OrderByComparator<TaxTypes> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tax types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types, or <code>null</code> if a matching tax types
     *         could not be found
     */
    public static TaxTypes fetchByCompanyId_Last(long companyId, OrderByComparator<TaxTypes> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the tax typeses before and after the current tax types in the ordered set
     * where companyId = &#63;.
     *
     * @param taxTypeIndex the primary key of the current tax types
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tax types
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    public static TaxTypes[] findByCompanyId_PrevAndNext(long taxTypeIndex, long companyId, OrderByComparator<TaxTypes> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(taxTypeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tax typeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tax typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tax typeses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tax types in the entity cache if it is enabled.
     *
     * @param taxTypes the tax types
     */
    public static void cacheResult(TaxTypes taxTypes)
    {
        getPersistence().cacheResult(taxTypes);
    }


    /**
     * Caches the tax typeses in the entity cache if it is enabled.
     *
     * @param taxTypeses the tax typeses
     */
    public static void cacheResult(List<TaxTypes> taxTypeses)
    {
        getPersistence().cacheResult(taxTypeses);
    }


    /**
     * Creates a new tax types with the primary key. Does not add the tax types to the
     * database.
     *
     * @param taxTypeIndex the primary key for the new tax types
     * @return the new tax types
     */
    public static TaxTypes create(long taxTypeIndex)
    {
        return getPersistence().create(taxTypeIndex);
    }


    /**
     * Removes the tax types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types that was removed
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    public static TaxTypes remove(long taxTypeIndex) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().remove(taxTypeIndex);
    }


    public static TaxTypes updateImpl(TaxTypes taxTypes)
    {
        return getPersistence().updateImpl(taxTypes);
    }


    /**
     * Returns the tax types with the primary key or throws a
     * <code>NoSuchTaxTypesException</code> if it could not be found.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types
     * @throws NoSuchTaxTypesException if a tax types with the primary key could not be
     *             found
     */
    public static TaxTypes findByPrimaryKey(long taxTypeIndex) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesException
    {
        return getPersistence().findByPrimaryKey(taxTypeIndex);
    }


    /**
     * Returns the tax types with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param taxTypeIndex the primary key of the tax types
     * @return the tax types, or <code>null</code> if a tax types with the primary key
     *         could not be found
     */
    public static TaxTypes fetchByPrimaryKey(long taxTypeIndex)
    {
        return getPersistence().fetchByPrimaryKey(taxTypeIndex);
    }


    /**
     * Returns all the tax typeses.
     *
     * @return the tax typeses
     */
    public static List<TaxTypes> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @return the range of tax typeses
     */
    public static List<TaxTypes> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tax typeses
     */
    public static List<TaxTypes> findAll(int start, int end, OrderByComparator<TaxTypes> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tax typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax typeses
     * @param end the upper bound of the range of tax typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tax typeses
     */
    public static List<TaxTypes> findAll(int start, int end, OrderByComparator<TaxTypes> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tax typeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tax typeses.
     *
     * @return the number of tax typeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TaxTypesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TaxTypesPersistence, TaxTypesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TaxTypesPersistence.class);
        ServiceTracker<TaxTypesPersistence, TaxTypesPersistence> serviceTracker = new ServiceTracker<TaxTypesPersistence, TaxTypesPersistence>(
                bundle.getBundleContext(), TaxTypesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}