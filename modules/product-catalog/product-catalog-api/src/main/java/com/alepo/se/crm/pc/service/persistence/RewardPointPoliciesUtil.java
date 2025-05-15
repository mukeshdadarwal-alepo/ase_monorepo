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

import com.alepo.se.crm.pc.model.RewardPointPolicies;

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
 * The persistence utility for the reward point policies service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.RewardPointPoliciesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointPoliciesPersistence
 * @generated
 */
public class RewardPointPoliciesUtil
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
    public static void clearCache(RewardPointPolicies rewardPointPolicies)
    {
        getPersistence().clearCache(rewardPointPolicies);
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
    public static Map<Serializable, RewardPointPolicies> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RewardPointPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RewardPointPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RewardPointPolicies> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RewardPointPolicies update(RewardPointPolicies rewardPointPolicies)
    {
        return getPersistence().update(rewardPointPolicies);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RewardPointPolicies update(RewardPointPolicies rewardPointPolicies, ServiceContext serviceContext)
    {
        return getPersistence().update(rewardPointPolicies, serviceContext);
    }


    /**
     * Returns all the reward point policieses where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching reward point policieses
     */
    public static List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns a range of all the reward point policieses where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of matching reward point policieses
     */
    public static List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the reward point policieses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching reward point policieses
     */
    public static List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the reward point policieses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching reward point policieses
     */
    public static List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByPlanIndex(planIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    public static RewardPointPolicies findByPlanIndex_First(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByPlanIndex_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies, or <code>null</code> if a
     *         matching reward point policies could not be found
     */
    public static RewardPointPolicies fetchByPlanIndex_First(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().fetchByPlanIndex_First(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    public static RewardPointPolicies findByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByPlanIndex_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last reward point policies in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies, or <code>null</code> if a matching
     *         reward point policies could not be found
     */
    public static RewardPointPolicies fetchByPlanIndex_Last(long planIndex, long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().fetchByPlanIndex_Last(planIndex, companyId, orderByComparator);
    }


    /**
     * Returns the reward point policieses before and after the current reward point
     * policies in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param rewardPointPolicyIndex the primary key of the current reward point policies
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    public static RewardPointPolicies[] findByPlanIndex_PrevAndNext(long rewardPointPolicyIndex, long planIndex, long companyId,
            OrderByComparator<RewardPointPolicies> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByPlanIndex_PrevAndNext(rewardPointPolicyIndex, planIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the reward point policieses where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public static void removeByPlanIndex(long planIndex, long companyId)
    {
        getPersistence().removeByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns the number of reward point policieses where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching reward point policieses
     */
    public static int countByPlanIndex(long planIndex, long companyId)
    {
        return getPersistence().countByPlanIndex(planIndex, companyId);
    }


    /**
     * Returns all the reward point policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching reward point policieses
     */
    public static List<RewardPointPolicies> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the reward point policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of matching reward point policieses
     */
    public static List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the reward point policieses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching reward point policieses
     */
    public static List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the reward point policieses where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching reward point policieses
     */
    public static List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    public static RewardPointPolicies findByCompanyId_First(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies, or <code>null</code> if a
     *         matching reward point policies could not be found
     */
    public static RewardPointPolicies fetchByCompanyId_First(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies
     * @throws NoSuchRewardPointPoliciesException if a matching reward point policies
     *             could not be found
     */
    public static RewardPointPolicies findByCompanyId_Last(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies, or <code>null</code> if a matching
     *         reward point policies could not be found
     */
    public static RewardPointPolicies fetchByCompanyId_Last(long companyId, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the reward point policieses before and after the current reward point
     * policies in the ordered set where companyId = &#63;.
     *
     * @param rewardPointPolicyIndex the primary key of the current reward point policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    public static RewardPointPolicies[] findByCompanyId_PrevAndNext(long rewardPointPolicyIndex, long companyId,
            OrderByComparator<RewardPointPolicies> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(rewardPointPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the reward point policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of reward point policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching reward point policieses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the reward point policies in the entity cache if it is enabled.
     *
     * @param rewardPointPolicies the reward point policies
     */
    public static void cacheResult(RewardPointPolicies rewardPointPolicies)
    {
        getPersistence().cacheResult(rewardPointPolicies);
    }


    /**
     * Caches the reward point policieses in the entity cache if it is enabled.
     *
     * @param rewardPointPolicieses the reward point policieses
     */
    public static void cacheResult(List<RewardPointPolicies> rewardPointPolicieses)
    {
        getPersistence().cacheResult(rewardPointPolicieses);
    }


    /**
     * Creates a new reward point policies with the primary key. Does not add the reward
     * point policies to the database.
     *
     * @param rewardPointPolicyIndex the primary key for the new reward point policies
     * @return the new reward point policies
     */
    public static RewardPointPolicies create(long rewardPointPolicyIndex)
    {
        return getPersistence().create(rewardPointPolicyIndex);
    }


    /**
     * Removes the reward point policies with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies that was removed
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    public static RewardPointPolicies remove(long rewardPointPolicyIndex) throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().remove(rewardPointPolicyIndex);
    }


    public static RewardPointPolicies updateImpl(RewardPointPolicies rewardPointPolicies)
    {
        return getPersistence().updateImpl(rewardPointPolicies);
    }


    /**
     * Returns the reward point policies with the primary key or throws a
     * <code>NoSuchRewardPointPoliciesException</code> if it could not be found.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    public static RewardPointPolicies findByPrimaryKey(long rewardPointPolicyIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException
    {
        return getPersistence().findByPrimaryKey(rewardPointPolicyIndex);
    }


    /**
     * Returns the reward point policies with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies, or <code>null</code> if a reward point policies
     *         with the primary key could not be found
     */
    public static RewardPointPolicies fetchByPrimaryKey(long rewardPointPolicyIndex)
    {
        return getPersistence().fetchByPrimaryKey(rewardPointPolicyIndex);
    }


    /**
     * Returns all the reward point policieses.
     *
     * @return the reward point policieses
     */
    public static List<RewardPointPolicies> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of reward point policieses
     */
    public static List<RewardPointPolicies> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of reward point policieses
     */
    public static List<RewardPointPolicies> findAll(int start, int end, OrderByComparator<RewardPointPolicies> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of reward point policieses
     */
    public static List<RewardPointPolicies> findAll(int start, int end, OrderByComparator<RewardPointPolicies> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the reward point policieses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of reward point policieses.
     *
     * @return the number of reward point policieses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RewardPointPoliciesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RewardPointPoliciesPersistence, RewardPointPoliciesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RewardPointPoliciesPersistence.class);
        ServiceTracker<RewardPointPoliciesPersistence, RewardPointPoliciesPersistence> serviceTracker = new ServiceTracker<RewardPointPoliciesPersistence, RewardPointPoliciesPersistence>(
                bundle.getBundleContext(), RewardPointPoliciesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}