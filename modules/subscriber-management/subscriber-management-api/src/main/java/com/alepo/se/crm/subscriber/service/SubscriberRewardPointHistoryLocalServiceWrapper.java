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
 * Provides a wrapper for {@link SubscriberRewardPointHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberRewardPointHistoryLocalService
 * @generated
 */
public class SubscriberRewardPointHistoryLocalServiceWrapper
        implements
            ServiceWrapper<SubscriberRewardPointHistoryLocalService>,
            SubscriberRewardPointHistoryLocalService
{

    public SubscriberRewardPointHistoryLocalServiceWrapper(SubscriberRewardPointHistoryLocalService subscriberRewardPointHistoryLocalService)
    {
        _subscriberRewardPointHistoryLocalService = subscriberRewardPointHistoryLocalService;
    }


    /**
     * Adds the subscriber reward point history to the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointHistoryLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param subscriberRewardPointHistory the subscriber reward point history
     * @return the subscriber reward point history that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory addSubscriberRewardPointHistory(
            com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        return _subscriberRewardPointHistoryLocalService.addSubscriberRewardPointHistory(subscriberRewardPointHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber reward point history with the primary key. Does not add
     * the subscriber reward point history to the database.
     *
     * @param rewardPointHistoryIndex the primary key for the new subscriber reward point
     *            history
     * @return the new subscriber reward point history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory createSubscriberRewardPointHistory(long rewardPointHistoryIndex)
    {
        return _subscriberRewardPointHistoryLocalService.createSubscriberRewardPointHistory(rewardPointHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointHistoryLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber reward point history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointHistoryLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history that was removed
     * @throws PortalException if a subscriber reward point history with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory deleteSubscriberRewardPointHistory(long rewardPointHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointHistoryLocalService.deleteSubscriberRewardPointHistory(rewardPointHistoryIndex);
    }


    /**
     * Deletes the subscriber reward point history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointHistoryLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param subscriberRewardPointHistory the subscriber reward point history
     * @return the subscriber reward point history that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory deleteSubscriberRewardPointHistory(
            com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        return _subscriberRewardPointHistoryLocalService.deleteSubscriberRewardPointHistory(subscriberRewardPointHistory);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberRewardPointHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberRewardPointHistoryLocalService.dynamicQuery();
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
        return _subscriberRewardPointHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointHistoryModelImpl</code>.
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
        return _subscriberRewardPointHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointHistoryModelImpl</code>.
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
        return _subscriberRewardPointHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberRewardPointHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberRewardPointHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory fetchSubscriberRewardPointHistory(long rewardPointHistoryIndex)
    {
        return _subscriberRewardPointHistoryLocalService.fetchSubscriberRewardPointHistory(rewardPointHistoryIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberRewardPointHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberRewardPointHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberRewardPointHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns a range of all the subscriber reward point histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberRewardPointHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber reward point histories
     * @param end the upper bound of the range of subscriber reward point histories (not
     *            inclusive)
     * @return the range of subscriber reward point histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory> getSubscriberRewardPointHistories(int start, int end)
    {
        return _subscriberRewardPointHistoryLocalService.getSubscriberRewardPointHistories(start, end);
    }


    /**
     * Returns the number of subscriber reward point histories.
     *
     * @return the number of subscriber reward point histories
     */
    @Override
    public int getSubscriberRewardPointHistoriesCount()
    {
        return _subscriberRewardPointHistoryLocalService.getSubscriberRewardPointHistoriesCount();
    }


    /**
     * Returns the subscriber reward point history with the primary key.
     *
     * @param rewardPointHistoryIndex the primary key of the subscriber reward point
     *            history
     * @return the subscriber reward point history
     * @throws PortalException if a subscriber reward point history with the primary key
     *             could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory getSubscriberRewardPointHistory(long rewardPointHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberRewardPointHistoryLocalService.getSubscriberRewardPointHistory(rewardPointHistoryIndex);
    }


    /**
     * Updates the subscriber reward point history in the database or adds it if it does
     * not yet exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberRewardPointHistoryLocalServiceImpl
     * for overloaded versions of the method. If provided, use these entry points to the
     * API, as the implementation logic may require the additional parameters defined
     * there.
     * </p>
     *
     * @param subscriberRewardPointHistory the subscriber reward point history
     * @return the subscriber reward point history that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory updateSubscriberRewardPointHistory(
            com.alepo.se.crm.subscriber.model.SubscriberRewardPointHistory subscriberRewardPointHistory)
    {
        return _subscriberRewardPointHistoryLocalService.updateSubscriberRewardPointHistory(subscriberRewardPointHistory);
    }


    @Override
    public SubscriberRewardPointHistoryLocalService getWrappedService()
    {
        return _subscriberRewardPointHistoryLocalService;
    }


    @Override
    public void setWrappedService(SubscriberRewardPointHistoryLocalService subscriberRewardPointHistoryLocalService)
    {
        _subscriberRewardPointHistoryLocalService = subscriberRewardPointHistoryLocalService;
    }

    private SubscriberRewardPointHistoryLocalService _subscriberRewardPointHistoryLocalService;
}