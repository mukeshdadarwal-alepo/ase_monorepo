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

import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bank types service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankTypesUtil
 * @generated
 */
@ProviderType
public interface BankTypesPersistence extends BasePersistence<BankTypes>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link BankTypesUtil}
     * to access the bank types persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the bank typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank typeses
     */
    public java.util.List<BankTypes> findByCompanyId(long companyId);


    /**
     * Returns a range of all the bank typeses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    public java.util.List<BankTypes> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bank typeses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    public java.util.List<BankTypes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns an ordered range of all the bank typeses where companyId = &#63;.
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
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    public java.util.List<BankTypes> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException;


    /**
     * Returns the first bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    public BankTypes fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns the last bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException;


    /**
     * Returns the last bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where companyId = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public BankTypes[] findByCompanyId_PrevAndNext(long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException;


    /**
     * Removes all the bank typeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of bank typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    public int countByCompanyId(long companyId);


    /**
     * Returns the bank types where bankTypeIndex = &#63; and companyId = &#63; or throws
     * a <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByBankCategory(long bankTypeIndex, long companyId) throws NoSuchBankTypesException;


    /**
     * Returns the bank types where bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByBankCategory(long bankTypeIndex, long companyId);


    /**
     * Returns the bank types where bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByBankCategory(long bankTypeIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the bank types where bankTypeIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the bank types that was removed
     */
    public BankTypes removeByBankCategory(long bankTypeIndex, long companyId) throws NoSuchBankTypesException;


    /**
     * Returns the number of bank typeses where bankTypeIndex = &#63; and companyId =
     * &#63;.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    public int countByBankCategory(long bankTypeIndex, long companyId);


    /**
     * Returns the bank types where bankName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByBankName(String bankName, long companyId) throws NoSuchBankTypesException;


    /**
     * Returns the bank types where bankName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByBankName(String bankName, long companyId);


    /**
     * Returns the bank types where bankName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByBankName(String bankName, long companyId, boolean useFinderCache);


    /**
     * Removes the bank types where bankName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the bank types that was removed
     */
    public BankTypes removeByBankName(String bankName, long companyId) throws NoSuchBankTypesException;


    /**
     * Returns the number of bank typeses where bankName = &#63; and companyId = &#63;.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    public int countByBankName(String bankName, long companyId);


    /**
     * Returns all the bank typeses where isActive = &#63; and companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @return the matching bank typeses
     */
    public java.util.List<BankTypes> findByStatus(int isActive, long companyId);


    /**
     * Returns a range of all the bank typeses where isActive = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    public java.util.List<BankTypes> findByStatus(int isActive, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bank typeses where isActive = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    public java.util.List<BankTypes> findByStatus(int isActive, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns an ordered range of all the bank typeses where isActive = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    public java.util.List<BankTypes> findByStatus(int isActive, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bank types in the ordered set where isActive = &#63; and
     * companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByStatus_First(int isActive, long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException;


    /**
     * Returns the first bank types in the ordered set where isActive = &#63; and
     * companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    public BankTypes fetchByStatus_First(int isActive, long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns the last bank types in the ordered set where isActive = &#63; and companyId
     * = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByStatus_Last(int isActive, long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException;


    /**
     * Returns the last bank types in the ordered set where isActive = &#63; and companyId
     * = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByStatus_Last(int isActive, long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where isActive = &#63; and companyId = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public BankTypes[] findByStatus_PrevAndNext(long bankTypeIndex, int isActive, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException;


    /**
     * Removes all the bank typeses where isActive = &#63; and companyId = &#63; from the
     * database.
     *
     * @param isActive the is active
     * @param companyId the company ID
     */
    public void removeByStatus(int isActive, long companyId);


    /**
     * Returns the number of bank typeses where isActive = &#63; and companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    public int countByStatus(int isActive, long companyId);


    /**
     * Returns all the bank typeses where bankCategory = &#63; and companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @return the matching bank typeses
     */
    public java.util.List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId);


    /**
     * Returns a range of all the bank typeses where bankCategory = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    public java.util.List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the bank typeses where bankCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    public java.util.List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns an ordered range of all the bank typeses where bankCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    public java.util.List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByBankTypesByCategory_First(int bankCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException;


    /**
     * Returns the first bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    public BankTypes fetchByBankTypesByCategory_First(int bankCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns the last bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    public BankTypes findByBankTypesByCategory_Last(int bankCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException;


    /**
     * Returns the last bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    public BankTypes fetchByBankTypesByCategory_Last(int bankCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where bankCategory = &#63; and companyId = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public BankTypes[] findByBankTypesByCategory_PrevAndNext(long bankTypeIndex, int bankCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException;


    /**
     * Removes all the bank typeses where bankCategory = &#63; and companyId = &#63; from
     * the database.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     */
    public void removeByBankTypesByCategory(int bankCategory, long companyId);


    /**
     * Returns the number of bank typeses where bankCategory = &#63; and companyId =
     * &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    public int countByBankTypesByCategory(int bankCategory, long companyId);


    /**
     * Caches the bank types in the entity cache if it is enabled.
     *
     * @param bankTypes the bank types
     */
    public void cacheResult(BankTypes bankTypes);


    /**
     * Caches the bank typeses in the entity cache if it is enabled.
     *
     * @param bankTypeses the bank typeses
     */
    public void cacheResult(java.util.List<BankTypes> bankTypeses);


    /**
     * Creates a new bank types with the primary key. Does not add the bank types to the
     * database.
     *
     * @param bankTypeIndex the primary key for the new bank types
     * @return the new bank types
     */
    public BankTypes create(long bankTypeIndex);


    /**
     * Removes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types that was removed
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public BankTypes remove(long bankTypeIndex) throws NoSuchBankTypesException;


    public BankTypes updateImpl(BankTypes bankTypes);


    /**
     * Returns the bank types with the primary key or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    public BankTypes findByPrimaryKey(long bankTypeIndex) throws NoSuchBankTypesException;


    /**
     * Returns the bank types with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types, or <code>null</code> if a bank types with the primary key
     *         could not be found
     */
    public BankTypes fetchByPrimaryKey(long bankTypeIndex);


    /**
     * Returns all the bank typeses.
     *
     * @return the bank typeses
     */
    public java.util.List<BankTypes> findAll();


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
    public java.util.List<BankTypes> findAll(int start, int end);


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
    public java.util.List<BankTypes> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator);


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
    public java.util.List<BankTypes> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BankTypes> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the bank typeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of bank typeses.
     *
     * @return the number of bank typeses
     */
    public int countAll();
}