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

import com.alepo.se.crm.pc.exception.NoSuchAffiliatePlanException;
import com.alepo.se.crm.pc.model.AffiliatePlan;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the affiliate plan service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AffiliatePlanUtil
 * @generated
 */
@ProviderType
public interface AffiliatePlanPersistence extends BasePersistence<AffiliatePlan>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * AffiliatePlanUtil} to access the affiliate plan persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the affiliate plans where planIndex = &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId);


    /**
     * Returns a range of all the affiliate plans where planIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate plans where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate plans where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByAffiliatePlans(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public AffiliatePlan findByAffiliatePlans_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException;


    /**
     * Returns the first affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public AffiliatePlan fetchByAffiliatePlans_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns the last affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public AffiliatePlan findByAffiliatePlans_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException;


    /**
     * Returns the last affiliate plan in the ordered set where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public AffiliatePlan fetchByAffiliatePlans_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns the affiliate plans before and after the current affiliate plan in the
     * ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param affiliatePlanIndex the primary key of the current affiliate plan
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public AffiliatePlan[] findByAffiliatePlans_PrevAndNext(long affiliatePlanIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException;


    /**
     * Removes all the affiliate plans where planIndex = &#63; and companyId = &#63; from
     * the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByAffiliatePlans(long planIndex, long companyId);


    /**
     * Returns the number of affiliate plans where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching affiliate plans
     */
    public int countByAffiliatePlans(long planIndex, long companyId);


    /**
     * Returns all the affiliate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByCompanyId(long companyId);


    /**
     * Returns a range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate plans where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate plans
     */
    public java.util.List<AffiliatePlan> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public AffiliatePlan findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator)
            throws NoSuchAffiliatePlanException;


    /**
     * Returns the first affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public AffiliatePlan fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns the last affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan
     * @throws NoSuchAffiliatePlanException if a matching affiliate plan could not be
     *             found
     */
    public AffiliatePlan findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator)
            throws NoSuchAffiliatePlanException;


    /**
     * Returns the last affiliate plan in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate plan, or <code>null</code> if a matching
     *         affiliate plan could not be found
     */
    public AffiliatePlan fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns the affiliate plans before and after the current affiliate plan in the
     * ordered set where companyId = &#63;.
     *
     * @param affiliatePlanIndex the primary key of the current affiliate plan
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public AffiliatePlan[] findByCompanyId_PrevAndNext(long affiliatePlanIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator) throws NoSuchAffiliatePlanException;


    /**
     * Removes all the affiliate plans where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of affiliate plans where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate plans
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the affiliate plan in the entity cache if it is enabled.
     *
     * @param affiliatePlan the affiliate plan
     */
    public void cacheResult(AffiliatePlan affiliatePlan);


    /**
     * Caches the affiliate plans in the entity cache if it is enabled.
     *
     * @param affiliatePlans the affiliate plans
     */
    public void cacheResult(java.util.List<AffiliatePlan> affiliatePlans);


    /**
     * Creates a new affiliate plan with the primary key. Does not add the affiliate plan
     * to the database.
     *
     * @param affiliatePlanIndex the primary key for the new affiliate plan
     * @return the new affiliate plan
     */
    public AffiliatePlan create(long affiliatePlanIndex);


    /**
     * Removes the affiliate plan with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan that was removed
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public AffiliatePlan remove(long affiliatePlanIndex) throws NoSuchAffiliatePlanException;


    public AffiliatePlan updateImpl(AffiliatePlan affiliatePlan);


    /**
     * Returns the affiliate plan with the primary key or throws a
     * <code>NoSuchAffiliatePlanException</code> if it could not be found.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan
     * @throws NoSuchAffiliatePlanException if a affiliate plan with the primary key could
     *             not be found
     */
    public AffiliatePlan findByPrimaryKey(long affiliatePlanIndex) throws NoSuchAffiliatePlanException;


    /**
     * Returns the affiliate plan with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param affiliatePlanIndex the primary key of the affiliate plan
     * @return the affiliate plan, or <code>null</code> if a affiliate plan with the
     *         primary key could not be found
     */
    public AffiliatePlan fetchByPrimaryKey(long affiliatePlanIndex);


    /**
     * Returns all the affiliate plans.
     *
     * @return the affiliate plans
     */
    public java.util.List<AffiliatePlan> findAll();


    /**
     * Returns a range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @return the range of affiliate plans
     */
    public java.util.List<AffiliatePlan> findAll(int start, int end);


    /**
     * Returns an ordered range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate plans
     */
    public java.util.List<AffiliatePlan> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator);


    /**
     * Returns an ordered range of all the affiliate plans.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliatePlanModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate plans
     * @param end the upper bound of the range of affiliate plans (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate plans
     */
    public java.util.List<AffiliatePlan> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<AffiliatePlan> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the affiliate plans from the database.
     */
    public void removeAll();


    /**
     * Returns the number of affiliate plans.
     *
     * @return the number of affiliate plans
     */
    public int countAll();
}