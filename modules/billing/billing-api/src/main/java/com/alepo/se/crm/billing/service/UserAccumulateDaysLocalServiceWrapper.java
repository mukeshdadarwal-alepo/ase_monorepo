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
package com.alepo.se.crm.billing.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link UserAccumulateDaysLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDaysLocalService
 * @generated
 */
public class UserAccumulateDaysLocalServiceWrapper implements ServiceWrapper<UserAccumulateDaysLocalService>, UserAccumulateDaysLocalService
{

    public UserAccumulateDaysLocalServiceWrapper(UserAccumulateDaysLocalService userAccumulateDaysLocalService)
    {
        _userAccumulateDaysLocalService = userAccumulateDaysLocalService;
    }


    /**
     * Adds the user accumulate days to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserAccumulateDaysLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userAccumulateDays the user accumulate days
     * @return the user accumulate days that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays addUserAccumulateDays(
            com.alepo.se.crm.billing.model.UserAccumulateDays userAccumulateDays)
    {
        return _userAccumulateDaysLocalService.addUserAccumulateDays(userAccumulateDays);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userAccumulateDaysLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user accumulate days with the primary key. Does not add the user
     * accumulate days to the database.
     *
     * @param accumulateDaysIndex the primary key for the new user accumulate days
     * @return the new user accumulate days
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays createUserAccumulateDays(long accumulateDaysIndex)
    {
        return _userAccumulateDaysLocalService.createUserAccumulateDays(accumulateDaysIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userAccumulateDaysLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the user accumulate days with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserAccumulateDaysLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days that was removed
     * @throws PortalException if a user accumulate days with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays deleteUserAccumulateDays(long accumulateDaysIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userAccumulateDaysLocalService.deleteUserAccumulateDays(accumulateDaysIndex);
    }


    /**
     * Deletes the user accumulate days from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserAccumulateDaysLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userAccumulateDays the user accumulate days
     * @return the user accumulate days that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays deleteUserAccumulateDays(
            com.alepo.se.crm.billing.model.UserAccumulateDays userAccumulateDays)
    {
        return _userAccumulateDaysLocalService.deleteUserAccumulateDays(userAccumulateDays);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _userAccumulateDaysLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _userAccumulateDaysLocalService.dynamicQuery();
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
        return _userAccumulateDaysLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.UserAccumulateDaysModelImpl</code>.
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
        return _userAccumulateDaysLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.UserAccumulateDaysModelImpl</code>.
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
        return _userAccumulateDaysLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _userAccumulateDaysLocalService.dynamicQueryCount(dynamicQuery);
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
        return _userAccumulateDaysLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays fetchUserAccumulateDays(long accumulateDaysIndex)
    {
        return _userAccumulateDaysLocalService.fetchUserAccumulateDays(accumulateDaysIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _userAccumulateDaysLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _userAccumulateDaysLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _userAccumulateDaysLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userAccumulateDaysLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the user accumulate days with the primary key.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days
     * @throws PortalException if a user accumulate days with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays getUserAccumulateDays(long accumulateDaysIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userAccumulateDaysLocalService.getUserAccumulateDays(accumulateDaysIndex);
    }


    /**
     * Returns a range of all the user accumulate dayses.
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
     * <code>com.alepo.se.crm.billing.model.impl.UserAccumulateDaysModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user accumulate dayses
     * @param end the upper bound of the range of user accumulate dayses (not inclusive)
     * @return the range of user accumulate dayses
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.UserAccumulateDays> getUserAccumulateDayses(int start, int end)
    {
        return _userAccumulateDaysLocalService.getUserAccumulateDayses(start, end);
    }


    /**
     * Returns the number of user accumulate dayses.
     *
     * @return the number of user accumulate dayses
     */
    @Override
    public int getUserAccumulateDaysesCount()
    {
        return _userAccumulateDaysLocalService.getUserAccumulateDaysesCount();
    }


    /**
     * Logs the accumulation of days for a subscriber based on transaction type and
     * duration, adjusting services accordingly. This method handles the logic of logging
     * and updating the accumulate days for a subscriber, considering service adjustments.
     *
     * @param subscriberIndex The index of the subscriber whose accumulation days are to
     *            be logged.
     * @param transactionType The type of transaction that affects the accumulation.
     * @param durationOption The option that defines how the duration affects the
     *            accumulation.
     * @param duration The duration value to be used in the calculation.
     * @param adjustServices A list of service identifiers that need adjustments.
     * @param serviceIndifers A string representing service indifferences that might
     *            affect the accumulation.
     * @return The updated UserAccumulateDays object after logging the accumulate days.
     * @throws SystemException if there is a system error during the logging
     *             process. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType,
            String durationOption, String duration, java.util.List<Long> adjustServices, String serviceIndifers)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _userAccumulateDaysLocalService.logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration, adjustServices,
                serviceIndifers);
    }


    /**
     * Logs the accumulation of days for a subscriber based on transaction type and
     * duration, with a specific bank name. This method captures the accumulation of days
     * for a subscriber's transaction, taking into account the bank involved.
     *
     * @param subscriberIndex The index of the subscriber whose accumulation days are to
     *            be logged.
     * @param transactionType The type of transaction that affects the accumulation.
     * @param durationOption The option that defines how the duration affects the
     *            accumulation.
     * @param duration The duration value to be used in the calculation.
     * @param bankName The name of the bank involved in the transaction.
     * @return The updated UserAccumulateDays object after logging the accumulate days.
     * @throws SystemException if there is a system error during the logging process.
     * @throws NoSuchBankTypesException if the bank type does not exist.
     * @throws NoSuchOperationsEventException if the operation event does not
     *             exist. @AIGeneratedComment.
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType,
            String durationOption, String duration, String bankName) throws com.alepo.se.administrator.exception.NoSuchOperationsEventException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _userAccumulateDaysLocalService.logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration, bankName);
    }


    /**
     * Updates the user accumulate days in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserAccumulateDaysLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userAccumulateDays the user accumulate days
     * @return the user accumulate days that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.UserAccumulateDays updateUserAccumulateDays(
            com.alepo.se.crm.billing.model.UserAccumulateDays userAccumulateDays)
    {
        return _userAccumulateDaysLocalService.updateUserAccumulateDays(userAccumulateDays);
    }


    @Override
    public UserAccumulateDaysLocalService getWrappedService()
    {
        return _userAccumulateDaysLocalService;
    }


    @Override
    public void setWrappedService(UserAccumulateDaysLocalService userAccumulateDaysLocalService)
    {
        _userAccumulateDaysLocalService = userAccumulateDaysLocalService;
    }

    private UserAccumulateDaysLocalService _userAccumulateDaysLocalService;
}