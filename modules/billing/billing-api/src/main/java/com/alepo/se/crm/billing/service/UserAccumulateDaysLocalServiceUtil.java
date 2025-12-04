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

import com.alepo.se.crm.billing.model.UserAccumulateDays;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for UserAccumulateDays. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.UserAccumulateDaysLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see UserAccumulateDaysLocalService
 * @generated
 */
public class UserAccumulateDaysLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.UserAccumulateDaysLocalServiceImpl</
     * code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static UserAccumulateDays addUserAccumulateDays(UserAccumulateDays userAccumulateDays)
    {
        return getService().addUserAccumulateDays(userAccumulateDays);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user accumulate days with the primary key. Does not add the user
     * accumulate days to the database.
     *
     * @param accumulateDaysIndex the primary key for the new user accumulate days
     * @return the new user accumulate days
     */
    public static UserAccumulateDays createUserAccumulateDays(long accumulateDaysIndex)
    {
        return getService().createUserAccumulateDays(accumulateDaysIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static UserAccumulateDays deleteUserAccumulateDays(long accumulateDaysIndex) throws PortalException
    {
        return getService().deleteUserAccumulateDays(accumulateDaysIndex);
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
    public static UserAccumulateDays deleteUserAccumulateDays(UserAccumulateDays userAccumulateDays)
    {
        return getService().deleteUserAccumulateDays(userAccumulateDays);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    public static UserAccumulateDays fetchUserAccumulateDays(long accumulateDaysIndex)
    {
        return getService().fetchUserAccumulateDays(accumulateDaysIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the user accumulate days with the primary key.
     *
     * @param accumulateDaysIndex the primary key of the user accumulate days
     * @return the user accumulate days
     * @throws PortalException if a user accumulate days with the primary key could not be
     *             found
     */
    public static UserAccumulateDays getUserAccumulateDays(long accumulateDaysIndex) throws PortalException
    {
        return getService().getUserAccumulateDays(accumulateDaysIndex);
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
    public static List<UserAccumulateDays> getUserAccumulateDayses(int start, int end)
    {
        return getService().getUserAccumulateDayses(start, end);
    }


    /**
     * Returns the number of user accumulate dayses.
     *
     * @return the number of user accumulate dayses
     */
    public static int getUserAccumulateDaysesCount()
    {
        return getService().getUserAccumulateDaysesCount();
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
    public static UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            List<Long> adjustServices, String serviceIndifers) throws SystemException
    {
        return getService().logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration, adjustServices, serviceIndifers);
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
    public static UserAccumulateDays logSubscriberAccumulateDays(Long subscriberIndex, String transactionType, String durationOption, String duration,
            String bankName) throws com.alepo.se.administrator.exception.NoSuchOperationsEventException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, SystemException
    {
        return getService().logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration, bankName);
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
    public static UserAccumulateDays updateUserAccumulateDays(UserAccumulateDays userAccumulateDays)
    {
        return getService().updateUserAccumulateDays(userAccumulateDays);
    }


    public static UserAccumulateDaysLocalService getService()
    {
        return _service;
    }

    private static volatile UserAccumulateDaysLocalService _service;
}