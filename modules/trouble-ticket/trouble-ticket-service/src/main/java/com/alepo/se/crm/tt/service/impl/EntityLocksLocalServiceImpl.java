/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.EntityLocks;
import com.alepo.se.crm.tt.service.EntityLocksLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.EntityLocksLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.osgi.service.component.annotations.Component;

/**
 * The implementation of the entity locks local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added, rerun ServiceBuilder to copy their definitions into the <code>com.alepo.se.crm.tt.service.EntityLocksLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on the propagated JAAS credentials because this service can only be accessed from within the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EntityLocksLocalServiceBaseImpl
 */
@Component(
	property = "model.class.name=com.alepo.se.crm.tt.model.EntityLocks",
	service = AopService.class
)
public class EntityLocksLocalServiceImpl
	extends EntityLocksLocalServiceBaseImpl {

    private static final Log logger = LogFactoryUtil.getLog(EntityLocksLocalServiceImpl.class);


    public EntityLocks deleteEntityLocks(String entityName, long lockIndex) throws PortalException,SystemException
    {
        try
        {
            EntityLocks lockObj = EntityLocksLocalServiceUtil.createEntityLocks(/* TODO: FIX PRIMARY KEY*/);
            DynamicQuery query = EntityLocksLocalServiceUtil.dynamicQuery().add(
                    PropertyFactoryUtil.forName("lockID").eq(lockIndex)).add(
                            PropertyFactoryUtil.forName("entity").eq(entityName));
            List<Object> listEntiry = EntityLocksLocalServiceUtil.dynamicQuery(query);
            if (!listEntiry.isEmpty())
            {
                for (Object object : listEntiry)
                {
                    lockObj = (EntityLocks) object;
                }
            }
            logger.debug("deleting the EntityLocks record with ID: " + lockIndex);
            return super.deleteEntityLocks(lockObj.getLockIndex());
        }
        catch (Exception e)
        {
            logger.error("Error while deleting the EntityLocks record with ID: " + lockIndex + " - " + e.getMessage());
        }
    }
    
    public EntityLocks getEntityLocks(String entityName, long lockIndex) throws PortalException,SystemException
    {
        EntityLocks lockObj = EntityLocksLocalServiceUtil.createEntityLocks(/* TODO: FIX PRIMARY KEY*/);
        try
        {
            DynamicQuery query = EntityLocksLocalServiceUtil.dynamicQuery().add(
                    PropertyFactoryUtil.forName("lockID").eq(lockIndex)).add(
                            PropertyFactoryUtil.forName("entity").eq(entityName));
            List<Object> listEntiry = EntityLocksLocalServiceUtil.dynamicQuery(query);
            if (!listEntiry.isEmpty())
            {
                for (Object object : listEntiry)
                {
                    lockObj = (EntityLocks) object;
                }
            }
            logger.debug("Reading the EntityLocks record with ID: " + lockIndex);
        }
        catch (Exception e)
        {
            logger.error("Error while getting the EntityLocks record with ID: " + lockIndex + " - " + e.getMessage());
        }
        return lockObj;
    }
}