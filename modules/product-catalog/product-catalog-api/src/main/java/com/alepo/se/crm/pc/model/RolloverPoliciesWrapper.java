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

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link RolloverPolicies}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RolloverPolicies
 * @generated
 */
public class RolloverPoliciesWrapper extends BaseModelWrapper<RolloverPolicies> implements ModelWrapper<RolloverPolicies>, RolloverPolicies
{

    public RolloverPoliciesWrapper(RolloverPolicies rolloverPolicies)
    {
        super(rolloverPolicies);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("rolloverPolicyIndex", getRolloverPolicyIndex());
        attributes.put("rolloverPolicyName", getRolloverPolicyName());
        attributes.put("description", getDescription());
        attributes.put("bankCategory", getBankCategory());
        attributes.put("rolloverAmountType", getRolloverAmountType());
        attributes.put("rolloverAmount", getRolloverAmount());
        attributes.put("carryForwardRolloverAmountInto", getCarryForwardRolloverAmountInto());
        attributes.put("rolloverBank", getRolloverBank());
        attributes.put("maxBankLimit", getMaxBankLimit());
        attributes.put("validFor", getValidFor());
        attributes.put("carryForwardAcrossCycles", isCarryForwardAcrossCycles());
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
        Long rolloverPolicyIndex = (Long) attributes.get("rolloverPolicyIndex");
        if (rolloverPolicyIndex != null)
        {
            setRolloverPolicyIndex(rolloverPolicyIndex);
        }
        String rolloverPolicyName = (String) attributes.get("rolloverPolicyName");
        if (rolloverPolicyName != null)
        {
            setRolloverPolicyName(rolloverPolicyName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Long bankCategory = (Long) attributes.get("bankCategory");
        if (bankCategory != null)
        {
            setBankCategory(bankCategory);
        }
        Integer rolloverAmountType = (Integer) attributes.get("rolloverAmountType");
        if (rolloverAmountType != null)
        {
            setRolloverAmountType(rolloverAmountType);
        }
        Long rolloverAmount = (Long) attributes.get("rolloverAmount");
        if (rolloverAmount != null)
        {
            setRolloverAmount(rolloverAmount);
        }
        Integer carryForwardRolloverAmountInto = (Integer) attributes.get("carryForwardRolloverAmountInto");
        if (carryForwardRolloverAmountInto != null)
        {
            setCarryForwardRolloverAmountInto(carryForwardRolloverAmountInto);
        }
        Long rolloverBank = (Long) attributes.get("rolloverBank");
        if (rolloverBank != null)
        {
            setRolloverBank(rolloverBank);
        }
        Long maxBankLimit = (Long) attributes.get("maxBankLimit");
        if (maxBankLimit != null)
        {
            setMaxBankLimit(maxBankLimit);
        }
        Long validFor = (Long) attributes.get("validFor");
        if (validFor != null)
        {
            setValidFor(validFor);
        }
        Boolean carryForwardAcrossCycles = (Boolean) attributes.get("carryForwardAcrossCycles");
        if (carryForwardAcrossCycles != null)
        {
            setCarryForwardAcrossCycles(carryForwardAcrossCycles);
        }
    }


    /**
     * Returns the bank category of this rollover policies.
     *
     * @return the bank category of this rollover policies
     */
    @Override
    public long getBankCategory()
    {
        return model.getBankCategory();
    }


    /**
     * Returns the carry forward across cycles of this rollover policies.
     *
     * @return the carry forward across cycles of this rollover policies
     */
    @Override
    public boolean getCarryForwardAcrossCycles()
    {
        return model.getCarryForwardAcrossCycles();
    }


    /**
     * Returns the carry forward rollover amount into of this rollover policies.
     *
     * @return the carry forward rollover amount into of this rollover policies
     */
    @Override
    public int getCarryForwardRolloverAmountInto()
    {
        return model.getCarryForwardRolloverAmountInto();
    }


    /**
     * Returns the company ID of this rollover policies.
     *
     * @return the company ID of this rollover policies
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this rollover policies.
     *
     * @return the description of this rollover policies
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the max bank limit of this rollover policies.
     *
     * @return the max bank limit of this rollover policies
     */
    @Override
    public long getMaxBankLimit()
    {
        return model.getMaxBankLimit();
    }


    /**
     * Returns the primary key of this rollover policies.
     *
     * @return the primary key of this rollover policies
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rollover amount of this rollover policies.
     *
     * @return the rollover amount of this rollover policies
     */
    @Override
    public long getRolloverAmount()
    {
        return model.getRolloverAmount();
    }


    /**
     * Returns the rollover amount type of this rollover policies.
     *
     * @return the rollover amount type of this rollover policies
     */
    @Override
    public int getRolloverAmountType()
    {
        return model.getRolloverAmountType();
    }


    /**
     * Returns the rollover bank of this rollover policies.
     *
     * @return the rollover bank of this rollover policies
     */
    @Override
    public long getRolloverBank()
    {
        return model.getRolloverBank();
    }


    /**
     * Returns the rollover policy index of this rollover policies.
     *
     * @return the rollover policy index of this rollover policies
     */
    @Override
    public long getRolloverPolicyIndex()
    {
        return model.getRolloverPolicyIndex();
    }


    /**
     * Returns the rollover policy name of this rollover policies.
     *
     * @return the rollover policy name of this rollover policies
     */
    @Override
    public String getRolloverPolicyName()
    {
        return model.getRolloverPolicyName();
    }


    /**
     * Returns the valid for of this rollover policies.
     *
     * @return the valid for of this rollover policies
     */
    @Override
    public long getValidFor()
    {
        return model.getValidFor();
    }


    /**
     * Returns <code>true</code> if this rollover policies is carry forward across cycles.
     *
     * @return <code>true</code> if this rollover policies is carry forward across cycles;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isCarryForwardAcrossCycles()
    {
        return model.isCarryForwardAcrossCycles();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank category of this rollover policies.
     *
     * @param bankCategory the bank category of this rollover policies
     */
    @Override
    public void setBankCategory(long bankCategory)
    {
        model.setBankCategory(bankCategory);
    }


    /**
     * Sets whether this rollover policies is carry forward across cycles.
     *
     * @param carryForwardAcrossCycles the carry forward across cycles of this rollover
     *            policies
     */
    @Override
    public void setCarryForwardAcrossCycles(boolean carryForwardAcrossCycles)
    {
        model.setCarryForwardAcrossCycles(carryForwardAcrossCycles);
    }


    /**
     * Sets the carry forward rollover amount into of this rollover policies.
     *
     * @param carryForwardRolloverAmountInto the carry forward rollover amount into of
     *            this rollover policies
     */
    @Override
    public void setCarryForwardRolloverAmountInto(int carryForwardRolloverAmountInto)
    {
        model.setCarryForwardRolloverAmountInto(carryForwardRolloverAmountInto);
    }


    /**
     * Sets the company ID of this rollover policies.
     *
     * @param companyId the company ID of this rollover policies
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this rollover policies.
     *
     * @param description the description of this rollover policies
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the max bank limit of this rollover policies.
     *
     * @param maxBankLimit the max bank limit of this rollover policies
     */
    @Override
    public void setMaxBankLimit(long maxBankLimit)
    {
        model.setMaxBankLimit(maxBankLimit);
    }


    /**
     * Sets the primary key of this rollover policies.
     *
     * @param primaryKey the primary key of this rollover policies
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rollover amount of this rollover policies.
     *
     * @param rolloverAmount the rollover amount of this rollover policies
     */
    @Override
    public void setRolloverAmount(long rolloverAmount)
    {
        model.setRolloverAmount(rolloverAmount);
    }


    /**
     * Sets the rollover amount type of this rollover policies.
     *
     * @param rolloverAmountType the rollover amount type of this rollover policies
     */
    @Override
    public void setRolloverAmountType(int rolloverAmountType)
    {
        model.setRolloverAmountType(rolloverAmountType);
    }


    /**
     * Sets the rollover bank of this rollover policies.
     *
     * @param rolloverBank the rollover bank of this rollover policies
     */
    @Override
    public void setRolloverBank(long rolloverBank)
    {
        model.setRolloverBank(rolloverBank);
    }


    /**
     * Sets the rollover policy index of this rollover policies.
     *
     * @param rolloverPolicyIndex the rollover policy index of this rollover policies
     */
    @Override
    public void setRolloverPolicyIndex(long rolloverPolicyIndex)
    {
        model.setRolloverPolicyIndex(rolloverPolicyIndex);
    }


    /**
     * Sets the rollover policy name of this rollover policies.
     *
     * @param rolloverPolicyName the rollover policy name of this rollover policies
     */
    @Override
    public void setRolloverPolicyName(String rolloverPolicyName)
    {
        model.setRolloverPolicyName(rolloverPolicyName);
    }


    /**
     * Sets the valid for of this rollover policies.
     *
     * @param validFor the valid for of this rollover policies
     */
    @Override
    public void setValidFor(long validFor)
    {
        model.setValidFor(validFor);
    }


    @Override
    protected RolloverPoliciesWrapper wrap(RolloverPolicies rolloverPolicies)
    {
        return new RolloverPoliciesWrapper(rolloverPolicies);
    }
}