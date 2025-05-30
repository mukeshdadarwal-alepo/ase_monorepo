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

import com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the switch product config eop details service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsUtil
 * @generated
 */
@ProviderType
public interface SwitchProductConfigEOPDetailsPersistence extends BasePersistence<SwitchProductConfigEOPDetails>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * SwitchProductConfigEOPDetailsUtil} to access the switch product config eop details
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId);


    /**
     * Returns a range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByPlanChangeRequest_First(long planChangeRequestIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequest_First(long planChangeRequestIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByPlanChangeRequest_Last(long planChangeRequestIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequest_Last(long planChangeRequestIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where planChangeRequestIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByPlanChangeRequest_PrevAndNext(long planChangeDetailsIndex, long planChangeRequestIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     */
    public void removeByPlanChangeRequest(long planChangeRequestIndex, long companyId);


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByPlanChangeRequest(long planChangeRequestIndex, long companyId);


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId) throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId);


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the switch product config eop details that was removed
     */
    public SwitchProductConfigEOPDetails removeByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, long companyId) throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and serviceTransactionIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex, long serviceTransactionIndex, long companyId);


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, long companyId);


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, long companyId, boolean useFinderCache);


    /**
     * Removes the switch product config eop details where serviceTransactionIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the switch product config eop details that was removed
     */
    public SwitchProductConfigEOPDetails removeByServiceTransactionIndex(long serviceTransactionIndex, long companyId)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the number of switch product config eop detailses where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByServiceTransactionIndex(long serviceTransactionIndex, long companyId);


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId);


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndex_First(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndex_Last(long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByUserIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    public void removeByUserIndex(long userIndex, long companyId);


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByUserIndex(long userIndex, long companyId);


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId);


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start,
            int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, long companyId, int start,
            int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndCommandState_First(long userIndex, int commandState, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_First(long userIndex, int commandState, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndCommandState_Last(long userIndex, int commandState, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_Last(long userIndex, int commandState, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByUserIndexAndCommandState_PrevAndNext(long planChangeDetailsIndex, long userIndex, int commandState,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     */
    public void removeByUserIndexAndCommandState(long userIndex, int commandState, long companyId);


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and commandState = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByUserIndexAndCommandState(long userIndex, int commandState, long companyId);


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId);


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex,
            long companyId, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByUserIndexAndServiceTransactionIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex,
            long serviceTransactionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    public void removeByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId);


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex, long companyId);


    /**
     * Returns all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId);


    /**
     * Returns a range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long planChangeDetailsIndex,
            long subscriptionIdentifierIndex, int state, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63; from
     * the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    public void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns the number of switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId);


    /**
     * Returns all the switch product config eop detailses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId);


    /**
     * Returns a range of all the switch product config eop detailses where companyId =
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where companyId = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByCompanyId_PrevAndNext(long planChangeDetailsIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of switch product config eop detailses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching switch product config eop detailses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the switch product config eop details in the entity cache if it is enabled.
     *
     * @param switchProductConfigEOPDetails the switch product config eop details
     */
    public void cacheResult(SwitchProductConfigEOPDetails switchProductConfigEOPDetails);


    /**
     * Caches the switch product config eop detailses in the entity cache if it is
     * enabled.
     *
     * @param switchProductConfigEOPDetailses the switch product config eop detailses
     */
    public void cacheResult(java.util.List<SwitchProductConfigEOPDetails> switchProductConfigEOPDetailses);


    /**
     * Creates a new switch product config eop details with the primary key. Does not add
     * the switch product config eop details to the database.
     *
     * @param planChangeDetailsIndex the primary key for the new switch product config eop
     *            details
     * @return the new switch product config eop details
     */
    public SwitchProductConfigEOPDetails create(long planChangeDetailsIndex);


    /**
     * Removes the switch product config eop details with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details that was removed
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails remove(long planChangeDetailsIndex) throws NoSuchSwitchProductConfigEOPDetailsException;


    public SwitchProductConfigEOPDetails updateImpl(SwitchProductConfigEOPDetails switchProductConfigEOPDetails);


    /**
     * Returns the switch product config eop details with the primary key or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails findByPrimaryKey(long planChangeDetailsIndex) throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the switch product config eop details with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planChangeDetailsIndex the primary key of the switch product config eop
     *            details
     * @return the switch product config eop details, or <code>null</code> if a switch
     *         product config eop details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPrimaryKey(long planChangeDetailsIndex);


    /**
     * Returns all the switch product config eop detailses.
     *
     * @return the switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findAll();


    /**
     * Returns a range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findAll(int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses.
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
     * <code>SwitchProductConfigEOPDetailsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the switch product config eop detailses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of switch product config eop detailses.
     *
     * @return the number of switch product config eop detailses
     */
    public int countAll();
}