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
package com.alepo.se.crm.reseller.service.persistence;

import com.alepo.se.crm.reseller.model.AffiliateHierarchy;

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
 * The persistence utility for the affiliate hierarchy service. This utility wraps
 * <code>com.alepo.se.crm.reseller.service.persistence.impl.AffiliateHierarchyPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateHierarchyPersistence
 * @generated
 */
public class AffiliateHierarchyUtil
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
    public static void clearCache(AffiliateHierarchy affiliateHierarchy)
    {
        getPersistence().clearCache(affiliateHierarchy);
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
    public static Map<Serializable, AffiliateHierarchy> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AffiliateHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AffiliateHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AffiliateHierarchy> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AffiliateHierarchy update(AffiliateHierarchy affiliateHierarchy)
    {
        return getPersistence().update(affiliateHierarchy);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AffiliateHierarchy update(AffiliateHierarchy affiliateHierarchy, ServiceContext serviceContext)
    {
        return getPersistence().update(affiliateHierarchy, serviceContext);
    }


    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId)
    {
        return getPersistence().findByParentAffiliateIndex(parentAffiliateIndex, companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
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
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end)
    {
        return getPersistence().findByParentAffiliateIndex(parentAffiliateIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByParentAffiliateIndex(parentAffiliateIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAffiliateIndex(Long parentAffiliateIndex, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByParentAffiliateIndex(parentAffiliateIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByParentAffiliateIndex_First(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByParentAffiliateIndex_First(parentAffiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByParentAffiliateIndex_First(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentAffiliateIndex_First(parentAffiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByParentAffiliateIndex_Last(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByParentAffiliateIndex_Last(parentAffiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByParentAffiliateIndex_Last(Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentAffiliateIndex_Last(parentAffiliateIndex, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByParentAffiliateIndex_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByParentAffiliateIndex_PrevAndNext(affiliateIndex, parentAffiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     */
    public static void removeByParentAffiliateIndex(Long parentAffiliateIndex, long companyId)
    {
        getPersistence().removeByParentAffiliateIndex(parentAffiliateIndex, companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByParentAffiliateIndex(Long parentAffiliateIndex, long companyId)
    {
        return getPersistence().countByParentAffiliateIndex(parentAffiliateIndex, companyId);
    }


    /**
     * Returns all the affiliate hierarchies where isRoot = &#63; and companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId)
    {
        return getPersistence().findByIsRoot(isRoot, companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where isRoot = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end)
    {
        return getPersistence().findByIsRoot(isRoot, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByIsRoot(isRoot, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where isRoot = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByIsRoot(Boolean isRoot, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByIsRoot(isRoot, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByIsRoot_First(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByIsRoot_First(isRoot, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByIsRoot_First(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByIsRoot_First(isRoot, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByIsRoot_Last(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByIsRoot_Last(isRoot, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where isRoot = &#63; and
     * companyId = &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByIsRoot_Last(Boolean isRoot, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByIsRoot_Last(isRoot, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where isRoot = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param isRoot the is root
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByIsRoot_PrevAndNext(long affiliateIndex, Boolean isRoot, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByIsRoot_PrevAndNext(affiliateIndex, isRoot, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where isRoot = &#63; and companyId = &#63;
     * from the database.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     */
    public static void removeByIsRoot(Boolean isRoot, long companyId)
    {
        getPersistence().removeByIsRoot(isRoot, companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where isRoot = &#63; and companyId =
     * &#63;.
     *
     * @param isRoot the is root
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByIsRoot(Boolean isRoot, long companyId)
    {
        return getPersistence().countByIsRoot(isRoot, companyId);
    }


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId)
    {
        return getPersistence().findByRootParentAndLevel(rootParent, level, companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and level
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
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end)
    {
        return getPersistence().findByRootParentAndLevel(rootParent, level, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByRootParentAndLevel(rootParent, level, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParentAndLevel(Long rootParent, int level, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRootParentAndLevel(rootParent, level, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByRootParentAndLevel_First(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByRootParentAndLevel_First(rootParent, level, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByRootParentAndLevel_First(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByRootParentAndLevel_First(rootParent, level, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByRootParentAndLevel_Last(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByRootParentAndLevel_Last(rootParent, level, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and level = &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByRootParentAndLevel_Last(Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByRootParentAndLevel_Last(rootParent, level, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and level = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByRootParentAndLevel_PrevAndNext(long affiliateIndex, Long rootParent, int level, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByRootParentAndLevel_PrevAndNext(affiliateIndex, rootParent, level, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where rootParent = &#63; and level = &#63;
     * and companyId = &#63; from the database.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     */
    public static void removeByRootParentAndLevel(Long rootParent, int level, long companyId)
    {
        getPersistence().removeByRootParentAndLevel(rootParent, level, companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and level =
     * &#63; and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param level the level
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByRootParentAndLevel(Long rootParent, int level, long companyId)
    {
        return getPersistence().countByRootParentAndLevel(rootParent, level, companyId);
    }


    /**
     * Returns all the affiliate hierarchies where rootParent = &#63; and companyId =
     * &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId)
    {
        return getPersistence().findByRootParent(rootParent, companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where rootParent = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end)
    {
        return getPersistence().findByRootParent(rootParent, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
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
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByRootParent(rootParent, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where rootParent = &#63;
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
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByRootParent(Long rootParent, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRootParent(rootParent, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByRootParent_First(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByRootParent_First(rootParent, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByRootParent_First(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByRootParent_First(rootParent, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByRootParent_Last(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByRootParent_Last(rootParent, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where rootParent = &#63;
     * and companyId = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByRootParent_Last(Long rootParent, long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByRootParent_Last(rootParent, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where rootParent = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param rootParent the root parent
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByRootParent_PrevAndNext(long affiliateIndex, Long rootParent, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByRootParent_PrevAndNext(affiliateIndex, rootParent, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where rootParent = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     */
    public static void removeByRootParent(Long rootParent, long companyId)
    {
        getPersistence().removeByRootParent(rootParent, companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where rootParent = &#63; and companyId
     * = &#63;.
     *
     * @param rootParent the root parent
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByRootParent(Long rootParent, long companyId)
    {
        return getPersistence().countByRootParent(rootParent, companyId);
    }


    /**
     * Returns all the affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId)
    {
        return getPersistence().findByNoOfChildAllowed(noOfChildAllowed, companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where noOfChildAllowed &gt; &#63;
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
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end)
    {
        return getPersistence().findByNoOfChildAllowed(noOfChildAllowed, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByNoOfChildAllowed(noOfChildAllowed, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByNoOfChildAllowed(int noOfChildAllowed, long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByNoOfChildAllowed(noOfChildAllowed, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByNoOfChildAllowed_First(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByNoOfChildAllowed_First(noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where noOfChildAllowed
     * &gt; &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByNoOfChildAllowed_First(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByNoOfChildAllowed_First(noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByNoOfChildAllowed_Last(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByNoOfChildAllowed_Last(noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByNoOfChildAllowed_Last(int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByNoOfChildAllowed_Last(noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByNoOfChildAllowed_PrevAndNext(long affiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByNoOfChildAllowed_PrevAndNext(affiliateIndex, noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63; from the database.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     */
    public static void removeByNoOfChildAllowed(int noOfChildAllowed, long companyId)
    {
        getPersistence().removeByNoOfChildAllowed(noOfChildAllowed, companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where noOfChildAllowed &gt; &#63; and
     * companyId = &#63;.
     *
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByNoOfChildAllowed(int noOfChildAllowed, long companyId)
    {
        return getPersistence().countByNoOfChildAllowed(noOfChildAllowed, companyId);
    }


    /**
     * Returns all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId)
    {
        return getPersistence().findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where parentAffiliateIndex = &#63;
     * and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start,
            int end)
    {
        return getPersistence().findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start,
            int end, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where
     * parentAffiliateIndex = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId, int start,
            int end, OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByParentAndChildAllowed_First(parentAffiliateIndex, noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByParentAndChildAllowed_First(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentAndChildAllowed_First(parentAffiliateIndex, noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByParentAndChildAllowed_Last(parentAffiliateIndex, noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where parentAffiliateIndex
     * = &#63; and noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByParentAndChildAllowed_Last(Long parentAffiliateIndex, int noOfChildAllowed, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByParentAndChildAllowed_Last(parentAffiliateIndex, noOfChildAllowed, companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where parentAffiliateIndex = &#63; and noOfChildAllowed &gt;
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByParentAndChildAllowed_PrevAndNext(long affiliateIndex, Long parentAffiliateIndex, int noOfChildAllowed,
            long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByParentAndChildAllowed_PrevAndNext(affiliateIndex, parentAffiliateIndex, noOfChildAllowed, companyId,
                orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63; from the database.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     */
    public static void removeByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId)
    {
        getPersistence().removeByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where parentAffiliateIndex = &#63; and
     * noOfChildAllowed &gt; &#63; and companyId = &#63;.
     *
     * @param parentAffiliateIndex the parent affiliate index
     * @param noOfChildAllowed the no of child allowed
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByParentAndChildAllowed(Long parentAffiliateIndex, int noOfChildAllowed, long companyId)
    {
        return getPersistence().countByParentAndChildAllowed(parentAffiliateIndex, noOfChildAllowed, companyId);
    }


    /**
     * Returns all the affiliate hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AffiliateHierarchy> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByCompanyId_First(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByCompanyId_First(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a matching affiliate hierarchy could
     *             not be found
     */
    public static AffiliateHierarchy findByCompanyId_Last(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last affiliate hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate hierarchy, or <code>null</code> if a matching
     *         affiliate hierarchy could not be found
     */
    public static AffiliateHierarchy fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the affiliate hierarchies before and after the current affiliate hierarchy
     * in the ordered set where companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliate hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy[] findByCompanyId_PrevAndNext(long affiliateIndex, long companyId,
            OrderByComparator<AffiliateHierarchy> orderByComparator) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByCompanyId_PrevAndNext(affiliateIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the affiliate hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of affiliate hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate hierarchies
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the affiliate hierarchy in the entity cache if it is enabled.
     *
     * @param affiliateHierarchy the affiliate hierarchy
     */
    public static void cacheResult(AffiliateHierarchy affiliateHierarchy)
    {
        getPersistence().cacheResult(affiliateHierarchy);
    }


    /**
     * Caches the affiliate hierarchies in the entity cache if it is enabled.
     *
     * @param affiliateHierarchies the affiliate hierarchies
     */
    public static void cacheResult(List<AffiliateHierarchy> affiliateHierarchies)
    {
        getPersistence().cacheResult(affiliateHierarchies);
    }


    /**
     * Creates a new affiliate hierarchy with the primary key. Does not add the affiliate
     * hierarchy to the database.
     *
     * @param affiliateIndex the primary key for the new affiliate hierarchy
     * @return the new affiliate hierarchy
     */
    public static AffiliateHierarchy create(long affiliateIndex)
    {
        return getPersistence().create(affiliateIndex);
    }


    /**
     * Removes the affiliate hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy that was removed
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy remove(long affiliateIndex) throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().remove(affiliateIndex);
    }


    public static AffiliateHierarchy updateImpl(AffiliateHierarchy affiliateHierarchy)
    {
        return getPersistence().updateImpl(affiliateHierarchy);
    }


    /**
     * Returns the affiliate hierarchy with the primary key or throws a
     * <code>NoSuchAffiliateHierarchyException</code> if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy
     * @throws NoSuchAffiliateHierarchyException if a affiliate hierarchy with the primary
     *             key could not be found
     */
    public static AffiliateHierarchy findByPrimaryKey(long affiliateIndex)
            throws com.alepo.se.crm.reseller.exception.NoSuchAffiliateHierarchyException
    {
        return getPersistence().findByPrimaryKey(affiliateIndex);
    }


    /**
     * Returns the affiliate hierarchy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliate hierarchy
     * @return the affiliate hierarchy, or <code>null</code> if a affiliate hierarchy with
     *         the primary key could not be found
     */
    public static AffiliateHierarchy fetchByPrimaryKey(long affiliateIndex)
    {
        return getPersistence().fetchByPrimaryKey(affiliateIndex);
    }


    /**
     * Returns all the affiliate hierarchies.
     *
     * @return the affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @return the range of affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findAll(int start, int end, OrderByComparator<AffiliateHierarchy> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the affiliate hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate hierarchies
     * @param end the upper bound of the range of affiliate hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate hierarchies
     */
    public static List<AffiliateHierarchy> findAll(int start, int end, OrderByComparator<AffiliateHierarchy> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the affiliate hierarchies from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of affiliate hierarchies.
     *
     * @return the number of affiliate hierarchies
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AffiliateHierarchyPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AffiliateHierarchyPersistence, AffiliateHierarchyPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AffiliateHierarchyPersistence.class);
        ServiceTracker<AffiliateHierarchyPersistence, AffiliateHierarchyPersistence> serviceTracker = new ServiceTracker<AffiliateHierarchyPersistence, AffiliateHierarchyPersistence>(
                bundle.getBundleContext(), AffiliateHierarchyPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}