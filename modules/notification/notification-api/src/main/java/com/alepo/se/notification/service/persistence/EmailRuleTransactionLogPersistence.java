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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.exception.NoSuchEmailRuleTransactionLogException;
import com.alepo.se.notification.model.EmailRuleTransactionLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the email rule transaction log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleTransactionLogUtil
 * @generated
 */
@ProviderType
public interface EmailRuleTransactionLogPersistence extends BasePersistence<EmailRuleTransactionLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * EmailRuleTransactionLogUtil} to access the email rule transaction log persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the email rule transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the email rule transaction logs where companyId = &#63;.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @return the range of matching email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the email rule transaction logs where companyId =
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator);


    /**
     * Returns an ordered range of all the email rule transaction logs where companyId =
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a matching email rule transaction
     *             log could not be found
     */
    public EmailRuleTransactionLog findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator)
            throws NoSuchEmailRuleTransactionLogException;


    /**
     * Returns the first email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule transaction log, or <code>null</code> if a
     *         matching email rule transaction log could not be found
     */
    public EmailRuleTransactionLog fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator);


    /**
     * Returns the last email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a matching email rule transaction
     *             log could not be found
     */
    public EmailRuleTransactionLog findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator)
            throws NoSuchEmailRuleTransactionLogException;


    /**
     * Returns the last email rule transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule transaction log, or <code>null</code> if a
     *         matching email rule transaction log could not be found
     */
    public EmailRuleTransactionLog fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator);


    /**
     * Returns the email rule transaction logs before and after the current email rule
     * transaction log in the ordered set where companyId = &#63;.
     *
     * @param emailRuleTransactionLogIndex the primary key of the current email rule
     *            transaction log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    public EmailRuleTransactionLog[] findByCompanyId_PrevAndNext(long emailRuleTransactionLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator)
            throws NoSuchEmailRuleTransactionLogException;


    /**
     * Removes all the email rule transaction logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of email rule transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rule transaction logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the email rule transaction log in the entity cache if it is enabled.
     *
     * @param emailRuleTransactionLog the email rule transaction log
     */
    public void cacheResult(EmailRuleTransactionLog emailRuleTransactionLog);


    /**
     * Caches the email rule transaction logs in the entity cache if it is enabled.
     *
     * @param emailRuleTransactionLogs the email rule transaction logs
     */
    public void cacheResult(java.util.List<EmailRuleTransactionLog> emailRuleTransactionLogs);


    /**
     * Creates a new email rule transaction log with the primary key. Does not add the
     * email rule transaction log to the database.
     *
     * @param emailRuleTransactionLogIndex the primary key for the new email rule
     *            transaction log
     * @return the new email rule transaction log
     */
    public EmailRuleTransactionLog create(long emailRuleTransactionLogIndex);


    /**
     * Removes the email rule transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log that was removed
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    public EmailRuleTransactionLog remove(long emailRuleTransactionLogIndex) throws NoSuchEmailRuleTransactionLogException;


    public EmailRuleTransactionLog updateImpl(EmailRuleTransactionLog emailRuleTransactionLog);


    /**
     * Returns the email rule transaction log with the primary key or throws a
     * <code>NoSuchEmailRuleTransactionLogException</code> if it could not be found.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log
     * @throws NoSuchEmailRuleTransactionLogException if a email rule transaction log with
     *             the primary key could not be found
     */
    public EmailRuleTransactionLog findByPrimaryKey(long emailRuleTransactionLogIndex) throws NoSuchEmailRuleTransactionLogException;


    /**
     * Returns the email rule transaction log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param emailRuleTransactionLogIndex the primary key of the email rule transaction
     *            log
     * @return the email rule transaction log, or <code>null</code> if a email rule
     *         transaction log with the primary key could not be found
     */
    public EmailRuleTransactionLog fetchByPrimaryKey(long emailRuleTransactionLogIndex);


    /**
     * Returns all the email rule transaction logs.
     *
     * @return the email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findAll();


    /**
     * Returns a range of all the email rule transaction logs.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @return the range of email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the email rule transaction logs.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator);


    /**
     * Returns an ordered range of all the email rule transaction logs.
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
     * <code>EmailRuleTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule transaction logs
     * @param end the upper bound of the range of email rule transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rule transaction logs
     */
    public java.util.List<EmailRuleTransactionLog> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleTransactionLog> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the email rule transaction logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of email rule transaction logs.
     *
     * @return the number of email rule transaction logs
     */
    public int countAll();
}