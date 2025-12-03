package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.tt.model.EntityLocks;
import com.alepo.se.crm.tt.service.EntityLocksLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.EntityLocksLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Provides local service implementation for managing entity locks. This class handles
 * operations such as retrieving and deleting locks associated with entities, ensuring
 * that access to these entities is properly synchronized across the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.EntityLocks", service = AopService.class)
public class EntityLocksLocalServiceImpl extends EntityLocksLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(EntityLocksLocalServiceImpl.class);


    /**
     * Deletes the lock for a specific entity based on the entity name and lock index.
     * This method is typically used when an entity no longer needs to be locked, allowing
     * other processes to access or modify the entity.
     *
     * @param entityName The name of the entity for which to delete the lock.
     * @param lockIndex The index of the lock to delete.
     * @return The EntityLocks object that was deleted, or null if there was no lock to
     *         delete.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public EntityLocks deleteEntityLocks(String entityName, long lockIndex) throws PortalException, SystemException
    {
        try
        {
            EntityLocks lockObj = EntityLocksLocalServiceUtil.createEntityLocks(0L);
            DynamicQuery query = EntityLocksLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("lockID").eq(lockIndex))
                    .add(PropertyFactoryUtil.forName("entity").eq(entityName));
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
        return null;
    }


    /**
     * Retrieves the lock details for a specific entity based on the entity name and lock
     * index. This method is used to obtain lock information in order to manage concurrent
     * access to the entity.
     *
     * @param entityName The name of the entity for which to retrieve the lock details.
     * @param lockIndex The index of the lock to retrieve.
     * @return The EntityLocks object containing the lock details, or null if no lock is
     *         found.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public EntityLocks getEntityLocks(String entityName, long lockIndex) throws PortalException, SystemException
    {
        EntityLocks lockObj = EntityLocksLocalServiceUtil.createEntityLocks(0L);
        try
        {
            DynamicQuery query = EntityLocksLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("lockID").eq(lockIndex))
                    .add(PropertyFactoryUtil.forName("entity").eq(entityName));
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
