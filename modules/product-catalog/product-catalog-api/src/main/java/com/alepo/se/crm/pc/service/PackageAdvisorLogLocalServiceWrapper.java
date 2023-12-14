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
package com.alepo.se.crm.pc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PackageAdvisorLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorLogLocalService
 * @generated
 */
public class PackageAdvisorLogLocalServiceWrapper implements PackageAdvisorLogLocalService, ServiceWrapper<PackageAdvisorLogLocalService>
{

    public PackageAdvisorLogLocalServiceWrapper(PackageAdvisorLogLocalService packageAdvisorLogLocalService)
    {
        _packageAdvisorLogLocalService = packageAdvisorLogLocalService;
    }


    /**
     * Adds the package advisor log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorLog the package advisor log
     * @return the package advisor log that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog addPackageAdvisorLog(com.alepo.se.crm.pc.model.PackageAdvisorLog packageAdvisorLog)
    {
        return _packageAdvisorLogLocalService.addPackageAdvisorLog(packageAdvisorLog);
    }


    /**
     * Creates a new package advisor log with the primary key. Does not add the package
     * advisor log to the database.
     *
     * @param packageAdvisorLogIndex the primary key for the new package advisor log
     * @return the new package advisor log
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog createPackageAdvisorLog(long packageAdvisorLogIndex)
    {
        return _packageAdvisorLogLocalService.createPackageAdvisorLog(packageAdvisorLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the package advisor log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorLogIndex the primary key of the package advisor log
     * @return the package advisor log that was removed
     * @throws PortalException if a package advisor log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog deletePackageAdvisorLog(long packageAdvisorLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLogLocalService.deletePackageAdvisorLog(packageAdvisorLogIndex);
    }


    /**
     * Deletes the package advisor log from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorLog the package advisor log
     * @return the package advisor log that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog deletePackageAdvisorLog(com.alepo.se.crm.pc.model.PackageAdvisorLog packageAdvisorLog)
    {
        return _packageAdvisorLogLocalService.deletePackageAdvisorLog(packageAdvisorLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLogLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _packageAdvisorLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _packageAdvisorLogLocalService.dynamicQuery();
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
        return _packageAdvisorLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorLogModelImpl</code>.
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
        return _packageAdvisorLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorLogModelImpl</code>.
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
        return _packageAdvisorLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _packageAdvisorLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _packageAdvisorLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog fetchPackageAdvisorLog(long packageAdvisorLogIndex)
    {
        return _packageAdvisorLogLocalService.fetchPackageAdvisorLog(packageAdvisorLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _packageAdvisorLogLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _packageAdvisorLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _packageAdvisorLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the package advisor log with the primary key.
     *
     * @param packageAdvisorLogIndex the primary key of the package advisor log
     * @return the package advisor log
     * @throws PortalException if a package advisor log with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog getPackageAdvisorLog(long packageAdvisorLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLogLocalService.getPackageAdvisorLog(packageAdvisorLogIndex);
    }


    /**
     * Returns a range of all the package advisor logs.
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor logs
     * @param end the upper bound of the range of package advisor logs (not inclusive)
     * @return the range of package advisor logs
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PackageAdvisorLog> getPackageAdvisorLogs(int start, int end)
    {
        return _packageAdvisorLogLocalService.getPackageAdvisorLogs(start, end);
    }


    /**
     * Returns the number of package advisor logs.
     *
     * @return the number of package advisor logs
     */
    @Override
    public int getPackageAdvisorLogsCount()
    {
        return _packageAdvisorLogLocalService.getPackageAdvisorLogsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the package advisor log in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorLog the package advisor log
     * @return the package advisor log that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorLog updatePackageAdvisorLog(com.alepo.se.crm.pc.model.PackageAdvisorLog packageAdvisorLog)
    {
        return _packageAdvisorLogLocalService.updatePackageAdvisorLog(packageAdvisorLog);
    }


    @Override
    public PackageAdvisorLogLocalService getWrappedService()
    {
        return _packageAdvisorLogLocalService;
    }


    @Override
    public void setWrappedService(PackageAdvisorLogLocalService packageAdvisorLogLocalService)
    {
        _packageAdvisorLogLocalService = packageAdvisorLogLocalService;
    }

    private PackageAdvisorLogLocalService _packageAdvisorLogLocalService;
}