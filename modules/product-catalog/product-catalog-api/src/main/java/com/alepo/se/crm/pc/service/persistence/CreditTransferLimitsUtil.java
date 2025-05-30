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
package com.alepo.se.crm.pc.service.persistence;

import com.alepo.se.crm.pc.model.CreditTransferLimits;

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
 * The persistence utility for the credit transfer limits service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.CreditTransferLimitsPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimitsPersistence
 * @generated
 */
public class CreditTransferLimitsUtil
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
    public static void clearCache(CreditTransferLimits creditTransferLimits)
    {
        getPersistence().clearCache(creditTransferLimits);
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
    public static Map<Serializable, CreditTransferLimits> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CreditTransferLimits> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CreditTransferLimits> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CreditTransferLimits> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CreditTransferLimits update(CreditTransferLimits creditTransferLimits)
    {
        return getPersistence().update(creditTransferLimits);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CreditTransferLimits update(CreditTransferLimits creditTransferLimits, ServiceContext serviceContext)
    {
        return getPersistence().update(creditTransferLimits, serviceContext);
    }


    /**
     * Returns all the credit transfer limitses where creditTransferPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @return the matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId)
    {
        return getPersistence().findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId);
    }


    /**
     * Returns a range of all the credit transfer limitses where creditTransferPolicyIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end)
    {
        return getPersistence().findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    public static CreditTransferLimits findByCreditTransferPolicyIndex_First(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByCreditTransferPolicyIndex_First(creditTransferPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    public static CreditTransferLimits fetchByCreditTransferPolicyIndex_First(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().fetchByCreditTransferPolicyIndex_First(creditTransferPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    public static CreditTransferLimits findByCreditTransferPolicyIndex_Last(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByCreditTransferPolicyIndex_Last(creditTransferPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    public static CreditTransferLimits fetchByCreditTransferPolicyIndex_Last(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().fetchByCreditTransferPolicyIndex_Last(creditTransferPolicyIndex, companyId, orderByComparator);
    }


    /**
     * Returns the credit transfer limitses before and after the current credit transfer
     * limits in the ordered set where creditTransferPolicyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param creditTransferLimitIndex the primary key of the current credit transfer
     *            limits
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    public static CreditTransferLimits[] findByCreditTransferPolicyIndex_PrevAndNext(long creditTransferLimitIndex, Long creditTransferPolicyIndex,
            long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByCreditTransferPolicyIndex_PrevAndNext(creditTransferLimitIndex, creditTransferPolicyIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the credit transfer limitses where creditTransferPolicyIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     */
    public static void removeByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId)
    {
        getPersistence().removeByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId);
    }


    /**
     * Returns the number of credit transfer limitses where creditTransferPolicyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    public static int countByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId)
    {
        return getPersistence().countByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId);
    }


    /**
     * Returns the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchCreditTransferLimitsException</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    public static CreditTransferLimits findByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex,
            long companyId) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId);
    }


    /**
     * Returns the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching credit transfer limits, or <code>null</code> if a matching
     *         credit transfer limits could not be found
     */
    public static CreditTransferLimits fetchByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex,
            long companyId)
    {
        return getPersistence().fetchByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId);
    }


    /**
     * Returns the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching credit transfer limits, or <code>null</code> if a matching
     *         credit transfer limits could not be found
     */
    public static CreditTransferLimits fetchByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex,
            long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId, useFinderCache);
    }


    /**
     * Removes the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the credit transfer limits that was removed
     */
    public static CreditTransferLimits removeByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex,
            long companyId) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().removeByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId);
    }


    /**
     * Returns the number of credit transfer limitses where creditTransferPolicyIndex =
     * &#63; and limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    public static int countByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
    {
        return getPersistence().countByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId);
    }


    /**
     * Returns all the credit transfer limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the credit transfer limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where companyId =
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
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where companyId =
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
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer limitses
     */
    public static List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first credit transfer limits in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    public static CreditTransferLimits findByCompanyId_First(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first credit transfer limits in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    public static CreditTransferLimits fetchByCompanyId_First(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    public static CreditTransferLimits findByCompanyId_Last(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last credit transfer limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    public static CreditTransferLimits fetchByCompanyId_Last(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the credit transfer limitses before and after the current credit transfer
     * limits in the ordered set where companyId = &#63;.
     *
     * @param creditTransferLimitIndex the primary key of the current credit transfer
     *            limits
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    public static CreditTransferLimits[] findByCompanyId_PrevAndNext(long creditTransferLimitIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByCompanyId_PrevAndNext(creditTransferLimitIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the credit transfer limitses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of credit transfer limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the credit transfer limits in the entity cache if it is enabled.
     *
     * @param creditTransferLimits the credit transfer limits
     */
    public static void cacheResult(CreditTransferLimits creditTransferLimits)
    {
        getPersistence().cacheResult(creditTransferLimits);
    }


    /**
     * Caches the credit transfer limitses in the entity cache if it is enabled.
     *
     * @param creditTransferLimitses the credit transfer limitses
     */
    public static void cacheResult(List<CreditTransferLimits> creditTransferLimitses)
    {
        getPersistence().cacheResult(creditTransferLimitses);
    }


    /**
     * Creates a new credit transfer limits with the primary key. Does not add the credit
     * transfer limits to the database.
     *
     * @param creditTransferLimitIndex the primary key for the new credit transfer limits
     * @return the new credit transfer limits
     */
    public static CreditTransferLimits create(long creditTransferLimitIndex)
    {
        return getPersistence().create(creditTransferLimitIndex);
    }


    /**
     * Removes the credit transfer limits with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits that was removed
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    public static CreditTransferLimits remove(long creditTransferLimitIndex) throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().remove(creditTransferLimitIndex);
    }


    public static CreditTransferLimits updateImpl(CreditTransferLimits creditTransferLimits)
    {
        return getPersistence().updateImpl(creditTransferLimits);
    }


    /**
     * Returns the credit transfer limits with the primary key or throws a
     * <code>NoSuchCreditTransferLimitsException</code> if it could not be found.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    public static CreditTransferLimits findByPrimaryKey(long creditTransferLimitIndex)
            throws com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException
    {
        return getPersistence().findByPrimaryKey(creditTransferLimitIndex);
    }


    /**
     * Returns the credit transfer limits with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits, or <code>null</code> if a credit transfer
     *         limits with the primary key could not be found
     */
    public static CreditTransferLimits fetchByPrimaryKey(long creditTransferLimitIndex)
    {
        return getPersistence().fetchByPrimaryKey(creditTransferLimitIndex);
    }


    /**
     * Returns all the credit transfer limitses.
     *
     * @return the credit transfer limitses
     */
    public static List<CreditTransferLimits> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of credit transfer limitses
     */
    public static List<CreditTransferLimits> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit transfer limitses
     */
    public static List<CreditTransferLimits> findAll(int start, int end, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit transfer limitses
     */
    public static List<CreditTransferLimits> findAll(int start, int end, OrderByComparator<CreditTransferLimits> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the credit transfer limitses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of credit transfer limitses.
     *
     * @return the number of credit transfer limitses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CreditTransferLimitsPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CreditTransferLimitsPersistence, CreditTransferLimitsPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CreditTransferLimitsPersistence.class);
        ServiceTracker<CreditTransferLimitsPersistence, CreditTransferLimitsPersistence> serviceTracker = new ServiceTracker<CreditTransferLimitsPersistence, CreditTransferLimitsPersistence>(
                bundle.getBundleContext(), CreditTransferLimitsPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}