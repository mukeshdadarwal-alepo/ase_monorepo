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
 * Provides a wrapper for {@link WebhookParameterLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameterLocalService
 * @generated
 */
public class WebhookParameterLocalServiceWrapper implements ServiceWrapper<WebhookParameterLocalService>, WebhookParameterLocalService
{

    public WebhookParameterLocalServiceWrapper(WebhookParameterLocalService webhookParameterLocalService)
    {
        _webhookParameterLocalService = webhookParameterLocalService;
    }


    /**
     * Adds a new webhook parameter
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param name the parameter name
     * @param value the parameter value
     * @param type the parameter type (header, query, body)
     * @param serviceContext the service context
     * @return the new webhook parameter
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter addWebhookParameter(long companyId, long webhookConfigId, String name, String value,
            String type, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.addWebhookParameter(companyId, webhookConfigId, name, value, type, serviceContext);
    }


    /**
     * Adds the webhook parameter to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookParameterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookParameter the webhook parameter
     * @return the webhook parameter that was added
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter addWebhookParameter(
            com.alepo.se.crm.provisioning.model.WebhookParameter webhookParameter)
    {
        return _webhookParameterLocalService.addWebhookParameter(webhookParameter);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new webhook parameter with the primary key. Does not add the webhook
     * parameter to the database.
     *
     * @param webhookParameterId the primary key for the new webhook parameter
     * @return the new webhook parameter
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter createWebhookParameter(long webhookParameterId)
    {
        return _webhookParameterLocalService.createWebhookParameter(webhookParameterId);
    }


    /**
     * Deletes all parameters associated with a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     */
    @Override
    public void deleteParametersByWebhookConfigId(long webhookConfigId)
    {
        _webhookParameterLocalService.deleteParametersByWebhookConfigId(webhookConfigId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the webhook parameter with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookParameterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter that was removed
     * @throws PortalException if a webhook parameter with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter deleteWebhookParameter(long webhookParameterId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.deleteWebhookParameter(webhookParameterId);
    }


    /**
     * Deletes the webhook parameter from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookParameterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookParameter the webhook parameter
     * @return the webhook parameter that was removed
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter deleteWebhookParameter(
            com.alepo.se.crm.provisioning.model.WebhookParameter webhookParameter)
    {
        return _webhookParameterLocalService.deleteWebhookParameter(webhookParameter);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webhookParameterLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webhookParameterLocalService.dynamicQuery();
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
        return _webhookParameterLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookParameterModelImpl</code>.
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
        return _webhookParameterLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookParameterModelImpl</code>.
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
        return _webhookParameterLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _webhookParameterLocalService.dynamicQueryCount(dynamicQuery);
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
        return _webhookParameterLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Returns the webhook parameter with the specified name for a webhook configuration,
     * or null if it could not be found.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param name the parameter name
     * @return the matching webhook parameter, or null if none could be found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter fetchParameterByName(long companyId, long webhookConfigId, String name)
    {
        return _webhookParameterLocalService.fetchParameterByName(companyId, webhookConfigId, name);
    }


    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter fetchWebhookParameter(long webhookParameterId)
    {
        return _webhookParameterLocalService.fetchWebhookParameter(webhookParameterId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webhookParameterLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webhookParameterLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webhookParameterLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns all parameters of a specific type for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @param type the parameter type (header, query, body)
     * @return the matching webhook parameters
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookParameter> getParametersByType(long webhookConfigId, String type)
    {
        return _webhookParameterLocalService.getParametersByType(webhookConfigId, type);
    }


    /**
     * Returns all parameters for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @return the matching webhook parameters
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookParameter> getParametersByWebhookConfigId(long webhookConfigId)
    {
        return _webhookParameterLocalService.getParametersByWebhookConfigId(webhookConfigId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the webhook parameter with the primary key.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws PortalException if a webhook parameter with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter getWebhookParameter(long webhookParameterId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.getWebhookParameter(webhookParameterId);
    }


    /**
     * Returns a range of all the webhook parameters.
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
     * <code>com.alepo.se.crm.provisioning.model.impl.WebhookParameterModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of webhook parameters
     * @param end the upper bound of the range of webhook parameters (not inclusive)
     * @return the range of webhook parameters
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookParameter> getWebhookParameters(int start, int end)
    {
        return _webhookParameterLocalService.getWebhookParameters(start, end);
    }


    /**
     * Returns the number of webhook parameters.
     *
     * @return the number of webhook parameters
     */
    @Override
    public int getWebhookParametersCount()
    {
        return _webhookParameterLocalService.getWebhookParametersCount();
    }


    /**
     * Updates a webhook parameter
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @param name the parameter name
     * @param value the parameter value
     * @param type the parameter type (header, query, body)
     * @param serviceContext the service context
     * @return the updated webhook parameter
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter updateWebhookParameter(long webhookParameterId, String name, String value,
            String type, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.updateWebhookParameter(webhookParameterId, name, value, type, serviceContext);
    }


    /**
     * Updates the webhook parameter in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebhookParameterLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webhookParameter the webhook parameter
     * @return the webhook parameter that was updated
     */
    @Override
    public com.alepo.se.crm.provisioning.model.WebhookParameter updateWebhookParameter(
            com.alepo.se.crm.provisioning.model.WebhookParameter webhookParameter)
    {
        return _webhookParameterLocalService.updateWebhookParameter(webhookParameter);
    }


    /**
     * Batch adds or updates webhook parameters for a webhook configuration. Existing
     * parameters not included in the input lists are deleted.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param parameterIds the list of existing parameter IDs to update (or null for new)
     * @param names the list of parameter names
     * @param values the list of parameter values
     * @param types the list of parameter types
     * @param serviceContext the service context
     * @return the list of webhook parameters
     * @throws PortalException if a portal exception occurred
     * @throws AlepoCustomException
     */
    @Override
    public java.util.List<com.alepo.se.crm.provisioning.model.WebhookParameter> updateWebhookParameters(long companyId, long webhookConfigId,
            long[] parameterIds, String[] names, String[] values, String[] types, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, com.liferay.portal.kernel.exception.PortalException
    {
        return _webhookParameterLocalService.updateWebhookParameters(companyId, webhookConfigId, parameterIds, names, values, types, serviceContext);
    }


    @Override
    public WebhookParameterLocalService getWrappedService()
    {
        return _webhookParameterLocalService;
    }


    @Override
    public void setWrappedService(WebhookParameterLocalService webhookParameterLocalService)
    {
        _webhookParameterLocalService = webhookParameterLocalService;
    }

    private WebhookParameterLocalService _webhookParameterLocalService;
}