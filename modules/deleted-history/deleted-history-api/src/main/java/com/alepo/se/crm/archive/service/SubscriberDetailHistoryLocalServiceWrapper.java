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
package com.alepo.se.crm.archive.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriberDetailHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailHistoryLocalService
 * @generated
 */
public class SubscriberDetailHistoryLocalServiceWrapper
        implements
            ServiceWrapper<SubscriberDetailHistoryLocalService>,
            SubscriberDetailHistoryLocalService
{

    public SubscriberDetailHistoryLocalServiceWrapper(SubscriberDetailHistoryLocalService subscriberDetailHistoryLocalService)
    {
        _subscriberDetailHistoryLocalService = subscriberDetailHistoryLocalService;
    }


    /**
     * Adds the subscriber detail history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetailHistory the subscriber detail history
     * @return the subscriber detail history that was added
     */
    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory addSubscriberDetailHistory(
            com.alepo.se.crm.archive.model.SubscriberDetailHistory subscriberDetailHistory)
    {
        return _subscriberDetailHistoryLocalService.addSubscriberDetailHistory(subscriberDetailHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber detail history with the primary key. Does not add the
     * subscriber detail history to the database.
     *
     * @param userIndex the primary key for the new subscriber detail history
     * @return the new subscriber detail history
     */
    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory createSubscriberDetailHistory(long userIndex)
    {
        return _subscriberDetailHistoryLocalService.createSubscriberDetailHistory(userIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber detail history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history that was removed
     * @throws PortalException if a subscriber detail history with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory deleteSubscriberDetailHistory(long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailHistoryLocalService.deleteSubscriberDetailHistory(userIndex);
    }


    /**
     * Deletes the subscriber detail history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetailHistory the subscriber detail history
     * @return the subscriber detail history that was removed
     */
    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory deleteSubscriberDetailHistory(
            com.alepo.se.crm.archive.model.SubscriberDetailHistory subscriberDetailHistory)
    {
        return _subscriberDetailHistoryLocalService.deleteSubscriberDetailHistory(subscriberDetailHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberDetailHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberDetailHistoryLocalService.dynamicQuery();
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
        return _subscriberDetailHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryModelImpl</code>.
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
        return _subscriberDetailHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryModelImpl</code>.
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
        return _subscriberDetailHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberDetailHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberDetailHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory fetchSubscriberDetailHistory(long userIndex)
    {
        return _subscriberDetailHistoryLocalService.fetchSubscriberDetailHistory(userIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberDetailHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberDetailHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberDetailHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the subscriber detail histories.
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
     * <code>com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber detail histories
     * @param end the upper bound of the range of subscriber detail histories (not
     *            inclusive)
     * @return the range of subscriber detail histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.archive.model.SubscriberDetailHistory> getSubscriberDetailHistories(int start, int end)
    {
        return _subscriberDetailHistoryLocalService.getSubscriberDetailHistories(start, end);
    }


    /**
     * Returns the number of subscriber detail histories.
     *
     * @return the number of subscriber detail histories
     */
    @Override
    public int getSubscriberDetailHistoriesCount()
    {
        return _subscriberDetailHistoryLocalService.getSubscriberDetailHistoriesCount();
    }


    /**
     * Returns the subscriber detail history with the primary key.
     *
     * @param userIndex the primary key of the subscriber detail history
     * @return the subscriber detail history
     * @throws PortalException if a subscriber detail history with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory getSubscriberDetailHistory(long userIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberDetailHistoryLocalService.getSubscriberDetailHistory(userIndex);
    }


    /**
     * Updates the subscriber detail history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberDetailHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberDetailHistory the subscriber detail history
     * @return the subscriber detail history that was updated
     */
    @Override
    public com.alepo.se.crm.archive.model.SubscriberDetailHistory updateSubscriberDetailHistory(
            com.alepo.se.crm.archive.model.SubscriberDetailHistory subscriberDetailHistory)
    {
        return _subscriberDetailHistoryLocalService.updateSubscriberDetailHistory(subscriberDetailHistory);
    }


    @Override
    public SubscriberDetailHistoryLocalService getWrappedService()
    {
        return _subscriberDetailHistoryLocalService;
    }


    @Override
    public void setWrappedService(SubscriberDetailHistoryLocalService subscriberDetailHistoryLocalService)
    {
        _subscriberDetailHistoryLocalService = subscriberDetailHistoryLocalService;
    }

    private SubscriberDetailHistoryLocalService _subscriberDetailHistoryLocalService;
}