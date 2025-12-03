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
package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.model.BankTypes;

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
 * The persistence utility for the bank types service. This utility wraps
 * <code>com.alepo.se.crm.rc.service.persistence.impl.BankTypesPersistenceImpl</code> and
 * provides direct access to the database for CRUD operations. This utility should only be
 * used by the service layer, as it must operate within a transaction. Never access this
 * utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesPersistence
 * @generated
 */
public class BankTypesUtil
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
    public static void clearCache(BankTypes bankTypes)
    {
        getPersistence().clearCache(bankTypes);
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
    public static Map<Serializable, BankTypes> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BankTypes> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BankTypes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BankTypes> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BankTypes update(BankTypes bankTypes)
    {
        return getPersistence().update(bankTypes);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BankTypes update(BankTypes bankTypes, ServiceContext serviceContext)
    {
        return getPersistence().update(bankTypes, serviceContext);
    }


    /**
     * Returns the bank types where bankTypeIndex = &#63; or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankTypeIndex the bank type index
     * @return the matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public static BankTypes findByBankCategory(long bankTypeIndex) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByBankCategory(bankTypeIndex);
    }


    /**
     * Returns the bank types where bankTypeIndex = &#63; or returns <code>null</code> if
     * it could not be found. Uses the finder cache.
     *
     * @param bankTypeIndex the bank type index
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public static BankTypes fetchByBankCategory(long bankTypeIndex)
    {
        return getPersistence().fetchByBankCategory(bankTypeIndex);
    }


    /**
     * Returns the bank types where bankTypeIndex = &#63; or returns <code>null</code> if
     * it could not be found, optionally using the finder cache.
     *
     * @param bankTypeIndex the bank type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public static BankTypes fetchByBankCategory(long bankTypeIndex, boolean useFinderCache)
    {
        return getPersistence().fetchByBankCategory(bankTypeIndex, useFinderCache);
    }


    /**
     * Removes the bank types where bankTypeIndex = &#63; from the database.
     *
     * @param bankTypeIndex the bank type index
     * @return the bank types that was removed
     */
    public static BankTypes removeByBankCategory(long bankTypeIndex) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().removeByBankCategory(bankTypeIndex);
    }


    /**
     * Returns the number of bank typeses where bankTypeIndex = &#63;.
     *
     * @param bankTypeIndex the bank type index
     * @return the number of matching bank typeses
     */
    public static int countByBankCategory(long bankTypeIndex)
    {
        return getPersistence().countByBankCategory(bankTypeIndex);
    }


    /**
     * Returns the bank types where bankName = &#63; or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankName the bank name
     * @return the matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public static BankTypes findByBankName(String bankName) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByBankName(bankName);
    }


    /**
     * Returns the bank types where bankName = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param bankName the bank name
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public static BankTypes fetchByBankName(String bankName)
    {
        return getPersistence().fetchByBankName(bankName);
    }


    /**
     * Returns the bank types where bankName = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param bankName the bank name
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public static BankTypes fetchByBankName(String bankName, boolean useFinderCache)
    {
        return getPersistence().fetchByBankName(bankName, useFinderCache);
    }


    /**
     * Removes the bank types where bankName = &#63; from the database.
     *
     * @param bankName the bank name
     * @return the bank types that was removed
     */
    public static BankTypes removeByBankName(String bankName) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().removeByBankName(bankName);
    }


    /**
     * Returns the number of bank typeses where bankName = &#63;.
     *
     * @param bankName the bank name
     * @return the number of matching bank typeses
     */
    public static int countByBankName(String bankName)
    {
        return getPersistence().countByBankName(bankName);
    }


    /**
     * Returns all the bank typeses where isActive = &#63;.
     *
     * @param isActive the is active
     * @return the matching bank typeses
     */
    public static List<BankTypes> findByStatus(int isActive)
    {
        return getPersistence().findByStatus(isActive);
    }


    /**
     * Returns a range of all the bank typeses where isActive = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    public static List<BankTypes> findByStatus(int isActive, int start, int end)
    {
        return getPersistence().findByStatus(isActive, start, end);
    }


    /**
     * Returns an ordered range of all the bank typeses where isActive = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    public static List<BankTypes> findByStatus(int isActive, int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().findByStatus(isActive, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank typeses where isActive = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    public static List<BankTypes> findByStatus(int isActive, int start, int end, OrderByComparator<BankTypes> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByStatus(isActive, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank types in the ordered set where isActive = &#63;.
     *
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public static BankTypes findByStatus_First(int isActive, OrderByComparator<BankTypes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByStatus_First(isActive, orderByComparator);
    }


    /**
     * Returns the first bank types in the ordered set where isActive = &#63;.
     *
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    public static BankTypes fetchByStatus_First(int isActive, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().fetchByStatus_First(isActive, orderByComparator);
    }


    /**
     * Returns the last bank types in the ordered set where isActive = &#63;.
     *
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public static BankTypes findByStatus_Last(int isActive, OrderByComparator<BankTypes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByStatus_Last(isActive, orderByComparator);
    }


    /**
     * Returns the last bank types in the ordered set where isActive = &#63;.
     *
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public static BankTypes fetchByStatus_Last(int isActive, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().fetchByStatus_Last(isActive, orderByComparator);
    }


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where isActive = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param isActive the is active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public static BankTypes[] findByStatus_PrevAndNext(long bankTypeIndex, int isActive, OrderByComparator<BankTypes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByStatus_PrevAndNext(bankTypeIndex, isActive, orderByComparator);
    }


    /**
     * Removes all the bank typeses where isActive = &#63; from the database.
     *
     * @param isActive the is active
     */
    public static void removeByStatus(int isActive)
    {
        getPersistence().removeByStatus(isActive);
    }


    /**
     * Returns the number of bank typeses where isActive = &#63;.
     *
     * @param isActive the is active
     * @return the number of matching bank typeses
     */
    public static int countByStatus(int isActive)
    {
        return getPersistence().countByStatus(isActive);
    }


    /**
     * Returns all the bank typeses where bankCategory = &#63;.
     *
     * @param bankCategory the bank category
     * @return the matching bank typeses
     */
    public static List<BankTypes> findByBankTypesByCategory(int bankCategory)
    {
        return getPersistence().findByBankTypesByCategory(bankCategory);
    }


    /**
     * Returns a range of all the bank typeses where bankCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    public static List<BankTypes> findByBankTypesByCategory(int bankCategory, int start, int end)
    {
        return getPersistence().findByBankTypesByCategory(bankCategory, start, end);
    }


    /**
     * Returns an ordered range of all the bank typeses where bankCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    public static List<BankTypes> findByBankTypesByCategory(int bankCategory, int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().findByBankTypesByCategory(bankCategory, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank typeses where bankCategory = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    public static List<BankTypes> findByBankTypesByCategory(int bankCategory, int start, int end, OrderByComparator<BankTypes> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByBankTypesByCategory(bankCategory, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first bank types in the ordered set where bankCategory = &#63;.
     *
     * @param bankCategory the bank category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public static BankTypes findByBankTypesByCategory_First(int bankCategory, OrderByComparator<BankTypes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByBankTypesByCategory_First(bankCategory, orderByComparator);
    }


    /**
     * Returns the first bank types in the ordered set where bankCategory = &#63;.
     *
     * @param bankCategory the bank category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    public static BankTypes fetchByBankTypesByCategory_First(int bankCategory, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().fetchByBankTypesByCategory_First(bankCategory, orderByComparator);
    }


    /**
     * Returns the last bank types in the ordered set where bankCategory = &#63;.
     *
     * @param bankCategory the bank category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public static BankTypes findByBankTypesByCategory_Last(int bankCategory, OrderByComparator<BankTypes> orderByComparator)
            throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByBankTypesByCategory_Last(bankCategory, orderByComparator);
    }


    /**
     * Returns the last bank types in the ordered set where bankCategory = &#63;.
     *
     * @param bankCategory the bank category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public static BankTypes fetchByBankTypesByCategory_Last(int bankCategory, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().fetchByBankTypesByCategory_Last(bankCategory, orderByComparator);
    }


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where bankCategory = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param bankCategory the bank category
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public static BankTypes[] findByBankTypesByCategory_PrevAndNext(long bankTypeIndex, int bankCategory,
            OrderByComparator<BankTypes> orderByComparator) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByBankTypesByCategory_PrevAndNext(bankTypeIndex, bankCategory, orderByComparator);
    }


    /**
     * Removes all the bank typeses where bankCategory = &#63; from the database.
     *
     * @param bankCategory the bank category
     */
    public static void removeByBankTypesByCategory(int bankCategory)
    {
        getPersistence().removeByBankTypesByCategory(bankCategory);
    }


    /**
     * Returns the number of bank typeses where bankCategory = &#63;.
     *
     * @param bankCategory the bank category
     * @return the number of matching bank typeses
     */
    public static int countByBankTypesByCategory(int bankCategory)
    {
        return getPersistence().countByBankTypesByCategory(bankCategory);
    }


    /**
     * Caches the bank types in the entity cache if it is enabled.
     *
     * @param bankTypes the bank types
     */
    public static void cacheResult(BankTypes bankTypes)
    {
        getPersistence().cacheResult(bankTypes);
    }


    /**
     * Caches the bank typeses in the entity cache if it is enabled.
     *
     * @param bankTypeses the bank typeses
     */
    public static void cacheResult(List<BankTypes> bankTypeses)
    {
        getPersistence().cacheResult(bankTypeses);
    }


    /**
     * Creates a new bank types with the primary key. Does not add the bank types to the
     * database.
     *
     * @param bankTypeIndex the primary key for the new bank types
     * @return the new bank types
     */
    public static BankTypes create(long bankTypeIndex)
    {
        return getPersistence().create(bankTypeIndex);
    }


    /**
     * Removes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types that was removed
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public static BankTypes remove(long bankTypeIndex) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().remove(bankTypeIndex);
    }


    public static BankTypes updateImpl(BankTypes bankTypes)
    {
        return getPersistence().updateImpl(bankTypes);
    }


    /**
     * Returns the bank types with the primary key or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public static BankTypes findByPrimaryKey(long bankTypeIndex) throws com.alepo.se.crm.rc.exception.NoSuchBankTypesException
    {
        return getPersistence().findByPrimaryKey(bankTypeIndex);
    }


    /**
     * Returns the bank types with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types, or <code>null</code> if a bank types with the primary key
     *         could not be found
     */
    public static BankTypes fetchByPrimaryKey(long bankTypeIndex)
    {
        return getPersistence().fetchByPrimaryKey(bankTypeIndex);
    }


    /**
     * Returns all the bank typeses.
     *
     * @return the bank typeses
     */
    public static List<BankTypes> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the bank typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of bank typeses
     */
    public static List<BankTypes> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the bank typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank typeses
     */
    public static List<BankTypes> findAll(int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the bank typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank typeses
     */
    public static List<BankTypes> findAll(int start, int end, OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the bank typeses from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of bank typeses.
     *
     * @return the number of bank typeses
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BankTypesPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BankTypesPersistence, BankTypesPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BankTypesPersistence.class);
        ServiceTracker<BankTypesPersistence, BankTypesPersistence> serviceTracker = new ServiceTracker<BankTypesPersistence, BankTypesPersistence>(
                bundle.getBundleContext(), BankTypesPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}