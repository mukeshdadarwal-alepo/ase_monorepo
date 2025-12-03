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
package com.alepo.se.crm.billing.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ManualBilling}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ManualBilling
 * @generated
 */
public class ManualBillingWrapper extends BaseModelWrapper<ManualBilling> implements ManualBilling, ModelWrapper<ManualBilling>
{

    public ManualBillingWrapper(ManualBilling manualBilling)
    {
        super(manualBilling);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("manualBillingIndex", getManualBillingIndex());
        attributes.put("createDate", getCreateDate());
        attributes.put("type", getType());
        attributes.put("userIndex", getUserIndex());
        attributes.put("creator", getCreator());
        attributes.put("charge", getCharge());
        attributes.put("remark", getRemark());
        attributes.put("chargeGlCode", getChargeGlCode());
        attributes.put("chargePolicyIndex", getChargePolicyIndex());
        attributes.put("status", getStatus());
        attributes.put("info1", getInfo1());
        attributes.put("info2", getInfo2());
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
        Long manualBillingIndex = (Long) attributes.get("manualBillingIndex");
        if (manualBillingIndex != null)
        {
            setManualBillingIndex(manualBillingIndex);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Integer type = (Integer) attributes.get("type");
        if (type != null)
        {
            setType(type);
        }
        Long userIndex = (Long) attributes.get("userIndex");
        if (userIndex != null)
        {
            setUserIndex(userIndex);
        }
        Long creator = (Long) attributes.get("creator");
        if (creator != null)
        {
            setCreator(creator);
        }
        Float charge = (Float) attributes.get("charge");
        if (charge != null)
        {
            setCharge(charge);
        }
        String remark = (String) attributes.get("remark");
        if (remark != null)
        {
            setRemark(remark);
        }
        Integer chargeGlCode = (Integer) attributes.get("chargeGlCode");
        if (chargeGlCode != null)
        {
            setChargeGlCode(chargeGlCode);
        }
        Integer chargePolicyIndex = (Integer) attributes.get("chargePolicyIndex");
        if (chargePolicyIndex != null)
        {
            setChargePolicyIndex(chargePolicyIndex);
        }
        Integer status = (Integer) attributes.get("status");
        if (status != null)
        {
            setStatus(status);
        }
        String info1 = (String) attributes.get("info1");
        if (info1 != null)
        {
            setInfo1(info1);
        }
        String info2 = (String) attributes.get("info2");
        if (info2 != null)
        {
            setInfo2(info2);
        }
    }


    /**
     * Returns the charge of this manual billing.
     *
     * @return the charge of this manual billing
     */
    @Override
    public float getCharge()
    {
        return model.getCharge();
    }


    /**
     * Returns the charge gl code of this manual billing.
     *
     * @return the charge gl code of this manual billing
     */
    @Override
    public int getChargeGlCode()
    {
        return model.getChargeGlCode();
    }


    /**
     * Returns the charge policy index of this manual billing.
     *
     * @return the charge policy index of this manual billing
     */
    @Override
    public int getChargePolicyIndex()
    {
        return model.getChargePolicyIndex();
    }


    /**
     * Returns the company ID of this manual billing.
     *
     * @return the company ID of this manual billing
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this manual billing.
     *
     * @return the create date of this manual billing
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the creator of this manual billing.
     *
     * @return the creator of this manual billing
     */
    @Override
    public long getCreator()
    {
        return model.getCreator();
    }


    /**
     * Returns the info1 of this manual billing.
     *
     * @return the info1 of this manual billing
     */
    @Override
    public String getInfo1()
    {
        return model.getInfo1();
    }


    /**
     * Returns the info2 of this manual billing.
     *
     * @return the info2 of this manual billing
     */
    @Override
    public String getInfo2()
    {
        return model.getInfo2();
    }


    /**
     * Returns the manual billing index of this manual billing.
     *
     * @return the manual billing index of this manual billing
     */
    @Override
    public long getManualBillingIndex()
    {
        return model.getManualBillingIndex();
    }


    /**
     * Returns the primary key of this manual billing.
     *
     * @return the primary key of this manual billing
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the remark of this manual billing.
     *
     * @return the remark of this manual billing
     */
    @Override
    public String getRemark()
    {
        return model.getRemark();
    }


    /**
     * Returns the status of this manual billing.
     *
     * @return the status of this manual billing
     */
    @Override
    public int getStatus()
    {
        return model.getStatus();
    }


    /**
     * Returns the type of this manual billing.
     *
     * @return the type of this manual billing
     */
    @Override
    public int getType()
    {
        return model.getType();
    }


    /**
     * Returns the user index of this manual billing.
     *
     * @return the user index of this manual billing
     */
    @Override
    public long getUserIndex()
    {
        return model.getUserIndex();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the charge of this manual billing.
     *
     * @param charge the charge of this manual billing
     */
    @Override
    public void setCharge(float charge)
    {
        model.setCharge(charge);
    }


    /**
     * Sets the charge gl code of this manual billing.
     *
     * @param chargeGlCode the charge gl code of this manual billing
     */
    @Override
    public void setChargeGlCode(int chargeGlCode)
    {
        model.setChargeGlCode(chargeGlCode);
    }


    /**
     * Sets the charge policy index of this manual billing.
     *
     * @param chargePolicyIndex the charge policy index of this manual billing
     */
    @Override
    public void setChargePolicyIndex(int chargePolicyIndex)
    {
        model.setChargePolicyIndex(chargePolicyIndex);
    }


    /**
     * Sets the company ID of this manual billing.
     *
     * @param companyId the company ID of this manual billing
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this manual billing.
     *
     * @param createDate the create date of this manual billing
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the creator of this manual billing.
     *
     * @param creator the creator of this manual billing
     */
    @Override
    public void setCreator(long creator)
    {
        model.setCreator(creator);
    }


    /**
     * Sets the info1 of this manual billing.
     *
     * @param info1 the info1 of this manual billing
     */
    @Override
    public void setInfo1(String info1)
    {
        model.setInfo1(info1);
    }


    /**
     * Sets the info2 of this manual billing.
     *
     * @param info2 the info2 of this manual billing
     */
    @Override
    public void setInfo2(String info2)
    {
        model.setInfo2(info2);
    }


    /**
     * Sets the manual billing index of this manual billing.
     *
     * @param manualBillingIndex the manual billing index of this manual billing
     */
    @Override
    public void setManualBillingIndex(long manualBillingIndex)
    {
        model.setManualBillingIndex(manualBillingIndex);
    }


    /**
     * Sets the primary key of this manual billing.
     *
     * @param primaryKey the primary key of this manual billing
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the remark of this manual billing.
     *
     * @param remark the remark of this manual billing
     */
    @Override
    public void setRemark(String remark)
    {
        model.setRemark(remark);
    }


    /**
     * Sets the status of this manual billing.
     *
     * @param status the status of this manual billing
     */
    @Override
    public void setStatus(int status)
    {
        model.setStatus(status);
    }


    /**
     * Sets the type of this manual billing.
     *
     * @param type the type of this manual billing
     */
    @Override
    public void setType(int type)
    {
        model.setType(type);
    }


    /**
     * Sets the user index of this manual billing.
     *
     * @param userIndex the user index of this manual billing
     */
    @Override
    public void setUserIndex(long userIndex)
    {
        model.setUserIndex(userIndex);
    }


    @Override
    protected ManualBillingWrapper wrap(ManualBilling manualBilling)
    {
        return new ManualBillingWrapper(manualBilling);
    }
}