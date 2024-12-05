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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the provisioning transaction service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ProvisioningTransactionUtil
 * @generated
 */
@ProviderType
public interface ProvisioningTransactionPersistence extends BasePersistence<ProvisioningTransaction>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * ProvisioningTransactionUtil} to access the provisioning transaction persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the provisioning transactions where billIndex = &#63; and companyId =
     * &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @return the matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId);


    /**
     * Returns a range of all the provisioning transactions where billIndex = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning transactions where billIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning transactions where billIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public ProvisioningTransaction findByBillIndex_First(long billIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException;


    /**
     * Returns the first provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public ProvisioningTransaction fetchByBillIndex_First(long billIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns the last provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public ProvisioningTransaction findByBillIndex_Last(long billIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException;


    /**
     * Returns the last provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public ProvisioningTransaction fetchByBillIndex_Last(long billIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns the provisioning transactions before and after the current provisioning
     * transaction in the ordered set where billIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionIndex the primary key of the current provisioning
     *            transaction
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public ProvisioningTransaction[] findByBillIndex_PrevAndNext(long provisioningTransactionIndex, long billIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException;


    /**
     * Removes all the provisioning transactions where billIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     */
    public void removeByBillIndex(long billIndex, long companyId);


    /**
     * Returns the number of provisioning transactions where billIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @return the number of matching provisioning transactions
     */
    public int countByBillIndex(long billIndex, long companyId);


    /**
     * Returns all the provisioning transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByCompanyId(long companyId);


    /**
     * Returns a range of all the provisioning transactions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the provisioning transactions where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning transactions where companyId =
     * &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public ProvisioningTransaction findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException;


    /**
     * Returns the first provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public ProvisioningTransaction fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns the last provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    public ProvisioningTransaction findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException;


    /**
     * Returns the last provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    public ProvisioningTransaction fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns the provisioning transactions before and after the current provisioning
     * transaction in the ordered set where companyId = &#63;.
     *
     * @param provisioningTransactionIndex the primary key of the current provisioning
     *            transaction
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public ProvisioningTransaction[] findByCompanyId_PrevAndNext(long provisioningTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException;


    /**
     * Removes all the provisioning transactions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of provisioning transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning transactions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the provisioning transaction in the entity cache if it is enabled.
     *
     * @param provisioningTransaction the provisioning transaction
     */
    public void cacheResult(ProvisioningTransaction provisioningTransaction);


    /**
     * Caches the provisioning transactions in the entity cache if it is enabled.
     *
     * @param provisioningTransactions the provisioning transactions
     */
    public void cacheResult(java.util.List<ProvisioningTransaction> provisioningTransactions);


    /**
     * Creates a new provisioning transaction with the primary key. Does not add the
     * provisioning transaction to the database.
     *
     * @param provisioningTransactionIndex the primary key for the new provisioning
     *            transaction
     * @return the new provisioning transaction
     */
    public ProvisioningTransaction create(long provisioningTransactionIndex);


    /**
     * Removes the provisioning transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction that was removed
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public ProvisioningTransaction remove(long provisioningTransactionIndex) throws NoSuchProvisioningTransactionException;


    public ProvisioningTransaction updateImpl(ProvisioningTransaction provisioningTransaction);


    /**
     * Returns the provisioning transaction with the primary key or throws a
     * <code>NoSuchProvisioningTransactionException</code> if it could not be found.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    public ProvisioningTransaction findByPrimaryKey(long provisioningTransactionIndex) throws NoSuchProvisioningTransactionException;


    /**
     * Returns the provisioning transaction with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction, or <code>null</code> if a provisioning
     *         transaction with the primary key could not be found
     */
    public ProvisioningTransaction fetchByPrimaryKey(long provisioningTransactionIndex);


    /**
     * Returns all the provisioning transactions.
     *
     * @return the provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findAll();


    /**
     * Returns a range of all the provisioning transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findAll(int start, int end);


    /**
     * Returns an ordered range of all the provisioning transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator);


    /**
     * Returns an ordered range of all the provisioning transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning transactions
     */
    public java.util.List<ProvisioningTransaction> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the provisioning transactions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of provisioning transactions.
     *
     * @return the number of provisioning transactions
     */
    public int countAll();
}