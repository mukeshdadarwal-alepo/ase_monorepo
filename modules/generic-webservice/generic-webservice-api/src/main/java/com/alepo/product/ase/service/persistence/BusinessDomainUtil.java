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

import com.alepo.product.ase.model.BusinessDomain;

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
 * The persistence utility for the business domain service. This utility wraps
 * <code>com.alepo.product.ase.service.persistence.impl.BusinessDomainPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessDomainPersistence
 * @generated
 */
public class BusinessDomainUtil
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
    public static void clearCache(BusinessDomain businessDomain)
    {
        getPersistence().clearCache(businessDomain);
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
    public static Map<Serializable, BusinessDomain> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BusinessDomain> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BusinessDomain> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BusinessDomain> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BusinessDomain> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BusinessDomain update(BusinessDomain businessDomain)
    {
        return getPersistence().update(businessDomain);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BusinessDomain update(BusinessDomain businessDomain, ServiceContext serviceContext)
    {
        return getPersistence().update(businessDomain, serviceContext);
    }


    /**
     * Caches the business domain in the entity cache if it is enabled.
     *
     * @param businessDomain the business domain
     */
    public static void cacheResult(BusinessDomain businessDomain)
    {
        getPersistence().cacheResult(businessDomain);
    }


    /**
     * Caches the business domains in the entity cache if it is enabled.
     *
     * @param businessDomains the business domains
     */
    public static void cacheResult(List<BusinessDomain> businessDomains)
    {
        getPersistence().cacheResult(businessDomains);
    }


    /**
     * Creates a new business domain with the primary key. Does not add the business
     * domain to the database.
     *
     * @param webserivceIndex the primary key for the new business domain
     * @return the new business domain
     */
    public static BusinessDomain create(long webserivceIndex)
    {
        return getPersistence().create(webserivceIndex);
    }


    /**
     * Removes the business domain with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain that was removed
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    public static BusinessDomain remove(long webserivceIndex) throws com.alepo.product.ase.exception.NoSuchBusinessDomainException
    {
        return getPersistence().remove(webserivceIndex);
    }


    public static BusinessDomain updateImpl(BusinessDomain businessDomain)
    {
        return getPersistence().updateImpl(businessDomain);
    }


    /**
     * Returns the business domain with the primary key or throws a
     * <code>NoSuchBusinessDomainException</code> if it could not be found.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain
     * @throws NoSuchBusinessDomainException if a business domain with the primary key
     *             could not be found
     */
    public static BusinessDomain findByPrimaryKey(long webserivceIndex) throws com.alepo.product.ase.exception.NoSuchBusinessDomainException
    {
        return getPersistence().findByPrimaryKey(webserivceIndex);
    }


    /**
     * Returns the business domain with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param webserivceIndex the primary key of the business domain
     * @return the business domain, or <code>null</code> if a business domain with the
     *         primary key could not be found
     */
    public static BusinessDomain fetchByPrimaryKey(long webserivceIndex)
    {
        return getPersistence().fetchByPrimaryKey(webserivceIndex);
    }


    /**
     * Returns all the business domains.
     *
     * @return the business domains
     */
    public static List<BusinessDomain> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @return the range of business domains
     */
    public static List<BusinessDomain> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of business domains
     */
    public static List<BusinessDomain> findAll(int start, int end, OrderByComparator<BusinessDomain> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the business domains.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessDomainModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business domains
     * @param end the upper bound of the range of business domains (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of business domains
     */
    public static List<BusinessDomain> findAll(int start, int end, OrderByComparator<BusinessDomain> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the business domains from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of business domains.
     *
     * @return the number of business domains
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BusinessDomainPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BusinessDomainPersistence, BusinessDomainPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BusinessDomainPersistence.class);
        ServiceTracker<BusinessDomainPersistence, BusinessDomainPersistence> serviceTracker = new ServiceTracker<BusinessDomainPersistence, BusinessDomainPersistence>(
                bundle.getBundleContext(), BusinessDomainPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}