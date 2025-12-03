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

import com.alepo.se.crm.reseller.exception.NoSuchAffiliatesException;
import com.alepo.se.crm.reseller.model.Affiliates;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the affiliates service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatesUtil
 * @generated
 */
@ProviderType
public interface AffiliatesPersistence extends BasePersistence<Affiliates>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AffiliatesUtil} to access the affiliates persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or throws
     * a <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByAffiliateName(String affiliateName, long companyId) throws NoSuchAffiliatesException;


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByAffiliateName(String affiliateName, long companyId);


    /**
     * Returns the affiliates where affiliateName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByAffiliateName(String affiliateName, long companyId, boolean useFinderCache);


    /**
     * Removes the affiliates where affiliateName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the affiliates that was removed
     */
    public Affiliates removeByAffiliateName(String affiliateName, long companyId) throws NoSuchAffiliatesException;


    /**
     * Returns the number of affiliateses where affiliateName = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateName the affiliate name
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public int countByAffiliateName(String affiliateName, long companyId);


    /**
     * Returns all the affiliateses where accountStatus = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatus(int accountStatus, long companyId);


    /**
     * Returns a range of all the affiliateses where accountStatus = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatus(int accountStatus, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByAccountStatus_First(int accountStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    public Affiliates fetchByAccountStatus_First(int accountStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByAccountStatus_Last(int accountStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByAccountStatus_Last(int accountStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where accountStatus = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param accountStatus the account status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public Affiliates[] findByAccountStatus_PrevAndNext(long affiliateIndex, int accountStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Removes all the affiliateses where accountStatus = &#63; and companyId = &#63; from
     * the database.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     */
    public void removeByAccountStatus(int accountStatus, long companyId);


    /**
     * Returns the number of affiliateses where accountStatus = &#63; and companyId =
     * &#63;.
     *
     * @param accountStatus the account status
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public int countByAccountStatus(int accountStatus, long companyId);


    /**
     * Returns all the affiliateses where accountStatus = &#63; and partnerType = &#63;
     * and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId);


    /**
     * Returns a range of all the affiliateses where accountStatus = &#63; and partnerType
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
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns an ordered range of all the affiliateses where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    public java.util.List<Affiliates> findByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByAccountStatusAndPartnerType_First(int accountStatus, int partnerType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Returns the first affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    public Affiliates fetchByAccountStatusAndPartnerType_First(int accountStatus, int partnerType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByAccountStatusAndPartnerType_Last(int accountStatus, int partnerType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Returns the last affiliates in the ordered set where accountStatus = &#63; and
     * partnerType = &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByAccountStatusAndPartnerType_Last(int accountStatus, int partnerType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where accountStatus = &#63; and partnerType = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public Affiliates[] findByAccountStatusAndPartnerType_PrevAndNext(long affiliateIndex, int accountStatus, int partnerType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Removes all the affiliateses where accountStatus = &#63; and partnerType = &#63;
     * and companyId = &#63; from the database.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     */
    public void removeByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId);


    /**
     * Returns the number of affiliateses where accountStatus = &#63; and partnerType =
     * &#63; and companyId = &#63;.
     *
     * @param accountStatus the account status
     * @param partnerType the partner type
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public int countByAccountStatusAndPartnerType(int accountStatus, int partnerType, long companyId);


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or throws a
     * <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByMobileNumber(String phone, long companyId) throws NoSuchAffiliatesException;


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByMobileNumber(String phone, long companyId);


    /**
     * Returns the affiliates where phone = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByMobileNumber(String phone, long companyId, boolean useFinderCache);


    /**
     * Removes the affiliates where phone = &#63; and companyId = &#63; from the database.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the affiliates that was removed
     */
    public Affiliates removeByMobileNumber(String phone, long companyId) throws NoSuchAffiliatesException;


    /**
     * Returns the number of affiliateses where phone = &#63; and companyId = &#63;.
     *
     * @param phone the phone
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public int countByMobileNumber(String phone, long companyId);


    /**
     * Returns all the affiliateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliateses
     */
    public java.util.List<Affiliates> findByCompanyId(long companyId);


    /**
     * Returns a range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of matching affiliateses
     */
    public java.util.List<Affiliates> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliateses
     */
    public java.util.List<Affiliates> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns an ordered range of all the affiliateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliateses
     */
    public java.util.List<Affiliates> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator)
            throws NoSuchAffiliatesException;


    /**
     * Returns the first affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliates, or <code>null</code> if a matching
     *         affiliates could not be found
     */
    public Affiliates fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns the last affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates
     * @throws NoSuchAffiliatesException if a matching affiliates could not be found
     */
    public Affiliates findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator)
            throws NoSuchAffiliatesException;


    /**
     * Returns the last affiliates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliates, or <code>null</code> if a matching affiliates
     *         could not be found
     */
    public Affiliates fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns the affiliateses before and after the current affiliates in the ordered set
     * where companyId = &#63;.
     *
     * @param affiliateIndex the primary key of the current affiliates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public Affiliates[] findByCompanyId_PrevAndNext(long affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator) throws NoSuchAffiliatesException;


    /**
     * Removes all the affiliateses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of affiliateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliateses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the affiliates in the entity cache if it is enabled.
     *
     * @param affiliates the affiliates
     */
    public void cacheResult(Affiliates affiliates);


    /**
     * Caches the affiliateses in the entity cache if it is enabled.
     *
     * @param affiliateses the affiliateses
     */
    public void cacheResult(java.util.List<Affiliates> affiliateses);


    /**
     * Creates a new affiliates with the primary key. Does not add the affiliates to the
     * database.
     *
     * @param affiliateIndex the primary key for the new affiliates
     * @return the new affiliates
     */
    public Affiliates create(long affiliateIndex);


    /**
     * Removes the affiliates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates that was removed
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public Affiliates remove(long affiliateIndex) throws NoSuchAffiliatesException;


    public Affiliates updateImpl(Affiliates affiliates);


    /**
     * Returns the affiliates with the primary key or throws a
     * <code>NoSuchAffiliatesException</code> if it could not be found.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates
     * @throws NoSuchAffiliatesException if a affiliates with the primary key could not be
     *             found
     */
    public Affiliates findByPrimaryKey(long affiliateIndex) throws NoSuchAffiliatesException;


    /**
     * Returns the affiliates with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param affiliateIndex the primary key of the affiliates
     * @return the affiliates, or <code>null</code> if a affiliates with the primary key
     *         could not be found
     */
    public Affiliates fetchByPrimaryKey(long affiliateIndex);


    /**
     * Returns all the affiliateses.
     *
     * @return the affiliateses
     */
    public java.util.List<Affiliates> findAll();


    /**
     * Returns a range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @return the range of affiliateses
     */
    public java.util.List<Affiliates> findAll(int start, int end);


    /**
     * Returns an ordered range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliateses
     */
    public java.util.List<Affiliates> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator);


    /**
     * Returns an ordered range of all the affiliateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliateses
     * @param end the upper bound of the range of affiliateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliateses
     */
    public java.util.List<Affiliates> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<Affiliates> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the affiliateses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of affiliateses.
     *
     * @return the number of affiliateses
     */
    public int countAll();
}