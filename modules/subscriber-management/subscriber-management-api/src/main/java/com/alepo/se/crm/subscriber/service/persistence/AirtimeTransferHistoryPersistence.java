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

import com.alepo.se.crm.subscriber.exception.NoSuchAirtimeTransferHistoryException;
import com.alepo.se.crm.subscriber.model.AirtimeTransferHistory;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the airtime transfer history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AirtimeTransferHistoryUtil
 * @generated
 */
@ProviderType
public interface AirtimeTransferHistoryPersistence extends BasePersistence<AirtimeTransferHistory>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AirtimeTransferHistoryUtil} to access the airtime transfer history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns the airtime transfer history where transferFrom = &#63; and companyId =
     * &#63; or throws a <code>NoSuchAirtimeTransferHistoryException</code> if it could
     * not be found.
     *
     * @param transferFrom the transfer from
     * @param companyId the company ID
     * @return the matching airtime transfer history
     * @throws NoSuchAirtimeTransferHistoryException if a matching airtime transfer
     *             history could not be found
     */
    public AirtimeTransferHistory findBysourceSubscriberIndex(String transferFrom, long companyId) throws NoSuchAirtimeTransferHistoryException;


    /**
     * Returns the airtime transfer history where transferFrom = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param transferFrom the transfer from
     * @param companyId the company ID
     * @return the matching airtime transfer history, or <code>null</code> if a matching
     *         airtime transfer history could not be found
     */
    public AirtimeTransferHistory fetchBysourceSubscriberIndex(String transferFrom, long companyId);


    /**
     * Returns the airtime transfer history where transferFrom = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param transferFrom the transfer from
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime transfer history, or <code>null</code> if a matching
     *         airtime transfer history could not be found
     */
    public AirtimeTransferHistory fetchBysourceSubscriberIndex(String transferFrom, long companyId, boolean useFinderCache);


    /**
     * Removes the airtime transfer history where transferFrom = &#63; and companyId =
     * &#63; from the database.
     *
     * @param transferFrom the transfer from
     * @param companyId the company ID
     * @return the airtime transfer history that was removed
     */
    public AirtimeTransferHistory removeBysourceSubscriberIndex(String transferFrom, long companyId) throws NoSuchAirtimeTransferHistoryException;


    /**
     * Returns the number of airtime transfer histories where transferFrom = &#63; and
     * companyId = &#63;.
     *
     * @param transferFrom the transfer from
     * @param companyId the company ID
     * @return the number of matching airtime transfer histories
     */
    public int countBysourceSubscriberIndex(String transferFrom, long companyId);


    /**
     * Returns all the airtime transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findByCompanyId(long companyId);


    /**
     * Returns a range of all the airtime transfer histories where companyId = &#63;.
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
     * <code>AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @return the range of matching airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the airtime transfer histories where companyId =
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
     * <code>AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the airtime transfer histories where companyId =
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
     * <code>AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first airtime transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime transfer history
     * @throws NoSuchAirtimeTransferHistoryException if a matching airtime transfer
     *             history could not be found
     */
    public AirtimeTransferHistory findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator) throws NoSuchAirtimeTransferHistoryException;


    /**
     * Returns the first airtime transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime transfer history, or <code>null</code> if a
     *         matching airtime transfer history could not be found
     */
    public AirtimeTransferHistory fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator);


    /**
     * Returns the last airtime transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime transfer history
     * @throws NoSuchAirtimeTransferHistoryException if a matching airtime transfer
     *             history could not be found
     */
    public AirtimeTransferHistory findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator) throws NoSuchAirtimeTransferHistoryException;


    /**
     * Returns the last airtime transfer history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime transfer history, or <code>null</code> if a
     *         matching airtime transfer history could not be found
     */
    public AirtimeTransferHistory fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator);


    /**
     * Returns the airtime transfer histories before and after the current airtime
     * transfer history in the ordered set where companyId = &#63;.
     *
     * @param historyIndex the primary key of the current airtime transfer history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime transfer history
     * @throws NoSuchAirtimeTransferHistoryException if a airtime transfer history with
     *             the primary key could not be found
     */
    public AirtimeTransferHistory[] findByCompanyId_PrevAndNext(long historyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator) throws NoSuchAirtimeTransferHistoryException;


    /**
     * Removes all the airtime transfer histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of airtime transfer histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching airtime transfer histories
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the airtime transfer history in the entity cache if it is enabled.
     *
     * @param airtimeTransferHistory the airtime transfer history
     */
    public void cacheResult(AirtimeTransferHistory airtimeTransferHistory);


    /**
     * Caches the airtime transfer histories in the entity cache if it is enabled.
     *
     * @param airtimeTransferHistories the airtime transfer histories
     */
    public void cacheResult(java.util.List<AirtimeTransferHistory> airtimeTransferHistories);


    /**
     * Creates a new airtime transfer history with the primary key. Does not add the
     * airtime transfer history to the database.
     *
     * @param historyIndex the primary key for the new airtime transfer history
     * @return the new airtime transfer history
     */
    public AirtimeTransferHistory create(long historyIndex);


    /**
     * Removes the airtime transfer history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the airtime transfer history
     * @return the airtime transfer history that was removed
     * @throws NoSuchAirtimeTransferHistoryException if a airtime transfer history with
     *             the primary key could not be found
     */
    public AirtimeTransferHistory remove(long historyIndex) throws NoSuchAirtimeTransferHistoryException;


    public AirtimeTransferHistory updateImpl(AirtimeTransferHistory airtimeTransferHistory);


    /**
     * Returns the airtime transfer history with the primary key or throws a
     * <code>NoSuchAirtimeTransferHistoryException</code> if it could not be found.
     *
     * @param historyIndex the primary key of the airtime transfer history
     * @return the airtime transfer history
     * @throws NoSuchAirtimeTransferHistoryException if a airtime transfer history with
     *             the primary key could not be found
     */
    public AirtimeTransferHistory findByPrimaryKey(long historyIndex) throws NoSuchAirtimeTransferHistoryException;


    /**
     * Returns the airtime transfer history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the airtime transfer history
     * @return the airtime transfer history, or <code>null</code> if a airtime transfer
     *         history with the primary key could not be found
     */
    public AirtimeTransferHistory fetchByPrimaryKey(long historyIndex);


    /**
     * Returns all the airtime transfer histories.
     *
     * @return the airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findAll();


    /**
     * Returns a range of all the airtime transfer histories.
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
     * <code>AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @return the range of airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findAll(int start, int end);


    /**
     * Returns an ordered range of all the airtime transfer histories.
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
     * <code>AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator);


    /**
     * Returns an ordered range of all the airtime transfer histories.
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
     * <code>AirtimeTransferHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transfer histories
     * @param end the upper bound of the range of airtime transfer histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime transfer histories
     */
    public java.util.List<AirtimeTransferHistory> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AirtimeTransferHistory> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the airtime transfer histories from the database.
     */
    public void removeAll();


    /**
     * Returns the number of airtime transfer histories.
     *
     * @return the number of airtime transfer histories
     */
    public int countAll();
}