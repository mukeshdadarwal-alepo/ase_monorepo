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

import com.alepo.se.crm.pc.exception.NoSuchBusinessRuleException;
import com.alepo.se.crm.pc.model.BusinessRule;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the business rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BusinessRuleUtil
 * @generated
 */
@ProviderType
public interface BusinessRulePersistence extends BasePersistence<BusinessRule>
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * BusinessRuleUtil} to access the business rule persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
     */

    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBusinessRuleException</code> if it could not be found.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public BusinessRule findByRuleId(String ruleId, long companyId) throws NoSuchBusinessRuleException;


    /**
     * Returns the business rule where ruleId = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the matching business rule, or <code>null</code> if a matching business
     *         rule could not be found
     */
    public BusinessRule fetchByRuleId(String ruleId, long companyId);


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
    public BusinessRule fetchByRuleId(String ruleId, long companyId, boolean useFinderCache);


    /**
     * Removes the business rule where ruleId = &#63; and companyId = &#63; from the
     * database.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the business rule that was removed
     */
    public BusinessRule removeByRuleId(String ruleId, long companyId) throws NoSuchBusinessRuleException;


    /**
     * Returns the number of business rules where ruleId = &#63; and companyId = &#63;.
     *
     * @param ruleId the rule ID
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public int countByRuleId(String ruleId, long companyId);


    /**
     * Returns all the business rules where ruleCategory = &#63; and companyId = &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @return the matching business rules
     */
    public java.util.List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId);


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
    public java.util.List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end);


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
    public java.util.List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public java.util.List<BusinessRule> findByRuleCategory(String ruleCategory, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache);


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
    public BusinessRule findByRuleCategory_First(String ruleCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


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
    public BusinessRule fetchByRuleCategory_First(String ruleCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public BusinessRule findByRuleCategory_Last(String ruleCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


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
    public BusinessRule fetchByRuleCategory_Last(String ruleCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public BusinessRule[] findByRuleCategory_PrevAndNext(long businessRuleIndex, String ruleCategory, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


    /**
     * Removes all the business rules where ruleCategory = &#63; and companyId = &#63;
     * from the database.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     */
    public void removeByRuleCategory(String ruleCategory, long companyId);


    /**
     * Returns the number of business rules where ruleCategory = &#63; and companyId =
     * &#63;.
     *
     * @param ruleCategory the rule category
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public int countByRuleCategory(String ruleCategory, long companyId);


    /**
     * Returns all the business rules where ruleStatus = &#63; and companyId = &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @return the matching business rules
     */
    public java.util.List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId);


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
    public java.util.List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end);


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
    public java.util.List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public java.util.List<BusinessRule> findByRuleStatus(String ruleStatus, long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache);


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
    public BusinessRule findByRuleStatus_First(String ruleStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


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
    public BusinessRule fetchByRuleStatus_First(String ruleStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public BusinessRule findByRuleStatus_Last(String ruleStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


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
    public BusinessRule fetchByRuleStatus_Last(String ruleStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public BusinessRule[] findByRuleStatus_PrevAndNext(long businessRuleIndex, String ruleStatus, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


    /**
     * Removes all the business rules where ruleStatus = &#63; and companyId = &#63; from
     * the database.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     */
    public void removeByRuleStatus(String ruleStatus, long companyId);


    /**
     * Returns the number of business rules where ruleStatus = &#63; and companyId =
     * &#63;.
     *
     * @param ruleStatus the rule status
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public int countByRuleStatus(String ruleStatus, long companyId);


    /**
     * Returns all the business rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching business rules
     */
    public java.util.List<BusinessRule> findByCompanyId(long companyId);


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
    public java.util.List<BusinessRule> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<BusinessRule> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public java.util.List<BusinessRule> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public BusinessRule findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException;


    /**
     * Returns the first business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public BusinessRule fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


    /**
     * Returns the last business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule
     * @throws NoSuchBusinessRuleException if a matching business rule could not be found
     */
    public BusinessRule findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator)
            throws NoSuchBusinessRuleException;


    /**
     * Returns the last business rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching business rule, or <code>null</code> if a matching
     *         business rule could not be found
     */
    public BusinessRule fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public BusinessRule[] findByCompanyId_PrevAndNext(long businessRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator) throws NoSuchBusinessRuleException;


    /**
     * Removes all the business rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of business rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching business rules
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the business rule in the entity cache if it is enabled.
     *
     * @param businessRule the business rule
     */
    public void cacheResult(BusinessRule businessRule);


    /**
     * Caches the business rules in the entity cache if it is enabled.
     *
     * @param businessRules the business rules
     */
    public void cacheResult(java.util.List<BusinessRule> businessRules);


    /**
     * Creates a new business rule with the primary key. Does not add the business rule to
     * the database.
     *
     * @param businessRuleIndex the primary key for the new business rule
     * @return the new business rule
     */
    public BusinessRule create(long businessRuleIndex);


    /**
     * Removes the business rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule that was removed
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public BusinessRule remove(long businessRuleIndex) throws NoSuchBusinessRuleException;


    public BusinessRule updateImpl(BusinessRule businessRule);


    /**
     * Returns the business rule with the primary key or throws a
     * <code>NoSuchBusinessRuleException</code> if it could not be found.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule
     * @throws NoSuchBusinessRuleException if a business rule with the primary key could
     *             not be found
     */
    public BusinessRule findByPrimaryKey(long businessRuleIndex) throws NoSuchBusinessRuleException;


    /**
     * Returns the business rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param businessRuleIndex the primary key of the business rule
     * @return the business rule, or <code>null</code> if a business rule with the primary
     *         key could not be found
     */
    public BusinessRule fetchByPrimaryKey(long businessRuleIndex);


    /**
     * Returns all the business rules.
     *
     * @return the business rules
     */
    public java.util.List<BusinessRule> findAll();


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
    public java.util.List<BusinessRule> findAll(int start, int end);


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
    public java.util.List<BusinessRule> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator);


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
    public java.util.List<BusinessRule> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<BusinessRule> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the business rules from the database.
     */
    public void removeAll();


    /**
     * Returns the number of business rules.
     *
     * @return the number of business rules
     */
    public int countAll();
}