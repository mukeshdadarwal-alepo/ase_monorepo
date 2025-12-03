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
package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link PublicHolidaysLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PublicHolidaysLocalService
 * @generated
 */
public class PublicHolidaysLocalServiceWrapper implements PublicHolidaysLocalService, ServiceWrapper<PublicHolidaysLocalService>
{

    public PublicHolidaysLocalServiceWrapper(PublicHolidaysLocalService publicHolidaysLocalService)
    {
        _publicHolidaysLocalService = publicHolidaysLocalService;
    }


    /**
     * Adds the public holidays to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PublicHolidaysLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param publicHolidays the public holidays
     * @return the public holidays that was added
     */
    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays addPublicHolidays(com.alepo.se.crm.rc.model.PublicHolidays publicHolidays)
    {
        return _publicHolidaysLocalService.addPublicHolidays(publicHolidays);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _publicHolidaysLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new public holidays with the primary key. Does not add the public
     * holidays to the database.
     *
     * @param publicHolidayIndex the primary key for the new public holidays
     * @return the new public holidays
     */
    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays createPublicHolidays(long publicHolidayIndex)
    {
        return _publicHolidaysLocalService.createPublicHolidays(publicHolidayIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _publicHolidaysLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the public holidays with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PublicHolidaysLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays that was removed
     * @throws PortalException if a public holidays with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays deletePublicHolidays(long publicHolidayIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _publicHolidaysLocalService.deletePublicHolidays(publicHolidayIndex);
    }


    /**
     * Deletes the public holidays from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PublicHolidaysLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param publicHolidays the public holidays
     * @return the public holidays that was removed
     */
    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays deletePublicHolidays(com.alepo.se.crm.rc.model.PublicHolidays publicHolidays)
    {
        return _publicHolidaysLocalService.deletePublicHolidays(publicHolidays);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _publicHolidaysLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _publicHolidaysLocalService.dynamicQuery();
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
        return _publicHolidaysLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.rc.model.impl.PublicHolidaysModelImpl</code>.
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
        return _publicHolidaysLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.rc.model.impl.PublicHolidaysModelImpl</code>.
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
        return _publicHolidaysLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _publicHolidaysLocalService.dynamicQueryCount(dynamicQuery);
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
        return _publicHolidaysLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays fetchPublicHolidays(long publicHolidayIndex)
    {
        return _publicHolidaysLocalService.fetchPublicHolidays(publicHolidayIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _publicHolidaysLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _publicHolidaysLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _publicHolidaysLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _publicHolidaysLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the public holidays with the primary key.
     *
     * @param publicHolidayIndex the primary key of the public holidays
     * @return the public holidays
     * @throws PortalException if a public holidays with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays getPublicHolidays(long publicHolidayIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _publicHolidaysLocalService.getPublicHolidays(publicHolidayIndex);
    }


    /**
     * Returns a range of all the public holidayses.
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
     * <code>com.alepo.se.crm.rc.model.impl.PublicHolidaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of public holidayses
     * @param end the upper bound of the range of public holidayses (not inclusive)
     * @return the range of public holidayses
     */
    @Override
    public java.util.List<com.alepo.se.crm.rc.model.PublicHolidays> getPublicHolidayses(int start, int end)
    {
        return _publicHolidaysLocalService.getPublicHolidayses(start, end);
    }


    /**
     * Returns the number of public holidayses.
     *
     * @return the number of public holidayses
     */
    @Override
    public int getPublicHolidaysesCount()
    {
        return _publicHolidaysLocalService.getPublicHolidaysesCount();
    }


    /**
     * Updates the public holidays in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PublicHolidaysLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param publicHolidays the public holidays
     * @return the public holidays that was updated
     */
    @Override
    public com.alepo.se.crm.rc.model.PublicHolidays updatePublicHolidays(com.alepo.se.crm.rc.model.PublicHolidays publicHolidays)
    {
        return _publicHolidaysLocalService.updatePublicHolidays(publicHolidays);
    }


    @Override
    public PublicHolidaysLocalService getWrappedService()
    {
        return _publicHolidaysLocalService;
    }


    @Override
    public void setWrappedService(PublicHolidaysLocalService publicHolidaysLocalService)
    {
        _publicHolidaysLocalService = publicHolidaysLocalService;
    }

    private PublicHolidaysLocalService _publicHolidaysLocalService;
}