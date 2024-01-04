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
package com.alepo.se.crm.inventory.service;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link AirtimeTransactionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransactionLocalService
 * @generated
 */
public class AirtimeTransactionLocalServiceWrapper implements AirtimeTransactionLocalService, ServiceWrapper<AirtimeTransactionLocalService>
{

    public AirtimeTransactionLocalServiceWrapper(AirtimeTransactionLocalService airtimeTransactionLocalService)
    {
        _airtimeTransactionLocalService = airtimeTransactionLocalService;
    }


    /**
     * Adds the airtime transaction to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransaction the airtime transaction
     * @return the airtime transaction that was added
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction addAirtimeTransaction(
            com.alepo.se.crm.inventory.model.AirtimeTransaction airtimeTransaction)
    {
        return _airtimeTransactionLocalService.addAirtimeTransaction(airtimeTransaction);
    }


    /**
     * Creates a new airtime transaction with the primary key. Does not add the airtime
     * transaction to the database.
     *
     * @param airtimeTransactionIndex the primary key for the new airtime transaction
     * @return the new airtime transaction
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction createAirtimeTransaction(long airtimeTransactionIndex)
    {
        return _airtimeTransactionLocalService.createAirtimeTransaction(airtimeTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransactionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Deletes the airtime transaction from the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransaction the airtime transaction
     * @return the airtime transaction that was removed
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction deleteAirtimeTransaction(
            com.alepo.se.crm.inventory.model.AirtimeTransaction airtimeTransaction)
    {
        return _airtimeTransactionLocalService.deleteAirtimeTransaction(airtimeTransaction);
    }


    /**
     * Deletes the airtime transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction that was removed
     * @throws PortalException if a airtime transaction with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction deleteAirtimeTransaction(long airtimeTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransactionLocalService.deleteAirtimeTransaction(airtimeTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransactionLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _airtimeTransactionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _airtimeTransactionLocalService.dynamicQuery();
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
        return _airtimeTransactionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeTransactionModelImpl</code>.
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
        return _airtimeTransactionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeTransactionModelImpl</code>.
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
        return _airtimeTransactionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _airtimeTransactionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _airtimeTransactionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction fetchAirtimeTransaction(long airtimeTransactionIndex)
    {
        return _airtimeTransactionLocalService.fetchAirtimeTransaction(airtimeTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _airtimeTransactionLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the airtime transaction with the primary key.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction
     * @throws PortalException if a airtime transaction with the primary key could not be
     *             found
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction getAirtimeTransaction(long airtimeTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransactionLocalService.getAirtimeTransaction(airtimeTransactionIndex);
    }


    /**
     * Returns a range of all the airtime transactions.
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
     * <code>com.alepo.se.crm.inventory.model.impl.AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @return the range of airtime transactions
     */
    @Override
    public java.util.List<com.alepo.se.crm.inventory.model.AirtimeTransaction> getAirtimeTransactions(int start, int end)
    {
        return _airtimeTransactionLocalService.getAirtimeTransactions(start, end);
    }


    /**
     * Returns the number of airtime transactions.
     *
     * @return the number of airtime transactions
     */
    @Override
    public int getAirtimeTransactionsCount()
    {
        return _airtimeTransactionLocalService.getAirtimeTransactionsCount();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _airtimeTransactionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _airtimeTransactionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _airtimeTransactionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Updates the airtime transaction in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect AirtimeTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param airtimeTransaction the airtime transaction
     * @return the airtime transaction that was updated
     */
    @Override
    public com.alepo.se.crm.inventory.model.AirtimeTransaction updateAirtimeTransaction(
            com.alepo.se.crm.inventory.model.AirtimeTransaction airtimeTransaction)
    {
        return _airtimeTransactionLocalService.updateAirtimeTransaction(airtimeTransaction);
    }


    @Override
    public AirtimeTransactionLocalService getWrappedService()
    {
        return _airtimeTransactionLocalService;
    }


    @Override
    public void setWrappedService(AirtimeTransactionLocalService airtimeTransactionLocalService)
    {
        _airtimeTransactionLocalService = airtimeTransactionLocalService;
    }

    private AirtimeTransactionLocalService _airtimeTransactionLocalService;
}