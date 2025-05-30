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

import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;


/**
 * The persistence utility for the trouble ticket escalation rule service. This utility
 * wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.TroubleTicketEscalationRulePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRulePersistence
 * @generated
 */
public class TroubleTicketEscalationRuleUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
     */
    public static void clearCache()
    {
        getPersistence().clearCache();
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
     */
    public static void clearCache(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        getPersistence().clearCache(troubleTicketEscalationRule);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
     */
    public static long countWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().countWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
     */
    public static Map<Serializable, TroubleTicketEscalationRule> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<TroubleTicketEscalationRule> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<TroubleTicketEscalationRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<TroubleTicketEscalationRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static TroubleTicketEscalationRule update(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return getPersistence().update(troubleTicketEscalationRule);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static TroubleTicketEscalationRule update(TroubleTicketEscalationRule troubleTicketEscalationRule, ServiceContext serviceContext)
    {
        return getPersistence().update(troubleTicketEscalationRule, serviceContext);
    }


    /**
     * Returns all the trouble ticket escalation rules where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @return the matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId)
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId);
    }


    /**
     * Returns a range of all the trouble ticket escalation rules where categoryIndex =
     * &#63; and subCategoryIndex = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId, int start, int end)
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId, int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, start, end,
                orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId, int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId, start, end,
                orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    public static TroubleTicketEscalationRule findByEscalationRuleByCategoryAndSubCategory_First(long categoryIndex, long subCategoryIndex,
            long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory_First(categoryIndex, subCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule, or <code>null</code> if
     *         a matching trouble ticket escalation rule could not be found
     */
    public static TroubleTicketEscalationRule fetchByEscalationRuleByCategoryAndSubCategory_First(long categoryIndex, long subCategoryIndex,
            long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByEscalationRuleByCategoryAndSubCategory_First(categoryIndex, subCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    public static TroubleTicketEscalationRule findByEscalationRuleByCategoryAndSubCategory_Last(long categoryIndex, long subCategoryIndex,
            long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory_Last(categoryIndex, subCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where
     * categoryIndex = &#63; and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule, or <code>null</code> if a
     *         matching trouble ticket escalation rule could not be found
     */
    public static TroubleTicketEscalationRule fetchByEscalationRuleByCategoryAndSubCategory_Last(long categoryIndex, long subCategoryIndex,
            long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByEscalationRuleByCategoryAndSubCategory_Last(categoryIndex, subCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Returns the trouble ticket escalation rules before and after the current trouble
     * ticket escalation rule in the ordered set where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the current trouble
     *            ticket escalation rule
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    public static TroubleTicketEscalationRule[] findByEscalationRuleByCategoryAndSubCategory_PrevAndNext(long troubleTicketEscalationRuleIndex,
            long categoryIndex, long subCategoryIndex, long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByEscalationRuleByCategoryAndSubCategory_PrevAndNext(troubleTicketEscalationRuleIndex, categoryIndex,
                subCategoryIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the trouble ticket escalation rules where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63; from the database.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     */
    public static void removeByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId)
    {
        getPersistence().removeByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId);
    }


    /**
     * Returns the number of trouble ticket escalation rules where categoryIndex = &#63;
     * and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @return the number of matching trouble ticket escalation rules
     */
    public static int countByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId)
    {
        return getPersistence().countByEscalationRuleByCategoryAndSubCategory(categoryIndex, subCategoryIndex, companyId);
    }


    /**
     * Returns all the trouble ticket escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the trouble ticket escalation rules where companyId = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where companyId
     * = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules where companyId
     * = &#63;.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    public static TroubleTicketEscalationRule findByCompanyId_First(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble ticket escalation rule, or <code>null</code> if
     *         a matching trouble ticket escalation rule could not be found
     */
    public static TroubleTicketEscalationRule fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a matching trouble ticket
     *             escalation rule could not be found
     */
    public static TroubleTicketEscalationRule findByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last trouble ticket escalation rule in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble ticket escalation rule, or <code>null</code> if a
     *         matching trouble ticket escalation rule could not be found
     */
    public static TroubleTicketEscalationRule fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the trouble ticket escalation rules before and after the current trouble
     * ticket escalation rule in the ordered set where companyId = &#63;.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the current trouble
     *            ticket escalation rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    public static TroubleTicketEscalationRule[] findByCompanyId_PrevAndNext(long troubleTicketEscalationRuleIndex, long companyId,
            OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByCompanyId_PrevAndNext(troubleTicketEscalationRuleIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the trouble ticket escalation rules where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of trouble ticket escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket escalation rules
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the trouble ticket escalation rule in the entity cache if it is enabled.
     *
     * @param troubleTicketEscalationRule the trouble ticket escalation rule
     */
    public static void cacheResult(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        getPersistence().cacheResult(troubleTicketEscalationRule);
    }


    /**
     * Caches the trouble ticket escalation rules in the entity cache if it is enabled.
     *
     * @param troubleTicketEscalationRules the trouble ticket escalation rules
     */
    public static void cacheResult(List<TroubleTicketEscalationRule> troubleTicketEscalationRules)
    {
        getPersistence().cacheResult(troubleTicketEscalationRules);
    }


    /**
     * Creates a new trouble ticket escalation rule with the primary key. Does not add the
     * trouble ticket escalation rule to the database.
     *
     * @param troubleTicketEscalationRuleIndex the primary key for the new trouble ticket
     *            escalation rule
     * @return the new trouble ticket escalation rule
     */
    public static TroubleTicketEscalationRule create(long troubleTicketEscalationRuleIndex)
    {
        return getPersistence().create(troubleTicketEscalationRuleIndex);
    }


    /**
     * Removes the trouble ticket escalation rule with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule that was removed
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    public static TroubleTicketEscalationRule remove(long troubleTicketEscalationRuleIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().remove(troubleTicketEscalationRuleIndex);
    }


    public static TroubleTicketEscalationRule updateImpl(TroubleTicketEscalationRule troubleTicketEscalationRule)
    {
        return getPersistence().updateImpl(troubleTicketEscalationRule);
    }


    /**
     * Returns the trouble ticket escalation rule with the primary key or throws a
     * <code>NoSuchTroubleTicketEscalationRuleException</code> if it could not be found.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule
     * @throws NoSuchTroubleTicketEscalationRuleException if a trouble ticket escalation
     *             rule with the primary key could not be found
     */
    public static TroubleTicketEscalationRule findByPrimaryKey(long troubleTicketEscalationRuleIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException
    {
        return getPersistence().findByPrimaryKey(troubleTicketEscalationRuleIndex);
    }


    /**
     * Returns the trouble ticket escalation rule with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule, or <code>null</code> if a trouble
     *         ticket escalation rule with the primary key could not be found
     */
    public static TroubleTicketEscalationRule fetchByPrimaryKey(long troubleTicketEscalationRuleIndex)
    {
        return getPersistence().fetchByPrimaryKey(troubleTicketEscalationRuleIndex);
    }


    /**
     * Returns all the trouble ticket escalation rules.
     *
     * @return the trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the trouble ticket escalation rules.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @return the range of trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findAll(int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the trouble ticket escalation rules.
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
     * <code>TroubleTicketEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticket escalation rules
     * @param end the upper bound of the range of trouble ticket escalation rules (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticket escalation rules
     */
    public static List<TroubleTicketEscalationRule> findAll(int start, int end, OrderByComparator<TroubleTicketEscalationRule> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the trouble ticket escalation rules from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of trouble ticket escalation rules.
     *
     * @return the number of trouble ticket escalation rules
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static TroubleTicketEscalationRulePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<TroubleTicketEscalationRulePersistence, TroubleTicketEscalationRulePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(TroubleTicketEscalationRulePersistence.class);
        ServiceTracker<TroubleTicketEscalationRulePersistence, TroubleTicketEscalationRulePersistence> serviceTracker = new ServiceTracker<TroubleTicketEscalationRulePersistence, TroubleTicketEscalationRulePersistence>(
                bundle.getBundleContext(), TroubleTicketEscalationRulePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}