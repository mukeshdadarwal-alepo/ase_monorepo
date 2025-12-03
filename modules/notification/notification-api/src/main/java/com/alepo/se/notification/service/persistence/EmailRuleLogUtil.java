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

import com.alepo.se.notification.model.EmailRuleLog;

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
 * The persistence utility for the email rule log service. This utility wraps
 * <code>com.alepo.se.notification.service.persistence.impl.EmailRuleLogPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see EmailRuleLogPersistence
 * @generated
 */
public class EmailRuleLogUtil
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
    public static void clearCache(EmailRuleLog emailRuleLog)
    {
        getPersistence().clearCache(emailRuleLog);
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
    public static Map<Serializable, EmailRuleLog> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<EmailRuleLog> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<EmailRuleLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<EmailRuleLog> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<EmailRuleLog> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static EmailRuleLog update(EmailRuleLog emailRuleLog)
    {
        return getPersistence().update(emailRuleLog);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static EmailRuleLog update(EmailRuleLog emailRuleLog, ServiceContext serviceContext)
    {
        return getPersistence().update(emailRuleLog, serviceContext);
    }


    /**
     * Returns all the email rule logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching email rule logs
     */
    public static List<EmailRuleLog> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the email rule logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @return the range of matching email rule logs
     */
    public static List<EmailRuleLog> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the email rule logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching email rule logs
     */
    public static List<EmailRuleLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<EmailRuleLog> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the email rule logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching email rule logs
     */
    public static List<EmailRuleLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<EmailRuleLog> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule log
     * @throws NoSuchEmailRuleLogException if a matching email rule log could not be found
     */
    public static EmailRuleLog findByCompanyId_First(long companyId, OrderByComparator<EmailRuleLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleLogException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching email rule log, or <code>null</code> if a matching email
     *         rule log could not be found
     */
    public static EmailRuleLog fetchByCompanyId_First(long companyId, OrderByComparator<EmailRuleLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule log
     * @throws NoSuchEmailRuleLogException if a matching email rule log could not be found
     */
    public static EmailRuleLog findByCompanyId_Last(long companyId, OrderByComparator<EmailRuleLog> orderByComparator)
            throws com.alepo.se.notification.exception.NoSuchEmailRuleLogException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last email rule log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching email rule log, or <code>null</code> if a matching email
     *         rule log could not be found
     */
    public static EmailRuleLog fetchByCompanyId_Last(long companyId, OrderByComparator<EmailRuleLog> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the email rule logs before and after the current email rule log in the
     * ordered set where companyId = &#63;.
     *
     * @param emailRuleLogIndex the primary key of the current email rule log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next email rule log
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    public static EmailRuleLog[] findByCompanyId_PrevAndNext(long emailRuleLogIndex, long companyId,
            OrderByComparator<EmailRuleLog> orderByComparator) throws com.alepo.se.notification.exception.NoSuchEmailRuleLogException
    {
        return getPersistence().findByCompanyId_PrevAndNext(emailRuleLogIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the email rule logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of email rule logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching email rule logs
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the email rule log in the entity cache if it is enabled.
     *
     * @param emailRuleLog the email rule log
     */
    public static void cacheResult(EmailRuleLog emailRuleLog)
    {
        getPersistence().cacheResult(emailRuleLog);
    }


    /**
     * Caches the email rule logs in the entity cache if it is enabled.
     *
     * @param emailRuleLogs the email rule logs
     */
    public static void cacheResult(List<EmailRuleLog> emailRuleLogs)
    {
        getPersistence().cacheResult(emailRuleLogs);
    }


    /**
     * Creates a new email rule log with the primary key. Does not add the email rule log
     * to the database.
     *
     * @param emailRuleLogIndex the primary key for the new email rule log
     * @return the new email rule log
     */
    public static EmailRuleLog create(long emailRuleLogIndex)
    {
        return getPersistence().create(emailRuleLogIndex);
    }


    /**
     * Removes the email rule log with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log that was removed
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    public static EmailRuleLog remove(long emailRuleLogIndex) throws com.alepo.se.notification.exception.NoSuchEmailRuleLogException
    {
        return getPersistence().remove(emailRuleLogIndex);
    }


    public static EmailRuleLog updateImpl(EmailRuleLog emailRuleLog)
    {
        return getPersistence().updateImpl(emailRuleLog);
    }


    /**
     * Returns the email rule log with the primary key or throws a
     * <code>NoSuchEmailRuleLogException</code> if it could not be found.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log
     * @throws NoSuchEmailRuleLogException if a email rule log with the primary key could
     *             not be found
     */
    public static EmailRuleLog findByPrimaryKey(long emailRuleLogIndex) throws com.alepo.se.notification.exception.NoSuchEmailRuleLogException
    {
        return getPersistence().findByPrimaryKey(emailRuleLogIndex);
    }


    /**
     * Returns the email rule log with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param emailRuleLogIndex the primary key of the email rule log
     * @return the email rule log, or <code>null</code> if a email rule log with the
     *         primary key could not be found
     */
    public static EmailRuleLog fetchByPrimaryKey(long emailRuleLogIndex)
    {
        return getPersistence().fetchByPrimaryKey(emailRuleLogIndex);
    }


    /**
     * Returns all the email rule logs.
     *
     * @return the email rule logs
     */
    public static List<EmailRuleLog> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @return the range of email rule logs
     */
    public static List<EmailRuleLog> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rule logs
     */
    public static List<EmailRuleLog> findAll(int start, int end, OrderByComparator<EmailRuleLog> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the email rule logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rule logs
     * @param end the upper bound of the range of email rule logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rule logs
     */
    public static List<EmailRuleLog> findAll(int start, int end, OrderByComparator<EmailRuleLog> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the email rule logs from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of email rule logs.
     *
     * @return the number of email rule logs
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static EmailRuleLogPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<EmailRuleLogPersistence, EmailRuleLogPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(EmailRuleLogPersistence.class);
        ServiceTracker<EmailRuleLogPersistence, EmailRuleLogPersistence> serviceTracker = new ServiceTracker<EmailRuleLogPersistence, EmailRuleLogPersistence>(
                bundle.getBundleContext(), EmailRuleLogPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}