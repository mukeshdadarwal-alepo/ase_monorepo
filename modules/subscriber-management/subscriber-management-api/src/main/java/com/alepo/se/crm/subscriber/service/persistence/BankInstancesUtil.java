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
     * Returns all the bank instanceses where crmSystemId = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and companyId
     * = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberBanks(crmSystemId, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBanks_First(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBanks_First(crmSystemId, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBanks_First(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBanks_First(crmSystemId, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBanks_Last(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBanks_Last(crmSystemId, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBanks_Last(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBanks_Last(crmSystemId, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBanks_PrevAndNext(bankInstanceIndex, crmSystemId, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     */
    public static void removeBySubscriberBanks(String crmSystemId, long companyId)
    {
        getPersistence().removeBySubscriberBanks(crmSystemId, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberBanks(String crmSystemId, long companyId)
    {
        return getPersistence().countBySubscriberBanks(crmSystemId, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberActiveBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberActiveBanks_First(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberActiveBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveBanks_First(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberActiveBanks_Last(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberActiveBanks_Last(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberActiveBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberActiveBanks_PrevAndNext(bankInstanceIndex, crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    public static void removeBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId)
    {
        getPersistence().removeBySubscriberActiveBanks(crmSystemId, validityDate, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId)
    {
        return getPersistence().countBySubscriberActiveBanks(crmSystemId, validityDate, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberExpiredBanks_First(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberExpiredBanks_First(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberExpiredBanks_Last(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberExpiredBanks_Last(crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &lt; &#63; and companyId =
     * &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberExpiredBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberExpiredBanks_PrevAndNext(bankInstanceIndex, crmSystemId, validityDate, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    public static void removeBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId)
    {
        getPersistence().removeBySubscriberExpiredBanks(crmSystemId, validityDate, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId)
    {
        return getPersistence().countBySubscriberExpiredBanks(crmSystemId, validityDate, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; or throws a <code>NoSuchBankInstancesException</code> if it could
     * not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
    {
        return getPersistence().fetchBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    public static BankInstances removeBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().removeBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
    {
        return getPersistence().countBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId)
    {
        return getPersistence().fetchByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId,
                useFinderCache);
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    public static BankInstances removeByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().removeByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and associatedServices = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices, long companyId)
    {
        return getPersistence().countByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and associatedServices =
     * &#63; and subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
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
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, int start, int end)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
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
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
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
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByServiceTransactionIndex_First(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionIndex_First(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByServiceTransactionIndex_Last(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByServiceTransactionIndex_Last(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and associatedServices = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByServiceTransactionIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByServiceTransactionIndex_PrevAndNext(bankInstanceIndex, crmSystemId, associatedServices,
                subscriptionIdentifierIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and associatedServices =
     * &#63; and subscriptionIdentifierIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     */
    public static void removeByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId)
    {
        getPersistence().removeByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex, long companyId)
    {
        return getPersistence().countByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and balance
     * &lt; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance_First(crmSystemId, balance, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBankofNagetiveBalance_First(crmSystemId, balance, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance_Last(crmSystemId, balance, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriberBankofNagetiveBalance_Last(crmSystemId, balance, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and balance &lt; &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriberBankofNagetiveBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Double balance,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriberBankofNagetiveBalance_PrevAndNext(bankInstanceIndex, crmSystemId, balance, companyId,
                orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     */
    public static void removeBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId)
    {
        getPersistence().removeBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and balance &lt;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId)
    {
        return getPersistence().countBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start,
            int end)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start,
            int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start,
            int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByWalletBalance_First(crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByWalletBalance_First(crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByWalletBalance_Last(crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByWalletBalance_Last(crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &ge; &#63; and bankTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByWalletBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long bankTypeIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByWalletBalance_PrevAndNext(bankInstanceIndex, crmSystemId, validityDate, bankTypeIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     */
    public static void removeByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId)
    {
        getPersistence().removeByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId)
    {
        return getPersistence().countByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, start, end, orderByComparator,
                useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_First(crmSystemId, subscriptionIdentifierIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndex_First(crmSystemId, subscriptionIdentifierIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_Last(crmSystemId, subscriptionIdentifierIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndex_Last(crmSystemId, subscriptionIdentifierIndex, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and subscriptionIdentifierIndex = &#63; and
     * companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriptionIdentifierIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long subscriptionIdentifierIndex, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndex_PrevAndNext(bankInstanceIndex, crmSystemId, subscriptionIdentifierIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     */
    public static void removeBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId)
    {
        getPersistence().removeBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId)
    {
        return getPersistence().countBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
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
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, int start, int end)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, start,
                end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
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
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, start,
                end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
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
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, start,
                end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity_First(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId,
                orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndValidity_First(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId,
                orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity_Last(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId,
                orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchBySubscriptionIdentifierIndexAndValidity_Last(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId,
                orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and subscriptionIdentifierIndex = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findBySubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findBySubscriptionIdentifierIndexAndValidity_PrevAndNext(bankInstanceIndex, crmSystemId, subscriptionIdentifierIndex,
                validityDate, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    public static void removeBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId)
    {
        getPersistence().removeBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId)
    {
        return getPersistence().countBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, long companyId)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                companyId);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, companyId,
                useFinderCache);
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    public static BankInstances removeByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, long companyId) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().removeByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId)
    {
        return getPersistence().countByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                companyId);
    }


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and bankTypeIndex =
     * &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(bankInstanceIndex, crmSystemId,
                bankTypeIndex, subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and bankTypeIndex =
     * &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and
     * companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    public static void removeByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId)
    {
        getPersistence().removeByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId)
    {
        return getPersistence().countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId);
    }


    /**
     * Returns all the bank instanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public static List<BankInstances> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the bank instanceses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    public static List<BankInstances> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the bank instanceses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByCompanyId(long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank instanceses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    public static List<BankInstances> findByCompanyId(long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByCompanyId_First(long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByCompanyId_First(long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    public static BankInstances findByCompanyId_Last(long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public static BankInstances fetchByCompanyId_Last(long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public static BankInstances[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException
    {
        return getPersistence().findByCompanyId_PrevAndNext(bankInstanceIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the bank instanceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of bank instanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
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