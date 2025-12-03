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
 * Provides a wrapper for {@link WebPaymentRequestParamsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentRequestParamsLocalService
 * @generated
 */
public class WebPaymentRequestParamsLocalServiceWrapper
        implements
            ServiceWrapper<WebPaymentRequestParamsLocalService>,
            WebPaymentRequestParamsLocalService
{

    public WebPaymentRequestParamsLocalServiceWrapper(WebPaymentRequestParamsLocalService webPaymentRequestParamsLocalService)
    {
        _webPaymentRequestParamsLocalService = webPaymentRequestParamsLocalService;
    }


    /**
     * Adds the web payment request params to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRequestParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentRequestParams the web payment request params
     * @return the web payment request params that was added
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams addWebPaymentRequestParams(
            com.alepo.se.crm.pg.model.WebPaymentRequestParams webPaymentRequestParams)
    {
        return _webPaymentRequestParamsLocalService.addWebPaymentRequestParams(webPaymentRequestParams);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRequestParamsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new web payment request params with the primary key. Does not add the web
     * payment request params to the database.
     *
     * @param parameterIndex the primary key for the new web payment request params
     * @return the new web payment request params
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams createWebPaymentRequestParams(long parameterIndex)
    {
        return _webPaymentRequestParamsLocalService.createWebPaymentRequestParams(parameterIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRequestParamsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the web payment request params with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRequestParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params that was removed
     * @throws PortalException if a web payment request params with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams deleteWebPaymentRequestParams(long parameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRequestParamsLocalService.deleteWebPaymentRequestParams(parameterIndex);
    }


    /**
     * Deletes the web payment request params from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRequestParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentRequestParams the web payment request params
     * @return the web payment request params that was removed
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams deleteWebPaymentRequestParams(
            com.alepo.se.crm.pg.model.WebPaymentRequestParams webPaymentRequestParams)
    {
        return _webPaymentRequestParamsLocalService.deleteWebPaymentRequestParams(webPaymentRequestParams);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webPaymentRequestParamsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webPaymentRequestParamsLocalService.dynamicQuery();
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
        return _webPaymentRequestParamsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentRequestParamsModelImpl</code>.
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
        return _webPaymentRequestParamsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentRequestParamsModelImpl</code>.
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
        return _webPaymentRequestParamsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _webPaymentRequestParamsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _webPaymentRequestParamsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams fetchWebPaymentRequestParams(long parameterIndex)
    {
        return _webPaymentRequestParamsLocalService.fetchWebPaymentRequestParams(parameterIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.pg.model.WebPaymentRequestParams> findByPaymentLogIndex(long paymentLogIndex)
    {
        return _webPaymentRequestParamsLocalService.findByPaymentLogIndex(paymentLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webPaymentRequestParamsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webPaymentRequestParamsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webPaymentRequestParamsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRequestParamsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the web payment request params with the primary key.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params
     * @throws PortalException if a web payment request params with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams getWebPaymentRequestParams(long parameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentRequestParamsLocalService.getWebPaymentRequestParams(parameterIndex);
    }


    /**
     * Returns a range of all the web payment request paramses.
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of web payment request paramses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pg.model.WebPaymentRequestParams> getWebPaymentRequestParamses(int start, int end)
    {
        return _webPaymentRequestParamsLocalService.getWebPaymentRequestParamses(start, end);
    }


    /**
     * Returns the number of web payment request paramses.
     *
     * @return the number of web payment request paramses
     */
    @Override
    public int getWebPaymentRequestParamsesCount()
    {
        return _webPaymentRequestParamsLocalService.getWebPaymentRequestParamsesCount();
    }


    /**
     * Updates the web payment request params in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentRequestParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentRequestParams the web payment request params
     * @return the web payment request params that was updated
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentRequestParams updateWebPaymentRequestParams(
            com.alepo.se.crm.pg.model.WebPaymentRequestParams webPaymentRequestParams)
    {
        return _webPaymentRequestParamsLocalService.updateWebPaymentRequestParams(webPaymentRequestParams);
    }


    @Override
    public WebPaymentRequestParamsLocalService getWrappedService()
    {
        return _webPaymentRequestParamsLocalService;
    }


    @Override
    public void setWrappedService(WebPaymentRequestParamsLocalService webPaymentRequestParamsLocalService)
    {
        _webPaymentRequestParamsLocalService = webPaymentRequestParamsLocalService;
    }

    private WebPaymentRequestParamsLocalService _webPaymentRequestParamsLocalService;
}