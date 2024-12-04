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

import com.alepo.se.crm.rc.model.TieredTariff;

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
 * The persistence utility for the tiered tariff service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.TieredTariffPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffPersistence
 * @generated
 */
public class TieredTariffUtil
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
    public static void clearCache(TieredTariff tieredTariff)
    {
        getPersistence().clearCache(tieredTariff);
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
    public static Map<Serializable, TieredTariff> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TieredTariff> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TieredTariff> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TieredTariff> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TieredTariff> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TieredTariff update(TieredTariff tieredTariff)
    {
        return getPersistence().update(tieredTariff);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TieredTariff update(TieredTariff tieredTariff, ServiceContext serviceContext)
    {
        return getPersistence().update(tieredTariff, serviceContext);
    }


    /**
     * Returns all the tiered tariffs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tiered tariffs
     */
    public static List<TieredTariff> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of matching tiered tariffs
     */
    public static List<TieredTariff> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tiered tariffs
     */
    public static List<TieredTariff> findByCompanyId(long companyId, int start, int end, OrderByComparator<TieredTariff> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tiered tariffs
     */
    public static List<TieredTariff> findByCompanyId(long companyId, int start, int end, OrderByComparator<TieredTariff> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff
     * @throws NoSuchTieredTariffException if a matching tiered tariff could not be found
     */
    public static TieredTariff findByCompanyId_First(long companyId, OrderByComparator<TieredTariff> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff, or <code>null</code> if a matching tiered
     *         tariff could not be found
     */
    public static TieredTariff fetchByCompanyId_First(long companyId, OrderByComparator<TieredTariff> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff
     * @throws NoSuchTieredTariffException if a matching tiered tariff could not be found
     */
    public static TieredTariff findByCompanyId_Last(long companyId, OrderByComparator<TieredTariff> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff, or <code>null</code> if a matching tiered
     *         tariff could not be found
     */
    public static TieredTariff fetchByCompanyId_Last(long companyId, OrderByComparator<TieredTariff> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the tiered tariffs before and after the current tiered tariff in the
     * ordered set where companyId = &#63;.
     *
     * @param tieredTariffIndex the primary key of the current tiered tariff
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    public static TieredTariff[] findByCompanyId_PrevAndNext(long tieredTariffIndex, long companyId,
            OrderByComparator<TieredTariff> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffException
    {
        return getPersistence().findByCompanyId_PrevAndNext(tieredTariffIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the tiered tariffs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of tiered tariffs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tiered tariffs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the tiered tariff in the entity cache if it is enabled.
     *
     * @param tieredTariff the tiered tariff
     */
    public static void cacheResult(TieredTariff tieredTariff)
    {
        getPersistence().cacheResult(tieredTariff);
    }


    /**
     * Caches the tiered tariffs in the entity cache if it is enabled.
     *
     * @param tieredTariffs the tiered tariffs
     */
    public static void cacheResult(List<TieredTariff> tieredTariffs)
    {
        getPersistence().cacheResult(tieredTariffs);
    }


    /**
     * Creates a new tiered tariff with the primary key. Does not add the tiered tariff to
     * the database.
     *
     * @param tieredTariffIndex the primary key for the new tiered tariff
     * @return the new tiered tariff
     */
    public static TieredTariff create(long tieredTariffIndex)
    {
        return getPersistence().create(tieredTariffIndex);
    }


    /**
     * Removes the tiered tariff with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff that was removed
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    public static TieredTariff remove(long tieredTariffIndex) throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffException
    {
        return getPersistence().remove(tieredTariffIndex);
    }


    public static TieredTariff updateImpl(TieredTariff tieredTariff)
    {
        return getPersistence().updateImpl(tieredTariff);
    }


    /**
     * Returns the tiered tariff with the primary key or throws a
     * <code>NoSuchTieredTariffException</code> if it could not be found.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    public static TieredTariff findByPrimaryKey(long tieredTariffIndex) throws com.alepo.se.crm.rc.exception.NoSuchTieredTariffException
    {
        return getPersistence().findByPrimaryKey(tieredTariffIndex);
    }


    /**
     * Returns the tiered tariff with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff, or <code>null</code> if a tiered tariff with the primary
     *         key could not be found
     */
    public static TieredTariff fetchByPrimaryKey(long tieredTariffIndex)
    {
        return getPersistence().fetchByPrimaryKey(tieredTariffIndex);
    }


    /**
     * Returns all the tiered tariffs.
     *
     * @return the tiered tariffs
     */
    public static List<TieredTariff> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of tiered tariffs
     */
    public static List<TieredTariff> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tiered tariffs
     */
    public static List<TieredTariff> findAll(int start, int end, OrderByComparator<TieredTariff> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tiered tariffs
     */
    public static List<TieredTariff> findAll(int start, int end, OrderByComparator<TieredTariff> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the tiered tariffs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of tiered tariffs.
     *
     * @return the number of tiered tariffs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TieredTariffPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TieredTariffPersistence, TieredTariffPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TieredTariffPersistence.class);
        ServiceTracker<TieredTariffPersistence, TieredTariffPersistence> serviceTracker = new ServiceTracker<TieredTariffPersistence, TieredTariffPersistence>(
                bundle.getBundleContext(), TieredTariffPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}