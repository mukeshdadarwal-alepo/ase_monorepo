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
 * Provides a wrapper for {@link ReportRoleMappingLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ReportRoleMappingLocalService
 * @generated
 */
public class ReportRoleMappingLocalServiceWrapper implements ReportRoleMappingLocalService, ServiceWrapper<ReportRoleMappingLocalService>
{

    public ReportRoleMappingLocalServiceWrapper(ReportRoleMappingLocalService reportRoleMappingLocalService)
    {
        _reportRoleMappingLocalService = reportRoleMappingLocalService;
    }


    /**
     * Adds the report role mapping to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportRoleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reportRoleMapping the report role mapping
     * @return the report role mapping that was added
     */
    @Override
    public com.alepo.report.birt.model.ReportRoleMapping addReportRoleMapping(com.alepo.report.birt.model.ReportRoleMapping reportRoleMapping)
    {
        return _reportRoleMappingLocalService.addReportRoleMapping(reportRoleMapping);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportRoleMappingLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new report role mapping with the primary key. Does not add the report
     * role mapping to the database.
     *
     * @param mappingIndex the primary key for the new report role mapping
     * @return the new report role mapping
     */
    @Override
    public com.alepo.report.birt.model.ReportRoleMapping createReportRoleMapping(long mappingIndex)
    {
        return _reportRoleMappingLocalService.createReportRoleMapping(mappingIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportRoleMappingLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the report role mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportRoleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping that was removed
     * @throws PortalException if a report role mapping with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.report.birt.model.ReportRoleMapping deleteReportRoleMapping(long mappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportRoleMappingLocalService.deleteReportRoleMapping(mappingIndex);
    }


    /**
     * Deletes the report role mapping from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportRoleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reportRoleMapping the report role mapping
     * @return the report role mapping that was removed
     */
    @Override
    public com.alepo.report.birt.model.ReportRoleMapping deleteReportRoleMapping(com.alepo.report.birt.model.ReportRoleMapping reportRoleMapping)
    {
        return _reportRoleMappingLocalService.deleteReportRoleMapping(reportRoleMapping);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _reportRoleMappingLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _reportRoleMappingLocalService.dynamicQuery();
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
        return _reportRoleMappingLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.report.birt.model.impl.ReportRoleMappingModelImpl</code>.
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
        return _reportRoleMappingLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.report.birt.model.impl.ReportRoleMappingModelImpl</code>.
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
        return _reportRoleMappingLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _reportRoleMappingLocalService.dynamicQueryCount(dynamicQuery);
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
        return _reportRoleMappingLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.report.birt.model.ReportRoleMapping fetchReportRoleMapping(long mappingIndex)
    {
        return _reportRoleMappingLocalService.fetchReportRoleMapping(mappingIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _reportRoleMappingLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _reportRoleMappingLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _reportRoleMappingLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportRoleMappingLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the report role mapping with the primary key.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping
     * @throws PortalException if a report role mapping with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.report.birt.model.ReportRoleMapping getReportRoleMapping(long mappingIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _reportRoleMappingLocalService.getReportRoleMapping(mappingIndex);
    }


    /**
     * Returns a range of all the report role mappings.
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
     * <code>com.alepo.report.birt.model.impl.ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @return the range of report role mappings
     */
    @Override
    public java.util.List<com.alepo.report.birt.model.ReportRoleMapping> getReportRoleMappings(int start, int end)
    {
        return _reportRoleMappingLocalService.getReportRoleMappings(start, end);
    }


    /**
     * Returns the number of report role mappings.
     *
     * @return the number of report role mappings
     */
    @Override
    public int getReportRoleMappingsCount()
    {
        return _reportRoleMappingLocalService.getReportRoleMappingsCount();
    }


    /**
     * Updates the report role mapping in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ReportRoleMappingLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param reportRoleMapping the report role mapping
     * @return the report role mapping that was updated
     */
    @Override
    public com.alepo.report.birt.model.ReportRoleMapping updateReportRoleMapping(com.alepo.report.birt.model.ReportRoleMapping reportRoleMapping)
    {
        return _reportRoleMappingLocalService.updateReportRoleMapping(reportRoleMapping);
    }


    @Override
    public ReportRoleMappingLocalService getWrappedService()
    {
        return _reportRoleMappingLocalService;
    }


    @Override
    public void setWrappedService(ReportRoleMappingLocalService reportRoleMappingLocalService)
    {
        _reportRoleMappingLocalService = reportRoleMappingLocalService;
    }

    private ReportRoleMappingLocalService _reportRoleMappingLocalService;
}