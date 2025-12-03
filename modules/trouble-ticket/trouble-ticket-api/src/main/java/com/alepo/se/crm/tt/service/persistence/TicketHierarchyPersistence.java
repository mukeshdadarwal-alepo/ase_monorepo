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

import com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException;
import com.alepo.se.crm.tt.model.TicketHierarchy;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the ticket hierarchy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TicketHierarchyUtil
 * @generated
 */
@ProviderType
public interface TicketHierarchyPersistence extends BasePersistence<TicketHierarchy>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TicketHierarchyUtil} to access the ticket hierarchy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the ticket hierarchies where parentTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId);


    /**
     * Returns a range of all the ticket hierarchies where parentTicketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the ticket hierarchies where parentTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the ticket hierarchies where parentTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByParentTicketIndex(long parentTicketIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public TicketHierarchy findByParentTicketIndex_First(long parentTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Returns the first ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public TicketHierarchy fetchByParentTicketIndex_First(long parentTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns the last ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public TicketHierarchy findByParentTicketIndex_Last(long parentTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Returns the last ticket hierarchy in the ordered set where parentTicketIndex =
     * &#63; and companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public TicketHierarchy fetchByParentTicketIndex_Last(long parentTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where parentTicketIndex = &#63; and companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public TicketHierarchy[] findByParentTicketIndex_PrevAndNext(long ticketIndex, long parentTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Removes all the ticket hierarchies where parentTicketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     */
    public void removeByParentTicketIndex(long parentTicketIndex, long companyId);


    /**
     * Returns the number of ticket hierarchies where parentTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentTicketIndex the parent ticket index
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    public int countByParentTicketIndex(long parentTicketIndex, long companyId);


    /**
     * Returns all the ticket hierarchies where rootTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId);


    /**
     * Returns a range of all the ticket hierarchies where rootTicketIndex = &#63; and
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the ticket hierarchies where rootTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the ticket hierarchies where rootTicketIndex =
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
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByRootTicketIndex(long rootTicketIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public TicketHierarchy findByRootTicketIndex_First(long rootTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Returns the first ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public TicketHierarchy fetchByRootTicketIndex_First(long rootTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns the last ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public TicketHierarchy findByRootTicketIndex_Last(long rootTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Returns the last ticket hierarchy in the ordered set where rootTicketIndex = &#63;
     * and companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public TicketHierarchy fetchByRootTicketIndex_Last(long rootTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where rootTicketIndex = &#63; and companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public TicketHierarchy[] findByRootTicketIndex_PrevAndNext(long ticketIndex, long rootTicketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Removes all the ticket hierarchies where rootTicketIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     */
    public void removeByRootTicketIndex(long rootTicketIndex, long companyId);


    /**
     * Returns the number of ticket hierarchies where rootTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param rootTicketIndex the root ticket index
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    public int countByRootTicketIndex(long rootTicketIndex, long companyId);


    /**
     * Returns all the ticket hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByCompanyId(long companyId);


    /**
     * Returns a range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the ticket hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public TicketHierarchy findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException;


    /**
     * Returns the first ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public TicketHierarchy fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns the last ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a matching ticket hierarchy could not be
     *             found
     */
    public TicketHierarchy findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator)
            throws NoSuchTicketHierarchyException;


    /**
     * Returns the last ticket hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching ticket hierarchy, or <code>null</code> if a matching
     *         ticket hierarchy could not be found
     */
    public TicketHierarchy fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns the ticket hierarchies before and after the current ticket hierarchy in the
     * ordered set where companyId = &#63;.
     *
     * @param ticketIndex the primary key of the current ticket hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public TicketHierarchy[] findByCompanyId_PrevAndNext(long ticketIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator) throws NoSuchTicketHierarchyException;


    /**
     * Removes all the ticket hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of ticket hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching ticket hierarchies
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the ticket hierarchy in the entity cache if it is enabled.
     *
     * @param ticketHierarchy the ticket hierarchy
     */
    public void cacheResult(TicketHierarchy ticketHierarchy);


    /**
     * Caches the ticket hierarchies in the entity cache if it is enabled.
     *
     * @param ticketHierarchies the ticket hierarchies
     */
    public void cacheResult(java.util.List<TicketHierarchy> ticketHierarchies);


    /**
     * Creates a new ticket hierarchy with the primary key. Does not add the ticket
     * hierarchy to the database.
     *
     * @param ticketIndex the primary key for the new ticket hierarchy
     * @return the new ticket hierarchy
     */
    public TicketHierarchy create(long ticketIndex);


    /**
     * Removes the ticket hierarchy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy that was removed
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public TicketHierarchy remove(long ticketIndex) throws NoSuchTicketHierarchyException;


    public TicketHierarchy updateImpl(TicketHierarchy ticketHierarchy);


    /**
     * Returns the ticket hierarchy with the primary key or throws a
     * <code>NoSuchTicketHierarchyException</code> if it could not be found.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy
     * @throws NoSuchTicketHierarchyException if a ticket hierarchy with the primary key
     *             could not be found
     */
    public TicketHierarchy findByPrimaryKey(long ticketIndex) throws NoSuchTicketHierarchyException;


    /**
     * Returns the ticket hierarchy with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ticketIndex the primary key of the ticket hierarchy
     * @return the ticket hierarchy, or <code>null</code> if a ticket hierarchy with the
     *         primary key could not be found
     */
    public TicketHierarchy fetchByPrimaryKey(long ticketIndex);


    /**
     * Returns all the ticket hierarchies.
     *
     * @return the ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findAll();


    /**
     * Returns a range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @return the range of ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findAll(int start, int end);


    /**
     * Returns an ordered range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator);


    /**
     * Returns an ordered range of all the ticket hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TicketHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of ticket hierarchies
     * @param end the upper bound of the range of ticket hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of ticket hierarchies
     */
    public java.util.List<TicketHierarchy> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TicketHierarchy> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the ticket hierarchies from the database.
     */
    public void removeAll();


    /**
     * Returns the number of ticket hierarchies.
     *
     * @return the number of ticket hierarchies
     */
    public int countAll();
}