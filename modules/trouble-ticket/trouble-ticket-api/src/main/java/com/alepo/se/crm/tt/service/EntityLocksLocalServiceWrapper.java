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
package com.alepo.se.crm.tt.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link EntityLocksLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see EntityLocksLocalService
 * @generated
 */
public class EntityLocksLocalServiceWrapper implements EntityLocksLocalService, ServiceWrapper<EntityLocksLocalService>
{

    public EntityLocksLocalServiceWrapper(EntityLocksLocalService entityLocksLocalService)
    {
        _entityLocksLocalService = entityLocksLocalService;
    }


    /**
     * Adds the entity locks to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EntityLocksLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param entityLocks the entity locks
     * @return the entity locks that was added
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks addEntityLocks(com.alepo.se.crm.tt.model.EntityLocks entityLocks)
    {
        return _entityLocksLocalService.addEntityLocks(entityLocks);
    }


    /**
     * Creates a new entity locks with the primary key. Does not add the entity locks to
     * the database.
     *
     * @param lockIndex the primary key for the new entity locks
     * @return the new entity locks
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks createEntityLocks(long lockIndex)
    {
        return _entityLocksLocalService.createEntityLocks(lockIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _entityLocksLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the entity locks from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EntityLocksLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param entityLocks the entity locks
     * @return the entity locks that was removed
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks deleteEntityLocks(com.alepo.se.crm.tt.model.EntityLocks entityLocks)
    {
        return _entityLocksLocalService.deleteEntityLocks(entityLocks);
    }


    /**
     * Deletes the entity locks with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EntityLocksLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks that was removed
     * @throws PortalException if a entity locks with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks deleteEntityLocks(long lockIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _entityLocksLocalService.deleteEntityLocks(lockIndex);
    }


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
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks deleteEntityLocks(String entityName, long lockIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _entityLocksLocalService.deleteEntityLocks(entityName, lockIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _entityLocksLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _entityLocksLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _entityLocksLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _entityLocksLocalService.dynamicQuery(dynamicQuery);
    }


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.tt.model.impl.EntityLocksModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _entityLocksLocalService.dynamicQuery(dynamicQuery, start, end);
    }


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.tt.model.impl.EntityLocksModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _entityLocksLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _entityLocksLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _entityLocksLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.tt.model.EntityLocks fetchEntityLocks(long lockIndex)
    {
        return _entityLocksLocalService.fetchEntityLocks(lockIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _entityLocksLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the entity locks with the primary key.
     *
     * @param lockIndex the primary key of the entity locks
     * @return the entity locks
     * @throws PortalException if a entity locks with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks getEntityLocks(long lockIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _entityLocksLocalService.getEntityLocks(lockIndex);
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
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks getEntityLocks(String entityName, long lockIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _entityLocksLocalService.getEntityLocks(entityName, lockIndex);
    }


    /**
     * Returns a range of all the entity lockses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.tt.model.impl.EntityLocksModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of entity lockses
     * @param end the upper bound of the range of entity lockses (not inclusive)
     * @return the range of entity lockses
     */
    @Override
    public java.util.List<com.alepo.se.crm.tt.model.EntityLocks> getEntityLockses(int start, int end)
    {
        return _entityLocksLocalService.getEntityLockses(start, end);
    }


    /**
     * Returns the number of entity lockses.
     *
     * @return the number of entity lockses
     */
    @Override
    public int getEntityLocksesCount()
    {
        return _entityLocksLocalService.getEntityLocksesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _entityLocksLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _entityLocksLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _entityLocksLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the entity locks in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect EntityLocksLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param entityLocks the entity locks
     * @return the entity locks that was updated
     */
    @Override
    public com.alepo.se.crm.tt.model.EntityLocks updateEntityLocks(com.alepo.se.crm.tt.model.EntityLocks entityLocks)
    {
        return _entityLocksLocalService.updateEntityLocks(entityLocks);
    }


    @Override
    public EntityLocksLocalService getWrappedService()
    {
        return _entityLocksLocalService;
    }


    @Override
    public void setWrappedService(EntityLocksLocalService entityLocksLocalService)
    {
        _entityLocksLocalService = entityLocksLocalService;
    }

    private EntityLocksLocalService _entityLocksLocalService;
}