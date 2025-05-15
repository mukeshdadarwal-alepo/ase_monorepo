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
package com.alepo.se.crm.pc.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link Plan}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see Plan
 * @generated
 */
public class PlanWrapper extends BaseModelWrapper<Plan> implements ModelWrapper<Plan>, Plan
{

    public PlanWrapper(Plan plan)
    {
        super(plan);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("planIndex", getPlanIndex());
        attributes.put("planName", getPlanName());
        attributes.put("description", getDescription());
        attributes.put("billingPolicyIndex", getBillingPolicyIndex());
        attributes.put("active", isActive());
        attributes.put("autoApprove", isAutoApprove());
        attributes.put("customInfo1", getCustomInfo1());
        attributes.put("customInfo2", getCustomInfo2());
        attributes.put("customInfo3", getCustomInfo3());
        attributes.put("customInfo4", getCustomInfo4());
        attributes.put("allowedRoles", getAllowedRoles());
        attributes.put("startDate", getStartDate());
        attributes.put("endDate", getEndDate());
        attributes.put("availableOnDays", getAvailableOnDays());
        return attributes;
    }


    @Override
    public void setModelAttributes(Map<String, Object> attributes)
    {
        Long companyId = (Long) attributes.get("companyId");
        if (companyId != null)
        {
            setCompanyId(companyId);
        }
        Long planIndex = (Long) attributes.get("planIndex");
        if (planIndex != null)
        {
            setPlanIndex(planIndex);
        }
        String planName = (String) attributes.get("planName");
        if (planName != null)
        {
            setPlanName(planName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Long billingPolicyIndex = (Long) attributes.get("billingPolicyIndex");
        if (billingPolicyIndex != null)
        {
            setBillingPolicyIndex(billingPolicyIndex);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        Boolean autoApprove = (Boolean) attributes.get("autoApprove");
        if (autoApprove != null)
        {
            setAutoApprove(autoApprove);
        }
        String customInfo1 = (String) attributes.get("customInfo1");
        if (customInfo1 != null)
        {
            setCustomInfo1(customInfo1);
        }
        String customInfo2 = (String) attributes.get("customInfo2");
        if (customInfo2 != null)
        {
            setCustomInfo2(customInfo2);
        }
        String customInfo3 = (String) attributes.get("customInfo3");
        if (customInfo3 != null)
        {
            setCustomInfo3(customInfo3);
        }
        String customInfo4 = (String) attributes.get("customInfo4");
        if (customInfo4 != null)
        {
            setCustomInfo4(customInfo4);
        }
        String allowedRoles = (String) attributes.get("allowedRoles");
        if (allowedRoles != null)
        {
            setAllowedRoles(allowedRoles);
        }
        Date startDate = (Date) attributes.get("startDate");
        if (startDate != null)
        {
            setStartDate(startDate);
        }
        Date endDate = (Date) attributes.get("endDate");
        if (endDate != null)
        {
            setEndDate(endDate);
        }
        Integer availableOnDays = (Integer) attributes.get("availableOnDays");
        if (availableOnDays != null)
        {
            setAvailableOnDays(availableOnDays);
        }
    }


    /**
     * Retrieves the current BillingPolicy instance.
     *
     * @return The BillingPolicy instance representing the current billing rules and
     *         calculations.
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-level error. @AIGeneratedComment.
     */
    @Override
    public BillingPolicy billingPolicy()
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return model.billingPolicy();
    }


    /**
     * Checks if the current billing policy has been withdrawn.
     *
     * This method ensures that operations are not performed against a withdrawn billing
     * policy. An exception is thrown if the policy is found to be withdrawn.
     *
     * @throws PortalException if there is a portal-related exception.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if the billing policy is withdrawn and a rollback is
     *             required. @AIGeneratedComment.
     */
    @Override
    public void checkIfBillingPolicyIsWithdrawn() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        model.checkIfBillingPolicyIsWithdrawn();
    }


    /**
     * Validates if the plan is available for purchase based on the current date.
     *
     * This method checks whether the plan's availability date range aligns with the
     * current date. If the plan is not available, an AlepoRollBackException is thrown.
     *
     * @throws AlepoRollBackException if the plan is not available for purchase on the
     *             current date. @AIGeneratedComment.
     */
    @Override
    public void checkPlanIsAvailableToPurchaseByDate() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.checkPlanIsAvailableToPurchaseByDate();
    }


