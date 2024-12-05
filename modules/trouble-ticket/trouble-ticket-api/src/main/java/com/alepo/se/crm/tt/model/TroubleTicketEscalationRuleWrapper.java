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
package com.alepo.se.crm.tt.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link TroubleTicketEscalationRule}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRule
 * @generated
 */
public class TroubleTicketEscalationRuleWrapper extends BaseModelWrapper<TroubleTicketEscalationRule>
        implements
            ModelWrapper<TroubleTicketEscalationRule>,
            TroubleTicketEscalationRule
{

    public TroubleTicketEscalationRuleWrapper(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        super(troubleTicketEscalationRule);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("troubleTicketEscalationRuleIndex", getTroubleTicketEscalationRuleIndex());
        attributes.put("categoryIndex", getCategoryIndex());
        attributes.put("subCategoryIndex", getSubCategoryIndex());
        attributes.put("escalationTime", getEscalationTime());
        attributes.put("autoAssignTo", getAutoAssignTo());
        attributes.put("createDate", getCreateDate());
        attributes.put("active", isActive());
        attributes.put("userRoleNames", getUserRoleNames());
        attributes.put("customField1", getCustomField1());
        attributes.put("customField2", getCustomField2());
        attributes.put("customField3", getCustomField3());
        attributes.put("customField4", getCustomField4());
        attributes.put("customField5", getCustomField5());
        attributes.put("customNumField1", getCustomNumField1());
        attributes.put("customNumField2", getCustomNumField2());
        attributes.put("customNumField3", getCustomNumField3());
        attributes.put("customNumField4", getCustomNumField4());
        attributes.put("customNumField5", getCustomNumField5());
        attributes.put("customDate1", getCustomDate1());
        attributes.put("customDate2", getCustomDate2());
        attributes.put("customDate3", getCustomDate3());
        attributes.put("customDate4", getCustomDate4());
        attributes.put("customDate5", getCustomDate5());
        attributes.put("assignedTo", isAssignedTo());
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
        Long troubleTicketEscalationRuleIndex = (Long) attributes.get("troubleTicketEscalationRuleIndex");
        if (troubleTicketEscalationRuleIndex != null)
        {
            setTroubleTicketEscalationRuleIndex(troubleTicketEscalationRuleIndex);
        }
        Long categoryIndex = (Long) attributes.get("categoryIndex");
        if (categoryIndex != null)
        {
            setCategoryIndex(categoryIndex);
        }
        Long subCategoryIndex = (Long) attributes.get("subCategoryIndex");
        if (subCategoryIndex != null)
        {
            setSubCategoryIndex(subCategoryIndex);
        }
        Integer escalationTime = (Integer) attributes.get("escalationTime");
        if (escalationTime != null)
        {
            setEscalationTime(escalationTime);
        }
        String autoAssignTo = (String) attributes.get("autoAssignTo");
        if (autoAssignTo != null)
        {
            setAutoAssignTo(autoAssignTo);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        String userRoleNames = (String) attributes.get("userRoleNames");
        if (userRoleNames != null)
        {
            setUserRoleNames(userRoleNames);
        }
        String customField1 = (String) attributes.get("customField1");
        if (customField1 != null)
        {
            setCustomField1(customField1);
        }
        String customField2 = (String) attributes.get("customField2");
        if (customField2 != null)
        {
            setCustomField2(customField2);
        }
        String customField3 = (String) attributes.get("customField3");
        if (customField3 != null)
        {
            setCustomField3(customField3);
        }
        String customField4 = (String) attributes.get("customField4");
        if (customField4 != null)
        {
            setCustomField4(customField4);
        }
        String customField5 = (String) attributes.get("customField5");
        if (customField5 != null)
        {
            setCustomField5(customField5);
        }
        Double customNumField1 = (Double) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Double customNumField2 = (Double) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Double customNumField3 = (Double) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Double customNumField4 = (Double) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Double customNumField5 = (Double) attributes.get("customNumField5");
        if (customNumField5 != null)
        {
            setCustomNumField5(customNumField5);
        }
        Date customDate1 = (Date) attributes.get("customDate1");
        if (customDate1 != null)
        {
            setCustomDate1(customDate1);
        }
        Date customDate2 = (Date) attributes.get("customDate2");
        if (customDate2 != null)
        {
            setCustomDate2(customDate2);
        }
        Date customDate3 = (Date) attributes.get("customDate3");
        if (customDate3 != null)
        {
            setCustomDate3(customDate3);
        }
        Date customDate4 = (Date) attributes.get("customDate4");
        if (customDate4 != null)
        {
            setCustomDate4(customDate4);
        }
        Date customDate5 = (Date) attributes.get("customDate5");
        if (customDate5 != null)
        {
            setCustomDate5(customDate5);
        }
        Boolean assignedTo = (Boolean) attributes.get("assignedTo");
        if (assignedTo != null)
        {
            setAssignedTo(assignedTo);
        }
    }


    /**
     * Returns the active of this trouble ticket escalation rule.
     *
     * @return the active of this trouble ticket escalation rule
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the assigned to of this trouble ticket escalation rule.
     *
     * @return the assigned to of this trouble ticket escalation rule
     */
    @Override
    public boolean getAssignedTo()
    {
        return model.getAssignedTo();
    }


    /**
     * Returns the auto assign to of this trouble ticket escalation rule.
     *
     * @return the auto assign to of this trouble ticket escalation rule
     */
    @Override
    public String getAutoAssignTo()
    {
        return model.getAutoAssignTo();
    }


    /**
     * Returns the category index of this trouble ticket escalation rule.
     *
     * @return the category index of this trouble ticket escalation rule
     */
    @Override
    public long getCategoryIndex()
    {
        return model.getCategoryIndex();
    }


    /**
     * Returns the company ID of this trouble ticket escalation rule.
     *
     * @return the company ID of this trouble ticket escalation rule
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this trouble ticket escalation rule.
     *
     * @return the create date of this trouble ticket escalation rule
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the custom date1 of this trouble ticket escalation rule.
     *
     * @return the custom date1 of this trouble ticket escalation rule
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this trouble ticket escalation rule.
     *
     * @return the custom date2 of this trouble ticket escalation rule
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this trouble ticket escalation rule.
     *
     * @return the custom date3 of this trouble ticket escalation rule
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this trouble ticket escalation rule.
     *
     * @return the custom date4 of this trouble ticket escalation rule
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this trouble ticket escalation rule.
     *
     * @return the custom date5 of this trouble ticket escalation rule
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this trouble ticket escalation rule.
     *
     * @return the custom field1 of this trouble ticket escalation rule
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this trouble ticket escalation rule.
     *
     * @return the custom field2 of this trouble ticket escalation rule
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this trouble ticket escalation rule.
     *
     * @return the custom field3 of this trouble ticket escalation rule
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this trouble ticket escalation rule.
     *
     * @return the custom field4 of this trouble ticket escalation rule
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this trouble ticket escalation rule.
     *
     * @return the custom field5 of this trouble ticket escalation rule
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this trouble ticket escalation rule.
     *
     * @return the custom num field1 of this trouble ticket escalation rule
     */
    @Override
    public double getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this trouble ticket escalation rule.
     *
     * @return the custom num field2 of this trouble ticket escalation rule
     */
    @Override
    public double getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this trouble ticket escalation rule.
     *
     * @return the custom num field3 of this trouble ticket escalation rule
     */
    @Override
    public double getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this trouble ticket escalation rule.
     *
     * @return the custom num field4 of this trouble ticket escalation rule
     */
    @Override
    public double getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this trouble ticket escalation rule.
     *
     * @return the custom num field5 of this trouble ticket escalation rule
     */
    @Override
    public double getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the escalation time of this trouble ticket escalation rule.
     *
     * @return the escalation time of this trouble ticket escalation rule
     */
    @Override
    public int getEscalationTime()
    {
        return model.getEscalationTime();
    }


    /**
     * Returns the primary key of this trouble ticket escalation rule.
     *
     * @return the primary key of this trouble ticket escalation rule
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the sub category index of this trouble ticket escalation rule.
     *
     * @return the sub category index of this trouble ticket escalation rule
     */
    @Override
    public long getSubCategoryIndex()
    {
        return model.getSubCategoryIndex();
    }


    /**
     * Returns the trouble ticket escalation rule index of this trouble ticket escalation
     * rule.
     *
     * @return the trouble ticket escalation rule index of this trouble ticket escalation
     *         rule
     */
    @Override
    public long getTroubleTicketEscalationRuleIndex()
    {
        return model.getTroubleTicketEscalationRuleIndex();
    }


    /**
     * Returns the user role names of this trouble ticket escalation rule.
     *
     * @return the user role names of this trouble ticket escalation rule
     */
    @Override
    public String getUserRoleNames()
    {
        return model.getUserRoleNames();
    }


    /**
     * Returns <code>true</code> if this trouble ticket escalation rule is active.
     *
     * @return <code>true</code> if this trouble ticket escalation rule is active;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    /**
     * Returns <code>true</code> if this trouble ticket escalation rule is assigned to.
     *
     * @return <code>true</code> if this trouble ticket escalation rule is assigned to;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isAssignedTo()
    {
        return model.isAssignedTo();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this trouble ticket escalation rule is active.
     *
     * @param active the active of this trouble ticket escalation rule
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets whether this trouble ticket escalation rule is assigned to.
     *
     * @param assignedTo the assigned to of this trouble ticket escalation rule
     */
    @Override
    public void setAssignedTo(boolean assignedTo)
    {
        model.setAssignedTo(assignedTo);
    }


    /**
     * Sets the auto assign to of this trouble ticket escalation rule.
     *
     * @param autoAssignTo the auto assign to of this trouble ticket escalation rule
     */
    @Override
    public void setAutoAssignTo(String autoAssignTo)
    {
        model.setAutoAssignTo(autoAssignTo);
    }


    /**
     * Sets the category index of this trouble ticket escalation rule.
     *
     * @param categoryIndex the category index of this trouble ticket escalation rule
     */
    @Override
    public void setCategoryIndex(long categoryIndex)
    {
        model.setCategoryIndex(categoryIndex);
    }


    /**
     * Sets the company ID of this trouble ticket escalation rule.
     *
     * @param companyId the company ID of this trouble ticket escalation rule
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this trouble ticket escalation rule.
     *
     * @param createDate the create date of this trouble ticket escalation rule
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the custom date1 of this trouble ticket escalation rule.
     *
     * @param customDate1 the custom date1 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this trouble ticket escalation rule.
     *
     * @param customDate2 the custom date2 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this trouble ticket escalation rule.
     *
     * @param customDate3 the custom date3 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this trouble ticket escalation rule.
     *
     * @param customDate4 the custom date4 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this trouble ticket escalation rule.
     *
     * @param customDate5 the custom date5 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this trouble ticket escalation rule.
     *
     * @param customField1 the custom field1 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this trouble ticket escalation rule.
     *
     * @param customField2 the custom field2 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this trouble ticket escalation rule.
     *
     * @param customField3 the custom field3 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this trouble ticket escalation rule.
     *
     * @param customField4 the custom field4 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this trouble ticket escalation rule.
     *
     * @param customField5 the custom field5 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this trouble ticket escalation rule.
     *
     * @param customNumField1 the custom num field1 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomNumField1(double customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this trouble ticket escalation rule.
     *
     * @param customNumField2 the custom num field2 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomNumField2(double customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this trouble ticket escalation rule.
     *
     * @param customNumField3 the custom num field3 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomNumField3(double customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this trouble ticket escalation rule.
     *
     * @param customNumField4 the custom num field4 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomNumField4(double customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this trouble ticket escalation rule.
     *
     * @param customNumField5 the custom num field5 of this trouble ticket escalation rule
     */
    @Override
    public void setCustomNumField5(double customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the escalation time of this trouble ticket escalation rule.
     *
     * @param escalationTime the escalation time of this trouble ticket escalation rule
     */
    @Override
    public void setEscalationTime(int escalationTime)
    {
        model.setEscalationTime(escalationTime);
    }


    /**
     * Sets the primary key of this trouble ticket escalation rule.
     *
     * @param primaryKey the primary key of this trouble ticket escalation rule
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the sub category index of this trouble ticket escalation rule.
     *
     * @param subCategoryIndex the sub category index of this trouble ticket escalation
     *            rule
     */
    @Override
    public void setSubCategoryIndex(long subCategoryIndex)
    {
        model.setSubCategoryIndex(subCategoryIndex);
    }


    /**
     * Sets the trouble ticket escalation rule index of this trouble ticket escalation
     * rule.
     *
     * @param troubleTicketEscalationRuleIndex the trouble ticket escalation rule index of
     *            this trouble ticket escalation rule
     */
    @Override
    public void setTroubleTicketEscalationRuleIndex(long troubleTicketEscalationRuleIndex)
    {
        model.setTroubleTicketEscalationRuleIndex(troubleTicketEscalationRuleIndex);
    }


    /**
     * Sets the user role names of this trouble ticket escalation rule.
     *
     * @param userRoleNames the user role names of this trouble ticket escalation rule
     */
    @Override
    public void setUserRoleNames(String userRoleNames)
    {
        model.setUserRoleNames(userRoleNames);
    }


    @Override
    protected TroubleTicketEscalationRuleWrapper wrap(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return new TroubleTicketEscalationRuleWrapper(troubleTicketEscalationRule);
    }
}