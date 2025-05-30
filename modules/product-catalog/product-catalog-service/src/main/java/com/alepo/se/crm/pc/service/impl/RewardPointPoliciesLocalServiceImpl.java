package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.crm.pc.model.RewardPointPolicies;
import com.alepo.se.crm.pc.service.base.RewardPointPoliciesLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The RewardPointPoliciesLocalServiceImpl class provides a concrete implementation of the
 * RewardPointPoliciesLocalServiceBaseImpl. It is responsible for managing reward point
 * policies and operations related to reward point calculations and redemptions at the
 * local service level.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.RewardPointPolicies", service = AopService.class)
public class RewardPointPoliciesLocalServiceImpl extends RewardPointPoliciesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.RewardPointPoliciesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil</code>.
     */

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
     *             policies.
     *
     * @AIGeneratedComment.
     */
    public RewardPointPolicies getRedemptionPoliciesByPlan(long planIndex) throws SystemException
    {
        return rewardPointPoliciesPersistence.findByPlanIndex(planIndex, CompanyThreadLocal.getCompanyId()).get(0);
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
     *             policy definition.
     *
     * @AIGeneratedComment.
     */
    public boolean isRewardPointPolicyDefine(long planIndex) throws SystemException
    {
        List<RewardPointPolicies> rewardPointPolicies = rewardPointPoliciesPersistence.findByPlanIndex(planIndex, CompanyThreadLocal.getCompanyId());
        if (rewardPointPolicies.isEmpty())
        {
            return false;
        }
        else
        {
            return true;
        }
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
     *             cost.
     *
     * @AIGeneratedComment.
     */
    public Integer getRewardPointCost(double offerCost, long planIndex) throws SystemException
    {
        RewardPointPolicies rewardPointPolicy = getRedemptionPoliciesByPlan(planIndex);
        int pointsThreshold = rewardPointPolicy.getRewardPoints();
        float dollarThreshold = rewardPointPolicy.getAmount();
        return (int) ((offerCost / dollarThreshold) * pointsThreshold);
    }
}
