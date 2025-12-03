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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link RewardPointPoliciesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointPoliciesLocalService
 * @generated
 */
public class RewardPointPoliciesLocalServiceWrapper implements RewardPointPoliciesLocalService, ServiceWrapper<RewardPointPoliciesLocalService>
{

    public RewardPointPoliciesLocalServiceWrapper(RewardPointPoliciesLocalService rewardPointPoliciesLocalService)
    {
        _rewardPointPoliciesLocalService = rewardPointPoliciesLocalService;
    }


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
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies addRewardPointPolicies(com.alepo.se.crm.pc.model.RewardPointPolicies rewardPointPolicies)
    {
        return _rewardPointPoliciesLocalService.addRewardPointPolicies(rewardPointPolicies);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointPoliciesLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new reward point policies with the primary key. Does not add the reward
     * point policies to the database.
     *
     * @param rewardPointPolicyIndex the primary key for the new reward point policies
     * @return the new reward point policies
     */
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies createRewardPointPolicies(long rewardPointPolicyIndex)
    {
        return _rewardPointPoliciesLocalService.createRewardPointPolicies(rewardPointPolicyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointPoliciesLocalService.deletePersistedModel(persistedModel);
    }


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
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies deleteRewardPointPolicies(long rewardPointPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointPoliciesLocalService.deleteRewardPointPolicies(rewardPointPolicyIndex);
    }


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
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies deleteRewardPointPolicies(com.alepo.se.crm.pc.model.RewardPointPolicies rewardPointPolicies)
    {
        return _rewardPointPoliciesLocalService.deleteRewardPointPolicies(rewardPointPolicies);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _rewardPointPoliciesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _rewardPointPoliciesLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _rewardPointPoliciesLocalService.dynamicQuery(dynamicQuery);
    }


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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _rewardPointPoliciesLocalService.dynamicQuery(dynamicQuery, start, end);
    }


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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _rewardPointPoliciesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _rewardPointPoliciesLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _rewardPointPoliciesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies fetchRewardPointPolicies(long rewardPointPolicyIndex)
    {
        return _rewardPointPoliciesLocalService.fetchRewardPointPolicies(rewardPointPolicyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _rewardPointPoliciesLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _rewardPointPoliciesLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _rewardPointPoliciesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointPoliciesLocalService.getPersistedModel(primaryKeyObj);
    }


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
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies getRedemptionPoliciesByPlan(long planIndex)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _rewardPointPoliciesLocalService.getRedemptionPoliciesByPlan(planIndex);
    }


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
    @Override
    public Integer getRewardPointCost(double offerCost, long planIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _rewardPointPoliciesLocalService.getRewardPointCost(offerCost, planIndex);
    }


    /**
     * Returns the reward point policies with the primary key.
     *
     * @param rewardPointPolicyIndex the primary key of the reward point policies
     * @return the reward point policies
     * @throws PortalException if a reward point policies with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies getRewardPointPolicies(long rewardPointPolicyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointPoliciesLocalService.getRewardPointPolicies(rewardPointPolicyIndex);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.RewardPointPolicies> getRewardPointPolicieses(int start, int end)
    {
        return _rewardPointPoliciesLocalService.getRewardPointPolicieses(start, end);
    }


    /**
     * Returns the number of reward point policieses.
     *
     * @return the number of reward point policieses
     */
    @Override
    public int getRewardPointPoliciesesCount()
    {
        return _rewardPointPoliciesLocalService.getRewardPointPoliciesesCount();
    }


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
    @Override
    public boolean isRewardPointPolicyDefine(long planIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _rewardPointPoliciesLocalService.isRewardPointPolicyDefine(planIndex);
    }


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
    @Override
    public com.alepo.se.crm.pc.model.RewardPointPolicies updateRewardPointPolicies(com.alepo.se.crm.pc.model.RewardPointPolicies rewardPointPolicies)
    {
        return _rewardPointPoliciesLocalService.updateRewardPointPolicies(rewardPointPolicies);
    }


    @Override
    public RewardPointPoliciesLocalService getWrappedService()
    {
        return _rewardPointPoliciesLocalService;
    }


    @Override
    public void setWrappedService(RewardPointPoliciesLocalService rewardPointPoliciesLocalService)
    {
        _rewardPointPoliciesLocalService = rewardPointPoliciesLocalService;
    }

    private RewardPointPoliciesLocalService _rewardPointPoliciesLocalService;
}