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
 * This class is a wrapper for {@link PromotionalPolicy}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PromotionalPolicy
 * @generated
 */
public class PromotionalPolicyWrapper extends BaseModelWrapper<PromotionalPolicy> implements ModelWrapper<PromotionalPolicy>, PromotionalPolicy
{

    public PromotionalPolicyWrapper(PromotionalPolicy promotionalPolicy)
    {
        super(promotionalPolicy);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("promotionalPolicyIndex", getPromotionalPolicyIndex());
        attributes.put("name", getName());
        attributes.put("promotionalRule", getPromotionalRule());
        attributes.put("action", getAction());
        attributes.put("actionData", getActionData());
        attributes.put("description", getDescription());
        attributes.put("promotionalGlCode", getPromotionalGlCode());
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
        Long promotionalPolicyIndex = (Long) attributes.get("promotionalPolicyIndex");
        if (promotionalPolicyIndex != null)
        {
            setPromotionalPolicyIndex(promotionalPolicyIndex);
        }
        String name = (String) attributes.get("name");
        if (name != null)
        {
            setName(name);
        }
        String promotionalRule = (String) attributes.get("promotionalRule");
        if (promotionalRule != null)
        {
            setPromotionalRule(promotionalRule);
        }
        Integer action = (Integer) attributes.get("action");
        if (action != null)
        {
            setAction(action);
        }
        Integer actionData = (Integer) attributes.get("actionData");
        if (actionData != null)
        {
            setActionData(actionData);
        }
        String description = (String) attributes.get("description");
        if (description != null)
        {
            setDescription(description);
        }
        Integer promotionalGlCode = (Integer) attributes.get("promotionalGlCode");
        if (promotionalGlCode != null)
        {
            setPromotionalGlCode(promotionalGlCode);
        }
    }


    /**
     * Returns the action of this promotional policy.
     *
     * @return the action of this promotional policy
     */
    @Override
    public int getAction()
    {
        return model.getAction();
    }


    /**
     * Returns the action data of this promotional policy.
     *
     * @return the action data of this promotional policy
     */
    @Override
    public int getActionData()
    {
        return model.getActionData();
    }


    /**
     * Returns the company ID of this promotional policy.
     *
     * @return the company ID of this promotional policy
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the description of this promotional policy.
     *
     * @return the description of this promotional policy
     */
    @Override
    public String getDescription()
    {
        return model.getDescription();
    }


    /**
     * Returns the name of this promotional policy.
     *
     * @return the name of this promotional policy
     */
    @Override
    public String getName()
    {
        return model.getName();
    }


    /**
     * Returns the primary key of this promotional policy.
     *
     * @return the primary key of this promotional policy
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the promotional gl code of this promotional policy.
     *
     * @return the promotional gl code of this promotional policy
     */
    @Override
    public int getPromotionalGlCode()
    {
        return model.getPromotionalGlCode();
    }


    /**
     * Returns the promotional policy index of this promotional policy.
     *
     * @return the promotional policy index of this promotional policy
     */
    @Override
    public long getPromotionalPolicyIndex()
    {
        return model.getPromotionalPolicyIndex();
    }


    /**
     * Returns the promotional rule of this promotional policy.
     *
     * @return the promotional rule of this promotional policy
     */
    @Override
    public String getPromotionalRule()
    {
        return model.getPromotionalRule();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the action of this promotional policy.
     *
     * @param action the action of this promotional policy
     */
    @Override
    public void setAction(int action)
    {
        model.setAction(action);
    }


    /**
     * Sets the action data of this promotional policy.
     *
     * @param actionData the action data of this promotional policy
     */
    @Override
    public void setActionData(int actionData)
    {
        model.setActionData(actionData);
    }


    /**
     * Sets the company ID of this promotional policy.
     *
     * @param companyId the company ID of this promotional policy
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the description of this promotional policy.
     *
     * @param description the description of this promotional policy
     */
    @Override
    public void setDescription(String description)
    {
        model.setDescription(description);
    }


    /**
     * Sets the name of this promotional policy.
     *
     * @param name the name of this promotional policy
     */
    @Override
    public void setName(String name)
    {
        model.setName(name);
    }


    /**
     * Sets the primary key of this promotional policy.
     *
     * @param primaryKey the primary key of this promotional policy
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the promotional gl code of this promotional policy.
     *
     * @param promotionalGlCode the promotional gl code of this promotional policy
     */
    @Override
    public void setPromotionalGlCode(int promotionalGlCode)
    {
        model.setPromotionalGlCode(promotionalGlCode);
    }


    /**
     * Sets the promotional policy index of this promotional policy.
     *
     * @param promotionalPolicyIndex the promotional policy index of this promotional
     *            policy
     */
    @Override
    public void setPromotionalPolicyIndex(long promotionalPolicyIndex)
    {
        model.setPromotionalPolicyIndex(promotionalPolicyIndex);
    }


    /**
     * Sets the promotional rule of this promotional policy.
     *
     * @param promotionalRule the promotional rule of this promotional policy
     */
    @Override
    public void setPromotionalRule(String promotionalRule)
    {
        model.setPromotionalRule(promotionalRule);
    }


    @Override
    protected PromotionalPolicyWrapper wrap(PromotionalPolicy promotionalPolicy)
    {
        return new PromotionalPolicyWrapper(promotionalPolicy);
    }
}