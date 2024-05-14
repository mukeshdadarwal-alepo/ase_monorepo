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
package com.alepo.product.ase.service.persistence;

import com.alepo.product.ase.model.FunctionalDomain;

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
 * The persistence utility for the functional domain service. This utility wraps
 * <code>com.alepo.product.ase.service.persistence.impl.FunctionalDomainPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FunctionalDomainPersistence
 * @generated
 */
public class FunctionalDomainUtil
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
    public static void clearCache(FunctionalDomain functionalDomain)
    {
        getPersistence().clearCache(functionalDomain);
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
    public static Map<Serializable, FunctionalDomain> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<FunctionalDomain> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<FunctionalDomain> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<FunctionalDomain> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<FunctionalDomain> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static FunctionalDomain update(FunctionalDomain functionalDomain)
    {
        return getPersistence().update(functionalDomain);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static FunctionalDomain update(FunctionalDomain functionalDomain, ServiceContext serviceContext)
    {
        return getPersistence().update(functionalDomain, serviceContext);
    }


    /**
     * Caches the functional domain in the entity cache if it is enabled.
     *
     * @param functionalDomain the functional domain
     */
    public static void cacheResult(FunctionalDomain functionalDomain)
    {
        getPersistence().cacheResult(functionalDomain);
    }


    /**
     * Caches the functional domains in the entity cache if it is enabled.
     *
     * @param functionalDomains the functional domains
     */
    public static void cacheResult(List<FunctionalDomain> functionalDomains)
    {
        getPersistence().cacheResult(functionalDomains);
    }


    /**
     * Creates a new functional domain with the primary key. Does not add the functional
     * domain to the database.
     *
     * @param WebserivceIndex the primary key for the new functional domain
     * @return the new functional domain
     */
    public static FunctionalDomain create(long WebserivceIndex)
    {
        return getPersistence().create(WebserivceIndex);
    }


    /**
     * Removes the functional domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain that was removed
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    public static FunctionalDomain remove(long WebserivceIndex) throws com.alepo.product.ase.exception.NoSuchFunctionalDomainException
    {
        return getPersistence().remove(WebserivceIndex);
    }


    public static FunctionalDomain updateImpl(FunctionalDomain functionalDomain)
    {
        return getPersistence().updateImpl(functionalDomain);
    }


    /**
     * Returns the functional domain with the primary key or throws a
     * <code>NoSuchFunctionalDomainException</code> if it could not be found.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain
     * @throws NoSuchFunctionalDomainException if a functional domain with the primary key
     *             could not be found
     */
    public static FunctionalDomain findByPrimaryKey(long WebserivceIndex) throws com.alepo.product.ase.exception.NoSuchFunctionalDomainException
    {
        return getPersistence().findByPrimaryKey(WebserivceIndex);
    }


    /**
     * Returns the functional domain with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param WebserivceIndex the primary key of the functional domain
     * @return the functional domain, or <code>null</code> if a functional domain with the
     *         primary key could not be found
     */
    public static FunctionalDomain fetchByPrimaryKey(long WebserivceIndex)
    {
        return getPersistence().fetchByPrimaryKey(WebserivceIndex);
    }


    /**
     * Returns all the functional domains.
     *
     * @return the functional domains
     */
    public static List<FunctionalDomain> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @return the range of functional domains
     */
    public static List<FunctionalDomain> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of functional domains
     */
    public static List<FunctionalDomain> findAll(int start, int end, OrderByComparator<FunctionalDomain> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the functional domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FunctionalDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of functional domains
     * @param end the upper bound of the range of functional domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of functional domains
     */
    public static List<FunctionalDomain> findAll(int start, int end, OrderByComparator<FunctionalDomain> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the functional domains from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of functional domains.
     *
     * @return the number of functional domains
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static FunctionalDomainPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<FunctionalDomainPersistence, FunctionalDomainPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(FunctionalDomainPersistence.class);
        ServiceTracker<FunctionalDomainPersistence, FunctionalDomainPersistence> serviceTracker = new ServiceTracker<FunctionalDomainPersistence, FunctionalDomainPersistence>(
                bundle.getBundleContext(), FunctionalDomainPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}