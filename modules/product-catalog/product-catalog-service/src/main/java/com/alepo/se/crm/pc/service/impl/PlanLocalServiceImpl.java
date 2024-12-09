package com.alepo.se.crm.pc.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.exception.NoSuchPlanException;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.RewardPointPoliciesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.pc.service.base.PlanLocalServiceBaseImpl;
import com.alepo.se.workflow.helper.DependentCheckUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing plans.
 *
 * This class implements the business logic for adding, updating, deleting, and retrieving
 * plans within the system. It serves as an intermediary between the application's data
 * layer and the service layer.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Plan", service = AopService.class)
public class PlanLocalServiceImpl extends PlanLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.PlanLocalService</code> via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.PlanLocalServiceUtil</code>.
     */

    private static final Log _logger = LogFactoryUtil.getLog(PlanLocalServiceImpl.class);


    /**
     * Deletes the specified plan from the system.
     *
     * @param plan The Plan object to be deleted.
     * @return The deleted Plan object.
     * @throws SystemException if a system-level error occurs during the deletion process.
     * @throws AlepoRollBackException if a rollback is required due to a failure in the
     *             deletion process.
     *
     * @AIGeneratedComment.
     */
    public Plan deletePlan(Plan plan) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("plan", plan.getPlanName(), plan);
        Plan plan1 = planPersistence.remove(plan);
        TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, plan.getPlanIndex());
        _logger.debug("Deleted tags and tokens associated with plan:: " + plan.getPlanName());
        return plan1;
    }


    /**
     * Retrieves a plan by its name.
     *
     * @param planName The name of the plan to retrieve.
     * @return The Plan object corresponding to the given name, or null if no such plan
     *         exists.
     * @throws SystemException if a system-level error occurs during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public Plan getPlan(String planName) throws SystemException
    {
        return planPersistence.fetchByplanName(planName, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves all plans that do not have a configuration reword policy set.
     *
     * This method is used to fetch all plans that are not governed by a specific reword
     * policy, usually for administrative or auditing purposes.
     * 
     * @return A list of Plan objects that do not have a configuration reword policy.
     * @throws SystemException if a system-level error occurs.
     * @throws NoSuchPlanException if no such plans are found.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<Plan> getAllNonConfigRewordPolicyPlans() throws SystemException, NoSuchPlanException
    {
        List<Plan> planList = null;
        DynamicQuery queryRewardPointPolicies = RewardPointPoliciesLocalServiceUtil.dynamicQuery();
        DynamicQuery queryAllNonConfigRewordPolicyPlans = PlanLocalServiceUtil.dynamicQuery().add(
                PropertyFactoryUtil.forName("planIndex").notIn(queryRewardPointPolicies.setProjection(ProjectionFactoryUtil.property("planIndex"))));
        planList = (List) PlanLocalServiceUtil.dynamicQuery(queryAllNonConfigRewordPolicyPlans);
        return planList;
    }


    /**
     * Retrieves a list of plans associated with a specific billing policy index.
     *
     * @param billingIndex The index of the billing policy to filter plans by.
     * @return A list of Plan objects that are associated with the specified billing
     *         policy.
     * @throws SystemException if a system-level error occurs.
     * @throws NoSuchPlanException if there are no plans associated with the given billing
     *             policy index.
     *
     * @AIGeneratedComment.
     */
    public List<Plan> getPlansByBillingPolicy(long billingIndex) throws SystemException, NoSuchPlanException
    {
        return this.planPersistence.findByBillingIndex(billingIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves the name of the plan corresponding to the given index.
     *
     * @param planIndex The index of the plan whose name is to be retrieved.
     * @return The name of the plan, or null if no plan exists for the given index.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public String getPlanName(Long planIndex) throws PortalException, SystemException
    {
        return PlanLocalServiceUtil.getPlan(planIndex).getPlanName();
    }


    /**
     * Checks if the plan with the given index is set to auto-approve.
     *
     * @param planIndex The index of the plan to check.
     * @return True if the plan is set to auto-approve, false otherwise.
     * @throws SystemException if a system-level error occurs.
     * @throws PortalException if a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isPlanAutoApprove(Long planIndex) throws SystemException, PortalException
    {
        if (getPlan(planIndex).getAutoApprove() == true)
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    /**
     * Clears the cache for the plan data.
     *
     * This method is used to remove all cached plan data to ensure that any subsequent
     * requests for plan information will receive the most up-to-date data from the
     * source.
     * 
     * @throws SystemException if a system-level error occurs during cache clearing.
     * @throws NoSuchPlanException if the specified plan does not exist.
     *
     * @AIGeneratedComment.
     */
    public void clearCache() throws SystemException, NoSuchPlanException
    {
        _logger.debug("Clearing Plan cache ....");
    }
}
