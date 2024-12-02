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
     * &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex);


    /**
     * Returns a range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * planChangeRequestIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByPlanChangeRequest(long planChangeRequestIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByPlanChangeRequest_First(long planChangeRequestIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequest_First(long planChangeRequestIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByPlanChangeRequest_Last(long planChangeRequestIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * planChangeRequestIndex = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequest_Last(long planChangeRequestIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where planChangeRequestIndex = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param planChangeRequestIndex the plan change request index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByPlanChangeRequest_PrevAndNext(long planChangeDetailsIndex, long planChangeRequestIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where planChangeRequestIndex =
     * &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     */
    public void removeByPlanChangeRequest(long planChangeRequestIndex);


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @return the number of matching switch product config eop detailses
     */
    public int countByPlanChangeRequest(long planChangeRequestIndex);


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; or throws a
     * <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could not be found.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex) throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex);


    /**
     * Returns the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex, boolean useFinderCache);


    /**
     * Removes the switch product config eop details where planChangeRequestIndex = &#63;
     * and serviceTransactionIndex = &#63; from the database.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @return the switch product config eop details that was removed
     */
    public SwitchProductConfigEOPDetails removeByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex) throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the number of switch product config eop detailses where
     * planChangeRequestIndex = &#63; and serviceTransactionIndex = &#63;.
     *
     * @param planChangeRequestIndex the plan change request index
     * @param serviceTransactionIndex the service transaction index
     * @return the number of matching switch product config eop detailses
     */
    public int countByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex, long serviceTransactionIndex);


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * or throws a <code>NoSuchSwitchProductConfigEOPDetailsException</code> if it could
     * not be found.
     *
     * @param serviceTransactionIndex the service transaction index
     * @return the matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByServiceTransactionIndex(long serviceTransactionIndex)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex);


    /**
     * Returns the switch product config eop details where serviceTransactionIndex = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param useFinderCache whether to use the finder cache
     * @return the matching switch product config eop details, or <code>null</code> if a
     *         matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByServiceTransactionIndex(long serviceTransactionIndex, boolean useFinderCache);


    /**
     * Removes the switch product config eop details where serviceTransactionIndex = &#63;
     * from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @return the switch product config eop details that was removed
     */
    public SwitchProductConfigEOPDetails removeByServiceTransactionIndex(long serviceTransactionIndex)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the number of switch product config eop detailses where
     * serviceTransactionIndex = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @return the number of matching switch product config eop detailses
     */
    public int countByServiceTransactionIndex(long serviceTransactionIndex);


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex);


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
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
     * @param userIndex the user index
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndex(long userIndex, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndex_First(long userIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndex_First(long userIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndex_Last(long userIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63;.
     *
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndex_Last(long userIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByUserIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; from
     * the database.
     *
     * @param userIndex the user index
     */
    public void removeByUserIndex(long userIndex);


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;.
     *
     * @param userIndex the user index
     * @return the number of matching switch product config eop detailses
     */
    public int countByUserIndex(long userIndex);


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState);


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and commandState = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and commandState = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndCommandState(long userIndex, int commandState, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndCommandState_First(long userIndex, int commandState,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_First(long userIndex, int commandState,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndCommandState_Last(long userIndex, int commandState,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and commandState = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndCommandState_Last(long userIndex, int commandState,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * commandState = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param commandState the command state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByUserIndexAndCommandState_PrevAndNext(long planChangeDetailsIndex, long userIndex, int commandState,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * commandState = &#63; from the database.
     *
     * @param userIndex the user index
     * @param commandState the command state
     */
    public void removeByUserIndexAndCommandState(long userIndex, int commandState);


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and commandState = &#63;.
     *
     * @param userIndex the user index
     * @param commandState the command state
     * @return the number of matching switch product config eop detailses
     */
    public int countByUserIndexAndCommandState(long userIndex, int commandState);


    /**
     * Returns all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex);


    /**
     * Returns a range of all the switch product config eop detailses where userIndex =
     * &#63; and serviceTransactionIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * userIndex = &#63; and serviceTransactionIndex = &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_First(long userIndex, long serviceTransactionIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * userIndex = &#63; and serviceTransactionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchByUserIndexAndServiceTransactionIndex_Last(long userIndex, long serviceTransactionIndex,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where userIndex = &#63; and
     * serviceTransactionIndex = &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findByUserIndexAndServiceTransactionIndex_PrevAndNext(long planChangeDetailsIndex, long userIndex,
            long serviceTransactionIndex, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where userIndex = &#63; and
     * serviceTransactionIndex = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     */
    public void removeByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex);


    /**
     * Returns the number of switch product config eop detailses where userIndex = &#63;
     * and serviceTransactionIndex = &#63;.
     *
     * @param userIndex the user index
     * @param serviceTransactionIndex the service transaction index
     * @return the number of matching switch product config eop detailses
     */
    public int countByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex);


    /**
     * Returns all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @return the matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state);


    /**
     * Returns a range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @return the range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            int start, int end);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns an ordered range of all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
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
     * @param start the lower bound of the range of switch product config eop detailses
     * @param end the upper bound of the range of switch product config eop detailses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching switch product config eop detailses
     */
    public java.util.List<SwitchProductConfigEOPDetails> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state,
            int start, int end, com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator,
            boolean useFinderCache);


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the first switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a matching switch product
     *             config eop details could not be found
     */
    public SwitchProductConfigEOPDetails findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Returns the last switch product config eop details in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching switch product config eop details, or <code>null</code>
     *         if a matching switch product config eop details could not be found
     */
    public SwitchProductConfigEOPDetails fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator);


    /**
     * Returns the switch product config eop detailses before and after the current switch
     * product config eop details in the ordered set where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63;.
     *
     * @param planChangeDetailsIndex the primary key of the current switch product config
     *            eop details
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next switch product config eop details
     * @throws NoSuchSwitchProductConfigEOPDetailsException if a switch product config eop
     *             details with the primary key could not be found
     */
    public SwitchProductConfigEOPDetails[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long planChangeDetailsIndex,
            long subscriptionIdentifierIndex, int state,
            com.liferay.portal.kernel.util.OrderByComparator<SwitchProductConfigEOPDetails> orderByComparator)
            throws NoSuchSwitchProductConfigEOPDetailsException;


    /**
     * Removes all the switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     */
    public void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state);


    /**
     * Returns the number of switch product config eop detailses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @return the number of matching switch product config eop detailses
     */
    public int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state);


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