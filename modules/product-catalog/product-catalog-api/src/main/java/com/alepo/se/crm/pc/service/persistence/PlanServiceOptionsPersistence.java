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

import com.alepo.se.crm.pc.exception.NoSuchPlanServiceOptionsException;
import com.alepo.se.crm.pc.model.PlanServiceOptions;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the plan service options service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanServiceOptionsUtil
 * @generated
 */
@ProviderType
public interface PlanServiceOptionsPersistence extends BasePersistence<PlanServiceOptions>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PlanServiceOptionsUtil} to access the plan service options persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPlanServiceOptionsException</code> if it could not be found.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
            throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service options, or <code>null</code> if a matching plan
     *         service options could not be found
     */
    public PlanServiceOptions fetchByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId);


    /**
     * Returns the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching plan service options, or <code>null</code> if a matching plan
     *         service options could not be found
     */
    public PlanServiceOptions fetchByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId,
            boolean useFinderCache);


    /**
     * Removes the plan service options where planIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the plan service options that was removed
     */
    public PlanServiceOptions removeByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId)
            throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the number of plan service optionses where planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public int countByPlanServiceOptionsEntity(long planIndex, long serviceIndex, long serviceOptionIndex, long companyId);


    /**
     * Returns all the plan service optionses where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId);


    /**
     * Returns a range of all the plan service optionses where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan service optionses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the plan service optionses where planIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByPlanServiceOptionsByPlan(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByPlanServiceOptionsByPlan_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the first plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public PlanServiceOptions fetchByPlanServiceOptionsByPlan_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns the last plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByPlanServiceOptionsByPlan_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the last plan service options in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public PlanServiceOptions fetchByPlanServiceOptionsByPlan_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public PlanServiceOptions[] findByPlanServiceOptionsByPlan_PrevAndNext(long planServiceOptionIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Removes all the plan service optionses where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByPlanServiceOptionsByPlan(long planIndex, long companyId);


    /**
     * Returns the number of plan service optionses where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public int countByPlanServiceOptionsByPlan(long planIndex, long companyId);


    /**
     * Returns all the plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId);


    /**
     * Returns a range of all the plan service optionses where serviceOptionIndex = &#63;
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan service optionses where serviceOptionIndex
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the plan service optionses where serviceOptionIndex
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
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan service options in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByServiceOption_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the first plan service options in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public PlanServiceOptions fetchByServiceOption_First(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns the last plan service options in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByServiceOption_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the last plan service options in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public PlanServiceOptions fetchByServiceOption_Last(long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public PlanServiceOptions[] findByServiceOption_PrevAndNext(long planServiceOptionIndex, long serviceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Removes all the plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    public void removeByServiceOption(long serviceOptionIndex, long companyId);


    /**
     * Returns the number of plan service optionses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public int countByServiceOption(long serviceOptionIndex, long companyId);


    /**
     * Returns all the plan service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByCompanyId(long companyId);


    /**
     * Returns a range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the plan service optionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan service optionses
     */
    public java.util.List<PlanServiceOptions> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the first plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public PlanServiceOptions fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns the last plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options
     * @throws NoSuchPlanServiceOptionsException if a matching plan service options could
     *             not be found
     */
    public PlanServiceOptions findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the last plan service options in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan service options, or <code>null</code> if a matching
     *         plan service options could not be found
     */
    public PlanServiceOptions fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns the plan service optionses before and after the current plan service
     * options in the ordered set where companyId = &#63;.
     *
     * @param planServiceOptionIndex the primary key of the current plan service options
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public PlanServiceOptions[] findByCompanyId_PrevAndNext(long planServiceOptionIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator) throws NoSuchPlanServiceOptionsException;


    /**
     * Removes all the plan service optionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of plan service optionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan service optionses
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the plan service options in the entity cache if it is enabled.
     *
     * @param planServiceOptions the plan service options
     */
    public void cacheResult(PlanServiceOptions planServiceOptions);


    /**
     * Caches the plan service optionses in the entity cache if it is enabled.
     *
     * @param planServiceOptionses the plan service optionses
     */
    public void cacheResult(java.util.List<PlanServiceOptions> planServiceOptionses);


    /**
     * Creates a new plan service options with the primary key. Does not add the plan
     * service options to the database.
     *
     * @param planServiceOptionIndex the primary key for the new plan service options
     * @return the new plan service options
     */
    public PlanServiceOptions create(long planServiceOptionIndex);


    /**
     * Removes the plan service options with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options that was removed
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public PlanServiceOptions remove(long planServiceOptionIndex) throws NoSuchPlanServiceOptionsException;


    public PlanServiceOptions updateImpl(PlanServiceOptions planServiceOptions);


    /**
     * Returns the plan service options with the primary key or throws a
     * <code>NoSuchPlanServiceOptionsException</code> if it could not be found.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options
     * @throws NoSuchPlanServiceOptionsException if a plan service options with the
     *             primary key could not be found
     */
    public PlanServiceOptions findByPrimaryKey(long planServiceOptionIndex) throws NoSuchPlanServiceOptionsException;


    /**
     * Returns the plan service options with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param planServiceOptionIndex the primary key of the plan service options
     * @return the plan service options, or <code>null</code> if a plan service options
     *         with the primary key could not be found
     */
    public PlanServiceOptions fetchByPrimaryKey(long planServiceOptionIndex);


    /**
     * Returns all the plan service optionses.
     *
     * @return the plan service optionses
     */
    public java.util.List<PlanServiceOptions> findAll();


    /**
     * Returns a range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @return the range of plan service optionses
     */
    public java.util.List<PlanServiceOptions> findAll(int start, int end);


    /**
     * Returns an ordered range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan service optionses
     */
    public java.util.List<PlanServiceOptions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator);


    /**
     * Returns an ordered range of all the plan service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PlanServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan service optionses
     * @param end the upper bound of the range of plan service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan service optionses
     */
    public java.util.List<PlanServiceOptions> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanServiceOptions> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the plan service optionses from the database.
     */
    public void removeAll();


    /**
     * Returns the number of plan service optionses.
     *
     * @return the number of plan service optionses
     */
    public int countAll();
}