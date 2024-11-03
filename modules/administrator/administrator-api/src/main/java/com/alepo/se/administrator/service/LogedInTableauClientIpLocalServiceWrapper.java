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
package com.alepo.se.administrator.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link LogedInTableauClientIpLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see LogedInTableauClientIpLocalService
 * @generated
 */
public class LogedInTableauClientIpLocalServiceWrapper
        implements
            LogedInTableauClientIpLocalService,
            ServiceWrapper<LogedInTableauClientIpLocalService>
{

    public LogedInTableauClientIpLocalServiceWrapper(LogedInTableauClientIpLocalService logedInTableauClientIpLocalService)
    {
        _logedInTableauClientIpLocalService = logedInTableauClientIpLocalService;
    }


    /**
     * Adds the loged in tableau client ip to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogedInTableauClientIpLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logedInTableauClientIp the loged in tableau client ip
     * @return the loged in tableau client ip that was added
     */
    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp addLogedInTableauClientIp(
            com.alepo.se.administrator.model.LogedInTableauClientIp logedInTableauClientIp)
    {
        return _logedInTableauClientIpLocalService.addLogedInTableauClientIp(logedInTableauClientIp);
    }


    /**
     * Creates a new loged in tableau client ip with the primary key. Does not add the
     * loged in tableau client ip to the database.
     *
     * @param clientIp the primary key for the new loged in tableau client ip
     * @return the new loged in tableau client ip
     */
    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp createLogedInTableauClientIp(String clientIp)
    {
        return _logedInTableauClientIpLocalService.createLogedInTableauClientIp(clientIp);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logedInTableauClientIpLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the loged in tableau client ip from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogedInTableauClientIpLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logedInTableauClientIp the loged in tableau client ip
     * @return the loged in tableau client ip that was removed
     */
    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp deleteLogedInTableauClientIp(
            com.alepo.se.administrator.model.LogedInTableauClientIp logedInTableauClientIp)
    {
        return _logedInTableauClientIpLocalService.deleteLogedInTableauClientIp(logedInTableauClientIp);
    }


    /**
     * Deletes the loged in tableau client ip with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogedInTableauClientIpLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip that was removed
     * @throws PortalException if a loged in tableau client ip with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp deleteLogedInTableauClientIp(String clientIp)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logedInTableauClientIpLocalService.deleteLogedInTableauClientIp(clientIp);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logedInTableauClientIpLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _logedInTableauClientIpLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _logedInTableauClientIpLocalService.dynamicQuery();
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
        return _logedInTableauClientIpLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.administrator.model.impl.LogedInTableauClientIpModelImpl</code>.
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
        return _logedInTableauClientIpLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.administrator.model.impl.LogedInTableauClientIpModelImpl</code>.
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
        return _logedInTableauClientIpLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _logedInTableauClientIpLocalService.dynamicQueryCount(dynamicQuery);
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
        return _logedInTableauClientIpLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp fetchLogedInTableauClientIp(String clientIp)
    {
        return _logedInTableauClientIpLocalService.fetchLogedInTableauClientIp(clientIp);
    }


    /**
     * Returns the loged in tableau client ip with the primary key.
     *
     * @param clientIp the primary key of the loged in tableau client ip
     * @return the loged in tableau client ip
     * @throws PortalException if a loged in tableau client ip with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp getLogedInTableauClientIp(String clientIp)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logedInTableauClientIpLocalService.getLogedInTableauClientIp(clientIp);
    }


    /**
     * Returns a range of all the loged in tableau client ips.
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
     * <code>com.alepo.se.administrator.model.impl.LogedInTableauClientIpModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of loged in tableau client ips
     * @param end the upper bound of the range of loged in tableau client ips (not
     *            inclusive)
     * @return the range of loged in tableau client ips
     */
    @Override
    public java.util.List<com.alepo.se.administrator.model.LogedInTableauClientIp> getLogedInTableauClientIps(int start, int end)
    {
        return _logedInTableauClientIpLocalService.getLogedInTableauClientIps(start, end);
    }


    /**
     * Returns the number of loged in tableau client ips.
     *
     * @return the number of loged in tableau client ips
     */
    @Override
    public int getLogedInTableauClientIpsCount()
    {
        return _logedInTableauClientIpLocalService.getLogedInTableauClientIpsCount();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _logedInTableauClientIpLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _logedInTableauClientIpLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the loged in tableau client ip in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect LogedInTableauClientIpLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param logedInTableauClientIp the loged in tableau client ip
     * @return the loged in tableau client ip that was updated
     */
    @Override
    public com.alepo.se.administrator.model.LogedInTableauClientIp updateLogedInTableauClientIp(
            com.alepo.se.administrator.model.LogedInTableauClientIp logedInTableauClientIp)
    {
        return _logedInTableauClientIpLocalService.updateLogedInTableauClientIp(logedInTableauClientIp);
    }


    @Override
    public LogedInTableauClientIpLocalService getWrappedService()
    {
        return _logedInTableauClientIpLocalService;
    }


    @Override
    public void setWrappedService(LogedInTableauClientIpLocalService logedInTableauClientIpLocalService)
    {
        _logedInTableauClientIpLocalService = logedInTableauClientIpLocalService;
    }

    private LogedInTableauClientIpLocalService _logedInTableauClientIpLocalService;
}