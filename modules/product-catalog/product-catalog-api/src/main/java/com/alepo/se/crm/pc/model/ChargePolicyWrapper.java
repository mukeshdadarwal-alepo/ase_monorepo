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
 * This class is a wrapper for {@link ChargePolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ChargePolicy
 * @generated
 */
public class ChargePolicyWrapper extends BaseModelWrapper<ChargePolicy> implements ChargePolicy, ModelWrapper<ChargePolicy>
{

    public ChargePolicyWrapper(ChargePolicy chargePolicy)
    {
        super(chargePolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("chargePolicyIndex", getChargePolicyIndex());
        attributes.put("chargeType", getChargeType());
        attributes.put("chargePolicyName", getChargePolicyName());
        attributes.put("chargePolicyDescription", getChargePolicyDescription());
        attributes.put("active", isActive());
        attributes.put("glcode", getGlcode());
        attributes.put("charge", getCharge());
        attributes.put("taxPolicy", getTaxPolicy());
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
        Long chargePolicyIndex = (Long) attributes.get("chargePolicyIndex");
        if (chargePolicyIndex != null)
        {
            setChargePolicyIndex(chargePolicyIndex);
        }
        Integer chargeType = (Integer) attributes.get("chargeType");
        if (chargeType != null)
        {
            setChargeType(chargeType);
        }
        String chargePolicyName = (String) attributes.get("chargePolicyName");
        if (chargePolicyName != null)
        {
            setChargePolicyName(chargePolicyName);
        }
        String chargePolicyDescription = (String) attributes.get("chargePolicyDescription");
        if (chargePolicyDescription != null)
        {
            setChargePolicyDescription(chargePolicyDescription);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        Integer glcode = (Integer) attributes.get("glcode");
        if (glcode != null)
        {
            setGlcode(glcode);
        }
        Double charge = (Double) attributes.get("charge");
        if (charge != null)
        {
            setCharge(charge);
        }
        Integer taxPolicy = (Integer) attributes.get("taxPolicy");
        if (taxPolicy != null)
        {
            setTaxPolicy(taxPolicy);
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
        Long customNumField1 = (Long) attributes.get("customNumField1");
        if (customNumField1 != null)
        {
            setCustomNumField1(customNumField1);
        }
        Long customNumField2 = (Long) attributes.get("customNumField2");
        if (customNumField2 != null)
        {
            setCustomNumField2(customNumField2);
        }
        Long customNumField3 = (Long) attributes.get("customNumField3");
        if (customNumField3 != null)
        {
            setCustomNumField3(customNumField3);
        }
        Long customNumField4 = (Long) attributes.get("customNumField4");
        if (customNumField4 != null)
        {
            setCustomNumField4(customNumField4);
        }
        Long customNumField5 = (Long) attributes.get("customNumField5");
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
    }


    /**
     * Returns the active of this charge policy.
     *
     * @return the active of this charge policy
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the charge of this charge policy.
     *
     * @return the charge of this charge policy
     */
    @Override
    public double getCharge()
    {
        return model.getCharge();
    }


    /**
     * Returns the charge policy description of this charge policy.
     *
     * @return the charge policy description of this charge policy
     */
    @Override
    public String getChargePolicyDescription()
    {
        return model.getChargePolicyDescription();
    }


    /**
     * Returns the charge policy index of this charge policy.
     *
     * @return the charge policy index of this charge policy
     */
    @Override
    public long getChargePolicyIndex()
    {
        return model.getChargePolicyIndex();
    }


    /**
     * Returns the charge policy name of this charge policy.
     *
     * @return the charge policy name of this charge policy
     */
    @Override
    public String getChargePolicyName()
    {
        return model.getChargePolicyName();
    }


    /**
     * Returns the charge type of this charge policy.
     *
     * @return the charge type of this charge policy
     */
    @Override
    public int getChargeType()
    {
        return model.getChargeType();
    }


    /**
     * Returns the company ID of this charge policy.
     *
     * @return the company ID of this charge policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the custom date1 of this charge policy.
     *
     * @return the custom date1 of this charge policy
     */
    @Override
    public Date getCustomDate1()
    {
        return model.getCustomDate1();
    }


    /**
     * Returns the custom date2 of this charge policy.
     *
     * @return the custom date2 of this charge policy
     */
    @Override
    public Date getCustomDate2()
    {
        return model.getCustomDate2();
    }


    /**
     * Returns the custom date3 of this charge policy.
     *
     * @return the custom date3 of this charge policy
     */
    @Override
    public Date getCustomDate3()
    {
        return model.getCustomDate3();
    }


    /**
     * Returns the custom date4 of this charge policy.
     *
     * @return the custom date4 of this charge policy
     */
    @Override
    public Date getCustomDate4()
    {
        return model.getCustomDate4();
    }


    /**
     * Returns the custom date5 of this charge policy.
     *
     * @return the custom date5 of this charge policy
     */
    @Override
    public Date getCustomDate5()
    {
        return model.getCustomDate5();
    }


    /**
     * Returns the custom field1 of this charge policy.
     *
     * @return the custom field1 of this charge policy
     */
    @Override
    public String getCustomField1()
    {
        return model.getCustomField1();
    }


    /**
     * Returns the custom field2 of this charge policy.
     *
     * @return the custom field2 of this charge policy
     */
    @Override
    public String getCustomField2()
    {
        return model.getCustomField2();
    }


    /**
     * Returns the custom field3 of this charge policy.
     *
     * @return the custom field3 of this charge policy
     */
    @Override
    public String getCustomField3()
    {
        return model.getCustomField3();
    }


    /**
     * Returns the custom field4 of this charge policy.
     *
     * @return the custom field4 of this charge policy
     */
    @Override
    public String getCustomField4()
    {
        return model.getCustomField4();
    }


    /**
     * Returns the custom field5 of this charge policy.
     *
     * @return the custom field5 of this charge policy
     */
    @Override
    public String getCustomField5()
    {
        return model.getCustomField5();
    }


    /**
     * Returns the custom num field1 of this charge policy.
     *
     * @return the custom num field1 of this charge policy
     */
    @Override
    public long getCustomNumField1()
    {
        return model.getCustomNumField1();
    }


    /**
     * Returns the custom num field2 of this charge policy.
     *
     * @return the custom num field2 of this charge policy
     */
    @Override
    public long getCustomNumField2()
    {
        return model.getCustomNumField2();
    }


    /**
     * Returns the custom num field3 of this charge policy.
     *
     * @return the custom num field3 of this charge policy
     */
    @Override
    public long getCustomNumField3()
    {
        return model.getCustomNumField3();
    }


    /**
     * Returns the custom num field4 of this charge policy.
     *
     * @return the custom num field4 of this charge policy
     */
    @Override
    public long getCustomNumField4()
    {
        return model.getCustomNumField4();
    }


    /**
     * Returns the custom num field5 of this charge policy.
     *
     * @return the custom num field5 of this charge policy
     */
    @Override
    public long getCustomNumField5()
    {
        return model.getCustomNumField5();
    }


    /**
     * Returns the glcode of this charge policy.
     *
     * @return the glcode of this charge policy
     */
    @Override
    public int getGlcode()
    {
        return model.getGlcode();
    }


    /**
     * Returns the primary key of this charge policy.
     *
     * @return the primary key of this charge policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the tax policy of this charge policy.
     *
     * @return the tax policy of this charge policy
     */
    @Override
    public int getTaxPolicy()
    {
        return model.getTaxPolicy();
    }


    /**
     * Returns <code>true</code> if this charge policy is active.
     *
     * @return <code>true</code> if this charge policy is active; <code>false</code>
     *         otherwise
     */
    @Override
    public boolean isActive()
    {
        return model.isActive();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets whether this charge policy is active.
     *
     * @param active the active of this charge policy
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets the charge of this charge policy.
     *
     * @param charge the charge of this charge policy
     */
    @Override
    public void setCharge(double charge)
    {
        model.setCharge(charge);
    }


    /**
     * Sets the charge policy description of this charge policy.
     *
     * @param chargePolicyDescription the charge policy description of this charge policy
     */
    @Override
    public void setChargePolicyDescription(String chargePolicyDescription)
    {
        model.setChargePolicyDescription(chargePolicyDescription);
    }


    /**
     * Sets the charge policy index of this charge policy.
     *
     * @param chargePolicyIndex the charge policy index of this charge policy
     */
    @Override
    public void setChargePolicyIndex(long chargePolicyIndex)
    {
        model.setChargePolicyIndex(chargePolicyIndex);
    }


    /**
     * Sets the charge policy name of this charge policy.
     *
     * @param chargePolicyName the charge policy name of this charge policy
     */
    @Override
    public void setChargePolicyName(String chargePolicyName)
    {
        model.setChargePolicyName(chargePolicyName);
    }


    /**
     * Sets the charge type of this charge policy.
     *
     * @param chargeType the charge type of this charge policy
     */
    @Override
    public void setChargeType(int chargeType)
    {
        model.setChargeType(chargeType);
    }


    /**
     * Sets the company ID of this charge policy.
     *
     * @param companyId the company ID of this charge policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the custom date1 of this charge policy.
     *
     * @param customDate1 the custom date1 of this charge policy
     */
    @Override
    public void setCustomDate1(Date customDate1)
    {
        model.setCustomDate1(customDate1);
    }


    /**
     * Sets the custom date2 of this charge policy.
     *
     * @param customDate2 the custom date2 of this charge policy
     */
    @Override
    public void setCustomDate2(Date customDate2)
    {
        model.setCustomDate2(customDate2);
    }


    /**
     * Sets the custom date3 of this charge policy.
     *
     * @param customDate3 the custom date3 of this charge policy
     */
    @Override
    public void setCustomDate3(Date customDate3)
    {
        model.setCustomDate3(customDate3);
    }


    /**
     * Sets the custom date4 of this charge policy.
     *
     * @param customDate4 the custom date4 of this charge policy
     */
    @Override
    public void setCustomDate4(Date customDate4)
    {
        model.setCustomDate4(customDate4);
    }


    /**
     * Sets the custom date5 of this charge policy.
     *
     * @param customDate5 the custom date5 of this charge policy
     */
    @Override
    public void setCustomDate5(Date customDate5)
    {
        model.setCustomDate5(customDate5);
    }


    /**
     * Sets the custom field1 of this charge policy.
     *
     * @param customField1 the custom field1 of this charge policy
     */
    @Override
    public void setCustomField1(String customField1)
    {
        model.setCustomField1(customField1);
    }


    /**
     * Sets the custom field2 of this charge policy.
     *
     * @param customField2 the custom field2 of this charge policy
     */
    @Override
    public void setCustomField2(String customField2)
    {
        model.setCustomField2(customField2);
    }


    /**
     * Sets the custom field3 of this charge policy.
     *
     * @param customField3 the custom field3 of this charge policy
     */
    @Override
    public void setCustomField3(String customField3)
    {
        model.setCustomField3(customField3);
    }


    /**
     * Sets the custom field4 of this charge policy.
     *
     * @param customField4 the custom field4 of this charge policy
     */
    @Override
    public void setCustomField4(String customField4)
    {
        model.setCustomField4(customField4);
    }


    /**
     * Sets the custom field5 of this charge policy.
     *
     * @param customField5 the custom field5 of this charge policy
     */
    @Override
    public void setCustomField5(String customField5)
    {
        model.setCustomField5(customField5);
    }


    /**
     * Sets the custom num field1 of this charge policy.
     *
     * @param customNumField1 the custom num field1 of this charge policy
     */
    @Override
    public void setCustomNumField1(long customNumField1)
    {
        model.setCustomNumField1(customNumField1);
    }


    /**
     * Sets the custom num field2 of this charge policy.
     *
     * @param customNumField2 the custom num field2 of this charge policy
     */
    @Override
    public void setCustomNumField2(long customNumField2)
    {
        model.setCustomNumField2(customNumField2);
    }


    /**
     * Sets the custom num field3 of this charge policy.
     *
     * @param customNumField3 the custom num field3 of this charge policy
     */
    @Override
    public void setCustomNumField3(long customNumField3)
    {
        model.setCustomNumField3(customNumField3);
    }


    /**
     * Sets the custom num field4 of this charge policy.
     *
     * @param customNumField4 the custom num field4 of this charge policy
     */
    @Override
    public void setCustomNumField4(long customNumField4)
    {
        model.setCustomNumField4(customNumField4);
    }


    /**
     * Sets the custom num field5 of this charge policy.
     *
     * @param customNumField5 the custom num field5 of this charge policy
     */
    @Override
    public void setCustomNumField5(long customNumField5)
    {
        model.setCustomNumField5(customNumField5);
    }


    /**
     * Sets the glcode of this charge policy.
     *
     * @param glcode the glcode of this charge policy
     */
    @Override
    public void setGlcode(int glcode)
    {
        model.setGlcode(glcode);
    }


    /**
     * Sets the primary key of this charge policy.
     *
     * @param primaryKey the primary key of this charge policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the tax policy of this charge policy.
     *
     * @param taxPolicy the tax policy of this charge policy
     */
    @Override
    public void setTaxPolicy(int taxPolicy)
    {
        model.setTaxPolicy(taxPolicy);
    }


    @Override
    protected ChargePolicyWrapper wrap(ChargePolicy chargePolicy)
    {
        return new ChargePolicyWrapper(chargePolicy);
    }
}