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
package com.alepo.se.crm.tt.service.persistence;

import com.alepo.se.crm.tt.exception.NoSuchTTReplyDeptException;
import com.alepo.se.crm.tt.model.TTReplyDept;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the tt reply dept service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TTReplyDeptUtil
 * @generated
 */
@ProviderType
public interface TTReplyDeptPersistence extends BasePersistence<TTReplyDept>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TTReplyDeptUtil} to access the tt reply dept persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the tt reply depts where ttStandardReplyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @return the matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId);


    /**
     * Returns a range of all the tt reply depts where ttStandardReplyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tt reply depts where ttStandardReplyIndex =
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt reply depts where ttStandardReplyIndex =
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
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByttStandardReplyIndex(long ttStandardReplyIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public TTReplyDept findByttStandardReplyIndex_First(long ttStandardReplyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException;


    /**
     * Returns the first tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public TTReplyDept fetchByttStandardReplyIndex_First(long ttStandardReplyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns the last tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public TTReplyDept findByttStandardReplyIndex_Last(long ttStandardReplyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException;


    /**
     * Returns the last tt reply dept in the ordered set where ttStandardReplyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public TTReplyDept fetchByttStandardReplyIndex_Last(long ttStandardReplyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns the tt reply depts before and after the current tt reply dept in the
     * ordered set where ttStandardReplyIndex = &#63; and companyId = &#63;.
     *
     * @param ttReplyDeptIndex the primary key of the current tt reply dept
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public TTReplyDept[] findByttStandardReplyIndex_PrevAndNext(long ttReplyDeptIndex, long ttStandardReplyIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException;


    /**
     * Removes all the tt reply depts where ttStandardReplyIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     */
    public void removeByttStandardReplyIndex(long ttStandardReplyIndex, long companyId);


    /**
     * Returns the number of tt reply depts where ttStandardReplyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ttStandardReplyIndex the tt standard reply index
     * @param companyId the company ID
     * @return the number of matching tt reply depts
     */
    public int countByttStandardReplyIndex(long ttStandardReplyIndex, long companyId);


    /**
     * Returns all the tt reply depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByCompanyId(long companyId);


    /**
     * Returns a range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt reply depts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tt reply depts
     */
    public java.util.List<TTReplyDept> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public TTReplyDept findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator)
            throws NoSuchTTReplyDeptException;


    /**
     * Returns the first tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public TTReplyDept fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns the last tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept
     * @throws NoSuchTTReplyDeptException if a matching tt reply dept could not be found
     */
    public TTReplyDept findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator)
            throws NoSuchTTReplyDeptException;


    /**
     * Returns the last tt reply dept in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tt reply dept, or <code>null</code> if a matching tt
     *         reply dept could not be found
     */
    public TTReplyDept fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns the tt reply depts before and after the current tt reply dept in the
     * ordered set where companyId = &#63;.
     *
     * @param ttReplyDeptIndex the primary key of the current tt reply dept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public TTReplyDept[] findByCompanyId_PrevAndNext(long ttReplyDeptIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator) throws NoSuchTTReplyDeptException;


    /**
     * Removes all the tt reply depts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of tt reply depts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tt reply depts
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the tt reply dept in the entity cache if it is enabled.
     *
     * @param ttReplyDept the tt reply dept
     */
    public void cacheResult(TTReplyDept ttReplyDept);


    /**
     * Caches the tt reply depts in the entity cache if it is enabled.
     *
     * @param ttReplyDepts the tt reply depts
     */
    public void cacheResult(java.util.List<TTReplyDept> ttReplyDepts);


    /**
     * Creates a new tt reply dept with the primary key. Does not add the tt reply dept to
     * the database.
     *
     * @param ttReplyDeptIndex the primary key for the new tt reply dept
     * @return the new tt reply dept
     */
    public TTReplyDept create(long ttReplyDeptIndex);


    /**
     * Removes the tt reply dept with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept that was removed
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public TTReplyDept remove(long ttReplyDeptIndex) throws NoSuchTTReplyDeptException;


    public TTReplyDept updateImpl(TTReplyDept ttReplyDept);


    /**
     * Returns the tt reply dept with the primary key or throws a
     * <code>NoSuchTTReplyDeptException</code> if it could not be found.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept
     * @throws NoSuchTTReplyDeptException if a tt reply dept with the primary key could
     *             not be found
     */
    public TTReplyDept findByPrimaryKey(long ttReplyDeptIndex) throws NoSuchTTReplyDeptException;


    /**
     * Returns the tt reply dept with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ttReplyDeptIndex the primary key of the tt reply dept
     * @return the tt reply dept, or <code>null</code> if a tt reply dept with the primary
     *         key could not be found
     */
    public TTReplyDept fetchByPrimaryKey(long ttReplyDeptIndex);


    /**
     * Returns all the tt reply depts.
     *
     * @return the tt reply depts
     */
    public java.util.List<TTReplyDept> findAll();


    /**
     * Returns a range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @return the range of tt reply depts
     */
    public java.util.List<TTReplyDept> findAll(int start, int end);


    /**
     * Returns an ordered range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tt reply depts
     */
    public java.util.List<TTReplyDept> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator);


    /**
     * Returns an ordered range of all the tt reply depts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TTReplyDeptModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tt reply depts
     * @param end the upper bound of the range of tt reply depts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tt reply depts
     */
    public java.util.List<TTReplyDept> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TTReplyDept> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the tt reply depts from the database.
     */
    public void removeAll();


    /**
     * Returns the number of tt reply depts.
     *
     * @return the number of tt reply depts
     */
    public int countAll();
}