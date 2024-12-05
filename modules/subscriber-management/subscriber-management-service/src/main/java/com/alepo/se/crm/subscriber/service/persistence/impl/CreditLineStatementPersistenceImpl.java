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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchCreditLineStatementException;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.model.CreditLineStatementTable;
import com.alepo.se.crm.subscriber.model.impl.CreditLineStatementImpl;
import com.alepo.se.crm.subscriber.model.impl.CreditLineStatementModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.CreditLineStatementPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.sql.DataSource;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * The persistence implementation for the credit line statement service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CreditLineStatementPersistence.class, BasePersistence.class})
public class CreditLineStatementPersistenceImpl extends BasePersistenceImpl<CreditLineStatement> implements CreditLineStatementPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CreditLineStatementUtil</code> to access the credit line statement
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CreditLineStatementImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the credit line statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit line statements
     */
    @Override
    public List<CreditLineStatement> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
    @Override
    public List<CreditLineStatement> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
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
    @Override
    public List<CreditLineStatement> findByCompanyId(long companyId, int start, int end, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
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
    @Override
    public List<CreditLineStatement> findByCompanyId(long companyId, int start, int end, OrderByComparator<CreditLineStatement> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCompanyId;
                finderArgs = new Object[]{companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCompanyId;
            finderArgs = new Object[]{companyId, start, end, orderByComparator};
        }
        List<CreditLineStatement> list = null;
        if (useFinderCache)
        {
            list = (List<CreditLineStatement>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CreditLineStatement creditLineStatement : list)
                {
                    if (companyId != creditLineStatement.getCompanyId())
                    {
                        list = null;
                        break;
                    }
                }
            }
        }
        if (list == null)
        {
            StringBundler sb = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(3 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(3);
            }
            sb.append(_SQL_SELECT_CREDITLINESTATEMENT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CreditLineStatementModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CreditLineStatement>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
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
    @Override
    public CreditLineStatement findByCompanyId_First(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
            throws NoSuchCreditLineStatementException
    {
        CreditLineStatement creditLineStatement = fetchByCompanyId_First(companyId, orderByComparator);
        if (creditLineStatement != null)
        {
            return creditLineStatement;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCreditLineStatementException(sb.toString());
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
    @Override
    public CreditLineStatement fetchByCompanyId_First(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        List<CreditLineStatement> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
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
    @Override
    public CreditLineStatement findByCompanyId_Last(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
            throws NoSuchCreditLineStatementException
    {
        CreditLineStatement creditLineStatement = fetchByCompanyId_Last(companyId, orderByComparator);
        if (creditLineStatement != null)
        {
            return creditLineStatement;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCreditLineStatementException(sb.toString());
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
    @Override
    public CreditLineStatement fetchByCompanyId_Last(long companyId, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CreditLineStatement> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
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
    @Override
    public CreditLineStatement[] findByCompanyId_PrevAndNext(long statementIndex, long companyId,
            OrderByComparator<CreditLineStatement> orderByComparator) throws NoSuchCreditLineStatementException
    {
        CreditLineStatement creditLineStatement = findByPrimaryKey(statementIndex);
        Session session = null;
        try
        {
            session = openSession();
            CreditLineStatement[] array = new CreditLineStatementImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, creditLineStatement, companyId, orderByComparator, true);
            array[1] = creditLineStatement;
            array[2] = getByCompanyId_PrevAndNext(session, creditLineStatement, companyId, orderByComparator, false);
            return array;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    protected CreditLineStatement getByCompanyId_PrevAndNext(Session session, CreditLineStatement creditLineStatement, long companyId,
            OrderByComparator<CreditLineStatement> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    4 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(3);
        }
        sb.append(_SQL_SELECT_CREDITLINESTATEMENT_WHERE);
        sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
        if (orderByComparator != null)
        {
            String[] orderByConditionFields = orderByComparator.getOrderByConditionFields();
            if (orderByConditionFields.length > 0)
            {
                sb.append(WHERE_AND);
            }
            for (int i = 0; i < orderByConditionFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByConditionFields[i]);
                if ((i + 1) < orderByConditionFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(WHERE_GREATER_THAN);
                    }
                    else
                    {
                        sb.append(WHERE_LESSER_THAN);
                    }
                }
            }
            sb.append(ORDER_BY_CLAUSE);
            String[] orderByFields = orderByComparator.getOrderByFields();
            for (int i = 0; i < orderByFields.length; i++)
            {
                sb.append(_ORDER_BY_ENTITY_ALIAS);
                sb.append(orderByFields[i]);
                if ((i + 1) < orderByFields.length)
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC_HAS_NEXT);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC_HAS_NEXT);
                    }
                }
                else
                {
                    if (orderByComparator.isAscending() ^ previous)
                    {
                        sb.append(ORDER_BY_ASC);
                    }
                    else
                    {
                        sb.append(ORDER_BY_DESC);
                    }
                }
            }
        }
        else
        {
            sb.append(CreditLineStatementModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(creditLineStatement))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CreditLineStatement> list = query.list();
        if (list.size() == 2)
        {
            return list.get(1);
        }
        else
        {
            return null;
        }
    }


    /**
     * Removes all the credit line statements where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CreditLineStatement creditLineStatement : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(creditLineStatement);
        }
    }


    /**
     * Returns the number of credit line statements where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit line statements
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_CREDITLINESTATEMENT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(finderPath, finderArgs, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "creditLineStatement.companyId = ?";


    public CreditLineStatementPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("statementIndex", "StatementIndex");
        dbColumnNames.put("bankInstanceIndex", "BankInstanceIndex");
        dbColumnNames.put("subscriberIndex", "SubscriberIndex");
        dbColumnNames.put("transactionDate", "TransactionDate");
        dbColumnNames.put("expiryDate", "ExpiryDate");
        dbColumnNames.put("transactionID", "TransactionId");
        dbColumnNames.put("charge", "Charge");
        dbColumnNames.put("reset", "Reset");
        dbColumnNames.put("resetBy", "ResetBy");
        dbColumnNames.put("chargeToRecover", "ChargeToRecover");
        setDBColumnNames(dbColumnNames);
        setModelClass(CreditLineStatement.class);
        setModelImplClass(CreditLineStatementImpl.class);
        setModelPKClass(long.class);
        setTable(CreditLineStatementTable.INSTANCE);
    }


    /**
     * Caches the credit line statement in the entity cache if it is enabled.
     *
     * @param creditLineStatement the credit line statement
     */
    @Override
    public void cacheResult(CreditLineStatement creditLineStatement)
    {
        dummyEntityCache.putResult(CreditLineStatementImpl.class, creditLineStatement.getPrimaryKey(), creditLineStatement);
    }


    /**
     * Caches the credit line statements in the entity cache if it is enabled.
     *
     * @param creditLineStatements the credit line statements
     */
    @Override
    public void cacheResult(List<CreditLineStatement> creditLineStatements)
    {
        for (CreditLineStatement creditLineStatement : creditLineStatements)
        {
            if (dummyEntityCache.getResult(CreditLineStatementImpl.class, creditLineStatement.getPrimaryKey()) == null)
            {
                cacheResult(creditLineStatement);
            }
        }
    }


    /**
     * Clears the cache for all credit line statements.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(CreditLineStatementImpl.class);
        dummyFinderCache.clearCache(CreditLineStatementImpl.class);
    }


    /**
     * Clears the cache for the credit line statement.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CreditLineStatement creditLineStatement)
    {
        dummyEntityCache.removeResult(CreditLineStatementImpl.class, creditLineStatement);
    }


    @Override
    public void clearCache(List<CreditLineStatement> creditLineStatements)
    {
        for (CreditLineStatement creditLineStatement : creditLineStatements)
        {
            dummyEntityCache.removeResult(CreditLineStatementImpl.class, creditLineStatement);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(CreditLineStatementImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(CreditLineStatementImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new credit line statement with the primary key. Does not add the credit
     * line statement to the database.
     *
     * @param statementIndex the primary key for the new credit line statement
     * @return the new credit line statement
     */
    @Override
    public CreditLineStatement create(long statementIndex)
    {
        CreditLineStatement creditLineStatement = new CreditLineStatementImpl();
        creditLineStatement.setNew(true);
        creditLineStatement.setPrimaryKey(statementIndex);
        creditLineStatement.setCompanyId(CompanyThreadLocal.getCompanyId());
        return creditLineStatement;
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
    @Override
    public CreditLineStatement remove(long statementIndex) throws NoSuchCreditLineStatementException
    {
        return remove((Serializable) statementIndex);
    }


    /**
     * Removes the credit line statement with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the credit line statement
     * @return the credit line statement that was removed
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    @Override
    public CreditLineStatement remove(Serializable primaryKey) throws NoSuchCreditLineStatementException
    {
        Session session = null;
        try
        {
            session = openSession();
            CreditLineStatement creditLineStatement = (CreditLineStatement) session.get(CreditLineStatementImpl.class, primaryKey);
            if (creditLineStatement == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCreditLineStatementException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(creditLineStatement);
        }
        catch (NoSuchCreditLineStatementException noSuchEntityException)
        {
            throw noSuchEntityException;
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
    }


    @Override
    protected CreditLineStatement removeImpl(CreditLineStatement creditLineStatement)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(creditLineStatement))
            {
                creditLineStatement = (CreditLineStatement) session.get(CreditLineStatementImpl.class, creditLineStatement.getPrimaryKeyObj());
            }
            if (creditLineStatement != null)
            {
                session.delete(creditLineStatement);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        if (creditLineStatement != null)
        {
            clearCache(creditLineStatement);
        }
        return creditLineStatement;
    }


    @Override
    public CreditLineStatement updateImpl(CreditLineStatement creditLineStatement)
    {
        boolean isNew = creditLineStatement.isNew();
        if (!(creditLineStatement instanceof CreditLineStatementModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(creditLineStatement.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(creditLineStatement);
                throw new IllegalArgumentException("Implement ModelWrapper in creditLineStatement proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom CreditLineStatement implementation " + creditLineStatement.getClass());
        }
        CreditLineStatementModelImpl creditLineStatementModelImpl = (CreditLineStatementModelImpl) creditLineStatement;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(creditLineStatement);
            }
            else
            {
                creditLineStatement = (CreditLineStatement) session.merge(creditLineStatement);
            }
        }
        catch (Exception exception)
        {
            throw processException(exception);
        }
        finally
        {
            closeSession(session);
        }
        dummyEntityCache.putResult(CreditLineStatementImpl.class, creditLineStatementModelImpl, false, true);
        if (isNew)
        {
            creditLineStatement.setNew(false);
        }
        creditLineStatement.resetOriginalValues();
        return creditLineStatement;
    }


    /**
     * Returns the credit line statement with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the credit line statement
     * @return the credit line statement
     * @throws NoSuchCreditLineStatementException if a credit line statement with the
     *             primary key could not be found
     */
    @Override
    public CreditLineStatement findByPrimaryKey(Serializable primaryKey) throws NoSuchCreditLineStatementException
    {
        CreditLineStatement creditLineStatement = fetchByPrimaryKey(primaryKey);
        if (creditLineStatement == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCreditLineStatementException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return creditLineStatement;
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
    @Override
    public CreditLineStatement findByPrimaryKey(long statementIndex) throws NoSuchCreditLineStatementException
    {
        return findByPrimaryKey((Serializable) statementIndex);
    }


    /**
     * Returns the credit line statement with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param statementIndex the primary key of the credit line statement
     * @return the credit line statement, or <code>null</code> if a credit line statement
     *         with the primary key could not be found
     */
    @Override
    public CreditLineStatement fetchByPrimaryKey(long statementIndex)
    {
        return fetchByPrimaryKey((Serializable) statementIndex);
    }


    /**
     * Returns all the credit line statements.
     *
     * @return the credit line statements
     */
    @Override
    public List<CreditLineStatement> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
    @Override
    public List<CreditLineStatement> findAll(int start, int end)
    {
        return findAll(start, end, null);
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
    @Override
    public List<CreditLineStatement> findAll(int start, int end, OrderByComparator<CreditLineStatement> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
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
    @Override
    public List<CreditLineStatement> findAll(int start, int end, OrderByComparator<CreditLineStatement> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindAll;
                finderArgs = FINDER_ARGS_EMPTY;
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindAll;
            finderArgs = new Object[]{start, end, orderByComparator};
        }
        List<CreditLineStatement> list = null;
        if (useFinderCache)
        {
            list = (List<CreditLineStatement>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CREDITLINESTATEMENT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CREDITLINESTATEMENT;
                sql = sql.concat(CreditLineStatementModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CreditLineStatement>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    dummyFinderCache.putResult(finderPath, finderArgs, list);
                }
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return list;
    }


    /**
     * Removes all the credit line statements from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CreditLineStatement creditLineStatement : findAll())
        {
            remove(creditLineStatement);
        }
    }


    /**
     * Returns the number of credit line statements.
     *
     * @return the number of credit line statements
     */
    @Override
    public int countAll()
    {
        Long count = (Long) dummyFinderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_CREDITLINESTATEMENT);
                count = (Long) query.uniqueResult();
                dummyFinderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
            }
            catch (Exception exception)
            {
                throw processException(exception);
            }
            finally
            {
                closeSession(session);
            }
        }
        return count.intValue();
    }


    @Override
    public Set<String> getBadColumnNames()
    {
        return _badColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "StatementIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CREDITLINESTATEMENT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CreditLineStatementModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the credit line statement persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CreditLineStatementModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"companyId"}, true);
        _finderPathWithoutPaginationFindByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, true);
        _finderPathCountByCompanyId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCompanyId",
                new String[]{Long.class.getName()}, new String[]{"companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(CreditLineStatementImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CREDITLINESTATEMENT = "SELECT creditLineStatement FROM CreditLineStatement creditLineStatement";
    private static final String _SQL_SELECT_CREDITLINESTATEMENT_WHERE = "SELECT creditLineStatement FROM CreditLineStatement creditLineStatement WHERE ";
    private static final String _SQL_COUNT_CREDITLINESTATEMENT = "SELECT COUNT(creditLineStatement) FROM CreditLineStatement creditLineStatement";
    private static final String _SQL_COUNT_CREDITLINESTATEMENT_WHERE = "SELECT COUNT(creditLineStatement) FROM CreditLineStatement creditLineStatement WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "creditLineStatement.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CreditLineStatement exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CreditLineStatement exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CreditLineStatementPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"statementIndex", "bankInstanceIndex", "subscriberIndex",
            "transactionDate", "expiryDate", "transactionID", "charge", "reset", "resetBy", "chargeToRecover"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CreditLineStatementModelArgumentsResolver implements ArgumentsResolver
    {

        @Override
        public Object[] getArguments(FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn, boolean original)
        {
            String[] columnNames = finderPath.getColumnNames();
            if ((columnNames == null) || (columnNames.length == 0))
            {
                if (baseModel.isNew())
                {
                    return FINDER_ARGS_EMPTY;
                }
                return null;
            }
            CreditLineStatementModelImpl creditLineStatementModelImpl = (CreditLineStatementModelImpl) baseModel;
            long columnBitmask = creditLineStatementModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(creditLineStatementModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= creditLineStatementModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(creditLineStatementModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CreditLineStatementImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CreditLineStatementTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CreditLineStatementModelImpl creditLineStatementModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = creditLineStatementModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = creditLineStatementModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}