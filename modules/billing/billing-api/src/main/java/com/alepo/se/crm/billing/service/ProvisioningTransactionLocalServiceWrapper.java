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
package com.alepo.se.crm.billing.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link ProvisioningTransactionLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransactionLocalService
 * @generated
 */
public class ProvisioningTransactionLocalServiceWrapper
        implements
            ProvisioningTransactionLocalService,
            ServiceWrapper<ProvisioningTransactionLocalService>
{

    public ProvisioningTransactionLocalServiceWrapper(ProvisioningTransactionLocalService provisioningTransactionLocalService)
    {
        _provisioningTransactionLocalService = provisioningTransactionLocalService;
    }


    /**
     * Adds the provisioning transaction to the database. Also notifies the appropriate
     * model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTransaction the provisioning transaction
     * @return the provisioning transaction that was added
     */
    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction addProvisioningTransaction(
            com.alepo.se.crm.billing.model.ProvisioningTransaction provisioningTransaction)
    {
        return _provisioningTransactionLocalService.addProvisioningTransaction(provisioningTransaction);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTransactionLocalService.createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning transaction with the primary key. Does not add the
     * provisioning transaction to the database.
     *
     * @param provisioningTransactionIndex the primary key for the new provisioning
     *            transaction
     * @return the new provisioning transaction
     */
    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction createProvisioningTransaction(long provisioningTransactionIndex)
    {
        return _provisioningTransactionLocalService.createProvisioningTransaction(provisioningTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTransactionLocalService.deletePersistedModel(persistedModel);
    }


    /**
     * Deletes the provisioning transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction that was removed
     * @throws PortalException if a provisioning transaction with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction deleteProvisioningTransaction(long provisioningTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTransactionLocalService.deleteProvisioningTransaction(provisioningTransactionIndex);
    }


    /**
     * Deletes the provisioning transaction from the database. Also notifies the
     * appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTransaction the provisioning transaction
     * @return the provisioning transaction that was removed
     */
    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction deleteProvisioningTransaction(
            com.alepo.se.crm.billing.model.ProvisioningTransaction provisioningTransaction)
    {
        return _provisioningTransactionLocalService.deleteProvisioningTransaction(provisioningTransaction);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _provisioningTransactionLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _provisioningTransactionLocalService.dynamicQuery();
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
        return _provisioningTransactionLocalService.dynamicQuery(dynamicQuery);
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
     * <code>com.alepo.se.crm.billing.model.impl.ProvisioningTransactionModelImpl</code>.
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
        return _provisioningTransactionLocalService.dynamicQuery(dynamicQuery, start, end);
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
     * <code>com.alepo.se.crm.billing.model.impl.ProvisioningTransactionModelImpl</code>.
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
        return _provisioningTransactionLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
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
        return _provisioningTransactionLocalService.dynamicQueryCount(dynamicQuery);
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
        return _provisioningTransactionLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction fetchProvisioningTransaction(long provisioningTransactionIndex)
    {
        return _provisioningTransactionLocalService.fetchProvisioningTransaction(provisioningTransactionIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _provisioningTransactionLocalService.getActionableDynamicQuery();
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _provisioningTransactionLocalService.getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _provisioningTransactionLocalService.getOSGiServiceIdentifier();
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTransactionLocalService.getPersistedModel(primaryKeyObj);
    }


    /**
     * Returns the provisioning transaction with the primary key.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws PortalException if a provisioning transaction with the primary key could
     *             not be found
     */
    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction getProvisioningTransaction(long provisioningTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _provisioningTransactionLocalService.getProvisioningTransaction(provisioningTransactionIndex);
    }


    /**
     * Returns a range of all the provisioning transactions.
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
     * <code>com.alepo.se.crm.billing.model.impl.ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of provisioning transactions
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.ProvisioningTransaction> getProvisioningTransactions(int start, int end)
    {
        return _provisioningTransactionLocalService.getProvisioningTransactions(start, end);
    }


    /**
     * Returns the number of provisioning transactions.
     *
     * @return the number of provisioning transactions
     */
    @Override
    public int getProvisioningTransactionsCount()
    {
        return _provisioningTransactionLocalService.getProvisioningTransactionsCount();
    }


    /**
     * Returns the list of provisioning transaction from provisioning transaction table on
     * the basis of an invoice Number. Returns null if no provisioning transactions exist
     * against the invoice number.
     *
     * @param invoiceNo the invoice no
     * @return the provisioning transactions with bill index
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.billing.model.ProvisioningTransaction> getProvisioningTransactionsWithBillIndex(Long invoiceNo)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _provisioningTransactionLocalService.getProvisioningTransactionsWithBillIndex(invoiceNo);
    }


    /**
     * Updates the provisioning transaction in the database or adds it if it does not yet
     * exist. Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect ProvisioningTransactionLocalServiceImpl for
     * overloaded versions of the method. If provided, use these entry points to the API,
     * as the implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param provisioningTransaction the provisioning transaction
     * @return the provisioning transaction that was updated
     */
    @Override
    public com.alepo.se.crm.billing.model.ProvisioningTransaction updateProvisioningTransaction(
            com.alepo.se.crm.billing.model.ProvisioningTransaction provisioningTransaction)
    {
        return _provisioningTransactionLocalService.updateProvisioningTransaction(provisioningTransaction);
    }


    @Override
    public ProvisioningTransactionLocalService getWrappedService()
    {
        return _provisioningTransactionLocalService;
    }


    @Override
    public void setWrappedService(ProvisioningTransactionLocalService provisioningTransactionLocalService)
    {
        _provisioningTransactionLocalService = provisioningTransactionLocalService;
    }

    private ProvisioningTransactionLocalService _provisioningTransactionLocalService;
}