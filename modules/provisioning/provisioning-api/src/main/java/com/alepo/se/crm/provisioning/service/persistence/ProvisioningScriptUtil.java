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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.model.ProvisioningScript;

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
 * The persistence utility for the provisioning script service. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.persistence.impl.ProvisioningScriptPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScriptPersistence
 * @generated
 */
public class ProvisioningScriptUtil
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
    public static void clearCache(ProvisioningScript provisioningScript)
    {
        getPersistence().clearCache(provisioningScript);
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
    public static Map<Serializable, ProvisioningScript> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ProvisioningScript> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ProvisioningScript> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ProvisioningScript> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<ProvisioningScript> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ProvisioningScript update(ProvisioningScript provisioningScript)
    {
        return getPersistence().update(provisioningScript);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ProvisioningScript update(ProvisioningScript provisioningScript, ServiceContext serviceContext)
    {
        return getPersistence().update(provisioningScript, serviceContext);
    }


    /**
     * Returns the provisioning script where scriptName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchProvisioningScriptException</code> if it could not be found.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning script
     * @throws NoSuchProvisioningScriptException if a matching provisioning script could
     *             not be found
     */
    public static ProvisioningScript findByScriptName(String scriptName, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().findByScriptName(scriptName, companyId);
    }


    /**
     * Returns the provisioning script where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public static ProvisioningScript fetchByScriptName(String scriptName, long companyId)
    {
        return getPersistence().fetchByScriptName(scriptName, companyId);
    }


    /**
     * Returns the provisioning script where scriptName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public static ProvisioningScript fetchByScriptName(String scriptName, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByScriptName(scriptName, companyId, useFinderCache);
    }


    /**
     * Removes the provisioning script where scriptName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the provisioning script that was removed
     */
    public static ProvisioningScript removeByScriptName(String scriptName, long companyId)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().removeByScriptName(scriptName, companyId);
    }


    /**
     * Returns the number of provisioning scripts where scriptName = &#63; and companyId =
     * &#63;.
     *
     * @param scriptName the script name
     * @param companyId the company ID
     * @return the number of matching provisioning scripts
     */
    public static int countByScriptName(String scriptName, long companyId)
    {
        return getPersistence().countByScriptName(scriptName, companyId);
    }


    /**
     * Returns all the provisioning scripts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning scripts
     */
    public static List<ProvisioningScript> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the provisioning scripts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @return the range of matching provisioning scripts
     */
    public static List<ProvisioningScript> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the provisioning scripts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning scripts
     */
    public static List<ProvisioningScript> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningScript> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning scripts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning scripts
     */
    public static List<ProvisioningScript> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningScript> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning script
     * @throws NoSuchProvisioningScriptException if a matching provisioning script could
     *             not be found
     */
    public static ProvisioningScript findByCompanyId_First(long companyId, OrderByComparator<ProvisioningScript> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public static ProvisioningScript fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningScript> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning script
     * @throws NoSuchProvisioningScriptException if a matching provisioning script could
     *             not be found
     */
    public static ProvisioningScript findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningScript> orderByComparator)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last provisioning script in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning script, or <code>null</code> if a matching
     *         provisioning script could not be found
     */
    public static ProvisioningScript fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningScript> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the provisioning scripts before and after the current provisioning script
     * in the ordered set where companyId = &#63;.
     *
     * @param scriptIndex the primary key of the current provisioning script
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning script
     * @throws NoSuchProvisioningScriptException if a provisioning script with the primary
     *             key could not be found
     */
    public static ProvisioningScript[] findByCompanyId_PrevAndNext(long scriptIndex, long companyId,
            OrderByComparator<ProvisioningScript> orderByComparator) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().findByCompanyId_PrevAndNext(scriptIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the provisioning scripts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of provisioning scripts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning scripts
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the provisioning script in the entity cache if it is enabled.
     *
     * @param provisioningScript the provisioning script
     */
    public static void cacheResult(ProvisioningScript provisioningScript)
    {
        getPersistence().cacheResult(provisioningScript);
    }


    /**
     * Caches the provisioning scripts in the entity cache if it is enabled.
     *
     * @param provisioningScripts the provisioning scripts
     */
    public static void cacheResult(List<ProvisioningScript> provisioningScripts)
    {
        getPersistence().cacheResult(provisioningScripts);
    }


    /**
     * Creates a new provisioning script with the primary key. Does not add the
     * provisioning script to the database.
     *
     * @param scriptIndex the primary key for the new provisioning script
     * @return the new provisioning script
     */
    public static ProvisioningScript create(long scriptIndex)
    {
        return getPersistence().create(scriptIndex);
    }


    /**
     * Removes the provisioning script with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script that was removed
     * @throws NoSuchProvisioningScriptException if a provisioning script with the primary
     *             key could not be found
     */
    public static ProvisioningScript remove(long scriptIndex) throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().remove(scriptIndex);
    }


    public static ProvisioningScript updateImpl(ProvisioningScript provisioningScript)
    {
        return getPersistence().updateImpl(provisioningScript);
    }


    /**
     * Returns the provisioning script with the primary key or throws a
     * <code>NoSuchProvisioningScriptException</code> if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script
     * @throws NoSuchProvisioningScriptException if a provisioning script with the primary
     *             key could not be found
     */
    public static ProvisioningScript findByPrimaryKey(long scriptIndex)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningScriptException
    {
        return getPersistence().findByPrimaryKey(scriptIndex);
    }


    /**
     * Returns the provisioning script with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script, or <code>null</code> if a provisioning script with
     *         the primary key could not be found
     */
    public static ProvisioningScript fetchByPrimaryKey(long scriptIndex)
    {
        return getPersistence().fetchByPrimaryKey(scriptIndex);
    }


    /**
     * Returns all the provisioning scripts.
     *
     * @return the provisioning scripts
     */
    public static List<ProvisioningScript> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the provisioning scripts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @return the range of provisioning scripts
     */
    public static List<ProvisioningScript> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the provisioning scripts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning scripts
     */
    public static List<ProvisioningScript> findAll(int start, int end, OrderByComparator<ProvisioningScript> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the provisioning scripts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning scripts
     */
    public static List<ProvisioningScript> findAll(int start, int end, OrderByComparator<ProvisioningScript> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the provisioning scripts from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of provisioning scripts.
     *
     * @return the number of provisioning scripts
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ProvisioningScriptPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ProvisioningScriptPersistence, ProvisioningScriptPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ProvisioningScriptPersistence.class);
        ServiceTracker<ProvisioningScriptPersistence, ProvisioningScriptPersistence> serviceTracker = new ServiceTracker<ProvisioningScriptPersistence, ProvisioningScriptPersistence>(
                bundle.getBundleContext(), ProvisioningScriptPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}