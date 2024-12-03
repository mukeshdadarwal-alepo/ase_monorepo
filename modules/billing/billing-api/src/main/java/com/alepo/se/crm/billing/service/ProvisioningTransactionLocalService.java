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
import com.alepo.se.crm.billing.model.ProvisioningTransaction;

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
 * Provides the local service interface for ProvisioningTransaction. Methods of this
 * service will not have security checks based on the propagated JAAS credentials because
 * this service can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransactionLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class, AlepoRollBackException.class})
public interface ProvisioningTransactionLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.billing.service.impl.ProvisioningTransactionLocalServiceImpl
     * </code> and rerun ServiceBuilder to automatically copy the method declarations to
     * this interface. Consume the provisioning transaction local service via injection or
     * a <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * ProvisioningTransactionLocalServiceUtil} if injection and service tracking are not
     * available.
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
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningTransaction addProvisioningTransaction(ProvisioningTransaction provisioningTransaction);


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    /**
     * Creates a new provisioning transaction with the primary key. Does not add the
     * provisioning transaction to the database.
     *
     * @param provisioningTransactionIndex the primary key for the new provisioning
     *            transaction
     * @return the new provisioning transaction
     */
    @Transactional(enabled = false)
    public ProvisioningTransaction createProvisioningTransaction(long provisioningTransactionIndex);


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningTransaction deleteProvisioningTransaction(long provisioningTransactionIndex) throws PortalException;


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
    @Indexable(type = IndexableType.DELETE)
    public ProvisioningTransaction deleteProvisioningTransaction(ProvisioningTransaction provisioningTransaction);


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
     * <code>com.alepo.se.crm.billing.model.impl.ProvisioningTransactionModelImpl</code>.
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
    public ProvisioningTransaction fetchProvisioningTransaction(long provisioningTransactionIndex);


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
     * Returns the provisioning transaction with the primary key.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws PortalException if a provisioning transaction with the primary key could
     *             not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ProvisioningTransaction getProvisioningTransaction(long provisioningTransactionIndex) throws PortalException;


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTransaction> getProvisioningTransactions(int start, int end);


    /**
     * Returns the number of provisioning transactions.
     *
     * @return the number of provisioning transactions
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getProvisioningTransactionsCount();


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
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<ProvisioningTransaction> getProvisioningTransactionsWithBillIndex(Long invoiceNo) throws AlepoRollBackException, SystemException;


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
    @Indexable(type = IndexableType.REINDEX)
    public ProvisioningTransaction updateProvisioningTransaction(ProvisioningTransaction provisioningTransaction);
}