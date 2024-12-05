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
 * This class is a wrapper for {@link CreditTransferPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferPolicy
 * @generated
 */
public class CreditTransferPolicyWrapper extends BaseModelWrapper<CreditTransferPolicy>
        implements
            CreditTransferPolicy,
            ModelWrapper<CreditTransferPolicy>
{

    public CreditTransferPolicyWrapper(CreditTransferPolicy creditTransferPolicy)
    {
        super(creditTransferPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("creditTransferPolicyIndex", getCreditTransferPolicyIndex());
        attributes.put("policyName", getPolicyName());
        attributes.put("allowedPlanIndex", getAllowedPlanIndex());
        attributes.put("destPlanIndex", getDestPlanIndex());
        attributes.put("allowedTransfer", getAllowedTransfer());
        attributes.put("dataCommissionUnit", getDataCommissionUnit());
        attributes.put("chargeAmount", getChargeAmount());
        attributes.put("dataCommission", getDataCommission());
        attributes.put("chargeAmountType", getChargeAmountType());
        attributes.put("dataCommissionType", getDataCommissionType());
        attributes.put("startDate", getStartDate());
        attributes.put("endDate", getEndDate());
        attributes.put("description", getDescription());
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
        Long creditTransferPolicyIndex = (Long) attributes.get("creditTransferPolicyIndex");
        if (creditTransferPolicyIndex != null)
        {
            setCreditTransferPolicyIndex(creditTransferPolicyIndex);
        }
        String policyName = (String) attributes.get("policyName");
        if (policyName != null)
        {
            setPolicyName(policyName);
        }
        String allowedPlanIndex = (String) attributes.get("allowedPlanIndex");
        if (allowedPlanIndex != null)
        {
            setAllowedPlanIndex(allowedPlanIndex);
        }
        String destPlanIndex = (String) attributes.get("destPlanIndex");
        if (destPlanIndex != null)
        {
            setDestPlanIndex(destPlanIndex);
        }
        String allowedTransfer = (String) attributes.get("allowedTransfer");
        if (allowedTransfer != null)
        {
            setAllowedTransfer(allowedTransfer);
        }
        String dataCommissionUnit = (String) attributes.get("dataCommissionUnit");
        if (dataCommissionUnit != null)
        {
            setDataCommissionUnit(dataCommissionUnit);
        }
        Double chargeAmount = (Double) attributes.get("chargeAmount");
        if (chargeAmount != null)
        {
            setChargeAmount(chargeAmount);
        }
        Double dataCommission = (Double) attributes.get("dataCommission");
        if (dataCommission != null)
        {
            setDataCommission(dataCommission);
        }
        Integer chargeAmountType = (Integer) attributes.get("chargeAmountType");
        if (chargeAmountType != null)
        {
            setChargeAmountType(chargeAmountType);
        }
        Integer dataCommissionType = (Integer) attributes.get("dataCommissionType");
        if (dataCommissionType != null)
        {
            setDataCommissionType(dataCommissionType);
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
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
    }


    /**
     * Returns the allowed plan index of this credit transfer policy.
     *
     * @return the allowed plan index of this credit transfer policy
     */
    @Override
    public String getAllowedPlanIndex()
    {
        return model.getAllowedPlanIndex();
    }


    /**
     * Returns the allowed transfer of this credit transfer policy.
     *
     * @return the allowed transfer of this credit transfer policy
     */
    @Override
    public String getAllowedTransfer()
    {
        return model.getAllowedTransfer();
    }


    /**
     * Returns the charge amount of this credit transfer policy.
     *
     * @return the charge amount of this credit transfer policy
     */
    @Override
    public double getChargeAmount()
    {
        return model.getChargeAmount();
    }


    /**
     * Returns the charge amount type of this credit transfer policy.
     *
     * @return the charge amount type of this credit transfer policy
     */
    @Override
    public Integer getChargeAmountType()
    {
        return model.getChargeAmountType();
    }


    /**
     * Returns the company ID of this credit transfer policy.
     *
     * @return the company ID of this credit transfer policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit transfer policy index of this credit transfer policy.
     *
     * @return the credit transfer policy index of this credit transfer policy
     */
    @Override
    public long getCreditTransferPolicyIndex()
    {
        return model.getCreditTransferPolicyIndex();
    }


    /**
     * Returns the data commission of this credit transfer policy.
     *
     * @return the data commission of this credit transfer policy
     */
    @Override
    public double getDataCommission()
    {
        return model.getDataCommission();
    }


    /**
     * Returns the data commission type of this credit transfer policy.
     *
     * @return the data commission type of this credit transfer policy
     */
    @Override
    public Integer getDataCommissionType()
    {
        return model.getDataCommissionType();
    }


    /**
     * Returns the data commission unit of this credit transfer policy.
     *
     * @return the data commission unit of this credit transfer policy
     */
    @Override
    public String getDataCommissionUnit()
    {
        return model.getDataCommissionUnit();
    }


    /**
     * Returns the description of this credit transfer policy.
     *
     * @return the description of this credit transfer policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the dest plan index of this credit transfer policy.
     *
     * @return the dest plan index of this credit transfer policy
     */
    @Override
    public String getDestPlanIndex()
    {
        return model.getDestPlanIndex();
    }


    /**
     * Returns the end date of this credit transfer policy.
     *
     * @return the end date of this credit transfer policy
     */
    @Override
    public Date getEndDate()
    {
        return model.getEndDate();
    }


    /**
     * Returns the policy name of this credit transfer policy.
     *
     * @return the policy name of this credit transfer policy
     */
    @Override
    public String getPolicyName()
    {
        return model.getPolicyName();
    }


    /**
     * Returns the primary key of this credit transfer policy.
     *
     * @return the primary key of this credit transfer policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the start date of this credit transfer policy.
     *
     * @return the start date of this credit transfer policy
     */
    @Override
    public Date getStartDate()
    {
        return model.getStartDate();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the allowed plan index of this credit transfer policy.
     *
     * @param allowedPlanIndex the allowed plan index of this credit transfer policy
     */
    @Override
    public void setAllowedPlanIndex(String allowedPlanIndex)
    {
        model.setAllowedPlanIndex(allowedPlanIndex);
    }


    /**
     * Sets the allowed transfer of this credit transfer policy.
     *
     * @param allowedTransfer the allowed transfer of this credit transfer policy
     */
    @Override
    public void setAllowedTransfer(String allowedTransfer)
    {
        model.setAllowedTransfer(allowedTransfer);
    }


    /**
     * Sets the charge amount of this credit transfer policy.
     *
     * @param chargeAmount the charge amount of this credit transfer policy
     */
    @Override
    public void setChargeAmount(double chargeAmount)
    {
        model.setChargeAmount(chargeAmount);
    }


    /**
     * Sets the charge amount type of this credit transfer policy.
     *
     * @param chargeAmountType the charge amount type of this credit transfer policy
     */
    @Override
    public void setChargeAmountType(Integer chargeAmountType)
    {
        model.setChargeAmountType(chargeAmountType);
    }


    /**
     * Sets the company ID of this credit transfer policy.
     *
     * @param companyId the company ID of this credit transfer policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit transfer policy index of this credit transfer policy.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index of this credit
     *            transfer policy
     */
    @Override
    public void setCreditTransferPolicyIndex(long creditTransferPolicyIndex)
    {
        model.setCreditTransferPolicyIndex(creditTransferPolicyIndex);
    }


    /**
     * Sets the data commission of this credit transfer policy.
     *
     * @param dataCommission the data commission of this credit transfer policy
     */
    @Override
    public void setDataCommission(double dataCommission)
    {
        model.setDataCommission(dataCommission);
    }


    /**
     * Sets the data commission type of this credit transfer policy.
     *
     * @param dataCommissionType the data commission type of this credit transfer policy
     */
    @Override
    public void setDataCommissionType(Integer dataCommissionType)
    {
        model.setDataCommissionType(dataCommissionType);
    }


    /**
     * Sets the data commission unit of this credit transfer policy.
     *
     * @param dataCommissionUnit the data commission unit of this credit transfer policy
     */
    @Override
    public void setDataCommissionUnit(String dataCommissionUnit)
    {
        model.setDataCommissionUnit(dataCommissionUnit);
    }


    /**
     * Sets the description of this credit transfer policy.
     *
     * @param description the description of this credit transfer policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the dest plan index of this credit transfer policy.
     *
     * @param destPlanIndex the dest plan index of this credit transfer policy
     */
    @Override
    public void setDestPlanIndex(String destPlanIndex)
    {
        model.setDestPlanIndex(destPlanIndex);
    }


    /**
     * Sets the end date of this credit transfer policy.
     *
     * @param endDate the end date of this credit transfer policy
     */
    @Override
    public void setEndDate(Date endDate)
    {
        model.setEndDate(endDate);
    }


    /**
     * Sets the policy name of this credit transfer policy.
     *
     * @param policyName the policy name of this credit transfer policy
     */
    @Override
    public void setPolicyName(String policyName)
    {
        model.setPolicyName(policyName);
    }


    /**
     * Sets the primary key of this credit transfer policy.
     *
     * @param primaryKey the primary key of this credit transfer policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the start date of this credit transfer policy.
     *
     * @param startDate the start date of this credit transfer policy
     */
    @Override
    public void setStartDate(Date startDate)
    {
        model.setStartDate(startDate);
    }


    @Override
    protected CreditTransferPolicyWrapper wrap(CreditTransferPolicy creditTransferPolicy)
    {
        return new CreditTransferPolicyWrapper(creditTransferPolicy);
    }
}