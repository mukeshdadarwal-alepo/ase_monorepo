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

import com.alepo.se.crm.pc.exception.NoSuchRewardPointPoliciesException;
import com.alepo.se.crm.pc.model.RewardPointPolicies;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the reward point policies service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointPoliciesUtil
 * @generated
 */
@ProviderType
public interface RewardPointPoliciesPersistence extends BasePersistence<RewardPointPolicies>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RewardPointPoliciesUtil} to access the reward point policies persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the reward point policieses where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching reward point policieses
     */
    public java.util.List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId);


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
    public java.util.List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end);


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
    public java.util.List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public java.util.List<RewardPointPolicies> findByPlanIndex(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache);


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
    public RewardPointPolicies findByPlanIndex_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException;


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
    public RewardPointPolicies fetchByPlanIndex_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public RewardPointPolicies findByPlanIndex_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException;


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
    public RewardPointPolicies fetchByPlanIndex_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public RewardPointPolicies[] findByPlanIndex_PrevAndNext(long rewardPointPolicyIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException;


    /**
     * Removes all the reward point policieses where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByPlanIndex(long planIndex, long companyId);


    /**
     * Returns the number of reward point policieses where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching reward point policieses
     */
    public int countByPlanIndex(long planIndex, long companyId);


    /**
     * Returns all the reward point policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching reward point policieses
     */
    public java.util.List<RewardPointPolicies> findByCompanyId(long companyId);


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
    public java.util.List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public java.util.List<RewardPointPolicies> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache);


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
    public RewardPointPolicies findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException;


    /**
     * Returns the first reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching reward point policies, or <code>null</code> if a
     *         matching reward point policies could not be found
     */
    public RewardPointPolicies fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public RewardPointPolicies findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException;


    /**
     * Returns the last reward point policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching reward point policies, or <code>null</code> if a matching
     *         reward point policies could not be found
     */
    public RewardPointPolicies fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public RewardPointPolicies[] findByCompanyId_PrevAndNext(long rewardPointPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator) throws NoSuchRewardPointPoliciesException;


    /**
     * Removes all the reward point policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of reward point policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching reward point policieses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the reward point policies in the entity cache if it is enabled.
     *
     * @param rewardPointPolicies the reward point policies
     */
    public void cacheResult(RewardPointPolicies rewardPointPolicies);


    /**
     * Caches the reward point policieses in the entity cache if it is enabled.
     *
     * @param rewardPointPolicieses the reward point policieses
     */
    public void cacheResult(java.util.List<RewardPointPolicies> rewardPointPolicieses);


    /**
     * Creates a new reward point policies with the primary key. Does not add the reward
     * point policies to the database.
     *
     * @param rewardPointPolicyIndex the primary key for the new reward point policies
     * @return the new reward point policies
     */
    public RewardPointPolicies create(long rewardPointPolicyIndex);


    /**
     * Removes the reward point policies with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies that was removed
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    public RewardPointPolicies remove(long rewardPointPolicyIndex) throws NoSuchRewardPointPoliciesException;


    public RewardPointPolicies updateImpl(RewardPointPolicies rewardPointPolicies);


    /**
     * Returns the reward point policies with the primary key or throws a
     * <code>NoSuchRewardPointPoliciesException</code> if it could not be found.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies
     * @throws NoSuchRewardPointPoliciesException if a reward point policies with the
     *             primary key could not be found
     */
    public RewardPointPolicies findByPrimaryKey(long rewardPointPolicyIndex) throws NoSuchRewardPointPoliciesException;


    /**
     * Returns the reward point policies with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies, or <code>null</code> if a reward point policies
     *         with the primary key could not be found
     */
    public RewardPointPolicies fetchByPrimaryKey(long rewardPointPolicyIndex);


    /**
     * Returns all the reward point policieses.
     *
     * @return the reward point policieses
     */
    public java.util.List<RewardPointPolicies> findAll();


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
    public java.util.List<RewardPointPolicies> findAll(int start, int end);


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
    public java.util.List<RewardPointPolicies> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator);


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
    public java.util.List<RewardPointPolicies> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RewardPointPolicies> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the reward point policieses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of reward point policieses.
     *
     * @return the number of reward point policieses
     */
    public int countAll();
}