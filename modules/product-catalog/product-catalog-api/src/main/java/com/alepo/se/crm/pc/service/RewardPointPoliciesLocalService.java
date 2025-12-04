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
package com.alepo.se.crm.pc.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.*;
import com.alepo.se.crm.pc.model.RewardPointPolicies;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for RewardPointPolicies. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointPoliciesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface RewardPointPoliciesLocalService extends BaseLocalService, PersistedModelLocalService
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.pc.service.impl.RewardPointPoliciesLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the reward point policies local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * RewardPointPoliciesLocalServiceUtil} if injection and service tracking are not
     * available.
     */

    /**
     * Adds the reward point policies to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointPoliciesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointPolicies the reward point policies
     * @return the reward point policies that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public RewardPointPolicies addRewardPointPolicies(RewardPointPolicies rewardPointPolicies);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new reward point policies with the primary key. Does not add the reward
     * point policies to the database.
     *
     * @param rewardPointPolicyIndex the primary key for the new reward point policies
     * @return the new reward point policies
     */
    @Transactional(enabled = false)
    public RewardPointPolicies createRewardPointPolicies(long rewardPointPolicyIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the reward point policies with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointPoliciesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies that was removed
     * @throws PortalException if a reward point policies with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public RewardPointPolicies deleteRewardPointPolicies(long rewardPointPolicyIndex) throws PortalException;


    /**
     * Deletes the reward point policies from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointPoliciesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointPolicies the reward point policies
     * @return the reward point policies that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public RewardPointPolicies deleteRewardPointPolicies(RewardPointPolicies rewardPointPolicies);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RewardPointPolicies fetchRewardPointPolicies(long rewardPointPolicyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Retrieves the redemption policies for reward points based on the specified plan
     * index. This method fetches the set of policies that govern the redemption of reward
     * points for the plan identified by the given index. It may throw a SystemException
     * if there is a failure in the underlying system.
     *
     * @param planIndex The index of the plan for which to retrieve the redemption
     *            policies.
     * @return The RewardPointPolicies object containing the redemption policies of the
     *         specified plan.
     * @throws SystemException If there is an error while retrieving the redemption
     *             policies. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RewardPointPolicies getRedemptionPoliciesByPlan(long planIndex) throws SystemException;


    /**
     * Calculates the cost in reward points for a given offer based on the plan index. The
     * method takes the cost of the offer and the index of the plan to determine the
     * equivalent cost in reward points. It may throw a SystemException if there is a
     * failure in the underlying system.
     *
     * @param offerCost The cost of the offer for which reward points are to be
     *            calculated.
     * @param planIndex The index of the plan used in the calculation.
     * @return The cost in reward points for the specified offer and plan.
     * @throws SystemException If there is an error while calculating the reward point
     *             cost. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Integer getRewardPointCost(double offerCost, long planIndex) throws SystemException;


    /**
     * Returns the reward point policies with the primary key.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies
     * @throws PortalException if a reward point policies with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RewardPointPolicies getRewardPointPolicies(long rewardPointPolicyIndex) throws PortalException;


    /**
     * Returns a range of all the reward point policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.pc.model.impl.RewardPointPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward point policieses
     * @param end the upper bound of the range of reward point policieses (not inclusive)
     * @return the range of reward point policieses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<RewardPointPolicies> getRewardPointPolicieses(int start, int end);


    /**
     * Returns the number of reward point policieses.
     *
     * @return the number of reward point policieses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getRewardPointPoliciesesCount();


    /**
     * Checks if a reward point policy is defined for a given plan index. This method
     * verifies the existence of a reward point policy associated with the specified plan
     * index. It may throw a SystemException if there is a failure in the underlying
     * system.
     *
     * @param planIndex The index of the plan to check for an associated reward point
     *            policy.
     * @return True if a reward point policy is defined, false otherwise.
     * @throws SystemException If there is an error while checking for the reward point
     *             policy definition. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isRewardPointPolicyDefine(long planIndex) throws SystemException;


    /**
     * Updates the reward point policies in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointPoliciesLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointPolicies the reward point policies
     * @return the reward point policies that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public RewardPointPolicies updateRewardPointPolicies(RewardPointPolicies rewardPointPolicies);
}