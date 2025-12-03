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

import com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the accounts switch fees service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountsSwitchFeesUtil
 * @generated
 */
@ProviderType
public interface AccountsSwitchFeesPersistence extends BasePersistence<AccountsSwitchFees>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AccountsSwitchFeesUtil} to access the accounts switch fees persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the accounts switch feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findByCompanyId(long companyId);


    /**
     * Returns a range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of matching accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator);


    /**
     * Returns an ordered range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a matching accounts switch fees could
     *             not be found
     */
    public AccountsSwitchFees findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator) throws NoSuchAccountsSwitchFeesException;


    /**
     * Returns the first accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching accounts switch fees, or <code>null</code> if a matching
     *         accounts switch fees could not be found
     */
    public AccountsSwitchFees fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator);


    /**
     * Returns the last accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a matching accounts switch fees could
     *             not be found
     */
    public AccountsSwitchFees findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator) throws NoSuchAccountsSwitchFeesException;


    /**
     * Returns the last accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching accounts switch fees, or <code>null</code> if a matching
     *         accounts switch fees could not be found
     */
    public AccountsSwitchFees fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator);


    /**
     * Returns the accounts switch feeses before and after the current accounts switch
     * fees in the ordered set where companyId = &#63;.
     *
     * @param accountsSwitchFeesIndex the primary key of the current accounts switch fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    public AccountsSwitchFees[] findByCompanyId_PrevAndNext(long accountsSwitchFeesIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator) throws NoSuchAccountsSwitchFeesException;


    /**
     * Removes all the accounts switch feeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of accounts switch feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching accounts switch feeses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the accounts switch fees in the entity cache if it is enabled.
     *
     * @param accountsSwitchFees the accounts switch fees
     */
    public void cacheResult(AccountsSwitchFees accountsSwitchFees);


    /**
     * Caches the accounts switch feeses in the entity cache if it is enabled.
     *
     * @param accountsSwitchFeeses the accounts switch feeses
     */
    public void cacheResult(java.util.List<AccountsSwitchFees> accountsSwitchFeeses);


    /**
     * Creates a new accounts switch fees with the primary key. Does not add the accounts
     * switch fees to the database.
     *
     * @param accountsSwitchFeesIndex the primary key for the new accounts switch fees
     * @return the new accounts switch fees
     */
    public AccountsSwitchFees create(long accountsSwitchFeesIndex);


    /**
     * Removes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    public AccountsSwitchFees remove(long accountsSwitchFeesIndex) throws NoSuchAccountsSwitchFeesException;


    public AccountsSwitchFees updateImpl(AccountsSwitchFees accountsSwitchFees);


    /**
     * Returns the accounts switch fees with the primary key or throws a
     * <code>NoSuchAccountsSwitchFeesException</code> if it could not be found.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    public AccountsSwitchFees findByPrimaryKey(long accountsSwitchFeesIndex) throws NoSuchAccountsSwitchFeesException;


    /**
     * Returns the accounts switch fees with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees, or <code>null</code> if a accounts switch fees
     *         with the primary key could not be found
     */
    public AccountsSwitchFees fetchByPrimaryKey(long accountsSwitchFeesIndex);


    /**
     * Returns all the accounts switch feeses.
     *
     * @return the accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findAll();


    /**
     * Returns a range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findAll(int start, int end);


    /**
     * Returns an ordered range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator);


    /**
     * Returns an ordered range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of accounts switch feeses
     */
    public java.util.List<AccountsSwitchFees> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AccountsSwitchFees> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the accounts switch feeses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of accounts switch feeses.
     *
     * @return the number of accounts switch feeses
     */
    public int countAll();
}