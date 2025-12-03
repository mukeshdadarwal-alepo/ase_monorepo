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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketEscalationRuleException;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the trouble ticket escalation rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketEscalationRuleUtil
 * @generated
 */
@ProviderType
public interface TroubleTicketEscalationRulePersistence extends BasePersistence<TroubleTicketEscalationRule>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link
     * TroubleTicketEscalationRuleUtil} to access the trouble ticket escalation rule
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this interface.
     */
    /**
     * Returns all the trouble ticket escalation rules where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @return the matching trouble ticket escalation rules
     */
    public java.util.List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId);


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
    public java.util.List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId, int start, int end);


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
    public java.util.List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public java.util.List<TroubleTicketEscalationRule> findByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex,
            long companyId, int start, int end, com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator,
            boolean useFinderCache);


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
    public TroubleTicketEscalationRule findByEscalationRuleByCategoryAndSubCategory_First(long categoryIndex, long subCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException;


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
    public TroubleTicketEscalationRule fetchByEscalationRuleByCategoryAndSubCategory_First(long categoryIndex, long subCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public TroubleTicketEscalationRule findByEscalationRuleByCategoryAndSubCategory_Last(long categoryIndex, long subCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException;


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
    public TroubleTicketEscalationRule fetchByEscalationRuleByCategoryAndSubCategory_Last(long categoryIndex, long subCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public TroubleTicketEscalationRule[] findByEscalationRuleByCategoryAndSubCategory_PrevAndNext(long troubleTicketEscalationRuleIndex,
            long categoryIndex, long subCategoryIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException;


    /**
     * Removes all the trouble ticket escalation rules where categoryIndex = &#63; and
     * subCategoryIndex = &#63; and companyId = &#63; from the database.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     */
    public void removeByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId);


    /**
     * Returns the number of trouble ticket escalation rules where categoryIndex = &#63;
     * and subCategoryIndex = &#63; and companyId = &#63;.
     *
     * @param categoryIndex the category index
     * @param subCategoryIndex the sub category index
     * @param companyId the company ID
     * @return the number of matching trouble ticket escalation rules
     */
    public int countByEscalationRuleByCategoryAndSubCategory(long categoryIndex, long subCategoryIndex, long companyId);


    /**
     * Returns all the trouble ticket escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticket escalation rules
     */
    public java.util.List<TroubleTicketEscalationRule> findByCompanyId(long companyId);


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
    public java.util.List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end);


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
    public java.util.List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public java.util.List<TroubleTicketEscalationRule> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean useFinderCache);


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
    public TroubleTicketEscalationRule findByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException;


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
    public TroubleTicketEscalationRule fetchByCompanyId_First(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public TroubleTicketEscalationRule findByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException;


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
    public TroubleTicketEscalationRule fetchByCompanyId_Last(long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public TroubleTicketEscalationRule[] findByCompanyId_PrevAndNext(long troubleTicketEscalationRuleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator)
            throws NoSuchTroubleTicketEscalationRuleException;


    /**
     * Removes all the trouble ticket escalation rules where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of trouble ticket escalation rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticket escalation rules
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the trouble ticket escalation rule in the entity cache if it is enabled.
     *
     * @param troubleTicketEscalationRule the trouble ticket escalation rule
     */
    public void cacheResult(TroubleTicketEscalationRule troubleTicketEscalationRule);


    /**
     * Caches the trouble ticket escalation rules in the entity cache if it is enabled.
     *
     * @param troubleTicketEscalationRules the trouble ticket escalation rules
     */
    public void cacheResult(java.util.List<TroubleTicketEscalationRule> troubleTicketEscalationRules);


    /**
     * Creates a new trouble ticket escalation rule with the primary key. Does not add the
     * trouble ticket escalation rule to the database.
     *
     * @param troubleTicketEscalationRuleIndex the primary key for the new trouble ticket
     *            escalation rule
     * @return the new trouble ticket escalation rule
     */
    public TroubleTicketEscalationRule create(long troubleTicketEscalationRuleIndex);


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
    public TroubleTicketEscalationRule remove(long troubleTicketEscalationRuleIndex) throws NoSuchTroubleTicketEscalationRuleException;


    public TroubleTicketEscalationRule updateImpl(TroubleTicketEscalationRule troubleTicketEscalationRule);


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
    public TroubleTicketEscalationRule findByPrimaryKey(long troubleTicketEscalationRuleIndex) throws NoSuchTroubleTicketEscalationRuleException;


    /**
     * Returns the trouble ticket escalation rule with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param troubleTicketEscalationRuleIndex the primary key of the trouble ticket
     *            escalation rule
     * @return the trouble ticket escalation rule, or <code>null</code> if a trouble
     *         ticket escalation rule with the primary key could not be found
     */
    public TroubleTicketEscalationRule fetchByPrimaryKey(long troubleTicketEscalationRuleIndex);


    /**
     * Returns all the trouble ticket escalation rules.
     *
     * @return the trouble ticket escalation rules
     */
    public java.util.List<TroubleTicketEscalationRule> findAll();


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
    public java.util.List<TroubleTicketEscalationRule> findAll(int start, int end);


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
    public java.util.List<TroubleTicketEscalationRule> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator);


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
    public java.util.List<TroubleTicketEscalationRule> findAll(int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<TroubleTicketEscalationRule> orderByComparator, boolean useFinderCache);


    /**
     * Removes all the trouble ticket escalation rules from the database.
     */
    public void removeAll();


    /**
     * Returns the number of trouble ticket escalation rules.
     *
     * @return the number of trouble ticket escalation rules
     */
    public int countAll();
}