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
package com.alepo.se.administrator.service.persistence;

import com.alepo.se.administrator.model.LanguageResources;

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
 * The persistence utility for the language resources service. This utility wraps
 * <code>com.alepo.se.administrator.service.persistence.impl.LanguageResourcesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see LanguageResourcesPersistence
 * @generated
 */
public class LanguageResourcesUtil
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
    public static void clearCache(LanguageResources languageResources)
    {
        getPersistence().clearCache(languageResources);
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
    public static Map<Serializable, LanguageResources> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<LanguageResources> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<LanguageResources> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<LanguageResources> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<LanguageResources> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static LanguageResources update(LanguageResources languageResources)
    {
        return getPersistence().update(languageResources);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static LanguageResources update(LanguageResources languageResources, ServiceContext serviceContext)
    {
        return getPersistence().update(languageResources, serviceContext);
    }


    /**
     * Caches the language resources in the entity cache if it is enabled.
     *
     * @param languageResources the language resources
     */
    public static void cacheResult(LanguageResources languageResources)
    {
        getPersistence().cacheResult(languageResources);
    }


    /**
     * Caches the language resourceses in the entity cache if it is enabled.
     *
     * @param languageResourceses the language resourceses
     */
    public static void cacheResult(List<LanguageResources> languageResourceses)
    {
        getPersistence().cacheResult(languageResourceses);
    }


    /**
     * Creates a new language resources with the primary key. Does not add the language
     * resources to the database.
     *
     * @param languageResourcesPK the primary key for the new language resources
     * @return the new language resources
     */
    public static LanguageResources create(LanguageResourcesPK languageResourcesPK)
    {
        return getPersistence().create(languageResourcesPK);
    }


    /**
     * Removes the language resources with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources that was removed
     * @throws NoSuchLanguageResourcesException if a language resources with the primary
     *             key could not be found
     */
    public static LanguageResources remove(LanguageResourcesPK languageResourcesPK)
            throws com.alepo.se.administrator.exception.NoSuchLanguageResourcesException
    {
        return getPersistence().remove(languageResourcesPK);
    }


    public static LanguageResources updateImpl(LanguageResources languageResources)
    {
        return getPersistence().updateImpl(languageResources);
    }


    /**
     * Returns the language resources with the primary key or throws a
     * <code>NoSuchLanguageResourcesException</code> if it could not be found.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources
     * @throws NoSuchLanguageResourcesException if a language resources with the primary
     *             key could not be found
     */
    public static LanguageResources findByPrimaryKey(LanguageResourcesPK languageResourcesPK)
            throws com.alepo.se.administrator.exception.NoSuchLanguageResourcesException
    {
        return getPersistence().findByPrimaryKey(languageResourcesPK);
    }


    /**
     * Returns the language resources with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param languageResourcesPK the primary key of the language resources
     * @return the language resources, or <code>null</code> if a language resources with
     *         the primary key could not be found
     */
    public static LanguageResources fetchByPrimaryKey(LanguageResourcesPK languageResourcesPK)
    {
        return getPersistence().fetchByPrimaryKey(languageResourcesPK);
    }


    /**
     * Returns all the language resourceses.
     *
     * @return the language resourceses
     */
    public static List<LanguageResources> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the language resourceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @return the range of language resourceses
     */
    public static List<LanguageResources> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the language resourceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of language resourceses
     */
    public static List<LanguageResources> findAll(int start, int end, OrderByComparator<LanguageResources> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the language resourceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LanguageResourcesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of language resourceses
     * @param end the upper bound of the range of language resourceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of language resourceses
     */
    public static List<LanguageResources> findAll(int start, int end, OrderByComparator<LanguageResources> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the language resourceses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of language resourceses.
     *
     * @return the number of language resourceses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static Set<String> getCompoundPKColumnNames()
    {
        return getPersistence().getCompoundPKColumnNames();
    }


    public static LanguageResourcesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<LanguageResourcesPersistence, LanguageResourcesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(LanguageResourcesPersistence.class);
        ServiceTracker<LanguageResourcesPersistence, LanguageResourcesPersistence> serviceTracker = new ServiceTracker<LanguageResourcesPersistence, LanguageResourcesPersistence>(
                bundle.getBundleContext(), LanguageResourcesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}