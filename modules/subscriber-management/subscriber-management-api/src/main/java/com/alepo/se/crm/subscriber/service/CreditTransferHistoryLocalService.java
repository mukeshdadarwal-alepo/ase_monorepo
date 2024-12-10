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
import com.alepo.se.crm.subscriber.model.CreditTransferHistory;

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
 * Provides the local service interface for CreditTransferHistory. Methods of this service
 * will not have security checks based on the propagated JAAS credentials because this
 * service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistoryLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface CreditTransferHistoryLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.
     * CreditTransferHistoryLocalServiceImpl</code> and rerun ServiceBuilder to
     * automatically copy the method declarations to this interface. Consume the credit
     * transfer history local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * CreditTransferHistoryLocalServiceUtil} if injection and service tracking are not
     * available.
     */
    /**
     * Adds the credit transfer history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferHistory the credit transfer history
     * @return the credit transfer history that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public CreditTransferHistory addCreditTransferHistory(CreditTransferHistory creditTransferHistory);


    /**
     * Creates a new credit transfer history with the primary key. Does not add the credit
     * transfer history to the database.
     *
     * @param historyIndex the primary key for the new credit transfer history
     * @return the new credit transfer history
     */
    @Transactional(enabled = false)
    public CreditTransferHistory createCreditTransferHistory(long historyIndex);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Records a transfer of credits from one subscription to another in the transfer
     * history. This method logs the basic details of the transfer, including the
     * transferred value and any remarks or comments. It is used when the transfer does
     * not involve additional fees or data allowances.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param destSubIndex The index of the destination subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param valueTransfered The amount of credit that was transferred.
     * @param remark Any associated remark for the transfer.
     * @param comments Additional comments concerning the transfer.
     * @throws SystemException If there is an error in the system while recording the
     *             transfer history. @AIGeneratedComment.
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments) throws SystemException;


    /**
     * Creates a transaction history entry for a transfer of credits between two
     * subscriptions. This entry includes the amount transferred, the transfer fee, and
     * any data allowance provided. It captures essential transfer details but does not
     * include the identifiers for the gifter and giftee subscriptions.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param destSubIndex The index of the destination subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param valueTransfered The amount of credit transferred.
     * @param remark A remark related to the transfer.
     * @param comments Additional comments about the transfer.
     * @param transferFee The fee associated with the transfer.
     * @param dataAllowance The data allowance included with the transfer.
     * @throws SystemException If a system error occurs during the creation of the
     *             transfer history. @AIGeneratedComment.
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance) throws SystemException;


    /**
     * Records the history of a credit transfer between two subscriptions, including the
     * transfer value, associated fee, data allowance, and additional remarks. The method
     * stores the identifiers for both the gifter and giftee subscriptions.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param destSubIndex The index of the destination subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param valueTransfered The value of the credit that was transferred.
     * @param remark A remark associated with the transfer.
     * @param comments Additional comments related to the transfer.
     * @param transferFee The fee charged for the transfer.
     * @param dataAllowance The data allowance provided with the transfer.
     * @param gifterSubscriptionIdentifier The identifier for the gifter's subscription.
     * @param gifteeSubscriptionIdentifier The identifier for the giftee's
     *            subscription. @AIGeneratedComment.
     */
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance, String gifterSubscriptionIdentifier, String gifteeSubscriptionIdentifier)
            throws SystemException;


    /**
     * Deletes the credit transfer history from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferHistory the credit transfer history
     * @return the credit transfer history that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public CreditTransferHistory deleteCreditTransferHistory(CreditTransferHistory creditTransferHistory);


    /**
     * Deletes the credit transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history that was removed
     * @throws PortalException if a credit transfer history with the primary key could not
     *             be found
     */
    @Indexable(type = IndexableType.DELETE)
    public CreditTransferHistory deleteCreditTransferHistory(long historyIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditTransferHistoryModelImpl</code>.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditTransferHistoryModelImpl</code>.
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
    public CreditTransferHistory fetchCreditTransferHistory(long historyIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns a range of all the credit transfer histories.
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer histories
     * @param end the upper bound of the range of credit transfer histories (not
     *            inclusive)
     * @return the range of credit transfer histories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<CreditTransferHistory> getCreditTransferHistories(int start, int end);


    /**
     * Returns the number of credit transfer histories.
     *
     * @return the number of credit transfer histories
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getCreditTransferHistoriesCount();


    /**
     * Returns the credit transfer history with the primary key.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history
     * @throws PortalException if a credit transfer history with the primary key could not
     *             be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public CreditTransferHistory getCreditTransferHistory(long historyIndex) throws PortalException;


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
     * Calculates the total balance transferred from a specific source subscription to any
     * destination within a given billing cycle, categorized by bank type. The billing
     * cycle is defined by the start and end dates provided.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param bankTypeIndex The index representing the bank type category.
     * @param startDate The start date of the billing cycle in 'YYYY-MM-DD' format.
     * @param endDate The end date of the billing cycle in 'YYYY-MM-DD' format.
     * @return The total balance transferred as a double during the specified billing
     *         cycle. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getTotalBalanceTransferredThisBillingCycle(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws SystemException;


    /**
     * Retrieves the total balance transferred from a particular source subscription to
     * any destination within the current month, filtered by bank type. This method uses
     * the provided start and end dates to determine the monthly period.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @param startDate The starting date of the month in 'YYYY-MM-DD' format.
     * @param endDate The ending date of the month in 'YYYY-MM-DD' format.
     * @return The total balance transferred as a double for the current
     *         month. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getTotalBalanceTransferredThisMonth(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws SystemException;


    /**
     * Computes the total balance that has been transferred from a given source
     * subscription to any destination on the current date, categorized by the bank type
     * index.
     *
     * @param sourceSubIndex The index of the source subscription.
     * @param bankTypeIndex The index representing the bank type.
     * @return The total balance transferred as a double for the current date.
     * @throws SystemException If there is a failure in the underlying system or
     *             database. @AIGeneratedComment.
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getTotalBalanceTransferredToday(long sourceSubIndex, long bankTypeIndex) throws SystemException;


    /**
     * Updates the credit transfer history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect CreditTransferHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param creditTransferHistory the credit transfer history
     * @return the credit transfer history that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public CreditTransferHistory updateCreditTransferHistory(CreditTransferHistory creditTransferHistory);
}