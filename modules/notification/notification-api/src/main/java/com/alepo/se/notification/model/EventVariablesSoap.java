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
package com.alepo.se.notification.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.notification.service.http.EventVariablesServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EventVariablesSoap implements Serializable
{

    public static EventVariablesSoap toSoapModel(EventVariables model)
    {
        EventVariablesSoap soapModel = new EventVariablesSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setVariableName(model.getVariableName());
        soapModel.setExecuteScript(model.getExecuteScript());
        return soapModel;
    }


    public static EventVariablesSoap[] toSoapModels(EventVariables[] models)
    {
        EventVariablesSoap[] soapModels = new EventVariablesSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EventVariablesSoap[][] toSoapModels(EventVariables[][] models)
    {
        EventVariablesSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EventVariablesSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EventVariablesSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EventVariablesSoap[] toSoapModels(List<EventVariables> models)
    {
        List<EventVariablesSoap> soapModels = new ArrayList<EventVariablesSoap>(models.size());
        for (EventVariables model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EventVariablesSoap[soapModels.size()]);
    }


    public EventVariablesSoap()
    {
    }


    public String getPrimaryKey()
    {
        return _variableName;
    }


    public void setPrimaryKey(String pk)
    {
        setVariableName(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public String getVariableName()
    {
        return _variableName;
    }


    public void setVariableName(String variableName)
    {
        _variableName = variableName;
    }


    public String getExecuteScript()
    {
        return _executeScript;
    }


    public void setExecuteScript(String executeScript)
    {
        _executeScript = executeScript;
    }

    private long _companyId;
    private String _variableName;
    private String _executeScript;
}