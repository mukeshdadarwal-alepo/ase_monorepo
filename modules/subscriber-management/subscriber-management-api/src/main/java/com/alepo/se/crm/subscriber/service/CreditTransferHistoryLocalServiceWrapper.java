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


    @Override
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments) throws com.liferay.portal.kernel.exception.SystemException
    {
        _creditTransferHistoryLocalService.createTransferHistory(sourceSubIndex, destSubIndex, bankTypeIndex, valueTransfered, remark, comments);
    }


    @Override
    public void createTransferHistory(long sourceSubIndex, long destSubIndex, long bankTypeIndex, double valueTransfered, String remark,
            String comments, double transferFee, double dataAllowance) throws com.liferay.portal.kernel.exception.SystemException
    {
        _creditTransferHistoryLocalService.createTransferHistory(sourceSubIndex, destSubIndex, bankTypeIndex, valueTransfered, remark, comments,
                transferFee, dataAllowance);
    }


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


    @Override
    public double getTotalBalanceTransferredThisBillingCycle(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferHistoryLocalService.getTotalBalanceTransferredThisBillingCycle(sourceSubIndex, bankTypeIndex, startDate, endDate);
    }


    @Override
    public double getTotalBalanceTransferredThisMonth(long sourceSubIndex, long bankTypeIndex, String startDate, String endDate)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _creditTransferHistoryLocalService.getTotalBalanceTransferredThisMonth(sourceSubIndex, bankTypeIndex, startDate, endDate);
    }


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