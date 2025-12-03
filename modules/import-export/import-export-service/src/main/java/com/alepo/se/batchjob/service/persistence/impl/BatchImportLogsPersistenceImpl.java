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
package com.alepo.se.batchjob.service.persistence.impl;

import com.alepo.se.batchjob.exception.NoSuchBatchImportLogsException;
import com.alepo.se.batchjob.model.BatchImportLogs;
import com.alepo.se.batchjob.model.BatchImportLogsTable;
import com.alepo.se.batchjob.model.impl.BatchImportLogsImpl;
import com.alepo.se.batchjob.model.impl.BatchImportLogsModelImpl;
import com.alepo.se.batchjob.service.persistence.BatchImportLogsPersistence;
import com.alepo.se.batchjob.service.persistence.impl.constants.importexportPersistenceConstants;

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
 * The persistence implementation for the batch import logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @generated
 */
@Component(service = {BatchImportLogsPersistence.class, BasePersistence.class})
public class BatchImportLogsPersistenceImpl extends BasePersistenceImpl<BatchImportLogs> implements BatchImportLogsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BatchImportLogsUtil</code> to access the batch import logs persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BatchImportLogsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the batch import logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch import logses
     */
    @Override
    public List<BatchImportLogs> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the batch import logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @return the range of matching batch import logses
     */
    @Override
    public List<BatchImportLogs> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the batch import logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching batch import logses
     */
    @Override
    public List<BatchImportLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<BatchImportLogs> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the batch import logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching batch import logses
     */
    @Override
    public List<BatchImportLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<BatchImportLogs> orderByComparator,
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
        List<BatchImportLogs> list = null;
        if (useFinderCache)
        {
            list = (List<BatchImportLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BatchImportLogs batchImportLogs : list)
                {
                    if (companyId != batchImportLogs.getCompanyId())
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
            sb.append(_SQL_SELECT_BATCHIMPORTLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BatchImportLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BatchImportLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import logs
     * @throws NoSuchBatchImportLogsException if a matching batch import logs could not be
     *             found
     */
    @Override
    public BatchImportLogs findByCompanyId_First(long companyId, OrderByComparator<BatchImportLogs> orderByComparator)
            throws NoSuchBatchImportLogsException
    {
        BatchImportLogs batchImportLogs = fetchByCompanyId_First(companyId, orderByComparator);
        if (batchImportLogs != null)
        {
            return batchImportLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBatchImportLogsException(sb.toString());
    }


    /**
     * Returns the first batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import logs, or <code>null</code> if a matching
     *         batch import logs could not be found
     */
    @Override
    public BatchImportLogs fetchByCompanyId_First(long companyId, OrderByComparator<BatchImportLogs> orderByComparator)
    {
        List<BatchImportLogs> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import logs
     * @throws NoSuchBatchImportLogsException if a matching batch import logs could not be
     *             found
     */
    @Override
    public BatchImportLogs findByCompanyId_Last(long companyId, OrderByComparator<BatchImportLogs> orderByComparator)
            throws NoSuchBatchImportLogsException
    {
        BatchImportLogs batchImportLogs = fetchByCompanyId_Last(companyId, orderByComparator);
        if (batchImportLogs != null)
        {
            return batchImportLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBatchImportLogsException(sb.toString());
    }


    /**
     * Returns the last batch import logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import logs, or <code>null</code> if a matching
     *         batch import logs could not be found
     */
    @Override
    public BatchImportLogs fetchByCompanyId_Last(long companyId, OrderByComparator<BatchImportLogs> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BatchImportLogs> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the batch import logses before and after the current batch import logs in
     * the ordered set where companyId = &#63;.
     *
     * @param batchImportLogIndex the primary key of the current batch import logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next batch import logs
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    @Override
    public BatchImportLogs[] findByCompanyId_PrevAndNext(long batchImportLogIndex, long companyId,
            OrderByComparator<BatchImportLogs> orderByComparator) throws NoSuchBatchImportLogsException
    {
        BatchImportLogs batchImportLogs = findByPrimaryKey(batchImportLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            BatchImportLogs[] array = new BatchImportLogsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, batchImportLogs, companyId, orderByComparator, true);
            array[1] = batchImportLogs;
            array[2] = getByCompanyId_PrevAndNext(session, batchImportLogs, companyId, orderByComparator, false);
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


    protected BatchImportLogs getByCompanyId_PrevAndNext(Session session, BatchImportLogs batchImportLogs, long companyId,
            OrderByComparator<BatchImportLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BATCHIMPORTLOGS_WHERE);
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
            sb.append(BatchImportLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(batchImportLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BatchImportLogs> list = query.list();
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
     * Removes all the batch import logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BatchImportLogs batchImportLogs : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(batchImportLogs);
        }
    }


    /**
     * Returns the number of batch import logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch import logses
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
            sb.append(_SQL_COUNT_BATCHIMPORTLOGS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "batchImportLogs.companyId = ?";


    public BatchImportLogsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("batchImportLogIndex", "BatchImportLogIndex");
        dbColumnNames.put("identifier", "Identifier");
        dbColumnNames.put("numOfThreads", "NumberOfThreads");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("importInfo", "ImportInfo");
        dbColumnNames.put("importDate", "ImportDate");
        dbColumnNames.put("importedBy", "ImportedBy");
        dbColumnNames.put("importFileName", "ImportFileName");
        setDBColumnNames(dbColumnNames);
        setModelClass(BatchImportLogs.class);
        setModelImplClass(BatchImportLogsImpl.class);
        setModelPKClass(long.class);
        setTable(BatchImportLogsTable.INSTANCE);
    }


    /**
     * Caches the batch import logs in the entity cache if it is enabled.
     *
     * @param batchImportLogs the batch import logs
     */
    @Override
    public void cacheResult(BatchImportLogs batchImportLogs)
    {
        dummyEntityCache.putResult(BatchImportLogsImpl.class, batchImportLogs.getPrimaryKey(), batchImportLogs);
    }


    /**
     * Caches the batch import logses in the entity cache if it is enabled.
     *
     * @param batchImportLogses the batch import logses
     */
    @Override
    public void cacheResult(List<BatchImportLogs> batchImportLogses)
    {
        for (BatchImportLogs batchImportLogs : batchImportLogses)
        {
            if (dummyEntityCache.getResult(BatchImportLogsImpl.class, batchImportLogs.getPrimaryKey()) == null)
            {
                cacheResult(batchImportLogs);
            }
        }
    }


    /**
     * Clears the cache for all batch import logses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BatchImportLogsImpl.class);
        dummyFinderCache.clearCache(BatchImportLogsImpl.class);
    }


    /**
     * Clears the cache for the batch import logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BatchImportLogs batchImportLogs)
    {
        dummyEntityCache.removeResult(BatchImportLogsImpl.class, batchImportLogs);
    }


    @Override
    public void clearCache(List<BatchImportLogs> batchImportLogses)
    {
        for (BatchImportLogs batchImportLogs : batchImportLogses)
        {
            dummyEntityCache.removeResult(BatchImportLogsImpl.class, batchImportLogs);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BatchImportLogsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BatchImportLogsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new batch import logs with the primary key. Does not add the batch import
     * logs to the database.
     *
     * @param batchImportLogIndex the primary key for the new batch import logs
     * @return the new batch import logs
     */
    @Override
    public BatchImportLogs create(long batchImportLogIndex)
    {
        BatchImportLogs batchImportLogs = new BatchImportLogsImpl();
        batchImportLogs.setNew(true);
        batchImportLogs.setPrimaryKey(batchImportLogIndex);
        batchImportLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return batchImportLogs;
    }


    /**
     * Removes the batch import logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param batchImportLogIndex the primary key of the batch import logs
     * @return the batch import logs that was removed
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    @Override
    public BatchImportLogs remove(long batchImportLogIndex) throws NoSuchBatchImportLogsException
    {
        return remove((Serializable) batchImportLogIndex);
    }


    /**
     * Removes the batch import logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the batch import logs
     * @return the batch import logs that was removed
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    @Override
    public BatchImportLogs remove(Serializable primaryKey) throws NoSuchBatchImportLogsException
    {
        Session session = null;
        try
        {
            session = openSession();
            BatchImportLogs batchImportLogs = (BatchImportLogs) session.get(BatchImportLogsImpl.class, primaryKey);
            if (batchImportLogs == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBatchImportLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(batchImportLogs);
        }
        catch (NoSuchBatchImportLogsException noSuchEntityException)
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
    protected BatchImportLogs removeImpl(BatchImportLogs batchImportLogs)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(batchImportLogs))
            {
                batchImportLogs = (BatchImportLogs) session.get(BatchImportLogsImpl.class, batchImportLogs.getPrimaryKeyObj());
            }
            if (batchImportLogs != null)
            {
                session.delete(batchImportLogs);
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
        if (batchImportLogs != null)
        {
            clearCache(batchImportLogs);
        }
        return batchImportLogs;
    }


    @Override
    public BatchImportLogs updateImpl(BatchImportLogs batchImportLogs)
    {
        boolean isNew = batchImportLogs.isNew();
        if (!(batchImportLogs instanceof BatchImportLogsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(batchImportLogs.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(batchImportLogs);
                throw new IllegalArgumentException("Implement ModelWrapper in batchImportLogs proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BatchImportLogs implementation " + batchImportLogs.getClass());
        }
        BatchImportLogsModelImpl batchImportLogsModelImpl = (BatchImportLogsModelImpl) batchImportLogs;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(batchImportLogs);
            }
            else
            {
                batchImportLogs = (BatchImportLogs) session.merge(batchImportLogs);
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
        dummyEntityCache.putResult(BatchImportLogsImpl.class, batchImportLogsModelImpl, false, true);
        if (isNew)
        {
            batchImportLogs.setNew(false);
        }
        batchImportLogs.resetOriginalValues();
        return batchImportLogs;
    }


    /**
     * Returns the batch import logs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the batch import logs
     * @return the batch import logs
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    @Override
    public BatchImportLogs findByPrimaryKey(Serializable primaryKey) throws NoSuchBatchImportLogsException
    {
        BatchImportLogs batchImportLogs = fetchByPrimaryKey(primaryKey);
        if (batchImportLogs == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBatchImportLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return batchImportLogs;
    }


    /**
     * Returns the batch import logs with the primary key or throws a
     * <code>NoSuchBatchImportLogsException</code> if it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import logs
     * @return the batch import logs
     * @throws NoSuchBatchImportLogsException if a batch import logs with the primary key
     *             could not be found
     */
    @Override
    public BatchImportLogs findByPrimaryKey(long batchImportLogIndex) throws NoSuchBatchImportLogsException
    {
        return findByPrimaryKey((Serializable) batchImportLogIndex);
    }


    /**
     * Returns the batch import logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import logs
     * @return the batch import logs, or <code>null</code> if a batch import logs with the
     *         primary key could not be found
     */
    @Override
    public BatchImportLogs fetchByPrimaryKey(long batchImportLogIndex)
    {
        return fetchByPrimaryKey((Serializable) batchImportLogIndex);
    }


    /**
     * Returns all the batch import logses.
     *
     * @return the batch import logses
     */
    @Override
    public List<BatchImportLogs> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the batch import logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @return the range of batch import logses
     */
    @Override
    public List<BatchImportLogs> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the batch import logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of batch import logses
     */
    @Override
    public List<BatchImportLogs> findAll(int start, int end, OrderByComparator<BatchImportLogs> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the batch import logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import logses
     * @param end the upper bound of the range of batch import logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of batch import logses
     */
    @Override
    public List<BatchImportLogs> findAll(int start, int end, OrderByComparator<BatchImportLogs> orderByComparator, boolean useFinderCache)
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
        List<BatchImportLogs> list = null;
        if (useFinderCache)
        {
            list = (List<BatchImportLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BATCHIMPORTLOGS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BATCHIMPORTLOGS;
                sql = sql.concat(BatchImportLogsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BatchImportLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the batch import logses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BatchImportLogs batchImportLogs : findAll())
        {
            remove(batchImportLogs);
        }
    }


    /**
     * Returns the number of batch import logses.
     *
     * @return the number of batch import logses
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
                Query query = session.createQuery(_SQL_COUNT_BATCHIMPORTLOGS);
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
        return "BatchImportLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BATCHIMPORTLOGS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BatchImportLogsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the batch import logs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BatchImportLogsModelArgumentsResolver(),
                new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(BatchImportLogsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = importexportPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = importexportPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = importexportPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_BATCHIMPORTLOGS = "SELECT batchImportLogs FROM BatchImportLogs batchImportLogs";
    private static final String _SQL_SELECT_BATCHIMPORTLOGS_WHERE = "SELECT batchImportLogs FROM BatchImportLogs batchImportLogs WHERE ";
    private static final String _SQL_COUNT_BATCHIMPORTLOGS = "SELECT COUNT(batchImportLogs) FROM BatchImportLogs batchImportLogs";
    private static final String _SQL_COUNT_BATCHIMPORTLOGS_WHERE = "SELECT COUNT(batchImportLogs) FROM BatchImportLogs batchImportLogs WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "batchImportLogs.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BatchImportLogs exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BatchImportLogs exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BatchImportLogsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"batchImportLogIndex", "identifier", "numOfThreads", "status", "importInfo", "importDate", "importedBy", "importFileName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BatchImportLogsModelArgumentsResolver implements ArgumentsResolver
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
            BatchImportLogsModelImpl batchImportLogsModelImpl = (BatchImportLogsModelImpl) baseModel;
            long columnBitmask = batchImportLogsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(batchImportLogsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= batchImportLogsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(batchImportLogsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BatchImportLogsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BatchImportLogsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BatchImportLogsModelImpl batchImportLogsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = batchImportLogsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = batchImportLogsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}