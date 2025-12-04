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

import com.alepo.se.crm.pc.model.TaxTypesExtended;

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
 * The persistence utility for the tax types extended service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.TaxTypesExtendedPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TaxTypesExtendedPersistence
 * @generated
 */
public class TaxTypesExtendedUtil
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
    public static void clearCache(TaxTypesExtended taxTypesExtended)
    {
        getPersistence().clearCache(taxTypesExtended);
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
    public static Map<Serializable, TaxTypesExtended> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TaxTypesExtended> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TaxTypesExtended> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TaxTypesExtended> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TaxTypesExtended update(TaxTypesExtended taxTypesExtended)
    {
        return getPersistence().update(taxTypesExtended);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TaxTypesExtended update(TaxTypesExtended taxTypesExtended, ServiceContext serviceContext)
    {
        return getPersistence().update(taxTypesExtended, serviceContext);
    }


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; and companyId = &#63; or
     * throws a <code>NoSuchTaxTypesExtendedException</code> if it could not be found.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    public static TaxTypesExtended findByTaxTypeIndex(long taxTypeIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().findByTaxTypeIndex(taxTypeIndex, companyId);
    }


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the matching tax types extended, or <code>null</code> if a matching tax
     *         types extended could not be found
     */
    public static TaxTypesExtended fetchByTaxTypeIndex(long taxTypeIndex, long companyId)
    {
        return getPersistence().fetchByTaxTypeIndex(taxTypeIndex, companyId);
    }


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tax types extended, or <code>null</code> if a matching tax
     *         types extended could not be found
     */
    public static TaxTypesExtended fetchByTaxTypeIndex(long taxTypeIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByTaxTypeIndex(taxTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the tax types extended where taxTypeIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the tax types extended that was removed
     */
    public static TaxTypesExtended removeByTaxTypeIndex(long taxTypeIndex, long companyId)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().removeByTaxTypeIndex(taxTypeIndex, companyId);
    }


    /**
     * Returns the number of tax types extendeds where taxTypeIndex = &#63; and companyId
     * = &#63;.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the number of matching tax types extendeds
     */
    public static int countByTaxTypeIndex(long taxTypeIndex, long companyId)
    {
        return getPersistence().countByTaxTypeIndex(taxTypeIndex, companyId);
    }


    /**
     * Returns all the tax types extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tax types extendeds
     */
    public static List<TaxTypesExtended> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the tax types extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @return the range of matching tax types extendeds
     */
    public static List<TaxTypesExtended> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tax types extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tax types extendeds
     */
    public static List<TaxTypesExtended> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tax types extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tax types extendeds
     */
    public static List<TaxTypesExtended> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    public static TaxTypesExtended findByCompanyId_First(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types extended, or <code>null</code> if a matching
     *         tax types extended could not be found
     */
    public static TaxTypesExtended fetchByCompanyId_First(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    public static TaxTypesExtended findByCompanyId_Last(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types extended, or <code>null</code> if a matching
     *         tax types extended could not be found
     */
    public static TaxTypesExtended fetchByCompanyId_Last(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the tax types extendeds before and after the current tax types extended in
     * the ordered set where companyId = &#63;.
     *
     * @param taxTypeExtendedIndex the primary key of the current tax types extended
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tax types extended
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    public static TaxTypesExtended[] findByCompanyId_PrevAndNext(long taxTypeExtendedIndex, long companyId,
            OrderByComparator<TaxTypesExtended> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().findByCompanyId_PrevAndNext(taxTypeExtendedIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tax types extendeds where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tax types extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tax types extendeds
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tax types extended in the entity cache if it is enabled.
     *
     * @param taxTypesExtended the tax types extended
     */
    public static void cacheResult(TaxTypesExtended taxTypesExtended)
    {
        getPersistence().cacheResult(taxTypesExtended);
    }


    /**
     * Caches the tax types extendeds in the entity cache if it is enabled.
     *
     * @param taxTypesExtendeds the tax types extendeds
     */
    public static void cacheResult(List<TaxTypesExtended> taxTypesExtendeds)
    {
        getPersistence().cacheResult(taxTypesExtendeds);
    }


    /**
     * Creates a new tax types extended with the primary key. Does not add the tax types
     * extended to the database.
     *
     * @param taxTypeExtendedIndex the primary key for the new tax types extended
     * @return the new tax types extended
     */
    public static TaxTypesExtended create(long taxTypeExtendedIndex)
    {
        return getPersistence().create(taxTypeExtendedIndex);
    }


    /**
     * Removes the tax types extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended that was removed
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    public static TaxTypesExtended remove(long taxTypeExtendedIndex) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().remove(taxTypeExtendedIndex);
    }


    public static TaxTypesExtended updateImpl(TaxTypesExtended taxTypesExtended)
    {
        return getPersistence().updateImpl(taxTypesExtended);
    }


    /**
     * Returns the tax types extended with the primary key or throws a
     * <code>NoSuchTaxTypesExtendedException</code> if it could not be found.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    public static TaxTypesExtended findByPrimaryKey(long taxTypeExtendedIndex) throws com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException
    {
        return getPersistence().findByPrimaryKey(taxTypeExtendedIndex);
    }


    /**
     * Returns the tax types extended with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended, or <code>null</code> if a tax types extended with
     *         the primary key could not be found
     */
    public static TaxTypesExtended fetchByPrimaryKey(long taxTypeExtendedIndex)
    {
        return getPersistence().fetchByPrimaryKey(taxTypeExtendedIndex);
    }


    /**
     * Returns all the tax types extendeds.
     *
     * @return the tax types extendeds
     */
    public static List<TaxTypesExtended> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @return the range of tax types extendeds
     */
    public static List<TaxTypesExtended> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tax types extendeds
     */
    public static List<TaxTypesExtended> findAll(int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tax types extendeds
     */
    public static List<TaxTypesExtended> findAll(int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tax types extendeds from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tax types extendeds.
     *
     * @return the number of tax types extendeds
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TaxTypesExtendedPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TaxTypesExtendedPersistence, TaxTypesExtendedPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TaxTypesExtendedPersistence.class);
        ServiceTracker<TaxTypesExtendedPersistence, TaxTypesExtendedPersistence> serviceTracker = new ServiceTracker<TaxTypesExtendedPersistence, TaxTypesExtendedPersistence>(
                bundle.getBundleContext(), TaxTypesExtendedPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}