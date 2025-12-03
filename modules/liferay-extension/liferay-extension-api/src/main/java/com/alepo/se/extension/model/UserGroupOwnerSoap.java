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
public class UserGroupOwnerSoap implements Serializable
{

    public static UserGroupOwnerSoap toSoapModel(UserGroupOwner model)
    {
        UserGroupOwnerSoap soapModel = new UserGroupOwnerSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setUserGroupIdIndex(model.getUserGroupIdIndex());
        soapModel.setUserGroupId(model.getUserGroupId());
        soapModel.setUserId(model.getUserId());
        return soapModel;
    }


    public static UserGroupOwnerSoap[] toSoapModels(UserGroupOwner[] models)
    {
        UserGroupOwnerSoap[] soapModels = new UserGroupOwnerSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static UserGroupOwnerSoap[][] toSoapModels(UserGroupOwner[][] models)
    {
        UserGroupOwnerSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new UserGroupOwnerSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new UserGroupOwnerSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static UserGroupOwnerSoap[] toSoapModels(List<UserGroupOwner> models)
    {
        List<UserGroupOwnerSoap> soapModels = new ArrayList<UserGroupOwnerSoap>(models.size());
        for (UserGroupOwner model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new UserGroupOwnerSoap[soapModels.size()]);
    }


    public UserGroupOwnerSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _userGroupIdIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setUserGroupIdIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getUserGroupIdIndex()
    {
        return _userGroupIdIndex;
    }


    public void setUserGroupIdIndex(long userGroupIdIndex)
    {
        _userGroupIdIndex = userGroupIdIndex;
    }


    public long getUserGroupId()
    {
        return _userGroupId;
    }


    public void setUserGroupId(long userGroupId)
    {
        _userGroupId = userGroupId;
    }


    public long getUserId()
    {
        return _userId;
    }


    public void setUserId(long userId)
    {
        _userId = userId;
    }

    private long _companyId;
    private long _userGroupIdIndex;
    private long _userGroupId;
    private long _userId;
}