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
 * Provides a wrapper for {@link RewardPointsStatementLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatementLocalService
 * @generated
 */
public class RewardPointsStatementLocalServiceWrapper implements RewardPointsStatementLocalService, ServiceWrapper<RewardPointsStatementLocalService>
{

    public RewardPointsStatementLocalServiceWrapper(RewardPointsStatementLocalService rewardPointsStatementLocalService)
    {
        _rewardPointsStatementLocalService = rewardPointsStatementLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement addRewardPointsStatement(
            com.alepo.se.crm.subscriber.model.RewardPointsStatement rewardPointsStatement)
    {
        return _rewardPointsStatementLocalService.addRewardPointsStatement(rewardPointsStatement);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointsStatementLocalService.createPersistedModel(primaryKeyObj);
    }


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
    @Override
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _rewardPointsStatementLocalService.createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName);
    }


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
    @Override
    public void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName,
            long paymentNumber) throws com.liferay.portal.kernel.exception.SystemException
    {
        _rewardPointsStatementLocalService.createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName,
                paymentNumber);
    }


    /**
     * Creates a new reward points statement with the primary key. Does not add the reward
     * points statement to the database.
     *
     * @param historyIndex the primary key for the new reward points statement
     * @return the new reward points statement
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement createRewardPointsStatement(long historyIndex)
    {
        return _rewardPointsStatementLocalService.createRewardPointsStatement(historyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointsStatementLocalService.deletePersistedModel(persistedModel);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement deleteRewardPointsStatement(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointsStatementLocalService.deleteRewardPointsStatement(historyIndex);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement deleteRewardPointsStatement(
            com.alepo.se.crm.subscriber.model.RewardPointsStatement rewardPointsStatement)
    {
        return _rewardPointsStatementLocalService.deleteRewardPointsStatement(rewardPointsStatement);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _rewardPointsStatementLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _rewardPointsStatementLocalService.dynamicQuery();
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
        return _rewardPointsStatementLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementModelImpl</code>.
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
        return _rewardPointsStatementLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _rewardPointsStatementLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _rewardPointsStatementLocalService.dynamicQueryCount(dynamicQuery);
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
        return _rewardPointsStatementLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement fetchRewardPointsStatement(long historyIndex)
    {
        return _rewardPointsStatementLocalService.fetchRewardPointsStatement(historyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _rewardPointsStatementLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _rewardPointsStatementLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _rewardPointsStatementLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointsStatementLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the reward points statement with the primary key.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement
     * @throws PortalException if a reward points statement with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement getRewardPointsStatement(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _rewardPointsStatementLocalService.getRewardPointsStatement(historyIndex);
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.RewardPointsStatement> getRewardPointsStatements(int start, int end)
    {
        return _rewardPointsStatementLocalService.getRewardPointsStatements(start, end);
    }


    /**
     * Returns the number of reward points statements.
     *
     * @return the number of reward points statements
     */
    @Override
    public int getRewardPointsStatementsCount()
    {
        return _rewardPointsStatementLocalService.getRewardPointsStatementsCount();
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.RewardPointsStatement updateRewardPointsStatement(
            com.alepo.se.crm.subscriber.model.RewardPointsStatement rewardPointsStatement)
    {
        return _rewardPointsStatementLocalService.updateRewardPointsStatement(rewardPointsStatement);
    }


    @Override
    public RewardPointsStatementLocalService getWrappedService()
    {
        return _rewardPointsStatementLocalService;
    }


    @Override
    public void setWrappedService(RewardPointsStatementLocalService rewardPointsStatementLocalService)
    {
        _rewardPointsStatementLocalService = rewardPointsStatementLocalService;
    }

    private RewardPointsStatementLocalService _rewardPointsStatementLocalService;
}