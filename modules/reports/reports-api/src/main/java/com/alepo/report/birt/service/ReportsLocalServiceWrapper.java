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
package com.alepo.report.birt.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ReportsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ReportsLocalService
 * @generated
 */
public class ReportsLocalServiceWrapper implements ReportsLocalService, ServiceWrapper<ReportsLocalService>
{

    public ReportsLocalServiceWrapper(ReportsLocalService reportsLocalService)
    {
        _reportsLocalService = reportsLocalService;
    }


    /**
     * Adds the reports to the database. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reports the reports
     * @return the reports that was added
     */
    @Override
    public com.alepo.report.birt.model.Reports addReports(com.alepo.report.birt.model.Reports reports)
    {
        return _reportsLocalService.addReports(reports);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new reports with the primary key. Does not add the reports to the
     * database.
     *
     * @param reportIndex the primary key for the new reports
     * @return the new reports
     */
    @Override
    public com.alepo.report.birt.model.Reports createReports(long reportIndex)
    {
        return _reportsLocalService.createReports(reportIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportsLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the reports with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reportIndex the primary key of the reports
     * @return the reports that was removed
     * @throws PortalException if a reports with the primary key could not be found
     */
    @Override
    public com.alepo.report.birt.model.Reports deleteReports(long reportIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportsLocalService.deleteReports(reportIndex);
    }


    /**
     * Deletes the reports from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reports the reports
     * @return the reports that was removed
     */
    @Override
    public com.alepo.report.birt.model.Reports deleteReports(com.alepo.report.birt.model.Reports reports)
    {
        return _reportsLocalService.deleteReports(reports);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _reportsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _reportsLocalService.dynamicQuery();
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
        return _reportsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.report.birt.model.impl.ReportsModelImpl</code>.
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
        return _reportsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.report.birt.model.impl.ReportsModelImpl</code>.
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
        return _reportsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _reportsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _reportsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.report.birt.model.Reports fetchReports(long reportIndex)
    {
        return _reportsLocalService.fetchReports(reportIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _reportsLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _reportsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _reportsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the reports with the primary key.
     *
     * @param reportIndex the primary key of the reports
     * @return the reports
     * @throws PortalException if a reports with the primary key could not be found
     */
    @Override
    public com.alepo.report.birt.model.Reports getReports(long reportIndex) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportsLocalService.getReports(reportIndex);
    }


    /**
     * Returns a range of all the reportses.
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
     * <code>com.alepo.report.birt.model.impl.ReportsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reportses
     * @param end the upper bound of the range of reportses (not inclusive)
     * @return the range of reportses
     */
    @Override
    public java.util.List<com.alepo.report.birt.model.Reports> getReportses(int start, int end)
    {
        return _reportsLocalService.getReportses(start, end);
    }


    /**
     * Returns the number of reportses.
     *
     * @return the number of reportses
     */
    @Override
    public int getReportsesCount()
    {
        return _reportsLocalService.getReportsesCount();
    }


    /**
     * Updates the reports in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportsLocalServiceImpl for overloaded versions
     * of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reports the reports
     * @return the reports that was updated
     */
    @Override
    public com.alepo.report.birt.model.Reports updateReports(com.alepo.report.birt.model.Reports reports)
    {
        return _reportsLocalService.updateReports(reports);
    }


    @Override
    public ReportsLocalService getWrappedService()
    {
        return _reportsLocalService;
    }


    @Override
    public void setWrappedService(ReportsLocalService reportsLocalService)
    {
        _reportsLocalService = reportsLocalService;
    }

    private ReportsLocalService _reportsLocalService;
}