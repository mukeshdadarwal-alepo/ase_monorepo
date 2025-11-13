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

import com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException;
import com.alepo.se.crm.pc.model.BusinessRule;
import com.alepo.se.crm.pc.service.base.BusinessRuleLocalServiceBaseImpl;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.Date;
import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the business rule local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.pc.service.BusinessRuleLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRuleLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.pc.model.BusinessRule", service = AopService.class)
public class BusinessRuleLocalServiceImpl extends BusinessRuleLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.pc.service.BusinessRuleLocalService</code> via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil</code>.
     */

    private static final Log _log = LogFactoryUtil.getLog(BusinessRuleLocalServiceImpl.class);

    /**
     * Creates a new business rule with the provided details.
     */
    public BusinessRule createBusinessRule(String ruleId, String ruleName, String ruleDescription, String ruleCategory, String attributeName,
            String operator, String value, String valueType, String ruleStatus, long companyId) throws SystemException
    {
        BusinessRule businessRule = businessRulePersistence.create(CounterLocalServiceUtil.increment(BusinessRule.class.getName()));
        businessRule.setRuleId(ruleId);
        businessRule.setRuleName(ruleName);
        businessRule.setRuleDescription(ruleDescription);
        businessRule.setRuleCategory(ruleCategory);
        businessRule.setAttributeName(attributeName);
        businessRule.setOperator(operator);
        businessRule.setValue(value);
        businessRule.setValueType(valueType);
        businessRule.setRuleStatus(ruleStatus);
        businessRule.setCompanyId(companyId);
        businessRule.setCreateDate(new Date());
        businessRule.setModifiedDate(new Date());
        return businessRulePersistence.update(businessRule);
    }


    /**
     * Updates an existing business rule.
     */
    public BusinessRule updateBusinessRule(long businessRuleIndex, String ruleName, String ruleDescription, String ruleCategory, String attributeName,
            String operator, String value, String valueType, String ruleStatus) throws SystemException
    {
        BusinessRule businessRule = businessRulePersistence.fetchByPrimaryKey(businessRuleIndex);
        if (businessRule != null)
        {
            businessRule.setRuleName(ruleName);
            businessRule.setRuleDescription(ruleDescription);
            businessRule.setRuleCategory(ruleCategory);
            businessRule.setAttributeName(attributeName);
            businessRule.setOperator(operator);
            businessRule.setValue(value);
            businessRule.setValueType(valueType);
            businessRule.setRuleStatus(ruleStatus);
            businessRule.setModifiedDate(new Date());
            return businessRulePersistence.update(businessRule);
        }
        return null;
    }


    /**
     * Gets all active business rules for a company.
     */
    public List<BusinessRule> getActiveBusinessRules(long companyId) throws SystemException
    {
        return businessRulePersistence.findByRuleStatus("ACTIVE", companyId);
    }


    /**
     * Gets business rules by category.
     */
    public List<BusinessRule> getBusinessRulesByCategory(String category, long companyId) throws SystemException
    {
        return businessRulePersistence.findByRuleCategory(category, companyId);
    }


    /**
     * Gets a business rule by its rule ID.
     * 
     * @throws NoSuchBusinessRuleException
     */
    public BusinessRule getBusinessRuleByRuleId(String ruleId, long companyId) throws SystemException, NoSuchBusinessRuleException
    {
        return businessRulePersistence.findByRuleId(ruleId, companyId);
    }


    /**
     * Gets all business rules for a company.
     */
    public List<BusinessRule> getAllBusinessRules(long companyId) throws SystemException
    {
        return businessRulePersistence.findByCompanyId(companyId);
    }
}