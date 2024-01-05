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

import com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the bank instances service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.BankInstancesPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesPersistence
 * @generated
 */
public class BankInstancesUtil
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
    public static void clearCache(BankInstances bankInstances)
    {
        getPersistence().clearCache(bankInstances);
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
    public static Map<Serializable, BankInstances> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BankInstances> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BankInstances> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BankInstances> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BankInstances update(BankInstances bankInstances)
    {
        return getPersistence().update(bankInstances);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BankInstances update(BankInstances bankInstances, ServiceContext serviceContext)
    {
        return getPersistence().update(bankInstances, serviceContext);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, int start, int end)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBanks_First(String crmSystemId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBanks_First(crmSystemId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBanks_First(String crmSystemId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBanks_First(crmSystemId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBanks_Last(String crmSystemId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBanks_Last(crmSystemId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBanks_Last(String crmSystemId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBanks_Last(crmSystemId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBanks_PrevAndNext(bankInstanceIndex, crmSystemId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     */
    public static void removeBySubscriberBanks(String crmSystemId)
    {
        getPersistence().removeBySubscriberBanks(crmSystemId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberBanks(String crmSystemId)
    {
        return getPersistence().countBySubscriberBanks(crmSystemId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, int start, int end)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberActiveBanks_First(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberActiveBanks_First(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberActiveBanks_First(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveBanks_First(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberActiveBanks_Last(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveBanks_Last(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &ge; &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberActiveBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberActiveBanks_PrevAndNext(bankInstanceIndex, crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     */
    public static void removeBySubscriberActiveBanks(String crmSystemId, Date validityDate)
    {
        getPersistence().removeBySubscriberActiveBanks(crmSystemId, validityDate);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberActiveBanks(String crmSystemId, Date validityDate)
    {
        return getPersistence().countBySubscriberActiveBanks(crmSystemId, validityDate);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, int start, int end)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberExpiredBanks_First(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberExpiredBanks_First(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberExpiredBanks_Last(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberExpiredBanks_Last(crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &lt; &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberExpiredBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberExpiredBanks_PrevAndNext(bankInstanceIndex, crmSystemId, validityDate, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     */
    public static void removeBySubscriberExpiredBanks(String crmSystemId, Date validityDate)
    {
        getPersistence().removeBySubscriberExpiredBanks(crmSystemId, validityDate);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberExpiredBanks(String crmSystemId, Date validityDate)
    {
        return getPersistence().countBySubscriberExpiredBanks(crmSystemId, validityDate);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; or
     * throws a <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex)
    {
        return getPersistence().fetchBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, useFinderCache);
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; from
     * the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @return the bank instances that was removed
     */
    public static BankInstances removeBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().removeBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex)
    {
        return getPersistence().countBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; or throws a <code>NoSuchBankInstancesException</code> if
     * it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices)
    {
        return getPersistence().fetchByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            boolean useFinderCache)
    {
        return getPersistence().fetchByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, useFinderCache);
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @return the bank instances that was removed
     */
    public static BankInstances removeByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().removeByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and associatedServices = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @return the number of matching bank instanceses
     */
    public static int countByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices)
    {
        return getPersistence().countByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and associatedServices =
     * &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            int start, int end)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByServiceTransactionIndex_First(crmSystemId, associatedServices, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionIndex_First(crmSystemId, associatedServices, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByServiceTransactionIndex_Last(crmSystemId, associatedServices, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionIndex_Last(crmSystemId, associatedServices, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and associatedServices = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByServiceTransactionIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByServiceTransactionIndex_PrevAndNext(bankInstanceIndex, crmSystemId, associatedServices,
                subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and associatedServices =
     * &#63; and subscriptionIdentifierIndex = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     */
    public static void removeByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex)
    {
        getPersistence().removeByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the number of matching bank instanceses
     */
    public static int countByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex)
    {
        return getPersistence().countByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and balance
     * &lt; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, int start, int end)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * balance &lt; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * balance &lt; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance_First(crmSystemId, balance, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBankofNagetiveBalance_First(crmSystemId, balance, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance_Last(crmSystemId, balance, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBankofNagetiveBalance_Last(crmSystemId, balance, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and balance &lt; &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberBankofNagetiveBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Double balance,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance_PrevAndNext(bankInstanceIndex, crmSystemId, balance, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * from the database.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     */
    public static void removeBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance)
    {
        getPersistence().removeBySubscriberBankofNagetiveBalance(crmSystemId, balance);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and balance &lt;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance)
    {
        return getPersistence().countBySubscriberBankofNagetiveBalance(crmSystemId, balance);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, int start, int end)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByWalletBalance_First(crmSystemId, validityDate, bankTypeIndex, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByWalletBalance_First(crmSystemId, validityDate, bankTypeIndex, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByWalletBalance_Last(crmSystemId, validityDate, bankTypeIndex, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByWalletBalance_Last(crmSystemId, validityDate, bankTypeIndex, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &ge; &#63; and bankTypeIndex
     * = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByWalletBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long bankTypeIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByWalletBalance_PrevAndNext(bankInstanceIndex, crmSystemId, validityDate, bankTypeIndex, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     */
    public static void removeByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex)
    {
        getPersistence().removeByWalletBalance(crmSystemId, validityDate, bankTypeIndex);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63; and bankTypeIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @return the number of matching bank instanceses
     */
    public static int countByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex)
    {
        return getPersistence().countByWalletBalance(crmSystemId, validityDate, bankTypeIndex);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_First(crmSystemId, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndex_First(crmSystemId, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_Last(crmSystemId, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndex_Last(crmSystemId, subscriptionIdentifierIndex, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriptionIdentifierIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long subscriptionIdentifierIndex, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_PrevAndNext(bankInstanceIndex, crmSystemId, subscriptionIdentifierIndex,
                orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     */
    public static void removeBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
    {
        getPersistence().removeBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
    {
        return getPersistence().countBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity_First(crmSystemId, subscriptionIdentifierIndex, validityDate,
                orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndValidity_First(crmSystemId, subscriptionIdentifierIndex, validityDate,
                orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity_Last(crmSystemId, subscriptionIdentifierIndex, validityDate,
                orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndValidity_Last(crmSystemId, subscriptionIdentifierIndex, validityDate,
                orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and subscriptionIdentifierIndex = &#63; and
     * validityDate &ge; &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long subscriptionIdentifierIndex, Date validityDate, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity_PrevAndNext(bankInstanceIndex, crmSystemId, subscriptionIdentifierIndex,
                validityDate, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     */
    public static void removeBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate)
    {
        getPersistence().removeBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate)
    {
        return getPersistence().countBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, boolean useFinderCache)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                useFinderCache);
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the bank instances that was removed
     */
    public static BankInstances removeByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().removeByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and subscriptionIdentifierIndex = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @return the number of matching bank instanceses
     */
    public static int countByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex)
    {
        return getPersistence().countByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and bankTypeIndex =
     * &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, int start, int end)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, int start, int end, OrderByComparator<BankInstances> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex, Date validityDate, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(bankInstanceIndex, crmSystemId,
                bankTypeIndex, subscriptionIdentifierIndex, validityDate, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and bankTypeIndex =
     * &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; from the
     * database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     */
    public static void removeByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate)
    {
        getPersistence().removeByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @return the number of matching bank instanceses
     */
    public static int countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate)
    {
        return getPersistence().countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate);
    }


    /**
     * Caches the bank instances in the entity cache if it is enabled.
     *
     * @param bankInstances the bank instances
     */
    public static void cacheResult(BankInstances bankInstances)
    {
        getPersistence().cacheResult(bankInstances);
    }


    /**
     * Caches the bank instanceses in the entity cache if it is enabled.
     *
     * @param bankInstanceses the bank instanceses
     */
    public static void cacheResult(List<BankInstances> bankInstanceses)
    {
        getPersistence().cacheResult(bankInstanceses);
    }


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    public static BankInstances create(long bankInstanceIndex)
    {
        return getPersistence().create(bankInstanceIndex);
    }


    /**
     * Removes the bank instances with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances that was removed
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances remove(long bankInstanceIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().remove(bankInstanceIndex);
    }


    public static BankInstances updateImpl(BankInstances bankInstances)
    {
        return getPersistence().updateImpl(bankInstances);
    }


    /**
     * Returns the bank instances with the primary key or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances findByPrimaryKey(long bankInstanceIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByPrimaryKey(bankInstanceIndex);
    }


    /**
     * Returns the bank instances with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances, or <code>null</code> if a bank instances with the
     *         primary key could not be found
     */
    public static BankInstances fetchByPrimaryKey(long bankInstanceIndex)
    {
        return getPersistence().fetchByPrimaryKey(bankInstanceIndex);
    }


    /**
     * Returns all the bank instanceses.
     *
     * @return the bank instanceses
     */
    public static List<BankInstances> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of bank instanceses
     */
    public static List<BankInstances> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank instanceses
     */
    public static List<BankInstances> findAll(int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank instanceses
     */
    public static List<BankInstances> findAll(int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the bank instanceses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BankInstancesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BankInstancesPersistence, BankInstancesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BankInstancesPersistence.class);
        ServiceTracker<BankInstancesPersistence, BankInstancesPersistence> serviceTracker = new ServiceTracker<BankInstancesPersistence, BankInstancesPersistence>(
                bundle.getBundleContext(), BankInstancesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}