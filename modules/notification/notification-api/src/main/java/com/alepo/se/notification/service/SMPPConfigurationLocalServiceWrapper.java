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
package com.alepo.se.notification.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SMPPConfigurationLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SMPPConfigurationLocalService
 * @generated
 */
public class SMPPConfigurationLocalServiceWrapper implements ServiceWrapper<SMPPConfigurationLocalService>, SMPPConfigurationLocalService
{

    public SMPPConfigurationLocalServiceWrapper(SMPPConfigurationLocalService smppConfigurationLocalService)
    {
        _smppConfigurationLocalService = smppConfigurationLocalService;
    }


    /**
     * Adds the smpp configuration to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMPPConfigurationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smppConfiguration the smpp configuration
     * @return the smpp configuration that was added
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration addSMPPConfiguration(com.alepo.se.notification.model.SMPPConfiguration smppConfiguration)
    {
        return _smppConfigurationLocalService.addSMPPConfiguration(smppConfiguration);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smppConfigurationLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new smpp configuration with the primary key. Does not add the smpp
     * configuration to the database.
     *
     * @param recId the primary key for the new smpp configuration
     * @return the new smpp configuration
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration createSMPPConfiguration(int recId)
    {
        return _smppConfigurationLocalService.createSMPPConfiguration(recId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smppConfigurationLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the smpp configuration with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMPPConfigurationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration that was removed
     * @throws PortalException if a smpp configuration with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration deleteSMPPConfiguration(int recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smppConfigurationLocalService.deleteSMPPConfiguration(recId);
    }


    /**
     * Deletes the smpp configuration from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMPPConfigurationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smppConfiguration the smpp configuration
     * @return the smpp configuration that was removed
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration deleteSMPPConfiguration(
            com.alepo.se.notification.model.SMPPConfiguration smppConfiguration)
    {
        return _smppConfigurationLocalService.deleteSMPPConfiguration(smppConfiguration);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _smppConfigurationLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _smppConfigurationLocalService.dynamicQuery();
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
        return _smppConfigurationLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.notification.model.impl.SMPPConfigurationModelImpl</code>.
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
        return _smppConfigurationLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.notification.model.impl.SMPPConfigurationModelImpl</code>.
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
        return _smppConfigurationLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _smppConfigurationLocalService.dynamicQueryCount(dynamicQuery);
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
        return _smppConfigurationLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.notification.model.SMPPConfiguration fetchSMPPConfiguration(int recId)
    {
        return _smppConfigurationLocalService.fetchSMPPConfiguration(recId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _smppConfigurationLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _smppConfigurationLocalService.getIndexableActionableDynamicQuery();
    }


    @Override
    public com.alepo.se.notification.model.SMPPConfiguration getOrCreateSMPPConfigurationByCompanyId(long companyId) throws Exception
    {
        return _smppConfigurationLocalService.getOrCreateSMPPConfigurationByCompanyId(companyId);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _smppConfigurationLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smppConfigurationLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the smpp configuration with the primary key.
     *
     * @param recId the primary key of the smpp configuration
     * @return the smpp configuration
     * @throws PortalException if a smpp configuration with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration getSMPPConfiguration(int recId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _smppConfigurationLocalService.getSMPPConfiguration(recId);
    }


    /**
     * Gets SMPP configuration by recId and companyId for multi-tenant safety
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration getSMPPConfigurationByRecIdAndCompanyId(int recId, long companyId) throws Exception
    {
        return _smppConfigurationLocalService.getSMPPConfigurationByRecIdAndCompanyId(recId, companyId);
    }


    /**
     * Returns a range of all the smpp configurations.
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
     * <code>com.alepo.se.notification.model.impl.SMPPConfigurationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of smpp configurations
     * @param end the upper bound of the range of smpp configurations (not inclusive)
     * @return the range of smpp configurations
     */
    @Override
    public java.util.List<com.alepo.se.notification.model.SMPPConfiguration> getSMPPConfigurations(int start, int end)
    {
        return _smppConfigurationLocalService.getSMPPConfigurations(start, end);
    }


    /**
     * Returns the number of smpp configurations.
     *
     * @return the number of smpp configurations
     */
    @Override
    public int getSMPPConfigurationsCount()
    {
        return _smppConfigurationLocalService.getSMPPConfigurationsCount();
    }


    /**
     * Updates the smpp configuration in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SMPPConfigurationLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param smppConfiguration the smpp configuration
     * @return the smpp configuration that was updated
     * @throws SystemException
     */
    @Override
    public com.alepo.se.notification.model.SMPPConfiguration updateSMPPConfiguration(
            com.alepo.se.notification.model.SMPPConfiguration smppConfiguration) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _smppConfigurationLocalService.updateSMPPConfiguration(smppConfiguration);
    }


    @Override
    public SMPPConfigurationLocalService getWrappedService()
    {
        return _smppConfigurationLocalService;
    }


    @Override
    public void setWrappedService(SMPPConfigurationLocalService smppConfigurationLocalService)
    {
        _smppConfigurationLocalService = smppConfigurationLocalService;
    }

    private SMPPConfigurationLocalService _smppConfigurationLocalService;
}