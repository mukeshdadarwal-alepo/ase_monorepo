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

import com.alepo.se.crm.tt.model.AppliedEscalationRule;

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
 * The persistence utility for the applied escalation rule service. This utility wraps
 * <code>com.alepo.se.crm.tt.service.persistence.impl.AppliedEscalationRulePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AppliedEscalationRulePersistence
 * @generated
 */
public class AppliedEscalationRuleUtil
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
    public static void clearCache(AppliedEscalationRule appliedEscalationRule)
    {
        getPersistence().clearCache(appliedEscalationRule);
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
    public static Map<Serializable, AppliedEscalationRule> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<AppliedEscalationRule> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<AppliedEscalationRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<AppliedEscalationRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static AppliedEscalationRule update(AppliedEscalationRule appliedEscalationRule)
    {
        return getPersistence().update(appliedEscalationRule);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static AppliedEscalationRule update(AppliedEscalationRule appliedEscalationRule, ServiceContext serviceContext)
    {
        return getPersistence().update(appliedEscalationRule, serviceContext);
    }


    /**
     * Returns all the applied escalation rules where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        return getPersistence().findByEscalationByTroubleTicket(troubleTicketIndex, companyId);
    }


    /**
     * Returns a range of all the applied escalation rules where troubleTicketIndex =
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId, int start, int end)
    {
        return getPersistence().findByEscalationByTroubleTicket(troubleTicketIndex, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where
     * troubleTicketIndex = &#63; and companyId = &#63;.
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().findByEscalationByTroubleTicket(troubleTicketIndex, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where
     * troubleTicketIndex = &#63; and companyId = &#63;.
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByEscalationByTroubleTicket(long troubleTicketIndex, long companyId, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByEscalationByTroubleTicket(troubleTicketIndex, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    public static AppliedEscalationRule findByEscalationByTroubleTicket_First(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByEscalationByTroubleTicket_First(troubleTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the first applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    public static AppliedEscalationRule fetchByEscalationByTroubleTicket_First(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByEscalationByTroubleTicket_First(troubleTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    public static AppliedEscalationRule findByEscalationByTroubleTicket_Last(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByEscalationByTroubleTicket_Last(troubleTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the last applied escalation rule in the ordered set where
     * troubleTicketIndex = &#63; and companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    public static AppliedEscalationRule fetchByEscalationByTroubleTicket_Last(long troubleTicketIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByEscalationByTroubleTicket_Last(troubleTicketIndex, companyId, orderByComparator);
    }


    /**
     * Returns the applied escalation rules before and after the current applied
     * escalation rule in the ordered set where troubleTicketIndex = &#63; and companyId =
     * &#63;.
     *
     * @param appliedEscalationRuleIndex the primary key of the current applied escalation
     *            rule
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    public static AppliedEscalationRule[] findByEscalationByTroubleTicket_PrevAndNext(long appliedEscalationRuleIndex, long troubleTicketIndex,
            long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByEscalationByTroubleTicket_PrevAndNext(appliedEscalationRuleIndex, troubleTicketIndex, companyId,
                orderByComparator);
    }


    /**
     * Removes all the applied escalation rules where troubleTicketIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     */
    public static void removeByEscalationByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        getPersistence().removeByEscalationByTroubleTicket(troubleTicketIndex, companyId);
    }


    /**
     * Returns the number of applied escalation rules where troubleTicketIndex = &#63; and
     * companyId = &#63;.
     *
     * @param troubleTicketIndex the trouble ticket index
     * @param companyId the company ID
     * @return the number of matching applied escalation rules
     */
    public static int countByEscalationByTroubleTicket(long troubleTicketIndex, long companyId)
    {
        return getPersistence().countByEscalationByTroubleTicket(troubleTicketIndex, companyId);
    }


    /**
     * Returns all the applied escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the applied escalation rules where companyId = &#63;.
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where companyId =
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the applied escalation rules where companyId =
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching applied escalation rules
     */
    public static List<AppliedEscalationRule> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<AppliedEscalationRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    public static AppliedEscalationRule findByCompanyId_First(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    public static AppliedEscalationRule fetchByCompanyId_First(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a matching applied escalation rule
     *             could not be found
     */
    public static AppliedEscalationRule findByCompanyId_Last(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
            throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last applied escalation rule in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching applied escalation rule, or <code>null</code> if a
     *         matching applied escalation rule could not be found
     */
    public static AppliedEscalationRule fetchByCompanyId_Last(long companyId, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the applied escalation rules before and after the current applied
     * escalation rule in the ordered set where companyId = &#63;.
     *
     * @param appliedEscalationRuleIndex the primary key of the current applied escalation
     *            rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    public static AppliedEscalationRule[] findByCompanyId_PrevAndNext(long appliedEscalationRuleIndex, long companyId,
            OrderByComparator<AppliedEscalationRule> orderByComparator) throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByCompanyId_PrevAndNext(appliedEscalationRuleIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the applied escalation rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of applied escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching applied escalation rules
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the applied escalation rule in the entity cache if it is enabled.
     *
     * @param appliedEscalationRule the applied escalation rule
     */
    public static void cacheResult(AppliedEscalationRule appliedEscalationRule)
    {
        getPersistence().cacheResult(appliedEscalationRule);
    }


    /**
     * Caches the applied escalation rules in the entity cache if it is enabled.
     *
     * @param appliedEscalationRules the applied escalation rules
     */
    public static void cacheResult(List<AppliedEscalationRule> appliedEscalationRules)
    {
        getPersistence().cacheResult(appliedEscalationRules);
    }


    /**
     * Creates a new applied escalation rule with the primary key. Does not add the
     * applied escalation rule to the database.
     *
     * @param appliedEscalationRuleIndex the primary key for the new applied escalation
     *            rule
     * @return the new applied escalation rule
     */
    public static AppliedEscalationRule create(long appliedEscalationRuleIndex)
    {
        return getPersistence().create(appliedEscalationRuleIndex);
    }


    /**
     * Removes the applied escalation rule with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule that was removed
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    public static AppliedEscalationRule remove(long appliedEscalationRuleIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().remove(appliedEscalationRuleIndex);
    }


    public static AppliedEscalationRule updateImpl(AppliedEscalationRule appliedEscalationRule)
    {
        return getPersistence().updateImpl(appliedEscalationRule);
    }


    /**
     * Returns the applied escalation rule with the primary key or throws a
     * <code>NoSuchAppliedEscalationRuleException</code> if it could not be found.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule
     * @throws NoSuchAppliedEscalationRuleException if a applied escalation rule with the
     *             primary key could not be found
     */
    public static AppliedEscalationRule findByPrimaryKey(long appliedEscalationRuleIndex)
            throws com.alepo.se.crm.tt.exception.NoSuchAppliedEscalationRuleException
    {
        return getPersistence().findByPrimaryKey(appliedEscalationRuleIndex);
    }


    /**
     * Returns the applied escalation rule with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param appliedEscalationRuleIndex the primary key of the applied escalation rule
     * @return the applied escalation rule, or <code>null</code> if a applied escalation
     *         rule with the primary key could not be found
     */
    public static AppliedEscalationRule fetchByPrimaryKey(long appliedEscalationRuleIndex)
    {
        return getPersistence().fetchByPrimaryKey(appliedEscalationRuleIndex);
    }


    /**
     * Returns all the applied escalation rules.
     *
     * @return the applied escalation rules
     */
    public static List<AppliedEscalationRule> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the applied escalation rules.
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @return the range of applied escalation rules
     */
    public static List<AppliedEscalationRule> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the applied escalation rules.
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of applied escalation rules
     */
    public static List<AppliedEscalationRule> findAll(int start, int end, OrderByComparator<AppliedEscalationRule> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the applied escalation rules.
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
     * <code>AppliedEscalationRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of applied escalation rules
     * @param end the upper bound of the range of applied escalation rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of applied escalation rules
     */
    public static List<AppliedEscalationRule> findAll(int start, int end, OrderByComparator<AppliedEscalationRule> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the applied escalation rules from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of applied escalation rules.
     *
     * @return the number of applied escalation rules
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static AppliedEscalationRulePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<AppliedEscalationRulePersistence, AppliedEscalationRulePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(AppliedEscalationRulePersistence.class);
        ServiceTracker<AppliedEscalationRulePersistence, AppliedEscalationRulePersistence> serviceTracker = new ServiceTracker<AppliedEscalationRulePersistence, AppliedEscalationRulePersistence>(
                bundle.getBundleContext(), AppliedEscalationRulePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}