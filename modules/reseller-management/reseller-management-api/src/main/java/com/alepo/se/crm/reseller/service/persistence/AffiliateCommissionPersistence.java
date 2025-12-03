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

import com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException;
import com.alepo.se.crm.reseller.model.AffiliateCommission;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the affiliate commission service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliateCommissionUtil
 * @generated
 */
@ProviderType
public interface AffiliateCommissionPersistence extends BasePersistence<AffiliateCommission>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AffiliateCommissionUtil} to access the affiliate commission persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the affiliate commissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate commissions
     */
    public java.util.List<AffiliateCommission> findByCompanyId(long companyId);


    /**
     * Returns a range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of matching affiliate commissions
     */
    public java.util.List<AffiliateCommission> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate commissions
     */
    public java.util.List<AffiliateCommission> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate commissions
     */
    public java.util.List<AffiliateCommission> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate commission
     * @throws NoSuchAffiliateCommissionException if a matching affiliate commission could
     *             not be found
     */
    public AffiliateCommission findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator) throws NoSuchAffiliateCommissionException;


    /**
     * Returns the first affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate commission, or <code>null</code> if a matching
     *         affiliate commission could not be found
     */
    public AffiliateCommission fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator);


    /**
     * Returns the last affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate commission
     * @throws NoSuchAffiliateCommissionException if a matching affiliate commission could
     *             not be found
     */
    public AffiliateCommission findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator) throws NoSuchAffiliateCommissionException;


    /**
     * Returns the last affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate commission, or <code>null</code> if a matching
     *         affiliate commission could not be found
     */
    public AffiliateCommission fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator);


    /**
     * Returns the affiliate commissions before and after the current affiliate commission
     * in the ordered set where companyId = &#63;.
     *
     * @param affiliateCommissionIndex the primary key of the current affiliate commission
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    public AffiliateCommission[] findByCompanyId_PrevAndNext(long affiliateCommissionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator) throws NoSuchAffiliateCommissionException;


    /**
     * Removes all the affiliate commissions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of affiliate commissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate commissions
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the affiliate commission in the entity cache if it is enabled.
     *
     * @param affiliateCommission the affiliate commission
     */
    public void cacheResult(AffiliateCommission affiliateCommission);


    /**
     * Caches the affiliate commissions in the entity cache if it is enabled.
     *
     * @param affiliateCommissions the affiliate commissions
     */
    public void cacheResult(java.util.List<AffiliateCommission> affiliateCommissions);


    /**
     * Creates a new affiliate commission with the primary key. Does not add the affiliate
     * commission to the database.
     *
     * @param affiliateCommissionIndex the primary key for the new affiliate commission
     * @return the new affiliate commission
     */
    public AffiliateCommission create(long affiliateCommissionIndex);


    /**
     * Removes the affiliate commission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission that was removed
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    public AffiliateCommission remove(long affiliateCommissionIndex) throws NoSuchAffiliateCommissionException;


    public AffiliateCommission updateImpl(AffiliateCommission affiliateCommission);


    /**
     * Returns the affiliate commission with the primary key or throws a
     * <code>NoSuchAffiliateCommissionException</code> if it could not be found.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    public AffiliateCommission findByPrimaryKey(long affiliateCommissionIndex) throws NoSuchAffiliateCommissionException;


    /**
     * Returns the affiliate commission with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission, or <code>null</code> if a affiliate commission
     *         with the primary key could not be found
     */
    public AffiliateCommission fetchByPrimaryKey(long affiliateCommissionIndex);


    /**
     * Returns all the affiliate commissions.
     *
     * @return the affiliate commissions
     */
    public java.util.List<AffiliateCommission> findAll();


    /**
     * Returns a range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of affiliate commissions
     */
    public java.util.List<AffiliateCommission> findAll(int start, int end);


    /**
     * Returns an ordered range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate commissions
     */
    public java.util.List<AffiliateCommission> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate commissions
     */
    public java.util.List<AffiliateCommission> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliateCommission> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the affiliate commissions from the database.
     */
    public void removeAll();


    /**
     * Returns the number of affiliate commissions.
     *
     * @return the number of affiliate commissions
     */
    public int countAll();
}