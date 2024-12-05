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

import com.alepo.se.crm.subscriber.exception.NoSuchPasswordHistoryException;
import com.alepo.se.crm.subscriber.model.PasswordHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the password history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PasswordHistoryUtil
 * @generated
 */
@ProviderType
public interface PasswordHistoryPersistence extends BasePersistence<PasswordHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PasswordHistoryUtil} to access the password history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the password histories where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching password histories
     */
    public java.util.List<PasswordHistory> findBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns a range of all the password histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @return the range of matching password histories
     */
    public java.util.List<PasswordHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the password histories where subscriberIndex =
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
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching password histories
     */
    public java.util.List<PasswordHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns an ordered range of all the password histories where subscriberIndex =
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
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching password histories
     */
    public java.util.List<PasswordHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first password history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching password history
     * @throws NoSuchPasswordHistoryException if a matching password history could not be
     *             found
     */
    public PasswordHistory findBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator) throws NoSuchPasswordHistoryException;


    /**
     * Returns the first password history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching password history, or <code>null</code> if a matching
     *         password history could not be found
     */
    public PasswordHistory fetchBySubscriberIndex_First(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns the last password history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching password history
     * @throws NoSuchPasswordHistoryException if a matching password history could not be
     *             found
     */
    public PasswordHistory findBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator) throws NoSuchPasswordHistoryException;


    /**
     * Returns the last password history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching password history, or <code>null</code> if a matching
     *         password history could not be found
     */
    public PasswordHistory fetchBySubscriberIndex_Last(long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns the password histories before and after the current password history in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param passwordHistoryIndex the primary key of the current password history
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next password history
     * @throws NoSuchPasswordHistoryException if a password history with the primary key
     *             could not be found
     */
    public PasswordHistory[] findBySubscriberIndex_PrevAndNext(long passwordHistoryIndex, long subscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator) throws NoSuchPasswordHistoryException;


    /**
     * Removes all the password histories where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    public void removeBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns the number of password histories where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching password histories
     */
    public int countBySubscriberIndex(long subscriberIndex, long companyId);


    /**
     * Returns all the password histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching password histories
     */
    public java.util.List<PasswordHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the password histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @return the range of matching password histories
     */
    public java.util.List<PasswordHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the password histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching password histories
     */
    public java.util.List<PasswordHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns an ordered range of all the password histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching password histories
     */
    public java.util.List<PasswordHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first password history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching password history
     * @throws NoSuchPasswordHistoryException if a matching password history could not be
     *             found
     */
    public PasswordHistory findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator)
            throws NoSuchPasswordHistoryException;


    /**
     * Returns the first password history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching password history, or <code>null</code> if a matching
     *         password history could not be found
     */
    public PasswordHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns the last password history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching password history
     * @throws NoSuchPasswordHistoryException if a matching password history could not be
     *             found
     */
    public PasswordHistory findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator)
            throws NoSuchPasswordHistoryException;


    /**
     * Returns the last password history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching password history, or <code>null</code> if a matching
     *         password history could not be found
     */
    public PasswordHistory fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns the password histories before and after the current password history in the
     * ordered set where companyId = &#63;.
     *
     * @param passwordHistoryIndex the primary key of the current password history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next password history
     * @throws NoSuchPasswordHistoryException if a password history with the primary key
     *             could not be found
     */
    public PasswordHistory[] findByCompanyId_PrevAndNext(long passwordHistoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator) throws NoSuchPasswordHistoryException;


    /**
     * Removes all the password histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of password histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching password histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the password history in the entity cache if it is enabled.
     *
     * @param passwordHistory the password history
     */
    public void cacheResult(PasswordHistory passwordHistory);


    /**
     * Caches the password histories in the entity cache if it is enabled.
     *
     * @param passwordHistories the password histories
     */
    public void cacheResult(java.util.List<PasswordHistory> passwordHistories);


    /**
     * Creates a new password history with the primary key. Does not add the password
     * history to the database.
     *
     * @param passwordHistoryIndex the primary key for the new password history
     * @return the new password history
     */
    public PasswordHistory create(long passwordHistoryIndex);


    /**
     * Removes the password history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param passwordHistoryIndex the primary key of the password history
     * @return the password history that was removed
     * @throws NoSuchPasswordHistoryException if a password history with the primary key
     *             could not be found
     */
    public PasswordHistory remove(long passwordHistoryIndex) throws NoSuchPasswordHistoryException;


    public PasswordHistory updateImpl(PasswordHistory passwordHistory);


    /**
     * Returns the password history with the primary key or throws a
     * <code>NoSuchPasswordHistoryException</code> if it could not be found.
     *
     * @param passwordHistoryIndex the primary key of the password history
     * @return the password history
     * @throws NoSuchPasswordHistoryException if a password history with the primary key
     *             could not be found
     */
    public PasswordHistory findByPrimaryKey(long passwordHistoryIndex) throws NoSuchPasswordHistoryException;


    /**
     * Returns the password history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param passwordHistoryIndex the primary key of the password history
     * @return the password history, or <code>null</code> if a password history with the
     *         primary key could not be found
     */
    public PasswordHistory fetchByPrimaryKey(long passwordHistoryIndex);


    /**
     * Returns all the password histories.
     *
     * @return the password histories
     */
    public java.util.List<PasswordHistory> findAll();


    /**
     * Returns a range of all the password histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @return the range of password histories
     */
    public java.util.List<PasswordHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the password histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of password histories
     */
    public java.util.List<PasswordHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator);


    /**
     * Returns an ordered range of all the password histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PasswordHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of password histories
     * @param end the upper bound of the range of password histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of password histories
     */
    public java.util.List<PasswordHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PasswordHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the password histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of password histories.
     *
     * @return the number of password histories
     */
    public int countAll();
}