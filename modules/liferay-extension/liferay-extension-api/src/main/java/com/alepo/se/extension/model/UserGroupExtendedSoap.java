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
package com.alepo.se.extension.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used by SOAP remote services.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class UserGroupExtendedSoap implements Serializable
{

    public static UserGroupExtendedSoap toSoapModel(UserGroupExtended model)
    {
        UserGroupExtendedSoap soapModel = new UserGroupExtendedSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setUserGroupId(model.getUserGroupId());
        soapModel.setEmail(model.getEmail());
        return soapModel;
    }


    public static UserGroupExtendedSoap[] toSoapModels(UserGroupExtended[] models)
    {
        UserGroupExtendedSoap[] soapModels = new UserGroupExtendedSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UserGroupExtendedSoap[][] toSoapModels(UserGroupExtended[][] models)
    {
        UserGroupExtendedSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UserGroupExtendedSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UserGroupExtendedSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UserGroupExtendedSoap[] toSoapModels(List<UserGroupExtended> models)
    {
        List<UserGroupExtendedSoap> soapModels = new ArrayList<UserGroupExtendedSoap>(models.size());
        for (UserGroupExtended model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UserGroupExtendedSoap[soapModels.size()]);
    }


    public UserGroupExtendedSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userGroupId;
    }


    public void setPrimaryKey(long pk)
    {
        setUserGroupId(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getUserGroupId()
    {
        return _userGroupId;
    }


    public void setUserGroupId(long userGroupId)
    {
        _userGroupId = userGroupId;
    }


    public String getEmail()
    {
        return _email;
    }


    public void setEmail(String email)
    {
        _email = email;
    }

    private long _companyId;
    private long _userGroupId;
    private String _email;
}