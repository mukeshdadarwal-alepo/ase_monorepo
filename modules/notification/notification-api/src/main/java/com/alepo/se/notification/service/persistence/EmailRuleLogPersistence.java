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

import com.alepo.se.notification.exception.NoSuchEmailRuleLogException;
import com.alepo.se.notification.model.EmailRuleLog;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the email rule log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleLogUtil
 * @generated
 */
@ProviderType
public interface EmailRuleLogPersistence extends BasePersistence<EmailRuleLog>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * EmailRuleLogUtil} to access the email rule log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the email rule logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rule logs
     */
    public java.util.List<EmailRuleLog> findByCompanyId(long companyId);


    /**
     * Returns a range of all the email rule logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @return the range of matching email rule logs
     */
    public java.util.List<EmailRuleLog> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the email rule logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching email rule logs
     */
    public java.util.List<EmailRuleLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator);


    /**
     * Returns an ordered range of all the email rule logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching email rule logs
     */
    public java.util.List<EmailRuleLog> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule log
     * @throws NoSuchEmailRuleLogException if a matching email rule log could not be found
     */
    public EmailRuleLog findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator)
            throws NoSuchEmailRuleLogException;


    /**
     * Returns the first email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule log, or <code>null</code> if a matching email
     *         rule log could not be found
     */
    public EmailRuleLog fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator);


    /**
     * Returns the last email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule log
     * @throws NoSuchEmailRuleLogException if a matching email rule log could not be found
     */
    public EmailRuleLog findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator)
            throws NoSuchEmailRuleLogException;


    /**
     * Returns the last email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule log, or <code>null</code> if a matching email
     *         rule log could not be found
     */
    public EmailRuleLog fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator);


    /**
     * Returns the email rule logs before and after the current email rule log in the
     * ordered set where companyId = &#63;.
     *
     * @param emailRuleLogIndex the primary key of the current email rule log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next email rule log
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    public EmailRuleLog[] findByCompanyId_PrevAndNext(long emailRuleLogIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator) throws NoSuchEmailRuleLogException;


    /**
     * Removes all the email rule logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of email rule logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rule logs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the email rule log in the entity cache if it is enabled.
     *
     * @param emailRuleLog the email rule log
     */
    public void cacheResult(EmailRuleLog emailRuleLog);


    /**
     * Caches the email rule logs in the entity cache if it is enabled.
     *
     * @param emailRuleLogs the email rule logs
     */
    public void cacheResult(java.util.List<EmailRuleLog> emailRuleLogs);


    /**
     * Creates a new email rule log with the primary key. Does not add the email rule log
     * to the database.
     *
     * @param emailRuleLogIndex the primary key for the new email rule log
     * @return the new email rule log
     */
    public EmailRuleLog create(long emailRuleLogIndex);


    /**
     * Removes the email rule log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log that was removed
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    public EmailRuleLog remove(long emailRuleLogIndex) throws NoSuchEmailRuleLogException;


    public EmailRuleLog updateImpl(EmailRuleLog emailRuleLog);


    /**
     * Returns the email rule log with the primary key or throws a
     * <code>NoSuchEmailRuleLogException</code> if it could not be found.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    public EmailRuleLog findByPrimaryKey(long emailRuleLogIndex) throws NoSuchEmailRuleLogException;


    /**
     * Returns the email rule log with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log, or <code>null</code> if a email rule log with the
     *         primary key could not be found
     */
    public EmailRuleLog fetchByPrimaryKey(long emailRuleLogIndex);


    /**
     * Returns all the email rule logs.
     *
     * @return the email rule logs
     */
    public java.util.List<EmailRuleLog> findAll();


    /**
     * Returns a range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @return the range of email rule logs
     */
    public java.util.List<EmailRuleLog> findAll(int start, int end);


    /**
     * Returns an ordered range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rule logs
     */
    public java.util.List<EmailRuleLog> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator);


    /**
     * Returns an ordered range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rule logs
     */
    public java.util.List<EmailRuleLog> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EmailRuleLog> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the email rule logs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of email rule logs.
     *
     * @return the number of email rule logs
     */
    public int countAll();
}