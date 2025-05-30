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

import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the recurring gift transfer service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.RecurringGiftTransferPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RecurringGiftTransferPersistence
 * @generated
 */
public class RecurringGiftTransferUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(RecurringGiftTransfer recurringGiftTransfer)
    {
        getPersistence().clearCache(recurringGiftTransfer);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, RecurringGiftTransfer> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<RecurringGiftTransfer> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<RecurringGiftTransfer> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<RecurringGiftTransfer> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static RecurringGiftTransfer update(RecurringGiftTransfer recurringGiftTransfer)
    {
        return getPersistence().update(recurringGiftTransfer);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static RecurringGiftTransfer update(RecurringGiftTransfer recurringGiftTransfer, ServiceContext serviceContext)
    {
        return getPersistence().update(recurringGiftTransfer, serviceContext);
    }


    /**
     * Returns all the recurring gift transfers where gifterSubscriptionIdentifier = &#63;
     * and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId, int start, int end)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, start, end);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId, int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, start, end,
                orderByComparator);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier,
            long companyId, int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, start, end,
                orderByComparator, useFinderCache);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriptionIdentifier_First(String gifterSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier_First(gifterSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_First(String gifterSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_First(gifterSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(String gifterSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(gifterSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(String gifterSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(gifterSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer[] findByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(long recurringGiftTransferIndex,
            String gifterSubscriptionIdentifier, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(recurringGiftTransferIndex,
                gifterSubscriptionIdentifier, companyId, orderByComparator);
    }


    /**
     * Removes all the recurring gift transfers where gifterSubscriptionIdentifier = &#63;
     * and companyId = &#63; from the database.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     */
    public static void removeByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId)
    {
        getPersistence().removeByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId);
    }


    /**
     * Returns the number of recurring gift transfers where gifterSubscriptionIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public static int countByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId)
    {
        return getPersistence().countByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId);
    }


    /**
     * Returns all the recurring gift transfers where gifteeSubscriptionIdentifier = &#63;
     * and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId, int start, int end)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, start, end);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId, int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, start, end,
                orderByComparator);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier,
            long companyId, int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, start, end,
                orderByComparator, useFinderCache);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(String gifteeSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(gifteeSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(String gifteeSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(gifteeSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(String gifteeSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(gifteeSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(String gifteeSubscriptionIdentifier,
            long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(gifteeSubscriptionIdentifier, companyId,
                orderByComparator);
    }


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
    public static RecurringGiftTransfer[] findByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(long recurringGiftTransferIndex,
            String gifteeSubscriptionIdentifier, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(recurringGiftTransferIndex,
                gifteeSubscriptionIdentifier, companyId, orderByComparator);
    }


    /**
     * Removes all the recurring gift transfers where gifteeSubscriptionIdentifier = &#63;
     * and companyId = &#63; from the database.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     */
    public static void removeByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId)
    {
        getPersistence().removeByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId);
    }


    /**
     * Returns the number of recurring gift transfers where gifteeSubscriptionIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public static int countByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId)
    {
        return getPersistence().countByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId);
    }


    /**
     * Returns all the recurring gift transfers where gifterSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId,
            int start, int end)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, start, end);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriberIndex_First(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex_First(gifterSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriberIndex_First(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifterSubscriberIndex_First(gifterSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriberIndex_Last(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex_Last(gifterSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriberIndex_Last(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifterSubscriberIndex_Last(gifterSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer[] findByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(long recurringGiftTransferIndex,
            long gifterSubscriberIndex, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(recurringGiftTransferIndex, gifterSubscriberIndex,
                companyId, orderByComparator);
    }


    /**
     * Removes all the recurring gift transfers where gifterSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     */
    public static void removeByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId)
    {
        getPersistence().removeByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId);
    }


    /**
     * Returns the number of recurring gift transfers where gifterSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public static int countByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId)
    {
        return getPersistence().countByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId);
    }


    /**
     * Returns all the recurring gift transfers where gifteeSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId,
            int start, int end)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, start, end);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, start, end, orderByComparator);
    }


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
    public static List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriberIndex_First(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex_First(gifteeSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriberIndex_First(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifteeSubscriberIndex_First(gifteeSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriberIndex_Last(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex_Last(gifteeSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriberIndex_Last(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByRecurringGiftTransferByGifteeSubscriberIndex_Last(gifteeSubscriberIndex, companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer[] findByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(long recurringGiftTransferIndex,
            long gifteeSubscriberIndex, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(recurringGiftTransferIndex, gifteeSubscriberIndex,
                companyId, orderByComparator);
    }


    /**
     * Removes all the recurring gift transfers where gifteeSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     */
    public static void removeByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId)
    {
        getPersistence().removeByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId);
    }


    /**
     * Returns the number of recurring gift transfers where gifteeSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public static int countByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId)
    {
        return getPersistence().countByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId);
    }


    /**
     * Returns all the recurring gift transfers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    public static List<RecurringGiftTransfer> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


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
    public static RecurringGiftTransfer findByCompanyId_First(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByCompanyId_First(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer findByCompanyId_Last(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer fetchByCompanyId_Last(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static RecurringGiftTransfer[] findByCompanyId_PrevAndNext(long recurringGiftTransferIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByCompanyId_PrevAndNext(recurringGiftTransferIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the recurring gift transfers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of recurring gift transfers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the recurring gift transfer in the entity cache if it is enabled.
     *
     * @param recurringGiftTransfer the recurring gift transfer
     */
    public static void cacheResult(RecurringGiftTransfer recurringGiftTransfer)
    {
        getPersistence().cacheResult(recurringGiftTransfer);
    }


    /**
     * Caches the recurring gift transfers in the entity cache if it is enabled.
     *
     * @param recurringGiftTransfers the recurring gift transfers
     */
    public static void cacheResult(List<RecurringGiftTransfer> recurringGiftTransfers)
    {
        getPersistence().cacheResult(recurringGiftTransfers);
    }


    /**
     * Creates a new recurring gift transfer with the primary key. Does not add the
     * recurring gift transfer to the database.
     *
     * @param recurringGiftTransferIndex the primary key for the new recurring gift
     *            transfer
     * @return the new recurring gift transfer
     */
    public static RecurringGiftTransfer create(long recurringGiftTransferIndex)
    {
        return getPersistence().create(recurringGiftTransferIndex);
    }


    /**
     * Removes the recurring gift transfer with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer that was removed
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public static RecurringGiftTransfer remove(long recurringGiftTransferIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().remove(recurringGiftTransferIndex);
    }


    public static RecurringGiftTransfer updateImpl(RecurringGiftTransfer recurringGiftTransfer)
    {
        return getPersistence().updateImpl(recurringGiftTransfer);
    }


    /**
     * Returns the recurring gift transfer with the primary key or throws a
     * <code>NoSuchRecurringGiftTransferException</code> if it could not be found.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    public static RecurringGiftTransfer findByPrimaryKey(long recurringGiftTransferIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException
    {
        return getPersistence().findByPrimaryKey(recurringGiftTransferIndex);
    }


    /**
     * Returns the recurring gift transfer with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer, or <code>null</code> if a recurring gift
     *         transfer with the primary key could not be found
     */
    public static RecurringGiftTransfer fetchByPrimaryKey(long recurringGiftTransferIndex)
    {
        return getPersistence().fetchByPrimaryKey(recurringGiftTransferIndex);
    }


    /**
     * Returns all the recurring gift transfers.
     *
     * @return the recurring gift transfers
     */
    public static List<RecurringGiftTransfer> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<RecurringGiftTransfer> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<RecurringGiftTransfer> findAll(int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<RecurringGiftTransfer> findAll(int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the recurring gift transfers from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of recurring gift transfers.
     *
     * @return the number of recurring gift transfers
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static RecurringGiftTransferPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<RecurringGiftTransferPersistence, RecurringGiftTransferPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(RecurringGiftTransferPersistence.class);
        ServiceTracker<RecurringGiftTransferPersistence, RecurringGiftTransferPersistence> serviceTracker = new ServiceTracker<RecurringGiftTransferPersistence, RecurringGiftTransferPersistence>(
                bundle.getBundleContext(), RecurringGiftTransferPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}