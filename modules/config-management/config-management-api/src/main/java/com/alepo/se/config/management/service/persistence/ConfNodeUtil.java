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
package com.alepo.se.config.management.service.persistence;

import com.alepo.se.config.management.model.ConfNode;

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
 * The persistence utility for the conf node service. This utility wraps
 * <code>com.alepo.se.config.management.service.persistence.impl.ConfNodePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ConfNodePersistence
 * @generated
 */
public class ConfNodeUtil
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
    public static void clearCache(ConfNode confNode)
    {
        getPersistence().clearCache(confNode);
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
    public static Map<Serializable, ConfNode> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<ConfNode> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<ConfNode> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<ConfNode> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<ConfNode> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static ConfNode update(ConfNode confNode)
    {
        return getPersistence().update(confNode);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static ConfNode update(ConfNode confNode, ServiceContext serviceContext)
    {
        return getPersistence().update(confNode, serviceContext);
    }


    /**
     * Returns all the conf nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching conf nodes
     */
    public static List<ConfNode> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the conf nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @return the range of matching conf nodes
     */
    public static List<ConfNode> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the conf nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching conf nodes
     */
    public static List<ConfNode> findByCompanyId(long companyId, int start, int end, OrderByComparator<ConfNode> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the conf nodes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching conf nodes
     */
    public static List<ConfNode> findByCompanyId(long companyId, int start, int end, OrderByComparator<ConfNode> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf node
     * @throws NoSuchConfNodeException if a matching conf node could not be found
     */
    public static ConfNode findByCompanyId_First(long companyId, OrderByComparator<ConfNode> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchConfNodeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching conf node, or <code>null</code> if a matching conf node
     *         could not be found
     */
    public static ConfNode fetchByCompanyId_First(long companyId, OrderByComparator<ConfNode> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf node
     * @throws NoSuchConfNodeException if a matching conf node could not be found
     */
    public static ConfNode findByCompanyId_Last(long companyId, OrderByComparator<ConfNode> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchConfNodeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last conf node in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching conf node, or <code>null</code> if a matching conf node
     *         could not be found
     */
    public static ConfNode fetchByCompanyId_Last(long companyId, OrderByComparator<ConfNode> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the conf nodes before and after the current conf node in the ordered set
     * where companyId = &#63;.
     *
     * @param recId the primary key of the current conf node
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next conf node
     * @throws NoSuchConfNodeException if a conf node with the primary key could not be
     *             found
     */
    public static ConfNode[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<ConfNode> orderByComparator)
            throws com.alepo.se.config.management.exception.NoSuchConfNodeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recId, companyId, orderByComparator);
    }


    /**
     * Removes all the conf nodes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of conf nodes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching conf nodes
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the conf node in the entity cache if it is enabled.
     *
     * @param confNode the conf node
     */
    public static void cacheResult(ConfNode confNode)
    {
        getPersistence().cacheResult(confNode);
    }


    /**
     * Caches the conf nodes in the entity cache if it is enabled.
     *
     * @param confNodes the conf nodes
     */
    public static void cacheResult(List<ConfNode> confNodes)
    {
        getPersistence().cacheResult(confNodes);
    }


    /**
     * Creates a new conf node with the primary key. Does not add the conf node to the
     * database.
     *
     * @param recId the primary key for the new conf node
     * @return the new conf node
     */
    public static ConfNode create(long recId)
    {
        return getPersistence().create(recId);
    }


    /**
     * Removes the conf node with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param recId the primary key of the conf node
     * @return the conf node that was removed
     * @throws NoSuchConfNodeException if a conf node with the primary key could not be
     *             found
     */
    public static ConfNode remove(long recId) throws com.alepo.se.config.management.exception.NoSuchConfNodeException
    {
        return getPersistence().remove(recId);
    }


    public static ConfNode updateImpl(ConfNode confNode)
    {
        return getPersistence().updateImpl(confNode);
    }


    /**
     * Returns the conf node with the primary key or throws a
     * <code>NoSuchConfNodeException</code> if it could not be found.
     *
     * @param recId the primary key of the conf node
     * @return the conf node
     * @throws NoSuchConfNodeException if a conf node with the primary key could not be
     *             found
     */
    public static ConfNode findByPrimaryKey(long recId) throws com.alepo.se.config.management.exception.NoSuchConfNodeException
    {
        return getPersistence().findByPrimaryKey(recId);
    }


    /**
     * Returns the conf node with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param recId the primary key of the conf node
     * @return the conf node, or <code>null</code> if a conf node with the primary key
     *         could not be found
     */
    public static ConfNode fetchByPrimaryKey(long recId)
    {
        return getPersistence().fetchByPrimaryKey(recId);
    }


    /**
     * Returns all the conf nodes.
     *
     * @return the conf nodes
     */
    public static List<ConfNode> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the conf nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @return the range of conf nodes
     */
    public static List<ConfNode> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the conf nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of conf nodes
     */
    public static List<ConfNode> findAll(int start, int end, OrderByComparator<ConfNode> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the conf nodes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ConfNodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of conf nodes
     * @param end the upper bound of the range of conf nodes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of conf nodes
     */
    public static List<ConfNode> findAll(int start, int end, OrderByComparator<ConfNode> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the conf nodes from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of conf nodes.
     *
     * @return the number of conf nodes
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static ConfNodePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<ConfNodePersistence, ConfNodePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(ConfNodePersistence.class);
        ServiceTracker<ConfNodePersistence, ConfNodePersistence> serviceTracker = new ServiceTracker<ConfNodePersistence, ConfNodePersistence>(
                bundle.getBundleContext(), ConfNodePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}