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
package com.alepo.se.extension.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AnnouncementLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AnnouncementLocalService
 * @generated
 */
public class AnnouncementLocalServiceWrapper implements AnnouncementLocalService, ServiceWrapper<AnnouncementLocalService>
{

    public AnnouncementLocalServiceWrapper(AnnouncementLocalService announcementLocalService)
    {
        _announcementLocalService = announcementLocalService;
    }


    /**
     * Adds the announcement to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AnnouncementLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param announcement the announcement
     * @return the announcement that was added
     */
    @Override
    public com.alepo.se.extension.model.Announcement addAnnouncement(com.alepo.se.extension.model.Announcement announcement)
    {
        return _announcementLocalService.addAnnouncement(announcement);
    }


    /**
     * Creates a new announcement with the primary key. Does not add the announcement to
     * the database.
     *
     * @param announcementId the primary key for the new announcement
     * @return the new announcement
     */
    @Override
    public com.alepo.se.extension.model.Announcement createAnnouncement(long announcementId)
    {
        return _announcementLocalService.createAnnouncement(announcementId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _announcementLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the announcement from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AnnouncementLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param announcement the announcement
     * @return the announcement that was removed
     */
    @Override
    public com.alepo.se.extension.model.Announcement deleteAnnouncement(com.alepo.se.extension.model.Announcement announcement)
    {
        return _announcementLocalService.deleteAnnouncement(announcement);
    }


    /**
     * Deletes the announcement with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AnnouncementLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement that was removed
     * @throws PortalException if a announcement with the primary key could not be found
     */
    @Override
    public com.alepo.se.extension.model.Announcement deleteAnnouncement(long announcementId)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _announcementLocalService.deleteAnnouncement(announcementId);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _announcementLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _announcementLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _announcementLocalService.dynamicQuery();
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
        return _announcementLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.extension.model.impl.AnnouncementModelImpl</code>.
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
        return _announcementLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.extension.model.impl.AnnouncementModelImpl</code>.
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
        return _announcementLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _announcementLocalService.dynamicQueryCount(dynamicQuery);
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
        return _announcementLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.extension.model.Announcement fetchAnnouncement(long announcementId)
    {
        return _announcementLocalService.fetchAnnouncement(announcementId);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _announcementLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the announcement with the primary key.
     *
     * @param announcementId the primary key of the announcement
     * @return the announcement
     * @throws PortalException if a announcement with the primary key could not be found
     */
    @Override
    public com.alepo.se.extension.model.Announcement getAnnouncement(long announcementId) throws com.liferay.portal.kernel.exception.PortalException
    {
        return _announcementLocalService.getAnnouncement(announcementId);
    }


    /**
     * Returns a range of all the announcements.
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
     * <code>com.alepo.se.extension.model.impl.AnnouncementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of announcements
     * @param end the upper bound of the range of announcements (not inclusive)
     * @return the range of announcements
     */
    @Override
    public java.util.List<com.alepo.se.extension.model.Announcement> getAnnouncements(int start, int end)
    {
        return _announcementLocalService.getAnnouncements(start, end);
    }


    /**
     * Returns the number of announcements.
     *
     * @return the number of announcements
     */
    @Override
    public int getAnnouncementsCount()
    {
        return _announcementLocalService.getAnnouncementsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _announcementLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _announcementLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _announcementLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the announcement in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AnnouncementLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param announcement the announcement
     * @return the announcement that was updated
     */
    @Override
    public com.alepo.se.extension.model.Announcement updateAnnouncement(com.alepo.se.extension.model.Announcement announcement)
    {
        return _announcementLocalService.updateAnnouncement(announcement);
    }


    @Override
    public AnnouncementLocalService getWrappedService()
    {
        return _announcementLocalService;
    }


    @Override
    public void setWrappedService(AnnouncementLocalService announcementLocalService)
    {
        _announcementLocalService = announcementLocalService;
    }

    private AnnouncementLocalService _announcementLocalService;
}