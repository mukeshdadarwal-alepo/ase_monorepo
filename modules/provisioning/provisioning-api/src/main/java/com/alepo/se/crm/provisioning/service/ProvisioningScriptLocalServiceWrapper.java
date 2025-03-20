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
 * Provides a wrapper for {@link ProvisioningScriptLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningScriptLocalService
 * @generated
 */
public class ProvisioningScriptLocalServiceWrapper implements ProvisioningScriptLocalService, ServiceWrapper<ProvisioningScriptLocalService>
{

    public ProvisioningScriptLocalServiceWrapper(ProvisioningScriptLocalService provisioningScriptLocalService)
    {
        _provisioningScriptLocalService = provisioningScriptLocalService;
    }


    /**
     * Adds the provisioning script to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningScript the provisioning script
     * @return the provisioning script that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript addProvisioningScript(
            com.alepo.se.crm.provisioning.model.ProvisioningScript provisioningScript)
    {
        return _provisioningScriptLocalService.addProvisioningScript(provisioningScript);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning script with the primary key. Does not add the
     * provisioning script to the database.
     *
     * @param scriptIndex the primary key for the new provisioning script
     * @return the new provisioning script
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript createProvisioningScript(long scriptIndex)
    {
        return _provisioningScriptLocalService.createProvisioningScript(scriptIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning script with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script that was removed
     * @throws PortalException if a provisioning script with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript deleteProvisioningScript(long scriptIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptLocalService.deleteProvisioningScript(scriptIndex);
    }


    /**
     * Deletes the provisioning script from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningScript the provisioning script
     * @return the provisioning script that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript deleteProvisioningScript(
            com.alepo.se.crm.provisioning.model.ProvisioningScript provisioningScript)
    {
        return _provisioningScriptLocalService.deleteProvisioningScript(provisioningScript);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningScriptLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningScriptLocalService.dynamicQuery();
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
        return _provisioningScriptLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptModelImpl</code>.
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
        return _provisioningScriptLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptModelImpl</code>.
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
        return _provisioningScriptLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningScriptLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningScriptLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript fetchProvisioningScript(long scriptIndex)
    {
        return _provisioningScriptLocalService.fetchProvisioningScript(scriptIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningScriptLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningScriptLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningScriptLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning script with the primary key.
     *
     * @param scriptIndex the primary key of the provisioning script
     * @return the provisioning script
     * @throws PortalException if a provisioning script with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript getProvisioningScript(long scriptIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningScriptLocalService.getProvisioningScript(scriptIndex);
    }


    /**
     * Returns a range of all the provisioning scripts.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.ProvisioningScriptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning scripts
     * @param end the upper bound of the range of provisioning scripts (not inclusive)
     * @return the range of provisioning scripts
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.ProvisioningScript> getProvisioningScripts(int start, int end)
    {
        return _provisioningScriptLocalService.getProvisioningScripts(start, end);
    }


    /**
     * Returns the number of provisioning scripts.
     *
     * @return the number of provisioning scripts
     */
    @Override
    public int getProvisioningScriptsCount()
    {
        return _provisioningScriptLocalService.getProvisioningScriptsCount();
    }


    /**
     * Updates the provisioning script in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningScriptLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningScript the provisioning script
     * @return the provisioning script that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.ProvisioningScript updateProvisioningScript(
            com.alepo.se.crm.provisioning.model.ProvisioningScript provisioningScript)
    {
        return _provisioningScriptLocalService.updateProvisioningScript(provisioningScript);
    }


    @Override
    public ProvisioningScriptLocalService getWrappedService()
    {
        return _provisioningScriptLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningScriptLocalService provisioningScriptLocalService)
    {
        _provisioningScriptLocalService = provisioningScriptLocalService;
    }

    private ProvisioningScriptLocalService _provisioningScriptLocalService;
}