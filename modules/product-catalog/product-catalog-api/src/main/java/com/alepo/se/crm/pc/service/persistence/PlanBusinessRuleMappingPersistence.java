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

import com.alepo.se.crm.pc.exception.NoSuchPlanBusinessRuleMappingException;
import com.alepo.se.crm.pc.model.PlanBusinessRuleMapping;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the plan business rule mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see PlanBusinessRuleMappingUtil
 * @generated
 */
@ProviderType
public interface PlanBusinessRuleMappingPersistence extends BasePersistence<PlanBusinessRuleMapping>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * PlanBusinessRuleMappingUtil} to access the plan business rule mapping persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this
     * interface.
     */

    /**
     * Returns all the plan business rule mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId);


    /**
     * Returns a range of all the plan business rule mappings where planIndex = &#63; and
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan business rule mappings where planIndex =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan business rule mappings where planIndex =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByPlanIndex(long planIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public PlanBusinessRuleMapping findByPlanIndex_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the first plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public PlanBusinessRuleMapping fetchByPlanIndex_First(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns the last plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public PlanBusinessRuleMapping findByPlanIndex_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the last plan business rule mapping in the ordered set where planIndex =
     * &#63; and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public PlanBusinessRuleMapping fetchByPlanIndex_Last(long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public PlanBusinessRuleMapping[] findByPlanIndex_PrevAndNext(long planRuleMappingIndex, long planIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Removes all the plan business rule mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    public void removeByPlanIndex(long planIndex, long companyId);


    /**
     * Returns the number of plan business rule mappings where planIndex = &#63; and
     * companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    public int countByPlanIndex(long planIndex, long companyId);


    /**
     * Returns all the plan business rule mappings where businessRuleIndex = &#63; and
     * companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId);


    /**
     * Returns a range of all the plan business rule mappings where businessRuleIndex =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan business rule mappings where
     * businessRuleIndex = &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan business rule mappings where
     * businessRuleIndex = &#63; and companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByBusinessRuleIndex(long businessRuleIndex, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public PlanBusinessRuleMapping findByBusinessRuleIndex_First(long businessRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the first plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public PlanBusinessRuleMapping fetchByBusinessRuleIndex_First(long businessRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns the last plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public PlanBusinessRuleMapping findByBusinessRuleIndex_Last(long businessRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the last plan business rule mapping in the ordered set where
     * businessRuleIndex = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public PlanBusinessRuleMapping fetchByBusinessRuleIndex_Last(long businessRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where businessRuleIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public PlanBusinessRuleMapping[] findByBusinessRuleIndex_PrevAndNext(long planRuleMappingIndex, long businessRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Removes all the plan business rule mappings where businessRuleIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     */
    public void removeByBusinessRuleIndex(long businessRuleIndex, long companyId);


    /**
     * Returns the number of plan business rule mappings where businessRuleIndex = &#63;
     * and companyId = &#63;.
     *
     * @param businessRuleIndex the business rule index
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    public int countByBusinessRuleIndex(long businessRuleIndex, long companyId);


    /**
     * Returns all the plan business rule mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByCompanyId(long companyId);


    /**
     * Returns a range of all the plan business rule mappings where companyId = &#63;.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the plan business rule mappings where companyId =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan business rule mappings where companyId =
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public PlanBusinessRuleMapping findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the first plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public PlanBusinessRuleMapping fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns the last plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a matching plan business rule
     *             mapping could not be found
     */
    public PlanBusinessRuleMapping findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the last plan business rule mapping in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching plan business rule mapping, or <code>null</code> if a
     *         matching plan business rule mapping could not be found
     */
    public PlanBusinessRuleMapping fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns the plan business rule mappings before and after the current plan business
     * rule mapping in the ordered set where companyId = &#63;.
     *
     * @param planRuleMappingIndex the primary key of the current plan business rule
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public PlanBusinessRuleMapping[] findByCompanyId_PrevAndNext(long planRuleMappingIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator)
            throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Removes all the plan business rule mappings where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of plan business rule mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching plan business rule mappings
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the plan business rule mapping in the entity cache if it is enabled.
     *
     * @param planBusinessRuleMapping the plan business rule mapping
     */
    public void cacheResult(PlanBusinessRuleMapping planBusinessRuleMapping);


    /**
     * Caches the plan business rule mappings in the entity cache if it is enabled.
     *
     * @param planBusinessRuleMappings the plan business rule mappings
     */
    public void cacheResult(java.util.List<PlanBusinessRuleMapping> planBusinessRuleMappings);


    /**
     * Creates a new plan business rule mapping with the primary key. Does not add the
     * plan business rule mapping to the database.
     *
     * @param planRuleMappingIndex the primary key for the new plan business rule mapping
     * @return the new plan business rule mapping
     */
    public PlanBusinessRuleMapping create(long planRuleMappingIndex);


    /**
     * Removes the plan business rule mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping that was removed
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public PlanBusinessRuleMapping remove(long planRuleMappingIndex) throws NoSuchPlanBusinessRuleMappingException;


    public PlanBusinessRuleMapping updateImpl(PlanBusinessRuleMapping planBusinessRuleMapping);


    /**
     * Returns the plan business rule mapping with the primary key or throws a
     * <code>NoSuchPlanBusinessRuleMappingException</code> if it could not be found.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping
     * @throws NoSuchPlanBusinessRuleMappingException if a plan business rule mapping with
     *             the primary key could not be found
     */
    public PlanBusinessRuleMapping findByPrimaryKey(long planRuleMappingIndex) throws NoSuchPlanBusinessRuleMappingException;


    /**
     * Returns the plan business rule mapping with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param planRuleMappingIndex the primary key of the plan business rule mapping
     * @return the plan business rule mapping, or <code>null</code> if a plan business
     *         rule mapping with the primary key could not be found
     */
    public PlanBusinessRuleMapping fetchByPrimaryKey(long planRuleMappingIndex);


    /**
     * Returns all the plan business rule mappings.
     *
     * @return the plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findAll();


    /**
     * Returns a range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @return the range of plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findAll(int start, int end);


    /**
     * Returns an ordered range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator);


    /**
     * Returns an ordered range of all the plan business rule mappings.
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
     * <code>PlanBusinessRuleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of plan business rule mappings
     * @param end the upper bound of the range of plan business rule mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of plan business rule mappings
     */
    public java.util.List<PlanBusinessRuleMapping> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<PlanBusinessRuleMapping> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the plan business rule mappings from the database.
     */
    public void removeAll();


    /**
     * Returns the number of plan business rule mappings.
     *
     * @return the number of plan business rule mappings
     */
    public int countAll();
}