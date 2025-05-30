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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the credit line statement service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementUtil
 * @generated
 */
@ProviderType
public interface CreditLineStatementPersistence extends BasePersistence<CreditLineStatement>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CreditLineStatementUtil} to access the credit line statement persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the credit line statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit line statements
     */
    public java.util.List<CreditLineStatement> findByCompanyId(long companyId);


    /**
     * Returns a range of all the credit line statements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @return the range of matching credit line statements
     */
    public java.util.List<CreditLineStatement> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the credit line statements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit line statements
     */
    public java.util.List<CreditLineStatement> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator);


    /**
     * Returns an ordered range of all the credit line statements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit line statements
     */
    public java.util.List<CreditLineStatement> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit line statement
     * @throws NoSuchCreditLineStatementException if a matching credit line statement
     *             could not be found
     */
    public CreditLineStatement findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator) throws NoSuchCreditLineStatementException;


    /**
     * Returns the first credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit line statement, or <code>null</code> if a
     *         matching credit line statement could not be found
     */
    public CreditLineStatement fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator);


    /**
     * Returns the last credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit line statement
     * @throws NoSuchCreditLineStatementException if a matching credit line statement
     *             could not be found
     */
    public CreditLineStatement findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator) throws NoSuchCreditLineStatementException;


    /**
     * Returns the last credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit line statement, or <code>null</code> if a matching
     *         credit line statement could not be found
     */
    public CreditLineStatement fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator);


    /**
     * Returns the credit line statements before and after the current credit line
     * statement in the ordered set where companyId = &#63;.
     *
     * @param statementIndex the primary key of the current credit line statement
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit line statement
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    public CreditLineStatement[] findByCompanyId_PrevAndNext(long statementIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator) throws NoSuchCreditLineStatementException;


    /**
     * Removes all the credit line statements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of credit line statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit line statements
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the credit line statement in the entity cache if it is enabled.
     *
     * @param creditLineStatement the credit line statement
     */
    public void cacheResult(CreditLineStatement creditLineStatement);


    /**
     * Caches the credit line statements in the entity cache if it is enabled.
     *
     * @param creditLineStatements the credit line statements
     */
    public void cacheResult(java.util.List<CreditLineStatement> creditLineStatements);


    /**
     * Creates a new credit line statement with the primary key. Does not add the credit
     * line statement to the database.
     *
     * @param statementIndex the primary key for the new credit line statement
     * @return the new credit line statement
     */
    public CreditLineStatement create(long statementIndex);


    /**
     * Removes the credit line statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement that was removed
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    public CreditLineStatement remove(long statementIndex) throws NoSuchCreditLineStatementException;


    public CreditLineStatement updateImpl(CreditLineStatement creditLineStatement);


    /**
     * Returns the credit line statement with the primary key or throws a
     * <code>NoSuchCreditLineStatementException</code> if it could not be found.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    public CreditLineStatement findByPrimaryKey(long statementIndex) throws NoSuchCreditLineStatementException;


    /**
     * Returns the credit line statement with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement, or <code>null</code> if a credit line statement
     *         with the primary key could not be found
     */
    public CreditLineStatement fetchByPrimaryKey(long statementIndex);


    /**
     * Returns all the credit line statements.
     *
     * @return the credit line statements
     */
    public java.util.List<CreditLineStatement> findAll();


    /**
     * Returns a range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @return the range of credit line statements
     */
    public java.util.List<CreditLineStatement> findAll(int start, int end);


    /**
     * Returns an ordered range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit line statements
     */
    public java.util.List<CreditLineStatement> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator);


    /**
     * Returns an ordered range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit line statements
     */
    public java.util.List<CreditLineStatement> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditLineStatement> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the credit line statements from the database.
     */
    public void removeAll();


    /**
     * Returns the number of credit line statements.
     *
     * @return the number of credit line statements
     */
    public int countAll();
}