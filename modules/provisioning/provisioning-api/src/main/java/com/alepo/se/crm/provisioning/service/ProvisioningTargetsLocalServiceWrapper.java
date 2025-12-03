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
package com.alepo.se.crm.provisioning.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ProvisioningTargetsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTargetsLocalService
 * @generated
 */
public class ProvisioningTargetsLocalServiceWrapper implements ProvisioningTargetsLocalService, ServiceWrapper<ProvisioningTargetsLocalService>
{

    public ProvisioningTargetsLocalServiceWrapper(ProvisioningTargetsLocalService provisioningTargetsLocalService)
    {
        _provisioningTargetsLocalService = provisioningTargetsLocalService;
    }


    /**
     * Adds the provisioning targets to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was added
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets addProvisioningTargets(
            com.alepo.se.crm.provisioning.model.ProvisioningTargets provisioningTargets) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetsLocalService.addProvisioningTargets(provisioningTargets);
    }


    /**
     * Clears the cache holding ProvisioningTargets. This method should be called when
     * there is a need to refresh the cache, typically after updates to the provisioning
     * targets data to ensure that subsequent retrievals reflect the most recent state.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void clearCache()
    {
        _provisioningTargetsLocalService.clearCache();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning targets with the primary key. Does not add the
     * provisioning targets to the database.
     *
     * @param provisioningTargetIndex the primary key for the new provisioning targets
     * @return the new provisioning targets
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets createProvisioningTargets(long provisioningTargetIndex)
    {
        return _provisioningTargetsLocalService.createProvisioningTargets(provisioningTargetIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws PortalException if a provisioning targets with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets deleteProvisioningTargets(long provisioningTargetIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetsLocalService.deleteProvisioningTargets(provisioningTargetIndex);
    }


    /**
     * Deletes the provisioning targets from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was removed
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets deleteProvisioningTargets(
            com.alepo.se.crm.provisioning.model.ProvisioningTargets provisioningTargets) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetsLocalService.deleteProvisioningTargets(provisioningTargets);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningTargetsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningTargetsLocalService.dynamicQuery();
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
        return _provisioningTargetsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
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
        return _provisioningTargetsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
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
        return _provisioningTargetsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningTargetsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningTargetsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets fetchProvisioningTargets(long provisioningTargetIndex)
    {
        return _provisioningTargetsLocalService.fetchProvisioningTargets(provisioningTargetIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningTargetsLocalService.getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of active provisioning targets. These are targets that are
     * currently operational and in use. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of active ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve active provisioning targets
     *             is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargets> getActiveProvisioningTargets()
            throws ClassNotFoundException, com.liferay.portal.kernel.exception.SystemException, IllegalAccessException, IllegalArgumentException,
            java.lang.reflect.InvocationTargetException, NoSuchMethodException
    {
        return _provisioningTargetsLocalService.getActiveProvisioningTargets();
    }


    /**
     * Retrieves a list of asynchronous provisioning targets. These targets can be
     * processed without immediate response to the requester. The method checks the cache
     * first and then the persistent storage if necessary.
     *
     * @return A list of asynchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve asynchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargets> getAsyncProvisioningTargets()
            throws ClassNotFoundException, com.liferay.portal.kernel.exception.SystemException, IllegalAccessException, IllegalArgumentException,
            java.lang.reflect.InvocationTargetException, NoSuchMethodException
    {
        return _provisioningTargetsLocalService.getAsyncProvisioningTargets();
    }


    /**
     * Retrieves a list of inactive provisioning targets. These are targets that are not
     * currently in use or operational. The method checks the cache first and then the
     * persistent storage if necessary.
     *
     * @return A list of inactive ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve inactive provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargets> getInActiveProvisioningTargets()
            throws ClassNotFoundException, com.liferay.portal.kernel.exception.SystemException, IllegalAccessException, IllegalArgumentException,
            java.lang.reflect.InvocationTargetException, NoSuchMethodException
    {
        return _provisioningTargetsLocalService.getInActiveProvisioningTargets();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningTargetsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningTargetsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning targets with the primary key.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws PortalException if a provisioning targets with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets getProvisioningTargets(long provisioningTargetIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTargetsLocalService.getProvisioningTargets(provisioningTargetIndex);
    }


    /**
     * Retrieves a provisioning target by its name. This method looks up the target in the
     * cache first and, if not found, attempts to retrieve it from persistent storage.
     *
     * @param provisioningTargetsName The name of the provisioning target to retrieve.
     * @return The ProvisioningTargets object associated with the given name.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchProvisioningTargetsException If the provisioning target does not
     *             exist. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets getProvisioningTargets(String provisioningTargetsName)
            throws com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetsLocalService.getProvisioningTargets(provisioningTargetsName);
    }


    /**
     * Returns a range of all the provisioning targetses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of provisioning targetses
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargets> getProvisioningTargetses(int start, int end)
    {
        return _provisioningTargetsLocalService.getProvisioningTargetses(start, end);
    }


    /**
     * Returns the number of provisioning targetses.
     *
     * @return the number of provisioning targetses
     */
    @Override
    public int getProvisioningTargetsesCount()
    {
        return _provisioningTargetsLocalService.getProvisioningTargetsesCount();
    }


    /**
     * Retrieves a list of synchronous provisioning targets. These are provisioning
     * targets that require immediate processing. The method checks the cache first and
     * then the persistent storage if necessary.
     *
     * @return A list of synchronous ProvisioningTargets.
     * @throws SystemException If a system-level error occurs during retrieval.
     * @throws NoSuchMethodException If the method to retrieve synchronous provisioning
     *             targets is not found.
     * @throws ClassNotFoundException If the ProvisioningTargets class definition is not
     *             found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningTargets> getSyncProvisioningTargets()
            throws ClassNotFoundException, com.liferay.portal.kernel.exception.SystemException, IllegalAccessException, IllegalArgumentException,
            java.lang.reflect.InvocationTargetException, NoSuchMethodException
    {
        return _provisioningTargetsLocalService.getSyncProvisioningTargets();
    }


    /**
     * Updates the provisioning targets in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTargetsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTargets the provisioning targets
     * @return the provisioning targets that was updated
     * @throws AlepoRollBackException
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningTargets updateProvisioningTargets(
            com.alepo.se.crm.provisioning.model.ProvisioningTargets provisioningTargets)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTargetsLocalService.updateProvisioningTargets(provisioningTargets);
    }


    @Override
    public ProvisioningTargetsLocalService getWrappedService()
    {
        return _provisioningTargetsLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningTargetsLocalService provisioningTargetsLocalService)
    {
        _provisioningTargetsLocalService = provisioningTargetsLocalService;
    }

    private ProvisioningTargetsLocalService _provisioningTargetsLocalService;
}