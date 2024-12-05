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

import com.alepo.se.notification.model.EmailRule;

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
 * The persistence utility for the email rule service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.EmailRulePersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRulePersistence
 * @generated
 */
public class EmailRuleUtil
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
    public static void clearCache(EmailRule emailRule)
    {
        getPersistence().clearCache(emailRule);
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
    public static Map<Serializable, EmailRule> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<EmailRule> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<EmailRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<EmailRule> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<EmailRule> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static EmailRule update(EmailRule emailRule)
    {
        return getPersistence().update(emailRule);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static EmailRule update(EmailRule emailRule, ServiceContext serviceContext)
    {
        return getPersistence().update(emailRule, serviceContext);
    }


    /**
     * Returns all the email rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rules
     */
    public static List<EmailRule> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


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
    public static List<EmailRule> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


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
    public static List<EmailRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<EmailRule> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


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
    public static List<EmailRule> findByCompanyId(long companyId, int start, int end, OrderByComparator<EmailRule> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule
     * @throws NoSuchEmailRuleException if a matching email rule could not be found
     */
    public static EmailRule findByCompanyId_First(long companyId, OrderByComparator<EmailRule> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule, or <code>null</code> if a matching email
     *         rule could not be found
     */
    public static EmailRule fetchByCompanyId_First(long companyId, OrderByComparator<EmailRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule
     * @throws NoSuchEmailRuleException if a matching email rule could not be found
     */
    public static EmailRule findByCompanyId_Last(long companyId, OrderByComparator<EmailRule> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last email rule in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule, or <code>null</code> if a matching email rule
     *         could not be found
     */
    public static EmailRule fetchByCompanyId_Last(long companyId, OrderByComparator<EmailRule> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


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
    public static EmailRule[] findByCompanyId_PrevAndNext(long ruleIndex, long companyId, OrderByComparator<EmailRule> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleException
    {
        return getPersistence().findByCompanyId_PrevAndNext(ruleIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the email rules where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of email rules where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rules
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the email rule in the entity cache if it is enabled.
     *
     * @param emailRule the email rule
     */
    public static void cacheResult(EmailRule emailRule)
    {
        getPersistence().cacheResult(emailRule);
    }


    /**
     * Caches the email rules in the entity cache if it is enabled.
     *
     * @param emailRules the email rules
     */
    public static void cacheResult(List<EmailRule> emailRules)
    {
        getPersistence().cacheResult(emailRules);
    }


    /**
     * Creates a new email rule with the primary key. Does not add the email rule to the
     * database.
     *
     * @param ruleIndex the primary key for the new email rule
     * @return the new email rule
     */
    public static EmailRule create(long ruleIndex)
    {
        return getPersistence().create(ruleIndex);
    }


    /**
     * Removes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule that was removed
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    public static EmailRule remove(long ruleIndex) throws com.alepo.se.notification.exception.NoSuchEmailRuleException
    {
        return getPersistence().remove(ruleIndex);
    }


    public static EmailRule updateImpl(EmailRule emailRule)
    {
        return getPersistence().updateImpl(emailRule);
    }


    /**
     * Returns the email rule with the primary key or throws a
     * <code>NoSuchEmailRuleException</code> if it could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    public static EmailRule findByPrimaryKey(long ruleIndex) throws com.alepo.se.notification.exception.NoSuchEmailRuleException
    {
        return getPersistence().findByPrimaryKey(ruleIndex);
    }


    /**
     * Returns the email rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule, or <code>null</code> if a email rule with the primary key
     *         could not be found
     */
    public static EmailRule fetchByPrimaryKey(long ruleIndex)
    {
        return getPersistence().fetchByPrimaryKey(ruleIndex);
    }


    /**
     * Returns all the email rules.
     *
     * @return the email rules
     */
    public static List<EmailRule> findAll()
    {
        return getPersistence().findAll();
    }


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
    public static List<EmailRule> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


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
    public static List<EmailRule> findAll(int start, int end, OrderByComparator<EmailRule> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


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
    public static List<EmailRule> findAll(int start, int end, OrderByComparator<EmailRule> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the email rules from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of email rules.
     *
     * @return the number of email rules
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EmailRulePersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EmailRulePersistence, EmailRulePersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EmailRulePersistence.class);
        ServiceTracker<EmailRulePersistence, EmailRulePersistence> serviceTracker = new ServiceTracker<EmailRulePersistence, EmailRulePersistence>(
                bundle.getBundleContext(), EmailRulePersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}