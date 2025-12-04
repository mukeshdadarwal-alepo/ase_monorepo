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
 * Provides a wrapper for {@link UserBankLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLogLocalService
 * @generated
 */
public class UserBankLogLocalServiceWrapper implements ServiceWrapper<UserBankLogLocalService>, UserBankLogLocalService
{

    public UserBankLogLocalServiceWrapper(UserBankLogLocalService userBankLogLocalService)
    {
        _userBankLogLocalService = userBankLogLocalService;
    }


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
    @Override
    public void addBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        _userBankLogLocalService.addBankLog(userIndex, balance, bankTypeIndex, transactionType);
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
    @Override
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        _userBankLogLocalService.addUserBankLog(userIndex, balance, bankTypeIndex, transactionType);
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
    @Override
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType, String remark)
            throws com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        _userBankLogLocalService.addUserBankLog(userIndex, balance, bankTypeIndex, transactionType, remark);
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
    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog addUserBankLog(com.alepo.se.crm.subscriber.model.UserBankLog userBankLog)
    {
        return _userBankLogLocalService.addUserBankLog(userBankLog);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userBankLogLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new user bank log with the primary key. Does not add the user bank log to
     * the database.
     *
     * @param userBanklogIndex the primary key for the new user bank log
     * @return the new user bank log
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog createUserBankLog(long userBanklogIndex)
    {
        return _userBankLogLocalService.createUserBankLog(userBanklogIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userBankLogLocalService.deletePersistedModel(persistedModel);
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
    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog deleteUserBankLog(long userBanklogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userBankLogLocalService.deleteUserBankLog(userBanklogIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog deleteUserBankLog(com.alepo.se.crm.subscriber.model.UserBankLog userBankLog)
    {
        return _userBankLogLocalService.deleteUserBankLog(userBankLog);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _userBankLogLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _userBankLogLocalService.dynamicQuery();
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
        return _userBankLogLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _userBankLogLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _userBankLogLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _userBankLogLocalService.dynamicQueryCount(dynamicQuery);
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
        return _userBankLogLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog fetchUserBankLog(long userBanklogIndex)
    {
        return _userBankLogLocalService.fetchUserBankLog(userBanklogIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _userBankLogLocalService.getActionableDynamicQuery();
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.UserBankLog> getAuditBankListOfSubscriber(
            com.alepo.se.crm.subscriber.model.Subscriber subcriber)
    {
        return _userBankLogLocalService.getAuditBankListOfSubscriber(subcriber);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _userBankLogLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _userBankLogLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userBankLogLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the user bank log with the primary key.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log
     * @throws PortalException if a user bank log with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog getUserBankLog(long userBanklogIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _userBankLogLocalService.getUserBankLog(userBanklogIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.UserBankLog> getUserBankLogs(int start, int end)
    {
        return _userBankLogLocalService.getUserBankLogs(start, end);
    }


    /**
     * Returns the number of user bank logs.
     *
     * @return the number of user bank logs
     */
    @Override
    public int getUserBankLogsCount()
    {
        return _userBankLogLocalService.getUserBankLogsCount();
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
    @Override
    public com.alepo.se.crm.subscriber.model.UserBankLog updateUserBankLog(com.alepo.se.crm.subscriber.model.UserBankLog userBankLog)
    {
        return _userBankLogLocalService.updateUserBankLog(userBankLog);
    }


    @Override
    public UserBankLogLocalService getWrappedService()
    {
        return _userBankLogLocalService;
    }


    @Override
    public void setWrappedService(UserBankLogLocalService userBankLogLocalService)
    {
        _userBankLogLocalService = userBankLogLocalService;
    }

    private UserBankLogLocalService _userBankLogLocalService;
}