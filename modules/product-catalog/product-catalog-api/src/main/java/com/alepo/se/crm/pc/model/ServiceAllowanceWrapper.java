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
 * This class is a wrapper for {@link ServiceAllowance}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServiceAllowance
 * @generated
 */
public class ServiceAllowanceWrapper extends BaseModelWrapper<ServiceAllowance> implements ModelWrapper<ServiceAllowance>, ServiceAllowance
{

    public ServiceAllowanceWrapper(ServiceAllowance serviceAllowance)
    {
        super(serviceAllowance);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("ServiceAllowanceIndex", getServiceAllowanceIndex());
        attributes.put("serviceOptionIndex", getServiceOptionIndex());
        attributes.put("bankTypeIndex", getBankTypeIndex());
        attributes.put("isUnlimited", isIsUnlimited());
        attributes.put("creditValue", getCreditValue());
        attributes.put("creditLimit", getCreditLimit());
        attributes.put("validity", getValidity());
        attributes.put("rollOverRule", getRollOverRule());
        attributes.put("rolloverpoliciesindex", getRolloverpoliciesindex());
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
        Long ServiceAllowanceIndex = (Long) attributes.get("ServiceAllowanceIndex");
        if (ServiceAllowanceIndex != null)
        {
            setServiceAllowanceIndex(ServiceAllowanceIndex);
        }
        Long serviceOptionIndex = (Long) attributes.get("serviceOptionIndex");
        if (serviceOptionIndex != null)
        {
            setServiceOptionIndex(serviceOptionIndex);
        }
        Long bankTypeIndex = (Long) attributes.get("bankTypeIndex");
        if (bankTypeIndex != null)
        {
            setBankTypeIndex(bankTypeIndex);
        }
        Boolean isUnlimited = (Boolean) attributes.get("isUnlimited");
        if (isUnlimited != null)
        {
            setIsUnlimited(isUnlimited);
        }
        Long creditValue = (Long) attributes.get("creditValue");
        if (creditValue != null)
        {
            setCreditValue(creditValue);
        }
        Long creditLimit = (Long) attributes.get("creditLimit");
        if (creditLimit != null)
        {
            setCreditLimit(creditLimit);
        }
        Long validity = (Long) attributes.get("validity");
        if (validity != null)
        {
            setValidity(validity);
        }
        String rollOverRule = (String) attributes.get("rollOverRule");
        if (rollOverRule != null)
        {
            setRollOverRule(rollOverRule);
        }
        Long rolloverpoliciesindex = (Long) attributes.get("rolloverpoliciesindex");
        if (rolloverpoliciesindex != null)
        {
            setRolloverpoliciesindex(rolloverpoliciesindex);
        }
    }


    /**
     * Returns the bank type index of this service allowance.
     *
     * @return the bank type index of this service allowance
     */
    @Override
    public long getBankTypeIndex()
    {
        return model.getBankTypeIndex();
    }


    /**
     * Returns the company ID of this service allowance.
     *
     * @return the company ID of this service allowance
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the credit limit of this service allowance.
     *
     * @return the credit limit of this service allowance
     */
    @Override
    public long getCreditLimit()
    {
        return model.getCreditLimit();
    }


    /**
     * Returns the credit value of this service allowance.
     *
     * @return the credit value of this service allowance
     */
    @Override
    public long getCreditValue()
    {
        return model.getCreditValue();
    }


    /**
     * Returns the is unlimited of this service allowance.
     *
     * @return the is unlimited of this service allowance
     */
    @Override
    public boolean getIsUnlimited()
    {
        return model.getIsUnlimited();
    }


    /**
     * Returns the primary key of this service allowance.
     *
     * @return the primary key of this service allowance
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the rolloverpoliciesindex of this service allowance.
     *
     * @return the rolloverpoliciesindex of this service allowance
     */
    @Override
    public long getRolloverpoliciesindex()
    {
        return model.getRolloverpoliciesindex();
    }


    /**
     * Returns the roll over rule of this service allowance.
     *
     * @return the roll over rule of this service allowance
     */
    @Override
    public String getRollOverRule()
    {
        return model.getRollOverRule();
    }


