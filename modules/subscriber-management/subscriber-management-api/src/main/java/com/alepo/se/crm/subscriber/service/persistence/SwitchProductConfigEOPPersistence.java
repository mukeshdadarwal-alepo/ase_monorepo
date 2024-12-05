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

import com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPException;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOP;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Date;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the switch product config eop service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPUtil
 * @generated
 */
@ProviderType
public interface SwitchProductConfigEOPPersistence extends BasePersistence<SwitchProductConfigEOP>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SwitchProductConfigEOPUtil} to access the switch product config eop persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */
    /**
     * Returns all the switch product config eops where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId);


    /**
     * Returns a range of all the switch product config eops where userIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByUserIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByUserIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByUserIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByUserIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where userIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP[] findByUserIndex_PrevAndNext(long planChangeRequestIndex, long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Removes all the switch product config eops where userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    public void removeByUserIndex(long userIndex, long companyId);


    /**
     * Returns the number of switch product config eops where userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public int countByUserIndex(long userIndex, long companyId);


    /**
     * Returns all the switch product config eops where effectiveDate = &#63; and
     * companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId);


    /**
     * Returns a range of all the switch product config eops where effectiveDate = &#63;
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eops where effectiveDate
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eops where effectiveDate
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByEffectiveDate(Date effectiveDate, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop in the ordered set where effectiveDate
     * = &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByEffectiveDate_First(Date effectiveDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the first switch product config eop in the ordered set where effectiveDate
     * = &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByEffectiveDate_First(Date effectiveDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the last switch product config eop in the ordered set where effectiveDate =
     * &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByEffectiveDate_Last(Date effectiveDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the last switch product config eop in the ordered set where effectiveDate =
     * &#63; and companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByEffectiveDate_Last(Date effectiveDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where effectiveDate = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP[] findByEffectiveDate_PrevAndNext(long planChangeRequestIndex, Date effectiveDate, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Removes all the switch product config eops where effectiveDate = &#63; and
     * companyId = &#63; from the database.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     */
    public void removeByEffectiveDate(Date effectiveDate, long companyId);


    /**
     * Returns the number of switch product config eops where effectiveDate = &#63; and
     * companyId = &#63;.
     *
     * @param effectiveDate the effective date
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public int countByEffectiveDate(Date effectiveDate, long companyId);


    /**
     * Returns all the switch product config eops where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId);


    /**
     * Returns a range of all the switch product config eops where planIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eops where planIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eops where planIndex =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByPlanIndex(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByPlanIndex_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the first switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByPlanIndex_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the last switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByPlanIndex_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the last switch product config eop in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByPlanIndex_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP[] findByPlanIndex_PrevAndNext(long planChangeRequestIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Removes all the switch product config eops where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByPlanIndex(long planIndex, long companyId);


    /**
     * Returns the number of switch product config eops where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public int countByPlanIndex(long planIndex, long companyId);


    /**
     * Returns all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId);


    /**
     * Returns a range of all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eops where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByUserIndexAndOperationType(long userIndex, String operationType, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByUserIndexAndOperationType_First(long userIndex, String operationType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the first switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByUserIndexAndOperationType_First(long userIndex, String operationType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByUserIndexAndOperationType_Last(long userIndex, String operationType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the last switch product config eop in the ordered set where userIndex =
     * &#63; and operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByUserIndexAndOperationType_Last(long userIndex, String operationType, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where userIndex = &#63; and operationType = &#63; and
     * companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP[] findByUserIndexAndOperationType_PrevAndNext(long planChangeRequestIndex, long userIndex, String operationType,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator)
            throws NoSuchSwitchProductConfigEOPException;


    /**
     * Removes all the switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     */
    public void removeByUserIndexAndOperationType(long userIndex, String operationType, long companyId);


    /**
     * Returns the number of switch product config eops where userIndex = &#63; and
     * operationType = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param operationType the operation type
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public int countByUserIndexAndOperationType(long userIndex, String operationType, long companyId);


    /**
     * Returns all the switch product config eops where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByCompanyId(long companyId);


    /**
     * Returns a range of all the switch product config eops where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eops where companyId =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eops where companyId =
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
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the first switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the last switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a matching switch product config
     *             eop could not be found
     */
    public SwitchProductConfigEOP findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the last switch product config eop in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop, or <code>null</code> if a
     *         matching switch product config eop could not be found
     */
    public SwitchProductConfigEOP fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns the switch product config eops before and after the current switch product
     * config eop in the ordered set where companyId = &#63;.
     *
     * @param planChangeRequestIndex the primary key of the current switch product config
     *            eop
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP[] findByCompanyId_PrevAndNext(long planChangeRequestIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Removes all the switch product config eops where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of switch product config eops where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching switch product config eops
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the switch product config eop in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOP the switch product config eop
     */
    public void cacheResult(SwitchProductConfigEOP switchProductConfigEOP);


    /**
     * Caches the switch product config eops in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOPs the switch product config eops
     */
    public void cacheResult(java.util.List<SwitchProductConfigEOP> switchProductConfigEOPs);


    /**
     * Creates a new switch product config eop with the primary key. Does not add the
     * switch product config eop to the database.
     *
     * @param planChangeRequestIndex the primary key for the new switch product config eop
     * @return the new switch product config eop
     */
    public SwitchProductConfigEOP create(long planChangeRequestIndex);


    /**
     * Removes the switch product config eop with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop that was removed
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP remove(long planChangeRequestIndex) throws NoSuchSwitchProductConfigEOPException;


    public SwitchProductConfigEOP updateImpl(SwitchProductConfigEOP switchProductConfigEOP);


    /**
     * Returns the switch product config eop with the primary key or throws a
     * <code>NoSuchSwitchProductConfigEOPException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop
     * @throws NoSuchSwitchProductConfigEOPException if a switch product config eop with
     *             the primary key could not be found
     */
    public SwitchProductConfigEOP findByPrimaryKey(long planChangeRequestIndex) throws NoSuchSwitchProductConfigEOPException;


    /**
     * Returns the switch product config eop with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planChangeRequestIndex the primary key of the switch product config eop
     * @return the switch product config eop, or <code>null</code> if a switch product
     *         config eop with the primary key could not be found
     */
    public SwitchProductConfigEOP fetchByPrimaryKey(long planChangeRequestIndex);


    /**
     * Returns all the switch product config eops.
     *
     * @return the switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findAll();


    /**
     * Returns a range of all the switch product config eops.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @return the range of switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findAll(int start, int end);


    /**
     * Returns an ordered range of all the switch product config eops.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eops.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SwitchProductConfigEOPModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eops
     * @param end the upper bound of the range of switch product config eops (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of switch product config eops
     */
    public java.util.List<SwitchProductConfigEOP> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOP> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the switch product config eops from the database.
     */
    public void removeAll();


    /**
     * Returns the number of switch product config eops.
     *
     * @return the number of switch product config eops
     */
    public int countAll();
}