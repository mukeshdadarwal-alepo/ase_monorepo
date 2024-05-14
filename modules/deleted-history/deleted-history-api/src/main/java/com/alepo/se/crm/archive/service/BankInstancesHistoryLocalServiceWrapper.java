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
package com.alepo.se.crm.archive.service;

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BankInstancesHistoryLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesHistoryLocalService
 * @generated
 */
public class BankInstancesHistoryLocalServiceWrapper implements BankInstancesHistoryLocalService, ServiceWrapper<BankInstancesHistoryLocalService>
{

    public BankInstancesHistoryLocalServiceWrapper(BankInstancesHistoryLocalService bankInstancesHistoryLocalService)
    {
        _bankInstancesHistoryLocalService = bankInstancesHistoryLocalService;
    }


    /**
     * Adds the bank instances history to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstancesHistory the bank instances history
     * @return the bank instances history that was added
     */
    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory addBankInstancesHistory(
            com.alepo.se.crm.archive.model.BankInstancesHistory bankInstancesHistory)
    {
        return _bankInstancesHistoryLocalService.addBankInstancesHistory(bankInstancesHistory);
    }


    /**
     * Creates a new bank instances history with the primary key. Does not add the bank
     * instances history to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances history
     * @return the new bank instances history
     */
    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory createBankInstancesHistory(long bankInstanceIndex)
    {
        return _bankInstancesHistoryLocalService.createBankInstancesHistory(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesHistoryLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the bank instances history from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstancesHistory the bank instances history
     * @return the bank instances history that was removed
     */
    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory deleteBankInstancesHistory(
            com.alepo.se.crm.archive.model.BankInstancesHistory bankInstancesHistory)
    {
        return _bankInstancesHistoryLocalService.deleteBankInstancesHistory(bankInstancesHistory);
    }


    /**
     * Deletes the bank instances history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history that was removed
     * @throws PortalException if a bank instances history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory deleteBankInstancesHistory(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesHistoryLocalService.deleteBankInstancesHistory(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesHistoryLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _bankInstancesHistoryLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _bankInstancesHistoryLocalService.dynamicQuery();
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
        return _bankInstancesHistoryLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.archive.model.impl.BankInstancesHistoryModelImpl</code>.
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
        return _bankInstancesHistoryLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.archive.model.impl.BankInstancesHistoryModelImpl</code>.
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
        return _bankInstancesHistoryLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _bankInstancesHistoryLocalService.dynamicQueryCount(dynamicQuery);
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
        return _bankInstancesHistoryLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory fetchBankInstancesHistory(long bankInstanceIndex)
    {
        return _bankInstancesHistoryLocalService.fetchBankInstancesHistory(bankInstanceIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _bankInstancesHistoryLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns a range of all the bank instances histories.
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
     * <code>com.alepo.se.crm.archive.model.impl.BankInstancesHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instances histories
     * @param end the upper bound of the range of bank instances histories (not inclusive)
     * @return the range of bank instances histories
     */
    @Override
    public java.util.List<com.alepo.se.crm.archive.model.BankInstancesHistory> getBankInstancesHistories(int start, int end)
    {
        return _bankInstancesHistoryLocalService.getBankInstancesHistories(start, end);
    }


    /**
     * Returns the number of bank instances histories.
     *
     * @return the number of bank instances histories
     */
    @Override
    public int getBankInstancesHistoriesCount()
    {
        return _bankInstancesHistoryLocalService.getBankInstancesHistoriesCount();
    }


    /**
     * Returns the bank instances history with the primary key.
     *
     * @param bankInstanceIndex the primary key of the bank instances history
     * @return the bank instances history
     * @throws PortalException if a bank instances history with the primary key could not
     *             be found
     */
    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory getBankInstancesHistory(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesHistoryLocalService.getBankInstancesHistory(bankInstanceIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _bankInstancesHistoryLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _bankInstancesHistoryLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesHistoryLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the bank instances history in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesHistoryLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstancesHistory the bank instances history
     * @return the bank instances history that was updated
     */
    @Override
    public com.alepo.se.crm.archive.model.BankInstancesHistory updateBankInstancesHistory(
            com.alepo.se.crm.archive.model.BankInstancesHistory bankInstancesHistory)
    {
        return _bankInstancesHistoryLocalService.updateBankInstancesHistory(bankInstancesHistory);
    }


    @Override
    public BankInstancesHistoryLocalService getWrappedService()
    {
        return _bankInstancesHistoryLocalService;
    }


    @Override
    public void setWrappedService(BankInstancesHistoryLocalService bankInstancesHistoryLocalService)
    {
        _bankInstancesHistoryLocalService = bankInstancesHistoryLocalService;
    }

    private BankInstancesHistoryLocalService _bankInstancesHistoryLocalService;
}