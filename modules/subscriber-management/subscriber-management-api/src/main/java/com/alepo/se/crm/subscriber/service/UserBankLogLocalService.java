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

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.UserBankLog;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for UserBankLog. Methods of this service will not
 * have security checks based on the propagated JAAS credentials because this service can
 * only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see UserBankLogLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface UserBankLogLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.UserBankLogLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the user bank log local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * UserBankLogLocalServiceUtil} if injection and service tracking are not available.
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
    public void addBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws NoSuchOperationsEventException, SystemException;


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
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType)
            throws NoSuchOperationsEventException, SystemException;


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
    public void addUserBankLog(String userIndex, double balance, Long bankTypeIndex, String transactionType, String remark)
            throws NoSuchOperationsEventException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public UserBankLog addUserBankLog(UserBankLog userBankLog);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new user bank log with the primary key. Does not add the user bank log to
     * the database.
     *
     * @param userBanklogIndex the primary key for the new user bank log
     * @return the new user bank log
     */
    @Transactional(enabled = false)
    public UserBankLog createUserBankLog(long userBanklogIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public UserBankLog deleteUserBankLog(long userBanklogIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public UserBankLog deleteUserBankLog(UserBankLog userBankLog);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public UserBankLog fetchUserBankLog(long userBanklogIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<UserBankLog> getAuditBankListOfSubscriber(Subscriber subcriber);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Returns the user bank log with the primary key.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log
     * @throws PortalException if a user bank log with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public UserBankLog getUserBankLog(long userBanklogIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<UserBankLog> getUserBankLogs(int start, int end);


    /**
     * Returns the number of user bank logs.
     *
     * @return the number of user bank logs
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getUserBankLogsCount();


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
    @Indexable(type = IndexableType.REINDEX)
    public UserBankLog updateUserBankLog(UserBankLog userBankLog);
}