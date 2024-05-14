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
 * Provides a wrapper for {@link WebPaymentResponseParamsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentResponseParamsLocalService
 * @generated
 */
public class WebPaymentResponseParamsLocalServiceWrapper
        implements
            ServiceWrapper<WebPaymentResponseParamsLocalService>,
            WebPaymentResponseParamsLocalService
{

    public WebPaymentResponseParamsLocalServiceWrapper(WebPaymentResponseParamsLocalService webPaymentResponseParamsLocalService)
    {
        _webPaymentResponseParamsLocalService = webPaymentResponseParamsLocalService;
    }


    /**
     * Adds the web payment response params to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentResponseParams the web payment response params
     * @return the web payment response params that was added
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams addWebPaymentResponseParams(
            com.alepo.se.crm.pg.model.WebPaymentResponseParams webPaymentResponseParams)
    {
        return _webPaymentResponseParamsLocalService.addWebPaymentResponseParams(webPaymentResponseParams);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentResponseParamsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new web payment response params with the primary key. Does not add the
     * web payment response params to the database.
     *
     * @param parameterIndex the primary key for the new web payment response params
     * @return the new web payment response params
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams createWebPaymentResponseParams(long parameterIndex)
    {
        return _webPaymentResponseParamsLocalService.createWebPaymentResponseParams(parameterIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentResponseParamsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the web payment response params with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params that was removed
     * @throws PortalException if a web payment response params with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams deleteWebPaymentResponseParams(long parameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentResponseParamsLocalService.deleteWebPaymentResponseParams(parameterIndex);
    }


    /**
     * Deletes the web payment response params from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentResponseParams the web payment response params
     * @return the web payment response params that was removed
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams deleteWebPaymentResponseParams(
            com.alepo.se.crm.pg.model.WebPaymentResponseParams webPaymentResponseParams)
    {
        return _webPaymentResponseParamsLocalService.deleteWebPaymentResponseParams(webPaymentResponseParams);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webPaymentResponseParamsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webPaymentResponseParamsLocalService.dynamicQuery();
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
        return _webPaymentResponseParamsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl</code>.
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
        return _webPaymentResponseParamsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl</code>.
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
        return _webPaymentResponseParamsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _webPaymentResponseParamsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _webPaymentResponseParamsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams fetchWebPaymentResponseParams(long parameterIndex)
    {
        return _webPaymentResponseParamsLocalService.fetchWebPaymentResponseParams(parameterIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.pg.model.WebPaymentResponseParams> findByPaymentLogIndex(long paymentLogIndex)
    {
        return _webPaymentResponseParamsLocalService.findByPaymentLogIndex(paymentLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webPaymentResponseParamsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webPaymentResponseParamsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webPaymentResponseParamsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentResponseParamsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the web payment response params with the primary key.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params
     * @throws PortalException if a web payment response params with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams getWebPaymentResponseParams(long parameterIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentResponseParamsLocalService.getWebPaymentResponseParams(parameterIndex);
    }


    /**
     * Returns a range of all the web payment response paramses.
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of web payment response paramses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pg.model.WebPaymentResponseParams> getWebPaymentResponseParamses(int start, int end)
    {
        return _webPaymentResponseParamsLocalService.getWebPaymentResponseParamses(start, end);
    }


    /**
     * Returns the number of web payment response paramses.
     *
     * @return the number of web payment response paramses
     */
    @Override
    public int getWebPaymentResponseParamsesCount()
    {
        return _webPaymentResponseParamsLocalService.getWebPaymentResponseParamsesCount();
    }


    /**
     * Updates the web payment response params in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentResponseParamsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentResponseParams the web payment response params
     * @return the web payment response params that was updated
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentResponseParams updateWebPaymentResponseParams(
            com.alepo.se.crm.pg.model.WebPaymentResponseParams webPaymentResponseParams)
    {
        return _webPaymentResponseParamsLocalService.updateWebPaymentResponseParams(webPaymentResponseParams);
    }


    @Override
    public WebPaymentResponseParamsLocalService getWrappedService()
    {
        return _webPaymentResponseParamsLocalService;
    }


    @Override
    public void setWrappedService(WebPaymentResponseParamsLocalService webPaymentResponseParamsLocalService)
    {
        _webPaymentResponseParamsLocalService = webPaymentResponseParamsLocalService;
    }

    private WebPaymentResponseParamsLocalService _webPaymentResponseParamsLocalService;
}