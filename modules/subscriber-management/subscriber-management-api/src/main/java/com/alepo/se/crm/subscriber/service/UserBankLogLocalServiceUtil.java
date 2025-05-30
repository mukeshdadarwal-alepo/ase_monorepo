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

import com.alepo.se.crm.subscriber.model.UserBankLog;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for UserBankLog. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.UserBankLogLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLogLocalService
 * @generated
 */
public class UserBankLogLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.UserBankLogLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
     */
    /**
     * Adds a bank log entry for a user based on the provided parameters. This method logs
     * transactions such as deposits and withdrawals, updating the user's bank log with
     * the new balance and transaction type.
     *
     * @param userIndex The unique identifier of the user.
     * @param balance The updated balance after the transaction.
     * @param bankTypeIndex The index representing the type of bank transaction.
     * @param transactionType The type of transaction (e.g., 'deposit',
     *            'withdrawal'). @AIGeneratedComment.
     */
    public static void addBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, SystemException
    {
        getService().addBankLog(userIndex, balance, bankTypeIndex, transactionType);
    }


    /**
     * Adds a bank log entry for a user, similar to addBankLog method but exposed as
     * public. It records the user's transaction with the given balance and transaction
     * type. This method might be used when the transaction does not require additional
     * remarks.
     *
     * @param userIndex The unique identifier of the user.
     * @param balance The updated balance after the transaction.
     * @param bankTypeIndex The index representing the type of bank transaction.
     * @param transactionType The type of transaction (e.g., 'deposit',
     *            'withdrawal'). @AIGeneratedComment.
     */
    public static void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, SystemException
    {
        getService().addUserBankLog(userIndex, balance, bankTypeIndex, transactionType);
    }


    /**
     * Adds a new UserBankLog entry with an additional remark field. This extended version
     * of the addBankLog method allows for an additional remark to be recorded alongside
     * the transaction details, providing context or notes about the transaction.
     *
     * @param userIndex The unique identifier of the user.
     * @param balance The updated balance after the transaction.
     * @param bankTypeIndex The index representing the type of bank transaction.
     * @param transactionType The type of transaction (e.g., 'deposit', 'withdrawal').
     * @param remark Additional information or comments about the
     *            transaction. @AIGeneratedComment.
     */
    public static void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType, String remark)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, SystemException
    {
        getService().addUserBankLog(userIndex, balance, bankTypeIndex, transactionType, remark);
    }


    /**
     * Adds the user bank log to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserBankLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userBankLog the user bank log
     * @return the user bank log that was added
     */
    public static UserBankLog addUserBankLog(UserBankLog userBankLog)
    {
        return getService().addUserBankLog(userBankLog);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user bank log with the primary key. Does not add the user bank log to
     * the database.
     *
     * @param userBanklogIndex the primary key for the new user bank log
     * @return the new user bank log
     */
    public static UserBankLog createUserBankLog(long userBanklogIndex)
    {
        return getService().createUserBankLog(userBanklogIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the user bank log with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserBankLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log that was removed
     * @throws PortalException if a user bank log with the primary key could not be found
     */
    public static UserBankLog deleteUserBankLog(long userBanklogIndex) throws PortalException
    {
        return getService().deleteUserBankLog(userBanklogIndex);
    }


    /**
     * Deletes the user bank log from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserBankLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userBankLog the user bank log
     * @return the user bank log that was removed
     */
    public static UserBankLog deleteUserBankLog(UserBankLog userBankLog)
    {
        return getService().deleteUserBankLog(userBankLog);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserBankLogModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserBankLogModelImpl</code>.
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


    public static UserBankLog fetchUserBankLog(long userBanklogIndex)
    {
        return getService().fetchUserBankLog(userBanklogIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Retrieves a list of UserBankLog entries associated with a given subscriber. This
     * method is typically used for audit purposes, to track all bank-related transactions
     * made by a subscriber.
     *
     * @param subscriber The Subscriber object for which the audit bank log list is to be
     *            retrieved.
     * @return A list of UserBankLog objects representing the transaction history for the
     *         given subscriber. @AIGeneratedComment.
     */
    public static List<UserBankLog> getAuditBankListOfSubscriber(com.alepo.se.crm.subscriber.model.Subscriber subcriber)
    {
        return getService().getAuditBankListOfSubscriber(subcriber);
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
     * Returns the user bank log with the primary key.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log
     * @throws PortalException if a user bank log with the primary key could not be found
     */
    public static UserBankLog getUserBankLog(long userBanklogIndex) throws PortalException
    {
        return getService().getUserBankLog(userBanklogIndex);
    }


    /**
     * Returns a range of all the user bank logs.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @return the range of user bank logs
     */
    public static List<UserBankLog> getUserBankLogs(int start, int end)
    {
        return getService().getUserBankLogs(start, end);
    }


    /**
     * Returns the number of user bank logs.
     *
     * @return the number of user bank logs
     */
    public static int getUserBankLogsCount()
    {
        return getService().getUserBankLogsCount();
    }


    /**
     * Updates the user bank log in the database or adds it if it does not yet exist. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect UserBankLogLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param userBankLog the user bank log
     * @return the user bank log that was updated
     */
    public static UserBankLog updateUserBankLog(UserBankLog userBankLog)
    {
        return getService().updateUserBankLog(userBankLog);
    }


    public static UserBankLogLocalService getService()
    {
        return _service;
    }

    private static volatile UserBankLogLocalService _service;
}