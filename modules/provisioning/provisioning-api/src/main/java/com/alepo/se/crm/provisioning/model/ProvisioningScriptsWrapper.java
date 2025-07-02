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
package com.alepo.se.crm.provisioning.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link ProvisioningScripts}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScripts
 * @generated
 */
public class ProvisioningScriptsWrapper extends BaseModelWrapper<ProvisioningScripts>
        implements
            ModelWrapper<ProvisioningScripts>,
            ProvisioningScripts
{

    public ProvisioningScriptsWrapper(ProvisioningScripts provisioningScripts)
    {
        super(provisioningScripts);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("scriptIndex", getScriptIndex());
        attributes.put("scriptName", getScriptName());
        attributes.put("scriptContent", getScriptContent());
        attributes.put("createDate", getCreateDate());
        attributes.put("modifiedDate", getModifiedDate());
        attributes.put("provisioningTargetIndex", getProvisioningTargetIndex());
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
        Long scriptIndex = (Long) attributes.get("scriptIndex");
        if (scriptIndex != null)
        {
            setScriptIndex(scriptIndex);
        }
        String scriptName = (String) attributes.get("scriptName");
        if (scriptName != null)
        {
            setScriptName(scriptName);
        }
        String scriptContent = (String) attributes.get("scriptContent");
        if (scriptContent != null)
        {
            setScriptContent(scriptContent);
        }
        Date createDate = (Date) attributes.get("createDate");
        if (createDate != null)
        {
            setCreateDate(createDate);
        }
        Date modifiedDate = (Date) attributes.get("modifiedDate");
        if (modifiedDate != null)
        {
            setModifiedDate(modifiedDate);
        }
        Long provisioningTargetIndex = (Long) attributes.get("provisioningTargetIndex");
        if (provisioningTargetIndex != null)
        {
            setProvisioningTargetIndex(provisioningTargetIndex);
        }
    }


    /**
     * Returns the company ID of this provisioning scripts.
     *
     * @return the company ID of this provisioning scripts
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the create date of this provisioning scripts.
     *
     * @return the create date of this provisioning scripts
     */
    @Override
    public Date getCreateDate()
    {
        return model.getCreateDate();
    }


    /**
     * Returns the modified date of this provisioning scripts.
     *
     * @return the modified date of this provisioning scripts
     */
    @Override
    public Date getModifiedDate()
    {
        return model.getModifiedDate();
    }


    /**
     * Returns the primary key of this provisioning scripts.
     *
     * @return the primary key of this provisioning scripts
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the provisioning target index of this provisioning scripts.
     *
     * @return the provisioning target index of this provisioning scripts
     */
    @Override
    public long getProvisioningTargetIndex()
    {
        return model.getProvisioningTargetIndex();
    }


    /**
     * Returns the script content of this provisioning scripts.
     *
     * @return the script content of this provisioning scripts
     */
    @Override
    public String getScriptContent()
    {
        return model.getScriptContent();
    }


    /**
     * Returns the script index of this provisioning scripts.
     *
     * @return the script index of this provisioning scripts
     */
    @Override
    public long getScriptIndex()
    {
        return model.getScriptIndex();
    }


    /**
     * Returns the script name of this provisioning scripts.
     *
     * @return the script name of this provisioning scripts
     */
    @Override
    public String getScriptName()
    {
        return model.getScriptName();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this provisioning scripts.
     *
     * @param companyId the company ID of this provisioning scripts
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the create date of this provisioning scripts.
     *
     * @param createDate the create date of this provisioning scripts
     */
    @Override
    public void setCreateDate(Date createDate)
    {
        model.setCreateDate(createDate);
    }


    /**
     * Sets the modified date of this provisioning scripts.
     *
     * @param modifiedDate the modified date of this provisioning scripts
     */
    @Override
    public void setModifiedDate(Date modifiedDate)
    {
        model.setModifiedDate(modifiedDate);
    }


    /**
     * Sets the primary key of this provisioning scripts.
     *
     * @param primaryKey the primary key of this provisioning scripts
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the provisioning target index of this provisioning scripts.
     *
     * @param provisioningTargetIndex the provisioning target index of this provisioning
     *            scripts
     */
    @Override
    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        model.setProvisioningTargetIndex(provisioningTargetIndex);
    }


    /**
     * Sets the script content of this provisioning scripts.
     *
     * @param scriptContent the script content of this provisioning scripts
     */
    @Override
    public void setScriptContent(String scriptContent)
    {
        model.setScriptContent(scriptContent);
    }


    /**
     * Sets the script index of this provisioning scripts.
     *
     * @param scriptIndex the script index of this provisioning scripts
     */
    @Override
    public void setScriptIndex(long scriptIndex)
    {
        model.setScriptIndex(scriptIndex);
    }


    /**
     * Sets the script name of this provisioning scripts.
     *
     * @param scriptName the script name of this provisioning scripts
     */
    @Override
    public void setScriptName(String scriptName)
    {
        model.setScriptName(scriptName);
    }


    @Override
    protected ProvisioningScriptsWrapper wrap(ProvisioningScripts provisioningScripts)
    {
        return new ProvisioningScriptsWrapper(provisioningScripts);
    }
}