    /**
     * Validates if the plan is available for purchase on the current day of the week.
     *
     * This method checks if the plan has restrictions on specific days of the week. An
     * exception is thrown if the plan is not available for purchase on the current day.
     *
     * @throws AlepoRollBackException if the plan is not available on the current
     *             day. @AIGeneratedComment.
     */
    @Override
    public void checkPlanIsAvailableToPurchaseByDay() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.checkPlanIsAvailableToPurchaseByDay();
    }


    /**
     * Returns the active of this plan.
     *
     * @return the active of this plan
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the allowed roles of this plan.
     *
     * @return the allowed roles of this plan
     */
    @Override
    public String getAllowedRoles()
    {
        return model.getAllowedRoles();
    }


    /**
     * Returns the auto approve of this plan.
     *
     * @return the auto approve of this plan
     */
    @Override
    public boolean getAutoApprove()
    {
        return model.getAutoApprove();
    }


    /**
     * Returns the available on days of this plan.
     *
     * @return the available on days of this plan
     */
    @Override
    public int getAvailableOnDays()
    {
        return model.getAvailableOnDays();
    }


    /**
     * Returns the billing policy index of this plan.
     *
     * @return the billing policy index of this plan
     */
    @Override
    public long getBillingPolicyIndex()
    {
        return model.getBillingPolicyIndex();
    }


    /**
     * Returns the company ID of this plan.
     *
     * @return the company ID of this plan
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom info1 of this plan.
     *
     * @return the custom info1 of this plan
     */
    @Override
    public String getCustomInfo1()
    {
        return model.getCustomInfo1();
    }


    /**
     * Returns the custom info2 of this plan.
     *
     * @return the custom info2 of this plan
     */
    @Override
    public String getCustomInfo2()
    {
        return model.getCustomInfo2();
    }


    /**
     * Returns the custom info3 of this plan.
     *
     * @return the custom info3 of this plan
     */
    @Override
    public String getCustomInfo3()
    {
        return model.getCustomInfo3();
    }


    /**
     * Returns the custom info4 of this plan.
     *
     * @return the custom info4 of this plan
     */
    @Override
    public String getCustomInfo4()
    {
        return model.getCustomInfo4();
    }


    /**
     * Returns the description of this plan.
     *
     * @return the description of this plan
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the end date of this plan.
     *
     * @return the end date of this plan
     */
    @Override
    public Date getEndDate()
    {
        return model.getEndDate();
    }


    /**
     * Returns the plan index of this plan.
     *
     * @return the plan index of this plan
     */
    @Override
    public long getPlanIndex()
    {
        return model.getPlanIndex();
    }


    /**
     * Returns the plan name of this plan.
     *
     * @return the plan name of this plan
     */
    @Override
    public String getPlanName()
    {
        return model.getPlanName();
    }


    /**
     * Returns the primary key of this plan.
     *
     * @return the primary key of this plan
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the start date of this plan.
     *
     * @return the start date of this plan
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    /**
     * Returns <code>true</code> if this plan is active.
     *
     * @return <code>true</code> if this plan is active; <code>false</code> otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    /**
     * Returns <code>true</code> if this plan is auto approve.
     *
     * @return <code>true</code> if this plan is auto approve; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isAutoApprove()
    {
        return model.isAutoApprove();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this plan is active.
     *
     * @param active the active of this plan
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets the allowed roles of this plan.
     *
     * @param allowedRoles the allowed roles of this plan
     */
    @Override
    public void setAllowedRoles(String allowedRoles)
    {
        model.setAllowedRoles(allowedRoles);
    }


    /**
     * Sets whether this plan is auto approve.
     *
     * @param autoApprove the auto approve of this plan
     */
    @Override
    public void setAutoApprove(boolean autoApprove)
    {
        model.setAutoApprove(autoApprove);
    }


    /**
     * Sets the available on days of this plan.
     *
     * @param availableOnDays the available on days of this plan
     */
    @Override
    public void setAvailableOnDays(int availableOnDays)
    {
        model.setAvailableOnDays(availableOnDays);
    }


    /**
     * Sets the billing policy index of this plan.
     *
     * @param billingPolicyIndex the billing policy index of this plan
     */
    @Override
    public void setBillingPolicyIndex(long billingPolicyIndex)
    {
        model.setBillingPolicyIndex(billingPolicyIndex);
    }


    /**
     * Sets the company ID of this plan.
     *
     * @param companyId the company ID of this plan
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom info1 of this plan.
     *
     * @param customInfo1 the custom info1 of this plan
     */
    @Override
    public void setCustomInfo1(String customInfo1)
    {
        model.setCustomInfo1(customInfo1);
    }


    /**
     * Sets the custom info2 of this plan.
     *
     * @param customInfo2 the custom info2 of this plan
     */
    @Override
    public void setCustomInfo2(String customInfo2)
    {
        model.setCustomInfo2(customInfo2);
    }


    /**
     * Sets the custom info3 of this plan.
     *
     * @param customInfo3 the custom info3 of this plan
     */
    @Override
    public void setCustomInfo3(String customInfo3)
    {
        model.setCustomInfo3(customInfo3);
    }


    /**
     * Sets the custom info4 of this plan.
     *
     * @param customInfo4 the custom info4 of this plan
     */
    @Override
    public void setCustomInfo4(String customInfo4)
    {
        model.setCustomInfo4(customInfo4);
    }


    /**
     * Sets the description of this plan.
     *
     * @param description the description of this plan
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the end date of this plan.
     *
     * @param endDate the end date of this plan
     */
    @Override
    public void setEndDate(Date endDate)
    {
        model.setEndDate(endDate);
    }


    /**
     * Sets the plan index of this plan.
     *
     * @param planIndex the plan index of this plan
     */
    @Override
    public void setPlanIndex(long planIndex)
    {
        model.setPlanIndex(planIndex);
    }


    /**
     * Sets the plan name of this plan.
     *
     * @param planName the plan name of this plan
     */
    @Override
    public void setPlanName(String planName)
    {
        model.setPlanName(planName);
    }


    /**
     * Sets the primary key of this plan.
     *
     * @param primaryKey the primary key of this plan
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the start date of this plan.
     *
     * @param startDate the start date of this plan
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    /**
     * Performs validation checks to ensure the plan is eligible for purchase.
     *
     * This method encompasses various checks such as availability, restrictions, and
     * prerequisites. If any validation fails, an AlepoRollBackException is thrown to
     * indicate the purchase cannot proceed.
     *
     * @throws AlepoRollBackException if the validation fails and the purchase cannot
     *             proceed. @AIGeneratedComment.
     */
    @Override
    public void validatePlanForPurchase() throws com.alepo.se.administrator.custom.exception.AlepoRollBackException
    {
        model.validatePlanForPurchase();
    }


    @Override
    protected PlanWrapper wrap(Plan plan)
    {
        return new PlanWrapper(plan);
    }
}