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
package com.alepo.se.crm.tt.model.impl;

import com.alepo.se.crm.tt.model.EntityLocks;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;


/**
 * The cache model class for representing EntityLocks in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class EntityLocksCacheModel implements CacheModel<EntityLocks>, Externalizable
{

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof EntityLocksCacheModel))
        {
            return false;
        }
        EntityLocksCacheModel entityLocksCacheModel = (EntityLocksCacheModel) object;
        if (lockIndex == entityLocksCacheModel.lockIndex)
        {
            return true;
        }
        return false;
    }


    @Override
    public int hashCode()
    {
        return HashUtil.hash(0, lockIndex);
    }


    @Override
    public String toString()
    {
        StringBundler sb = new StringBundler(17);
        sb.append("{companyId=");
        sb.append(companyId);
        sb.append(", lockIndex=");
        sb.append(lockIndex);
        sb.append(", entity=");
        sb.append(entity);
        sb.append(", lockID=");
        sb.append(lockID);
        sb.append(", lockTime=");
        sb.append(lockTime);
        sb.append(", lockedBy=");
        sb.append(lockedBy);
        sb.append(", lockMode=");
        sb.append(lockMode);
        sb.append(", unlockTime=");
        sb.append(unlockTime);
        sb.append("}");
        return sb.toString();
    }


    @Override
    public EntityLocks toEntityModel()
    {
        EntityLocksImpl entityLocksImpl = new EntityLocksImpl();
        entityLocksImpl.setCompanyId(companyId);
        entityLocksImpl.setLockIndex(lockIndex);
        if (entity == null)
        {
            entityLocksImpl.setEntity("");
        }
        else
        {
            entityLocksImpl.setEntity(entity);
        }
        entityLocksImpl.setLockID(lockID);
        if (lockTime == Long.MIN_VALUE)
        {
            entityLocksImpl.setLockTime(null);
        }
        else
        {
            entityLocksImpl.setLockTime(new Date(lockTime));
        }
        if (lockedBy == null)
        {
            entityLocksImpl.setLockedBy("");
        }
        else
        {
            entityLocksImpl.setLockedBy(lockedBy);
        }
        if (lockMode == null)
        {
            entityLocksImpl.setLockMode("");
        }
        else
        {
            entityLocksImpl.setLockMode(lockMode);
        }
        if (unlockTime == Long.MIN_VALUE)
        {
            entityLocksImpl.setUnlockTime(null);
        }
        else
        {
            entityLocksImpl.setUnlockTime(new Date(unlockTime));
        }
        entityLocksImpl.resetOriginalValues();
        return entityLocksImpl;
    }


    @Override
    public void readExternal(ObjectInput objectInput) throws IOException
    {
        companyId = objectInput.readLong();
        lockIndex = objectInput.readLong();
        entity = objectInput.readUTF();
        lockID = objectInput.readLong();
        lockTime = objectInput.readLong();
        lockedBy = objectInput.readUTF();
        lockMode = objectInput.readUTF();
        unlockTime = objectInput.readLong();
    }


    @Override
    public void writeExternal(ObjectOutput objectOutput) throws IOException
    {
        objectOutput.writeLong(companyId);
        objectOutput.writeLong(lockIndex);
        if (entity == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(entity);
        }
        objectOutput.writeLong(lockID);
        objectOutput.writeLong(lockTime);
        if (lockedBy == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lockedBy);
        }
        if (lockMode == null)
        {
            objectOutput.writeUTF("");
        }
        else
        {
            objectOutput.writeUTF(lockMode);
        }
        objectOutput.writeLong(unlockTime);
    }

    public long companyId;
    public long lockIndex;
    public String entity;
    public long lockID;
    public long lockTime;
    public String lockedBy;
    public String lockMode;
    public long unlockTime;
}