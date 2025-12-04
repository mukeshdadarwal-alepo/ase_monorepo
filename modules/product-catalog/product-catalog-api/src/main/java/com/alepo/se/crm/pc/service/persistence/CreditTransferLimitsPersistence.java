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

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException;
import com.alepo.se.crm.pc.model.CreditTransferLimits;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the credit transfer limits service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditTransferLimitsUtil
 * @generated
 */
@ProviderType
public interface CreditTransferLimitsPersistence extends BasePersistence<CreditTransferLimits>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CreditTransferLimitsUtil} to access the credit transfer limits persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the credit transfer limitses where creditTransferPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @return the matching credit transfer limitses
     */
    public java.util.List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId);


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
    public java.util.List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end);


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
    public java.util.List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public java.util.List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache);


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
    public CreditTransferLimits findByCreditTransferPolicyIndex_First(Long creditTransferPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException;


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
    public CreditTransferLimits fetchByCreditTransferPolicyIndex_First(Long creditTransferPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public CreditTransferLimits findByCreditTransferPolicyIndex_Last(Long creditTransferPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException;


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
    public CreditTransferLimits fetchByCreditTransferPolicyIndex_Last(Long creditTransferPolicyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public CreditTransferLimits[] findByCreditTransferPolicyIndex_PrevAndNext(long creditTransferLimitIndex, Long creditTransferPolicyIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator)
            throws NoSuchCreditTransferLimitsException;


    /**
     * Removes all the credit transfer limitses where creditTransferPolicyIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     */
    public void removeByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId);


    /**
     * Returns the number of credit transfer limitses where creditTransferPolicyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    public int countByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId);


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
    public CreditTransferLimits findByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
            throws NoSuchCreditTransferLimitsException;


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
    public CreditTransferLimits fetchByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId);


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
    public CreditTransferLimits fetchByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId,
            boolean useFinderCache);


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
    public CreditTransferLimits removeByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
            throws NoSuchCreditTransferLimitsException;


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
    public int countByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId);


    /**
     * Returns all the credit transfer limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer limitses
     */
    public java.util.List<CreditTransferLimits> findByCompanyId(long companyId);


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
    public java.util.List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public java.util.List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache);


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
    public CreditTransferLimits findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException;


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
    public CreditTransferLimits fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public CreditTransferLimits findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException;


    /**
     * Returns the last credit transfer limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    public CreditTransferLimits fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public CreditTransferLimits[] findByCompanyId_PrevAndNext(long creditTransferLimitIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException;


    /**
     * Removes all the credit transfer limitses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of credit transfer limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the credit transfer limits in the entity cache if it is enabled.
     *
     * @param creditTransferLimits the credit transfer limits
     */
    public void cacheResult(CreditTransferLimits creditTransferLimits);


    /**
     * Caches the credit transfer limitses in the entity cache if it is enabled.
     *
     * @param creditTransferLimitses the credit transfer limitses
     */
    public void cacheResult(java.util.List<CreditTransferLimits> creditTransferLimitses);


    /**
     * Creates a new credit transfer limits with the primary key. Does not add the credit
     * transfer limits to the database.
     *
     * @param creditTransferLimitIndex the primary key for the new credit transfer limits
     * @return the new credit transfer limits
     */
    public CreditTransferLimits create(long creditTransferLimitIndex);


    /**
     * Removes the credit transfer limits with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits that was removed
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    public CreditTransferLimits remove(long creditTransferLimitIndex) throws NoSuchCreditTransferLimitsException;


    public CreditTransferLimits updateImpl(CreditTransferLimits creditTransferLimits);


    /**
     * Returns the credit transfer limits with the primary key or throws a
     * <code>NoSuchCreditTransferLimitsException</code> if it could not be found.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    public CreditTransferLimits findByPrimaryKey(long creditTransferLimitIndex) throws NoSuchCreditTransferLimitsException;


    /**
     * Returns the credit transfer limits with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits, or <code>null</code> if a credit transfer
     *         limits with the primary key could not be found
     */
    public CreditTransferLimits fetchByPrimaryKey(long creditTransferLimitIndex);


    /**
     * Returns all the credit transfer limitses.
     *
     * @return the credit transfer limitses
     */
    public java.util.List<CreditTransferLimits> findAll();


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
    public java.util.List<CreditTransferLimits> findAll(int start, int end);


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
    public java.util.List<CreditTransferLimits> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator);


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
    public java.util.List<CreditTransferLimits> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the credit transfer limitses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of credit transfer limitses.
     *
     * @return the number of credit transfer limitses
     */
    public int countAll();
}