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
 * Provides a wrapper for {@link CreditTransferHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferHistoryLocalService
 * @generated
 */
public class CreditTransferHistoryLocalServiceWrapper implements CreditTransferHistoryLocalService, ServiceWrapper<CreditTransferHistoryLocalService>
{

    public CreditTransferHistoryLocalServiceWrapper(CreditTransferHistoryLocalService creditTransferHistoryLocalService)
    {
        _creditTransferHistoryLocalService = creditTransferHistoryLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory addCreditTransferHistory(
            com.alepo.se.crm.subscriber.model.CreditTransferHistory creditTransferHistory)
    {
        return _creditTransferHistoryLocalService.addCreditTransferHistory(creditTransferHistory);
    }


    /**
     * Creates a new credit transfer history with the primary key. Does not add the credit
     * transfer history to the database.
     *
     * @param historyIndex the primary key for the new credit transfer history
     * @return the new credit transfer history
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory createCreditTransferHistory(long historyIndex)
    {
        return _creditTransferHistoryLocalService.createCreditTransferHistory(historyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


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
    @Override
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments) throws com.liferay.portal.kernel.exception.SystemException
    {
        _creditTransferHistoryLocalService.createTransferHistory(sourceSubIndex, destSubIndex, bankTypeIndex, valueTransfered, remark, comments);
    }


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
    @Override
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance) throws com.liferay.portal.kernel.exception.SystemException
    {
        _creditTransferHistoryLocalService.createTransferHistory(sourceSubIndex, destSubIndex, bankTypeIndex, valueTransfered, remark, comments,
                transferFee, dataAllowance);
    }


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
    @Override
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance, String gifterSubscriptionIdentifier, String gifteeSubscriptionIdentifier)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        _creditTransferHistoryLocalService.createTransferHistory(sourceSubIndex, destSubIndex, bankTypeIndex, valueTransfered, remark, comments,
                transferFee, dataAllowance, gifterSubscriptionIdentifier, gifteeSubscriptionIdentifier);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory deleteCreditTransferHistory(
            com.alepo.se.crm.subscriber.model.CreditTransferHistory creditTransferHistory)
    {
        return _creditTransferHistoryLocalService.deleteCreditTransferHistory(creditTransferHistory);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory deleteCreditTransferHistory(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferHistoryLocalService.deleteCreditTransferHistory(historyIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _creditTransferHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _creditTransferHistoryLocalService.dynamicQuery();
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
        return _creditTransferHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.subscriber.model.impl.CreditTransferHistoryModelImpl</code>.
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
        return _creditTransferHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _creditTransferHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _creditTransferHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _creditTransferHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory fetchCreditTransferHistory(long historyIndex)
    {
        return _creditTransferHistoryLocalService.fetchCreditTransferHistory(historyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _creditTransferHistoryLocalService.getActionableDynamicQuery();
    }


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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.CreditTransferHistory> getCreditTransferHistories(int start, int end)
    {
        return _creditTransferHistoryLocalService.getCreditTransferHistories(start, end);
    }


    /**
     * Returns the number of credit transfer histories.
     *
     * @return the number of credit transfer histories
     */
    @Override
    public int getCreditTransferHistoriesCount()
    {
        return _creditTransferHistoryLocalService.getCreditTransferHistoriesCount();
    }


    /**
     * Returns the credit transfer history with the primary key.
     *
     * @param historyIndex the primary key of the credit transfer history
     * @return the credit transfer history
     * @throws PortalException if a credit transfer history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory getCreditTransferHistory(long historyIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferHistoryLocalService.getCreditTransferHistory(historyIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _creditTransferHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _creditTransferHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _creditTransferHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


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
    @Override
    public double getTotalBalanceTransferredThisBillingCycle(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferHistoryLocalService.getTotalBalanceTransferredThisBillingCycle(sourceSubIndex, bankTypeIndex, startDate, endDate);
    }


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
    @Override
    public double getTotalBalanceTransferredThisMonth(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferHistoryLocalService.getTotalBalanceTransferredThisMonth(sourceSubIndex, bankTypeIndex, startDate, endDate);
    }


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
    @Override
    public double getTotalBalanceTransferredToday(long sourceSubIndex, long bankTypeIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferHistoryLocalService.getTotalBalanceTransferredToday(sourceSubIndex, bankTypeIndex);
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.CreditTransferHistory updateCreditTransferHistory(
            com.alepo.se.crm.subscriber.model.CreditTransferHistory creditTransferHistory)
    {
        return _creditTransferHistoryLocalService.updateCreditTransferHistory(creditTransferHistory);
    }


    @Override
    public CreditTransferHistoryLocalService getWrappedService()
    {
        return _creditTransferHistoryLocalService;
    }


    @Override
    public void setWrappedService(CreditTransferHistoryLocalService creditTransferHistoryLocalService)
    {
        _creditTransferHistoryLocalService = creditTransferHistoryLocalService;
    }

    private CreditTransferHistoryLocalService _creditTransferHistoryLocalService;
}