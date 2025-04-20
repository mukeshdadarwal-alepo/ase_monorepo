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
package com.alepo.se.crm.provisioning.service.persistence;

import com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException;
import com.alepo.se.crm.provisioning.model.CorrelationIds;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the correlation IDs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CorrelationIdsUtil
 * @generated
 */
@ProviderType
public interface CorrelationIdsPersistence extends BasePersistence<CorrelationIds>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * CorrelationIdsUtil} to access the correlation IDs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the correlation IDses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching correlation IDses
     */
    public java.util.List<CorrelationIds> findByCompanyId(long companyId);


    /**
     * Returns a range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of matching correlation IDses
     */
    public java.util.List<CorrelationIds> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching correlation IDses
     */
    public java.util.List<CorrelationIds> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator);


    /**
     * Returns an ordered range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching correlation IDses
     */
    public java.util.List<CorrelationIds> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching correlation IDs
     * @throws NoSuchCorrelationIdsException if a matching correlation IDs could not be
     *             found
     */
    public CorrelationIds findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator)
            throws NoSuchCorrelationIdsException;


    /**
     * Returns the first correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching correlation IDs, or <code>null</code> if a matching
     *         correlation IDs could not be found
     */
    public CorrelationIds fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator);


    /**
     * Returns the last correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching correlation IDs
     * @throws NoSuchCorrelationIdsException if a matching correlation IDs could not be
     *             found
     */
    public CorrelationIds findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator)
            throws NoSuchCorrelationIdsException;


    /**
     * Returns the last correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching correlation IDs, or <code>null</code> if a matching
     *         correlation IDs could not be found
     */
    public CorrelationIds fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator);


    /**
     * Returns the correlation IDses before and after the current correlation IDs in the
     * ordered set where companyId = &#63;.
     *
     * @param correlationIdsPK the primary key of the current correlation IDs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    public CorrelationIds[] findByCompanyId_PrevAndNext(CorrelationIdsPK correlationIdsPK, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator) throws NoSuchCorrelationIdsException;


    /**
     * Removes all the correlation IDses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of correlation IDses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching correlation IDses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the correlation IDs in the entity cache if it is enabled.
     *
     * @param correlationIds the correlation IDs
     */
    public void cacheResult(CorrelationIds correlationIds);


    /**
     * Caches the correlation IDses in the entity cache if it is enabled.
     *
     * @param correlationIdses the correlation IDses
     */
    public void cacheResult(java.util.List<CorrelationIds> correlationIdses);


    /**
     * Creates a new correlation IDs with the primary key. Does not add the correlation
     * IDs to the database.
     *
     * @param correlationIdsPK the primary key for the new correlation IDs
     * @return the new correlation IDs
     */
    public CorrelationIds create(CorrelationIdsPK correlationIdsPK);


    /**
     * Removes the correlation IDs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs that was removed
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    public CorrelationIds remove(CorrelationIdsPK correlationIdsPK) throws NoSuchCorrelationIdsException;


    public CorrelationIds updateImpl(CorrelationIds correlationIds);


    /**
     * Returns the correlation IDs with the primary key or throws a
     * <code>NoSuchCorrelationIdsException</code> if it could not be found.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    public CorrelationIds findByPrimaryKey(CorrelationIdsPK correlationIdsPK) throws NoSuchCorrelationIdsException;


    /**
     * Returns the correlation IDs with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs, or <code>null</code> if a correlation IDs with the
     *         primary key could not be found
     */
    public CorrelationIds fetchByPrimaryKey(CorrelationIdsPK correlationIdsPK);


    /**
     * Returns all the correlation IDses.
     *
     * @return the correlation IDses
     */
    public java.util.List<CorrelationIds> findAll();


    /**
     * Returns a range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of correlation IDses
     */
    public java.util.List<CorrelationIds> findAll(int start, int end);


    /**
     * Returns an ordered range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of correlation IDses
     */
    public java.util.List<CorrelationIds> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator);


    /**
     * Returns an ordered range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of correlation IDses
     */
    public java.util.List<CorrelationIds> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<CorrelationIds> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the correlation IDses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of correlation IDses.
     *
     * @return the number of correlation IDses
     */
    public int countAll();


    public Set<String> getCompoundPKColumnNames();
}