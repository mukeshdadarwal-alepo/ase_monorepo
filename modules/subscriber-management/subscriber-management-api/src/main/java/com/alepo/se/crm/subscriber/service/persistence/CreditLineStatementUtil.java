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
package com.alepo.se.crm.subscriber.service.persistence;

import com.alepo.se.crm.subscriber.model.CreditLineStatement;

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
 * The persistence utility for the credit line statement service. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.persistence.impl.CreditLineStatementPersistenceImpl</code>
 * and provides direct access to the database for CRUD operations. This utility should
 * only be used by the service layer, as it must operate within a transaction. Never
 * access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see CreditLineStatementPersistence
 * @generated
 */
public class CreditLineStatementUtil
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
    public static void clearCache(CreditLineStatement creditLineStatement)
    {
        getPersistence().clearCache(creditLineStatement);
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
    public static Map<Serializable, CreditLineStatement> fetchByPrimaryKeys(Set<Serializable> primaryKeys)
    {
        return getPersistence().fetchByPrimaryKeys(primaryKeys);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
     */
    public static List<CreditLineStatement> findWithDynamicQuery(DynamicQuery dynamicQuery)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int)
     */
    public static List<CreditLineStatement> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery,
     *      int, int, OrderByComparator)
     */
    public static List<CreditLineStatement> findWithDynamicQuery(DynamicQuery dynamicQuery, int start, int end,
            OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return getPersistence().findWithDynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
     */
    public static CreditLineStatement update(CreditLineStatement creditLineStatement)
    {
        return getPersistence().update(creditLineStatement);
    }


    /**
     * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel,
     *      ServiceContext)
     */
    public static CreditLineStatement update(CreditLineStatement creditLineStatement, ServiceContext serviceContext)
    {
        return getPersistence().update(creditLineStatement, serviceContext);
    }


    /**
     * Returns all the credit line statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit line statements
     */
    public static List<CreditLineStatement> findByCompanyId(long companyId)
    {
        return getPersistence().findByCompanyId(companyId);
    }


    /**
     * Returns a range of all the credit line statements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @return the range of matching credit line statements
     */
    public static List<CreditLineStatement> findByCompanyId(long companyId, int start, int end)
    {
        return getPersistence().findByCompanyId(companyId, start, end);
    }


    /**
     * Returns an ordered range of all the credit line statements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit line statements
     */
    public static List<CreditLineStatement> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit line statements where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit line statements
     */
    public static List<CreditLineStatement> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CreditLineStatement> orderByComparator, boolean useFinderCache)
    {
        return getPersistence().findByCompanyId(companyId, start, end, orderByComparator, useFinderCache);
    }


    /**
     * Returns the first credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit line statement
     * @throws NoSuchCreditLineStatementException if a matching credit line statement
     *             could not be found
     */
    public static CreditLineStatement findByCompanyId_First(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException
    {
        return getPersistence().findByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the first credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit line statement, or <code>null</code> if a
     *         matching credit line statement could not be found
     */
    public static CreditLineStatement fetchByCompanyId_First(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_First(companyId, orderByComparator);
    }


    /**
     * Returns the last credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit line statement
     * @throws NoSuchCreditLineStatementException if a matching credit line statement
     *             could not be found
     */
    public static CreditLineStatement findByCompanyId_Last(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException
    {
        return getPersistence().findByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the last credit line statement in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit line statement, or <code>null</code> if a matching
     *         credit line statement could not be found
     */
    public static CreditLineStatement fetchByCompanyId_Last(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return getPersistence().fetchByCompanyId_Last(companyId, orderByComparator);
    }


    /**
     * Returns the credit line statements before and after the current credit line
     * statement in the ordered set where companyId = &#63;.
     *
     * @param statementIndex the primary key of the current credit line statement
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit line statement
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    public static CreditLineStatement[] findByCompanyId_PrevAndNext(long statementIndex, long companyId,
            OrderByComparator<CreditLineStatement> orderByComparator) throws com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException
    {
        return getPersistence().findByCompanyId_PrevAndNext(statementIndex, companyId, orderByComparator);
    }


    /**
     * Removes all the credit line statements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    public static void removeByCompanyId(long companyId)
    {
        getPersistence().removeByCompanyId(companyId);
    }


    /**
     * Returns the number of credit line statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit line statements
     */
    public static int countByCompanyId(long companyId)
    {
        return getPersistence().countByCompanyId(companyId);
    }


    /**
     * Caches the credit line statement in the entity cache if it is enabled.
     *
     * @param creditLineStatement the credit line statement
     */
    public static void cacheResult(CreditLineStatement creditLineStatement)
    {
        getPersistence().cacheResult(creditLineStatement);
    }


    /**
     * Caches the credit line statements in the entity cache if it is enabled.
     *
     * @param creditLineStatements the credit line statements
     */
    public static void cacheResult(List<CreditLineStatement> creditLineStatements)
    {
        getPersistence().cacheResult(creditLineStatements);
    }


    /**
     * Creates a new credit line statement with the primary key. Does not add the credit
     * line statement to the database.
     *
     * @param statementIndex the primary key for the new credit line statement
     * @return the new credit line statement
     */
    public static CreditLineStatement create(long statementIndex)
    {
        return getPersistence().create(statementIndex);
    }


    /**
     * Removes the credit line statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement that was removed
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    public static CreditLineStatement remove(long statementIndex) throws com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException
    {
        return getPersistence().remove(statementIndex);
    }


    public static CreditLineStatement updateImpl(CreditLineStatement creditLineStatement)
    {
        return getPersistence().updateImpl(creditLineStatement);
    }


    /**
     * Returns the credit line statement with the primary key or throws a
     * <code>NoSuchCreditLineStatementException</code> if it could not be found.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    public static CreditLineStatement findByPrimaryKey(long statementIndex)
            throws com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException
    {
        return getPersistence().findByPrimaryKey(statementIndex);
    }


    /**
     * Returns the credit line statement with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement, or <code>null</code> if a credit line statement
     *         with the primary key could not be found
     */
    public static CreditLineStatement fetchByPrimaryKey(long statementIndex)
    {
        return getPersistence().fetchByPrimaryKey(statementIndex);
    }


    /**
     * Returns all the credit line statements.
     *
     * @return the credit line statements
     */
    public static List<CreditLineStatement> findAll()
    {
        return getPersistence().findAll();
    }


    /**
     * Returns a range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @return the range of credit line statements
     */
    public static List<CreditLineStatement> findAll(int start, int end)
    {
        return getPersistence().findAll(start, end);
    }


    /**
     * Returns an ordered range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit line statements
     */
    public static List<CreditLineStatement> findAll(int start, int end, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return getPersistence().findAll(start, end, orderByComparator);
    }


    /**
     * Returns an ordered range of all the credit line statements.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditLineStatementModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit line statements
     * @param end the upper bound of the range of credit line statements (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit line statements
     */
    public static List<CreditLineStatement> findAll(int start, int end, OrderByComparator<CreditLineStatement> orderByComparator,
            boolean useFinderCache)
    {
        return getPersistence().findAll(start, end, orderByComparator, useFinderCache);
    }


    /**
     * Removes all the credit line statements from the database.
     */
    public static void removeAll()
    {
        getPersistence().removeAll();
    }


    /**
     * Returns the number of credit line statements.
     *
     * @return the number of credit line statements
     */
    public static int countAll()
    {
        return getPersistence().countAll();
    }


    public static CreditLineStatementPersistence getPersistence()
    {
        return _serviceTracker.getService();
    }

    private static ServiceTracker<CreditLineStatementPersistence, CreditLineStatementPersistence> _serviceTracker;
    static
    {
        Bundle bundle = FrameworkUtil.getBundle(CreditLineStatementPersistence.class);
        ServiceTracker<CreditLineStatementPersistence, CreditLineStatementPersistence> serviceTracker = new ServiceTracker<CreditLineStatementPersistence, CreditLineStatementPersistence>(
                bundle.getBundleContext(), CreditLineStatementPersistence.class, null);
        serviceTracker.open();
        _serviceTracker = serviceTracker;
    }
}