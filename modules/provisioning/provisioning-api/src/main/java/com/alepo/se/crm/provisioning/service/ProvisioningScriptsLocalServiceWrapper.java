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
 * Provides a wrapper for {@link ProvisioningScriptsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScriptsLocalService
 * @generated
 */
public class ProvisioningScriptsLocalServiceWrapper implements ProvisioningScriptsLocalService, ServiceWrapper<ProvisioningScriptsLocalService>
{

    public ProvisioningScriptsLocalServiceWrapper(ProvisioningScriptsLocalService provisioningScriptsLocalService)
    {
        _provisioningScriptsLocalService = provisioningScriptsLocalService;
    }


    /**
     * Adds the provisioning scripts to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningScripts the provisioning scripts
     * @return the provisioning scripts that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts addProvisioningScripts(
            com.alepo.se.crm.provisioning.model.ProvisioningScripts provisioningScripts)
    {
        return _provisioningScriptsLocalService.addProvisioningScripts(provisioningScripts);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning scripts with the primary key. Does not add the
     * provisioning scripts to the database.
     *
     * @param scriptIndex the primary key for the new provisioning scripts
     * @return the new provisioning scripts
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts createProvisioningScripts(long scriptIndex)
    {
        return _provisioningScriptsLocalService.createProvisioningScripts(scriptIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning scripts with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts that was removed
     * @throws PortalException if a provisioning scripts with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts deleteProvisioningScripts(long scriptIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptsLocalService.deleteProvisioningScripts(scriptIndex);
    }


    /**
     * Deletes the provisioning scripts from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningScripts the provisioning scripts
     * @return the provisioning scripts that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts deleteProvisioningScripts(
            com.alepo.se.crm.provisioning.model.ProvisioningScripts provisioningScripts)
    {
        return _provisioningScriptsLocalService.deleteProvisioningScripts(provisioningScripts);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningScriptsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningScriptsLocalService.dynamicQuery();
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
        return _provisioningScriptsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptsModelImpl</code>.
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
        return _provisioningScriptsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptsModelImpl</code>.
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
        return _provisioningScriptsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningScriptsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningScriptsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts fetchProvisioningScripts(long scriptIndex)
    {
        return _provisioningScriptsLocalService.fetchProvisioningScripts(scriptIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningScriptsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningScriptsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningScriptsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning scripts with the primary key.
     *
     * @param scriptIndex the primary key of the provisioning scripts
     * @return the provisioning scripts
     * @throws PortalException if a provisioning scripts with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts getProvisioningScripts(long scriptIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptsLocalService.getProvisioningScripts(scriptIndex);
    }


    /**
     * Returns a range of all the provisioning scriptses.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scriptses
     * @param end the upper bound of the range of provisioning scriptses (not inclusive)
     * @return the range of provisioning scriptses
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningScripts> getProvisioningScriptses(int start, int end)
    {
        return _provisioningScriptsLocalService.getProvisioningScriptses(start, end);
    }


    /**
     * Returns the number of provisioning scriptses.
     *
     * @return the number of provisioning scriptses
     */
    @Override
    public int getProvisioningScriptsesCount()
    {
        return _provisioningScriptsLocalService.getProvisioningScriptsesCount();
    }


    /**
     * Updates the provisioning scripts in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningScripts the provisioning scripts
     * @return the provisioning scripts that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScripts updateProvisioningScripts(
            com.alepo.se.crm.provisioning.model.ProvisioningScripts provisioningScripts)
    {
        return _provisioningScriptsLocalService.updateProvisioningScripts(provisioningScripts);
    }


    @Override
    public ProvisioningScriptsLocalService getWrappedService()
    {
        return _provisioningScriptsLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningScriptsLocalService provisioningScriptsLocalService)
    {
        _provisioningScriptsLocalService = provisioningScriptsLocalService;
    }

    private ProvisioningScriptsLocalService _provisioningScriptsLocalService;
}