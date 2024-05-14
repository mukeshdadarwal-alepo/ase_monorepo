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
 * Provides a wrapper for {@link PackageAdvisorLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PackageAdvisorLocalService
 * @generated
 */
public class PackageAdvisorLocalServiceWrapper implements PackageAdvisorLocalService, ServiceWrapper<PackageAdvisorLocalService>
{

    public PackageAdvisorLocalServiceWrapper(PackageAdvisorLocalService packageAdvisorLocalService)
    {
        _packageAdvisorLocalService = packageAdvisorLocalService;
    }


    /**
     * Adds the package advisor to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisor the package advisor
     * @return the package advisor that was added
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor addPackageAdvisor(com.alepo.se.crm.pc.model.PackageAdvisor packageAdvisor)
    {
        return _packageAdvisorLocalService.addPackageAdvisor(packageAdvisor);
    }


    /**
     * Creates a new package advisor with the primary key. Does not add the package
     * advisor to the database.
     *
     * @param packageAdvisorID the primary key for the new package advisor
     * @return the new package advisor
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor createPackageAdvisor(long packageAdvisorID)
    {
        return _packageAdvisorLocalService.createPackageAdvisor(packageAdvisorID);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the package advisor with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor that was removed
     * @throws PortalException if a package advisor with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor deletePackageAdvisor(long packageAdvisorID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLocalService.deletePackageAdvisor(packageAdvisorID);
    }


    /**
     * Deletes the package advisor from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisor the package advisor
     * @return the package advisor that was removed
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor deletePackageAdvisor(com.alepo.se.crm.pc.model.PackageAdvisor packageAdvisor)
    {
        return _packageAdvisorLocalService.deletePackageAdvisor(packageAdvisor);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _packageAdvisorLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _packageAdvisorLocalService.dynamicQuery();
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
        return _packageAdvisorLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorModelImpl</code>.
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
        return _packageAdvisorLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorModelImpl</code>.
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
        return _packageAdvisorLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _packageAdvisorLocalService.dynamicQueryCount(dynamicQuery);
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
        return _packageAdvisorLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor fetchPackageAdvisor(long packageAdvisorID)
    {
        return _packageAdvisorLocalService.fetchPackageAdvisor(packageAdvisorID);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _packageAdvisorLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _packageAdvisorLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _packageAdvisorLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the package advisor with the primary key.
     *
     * @param packageAdvisorID the primary key of the package advisor
     * @return the package advisor
     * @throws PortalException if a package advisor with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor getPackageAdvisor(long packageAdvisorID)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLocalService.getPackageAdvisor(packageAdvisorID);
    }


    /**
     * Returns a range of all the package advisors.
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
     * <code>com.alepo.se.crm.pc.model.impl.PackageAdvisorModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of package advisors
     * @param end the upper bound of the range of package advisors (not inclusive)
     * @return the range of package advisors
     */
    @Override
    public java.util.List<com.alepo.se.crm.pc.model.PackageAdvisor> getPackageAdvisors(int start, int end)
    {
        return _packageAdvisorLocalService.getPackageAdvisors(start, end);
    }


    /**
     * Returns the number of package advisors.
     *
     * @return the number of package advisors
     */
    @Override
    public int getPackageAdvisorsCount()
    {
        return _packageAdvisorLocalService.getPackageAdvisorsCount();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _packageAdvisorLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the package advisor in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PackageAdvisorLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param packageAdvisor the package advisor
     * @return the package advisor that was updated
     */
    @Override
    public com.alepo.se.crm.pc.model.PackageAdvisor updatePackageAdvisor(com.alepo.se.crm.pc.model.PackageAdvisor packageAdvisor)
    {
        return _packageAdvisorLocalService.updatePackageAdvisor(packageAdvisor);
    }


    @Override
    public PackageAdvisorLocalService getWrappedService()
    {
        return _packageAdvisorLocalService;
    }


    @Override
    public void setWrappedService(PackageAdvisorLocalService packageAdvisorLocalService)
    {
        _packageAdvisorLocalService = packageAdvisorLocalService;
    }

    private PackageAdvisorLocalService _packageAdvisorLocalService;
}