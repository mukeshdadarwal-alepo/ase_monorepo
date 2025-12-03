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
 * Provides a wrapper for {@link PasswordHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see PasswordHistoryLocalService
 * @generated
 */
public class PasswordHistoryLocalServiceWrapper implements PasswordHistoryLocalService, ServiceWrapper<PasswordHistoryLocalService>
{

    public PasswordHistoryLocalServiceWrapper(PasswordHistoryLocalService passwordHistoryLocalService)
    {
        _passwordHistoryLocalService = passwordHistoryLocalService;
    }


    /**
     * Adds the password history to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PasswordHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param passwordHistory the password history
     * @return the password history that was added
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory addPasswordHistory(com.alepo.se.crm.subscriber.model.PasswordHistory passwordHistory)
    {
        return _passwordHistoryLocalService.addPasswordHistory(passwordHistory);
    }


    /**
     * Creates a new password history with the primary key. Does not add the password
     * history to the database.
     *
     * @param passwordHistoryIndex the primary key for the new password history
     * @return the new password history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory createPasswordHistory(long passwordHistoryIndex)
    {
        return _passwordHistoryLocalService.createPasswordHistory(passwordHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _passwordHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the password history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PasswordHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param passwordHistoryIndex the primary key of the password history
     * @return the password history that was removed
     * @throws PortalException if a password history with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory deletePasswordHistory(long passwordHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _passwordHistoryLocalService.deletePasswordHistory(passwordHistoryIndex);
    }


    /**
     * Deletes the password history from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PasswordHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param passwordHistory the password history
     * @return the password history that was removed
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory deletePasswordHistory(com.alepo.se.crm.subscriber.model.PasswordHistory passwordHistory)
    {
        return _passwordHistoryLocalService.deletePasswordHistory(passwordHistory);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _passwordHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _passwordHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _passwordHistoryLocalService.dynamicQuery();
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
        return _passwordHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PasswordHistoryModelImpl</code>.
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
        return _passwordHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PasswordHistoryModelImpl</code>.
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
        return _passwordHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _passwordHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _passwordHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory fetchPasswordHistory(long passwordHistoryIndex)
    {
        return _passwordHistoryLocalService.fetchPasswordHistory(passwordHistoryIndex);
    }


    /**
     * Retrieves a list of PasswordHistory entities associated with a given subscriber
     * index. This method is typically used to audit or verify past passwords used by a
     * subscriber.
     *
     * @param subscriberIndex The unique identifier of the subscriber whose password
     *            history is being queried.
     * @return A list of PasswordHistory objects associated with the subscriber index, or
     *         an empty list if no history is found. @AIGeneratedComment.
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.PasswordHistory> findBySubscriberIndex(Long subscriberIndex)
    {
        return _passwordHistoryLocalService.findBySubscriberIndex(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _passwordHistoryLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _passwordHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _passwordHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns a range of all the password histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @return the range of password histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.PasswordHistory> getPasswordHistories(int start, int end)
    {
        return _passwordHistoryLocalService.getPasswordHistories(start, end);
    }


    /**
     * Returns the number of password histories.
     *
     * @return the number of password histories
     */
    @Override
    public int getPasswordHistoriesCount()
    {
        return _passwordHistoryLocalService.getPasswordHistoriesCount();
    }


    /**
     * Returns the password history with the primary key.
     *
     * @param passwordHistoryIndex the primary key of the password history
     * @return the password history
     * @throws PortalException if a password history with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory getPasswordHistory(long passwordHistoryIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _passwordHistoryLocalService.getPasswordHistory(passwordHistoryIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _passwordHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the password history in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect PasswordHistoryLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param passwordHistory the password history
     * @return the password history that was updated
     */
    @Override
    public com.alepo.se.crm.subscriber.model.PasswordHistory updatePasswordHistory(com.alepo.se.crm.subscriber.model.PasswordHistory passwordHistory)
    {
        return _passwordHistoryLocalService.updatePasswordHistory(passwordHistory);
    }


    @Override
    public PasswordHistoryLocalService getWrappedService()
    {
        return _passwordHistoryLocalService;
    }


    @Override
    public void setWrappedService(PasswordHistoryLocalService passwordHistoryLocalService)
    {
        _passwordHistoryLocalService = passwordHistoryLocalService;
    }

    private PasswordHistoryLocalService _passwordHistoryLocalService;
}