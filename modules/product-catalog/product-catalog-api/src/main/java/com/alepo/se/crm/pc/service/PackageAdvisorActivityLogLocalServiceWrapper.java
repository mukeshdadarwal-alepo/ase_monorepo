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
 * Provides a wrapper for {@link PackageAdvisorActivityLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorActivityLogLocalService
 * @generated
 */
public class PackageAdvisorActivityLogLocalServiceWrapper
        implements
            PackageAdvisorActivityLogLocalService,
            ServiceWrapper<PackageAdvisorActivityLogLocalService>
{

    public PackageAdvisorActivityLogLocalServiceWrapper(PackageAdvisorActivityLogLocalService packageAdvisorActivityLogLocalService)
    {
        _packageAdvisorActivityLogLocalService = packageAdvisorActivityLogLocalService;
    }


    /**
     * Adds the package advisor activity log to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     * @return the package advisor activity log that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog addPackageAdvisorActivityLog(
            com.alepo.se.crm.pc.model.PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return _packageAdvisorActivityLogLocalService.addPackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    /**
     * Creates a new package advisor activity log with the primary key. Does not add the
     * package advisor activity log to the database.
     *
     * @param packageAdvisorActivityLogID the primary key for the new package advisor
     *            activity log
     * @return the new package advisor activity log
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog createPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
    {
        return _packageAdvisorActivityLogLocalService.createPackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorActivityLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the package advisor activity log with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log that was removed
     * @throws PortalException if a package advisor activity log with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog deletePackageAdvisorActivityLog(long packageAdvisorActivityLogID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorActivityLogLocalService.deletePackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    /**
     * Deletes the package advisor activity log from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     * @return the package advisor activity log that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog deletePackageAdvisorActivityLog(
            com.alepo.se.crm.pc.model.PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return _packageAdvisorActivityLogLocalService.deletePackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorActivityLogLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _packageAdvisorActivityLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _packageAdvisorActivityLogLocalService.dynamicQuery();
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
        return _packageAdvisorActivityLogLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorActivityLogModelImpl</code>.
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
        return _packageAdvisorActivityLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorActivityLogModelImpl</code>.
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
        return _packageAdvisorActivityLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _packageAdvisorActivityLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _packageAdvisorActivityLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog fetchPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
    {
        return _packageAdvisorActivityLogLocalService.fetchPackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _packageAdvisorActivityLogLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _packageAdvisorActivityLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _packageAdvisorActivityLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the package advisor activity log with the primary key.
     *
     * @param packageAdvisorActivityLogID the primary key of the package advisor activity
     *            log
     * @return the package advisor activity log
     * @throws PortalException if a package advisor activity log with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog getPackageAdvisorActivityLog(long packageAdvisorActivityLogID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorActivityLogLocalService.getPackageAdvisorActivityLog(packageAdvisorActivityLogID);
    }


    /**
     * Returns a range of all the package advisor activity logs.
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorActivityLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisor activity logs
     * @param end the upper bound of the range of package advisor activity logs (not
     *            inclusive)
     * @return the range of package advisor activity logs
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PackageAdvisorActivityLog> getPackageAdvisorActivityLogs(int start, int end)
    {
        return _packageAdvisorActivityLogLocalService.getPackageAdvisorActivityLogs(start, end);
    }


    /**
     * Returns the number of package advisor activity logs.
     *
     * @return the number of package advisor activity logs
     */
    @Override
    public int getPackageAdvisorActivityLogsCount()
    {
        return _packageAdvisorActivityLogLocalService.getPackageAdvisorActivityLogsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorActivityLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the package advisor activity log in the database or adds it if it does not
     * yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorActivityLogLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorActivityLog the package advisor activity log
     * @return the package advisor activity log that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisorActivityLog updatePackageAdvisorActivityLog(
            com.alepo.se.crm.pc.model.PackageAdvisorActivityLog packageAdvisorActivityLog)
    {
        return _packageAdvisorActivityLogLocalService.updatePackageAdvisorActivityLog(packageAdvisorActivityLog);
    }


    @Override
    public PackageAdvisorActivityLogLocalService getWrappedService()
    {
        return _packageAdvisorActivityLogLocalService;
    }


    @Override
    public void setWrappedService(PackageAdvisorActivityLogLocalService packageAdvisorActivityLogLocalService)
    {
        _packageAdvisorActivityLogLocalService = packageAdvisorActivityLogLocalService;
    }

    private PackageAdvisorActivityLogLocalService _packageAdvisorActivityLogLocalService;
}