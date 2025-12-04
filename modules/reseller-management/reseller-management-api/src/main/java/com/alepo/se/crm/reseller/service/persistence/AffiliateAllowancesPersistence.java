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
package com.alepo.se.crm.reseller.service.persistence;

import com.alepo.se.crm.reseller.exception.NoSuchAffiliateAllowancesException;
import com.alepo.se.crm.reseller.model.AffiliateAllowances;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the affiliate allowances service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateAllowancesUtil
 * @generated
 */
@ProviderType
public interface AffiliateAllowancesPersistence extends BasePersistence<AffiliateAllowances>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AffiliateAllowancesUtil} to access the affiliate allowances persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchAffiliateAllowancesException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public AffiliateAllowances findByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
            throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId);


    /**
     * Returns the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public AffiliateAllowances fetchByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the affiliate allowances where affiliateIndex = &#63; and bankTypeIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the affiliate allowances that was removed
     */
    public AffiliateAllowances removeByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId)
            throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the number of affiliate allowanceses where affiliateIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    public int countByAffiliateIndexAndBankTypeIndex(Long affiliateIndex, Long bankTypeIndex, long companyId);


    /**
     * Returns all the affiliate allowanceses where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId);


    /**
     * Returns a range of all the affiliate allowanceses where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate allowanceses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate allowanceses where affiliateIndex =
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
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByAffiliateIndex(Long affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public AffiliateAllowances findByAffiliateIndex_First(Long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the first affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public AffiliateAllowances fetchByAffiliateIndex_First(Long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns the last affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public AffiliateAllowances findByAffiliateIndex_Last(Long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the last affiliate allowances in the ordered set where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public AffiliateAllowances fetchByAffiliateIndex_Last(Long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns the affiliate allowanceses before and after the current affiliate
     * allowances in the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current affiliate allowances
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public AffiliateAllowances[] findByAffiliateIndex_PrevAndNext(long bankInstanceIndex, Long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException;


    /**
     * Removes all the affiliate allowanceses where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public void removeByAffiliateIndex(Long affiliateIndex, long companyId);


    /**
     * Returns the number of affiliate allowanceses where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    public int countByAffiliateIndex(Long affiliateIndex, long companyId);


    /**
     * Returns all the affiliate allowanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByCompanyId(long companyId);


    /**
     * Returns a range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate allowanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public AffiliateAllowances findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the first affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public AffiliateAllowances fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns the last affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a matching affiliate allowances could
     *             not be found
     */
    public AffiliateAllowances findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the last affiliate allowances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate allowances, or <code>null</code> if a matching
     *         affiliate allowances could not be found
     */
    public AffiliateAllowances fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns the affiliate allowanceses before and after the current affiliate
     * allowances in the ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current affiliate allowances
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public AffiliateAllowances[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator) throws NoSuchAffiliateAllowancesException;


    /**
     * Removes all the affiliate allowanceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of affiliate allowanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate allowanceses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the affiliate allowances in the entity cache if it is enabled.
     *
     * @param affiliateAllowances the affiliate allowances
     */
    public void cacheResult(AffiliateAllowances affiliateAllowances);


    /**
     * Caches the affiliate allowanceses in the entity cache if it is enabled.
     *
     * @param affiliateAllowanceses the affiliate allowanceses
     */
    public void cacheResult(java.util.List<AffiliateAllowances> affiliateAllowanceses);


    /**
     * Creates a new affiliate allowances with the primary key. Does not add the affiliate
     * allowances to the database.
     *
     * @param bankInstanceIndex the primary key for the new affiliate allowances
     * @return the new affiliate allowances
     */
    public AffiliateAllowances create(long bankInstanceIndex);


    /**
     * Removes the affiliate allowances with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances that was removed
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public AffiliateAllowances remove(long bankInstanceIndex) throws NoSuchAffiliateAllowancesException;


    public AffiliateAllowances updateImpl(AffiliateAllowances affiliateAllowances);


    /**
     * Returns the affiliate allowances with the primary key or throws a
     * <code>NoSuchAffiliateAllowancesException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances
     * @throws NoSuchAffiliateAllowancesException if a affiliate allowances with the
     *             primary key could not be found
     */
    public AffiliateAllowances findByPrimaryKey(long bankInstanceIndex) throws NoSuchAffiliateAllowancesException;


    /**
     * Returns the affiliate allowances with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the affiliate allowances
     * @return the affiliate allowances, or <code>null</code> if a affiliate allowances
     *         with the primary key could not be found
     */
    public AffiliateAllowances fetchByPrimaryKey(long bankInstanceIndex);


    /**
     * Returns all the affiliate allowanceses.
     *
     * @return the affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findAll();


    /**
     * Returns a range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @return the range of affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findAll(int start, int end);


    /**
     * Returns an ordered range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate allowanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateAllowancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate allowanceses
     * @param end the upper bound of the range of affiliate allowanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate allowanceses
     */
    public java.util.List<AffiliateAllowances> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateAllowances> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the affiliate allowanceses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of affiliate allowanceses.
     *
     * @return the number of affiliate allowanceses
     */
    public int countAll();
}