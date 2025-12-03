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

import com.alepo.se.crm.billing.exception.NoSuchInstalmentChargeException;
import com.alepo.se.crm.billing.model.InstalmentCharge;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the instalment charge service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see InstalmentChargeUtil
 * @generated
 */
@ProviderType
public interface InstalmentChargePersistence extends BasePersistence<InstalmentCharge>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * InstalmentChargeUtil} to access the instalment charge persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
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
    public java.util.List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId);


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
    public java.util.List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, int start, int end);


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
    public java.util.List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public java.util.List<InstalmentCharge> findByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator,
            boolean useFinderCache);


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
    public InstalmentCharge findByBalanceSetupFee_First(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException;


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
    public InstalmentCharge fetchByBalanceSetupFee_First(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public InstalmentCharge findByBalanceSetupFee_Last(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException;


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
    public InstalmentCharge fetchByBalanceSetupFee_Last(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public InstalmentCharge[] findByBalanceSetupFee_PrevAndNext(long instalmentChargeIndex, Long userIndex, Long productIndex,
            Long serviceOptionIndex, int chargeType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException;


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
    public void removeByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId);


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
    public int countByBalanceSetupFee(Long userIndex, Long productIndex, Long serviceOptionIndex, int chargeType, long companyId);


    /**
     * Returns all the instalment charges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching instalment charges
     */
    public java.util.List<InstalmentCharge> findByCompanyId(long companyId);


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
    public java.util.List<InstalmentCharge> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<InstalmentCharge> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public java.util.List<InstalmentCharge> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator, boolean useFinderCache);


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
    public InstalmentCharge findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException;


    /**
     * Returns the first instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    public InstalmentCharge fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public InstalmentCharge findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator)
            throws NoSuchInstalmentChargeException;


    /**
     * Returns the last instalment charge in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching instalment charge, or <code>null</code> if a matching
     *         instalment charge could not be found
     */
    public InstalmentCharge fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public InstalmentCharge[] findByCompanyId_PrevAndNext(long instalmentChargeIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator) throws NoSuchInstalmentChargeException;


    /**
     * Removes all the instalment charges where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of instalment charges where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching instalment charges
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the instalment charge in the entity cache if it is enabled.
     *
     * @param instalmentCharge the instalment charge
     */
    public void cacheResult(InstalmentCharge instalmentCharge);


    /**
     * Caches the instalment charges in the entity cache if it is enabled.
     *
     * @param instalmentCharges the instalment charges
     */
    public void cacheResult(java.util.List<InstalmentCharge> instalmentCharges);


    /**
     * Creates a new instalment charge with the primary key. Does not add the instalment
     * charge to the database.
     *
     * @param instalmentChargeIndex the primary key for the new instalment charge
     * @return the new instalment charge
     */
    public InstalmentCharge create(long instalmentChargeIndex);


    /**
     * Removes the instalment charge with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge that was removed
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    public InstalmentCharge remove(long instalmentChargeIndex) throws NoSuchInstalmentChargeException;


    public InstalmentCharge updateImpl(InstalmentCharge instalmentCharge);


    /**
     * Returns the instalment charge with the primary key or throws a
     * <code>NoSuchInstalmentChargeException</code> if it could not be found.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge
     * @throws NoSuchInstalmentChargeException if a instalment charge with the primary key
     *             could not be found
     */
    public InstalmentCharge findByPrimaryKey(long instalmentChargeIndex) throws NoSuchInstalmentChargeException;


    /**
     * Returns the instalment charge with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param instalmentChargeIndex the primary key of the instalment charge
     * @return the instalment charge, or <code>null</code> if a instalment charge with the
     *         primary key could not be found
     */
    public InstalmentCharge fetchByPrimaryKey(long instalmentChargeIndex);


    /**
     * Returns all the instalment charges.
     *
     * @return the instalment charges
     */
    public java.util.List<InstalmentCharge> findAll();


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
    public java.util.List<InstalmentCharge> findAll(int start, int end);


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
    public java.util.List<InstalmentCharge> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator);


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
    public java.util.List<InstalmentCharge> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<InstalmentCharge> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the instalment charges from the database.
     */
    public void removeAll();


    /**
     * Returns the number of instalment charges.
     *
     * @return the number of instalment charges
     */
    public int countAll();
}