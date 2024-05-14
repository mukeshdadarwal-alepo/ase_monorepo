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
package com.alepo.se.crm.pg.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link WebPaymentRetryResponseLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRetryResponseLocalService
 * @generated
 */
public class WebPaymentRetryResponseLocalServiceWrapper
        implements
            ServiceWrapper<WebPaymentRetryResponseLocalService>,
            WebPaymentRetryResponseLocalService
{

    public WebPaymentRetryResponseLocalServiceWrapper(WebPaymentRetryResponseLocalService webPaymentRetryResponseLocalService)
    {
        _webPaymentRetryResponseLocalService = webPaymentRetryResponseLocalService;
    }


    /**
     * Adds the web payment retry response to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRetryResponseLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentRetryResponse the web payment retry response
     * @return the web payment retry response that was added
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse addWebPaymentRetryResponse(
            com.alepo.se.crm.pg.model.WebPaymentRetryResponse webPaymentRetryResponse)
    {
        return _webPaymentRetryResponseLocalService.addWebPaymentRetryResponse(webPaymentRetryResponse);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRetryResponseLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new web payment retry response with the primary key. Does not add the web
     * payment retry response to the database.
     *
     * @param responseLogIndex the primary key for the new web payment retry response
     * @return the new web payment retry response
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse createWebPaymentRetryResponse(long responseLogIndex)
    {
        return _webPaymentRetryResponseLocalService.createWebPaymentRetryResponse(responseLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRetryResponseLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRetryResponseLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws PortalException if a web payment retry response with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse deleteWebPaymentRetryResponse(long responseLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRetryResponseLocalService.deleteWebPaymentRetryResponse(responseLogIndex);
    }


    /**
     * Deletes the web payment retry response from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRetryResponseLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentRetryResponse the web payment retry response
     * @return the web payment retry response that was removed
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse deleteWebPaymentRetryResponse(
            com.alepo.se.crm.pg.model.WebPaymentRetryResponse webPaymentRetryResponse)
    {
        return _webPaymentRetryResponseLocalService.deleteWebPaymentRetryResponse(webPaymentRetryResponse);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webPaymentRetryResponseLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webPaymentRetryResponseLocalService.dynamicQuery();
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
        return _webPaymentRetryResponseLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseModelImpl</code>.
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
        return _webPaymentRetryResponseLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseModelImpl</code>.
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
        return _webPaymentRetryResponseLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _webPaymentRetryResponseLocalService.dynamicQueryCount(dynamicQuery);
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
        return _webPaymentRetryResponseLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse fetchWebPaymentRetryResponse(long responseLogIndex)
    {
        return _webPaymentRetryResponseLocalService.fetchWebPaymentRetryResponse(responseLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webPaymentRetryResponseLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webPaymentRetryResponseLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webPaymentRetryResponseLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRetryResponseLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the web payment retry response with the primary key.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws PortalException if a web payment retry response with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse getWebPaymentRetryResponse(long responseLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRetryResponseLocalService.getWebPaymentRetryResponse(responseLogIndex);
    }


    /**
     * Returns a range of all the web payment retry responses.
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @return the range of web payment retry responses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pg.model.WebPaymentRetryResponse> getWebPaymentRetryResponses(int start, int end)
    {
        return _webPaymentRetryResponseLocalService.getWebPaymentRetryResponses(start, end);
    }


    /**
     * Returns the number of web payment retry responses.
     *
     * @return the number of web payment retry responses
     */
    @Override
    public int getWebPaymentRetryResponsesCount()
    {
        return _webPaymentRetryResponseLocalService.getWebPaymentRetryResponsesCount();
    }


    /**
     * Updates the web payment retry response in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRetryResponseLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentRetryResponse the web payment retry response
     * @return the web payment retry response that was updated
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRetryResponse updateWebPaymentRetryResponse(
            com.alepo.se.crm.pg.model.WebPaymentRetryResponse webPaymentRetryResponse)
    {
        return _webPaymentRetryResponseLocalService.updateWebPaymentRetryResponse(webPaymentRetryResponse);
    }


    @Override
    public WebPaymentRetryResponseLocalService getWrappedService()
    {
        return _webPaymentRetryResponseLocalService;
    }


    @Override
    public void setWrappedService(WebPaymentRetryResponseLocalService webPaymentRetryResponseLocalService)
    {
        _webPaymentRetryResponseLocalService = webPaymentRetryResponseLocalService;
    }

    private WebPaymentRetryResponseLocalService _webPaymentRetryResponseLocalService;
}