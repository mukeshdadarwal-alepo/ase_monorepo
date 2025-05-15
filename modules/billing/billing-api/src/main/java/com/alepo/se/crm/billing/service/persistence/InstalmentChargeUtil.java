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
package com.alepo.se.crm.billing.service.persistence;

import com.alepo.se.crm.billing.model.InstalmentCharge;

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
 * The persistence utility for the instalment charge service. This utility wraps
 * <code>com.alepo.se.crm.billing.service.persistence.impl.InstalmentChargePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentChargePersistence
 * @generated
 */
public class InstalmentChargeUtil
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
    public static void clearCache(InstalmentCharge instalmentCharge)
    {
        getPersistence().clearCache(instalmentCharge);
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
    public static Map<Serializable, InstalmentCharge> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<InstalmentCharge> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<InstalmentCharge> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<InstalmentCharge> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static InstalmentCharge update(InstalmentCharge instalmentCharge)
    {
        return getPersistence().update(instalmentCharge);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static InstalmentCharge update(InstalmentCharge instalmentCharge, ServiceContext serviceContext)
    {
        return getPersistence().update(instalmentCharge, serviceContext);
    }


    /**
     * Returns all the instalment charges where userIndex = &#63; and productIndex = &#63;
     * and serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @return the matching instalment charges
     */
    public static List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId)
    {
        return getPersistence().findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId);
    }


    /**
     * Returns a range of all the instalment charges where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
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
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of matching instalment charges
     */
    public static List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, int start, int end)
    {
        return getPersistence().findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the instalment charges where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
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
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching instalment charges
     */
    public static List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, int start, int end, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the instalment charges where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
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
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching instalment charges
     */
    public static List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, int start, int end, OrderByComparator<InstalmentCharge> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    public static InstalmentCharge findByBalanceSetupFee_First(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByBalanceSetupFee_First(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, orderByComparator);
    }


    /**
     * Returns the first instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    public static InstalmentCharge fetchByBalanceSetupFee_First(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().fetchByBalanceSetupFee_First(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, orderByComparator);
    }


    /**
     * Returns the last instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    public static InstalmentCharge findByBalanceSetupFee_Last(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByBalanceSetupFee_Last(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, orderByComparator);
    }


    /**
     * Returns the last instalment charge in the ordered set where userIndex = &#63; and
     * productIndex = &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    public static InstalmentCharge fetchByBalanceSetupFee_Last(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().fetchByBalanceSetupFee_Last(userIndex, productIndex, serviceOptionIndex, chargeType, companyId, orderByComparator);
    }


    /**
     * Returns the instalment charges before and after the current instalment charge in
     * the ordered set where userIndex = &#63; and productIndex = &#63; and
     * serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63;.
     *
     * @param instalmentChargeIndex the primary key of the current instalment charge
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    public static InstalmentCharge[] findByBalanceSetupFee_PrevAndNext(long instalmentChargeIndex, Long userIndex, Long productIndex,
            Long serviceOptionIndex, int chargeType, long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByBalanceSetupFee_PrevAndNext(instalmentChargeIndex, userIndex, productIndex, serviceOptionIndex, chargeType,
                companyId, orderByComparator);
    }


    /**
     * Removes all the instalment charges where userIndex = &#63; and productIndex = &#63;
     * and serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63; from
     * the database.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     */
    public static void removeByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId)
    {
        getPersistence().removeByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId);
    }


    /**
     * Returns the number of instalment charges where userIndex = &#63; and productIndex =
     * &#63; and serviceOptionIndex = &#63; and chargeType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param productIndex the product index
     * @param serviceOptionIndex the service option index
     * @param chargeType the charge type
     * @param companyId the company ID
     * @return the number of matching instalment charges
     */
    public static int countByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId)
    {
        return getPersistence().countByBalanceSetupFee(userIndex, productIndex, serviceOptionIndex, chargeType, companyId);
    }


    /**
     * Returns all the instalment charges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching instalment charges
     */
    public static List<InstalmentCharge> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the instalment charges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of matching instalment charges
     */
    public static List<InstalmentCharge> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the instalment charges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching instalment charges
     */
    public static List<InstalmentCharge> findByCompanyId(long companyId, int start, int end, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the instalment charges where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching instalment charges
     */
    public static List<InstalmentCharge> findByCompanyId(long companyId, int start, int end, OrderByComparator<InstalmentCharge> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    public static InstalmentCharge findByCompanyId_First(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    public static InstalmentCharge fetchByCompanyId_First(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge
     * @throws NoSuchInstalmentChargeException if a matching instalment charge could not
     *             be found
     */
    public static InstalmentCharge findByCompanyId_Last(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
            throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    public static InstalmentCharge fetchByCompanyId_Last(long companyId, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the instalment charges before and after the current instalment charge in
     * the ordered set where companyId = &#63;.
     *
     * @param instalmentChargeIndex the primary key of the current instalment charge
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    public static InstalmentCharge[] findByCompanyId_PrevAndNext(long instalmentChargeIndex, long companyId,
            OrderByComparator<InstalmentCharge> orderByComparator) throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByCompanyId_PrevAndNext(instalmentChargeIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the instalment charges where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of instalment charges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching instalment charges
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the instalment charge in the entity cache if it is enabled.
     *
     * @param instalmentCharge the instalment charge
     */
    public static void cacheResult(InstalmentCharge instalmentCharge)
    {
        getPersistence().cacheResult(instalmentCharge);
    }


    /**
     * Caches the instalment charges in the entity cache if it is enabled.
     *
     * @param instalmentCharges the instalment charges
     */
    public static void cacheResult(List<InstalmentCharge> instalmentCharges)
    {
        getPersistence().cacheResult(instalmentCharges);
    }


    /**
     * Creates a new instalment charge with the primary key. Does not add the instalment
     * charge to the database.
     *
     * @param instalmentChargeIndex the primary key for the new instalment charge
     * @return the new instalment charge
     */
    public static InstalmentCharge create(long instalmentChargeIndex)
    {
        return getPersistence().create(instalmentChargeIndex);
    }


    /**
     * Removes the instalment charge with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge that was removed
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    public static InstalmentCharge remove(long instalmentChargeIndex) throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().remove(instalmentChargeIndex);
    }


    public static InstalmentCharge updateImpl(InstalmentCharge instalmentCharge)
    {
        return getPersistence().updateImpl(instalmentCharge);
    }


    /**
     * Returns the instalment charge with the primary key or throws a
     * <code>NoSuchInstalmentChargeException</code> if it could not be found.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    public static InstalmentCharge findByPrimaryKey(long instalmentChargeIndex)
            throws com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException
    {
        return getPersistence().findByPrimaryKey(instalmentChargeIndex);
    }


    /**
     * Returns the instalment charge with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge, or <code>null</code> if a instalment charge with the
     *         primary key could not be found
     */
    public static InstalmentCharge fetchByPrimaryKey(long instalmentChargeIndex)
    {
        return getPersistence().fetchByPrimaryKey(instalmentChargeIndex);
    }


    /**
     * Returns all the instalment charges.
     *
     * @return the instalment charges
     */
    public static List<InstalmentCharge> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the instalment charges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @return the range of instalment charges
     */
    public static List<InstalmentCharge> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the instalment charges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of instalment charges
     */
    public static List<InstalmentCharge> findAll(int start, int end, OrderByComparator<InstalmentCharge> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the instalment charges.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InstalmentChargeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of instalment charges
     * @param end the upper bound of the range of instalment charges (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of instalment charges
     */
    public static List<InstalmentCharge> findAll(int start, int end, OrderByComparator<InstalmentCharge> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the instalment charges from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of instalment charges.
     *
     * @return the number of instalment charges
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static InstalmentChargePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<InstalmentChargePersistence, InstalmentChargePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(InstalmentChargePersistence.class);
        ServiceTracker<InstalmentChargePersistence, InstalmentChargePersistence> serviceTracker = new ServiceTracker<InstalmentChargePersistence, InstalmentChargePersistence>(
                bundle.getBundleContext(), InstalmentChargePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}