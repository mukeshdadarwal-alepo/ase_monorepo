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

import com.alepo.se.crm.subscriber.exception.NoSuchFinancialTransactionsException;
import com.alepo.se.crm.subscriber.model.FinancialTransactions;
import com.alepo.se.crm.subscriber.model.FinancialTransactionsTable;
import com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsImpl;
import com.alepo.se.crm.subscriber.model.impl.FinancialTransactionsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.FinancialTransactionsPersistence;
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
 * The persistence implementation for the financial transactions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {FinancialTransactionsPersistence.class, BasePersistence.class})
public class FinancialTransactionsPersistenceImpl extends BasePersistenceImpl<FinancialTransactions> implements FinancialTransactionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>FinancialTransactionsUtil</code> to access the financial transactions
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = FinancialTransactionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the financial transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching financial transactionses
     */
    @Override
    public List<FinancialTransactions> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the financial transactionses where companyId = &#63;.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of matching financial transactionses
     */
    @Override
    public List<FinancialTransactions> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the financial transactionses where companyId =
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching financial transactionses
     */
    @Override
    public List<FinancialTransactions> findByCompanyId(long companyId, int start, int end, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the financial transactionses where companyId =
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching financial transactionses
     */
    @Override
    public List<FinancialTransactions> findByCompanyId(long companyId, int start, int end, OrderByComparator<FinancialTransactions> orderByComparator,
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
        List<FinancialTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<FinancialTransactions>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FinancialTransactions financialTransactions : list)
                {
                    if (companyId != financialTransactions.getCompanyId())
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
            sb.append(_SQL_SELECT_FINANCIALTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FinancialTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<FinancialTransactions>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first financial transactions in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching financial transactions
     * @throws NoSuchFinancialTransactionsException if a matching financial transactions
     *             could not be found
     */
    @Override
    public FinancialTransactions findByCompanyId_First(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
            throws NoSuchFinancialTransactionsException
    {
        FinancialTransactions financialTransactions = fetchByCompanyId_First(companyId, orderByComparator);
        if (financialTransactions != null)
        {
            return financialTransactions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFinancialTransactionsException(sb.toString());
    }


    /**
     * Returns the first financial transactions in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching financial transactions, or <code>null</code> if a
     *         matching financial transactions could not be found
     */
    @Override
    public FinancialTransactions fetchByCompanyId_First(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        List<FinancialTransactions> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last financial transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching financial transactions
     * @throws NoSuchFinancialTransactionsException if a matching financial transactions
     *             could not be found
     */
    @Override
    public FinancialTransactions findByCompanyId_Last(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
            throws NoSuchFinancialTransactionsException
    {
        FinancialTransactions financialTransactions = fetchByCompanyId_Last(companyId, orderByComparator);
        if (financialTransactions != null)
        {
            return financialTransactions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFinancialTransactionsException(sb.toString());
    }


    /**
     * Returns the last financial transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching financial transactions, or <code>null</code> if a
     *         matching financial transactions could not be found
     */
    @Override
    public FinancialTransactions fetchByCompanyId_Last(long companyId, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<FinancialTransactions> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the financial transactionses before and after the current financial
     * transactions in the ordered set where companyId = &#63;.
     *
     * @param financialTransactionIndex the primary key of the current financial
     *            transactions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions[] findByCompanyId_PrevAndNext(long financialTransactionIndex, long companyId,
            OrderByComparator<FinancialTransactions> orderByComparator) throws NoSuchFinancialTransactionsException
    {
        FinancialTransactions financialTransactions = findByPrimaryKey(financialTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            FinancialTransactions[] array = new FinancialTransactionsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, financialTransactions, companyId, orderByComparator, true);
            array[1] = financialTransactions;
            array[2] = getByCompanyId_PrevAndNext(session, financialTransactions, companyId, orderByComparator, false);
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


    protected FinancialTransactions getByCompanyId_PrevAndNext(Session session, FinancialTransactions financialTransactions, long companyId,
            OrderByComparator<FinancialTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FINANCIALTRANSACTIONS_WHERE);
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
            sb.append(FinancialTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(financialTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FinancialTransactions> list = query.list();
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
     * Removes all the financial transactionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (FinancialTransactions financialTransactions : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(financialTransactions);
        }
    }


    /**
     * Returns the number of financial transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching financial transactionses
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_FINANCIALTRANSACTIONS_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "financialTransactions.companyId = ?";


    public FinancialTransactionsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriberIndex", "userIndex");
        dbColumnNames.put("totalInPreferredCurrency", "totalinpreferredcurrency");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("lastUpdateDate", "LastUpdateDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(FinancialTransactions.class);
        setModelImplClass(FinancialTransactionsImpl.class);
        setModelPKClass(long.class);
        setTable(FinancialTransactionsTable.INSTANCE);
    }


    /**
     * Caches the financial transactions in the entity cache if it is enabled.
     *
     * @param financialTransactions the financial transactions
     */
    @Override
    public void cacheResult(FinancialTransactions financialTransactions)
    {
        entityCache.putResult(FinancialTransactionsImpl.class, financialTransactions.getPrimaryKey(), financialTransactions);
    }


    /**
     * Caches the financial transactionses in the entity cache if it is enabled.
     *
     * @param financialTransactionses the financial transactionses
     */
    @Override
    public void cacheResult(List<FinancialTransactions> financialTransactionses)
    {
        for (FinancialTransactions financialTransactions : financialTransactionses)
        {
            if (entityCache.getResult(FinancialTransactionsImpl.class, financialTransactions.getPrimaryKey()) == null)
            {
                cacheResult(financialTransactions);
            }
        }
    }


    /**
     * Clears the cache for all financial transactionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(FinancialTransactionsImpl.class);
        finderCache.clearCache(FinancialTransactionsImpl.class);
    }


    /**
     * Clears the cache for the financial transactions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(FinancialTransactions financialTransactions)
    {
        entityCache.removeResult(FinancialTransactionsImpl.class, financialTransactions);
    }


    @Override
    public void clearCache(List<FinancialTransactions> financialTransactionses)
    {
        for (FinancialTransactions financialTransactions : financialTransactionses)
        {
            entityCache.removeResult(FinancialTransactionsImpl.class, financialTransactions);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(FinancialTransactionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(FinancialTransactionsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new financial transactions with the primary key. Does not add the
     * financial transactions to the database.
     *
     * @param financialTransactionIndex the primary key for the new financial transactions
     * @return the new financial transactions
     */
    @Override
    public FinancialTransactions create(long financialTransactionIndex)
    {
        FinancialTransactions financialTransactions = new FinancialTransactionsImpl();
        financialTransactions.setNew(true);
        financialTransactions.setPrimaryKey(financialTransactionIndex);
        financialTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return financialTransactions;
    }


    /**
     * Removes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions remove(long financialTransactionIndex) throws NoSuchFinancialTransactionsException
    {
        return remove((Serializable) financialTransactionIndex);
    }


    /**
     * Removes the financial transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the financial transactions
     * @return the financial transactions that was removed
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions remove(Serializable primaryKey) throws NoSuchFinancialTransactionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            FinancialTransactions financialTransactions = (FinancialTransactions) session.get(FinancialTransactionsImpl.class, primaryKey);
            if (financialTransactions == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchFinancialTransactionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(financialTransactions);
        }
        catch (NoSuchFinancialTransactionsException noSuchEntityException)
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
    protected FinancialTransactions removeImpl(FinancialTransactions financialTransactions)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(financialTransactions))
            {
                financialTransactions = (FinancialTransactions) session.get(FinancialTransactionsImpl.class,
                        financialTransactions.getPrimaryKeyObj());
            }
            if (financialTransactions != null)
            {
                session.delete(financialTransactions);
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
        if (financialTransactions != null)
        {
            clearCache(financialTransactions);
        }
        return financialTransactions;
    }


    @Override
    public FinancialTransactions updateImpl(FinancialTransactions financialTransactions)
    {
        boolean isNew = financialTransactions.isNew();
        if (!(financialTransactions instanceof FinancialTransactionsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(financialTransactions.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(financialTransactions);
                throw new IllegalArgumentException("Implement ModelWrapper in financialTransactions proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom FinancialTransactions implementation " + financialTransactions.getClass());
        }
        FinancialTransactionsModelImpl financialTransactionsModelImpl = (FinancialTransactionsModelImpl) financialTransactions;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(financialTransactions);
            }
            else
            {
                financialTransactions = (FinancialTransactions) session.merge(financialTransactions);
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
        entityCache.putResult(FinancialTransactionsImpl.class, financialTransactionsModelImpl, false, true);
        if (isNew)
        {
            financialTransactions.setNew(false);
        }
        financialTransactions.resetOriginalValues();
        return financialTransactions;
    }


    /**
     * Returns the financial transactions with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the financial transactions
     * @return the financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions findByPrimaryKey(Serializable primaryKey) throws NoSuchFinancialTransactionsException
    {
        FinancialTransactions financialTransactions = fetchByPrimaryKey(primaryKey);
        if (financialTransactions == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchFinancialTransactionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return financialTransactions;
    }


    /**
     * Returns the financial transactions with the primary key or throws a
     * <code>NoSuchFinancialTransactionsException</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions
     * @throws NoSuchFinancialTransactionsException if a financial transactions with the
     *             primary key could not be found
     */
    @Override
    public FinancialTransactions findByPrimaryKey(long financialTransactionIndex) throws NoSuchFinancialTransactionsException
    {
        return findByPrimaryKey((Serializable) financialTransactionIndex);
    }


    /**
     * Returns the financial transactions with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param financialTransactionIndex the primary key of the financial transactions
     * @return the financial transactions, or <code>null</code> if a financial
     *         transactions with the primary key could not be found
     */
    @Override
    public FinancialTransactions fetchByPrimaryKey(long financialTransactionIndex)
    {
        return fetchByPrimaryKey((Serializable) financialTransactionIndex);
    }


    /**
     * Returns all the financial transactionses.
     *
     * @return the financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @return the range of financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll(int start, int end, OrderByComparator<FinancialTransactions> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the financial transactionses.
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
     * <code>FinancialTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of financial transactionses
     * @param end the upper bound of the range of financial transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of financial transactionses
     */
    @Override
    public List<FinancialTransactions> findAll(int start, int end, OrderByComparator<FinancialTransactions> orderByComparator, boolean useFinderCache)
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
        List<FinancialTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<FinancialTransactions>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_FINANCIALTRANSACTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_FINANCIALTRANSACTIONS;
                sql = sql.concat(FinancialTransactionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<FinancialTransactions>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the financial transactionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (FinancialTransactions financialTransactions : findAll())
        {
            remove(financialTransactions);
        }
    }


    /**
     * Returns the number of financial transactionses.
     *
     * @return the number of financial transactionses
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_FINANCIALTRANSACTIONS);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "financialTransactionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_FINANCIALTRANSACTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return FinancialTransactionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the financial transactions persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new FinancialTransactionsModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(FinancialTransactionsImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_FINANCIALTRANSACTIONS = "SELECT financialTransactions FROM FinancialTransactions financialTransactions";
    private static final String _SQL_SELECT_FINANCIALTRANSACTIONS_WHERE = "SELECT financialTransactions FROM FinancialTransactions financialTransactions WHERE ";
    private static final String _SQL_COUNT_FINANCIALTRANSACTIONS = "SELECT COUNT(financialTransactions) FROM FinancialTransactions financialTransactions";
    private static final String _SQL_COUNT_FINANCIALTRANSACTIONS_WHERE = "SELECT COUNT(financialTransactions) FROM FinancialTransactions financialTransactions WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "financialTransactions.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No FinancialTransactions exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No FinancialTransactions exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(FinancialTransactionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"subscriberIndex", "totalInPreferredCurrency", "status", "lastUpdateDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class FinancialTransactionsModelArgumentsResolver implements ArgumentsResolver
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
            FinancialTransactionsModelImpl financialTransactionsModelImpl = (FinancialTransactionsModelImpl) baseModel;
            long columnBitmask = financialTransactionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(financialTransactionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= financialTransactionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(financialTransactionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return FinancialTransactionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return FinancialTransactionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(FinancialTransactionsModelImpl financialTransactionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = financialTransactionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = financialTransactionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}