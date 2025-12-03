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
 * This class is a wrapper for {@link FreezeAccountPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see FreezeAccountPolicy
 * @generated
 */
public class FreezeAccountPolicyWrapper extends BaseModelWrapper<FreezeAccountPolicy>
        implements
            FreezeAccountPolicy,
            ModelWrapper<FreezeAccountPolicy>
{

    public FreezeAccountPolicyWrapper(FreezeAccountPolicy freezeAccountPolicy)
    {
        super(freezeAccountPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("freezeAccountPolicyIndex", getFreezeAccountPolicyIndex());
        attributes.put("freezeAccountPolicyName", getFreezeAccountPolicyName());
        attributes.put("description", getDescription());
        attributes.put("maxFreezePeriod", getMaxFreezePeriod());
        attributes.put("minInterval", getMinInterval());
        attributes.put("maxTimesInYear", getMaxTimesInYear());
        attributes.put("fixedFreezeFee", getFixedFreezeFee());
        attributes.put("glCodeForFixedFreezeFee", getGlCodeForFixedFreezeFee());
        attributes.put("active", isActive());
        attributes.put("freezeFeePerBillingCycle", getFreezeFeePerBillingCycle());
        attributes.put("glCodePerBillingCycle", getGlCodePerBillingCycle());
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
        Long freezeAccountPolicyIndex = (Long) attributes.get("freezeAccountPolicyIndex");
        if (freezeAccountPolicyIndex != null)
        {
            setFreezeAccountPolicyIndex(freezeAccountPolicyIndex);
        }
        String freezeAccountPolicyName = (String) attributes.get("freezeAccountPolicyName");
        if (freezeAccountPolicyName != null)
        {
            setFreezeAccountPolicyName(freezeAccountPolicyName);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer maxFreezePeriod = (Integer) attributes.get("maxFreezePeriod");
        if (maxFreezePeriod != null)
        {
            setMaxFreezePeriod(maxFreezePeriod);
        }
        Integer minInterval = (Integer) attributes.get("minInterval");
        if (minInterval != null)
        {
            setMinInterval(minInterval);
        }
        Integer maxTimesInYear = (Integer) attributes.get("maxTimesInYear");
        if (maxTimesInYear != null)
        {
            setMaxTimesInYear(maxTimesInYear);
        }
        Double fixedFreezeFee = (Double) attributes.get("fixedFreezeFee");
        if (fixedFreezeFee != null)
        {
            setFixedFreezeFee(fixedFreezeFee);
        }
        Integer glCodeForFixedFreezeFee = (Integer) attributes.get("glCodeForFixedFreezeFee");
        if (glCodeForFixedFreezeFee != null)
        {
            setGlCodeForFixedFreezeFee(glCodeForFixedFreezeFee);
        }
        Boolean active = (Boolean) attributes.get("active");
        if (active != null)
        {
            setActive(active);
        }
        Double freezeFeePerBillingCycle = (Double) attributes.get("freezeFeePerBillingCycle");
        if (freezeFeePerBillingCycle != null)
        {
            setFreezeFeePerBillingCycle(freezeFeePerBillingCycle);
        }
        Integer glCodePerBillingCycle = (Integer) attributes.get("glCodePerBillingCycle");
        if (glCodePerBillingCycle != null)
        {
            setGlCodePerBillingCycle(glCodePerBillingCycle);
        }
    }


    /**
     * Returns the active of this freeze account policy.
     *
     * @return the active of this freeze account policy
     */
    @Override
    public boolean getActive()
    {
        return model.getActive();
    }


    /**
     * Returns the company ID of this freeze account policy.
     *
     * @return the company ID of this freeze account policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this freeze account policy.
     *
     * @return the description of this freeze account policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the fixed freeze fee of this freeze account policy.
     *
     * @return the fixed freeze fee of this freeze account policy
     */
    @Override
    public double getFixedFreezeFee()
    {
        return model.getFixedFreezeFee();
    }


    /**
     * Returns the freeze account policy index of this freeze account policy.
     *
     * @return the freeze account policy index of this freeze account policy
     */
    @Override
    public long getFreezeAccountPolicyIndex()
    {
        return model.getFreezeAccountPolicyIndex();
    }


    /**
     * Returns the freeze account policy name of this freeze account policy.
     *
     * @return the freeze account policy name of this freeze account policy
     */
    @Override
    public String getFreezeAccountPolicyName()
    {
        return model.getFreezeAccountPolicyName();
    }


    /**
     * Returns the freeze fee per billing cycle of this freeze account policy.
     *
     * @return the freeze fee per billing cycle of this freeze account policy
     */
    @Override
    public double getFreezeFeePerBillingCycle()
    {
        return model.getFreezeFeePerBillingCycle();
    }


    /**
     * Returns the gl code for fixed freeze fee of this freeze account policy.
     *
     * @return the gl code for fixed freeze fee of this freeze account policy
     */
    @Override
    public int getGlCodeForFixedFreezeFee()
    {
        return model.getGlCodeForFixedFreezeFee();
    }


    /**
     * Returns the gl code per billing cycle of this freeze account policy.
     *
     * @return the gl code per billing cycle of this freeze account policy
     */
    @Override
    public int getGlCodePerBillingCycle()
    {
        return model.getGlCodePerBillingCycle();
    }


    /**
     * Returns the max freeze period of this freeze account policy.
     *
     * @return the max freeze period of this freeze account policy
     */
    @Override
    public int getMaxFreezePeriod()
    {
        return model.getMaxFreezePeriod();
    }


    /**
     * Returns the max times in year of this freeze account policy.
     *
     * @return the max times in year of this freeze account policy
     */
    @Override
    public int getMaxTimesInYear()
    {
        return model.getMaxTimesInYear();
    }


    /**
     * Returns the min interval of this freeze account policy.
     *
     * @return the min interval of this freeze account policy
     */
    @Override
    public int getMinInterval()
    {
        return model.getMinInterval();
    }


    /**
     * Returns the primary key of this freeze account policy.
     *
     * @return the primary key of this freeze account policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns <code>true</code> if this freeze account policy is active.
     *
     * @return <code>true</code> if this freeze account policy is active;
     *         <code>false</code> otherwise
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
     * Sets whether this freeze account policy is active.
     *
     * @param active the active of this freeze account policy
     */
    @Override
    public void setActive(boolean active)
    {
        model.setActive(active);
    }


    /**
     * Sets the company ID of this freeze account policy.
     *
     * @param companyId the company ID of this freeze account policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this freeze account policy.
     *
     * @param description the description of this freeze account policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the fixed freeze fee of this freeze account policy.
     *
     * @param fixedFreezeFee the fixed freeze fee of this freeze account policy
     */
    @Override
    public void setFixedFreezeFee(double fixedFreezeFee)
    {
        model.setFixedFreezeFee(fixedFreezeFee);
    }


    /**
     * Sets the freeze account policy index of this freeze account policy.
     *
     * @param freezeAccountPolicyIndex the freeze account policy index of this freeze
     *            account policy
     */
    @Override
    public void setFreezeAccountPolicyIndex(long freezeAccountPolicyIndex)
    {
        model.setFreezeAccountPolicyIndex(freezeAccountPolicyIndex);
    }


    /**
     * Sets the freeze account policy name of this freeze account policy.
     *
     * @param freezeAccountPolicyName the freeze account policy name of this freeze
     *            account policy
     */
    @Override
    public void setFreezeAccountPolicyName(String freezeAccountPolicyName)
    {
        model.setFreezeAccountPolicyName(freezeAccountPolicyName);
    }


    /**
     * Sets the freeze fee per billing cycle of this freeze account policy.
     *
     * @param freezeFeePerBillingCycle the freeze fee per billing cycle of this freeze
     *            account policy
     */
    @Override
    public void setFreezeFeePerBillingCycle(double freezeFeePerBillingCycle)
    {
        model.setFreezeFeePerBillingCycle(freezeFeePerBillingCycle);
    }


    /**
     * Sets the gl code for fixed freeze fee of this freeze account policy.
     *
     * @param glCodeForFixedFreezeFee the gl code for fixed freeze fee of this freeze
     *            account policy
     */
    @Override
    public void setGlCodeForFixedFreezeFee(int glCodeForFixedFreezeFee)
    {
        model.setGlCodeForFixedFreezeFee(glCodeForFixedFreezeFee);
    }


    /**
     * Sets the gl code per billing cycle of this freeze account policy.
     *
     * @param glCodePerBillingCycle the gl code per billing cycle of this freeze account
     *            policy
     */
    @Override
    public void setGlCodePerBillingCycle(int glCodePerBillingCycle)
    {
        model.setGlCodePerBillingCycle(glCodePerBillingCycle);
    }


    /**
     * Sets the max freeze period of this freeze account policy.
     *
     * @param maxFreezePeriod the max freeze period of this freeze account policy
     */
    @Override
    public void setMaxFreezePeriod(int maxFreezePeriod)
    {
        model.setMaxFreezePeriod(maxFreezePeriod);
    }


    /**
     * Sets the max times in year of this freeze account policy.
     *
     * @param maxTimesInYear the max times in year of this freeze account policy
     */
    @Override
    public void setMaxTimesInYear(int maxTimesInYear)
    {
        model.setMaxTimesInYear(maxTimesInYear);
    }


    /**
     * Sets the min interval of this freeze account policy.
     *
     * @param minInterval the min interval of this freeze account policy
     */
    @Override
    public void setMinInterval(int minInterval)
    {
        model.setMinInterval(minInterval);
    }


    /**
     * Sets the primary key of this freeze account policy.
     *
     * @param primaryKey the primary key of this freeze account policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    @Override
    protected FreezeAccountPolicyWrapper wrap(FreezeAccountPolicy freezeAccountPolicy)
    {
        return new FreezeAccountPolicyWrapper(freezeAccountPolicy);
    }
}