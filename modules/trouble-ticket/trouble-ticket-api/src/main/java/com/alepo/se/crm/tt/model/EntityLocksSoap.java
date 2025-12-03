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
package com.alepo.se.crm.tt.model;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * This class is used by SOAP remote services, specifically
 * {@link com.alepo.se.crm.tt.service.http.EntityLocksServiceSoap}.
 *
 * @author Brian Wing Shun Chan
 * @deprecated As of Athanasius (7.3.x), with no direct replacement
 * @generated
 */
@Deprecated
public class EntityLocksSoap implements Serializable
{

    public static EntityLocksSoap toSoapModel(EntityLocks model)
    {
        EntityLocksSoap soapModel = new EntityLocksSoap();
        soapModel.setCompanyId(model.getCompanyId());
        soapModel.setLockIndex(model.getLockIndex());
        soapModel.setEntity(model.getEntity());
        soapModel.setLockID(model.getLockID());
        soapModel.setLockTime(model.getLockTime());
        soapModel.setLockedBy(model.getLockedBy());
        soapModel.setLockMode(model.getLockMode());
        soapModel.setUnlockTime(model.getUnlockTime());
        return soapModel;
    }


    public static EntityLocksSoap[] toSoapModels(EntityLocks[] models)
    {
        EntityLocksSoap[] soapModels = new EntityLocksSoap[models.length];
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModel(models[i]);
        }
        return soapModels;
    }


    public static EntityLocksSoap[][] toSoapModels(EntityLocks[][] models)
    {
        EntityLocksSoap[][] soapModels = null;
        if (models.length > 0)
        {
            soapModels = new EntityLocksSoap[models.length][models[0].length];
        }
        else
        {
            soapModels = new EntityLocksSoap[0][0];
        }
        for (int i = 0; i < models.length; i++)
        {
            soapModels[i] = toSoapModels(models[i]);
        }
        return soapModels;
    }


    public static EntityLocksSoap[] toSoapModels(List<EntityLocks> models)
    {
        List<EntityLocksSoap> soapModels = new ArrayList<EntityLocksSoap>(models.size());
        for (EntityLocks model : models)
        {
            soapModels.add(toSoapModel(model));
        }
        return soapModels.toArray(new EntityLocksSoap[soapModels.size()]);
    }


    public EntityLocksSoap()
    {
    }


    public long getPrimaryKey()
    {
        return _lockIndex;
    }


    public void setPrimaryKey(long pk)
    {
        setLockIndex(pk);
    }


    public long getCompanyId()
    {
        return _companyId;
    }


    public void setCompanyId(long companyId)
    {
        _companyId = companyId;
    }


    public long getLockIndex()
    {
        return _lockIndex;
    }


    public void setLockIndex(long lockIndex)
    {
        _lockIndex = lockIndex;
    }


    public String getEntity()
    {
        return _entity;
    }


    public void setEntity(String entity)
    {
        _entity = entity;
    }


    public long getLockID()
    {
        return _lockID;
    }


    public void setLockID(long lockID)
    {
        _lockID = lockID;
    }


    public Date getLockTime()
    {
        return _lockTime;
    }


    public void setLockTime(Date lockTime)
    {
        _lockTime = lockTime;
    }


    public String getLockedBy()
    {
        return _lockedBy;
    }


    public void setLockedBy(String lockedBy)
    {
        _lockedBy = lockedBy;
    }


    public String getLockMode()
    {
        return _lockMode;
    }


    public void setLockMode(String lockMode)
    {
        _lockMode = lockMode;
    }


    public Date getUnlockTime()
    {
        return _unlockTime;
    }


    public void setUnlockTime(Date unlockTime)
    {
        _unlockTime = unlockTime;
    }

    private long _companyId;
    private long _lockIndex;
    private String _entity;
    private long _lockID;
    private Date _lockTime;
    private String _lockedBy;
    private String _lockMode;
    private Date _unlockTime;
}