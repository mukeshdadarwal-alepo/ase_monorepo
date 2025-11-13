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

import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;
import com.alepo.se.crm.pc.service.base.PlanBusinessRuleMappingLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the plan business rule mapping local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMappingLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.PlanBusinessRuleMapping", service = AopService.class)
public class PlanBusinessRuleMappingLocalServiceImpl extends PlanBusinessRuleMappingLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.PlanBusinessRuleMappingLocalServiceUtil</code>.
     */

    private static final Log _log = LogFactoryUtil.getLog(PlanBusinessRuleMappingLocalServiceImpl.class);

    /**
     * Adds business rules to a plan. The rules parameter contains rule indexes separated
     * by commas.
     */
    public void addRulesToPlan(long planIndex, String rules, String ruleCombinationLogic, int priority) throws SystemException
    {
        if (StringUtils.isNotBlank(rules))
        {
            String[] ruleIndexes = rules.split(",");
            for (String ruleIndex : ruleIndexes)
            {
                createMapping(planIndex, Long.parseLong(ruleIndex.trim()), ruleCombinationLogic, priority);
            }
        }
    }


    /**
     * Creates a mapping between a plan and a business rule.
     */
    private void createMapping(long planIndex, long businessRuleIndex, String ruleCombinationLogic, int priority) throws SystemException
    {
        PlanBusinessRuleMapping mapping = planBusinessRuleMappingPersistence
                .create(CounterLocalServiceUtil.increment(PlanBusinessRuleMapping.class.getName()));
        mapping.setPlanIndex(planIndex);
        mapping.setBusinessRuleIndex(businessRuleIndex);
        mapping.setRuleCombinationLogic(ruleCombinationLogic);
        mapping.setPriority(priority);
        mapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        mapping.setCreateDate(new Date());
        planBusinessRuleMappingPersistence.update(mapping);
    }


    /**
     * Removes all rule mappings for a specific plan.
     */
    public void removePlanRuleMappings(long planIndex) throws SystemException
    {
        List<PlanBusinessRuleMapping> mappings = planBusinessRuleMappingPersistence.findByPlanIndex(planIndex, CompanyThreadLocal.getCompanyId());
        if (!mappings.isEmpty())
        {
            for (PlanBusinessRuleMapping mapping : mappings)
            {
                planBusinessRuleMappingPersistence.remove(mapping);
            }
        }
    }


    /**
     * Gets all rule mappings for a specific plan.
     */
    public List<PlanBusinessRuleMapping> getPlanRuleMappings(long planIndex) throws SystemException
    {
        return planBusinessRuleMappingPersistence.findByPlanIndex(planIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Gets all plans that use a specific business rule.
     */
    public List<PlanBusinessRuleMapping> getPlansUsingRule(long businessRuleIndex) throws SystemException
    {
        return planBusinessRuleMappingPersistence.findByBusinessRuleIndex(businessRuleIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Updates the rule combination logic for a plan.
     */
    public void updateRuleCombinationLogic(long planIndex, String ruleCombinationLogic) throws SystemException
    {
        List<PlanBusinessRuleMapping> mappings = planBusinessRuleMappingPersistence.findByPlanIndex(planIndex, CompanyThreadLocal.getCompanyId());
        for (PlanBusinessRuleMapping mapping : mappings)
        {
            mapping.setRuleCombinationLogic(ruleCombinationLogic);
            planBusinessRuleMappingPersistence.update(mapping);
        }
    }
}