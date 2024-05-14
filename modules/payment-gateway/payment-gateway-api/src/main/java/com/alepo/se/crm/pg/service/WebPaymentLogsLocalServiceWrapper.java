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
 * Provides a wrapper for {@link WebPaymentLogsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see WebPaymentLogsLocalService
 * @generated
 */
public class WebPaymentLogsLocalServiceWrapper implements ServiceWrapper<WebPaymentLogsLocalService>, WebPaymentLogsLocalService
{

    public WebPaymentLogsLocalServiceWrapper(WebPaymentLogsLocalService webPaymentLogsLocalService)
    {
        _webPaymentLogsLocalService = webPaymentLogsLocalService;
    }


    /**
     * Adds the web payment logs to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentLogs the web payment logs
     * @return the web payment logs that was added
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs addWebPaymentLogs(com.alepo.se.crm.pg.model.WebPaymentLogs webPaymentLogs)
    {
        return _webPaymentLogsLocalService.addWebPaymentLogs(webPaymentLogs);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentLogsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new web payment logs with the primary key. Does not add the web payment
     * logs to the database.
     *
     * @param paymentLogIndex the primary key for the new web payment logs
     * @return the new web payment logs
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs createWebPaymentLogs(long paymentLogIndex)
    {
        return _webPaymentLogsLocalService.createWebPaymentLogs(paymentLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentLogsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the web payment logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs that was removed
     * @throws PortalException if a web payment logs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs deleteWebPaymentLogs(long paymentLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentLogsLocalService.deleteWebPaymentLogs(paymentLogIndex);
    }


    /**
     * Deletes the web payment logs from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentLogs the web payment logs
     * @return the web payment logs that was removed
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs deleteWebPaymentLogs(com.alepo.se.crm.pg.model.WebPaymentLogs webPaymentLogs)
    {
        return _webPaymentLogsLocalService.deleteWebPaymentLogs(webPaymentLogs);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _webPaymentLogsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _webPaymentLogsLocalService.dynamicQuery();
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
        return _webPaymentLogsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentLogsModelImpl</code>.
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
        return _webPaymentLogsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentLogsModelImpl</code>.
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
        return _webPaymentLogsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _webPaymentLogsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _webPaymentLogsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs fetchWebPaymentLogs(long paymentLogIndex)
    {
        return _webPaymentLogsLocalService.fetchWebPaymentLogs(paymentLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _webPaymentLogsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _webPaymentLogsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _webPaymentLogsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentLogsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the web payment logs with the primary key.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs
     * @throws PortalException if a web payment logs with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs getWebPaymentLogs(long paymentLogIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _webPaymentLogsLocalService.getWebPaymentLogs(paymentLogIndex);
    }


    /**
     * Returns a range of all the web payment logses.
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
     * <code>com.alepo.se.crm.pg.model.impl.WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @return the range of web payment logses
     */
    @Override
    public java.util.List<com.alepo.se.crm.pg.model.WebPaymentLogs> getWebPaymentLogses(int start, int end)
    {
        return _webPaymentLogsLocalService.getWebPaymentLogses(start, end);
    }


    /**
     * Returns the number of web payment logses.
     *
     * @return the number of web payment logses
     */
    @Override
    public int getWebPaymentLogsesCount()
    {
        return _webPaymentLogsLocalService.getWebPaymentLogsesCount();
    }


    /**
     * Updates the web payment logs in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect WebPaymentLogsLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param webPaymentLogs the web payment logs
     * @return the web payment logs that was updated
     */
    @Override
    public com.alepo.se.crm.pg.model.WebPaymentLogs updateWebPaymentLogs(com.alepo.se.crm.pg.model.WebPaymentLogs webPaymentLogs)
    {
        return _webPaymentLogsLocalService.updateWebPaymentLogs(webPaymentLogs);
    }


    @Override
    public WebPaymentLogsLocalService getWrappedService()
    {
        return _webPaymentLogsLocalService;
    }


    @Override
    public void setWrappedService(WebPaymentLogsLocalService webPaymentLogsLocalService)
    {
        _webPaymentLogsLocalService = webPaymentLogsLocalService;
    }

    private WebPaymentLogsLocalService _webPaymentLogsLocalService;
}