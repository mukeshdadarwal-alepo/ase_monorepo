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

import com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException;
import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the recurring gift transfer service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RecurringGiftTransferUtil
 * @generated
 */
@ProviderType
public interface RecurringGiftTransferPersistence extends BasePersistence<RecurringGiftTransfer>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * RecurringGiftTransferUtil} to access the recurring gift transfer persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the recurring gift transfers where gifterSubscriptionIdentifier = &#63;
     * and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId);


    /**
     * Returns a range of all the recurring gift transfers where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriptionIdentifier_First(String gifterSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_First(String gifterSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(String gifterSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(String gifterSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifterSubscriptionIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(long recurringGiftTransferIndex,
            String gifterSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Removes all the recurring gift transfers where gifterSubscriptionIdentifier = &#63;
     * and companyId = &#63; from the database.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     */
    public void removeByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId);


    /**
     * Returns the number of recurring gift transfers where gifterSubscriptionIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public int countByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId);


    /**
     * Returns all the recurring gift transfers where gifteeSubscriptionIdentifier = &#63;
     * and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId);


    /**
     * Returns a range of all the recurring gift transfers where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(String gifteeSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(String gifteeSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(String gifteeSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(String gifteeSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifteeSubscriptionIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(long recurringGiftTransferIndex,
            String gifteeSubscriptionIdentifier, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Removes all the recurring gift transfers where gifteeSubscriptionIdentifier = &#63;
     * and companyId = &#63; from the database.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     */
    public void removeByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId);


    /**
     * Returns the number of recurring gift transfers where gifteeSubscriptionIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public int countByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId);


    /**
     * Returns all the recurring gift transfers where gifterSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId);


    /**
     * Returns a range of all the recurring gift transfers where gifterSubscriberIndex =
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriberIndex_First(long gifterSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriberIndex_First(long gifterSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriberIndex_Last(long gifterSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriberIndex_Last(long gifterSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifterSubscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(long recurringGiftTransferIndex,
            long gifterSubscriberIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException;


    /**
     * Removes all the recurring gift transfers where gifterSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     */
    public void removeByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId);


    /**
     * Returns the number of recurring gift transfers where gifterSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public int countByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId);


    /**
     * Returns all the recurring gift transfers where gifteeSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId);


    /**
     * Returns a range of all the recurring gift transfers where gifteeSubscriberIndex =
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId,
            int start, int end);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriberIndex_First(long gifteeSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriberIndex_First(long gifteeSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriberIndex_Last(long gifteeSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriberIndex_Last(long gifteeSubscriberIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifteeSubscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(long recurringGiftTransferIndex,
            long gifteeSubscriberIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException;


    /**
     * Removes all the recurring gift transfers where gifteeSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     */
    public void removeByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId);


    /**
     * Returns the number of recurring gift transfers where gifteeSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public int countByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId);


    /**
     * Returns all the recurring gift transfers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByCompanyId(long companyId);


    /**
     * Returns a range of all the recurring gift transfers where companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the recurring gift transfers where companyId =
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns an ordered range of all the recurring gift transfers where companyId =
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the first recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the last recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    public RecurringGiftTransfer findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the last recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    public RecurringGiftTransfer fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where companyId = &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer[] findByCompanyId_PrevAndNext(long recurringGiftTransferIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException;


    /**
     * Removes all the recurring gift transfers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of recurring gift transfers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the recurring gift transfer in the entity cache if it is enabled.
     *
     * @param recurringGiftTransfer the recurring gift transfer
     */
    public void cacheResult(RecurringGiftTransfer recurringGiftTransfer);


    /**
     * Caches the recurring gift transfers in the entity cache if it is enabled.
     *
     * @param recurringGiftTransfers the recurring gift transfers
     */
    public void cacheResult(java.util.List<RecurringGiftTransfer> recurringGiftTransfers);


    /**
     * Creates a new recurring gift transfer with the primary key. Does not add the
     * recurring gift transfer to the database.
     *
     * @param recurringGiftTransferIndex the primary key for the new recurring gift
     *            transfer
     * @return the new recurring gift transfer
     */
    public RecurringGiftTransfer create(long recurringGiftTransferIndex);


    /**
     * Removes the recurring gift transfer with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer that was removed
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer remove(long recurringGiftTransferIndex) throws NoSuchRecurringGiftTransferException;


    public RecurringGiftTransfer updateImpl(RecurringGiftTransfer recurringGiftTransfer);


    /**
     * Returns the recurring gift transfer with the primary key or throws a
     * <code>NoSuchRecurringGiftTransferException</code> if it could not be found.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public RecurringGiftTransfer findByPrimaryKey(long recurringGiftTransferIndex) throws NoSuchRecurringGiftTransferException;


    /**
     * Returns the recurring gift transfer with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer, or <code>null</code> if a recurring gift
     *         transfer with the primary key could not be found
     */
    public RecurringGiftTransfer fetchByPrimaryKey(long recurringGiftTransferIndex);


    /**
     * Returns all the recurring gift transfers.
     *
     * @return the recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findAll();


    /**
     * Returns a range of all the recurring gift transfers.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findAll(int start, int end);


    /**
     * Returns an ordered range of all the recurring gift transfers.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator);


    /**
     * Returns an ordered range of all the recurring gift transfers.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of recurring gift transfers
     */
    public java.util.List<RecurringGiftTransfer> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the recurring gift transfers from the database.
     */
    public void removeAll();


    /**
     * Returns the number of recurring gift transfers.
     *
     * @return the number of recurring gift transfers
     */
    public int countAll();
}