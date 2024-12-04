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

import com.alepo.se.crm.rc.exception.NoSuchTieredTariffException;
import com.alepo.se.crm.rc.model.TieredTariff;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tiered tariff service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TieredTariffUtil
 * @generated
 */
@ProviderType
public interface TieredTariffPersistence extends BasePersistence<TieredTariff>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TieredTariffUtil} to access the tiered tariff persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the tiered tariffs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tiered tariffs
     */
    public java.util.List<TieredTariff> findByCompanyId(long companyId);


    /**
     * Returns a range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of matching tiered tariffs
     */
    public java.util.List<TieredTariff> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tiered tariffs
     */
    public java.util.List<TieredTariff> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator);


    /**
     * Returns an ordered range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tiered tariffs
     */
    public java.util.List<TieredTariff> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff
     * @throws NoSuchTieredTariffException if a matching tiered tariff could not be found
     */
    public TieredTariff findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator)
            throws NoSuchTieredTariffException;


    /**
     * Returns the first tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff, or <code>null</code> if a matching tiered
     *         tariff could not be found
     */
    public TieredTariff fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator);


    /**
     * Returns the last tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff
     * @throws NoSuchTieredTariffException if a matching tiered tariff could not be found
     */
    public TieredTariff findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator)
            throws NoSuchTieredTariffException;


    /**
     * Returns the last tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff, or <code>null</code> if a matching tiered
     *         tariff could not be found
     */
    public TieredTariff fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator);


    /**
     * Returns the tiered tariffs before and after the current tiered tariff in the
     * ordered set where companyId = &#63;.
     *
     * @param tieredTariffIndex the primary key of the current tiered tariff
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    public TieredTariff[] findByCompanyId_PrevAndNext(long tieredTariffIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator) throws NoSuchTieredTariffException;


    /**
     * Removes all the tiered tariffs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of tiered tariffs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tiered tariffs
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the tiered tariff in the entity cache if it is enabled.
     *
     * @param tieredTariff the tiered tariff
     */
    public void cacheResult(TieredTariff tieredTariff);


    /**
     * Caches the tiered tariffs in the entity cache if it is enabled.
     *
     * @param tieredTariffs the tiered tariffs
     */
    public void cacheResult(java.util.List<TieredTariff> tieredTariffs);


    /**
     * Creates a new tiered tariff with the primary key. Does not add the tiered tariff to
     * the database.
     *
     * @param tieredTariffIndex the primary key for the new tiered tariff
     * @return the new tiered tariff
     */
    public TieredTariff create(long tieredTariffIndex);


    /**
     * Removes the tiered tariff with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff that was removed
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    public TieredTariff remove(long tieredTariffIndex) throws NoSuchTieredTariffException;


    public TieredTariff updateImpl(TieredTariff tieredTariff);


    /**
     * Returns the tiered tariff with the primary key or throws a
     * <code>NoSuchTieredTariffException</code> if it could not be found.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    public TieredTariff findByPrimaryKey(long tieredTariffIndex) throws NoSuchTieredTariffException;


    /**
     * Returns the tiered tariff with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff, or <code>null</code> if a tiered tariff with the primary
     *         key could not be found
     */
    public TieredTariff fetchByPrimaryKey(long tieredTariffIndex);


    /**
     * Returns all the tiered tariffs.
     *
     * @return the tiered tariffs
     */
    public java.util.List<TieredTariff> findAll();


    /**
     * Returns a range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of tiered tariffs
     */
    public java.util.List<TieredTariff> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tiered tariffs
     */
    public java.util.List<TieredTariff> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator);


    /**
     * Returns an ordered range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tiered tariffs
     */
    public java.util.List<TieredTariff> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TieredTariff> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the tiered tariffs from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tiered tariffs.
     *
     * @return the number of tiered tariffs
     */
    public int countAll();
}