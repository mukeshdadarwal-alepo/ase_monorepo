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

import com.alepo.se.crm.subscriber.model.RewardPointsStatement;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for RewardPointsStatement. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.RewardPointsStatementLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see RewardPointsStatementLocalService
 * @generated
 */
public class RewardPointsStatementLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * RewardPointsStatementLocalServiceImpl</code> and rerun ServiceBuilder to regenerate
     * this class.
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
    public static RewardPointsStatement addRewardPointsStatement(RewardPointsStatement rewardPointsStatement)
    {
        return getService().addRewardPointsStatement(rewardPointsStatement);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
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
    public static void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName)
            throws SystemException
    {
        getService().createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName);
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
    public static void createRewardPointHistory(long rewardPoint, long subscriberIndex, String comments, String transactionType, String offerName,
            long paymentNumber) throws SystemException
    {
        getService().createRewardPointHistory(rewardPoint, subscriberIndex, comments, transactionType, offerName, paymentNumber);
    }


    /**
     * Creates a new reward points statement with the primary key. Does not add the reward
     * points statement to the database.
     *
     * @param historyIndex the primary key for the new reward points statement
     * @return the new reward points statement
     */
    public static RewardPointsStatement createRewardPointsStatement(long historyIndex)
    {
        return getService().createRewardPointsStatement(historyIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static RewardPointsStatement deleteRewardPointsStatement(long historyIndex) throws PortalException
    {
        return getService().deleteRewardPointsStatement(historyIndex);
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
    public static RewardPointsStatement deleteRewardPointsStatement(RewardPointsStatement rewardPointsStatement)
    {
        return getService().deleteRewardPointsStatement(rewardPointsStatement);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.RewardPointsStatementModelImpl</code>.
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


    public static RewardPointsStatement fetchRewardPointsStatement(long historyIndex)
    {
        return getService().fetchRewardPointsStatement(historyIndex);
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
     * Returns the reward points statement with the primary key.
     *
     * @param historyIndex the primary key of the reward points statement
     * @return the reward points statement
     * @throws PortalException if a reward points statement with the primary key could not
     *             be found
     */
    public static RewardPointsStatement getRewardPointsStatement(long historyIndex) throws PortalException
    {
        return getService().getRewardPointsStatement(historyIndex);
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
    public static List<RewardPointsStatement> getRewardPointsStatements(int start, int end)
    {
        return getService().getRewardPointsStatements(start, end);
    }


    /**
     * Returns the number of reward points statements.
     *
     * @return the number of reward points statements
     */
    public static int getRewardPointsStatementsCount()
    {
        return getService().getRewardPointsStatementsCount();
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
    public static RewardPointsStatement updateRewardPointsStatement(RewardPointsStatement rewardPointsStatement)
    {
        return getService().updateRewardPointsStatement(rewardPointsStatement);
    }


    public static RewardPointsStatementLocalService getService()
    {
        return _service;
    }

    private static volatile RewardPointsStatementLocalService _service;
}