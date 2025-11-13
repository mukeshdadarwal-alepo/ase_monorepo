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

import com.alepo.se.crm.pc.model.BusinessRule;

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
 * The persistence utility for the business rule service. This utility wraps
 * <code>com.alepo.se.crm.pc.service.persistence.impl.BusinessRulePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRulePersistence
 * @generated
 */
public class BusinessRuleUtil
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
    public static void clearCache(BusinessRule businessRule)
    {
        getPersistence().clearCache(businessRule);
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
    public static Map<Serializable, BusinessRule> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<BusinessRule> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<BusinessRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<BusinessRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static BusinessRule update(BusinessRule businessRule)
    {
        return getPersistence().update(businessRule);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static BusinessRule update(BusinessRule businessRule, ServiceContext serviceContext)
    {
        return getPersistence().update(businessRule, serviceContext);
    }


    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBusinessRuleException</code> if it could not be found.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByRuleId(String ruleId, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleId(ruleId, companyId);
    }


    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the matching business rule, or <code>null</code> if a matching business
     *         rule could not be found
     */
    public static BusinessRule fetchByRuleId(String ruleId, long companyId)
    {
        return getPersistence().fetchByRuleId(ruleId, companyId);
    }


    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching business rule, or <code>null</code> if a matching business
     *         rule could not be found
     */
    public static BusinessRule fetchByRuleId(String ruleId, long companyId, boolean useFinderCache)
    {
        return getPersistence().fetchByRuleId(ruleId, companyId, useFinderCache);
    }


    /**
     * Removes the business rule where ruleId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the business rule that was removed
     */
    public static BusinessRule removeByRuleId(String ruleId, long companyId) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().removeByRuleId(ruleId, companyId);
    }


    /**
     * Returns the number of business rules where ruleId = &#63; and companyId = &#63;.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public static int countByRuleId(String ruleId, long companyId)
    {
        return getPersistence().countByRuleId(ruleId, companyId);
    }


    /**
     * Returns all the business rules where ruleCategory = &#63; and companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @return the matching business rules
     */
    public static List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId)
    {
        return getPersistence().findByRuleCategory(ruleCategory, companyId);
    }


    /**
     * Returns a range of all the business rules where ruleCategory = &#63; and companyId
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of matching business rules
     */
    public static List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end)
    {
        return getPersistence().findByRuleCategory(ruleCategory, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the business rules where ruleCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching business rules
     */
    public static List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().findByRuleCategory(ruleCategory, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the business rules where ruleCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching business rules
     */
    public static List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRuleCategory(ruleCategory, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByRuleCategory_First(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleCategory_First(ruleCategory, companyId, orderByComparator);
    }


    /**
     * Returns the first business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public static BusinessRule fetchByRuleCategory_First(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().fetchByRuleCategory_First(ruleCategory, companyId, orderByComparator);
    }


    /**
     * Returns the last business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByRuleCategory_Last(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleCategory_Last(ruleCategory, companyId, orderByComparator);
    }


    /**
     * Returns the last business rule in the ordered set where ruleCategory = &#63; and
     * companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public static BusinessRule fetchByRuleCategory_Last(String ruleCategory, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().fetchByRuleCategory_Last(ruleCategory, companyId, orderByComparator);
    }


    /**
     * Returns the business rules before and after the current business rule in the
     * ordered set where ruleCategory = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the primary key of the current business rule
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public static BusinessRule[] findByRuleCategory_PrevAndNext(long businessRuleIndex, String ruleCategory, long companyId,
            OrderByComparator<BusinessRule> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleCategory_PrevAndNext(businessRuleIndex, ruleCategory, companyId, orderByComparator);
    }


    /**
     * Removes all the business rules where ruleCategory = &#63; and companyId = &#63;
     * from the database.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     */
    public static void removeByRuleCategory(String ruleCategory, long companyId)
    {
        getPersistence().removeByRuleCategory(ruleCategory, companyId);
    }


    /**
     * Returns the number of business rules where ruleCategory = &#63; and companyId =
     * &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public static int countByRuleCategory(String ruleCategory, long companyId)
    {
        return getPersistence().countByRuleCategory(ruleCategory, companyId);
    }


    /**
     * Returns all the business rules where ruleStatus = &#63; and companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @return the matching business rules
     */
    public static List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId)
    {
        return getPersistence().findByRuleStatus(ruleStatus, companyId);
    }


    /**
     * Returns a range of all the business rules where ruleStatus = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of matching business rules
     */
    public static List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end)
    {
        return getPersistence().findByRuleStatus(ruleStatus, companyId, start, end);
    }


    /**
     * Returns an ordered range of all the business rules where ruleStatus = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching business rules
     */
    public static List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().findByRuleStatus(ruleStatus, companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the business rules where ruleStatus = &#63; and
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
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching business rules
     */
    public static List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end,
            OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByRuleStatus(ruleStatus, companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByRuleStatus_First(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleStatus_First(ruleStatus, companyId, orderByComparator);
    }


    /**
     * Returns the first business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public static BusinessRule fetchByRuleStatus_First(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().fetchByRuleStatus_First(ruleStatus, companyId, orderByComparator);
    }


    /**
     * Returns the last business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByRuleStatus_Last(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleStatus_Last(ruleStatus, companyId, orderByComparator);
    }


    /**
     * Returns the last business rule in the ordered set where ruleStatus = &#63; and
     * companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public static BusinessRule fetchByRuleStatus_Last(String ruleStatus, long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().fetchByRuleStatus_Last(ruleStatus, companyId, orderByComparator);
    }


    /**
     * Returns the business rules before and after the current business rule in the
     * ordered set where ruleStatus = &#63; and companyId = &#63;.
     *
     * @param businessRuleIndex the primary key of the current business rule
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public static BusinessRule[] findByRuleStatus_PrevAndNext(long businessRuleIndex, String ruleStatus, long companyId,
            OrderByComparator<BusinessRule> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByRuleStatus_PrevAndNext(businessRuleIndex, ruleStatus, companyId, orderByComparator);
    }


    /**
     * Removes all the business rules where ruleStatus = &#63; and companyId = &#63; from
     * the database.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     */
    public static void removeByRuleStatus(String ruleStatus, long companyId)
    {
        getPersistence().removeByRuleStatus(ruleStatus, companyId);
    }


    /**
     * Returns the number of business rules where ruleStatus = &#63; and companyId =
     * &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public static int countByRuleStatus(String ruleStatus, long companyId)
    {
        return getPersistence().countByRuleStatus(ruleStatus, companyId);
    }


    /**
     * Returns all the business rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching business rules
     */
    public static List<BusinessRule> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the business rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of matching business rules
     */
    public static List<BusinessRule> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the business rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching business rules
     */
    public static List<BusinessRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the business rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching business rules
     */
    public static List<BusinessRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<BusinessRule> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByCompanyId_First(long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public static BusinessRule fetchByCompanyId_First(long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public static BusinessRule findByCompanyId_Last(long companyId, OrderByComparator<BusinessRule> orderByComparator)
            throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public static BusinessRule fetchByCompanyId_Last(long companyId, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the business rules before and after the current business rule in the
     * ordered set where companyId = &#63;.
     *
     * @param businessRuleIndex the primary key of the current business rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public static BusinessRule[] findByCompanyId_PrevAndNext(long businessRuleIndex, long companyId,
            OrderByComparator<BusinessRule> orderByComparator) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByCompanyId_PrevAndNext(businessRuleIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the business rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of business rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the business rule in the entity cache if it is enabled.
     *
     * @param businessRule the business rule
     */
    public static void cacheResult(BusinessRule businessRule)
    {
        getPersistence().cacheResult(businessRule);
    }


    /**
     * Caches the business rules in the entity cache if it is enabled.
     *
     * @param businessRules the business rules
     */
    public static void cacheResult(List<BusinessRule> businessRules)
    {
        getPersistence().cacheResult(businessRules);
    }


    /**
     * Creates a new business rule with the primary key. Does not add the business rule to
     * the database.
     *
     * @param businessRuleIndex the primary key for the new business rule
     * @return the new business rule
     */
    public static BusinessRule create(long businessRuleIndex)
    {
        return getPersistence().create(businessRuleIndex);
    }


    /**
     * Removes the business rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule that was removed
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public static BusinessRule remove(long businessRuleIndex) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().remove(businessRuleIndex);
    }


    public static BusinessRule updateImpl(BusinessRule businessRule)
    {
        return getPersistence().updateImpl(businessRule);
    }


    /**
     * Returns the business rule with the primary key or throws a
     * <code>NoSuchBusinessRuleException</code> if it could not be found.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public static BusinessRule findByPrimaryKey(long businessRuleIndex) throws com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException
    {
        return getPersistence().findByPrimaryKey(businessRuleIndex);
    }


    /**
     * Returns the business rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule, or <code>null</code> if a business rule with the primary
     *         key could not be found
     */
    public static BusinessRule fetchByPrimaryKey(long businessRuleIndex)
    {
        return getPersistence().fetchByPrimaryKey(businessRuleIndex);
    }


    /**
     * Returns all the business rules.
     *
     * @return the business rules
     */
    public static List<BusinessRule> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the business rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @return the range of business rules
     */
    public static List<BusinessRule> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the business rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of business rules
     */
    public static List<BusinessRule> findAll(int start, int end, OrderByComparator<BusinessRule> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the business rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BusinessRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of business rules
     * @param end the upper bound of the range of business rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of business rules
     */
    public static List<BusinessRule> findAll(int start, int end, OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the business rules from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of business rules.
     *
     * @return the number of business rules
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static BusinessRulePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<BusinessRulePersistence, BusinessRulePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(BusinessRulePersistence.class);
        ServiceTracker<BusinessRulePersistence, BusinessRulePersistence> serviceTracker = new ServiceTracker<BusinessRulePersistence, BusinessRulePersistence>(
                bundle.getBundleContext(), BusinessRulePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}