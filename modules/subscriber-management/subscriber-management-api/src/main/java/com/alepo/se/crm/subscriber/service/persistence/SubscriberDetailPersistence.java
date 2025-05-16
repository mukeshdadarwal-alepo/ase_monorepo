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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberDetailException;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the subscriber detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SubscriberDetailUtil
 * @generated
 */
@ProviderType
public interface SubscriberDetailPersistence extends BasePersistence<SubscriberDetail>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SubscriberDetailUtil} to access the subscriber detail persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or throws
     * a <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByMobile(String mobile, long companyId) throws NoSuchSubscriberDetailException;


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByMobile(String mobile, long companyId);


    /**
     * Returns the subscriber detail where mobile = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByMobile(String mobile, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber detail where mobile = &#63; and companyId = &#63; from the
     * database.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the subscriber detail that was removed
     */
    public SubscriberDetail removeByMobile(String mobile, long companyId) throws NoSuchSubscriberDetailException;


    /**
     * Returns the number of subscriber details where mobile = &#63; and companyId =
     * &#63;.
     *
     * @param mobile the mobile
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public int countByMobile(String mobile, long companyId);


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByEmail(String email, long companyId) throws NoSuchSubscriberDetailException;


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByEmail(String email, long companyId);


    /**
     * Returns the subscriber detail where email = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param email the email
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByEmail(String email, long companyId, boolean useFinderCache);


    /**
     * Removes the subscriber detail where email = &#63; and companyId = &#63; from the
     * database.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the subscriber detail that was removed
     */
    public SubscriberDetail removeByEmail(String email, long companyId) throws NoSuchSubscriberDetailException;


    /**
     * Returns the number of subscriber details where email = &#63; and companyId = &#63;.
     *
     * @param email the email
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public int countByEmail(String email, long companyId);


    /**
     * Returns all the subscriber details where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId);


    /**
     * Returns a range of all the subscriber details where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber details where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber details where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByAffiliateIndex(int affiliateIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByAffiliateIndex_First(int affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Returns the first subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByAffiliateIndex_First(int affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns the last subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByAffiliateIndex_Last(int affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Returns the last subscriber detail in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByAffiliateIndex_Last(int affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public SubscriberDetail[] findByAffiliateIndex_PrevAndNext(long userIndex, int affiliateIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Removes all the subscriber details where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    public void removeByAffiliateIndex(int affiliateIndex, long companyId);


    /**
     * Returns the number of subscriber details where affiliateIndex = &#63; and companyId
     * = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public int countByAffiliateIndex(int affiliateIndex, long companyId);


    /**
     * Returns all the subscriber details where mbrUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId);


    /**
     * Returns a range of all the subscriber details where mbrUserIndex = &#63; and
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
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber details where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber details where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByChlidSubscribers(int mbrUserIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByChlidSubscribers_First(int mbrUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Returns the first subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByChlidSubscribers_First(int mbrUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns the last subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByChlidSubscribers_Last(int mbrUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Returns the last subscriber detail in the ordered set where mbrUserIndex = &#63;
     * and companyId = &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByChlidSubscribers_Last(int mbrUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where mbrUserIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public SubscriberDetail[] findByChlidSubscribers_PrevAndNext(long userIndex, int mbrUserIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Removes all the subscriber details where mbrUserIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     */
    public void removeByChlidSubscribers(int mbrUserIndex, long companyId);


    /**
     * Returns the number of subscriber details where mbrUserIndex = &#63; and companyId =
     * &#63;.
     *
     * @param mbrUserIndex the mbr user index
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public int countByChlidSubscribers(int mbrUserIndex, long companyId);


    /**
     * Returns all the subscriber details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByCompanyId(long companyId);


    /**
     * Returns a range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber details where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber details
     */
    public java.util.List<SubscriberDetail> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Returns the first subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns the last subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail
     * @throws NoSuchSubscriberDetailException if a matching subscriber detail could not
     *             be found
     */
    public SubscriberDetail findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator)
            throws NoSuchSubscriberDetailException;


    /**
     * Returns the last subscriber detail in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber detail, or <code>null</code> if a matching
     *         subscriber detail could not be found
     */
    public SubscriberDetail fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns the subscriber details before and after the current subscriber detail in
     * the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public SubscriberDetail[] findByCompanyId_PrevAndNext(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator) throws NoSuchSubscriberDetailException;


    /**
     * Removes all the subscriber details where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of subscriber details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber details
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the subscriber detail in the entity cache if it is enabled.
     *
     * @param subscriberDetail the subscriber detail
     */
    public void cacheResult(SubscriberDetail subscriberDetail);


    /**
     * Caches the subscriber details in the entity cache if it is enabled.
     *
     * @param subscriberDetails the subscriber details
     */
    public void cacheResult(java.util.List<SubscriberDetail> subscriberDetails);


    /**
     * Creates a new subscriber detail with the primary key. Does not add the subscriber
     * detail to the database.
     *
     * @param userIndex the primary key for the new subscriber detail
     * @return the new subscriber detail
     */
    public SubscriberDetail create(long userIndex);


    /**
     * Removes the subscriber detail with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail that was removed
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public SubscriberDetail remove(long userIndex) throws NoSuchSubscriberDetailException;


    public SubscriberDetail updateImpl(SubscriberDetail subscriberDetail);


    /**
     * Returns the subscriber detail with the primary key or throws a
     * <code>NoSuchSubscriberDetailException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail
     * @throws NoSuchSubscriberDetailException if a subscriber detail with the primary key
     *             could not be found
     */
    public SubscriberDetail findByPrimaryKey(long userIndex) throws NoSuchSubscriberDetailException;


    /**
     * Returns the subscriber detail with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userIndex the primary key of the subscriber detail
     * @return the subscriber detail, or <code>null</code> if a subscriber detail with the
     *         primary key could not be found
     */
    public SubscriberDetail fetchByPrimaryKey(long userIndex);


    /**
     * Returns all the subscriber details.
     *
     * @return the subscriber details
     */
    public java.util.List<SubscriberDetail> findAll();


    /**
     * Returns a range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @return the range of subscriber details
     */
    public java.util.List<SubscriberDetail> findAll(int start, int end);


    /**
     * Returns an ordered range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber details
     */
    public java.util.List<SubscriberDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator);


    /**
     * Returns an ordered range of all the subscriber details.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber details
     * @param end the upper bound of the range of subscriber details (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber details
     */
    public java.util.List<SubscriberDetail> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SubscriberDetail> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the subscriber details from the database.
     */
    public void removeAll();


    /**
     * Returns the number of subscriber details.
     *
     * @return the number of subscriber details
     */
    public int countAll();
}