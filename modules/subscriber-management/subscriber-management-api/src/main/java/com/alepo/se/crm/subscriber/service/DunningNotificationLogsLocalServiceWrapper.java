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
package com.alepo.se.crm.subscriber.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link DunningNotificationLogsLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see DunningNotificationLogsLocalService
 * @generated
 */
public class DunningNotificationLogsLocalServiceWrapper
        implements
            DunningNotificationLogsLocalService,
            ServiceWrapper<DunningNotificationLogsLocalService>
{

    public DunningNotificationLogsLocalServiceWrapper(DunningNotificationLogsLocalService dunningNotificationLogsLocalService)
    {
        _dunningNotificationLogsLocalService = dunningNotificationLogsLocalService;
    }


    /**
     * Adds the dunning notification logs to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DunningNotificationLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dunningNotificationLogs the dunning notification logs
     * @return the dunning notification logs that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs addDunningNotificationLogs(
            com.alepo.se.crm.subscriber.model.DunningNotificationLogs dunningNotificationLogs)
    {
        return _dunningNotificationLogsLocalService.addDunningNotificationLogs(dunningNotificationLogs);
    }


    /**
     * Creates a new dunning notification logs with the primary key. Does not add the
     * dunning notification logs to the database.
     *
     * @param notificationLogIndex the primary key for the new dunning notification logs
     * @return the new dunning notification logs
     */
    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs createDunningNotificationLogs(long notificationLogIndex)
    {
        return _dunningNotificationLogsLocalService.createDunningNotificationLogs(notificationLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dunningNotificationLogsLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the dunning notification logs from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DunningNotificationLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dunningNotificationLogs the dunning notification logs
     * @return the dunning notification logs that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs deleteDunningNotificationLogs(
            com.alepo.se.crm.subscriber.model.DunningNotificationLogs dunningNotificationLogs)
    {
        return _dunningNotificationLogsLocalService.deleteDunningNotificationLogs(dunningNotificationLogs);
    }


    /**
     * Deletes the dunning notification logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DunningNotificationLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs that was removed
     * @throws PortalException if a dunning notification logs with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs deleteDunningNotificationLogs(long notificationLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dunningNotificationLogsLocalService.deleteDunningNotificationLogs(notificationLogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dunningNotificationLogsLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _dunningNotificationLogsLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _dunningNotificationLogsLocalService.dynamicQuery();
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
        return _dunningNotificationLogsLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.DunningNotificationLogsModelImpl</code>.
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
        return _dunningNotificationLogsLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.DunningNotificationLogsModelImpl</code>.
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
        return _dunningNotificationLogsLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _dunningNotificationLogsLocalService.dynamicQueryCount(dynamicQuery);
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
        return _dunningNotificationLogsLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs fetchDunningNotificationLogs(long notificationLogIndex)
    {
        return _dunningNotificationLogsLocalService.fetchDunningNotificationLogs(notificationLogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _dunningNotificationLogsLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the dunning notification logs with the primary key.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs
     * @throws PortalException if a dunning notification logs with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs getDunningNotificationLogs(long notificationLogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dunningNotificationLogsLocalService.getDunningNotificationLogs(notificationLogIndex);
    }


    /**
     * Returns a range of all the dunning notification logses.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of dunning notification logses
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.DunningNotificationLogs> getDunningNotificationLogses(int start, int end)
    {
        return _dunningNotificationLogsLocalService.getDunningNotificationLogses(start, end);
    }


    /**
     * Returns the number of dunning notification logses.
     *
     * @return the number of dunning notification logses
     */
    @Override
    public int getDunningNotificationLogsesCount()
    {
        return _dunningNotificationLogsLocalService.getDunningNotificationLogsesCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _dunningNotificationLogsLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _dunningNotificationLogsLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _dunningNotificationLogsLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the dunning notification logs in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect DunningNotificationLogsLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param dunningNotificationLogs the dunning notification logs
     * @return the dunning notification logs that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.DunningNotificationLogs updateDunningNotificationLogs(
            com.alepo.se.crm.subscriber.model.DunningNotificationLogs dunningNotificationLogs)
    {
        return _dunningNotificationLogsLocalService.updateDunningNotificationLogs(dunningNotificationLogs);
    }


    @Override
    public DunningNotificationLogsLocalService getWrappedService()
    {
        return _dunningNotificationLogsLocalService;
    }


    @Override
    public void setWrappedService(DunningNotificationLogsLocalService dunningNotificationLogsLocalService)
    {
        _dunningNotificationLogsLocalService = dunningNotificationLogsLocalService;
    }

    private DunningNotificationLogsLocalService _dunningNotificationLogsLocalService;
}