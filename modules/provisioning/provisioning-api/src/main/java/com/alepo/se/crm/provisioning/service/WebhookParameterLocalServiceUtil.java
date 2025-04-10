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

import com.alepo.se.crm.provisioning.model.WebhookParameter;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for WebhookParameter. This utility wraps
 * <code>com.alepo.se.crm.provisioning.service.impl.WebhookParameterLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameterLocalService
 * @generated
 */
public class WebhookParameterLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.WebhookParameterLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static WebhookParameter addWebhookParameter(long companyId, long webhookConfigId, String name, String value, String type,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, PortalException
    {
        return getService().addWebhookParameter(companyId, webhookConfigId, name, value, type, serviceContext);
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
    public static WebhookParameter addWebhookParameter(WebhookParameter webhookParameter)
    {
        return getService().addWebhookParameter(webhookParameter);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new webhook parameter with the primary key. Does not add the webhook
     * parameter to the database.
     *
     * @param webhookParameterId the primary key for the new webhook parameter
     * @return the new webhook parameter
     */
    public static WebhookParameter createWebhookParameter(long webhookParameterId)
    {
        return getService().createWebhookParameter(webhookParameterId);
    }


    /**
     * Deletes all parameters associated with a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     */
    public static void deleteParametersByWebhookConfigId(long webhookConfigId)
    {
        getService().deleteParametersByWebhookConfigId(webhookConfigId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static WebhookParameter deleteWebhookParameter(long webhookParameterId) throws PortalException
    {
        return getService().deleteWebhookParameter(webhookParameterId);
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
    public static WebhookParameter deleteWebhookParameter(WebhookParameter webhookParameter)
    {
        return getService().deleteWebhookParameter(webhookParameter);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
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
    public static WebhookParameter fetchParameterByName(long companyId, long webhookConfigId, String name)
    {
        return getService().fetchParameterByName(companyId, webhookConfigId, name);
    }


    public static WebhookParameter fetchWebhookParameter(long webhookParameterId)
    {
        return getService().fetchWebhookParameter(webhookParameterId);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * Returns all parameters of a specific type for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @param type the parameter type (header, query, body)
     * @return the matching webhook parameters
     */
    public static List<WebhookParameter> getParametersByType(long webhookConfigId, String type)
    {
        return getService().getParametersByType(webhookConfigId, type);
    }


    /**
     * Returns all parameters for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @return the matching webhook parameters
     */
    public static List<WebhookParameter> getParametersByWebhookConfigId(long webhookConfigId)
    {
        return getService().getParametersByWebhookConfigId(webhookConfigId);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the webhook parameter with the primary key.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws PortalException if a webhook parameter with the primary key could not be
     *             found
     */
    public static WebhookParameter getWebhookParameter(long webhookParameterId) throws PortalException
    {
        return getService().getWebhookParameter(webhookParameterId);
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
    public static List<WebhookParameter> getWebhookParameters(int start, int end)
    {
        return getService().getWebhookParameters(start, end);
    }


    /**
     * Returns the number of webhook parameters.
     *
     * @return the number of webhook parameters
     */
    public static int getWebhookParametersCount()
    {
        return getService().getWebhookParametersCount();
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
    public static WebhookParameter updateWebhookParameter(long webhookParameterId, String name, String value, String type,
            com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, PortalException
    {
        return getService().updateWebhookParameter(webhookParameterId, name, value, type, serviceContext);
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
    public static WebhookParameter updateWebhookParameter(WebhookParameter webhookParameter)
    {
        return getService().updateWebhookParameter(webhookParameter);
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
    public static List<WebhookParameter> updateWebhookParameters(long companyId, long webhookConfigId, long[] parameterIds, String[] names,
            String[] values, String[] types, com.liferay.portal.kernel.service.ServiceContext serviceContext)
            throws com.alepo.se.administrator.custom.exception.AlepoCustomException, PortalException
    {
        return getService().updateWebhookParameters(companyId, webhookConfigId, parameterIds, names, values, types, serviceContext);
    }


    public static WebhookParameterLocalService getService()
    {
        return _service;
    }

    private static volatile WebhookParameterLocalService _service;
}