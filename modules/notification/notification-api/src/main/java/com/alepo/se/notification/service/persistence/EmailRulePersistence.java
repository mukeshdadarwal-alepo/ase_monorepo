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
package com.alepo.se.notification.service.persistence;

import com.alepo.se.notification.exception.NoSuchEmailRuleException;
import com.alepo.se.notification.model.EmailRule;

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import org.osgi.annotation.versioning.ProviderType;


/**
 * The persistence interface for the email rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleUtil
 * @generated
 */
@ProviderType
public interface EmailRulePersistence extends BasePersistence<EmailRule>
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this interface directly. Always use {@link EmailRuleUtil}
     * to access the email rule persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this interface.
     */
    /**
     * Returns all the email rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rules
     */
    public java.util.List<EmailRule> findByCompanyId(long companyId);


    /**
     * Returns a range of all the email rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @return the range of matching email rules
     */
    public java.util.List<EmailRule> findByCompanyId(long companyId, int start, int end);


    /**
     * Returns an ordered range of all the email rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching email rules
     */
    public java.util.List<EmailRule> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator);


    /**
     * Returns an ordered range of all the email rules where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching email rules
     */
    public java.util.List<EmailRule> findByCompanyId(long companyId, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator, boolean useFinderCache);


    /**
     * Returns the first email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule
     * @throws NoSuchEmailRuleException if a matching email rule could not be found
     */
    public EmailRule findByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator)
            throws NoSuchEmailRuleException;


    /**
     * Returns the first email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule, or <code>null</code> if a matching email
     *         rule could not be found
     */
    public EmailRule fetchByCompanyId_First(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator);


    /**
     * Returns the last email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule
     * @throws NoSuchEmailRuleException if a matching email rule could not be found
     */
    public EmailRule findByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator)
            throws NoSuchEmailRuleException;


    /**
     * Returns the last email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule, or <code>null</code> if a matching email rule
     *         could not be found
     */
    public EmailRule fetchByCompanyId_Last(long companyId, com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator);


    /**
     * Returns the email rules before and after the current email rule in the ordered set
     * where companyId = &#63;.
     *
     * @param ruleIndex the primary key of the current email rule
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    public EmailRule[] findByCompanyId_PrevAndNext(long ruleIndex, long companyId,
            com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator) throws NoSuchEmailRuleException;


    /**
     * Removes all the email rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public void removeByCompanyId(long companyId);


    /**
     * Returns the number of email rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rules
     */
    public int countByCompanyId(long companyId);


    /**
     * Caches the email rule in the entity cache if it is enabled.
     *
     * @param emailRule the email rule
     */
    public void cacheResult(EmailRule emailRule);


    /**
     * Caches the email rules in the entity cache if it is enabled.
     *
     * @param emailRules the email rules
     */
    public void cacheResult(java.util.List<EmailRule> emailRules);


    /**
     * Creates a new email rule with the primary key. Does not add the email rule to the
     * database.
     *
     * @param ruleIndex the primary key for the new email rule
     * @return the new email rule
     */
    public EmailRule create(long ruleIndex);


    /**
     * Removes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule that was removed
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    public EmailRule remove(long ruleIndex) throws NoSuchEmailRuleException;


    public EmailRule updateImpl(EmailRule emailRule);


    /**
     * Returns the email rule with the primary key or throws a
     * <code>NoSuchEmailRuleException</code> if it could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    public EmailRule findByPrimaryKey(long ruleIndex) throws NoSuchEmailRuleException;


    /**
     * Returns the email rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule, or <code>null</code> if a email rule with the primary key
     *         could not be found
     */
    public EmailRule fetchByPrimaryKey(long ruleIndex);


    /**
     * Returns all the email rules.
     *
     * @return the email rules
     */
    public java.util.List<EmailRule> findAll();


    /**
     * Returns a range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @return the range of email rules
     */
    public java.util.List<EmailRule> findAll(int start, int end);


    /**
     * Returns an ordered range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rules
     */
    public java.util.List<EmailRule> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator);


    /**
     * Returns an ordered range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rules
     */
    public java.util.List<EmailRule> findAll(int start, int end, com.liferay.portal.kernel.util.OrderByComparator<EmailRule> orderByComparator,
            boolean useFinderCache);


    /**
     * Removes all the email rules from the database.
     */
    public void removeAll();


    /**
     * Returns the number of email rules.
     *
     * @return the number of email rules
     */
    public int countAll();
}