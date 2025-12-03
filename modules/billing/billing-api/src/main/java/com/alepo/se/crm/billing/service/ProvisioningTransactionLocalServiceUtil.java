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

import com.alepo.se.crm.billing.model.ProvisioningTransaction;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for ProvisioningTransaction. This utility wraps
 * <code>com.alepo.se.crm.billing.service.impl.ProvisioningTransactionLocalServiceImpl</code>
 * and is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransactionLocalService
 * @generated
 */
public class ProvisioningTransactionLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.ProvisioningTransactionLocalServiceImpl
     * </code> and rerun ServiceBuilder to regenerate this class.
     */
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
    public static ProvisioningTransaction addProvisioningTransaction(ProvisioningTransaction provisioningTransaction)
    {
        return getService().addProvisioningTransaction(provisioningTransaction);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    /**
     * Creates a new provisioning transaction with the primary key. Does not add the
     * provisioning transaction to the database.
     *
     * @param provisioningTransactionIndex the primary key for the new provisioning
     *            transaction
     * @return the new provisioning transaction
     */
    public static ProvisioningTransaction createProvisioningTransaction(long provisioningTransactionIndex)
    {
        return getService().createProvisioningTransaction(provisioningTransactionIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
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
    public static ProvisioningTransaction deleteProvisioningTransaction(long provisioningTransactionIndex) throws PortalException
    {
        return getService().deleteProvisioningTransaction(provisioningTransactionIndex);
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
    public static ProvisioningTransaction deleteProvisioningTransaction(ProvisioningTransaction provisioningTransaction)
    {
        return getService().deleteProvisioningTransaction(provisioningTransaction);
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
     * <code>com.alepo.se.crm.billing.model.impl.ProvisioningTransactionModelImpl</code>.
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


    public static ProvisioningTransaction fetchProvisioningTransaction(long provisioningTransactionIndex)
    {
        return getService().fetchProvisioningTransaction(provisioningTransactionIndex);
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
     * Returns the provisioning transaction with the primary key.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws PortalException if a provisioning transaction with the primary key could
     *             not be found
     */
    public static ProvisioningTransaction getProvisioningTransaction(long provisioningTransactionIndex) throws PortalException
    {
        return getService().getProvisioningTransaction(provisioningTransactionIndex);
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
    public static List<ProvisioningTransaction> getProvisioningTransactions(int start, int end)
    {
        return getService().getProvisioningTransactions(start, end);
    }


    /**
     * Returns the number of provisioning transactions.
     *
     * @return the number of provisioning transactions
     */
    public static int getProvisioningTransactionsCount()
    {
        return getService().getProvisioningTransactionsCount();
    }


    /**
     * Retrieves a list of ProvisioningTransaction objects associated with a given invoice
     * number. This method is used to fetch transactions that are linked to a specific
     * billing cycle.
     *
     * @param invoiceNo The invoice number used to identify the billing cycle.
     * @return A List of ProvisioningTransaction objects associated with the provided
     *         invoice number.
     * @throws SystemException if there is a system-level error.
     * @throws AlepoRollBackException if there is a rollback condition
     *             encountered. @AIGeneratedComment.
     */
    public static List<ProvisioningTransaction> getProvisioningTransactionsWithBillIndex(Long invoiceNo)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getProvisioningTransactionsWithBillIndex(invoiceNo);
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
    public static ProvisioningTransaction updateProvisioningTransaction(ProvisioningTransaction provisioningTransaction)
    {
        return getService().updateProvisioningTransaction(provisioningTransaction);
    }


    public static ProvisioningTransactionLocalService getService()
    {
        return _service;
    }

    private static volatile ProvisioningTransactionLocalService _service;
}