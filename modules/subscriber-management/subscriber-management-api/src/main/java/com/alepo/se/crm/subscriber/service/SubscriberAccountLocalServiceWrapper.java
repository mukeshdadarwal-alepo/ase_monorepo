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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link SubscriberAccountLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberAccountLocalService
 * @generated
 */
public class SubscriberAccountLocalServiceWrapper implements ServiceWrapper<SubscriberAccountLocalService>, SubscriberAccountLocalService
{

    public SubscriberAccountLocalServiceWrapper(SubscriberAccountLocalService subscriberAccountLocalService)
    {
        _subscriberAccountLocalService = subscriberAccountLocalService;
    }


    /**
     * Adds the subscriber account to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberAccountLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberAccount the subscriber account
     * @return the subscriber account that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount addSubscriberAccount(
            com.alepo.se.crm.subscriber.model.SubscriberAccount subscriberAccount)
    {
        return _subscriberAccountLocalService.addSubscriberAccount(subscriberAccount);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberAccountLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new subscriber account with the primary key. Does not add the subscriber
     * account to the database.
     *
     * @param accountIndex the primary key for the new subscriber account
     * @return the new subscriber account
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount createSubscriberAccount(long accountIndex)
    {
        return _subscriberAccountLocalService.createSubscriberAccount(accountIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberAccountLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the subscriber account with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberAccountLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account that was removed
     * @throws PortalException if a subscriber account with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount deleteSubscriberAccount(long accountIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberAccountLocalService.deleteSubscriberAccount(accountIndex);
    }


    /**
     * Deletes the subscriber account from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberAccountLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberAccount the subscriber account
     * @return the subscriber account that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount deleteSubscriberAccount(
            com.alepo.se.crm.subscriber.model.SubscriberAccount subscriberAccount)
    {
        return _subscriberAccountLocalService.deleteSubscriberAccount(subscriberAccount);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _subscriberAccountLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _subscriberAccountLocalService.dynamicQuery();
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
        return _subscriberAccountLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberAccountModelImpl</code>.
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
        return _subscriberAccountLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberAccountModelImpl</code>.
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
        return _subscriberAccountLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _subscriberAccountLocalService.dynamicQueryCount(dynamicQuery);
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
        return _subscriberAccountLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount fetchSubscriberAccount(long accountIndex)
    {
        return _subscriberAccountLocalService.fetchSubscriberAccount(accountIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _subscriberAccountLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _subscriberAccountLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _subscriberAccountLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberAccountLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the subscriber account with the primary key.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account
     * @throws PortalException if a subscriber account with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount getSubscriberAccount(long accountIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _subscriberAccountLocalService.getSubscriberAccount(accountIndex);
    }


    /**
     * Retrieves the SubscriberAccount object associated with the given subscriber index.
     * If the subscriber index does not correspond to an existing account, this method may
     * return null or throw an exception, depending on the implementation.
     *
     * @param subscriberIndex The unique index of the subscriber to retrieve the account
     *            for.
     * @return The SubscriberAccount object for the specified subscriber index, or null if
     *         not found. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount getSubscriberAccountBySubscriberIndex(long subscriberIndex)
    {
        return _subscriberAccountLocalService.getSubscriberAccountBySubscriberIndex(subscriberIndex);
    }


    /**
     * Returns a range of all the subscriber accounts.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @return the range of subscriber accounts
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.SubscriberAccount> getSubscriberAccounts(int start, int end)
    {
        return _subscriberAccountLocalService.getSubscriberAccounts(start, end);
    }


    /**
     * Returns the number of subscriber accounts.
     *
     * @return the number of subscriber accounts
     */
    @Override
    public int getSubscriberAccountsCount()
    {
        return _subscriberAccountLocalService.getSubscriberAccountsCount();
    }


    /**
     * Updates the subscriber account in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect SubscriberAccountLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param subscriberAccount the subscriber account
     * @return the subscriber account that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.SubscriberAccount updateSubscriberAccount(
            com.alepo.se.crm.subscriber.model.SubscriberAccount subscriberAccount)
    {
        return _subscriberAccountLocalService.updateSubscriberAccount(subscriberAccount);
    }


    @Override
    public SubscriberAccountLocalService getWrappedService()
    {
        return _subscriberAccountLocalService;
    }


    @Override
    public void setWrappedService(SubscriberAccountLocalService subscriberAccountLocalService)
    {
        _subscriberAccountLocalService = subscriberAccountLocalService;
    }

    private SubscriberAccountLocalService _subscriberAccountLocalService;
}