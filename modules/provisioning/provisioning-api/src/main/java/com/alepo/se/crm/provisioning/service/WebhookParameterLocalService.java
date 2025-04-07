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

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.model.WebhookParameter;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for WebhookParameter. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see WebhookParameterLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface WebhookParameterLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.provisioning.service.impl.WebhookParameterLocalServiceImpl</
     * code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the webhook parameter local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * WebhookParameterLocalServiceUtil} if injection and service tracking are not
     * available.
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
    public WebhookParameter addWebhookParameter(long companyId, long webhookConfigId, String name, String value, String type,
            ServiceContext serviceContext) throws AlepoCustomException, PortalException;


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
    @Indexable(type = IndexableType.REINDEX)
    public WebhookParameter addWebhookParameter(WebhookParameter webhookParameter);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new webhook parameter with the primary key. Does not add the webhook
     * parameter to the database.
     *
     * @param webhookParameterId the primary key for the new webhook parameter
     * @return the new webhook parameter
     */
    @Transactional(enabled = false)
    public WebhookParameter createWebhookParameter(long webhookParameterId);


    /**
     * Deletes all parameters associated with a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     */
    public void deleteParametersByWebhookConfigId(long webhookConfigId);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public WebhookParameter deleteWebhookParameter(long webhookParameterId) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public WebhookParameter deleteWebhookParameter(WebhookParameter webhookParameter);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    /**
     * Returns the webhook parameter with the specified name for a webhook configuration,
     * or null if it could not be found.
     *
     * @param companyId the company ID
     * @param webhookConfigId the webhook configuration ID
     * @param name the parameter name
     * @return the matching webhook parameter, or null if none could be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public WebhookParameter fetchParameterByName(long companyId, long webhookConfigId, String name);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public WebhookParameter fetchWebhookParameter(long webhookParameterId);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * Returns all parameters of a specific type for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @param type the parameter type (header, query, body)
     * @return the matching webhook parameters
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<WebhookParameter> getParametersByType(long webhookConfigId, String type);


    /**
     * Returns all parameters for a webhook configuration.
     *
     * @param webhookConfigId the webhook configuration ID
     * @return the matching webhook parameters
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<WebhookParameter> getParametersByWebhookConfigId(long webhookConfigId);


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Returns the webhook parameter with the primary key.
     *
     * @param webhookParameterId the primary key of the webhook parameter
     * @return the webhook parameter
     * @throws PortalException if a webhook parameter with the primary key could not be
     *             found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public WebhookParameter getWebhookParameter(long webhookParameterId) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<WebhookParameter> getWebhookParameters(int start, int end);


    /**
     * Returns the number of webhook parameters.
     *
     * @return the number of webhook parameters
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getWebhookParametersCount();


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
    public WebhookParameter updateWebhookParameter(long webhookParameterId, String name, String value, String type, ServiceContext serviceContext)
            throws AlepoCustomException, PortalException;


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
    @Indexable(type = IndexableType.REINDEX)
    public WebhookParameter updateWebhookParameter(WebhookParameter webhookParameter);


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
    public List<WebhookParameter> updateWebhookParameters(long companyId, long webhookConfigId, long[] parameterIds, String[] names, String[] values,
            String[] types, ServiceContext serviceContext) throws AlepoCustomException, PortalException;
}