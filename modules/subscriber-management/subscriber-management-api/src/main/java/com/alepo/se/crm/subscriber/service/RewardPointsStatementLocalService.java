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
import com.alepo.se.crm.subscriber.model.RewardPointsStatement;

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
 * Provides the local service interface for RewardPointsStatement. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatementLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface RewardPointsStatementLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * RewardPointsStatementLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the reward
     * points statement local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * RewardPointsStatementLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the reward points statement to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointsStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointsStatement the reward points statement
     * @return the reward points statement that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public RewardPointsStatement addRewardPointsStatement(RewardPointsStatement rewardPointsStatement);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Records the history of reward points transactions for a subscriber without a
     * payment reference. This method captures details about the reward points earned or
     * redeemed, the associated subscriber, comments regarding the transaction, the type
     * of transaction, and the name of the offer related to the transaction.
     *
     * @param rewardPoint the number of reward points to record in the history
     * @param subscriberIndex the unique index of the subscriber for whom the points are
     *            recorded
     * @param comments additional comments about the transaction
     * @param transactionType the type of transaction (e.g., 'earn', 'redeem')
     * @param offerName the name of the offer associated with this transaction
     * @throws SystemException if there is a problem accessing the system's storage to
     *             record the history @AIGeneratedComment.
     */
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName)
            throws SystemException;


    /**
     * Records the history of reward points transactions for a subscriber. This method
     * captures details about the reward points earned or redeemed, the associated
     * subscriber, comments regarding the transaction, the type of transaction, the name
     * of the offer related to the transaction, and a payment reference number.
     *
     * @param rewardPoint the number of reward points to record in the history
     * @param subscriberIndex the unique index of the subscriber for whom the points are
     *            recorded
     * @param comments additional comments about the transaction
     * @param transactionType the type of transaction (e.g., 'earn', 'redeem')
     * @param offerName the name of the offer associated with this transaction
     * @param paymentNumber a reference number for the payment associated with this
     *            transaction
     * @throws SystemException if there is a problem accessing the system's storage to
     *             record the history @AIGeneratedComment.
     */
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName,
            long paymentNumber) throws SystemException;


    /**
     * Creates a new reward points statement with the primary key. Does not add the reward
     * points statement to the database.
     *
     * @param historyIndex the primary key for the new reward points statement
     * @return the new reward points statement
     */
    @Transactional(enabled = false)
    public RewardPointsStatement createRewardPointsStatement(long historyIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    /**
     * Deletes the reward points statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointsStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement that was removed
     * @throws PortalException if a reward points statement with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public RewardPointsStatement deleteRewardPointsStatement(long historyIndex) throws PortalException;


    /**
     * Deletes the reward points statement from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointsStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointsStatement the reward points statement
     * @return the reward points statement that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public RewardPointsStatement deleteRewardPointsStatement(RewardPointsStatement rewardPointsStatement);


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
     * <code>com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementModelImpl</code>.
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
    public RewardPointsStatement fetchRewardPointsStatement(long historyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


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
     * Returns the reward points statement with the primary key.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement
     * @throws PortalException if a reward points statement with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public RewardPointsStatement getRewardPointsStatement(long historyIndex) throws PortalException;


    /**
     * Returns a range of all the reward points statements.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of reward points statements
     * @param end the upper bound of the range of reward points statements (not inclusive)
     * @return the range of reward points statements
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<RewardPointsStatement> getRewardPointsStatements(int start, int end);


    /**
     * Returns the number of reward points statements.
     *
     * @return the number of reward points statements
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getRewardPointsStatementsCount();


    /**
     * Updates the reward points statement in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect RewardPointsStatementLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param rewardPointsStatement the reward points statement
     * @return the reward points statement that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public RewardPointsStatement updateRewardPointsStatement(RewardPointsStatement rewardPointsStatement);
}