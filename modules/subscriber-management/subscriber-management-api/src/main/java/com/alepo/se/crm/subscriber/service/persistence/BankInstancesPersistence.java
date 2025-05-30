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

import com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException;
import com.alepo.se.crm.subscriber.model.BankInstances;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the bank instances service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesUtil
 * @generated
 */
@ProviderType
public interface BankInstancesPersistence extends BasePersistence<BankInstances>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BankInstancesUtil} to access the bank instances persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public java.util.List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId);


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
    public java.util.List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end);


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
    public java.util.List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findBySubscriberBanks_First(String crmSystemId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberBanks_First(String crmSystemId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findBySubscriberBanks_Last(String crmSystemId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberBanks_Last(String crmSystemId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findBySubscriberBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     */
    public void removeBySubscriberBanks(String crmSystemId, long companyId);


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countBySubscriberBanks(String crmSystemId, long companyId);


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public java.util.List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId);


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
    public java.util.List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end);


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
    public java.util.List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findBySubscriberActiveBanks_First(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberActiveBanks_First(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findBySubscriberActiveBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    public void removeBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId);


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId);


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public java.util.List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId);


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
    public java.util.List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end);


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
    public java.util.List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findBySubscriberExpiredBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    public void removeBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId);


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId);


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
    public BankInstances findBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
            throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId);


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
    public BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    public BankInstances removeBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
            throws NoSuchBankInstancesException;


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId);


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
    public BankInstances findByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId);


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
    public BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId, boolean useFinderCache);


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
    public BankInstances removeByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId) throws NoSuchBankInstancesException;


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
    public int countByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices, long companyId);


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
    public java.util.List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId);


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
    public java.util.List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId, int start, int end);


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
    public java.util.List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findByServiceTransactionIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException;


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
    public void removeByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex, long companyId);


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
    public int countByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex, long companyId);


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public java.util.List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId);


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
    public java.util.List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start,
            int end);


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
    public java.util.List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findBySubscriberBankofNagetiveBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Double balance,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     */
    public void removeBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId);


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and balance &lt;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId);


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
    public java.util.List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId);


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
    public java.util.List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start,
            int end);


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
    public java.util.List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findByWalletBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long bankTypeIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     */
    public void removeByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId);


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
    public int countByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId);


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            int start, int end);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findBySubscriptionIdentifierIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId, long subscriptionIdentifierIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     */
    public void removeBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId);


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, int start, int end);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex,
            Date validityDate, long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator,
            boolean useFinderCache);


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
    public BankInstances findBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findBySubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long subscriptionIdentifierIndex, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public void removeBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId);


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
    public int countBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate, long companyId);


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
    public BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId);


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
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId, boolean useFinderCache);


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
    public BankInstances removeByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId) throws NoSuchBankInstancesException;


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
    public int countByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId);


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
    public java.util.List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId);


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
    public java.util.List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end);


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
    public java.util.List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex, Date validityDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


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
    public void removeByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId);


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
    public int countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            Date validityDate, long companyId);


    /**
     * Returns all the bank instanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    public java.util.List<BankInstances> findByCompanyId(long companyId);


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
    public java.util.List<BankInstances> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<BankInstances> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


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
    public BankInstances findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException;


    /**
     * Returns the first bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public BankInstances fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException;


    /**
     * Returns the last bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    public BankInstances fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public BankInstances[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException;


    /**
     * Removes all the bank instanceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of bank instanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the bank instances in the entity cache if it is enabled.
     *
     * @param bankInstances the bank instances
     */
    public void cacheResult(BankInstances bankInstances);


    /**
     * Caches the bank instanceses in the entity cache if it is enabled.
     *
     * @param bankInstanceses the bank instanceses
     */
    public void cacheResult(java.util.List<BankInstances> bankInstanceses);


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    public BankInstances create(long bankInstanceIndex);


    /**
     * Removes the bank instances with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances that was removed
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public BankInstances remove(long bankInstanceIndex) throws NoSuchBankInstancesException;


    public BankInstances updateImpl(BankInstances bankInstances);


    /**
     * Returns the bank instances with the primary key or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    public BankInstances findByPrimaryKey(long bankInstanceIndex) throws NoSuchBankInstancesException;


    /**
     * Returns the bank instances with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances, or <code>null</code> if a bank instances with the
     *         primary key could not be found
     */
    public BankInstances fetchByPrimaryKey(long bankInstanceIndex);


    /**
     * Returns all the bank instanceses.
     *
     * @return the bank instanceses
     */
    public java.util.List<BankInstances> findAll();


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
    public java.util.List<BankInstances> findAll(int start, int end);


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
    public java.util.List<BankInstances> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator);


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
    public java.util.List<BankInstances> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the bank instanceses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    public int countAll();
}