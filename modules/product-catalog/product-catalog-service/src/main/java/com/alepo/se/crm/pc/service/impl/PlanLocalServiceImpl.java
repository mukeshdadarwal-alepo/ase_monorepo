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

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the plan local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.PlanLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.Plan", service = AopService.class)
public class PlanLocalServiceImpl extends PlanLocalServiceBaseImpl
{

    /** The Constant _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(PlanLocalServiceImpl.class);


    /**
     * Deletes the plan if not associated with subscriber.
     * 
     * @param plan the plan
     * @return AlepoRollBack Exception if subscriber is associated with plan, else delete
     *         the plan
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public Plan deletePlan(Plan plan) throws SystemException, AlepoRollBackException
    {
        DependentCheckUtil.getInstance().validateDependencies("plan", plan.getPlanName(), plan);
        Plan plan1 = planPersistence.remove(plan);
        TagsAndTokensLocalServiceUtil.deleteTags(Plan.class, plan.getPlanIndex());
        _logger.debug("Deleted tags and tokens associated with plan:: " + plan.getPlanName());
        return plan1;
    }


    public Plan getPlan(String planName) throws SystemException
    {
        return planPersistence.fetchByplanName(planName);
    }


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
     * Returns the plan details based on billing policy index.
     * 
     * @param billingIndex the billing index
     * @return Plan Object
     * @throws SystemException the system exception
     * @throws NoSuchPlanException the no such plan exception
     */
    public List<Plan> getPlansByBillingPolicy(long billingIndex) throws SystemException, NoSuchPlanException
    {
        return this.planPersistence.findByBillingIndex(billingIndex);
    }


    /**
     * Returns the plan name.
     * 
     * @param planIndex the plan index
     * @return Plan name
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public String getPlanName(Long planIndex) throws PortalException, SystemException
    {
        return PlanLocalServiceUtil.getPlan(planIndex).getPlanName();
    }


    /**
     * Checks whether the given plan index is auto-approved or not.
     * 
     * @param planIndex the plan index
     * @return true or false
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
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


    public void clearCache() throws SystemException, NoSuchPlanException
    {
        _logger.debug("Clearing Plan cache ....");
    }
}