    /**
     * Returns the service allowance index of this service allowance.
     *
     * @return the service allowance index of this service allowance
     */
    @Override
    public long getServiceAllowanceIndex()
    {
        return model.getServiceAllowanceIndex();
    }


    /**
     * Returns the service option index of this service allowance.
     *
     * @return the service option index of this service allowance
     */
    @Override
    public long getServiceOptionIndex()
    {
        return model.getServiceOptionIndex();
    }


    /**
     * Retrieves the unlimited service allowance status.
     *
     * @return An integer representing the unlimited status, typically 0 for not unlimited
     *         and 1 for unlimited. @AIGeneratedComment.
     */
    @Override
    public int getUnlimited()
    {
        return model.getUnlimited();
    }


    /**
     * Returns the validity of this service allowance.
     *
     * @return the validity of this service allowance
     */
    @Override
    public long getValidity()
    {
        return model.getValidity();
    }


    /**
     * Returns <code>true</code> if this service allowance is is unlimited.
     *
     * @return <code>true</code> if this service allowance is is unlimited;
     *         <code>false</code> otherwise
     */
    @Override
    public boolean isIsUnlimited()
    {
        return model.isIsUnlimited();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the bank type index of this service allowance.
     *
     * @param bankTypeIndex the bank type index of this service allowance
     */
    @Override
    public void setBankTypeIndex(long bankTypeIndex)
    {
        model.setBankTypeIndex(bankTypeIndex);
    }


    /**
     * Sets the company ID of this service allowance.
     *
     * @param companyId the company ID of this service allowance
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the credit limit of this service allowance.
     *
     * @param creditLimit the credit limit of this service allowance
     */
    @Override
    public void setCreditLimit(long creditLimit)
    {
        model.setCreditLimit(creditLimit);
    }


    /**
     * Sets the credit value of this service allowance.
     *
     * @param creditValue the credit value of this service allowance
     */
    @Override
    public void setCreditValue(long creditValue)
    {
        model.setCreditValue(creditValue);
    }


    /**
     * Sets whether this service allowance is is unlimited.
     *
     * @param isUnlimited the is unlimited of this service allowance
     */
    @Override
    public void setIsUnlimited(boolean isUnlimited)
    {
        model.setIsUnlimited(isUnlimited);
    }


    /**
     * Sets the primary key of this service allowance.
     *
     * @param primaryKey the primary key of this service allowance
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the rolloverpoliciesindex of this service allowance.
     *
     * @param rolloverpoliciesindex the rolloverpoliciesindex of this service allowance
     */
    @Override
    public void setRolloverpoliciesindex(long rolloverpoliciesindex)
    {
        model.setRolloverpoliciesindex(rolloverpoliciesindex);
    }


    /**
     * Sets the roll over rule of this service allowance.
     *
     * @param rollOverRule the roll over rule of this service allowance
     */
    @Override
    public void setRollOverRule(String rollOverRule)
    {
        model.setRollOverRule(rollOverRule);
    }


    /**
     * Sets the service allowance index of this service allowance.
     *
     * @param ServiceAllowanceIndex the service allowance index of this service allowance
     */
    @Override
    public void setServiceAllowanceIndex(long ServiceAllowanceIndex)
    {
        model.setServiceAllowanceIndex(ServiceAllowanceIndex);
    }


    /**
     * Sets the service option index of this service allowance.
     *
     * @param serviceOptionIndex the service option index of this service allowance
     */
    @Override
    public void setServiceOptionIndex(long serviceOptionIndex)
    {
        model.setServiceOptionIndex(serviceOptionIndex);
    }


    /**
     * Sets the validity of this service allowance.
     *
     * @param validity the validity of this service allowance
     */
    @Override
    public void setValidity(long validity)
    {
        model.setValidity(validity);
    }


    @Override
    protected ServiceAllowanceWrapper wrap(ServiceAllowance serviceAllowance)
    {
        return new ServiceAllowanceWrapper(serviceAllowance);
    }
}