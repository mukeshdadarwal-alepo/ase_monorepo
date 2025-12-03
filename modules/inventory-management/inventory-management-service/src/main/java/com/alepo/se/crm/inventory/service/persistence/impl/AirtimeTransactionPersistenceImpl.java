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
package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.crm.inventory.exception.NoSuchAirtimeTransactionException;
import com.alepo.se.crm.inventory.model.AirtimeTransaction;
import com.alepo.se.crm.inventory.model.AirtimeTransactionTable;
import com.alepo.se.crm.inventory.model.impl.AirtimeTransactionImpl;
import com.alepo.se.crm.inventory.model.impl.AirtimeTransactionModelImpl;
import com.alepo.se.crm.inventory.service.persistence.AirtimeTransactionPersistence;
import com.alepo.se.crm.inventory.service.persistence.impl.constants.FOOPersistenceConstants;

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
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the airtime transaction service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AirtimeTransactionPersistence.class, BasePersistence.class})
public class AirtimeTransactionPersistenceImpl extends BasePersistenceImpl<AirtimeTransaction> implements AirtimeTransactionPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AirtimeTransactionUtil</code> to access the airtime transaction persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AirtimeTransactionImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByafiliateIndex;
    private FinderPath _finderPathCountByafiliateIndex;


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; or throws a
     * <code>NoSuchAirtimeTransactionException</code> if it could not be found.
     *
     * @param afiliateIndex the afiliate index
     * @return the matching airtime transaction
     * @throws NoSuchAirtimeTransactionException if a matching airtime transaction could
     *             not be found
     */
    @Override
    public AirtimeTransaction findByafiliateIndex(long afiliateIndex) throws NoSuchAirtimeTransactionException
    {
        AirtimeTransaction airtimeTransaction = fetchByafiliateIndex(afiliateIndex);
        if (airtimeTransaction == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("afiliateIndex=");
            sb.append(afiliateIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchAirtimeTransactionException(sb.toString());
        }
        return airtimeTransaction;
    }


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param afiliateIndex the afiliate index
     * @return the matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    @Override
    public AirtimeTransaction fetchByafiliateIndex(long afiliateIndex)
    {
        return fetchByafiliateIndex(afiliateIndex, true);
    }


    /**
     * Returns the airtime transaction where afiliateIndex = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param afiliateIndex the afiliate index
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime transaction, or <code>null</code> if a matching
     *         airtime transaction could not be found
     */
    @Override
    public AirtimeTransaction fetchByafiliateIndex(long afiliateIndex, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{afiliateIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByafiliateIndex, finderArgs);
        }
        if (result instanceof AirtimeTransaction)
        {
            AirtimeTransaction airtimeTransaction = (AirtimeTransaction) result;
            if (afiliateIndex != airtimeTransaction.getAfiliateIndex())
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_AIRTIMETRANSACTION_WHERE);
            sb.append(_FINDER_COLUMN_AFILIATEINDEX_AFILIATEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(afiliateIndex);
                List<AirtimeTransaction> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByafiliateIndex, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{afiliateIndex};
                            }
                            _log.warn("AirtimeTransactionPersistenceImpl.fetchByafiliateIndex(long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    AirtimeTransaction airtimeTransaction = list.get(0);
                    result = airtimeTransaction;
                    cacheResult(airtimeTransaction);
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
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (AirtimeTransaction) result;
        }
    }


    /**
     * Removes the airtime transaction where afiliateIndex = &#63; from the database.
     *
     * @param afiliateIndex the afiliate index
     * @return the airtime transaction that was removed
     */
    @Override
    public AirtimeTransaction removeByafiliateIndex(long afiliateIndex) throws NoSuchAirtimeTransactionException
    {
        AirtimeTransaction airtimeTransaction = findByafiliateIndex(afiliateIndex);
        return remove(airtimeTransaction);
    }


    /**
     * Returns the number of airtime transactions where afiliateIndex = &#63;.
     *
     * @param afiliateIndex the afiliate index
     * @return the number of matching airtime transactions
     */
    @Override
    public int countByafiliateIndex(long afiliateIndex)
    {
        FinderPath finderPath = _finderPathCountByafiliateIndex;
        Object[] finderArgs = new Object[]{afiliateIndex};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_AIRTIMETRANSACTION_WHERE);
            sb.append(_FINDER_COLUMN_AFILIATEINDEX_AFILIATEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(afiliateIndex);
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

    private static final String _FINDER_COLUMN_AFILIATEINDEX_AFILIATEINDEX_2 = "airtimeTransaction.afiliateIndex = ?";


    public AirtimeTransactionPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customDateField1", "CustomDateField1");
        dbColumnNames.put("customDateField2", "CustomDateField2");
        dbColumnNames.put("customDateField3", "CustomDateField3");
        dbColumnNames.put("customDateField4", "CustomDateField4");
        dbColumnNames.put("customDateField5", "CustomDateField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        setDBColumnNames(dbColumnNames);
        setModelClass(AirtimeTransaction.class);
        setModelImplClass(AirtimeTransactionImpl.class);
        setModelPKClass(long.class);
        setTable(AirtimeTransactionTable.INSTANCE);
    }


    /**
     * Caches the airtime transaction in the entity cache if it is enabled.
     *
     * @param airtimeTransaction the airtime transaction
     */
    @Override
    public void cacheResult(AirtimeTransaction airtimeTransaction)
    {
        entityCache.putResult(AirtimeTransactionImpl.class, airtimeTransaction.getPrimaryKey(), airtimeTransaction);
        finderCache.putResult(_finderPathFetchByafiliateIndex, new Object[]{airtimeTransaction.getAfiliateIndex()}, airtimeTransaction);
    }


    /**
     * Caches the airtime transactions in the entity cache if it is enabled.
     *
     * @param airtimeTransactions the airtime transactions
     */
    @Override
    public void cacheResult(List<AirtimeTransaction> airtimeTransactions)
    {
        for (AirtimeTransaction airtimeTransaction : airtimeTransactions)
        {
            if (entityCache.getResult(AirtimeTransactionImpl.class, airtimeTransaction.getPrimaryKey()) == null)
            {
                cacheResult(airtimeTransaction);
            }
        }
    }


    /**
     * Clears the cache for all airtime transactions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AirtimeTransactionImpl.class);
        finderCache.clearCache(AirtimeTransactionImpl.class);
    }


    /**
     * Clears the cache for the airtime transaction.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AirtimeTransaction airtimeTransaction)
    {
        entityCache.removeResult(AirtimeTransactionImpl.class, airtimeTransaction);
    }


    @Override
    public void clearCache(List<AirtimeTransaction> airtimeTransactions)
    {
        for (AirtimeTransaction airtimeTransaction : airtimeTransactions)
        {
            entityCache.removeResult(AirtimeTransactionImpl.class, airtimeTransaction);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AirtimeTransactionImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AirtimeTransactionImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(AirtimeTransactionModelImpl airtimeTransactionModelImpl)
    {
        Object[] args = new Object[]{airtimeTransactionModelImpl.getAfiliateIndex()};
        finderCache.putResult(_finderPathCountByafiliateIndex, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByafiliateIndex, args, airtimeTransactionModelImpl);
    }


    /**
     * Creates a new airtime transaction with the primary key. Does not add the airtime
     * transaction to the database.
     *
     * @param airtimeTransactionIndex the primary key for the new airtime transaction
     * @return the new airtime transaction
     */
    @Override
    public AirtimeTransaction create(long airtimeTransactionIndex)
    {
        AirtimeTransaction airtimeTransaction = new AirtimeTransactionImpl();
        airtimeTransaction.setNew(true);
        airtimeTransaction.setPrimaryKey(airtimeTransactionIndex);
        return airtimeTransaction;
    }


    /**
     * Removes the airtime transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction that was removed
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    @Override
    public AirtimeTransaction remove(long airtimeTransactionIndex) throws NoSuchAirtimeTransactionException
    {
        return remove((Serializable) airtimeTransactionIndex);
    }


    /**
     * Removes the airtime transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the airtime transaction
     * @return the airtime transaction that was removed
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    @Override
    public AirtimeTransaction remove(Serializable primaryKey) throws NoSuchAirtimeTransactionException
    {
        Session session = null;
        try
        {
            session = openSession();
            AirtimeTransaction airtimeTransaction = (AirtimeTransaction) session.get(AirtimeTransactionImpl.class, primaryKey);
            if (airtimeTransaction == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAirtimeTransactionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(airtimeTransaction);
        }
        catch (NoSuchAirtimeTransactionException noSuchEntityException)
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
    protected AirtimeTransaction removeImpl(AirtimeTransaction airtimeTransaction)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(airtimeTransaction))
            {
                airtimeTransaction = (AirtimeTransaction) session.get(AirtimeTransactionImpl.class, airtimeTransaction.getPrimaryKeyObj());
            }
            if (airtimeTransaction != null)
            {
                session.delete(airtimeTransaction);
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
        if (airtimeTransaction != null)
        {
            clearCache(airtimeTransaction);
        }
        return airtimeTransaction;
    }


    @Override
    public AirtimeTransaction updateImpl(AirtimeTransaction airtimeTransaction)
    {
        boolean isNew = airtimeTransaction.isNew();
        if (!(airtimeTransaction instanceof AirtimeTransactionModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(airtimeTransaction.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(airtimeTransaction);
                throw new IllegalArgumentException("Implement ModelWrapper in airtimeTransaction proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom AirtimeTransaction implementation " + airtimeTransaction.getClass());
        }
        AirtimeTransactionModelImpl airtimeTransactionModelImpl = (AirtimeTransactionModelImpl) airtimeTransaction;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(airtimeTransaction);
            }
            else
            {
                airtimeTransaction = (AirtimeTransaction) session.merge(airtimeTransaction);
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
        entityCache.putResult(AirtimeTransactionImpl.class, airtimeTransactionModelImpl, false, true);
        cacheUniqueFindersCache(airtimeTransactionModelImpl);
        if (isNew)
        {
            airtimeTransaction.setNew(false);
        }
        airtimeTransaction.resetOriginalValues();
        return airtimeTransaction;
    }


    /**
     * Returns the airtime transaction with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the airtime transaction
     * @return the airtime transaction
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    @Override
    public AirtimeTransaction findByPrimaryKey(Serializable primaryKey) throws NoSuchAirtimeTransactionException
    {
        AirtimeTransaction airtimeTransaction = fetchByPrimaryKey(primaryKey);
        if (airtimeTransaction == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAirtimeTransactionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return airtimeTransaction;
    }


    /**
     * Returns the airtime transaction with the primary key or throws a
     * <code>NoSuchAirtimeTransactionException</code> if it could not be found.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction
     * @throws NoSuchAirtimeTransactionException if a airtime transaction with the primary
     *             key could not be found
     */
    @Override
    public AirtimeTransaction findByPrimaryKey(long airtimeTransactionIndex) throws NoSuchAirtimeTransactionException
    {
        return findByPrimaryKey((Serializable) airtimeTransactionIndex);
    }


    /**
     * Returns the airtime transaction with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param airtimeTransactionIndex the primary key of the airtime transaction
     * @return the airtime transaction, or <code>null</code> if a airtime transaction with
     *         the primary key could not be found
     */
    @Override
    public AirtimeTransaction fetchByPrimaryKey(long airtimeTransactionIndex)
    {
        return fetchByPrimaryKey((Serializable) airtimeTransactionIndex);
    }


    /**
     * Returns all the airtime transactions.
     *
     * @return the airtime transactions
     */
    @Override
    public List<AirtimeTransaction> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @return the range of airtime transactions
     */
    @Override
    public List<AirtimeTransaction> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime transactions
     */
    @Override
    public List<AirtimeTransaction> findAll(int start, int end, OrderByComparator<AirtimeTransaction> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the airtime transactions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime transactions
     * @param end the upper bound of the range of airtime transactions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime transactions
     */
    @Override
    public List<AirtimeTransaction> findAll(int start, int end, OrderByComparator<AirtimeTransaction> orderByComparator, boolean useFinderCache)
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
        List<AirtimeTransaction> list = null;
        if (useFinderCache)
        {
            list = (List<AirtimeTransaction>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AIRTIMETRANSACTION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AIRTIMETRANSACTION;
                sql = sql.concat(AirtimeTransactionModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AirtimeTransaction>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the airtime transactions from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AirtimeTransaction airtimeTransaction : findAll())
        {
            remove(airtimeTransaction);
        }
    }


    /**
     * Returns the number of airtime transactions.
     *
     * @return the number of airtime transactions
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
                Query query = session.createQuery(_SQL_COUNT_AIRTIMETRANSACTION);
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
        return "airtimeTransactionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AIRTIMETRANSACTION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AirtimeTransactionModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the airtime transaction persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AirtimeTransactionModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByafiliateIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByafiliateIndex", new String[]{Long.class.getName()},
                new String[]{"afiliateIndex"}, true);
        _finderPathCountByafiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByafiliateIndex",
                new String[]{Long.class.getName()}, new String[]{"afiliateIndex"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(AirtimeTransactionImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = FOOPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_AIRTIMETRANSACTION = "SELECT airtimeTransaction FROM AirtimeTransaction airtimeTransaction";
    private static final String _SQL_SELECT_AIRTIMETRANSACTION_WHERE = "SELECT airtimeTransaction FROM AirtimeTransaction airtimeTransaction WHERE ";
    private static final String _SQL_COUNT_AIRTIMETRANSACTION = "SELECT COUNT(airtimeTransaction) FROM AirtimeTransaction airtimeTransaction";
    private static final String _SQL_COUNT_AIRTIMETRANSACTION_WHERE = "SELECT COUNT(airtimeTransaction) FROM AirtimeTransaction airtimeTransaction WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "airtimeTransaction.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AirtimeTransaction exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AirtimeTransaction exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AirtimeTransactionPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"customField1", "customField2", "customField3", "customField4",
            "customField5", "customDateField1", "customDateField2", "customDateField3", "customDateField4", "customDateField5", "customNumField1",
            "customNumField2", "customNumField3", "customNumField4", "customNumField5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AirtimeTransactionModelArgumentsResolver implements ArgumentsResolver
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
            AirtimeTransactionModelImpl airtimeTransactionModelImpl = (AirtimeTransactionModelImpl) baseModel;
            long columnBitmask = airtimeTransactionModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(airtimeTransactionModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= airtimeTransactionModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(airtimeTransactionModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AirtimeTransactionImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AirtimeTransactionTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AirtimeTransactionModelImpl airtimeTransactionModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = airtimeTransactionModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = airtimeTransactionModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}