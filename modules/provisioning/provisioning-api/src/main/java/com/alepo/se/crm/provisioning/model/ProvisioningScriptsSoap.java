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

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.provisioning.service.http.ProvisioningScriptsServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class ProvisioningScriptsSoap implements Serializable
{

    public static ProvisioningScriptsSoap toSoapModel(ProvisioningScripts model)
    {
        ProvisioningScriptsSoap soapModel = new ProvisioningScriptsSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setScriptIndex(model.getScriptIndex());
        soapModel.setScriptName(model.getScriptName());
        soapModel.setScriptContent(model.getScriptContent());
        soapModel.setCreateDate(model.getCreateDate());
        soapModel.setModifiedDate(model.getModifiedDate());
        soapModel.setProvisioningTargetIndex(model.getProvisioningTargetIndex());
        return soapModel;
    }


    public static ProvisioningScriptsSoap[] toSoapModels(ProvisioningScripts[] models)
    {
        ProvisioningScriptsSoap[] soapModels = new ProvisioningScriptsSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningScriptsSoap[][] toSoapModels(ProvisioningScripts[][] models)
    {
        ProvisioningScriptsSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new ProvisioningScriptsSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new ProvisioningScriptsSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static ProvisioningScriptsSoap[] toSoapModels(List<ProvisioningScripts> models)
    {
        List<ProvisioningScriptsSoap> soapModels = new ArrayList<ProvisioningScriptsSoap>(models.size());
        for (ProvisioningScripts model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new ProvisioningScriptsSoap[soapModels.size()]);
    }


    public ProvisioningScriptsSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _scriptIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setScriptIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getScriptIndex()
    {
        return _scriptIndex;
    }


    public void setScriptIndex(long scriptIndex)
    {
        _scriptIndex = scriptIndex;
    }


    public String getScriptName()
    {
        return _scriptName;
    }


    public void setScriptName(String scriptName)
    {
        _scriptName = scriptName;
    }


    public String getScriptContent()
    {
        return _scriptContent;
    }


    public void setScriptContent(String scriptContent)
    {
        _scriptContent = scriptContent;
    }


    public Date getCreateDate()
    {
        return _createDate;
    }


    public void setCreateDate(Date createDate)
    {
        _createDate = createDate;
    }


    public Date getModifiedDate()
    {
        return _modifiedDate;
    }


    public void setModifiedDate(Date modifiedDate)
    {
        _modifiedDate = modifiedDate;
    }


    public long getProvisioningTargetIndex()
    {
        return _provisioningTargetIndex;
    }


    public void setProvisioningTargetIndex(long provisioningTargetIndex)
    {
        _provisioningTargetIndex = provisioningTargetIndex;
    }

    private long _companyId;
    private long _scriptIndex;
    private String _scriptName;
    private String _scriptContent;
    private Date _createDate;
    private Date _modifiedDate;
    private long _provisioningTargetIndex;
}