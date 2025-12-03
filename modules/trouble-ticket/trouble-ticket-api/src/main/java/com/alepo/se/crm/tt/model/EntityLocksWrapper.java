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

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * This class is a wrapper for {@link EntityLocks}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EntityLocks
 * @generated
 */
public class EntityLocksWrapper extends BaseModelWrapper<EntityLocks> implements EntityLocks, ModelWrapper<EntityLocks>
{

    public EntityLocksWrapper(EntityLocks entityLocks)
    {
        super(entityLocks);
    }


    @Override
    public Map<String, Object> getModelAttributes()
    {
        Map<String, Object> attributes = new HashMap<String, Object>();
        attributes.put("companyId", getCompanyId());
        attributes.put("lockIndex", getLockIndex());
        attributes.put("entity", getEntity());
        attributes.put("lockID", getLockID());
        attributes.put("lockTime", getLockTime());
        attributes.put("lockedBy", getLockedBy());
        attributes.put("lockMode", getLockMode());
        attributes.put("unlockTime", getUnlockTime());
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
        Long lockIndex = (Long) attributes.get("lockIndex");
        if (lockIndex != null)
        {
            setLockIndex(lockIndex);
        }
        String entity = (String) attributes.get("entity");
        if (entity != null)
        {
            setEntity(entity);
        }
        Long lockID = (Long) attributes.get("lockID");
        if (lockID != null)
        {
            setLockID(lockID);
        }
        Date lockTime = (Date) attributes.get("lockTime");
        if (lockTime != null)
        {
            setLockTime(lockTime);
        }
        String lockedBy = (String) attributes.get("lockedBy");
        if (lockedBy != null)
        {
            setLockedBy(lockedBy);
        }
        String lockMode = (String) attributes.get("lockMode");
        if (lockMode != null)
        {
            setLockMode(lockMode);
        }
        Date unlockTime = (Date) attributes.get("unlockTime");
        if (unlockTime != null)
        {
            setUnlockTime(unlockTime);
        }
    }


    /**
     * Returns the company ID of this entity locks.
     *
     * @return the company ID of this entity locks
     */
    @Override
    public long getCompanyId()
    {
        return model.getCompanyId();
    }


    /**
     * Returns the entity of this entity locks.
     *
     * @return the entity of this entity locks
     */
    @Override
    public String getEntity()
    {
        return model.getEntity();
    }


    /**
     * Returns the locked by of this entity locks.
     *
     * @return the locked by of this entity locks
     */
    @Override
    public String getLockedBy()
    {
        return model.getLockedBy();
    }


    /**
     * Returns the lock ID of this entity locks.
     *
     * @return the lock ID of this entity locks
     */
    @Override
    public long getLockID()
    {
        return model.getLockID();
    }


    /**
     * Returns the lock index of this entity locks.
     *
     * @return the lock index of this entity locks
     */
    @Override
    public long getLockIndex()
    {
        return model.getLockIndex();
    }


    /**
     * Returns the lock mode of this entity locks.
     *
     * @return the lock mode of this entity locks
     */
    @Override
    public String getLockMode()
    {
        return model.getLockMode();
    }


    /**
     * Returns the lock time of this entity locks.
     *
     * @return the lock time of this entity locks
     */
    @Override
    public Date getLockTime()
    {
        return model.getLockTime();
    }


    /**
     * Returns the primary key of this entity locks.
     *
     * @return the primary key of this entity locks
     */
    @Override
    public long getPrimaryKey()
    {
        return model.getPrimaryKey();
    }


    /**
     * Returns the unlock time of this entity locks.
     *
     * @return the unlock time of this entity locks
     */
    @Override
    public Date getUnlockTime()
    {
        return model.getUnlockTime();
    }


    @Override
    public void persist()
    {
        model.persist();
    }


    /**
     * Sets the company ID of this entity locks.
     *
     * @param companyId the company ID of this entity locks
     */
    @Override
    public void setCompanyId(long companyId)
    {
        model.setCompanyId(companyId);
    }


    /**
     * Sets the entity of this entity locks.
     *
     * @param entity the entity of this entity locks
     */
    @Override
    public void setEntity(String entity)
    {
        model.setEntity(entity);
    }


    /**
     * Sets the locked by of this entity locks.
     *
     * @param lockedBy the locked by of this entity locks
     */
    @Override
    public void setLockedBy(String lockedBy)
    {
        model.setLockedBy(lockedBy);
    }


    /**
     * Sets the lock ID of this entity locks.
     *
     * @param lockID the lock ID of this entity locks
     */
    @Override
    public void setLockID(long lockID)
    {
        model.setLockID(lockID);
    }


    /**
     * Sets the lock index of this entity locks.
     *
     * @param lockIndex the lock index of this entity locks
     */
    @Override
    public void setLockIndex(long lockIndex)
    {
        model.setLockIndex(lockIndex);
    }


    /**
     * Sets the lock mode of this entity locks.
     *
     * @param lockMode the lock mode of this entity locks
     */
    @Override
    public void setLockMode(String lockMode)
    {
        model.setLockMode(lockMode);
    }


    /**
     * Sets the lock time of this entity locks.
     *
     * @param lockTime the lock time of this entity locks
     */
    @Override
    public void setLockTime(Date lockTime)
    {
        model.setLockTime(lockTime);
    }


    /**
     * Sets the primary key of this entity locks.
     *
     * @param primaryKey the primary key of this entity locks
     */
    @Override
    public void setPrimaryKey(long primaryKey)
    {
        model.setPrimaryKey(primaryKey);
    }


    /**
     * Sets the unlock time of this entity locks.
     *
     * @param unlockTime the unlock time of this entity locks
     */
    @Override
    public void setUnlockTime(Date unlockTime)
    {
        model.setUnlockTime(unlockTime);
    }


    @Override
    protected EntityLocksWrapper wrap(EntityLocks entityLocks)
    {
        return new EntityLocksWrapper(entityLocks);
    }
}