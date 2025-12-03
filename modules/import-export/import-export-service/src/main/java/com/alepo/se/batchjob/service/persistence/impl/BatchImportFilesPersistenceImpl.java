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

import com.alepo.se.batchjob.exception.NoSuchBatchImportFilesException;
import com.alepo.se.batchjob.model.BatchImportFiles;
import com.alepo.se.batchjob.model.BatchImportFilesTable;
import com.alepo.se.batchjob.model.impl.BatchImportFilesImpl;
import com.alepo.se.batchjob.model.impl.BatchImportFilesModelImpl;
import com.alepo.se.batchjob.service.persistence.BatchImportFilesPersistence;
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
 * The persistence implementation for the batch import files service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @generated
 */
@Component(service = {BatchImportFilesPersistence.class, BasePersistence.class})
public class BatchImportFilesPersistenceImpl extends BasePersistenceImpl<BatchImportFiles> implements BatchImportFilesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BatchImportFilesUtil</code> to access the batch import files persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BatchImportFilesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the batch import fileses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching batch import fileses
     */
    @Override
    public List<BatchImportFiles> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the batch import fileses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @return the range of matching batch import fileses
     */
    @Override
    public List<BatchImportFiles> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the batch import fileses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching batch import fileses
     */
    @Override
    public List<BatchImportFiles> findByCompanyId(long companyId, int start, int end, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the batch import fileses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching batch import fileses
     */
    @Override
    public List<BatchImportFiles> findByCompanyId(long companyId, int start, int end, OrderByComparator<BatchImportFiles> orderByComparator,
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
        List<BatchImportFiles> list = null;
        if (useFinderCache)
        {
            list = (List<BatchImportFiles>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BatchImportFiles batchImportFiles : list)
                {
                    if (companyId != batchImportFiles.getCompanyId())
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
            sb.append(_SQL_SELECT_BATCHIMPORTFILES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BatchImportFilesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BatchImportFiles>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import files
     * @throws NoSuchBatchImportFilesException if a matching batch import files could not
     *             be found
     */
    @Override
    public BatchImportFiles findByCompanyId_First(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
            throws NoSuchBatchImportFilesException
    {
        BatchImportFiles batchImportFiles = fetchByCompanyId_First(companyId, orderByComparator);
        if (batchImportFiles != null)
        {
            return batchImportFiles;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBatchImportFilesException(sb.toString());
    }


    /**
     * Returns the first batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching batch import files, or <code>null</code> if a matching
     *         batch import files could not be found
     */
    @Override
    public BatchImportFiles fetchByCompanyId_First(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        List<BatchImportFiles> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import files
     * @throws NoSuchBatchImportFilesException if a matching batch import files could not
     *             be found
     */
    @Override
    public BatchImportFiles findByCompanyId_Last(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
            throws NoSuchBatchImportFilesException
    {
        BatchImportFiles batchImportFiles = fetchByCompanyId_Last(companyId, orderByComparator);
        if (batchImportFiles != null)
        {
            return batchImportFiles;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBatchImportFilesException(sb.toString());
    }


    /**
     * Returns the last batch import files in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching batch import files, or <code>null</code> if a matching
     *         batch import files could not be found
     */
    @Override
    public BatchImportFiles fetchByCompanyId_Last(long companyId, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BatchImportFiles> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the batch import fileses before and after the current batch import files in
     * the ordered set where companyId = &#63;.
     *
     * @param batchImportLogIndex the primary key of the current batch import files
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next batch import files
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    @Override
    public BatchImportFiles[] findByCompanyId_PrevAndNext(long batchImportLogIndex, long companyId,
            OrderByComparator<BatchImportFiles> orderByComparator) throws NoSuchBatchImportFilesException
    {
        BatchImportFiles batchImportFiles = findByPrimaryKey(batchImportLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            BatchImportFiles[] array = new BatchImportFilesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, batchImportFiles, companyId, orderByComparator, true);
            array[1] = batchImportFiles;
            array[2] = getByCompanyId_PrevAndNext(session, batchImportFiles, companyId, orderByComparator, false);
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


    protected BatchImportFiles getByCompanyId_PrevAndNext(Session session, BatchImportFiles batchImportFiles, long companyId,
            OrderByComparator<BatchImportFiles> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BATCHIMPORTFILES_WHERE);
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
            sb.append(BatchImportFilesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(batchImportFiles))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BatchImportFiles> list = query.list();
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
     * Removes all the batch import fileses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BatchImportFiles batchImportFiles : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(batchImportFiles);
        }
    }


    /**
     * Returns the number of batch import fileses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching batch import fileses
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
            sb.append(_SQL_COUNT_BATCHIMPORTFILES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "batchImportFiles.companyId = ?";


    public BatchImportFilesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("batchImportLogIndex", "BatchImportLogIndex");
        dbColumnNames.put("importFileContents", "ImportFileContents");
        setDBColumnNames(dbColumnNames);
        setModelClass(BatchImportFiles.class);
        setModelImplClass(BatchImportFilesImpl.class);
        setModelPKClass(long.class);
        setTable(BatchImportFilesTable.INSTANCE);
    }


    /**
     * Caches the batch import files in the entity cache if it is enabled.
     *
     * @param batchImportFiles the batch import files
     */
    @Override
    public void cacheResult(BatchImportFiles batchImportFiles)
    {
        dummyEntityCache.putResult(BatchImportFilesImpl.class, batchImportFiles.getPrimaryKey(), batchImportFiles);
    }


    /**
     * Caches the batch import fileses in the entity cache if it is enabled.
     *
     * @param batchImportFileses the batch import fileses
     */
    @Override
    public void cacheResult(List<BatchImportFiles> batchImportFileses)
    {
        for (BatchImportFiles batchImportFiles : batchImportFileses)
        {
            if (dummyEntityCache.getResult(BatchImportFilesImpl.class, batchImportFiles.getPrimaryKey()) == null)
            {
                cacheResult(batchImportFiles);
            }
        }
    }


    /**
     * Clears the cache for all batch import fileses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BatchImportFilesImpl.class);
        dummyFinderCache.clearCache(BatchImportFilesImpl.class);
    }


    /**
     * Clears the cache for the batch import files.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BatchImportFiles batchImportFiles)
    {
        dummyEntityCache.removeResult(BatchImportFilesImpl.class, batchImportFiles);
    }


    @Override
    public void clearCache(List<BatchImportFiles> batchImportFileses)
    {
        for (BatchImportFiles batchImportFiles : batchImportFileses)
        {
            dummyEntityCache.removeResult(BatchImportFilesImpl.class, batchImportFiles);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BatchImportFilesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BatchImportFilesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new batch import files with the primary key. Does not add the batch
     * import files to the database.
     *
     * @param batchImportLogIndex the primary key for the new batch import files
     * @return the new batch import files
     */
    @Override
    public BatchImportFiles create(long batchImportLogIndex)
    {
        BatchImportFiles batchImportFiles = new BatchImportFilesImpl();
        batchImportFiles.setNew(true);
        batchImportFiles.setPrimaryKey(batchImportLogIndex);
        batchImportFiles.setCompanyId(CompanyThreadLocal.getCompanyId());
        return batchImportFiles;
    }


    /**
     * Removes the batch import files with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files that was removed
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    @Override
    public BatchImportFiles remove(long batchImportLogIndex) throws NoSuchBatchImportFilesException
    {
        return remove((Serializable) batchImportLogIndex);
    }


    /**
     * Removes the batch import files with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the batch import files
     * @return the batch import files that was removed
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    @Override
    public BatchImportFiles remove(Serializable primaryKey) throws NoSuchBatchImportFilesException
    {
        Session session = null;
        try
        {
            session = openSession();
            BatchImportFiles batchImportFiles = (BatchImportFiles) session.get(BatchImportFilesImpl.class, primaryKey);
            if (batchImportFiles == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBatchImportFilesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(batchImportFiles);
        }
        catch (NoSuchBatchImportFilesException noSuchEntityException)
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
    protected BatchImportFiles removeImpl(BatchImportFiles batchImportFiles)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(batchImportFiles))
            {
                batchImportFiles = (BatchImportFiles) session.get(BatchImportFilesImpl.class, batchImportFiles.getPrimaryKeyObj());
            }
            if (batchImportFiles != null)
            {
                session.delete(batchImportFiles);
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
        if (batchImportFiles != null)
        {
            clearCache(batchImportFiles);
        }
        return batchImportFiles;
    }


    @Override
    public BatchImportFiles updateImpl(BatchImportFiles batchImportFiles)
    {
        boolean isNew = batchImportFiles.isNew();
        if (!(batchImportFiles instanceof BatchImportFilesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(batchImportFiles.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(batchImportFiles);
                throw new IllegalArgumentException("Implement ModelWrapper in batchImportFiles proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BatchImportFiles implementation " + batchImportFiles.getClass());
        }
        BatchImportFilesModelImpl batchImportFilesModelImpl = (BatchImportFilesModelImpl) batchImportFiles;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(batchImportFiles);
            }
            else
            {
                batchImportFiles = (BatchImportFiles) session.merge(batchImportFiles);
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
        dummyEntityCache.putResult(BatchImportFilesImpl.class, batchImportFilesModelImpl, false, true);
        if (isNew)
        {
            batchImportFiles.setNew(false);
        }
        batchImportFiles.resetOriginalValues();
        return batchImportFiles;
    }


    /**
     * Returns the batch import files with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the batch import files
     * @return the batch import files
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    @Override
    public BatchImportFiles findByPrimaryKey(Serializable primaryKey) throws NoSuchBatchImportFilesException
    {
        BatchImportFiles batchImportFiles = fetchByPrimaryKey(primaryKey);
        if (batchImportFiles == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBatchImportFilesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return batchImportFiles;
    }


    /**
     * Returns the batch import files with the primary key or throws a
     * <code>NoSuchBatchImportFilesException</code> if it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files
     * @throws NoSuchBatchImportFilesException if a batch import files with the primary
     *             key could not be found
     */
    @Override
    public BatchImportFiles findByPrimaryKey(long batchImportLogIndex) throws NoSuchBatchImportFilesException
    {
        return findByPrimaryKey((Serializable) batchImportLogIndex);
    }


    /**
     * Returns the batch import files with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param batchImportLogIndex the primary key of the batch import files
     * @return the batch import files, or <code>null</code> if a batch import files with
     *         the primary key could not be found
     */
    @Override
    public BatchImportFiles fetchByPrimaryKey(long batchImportLogIndex)
    {
        return fetchByPrimaryKey((Serializable) batchImportLogIndex);
    }


    /**
     * Returns all the batch import fileses.
     *
     * @return the batch import fileses
     */
    @Override
    public List<BatchImportFiles> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the batch import fileses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @return the range of batch import fileses
     */
    @Override
    public List<BatchImportFiles> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the batch import fileses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of batch import fileses
     */
    @Override
    public List<BatchImportFiles> findAll(int start, int end, OrderByComparator<BatchImportFiles> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the batch import fileses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BatchImportFilesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of batch import fileses
     * @param end the upper bound of the range of batch import fileses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of batch import fileses
     */
    @Override
    public List<BatchImportFiles> findAll(int start, int end, OrderByComparator<BatchImportFiles> orderByComparator, boolean useFinderCache)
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
        List<BatchImportFiles> list = null;
        if (useFinderCache)
        {
            list = (List<BatchImportFiles>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BATCHIMPORTFILES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BATCHIMPORTFILES;
                sql = sql.concat(BatchImportFilesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BatchImportFiles>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the batch import fileses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BatchImportFiles batchImportFiles : findAll())
        {
            remove(batchImportFiles);
        }
    }


    /**
     * Returns the number of batch import fileses.
     *
     * @return the number of batch import fileses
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
                Query query = session.createQuery(_SQL_COUNT_BATCHIMPORTFILES);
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
        return _SQL_SELECT_BATCHIMPORTFILES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BatchImportFilesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the batch import files persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BatchImportFilesModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(BatchImportFilesImpl.class.getName());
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
    private static final String _SQL_SELECT_BATCHIMPORTFILES = "SELECT batchImportFiles FROM BatchImportFiles batchImportFiles";
    private static final String _SQL_SELECT_BATCHIMPORTFILES_WHERE = "SELECT batchImportFiles FROM BatchImportFiles batchImportFiles WHERE ";
    private static final String _SQL_COUNT_BATCHIMPORTFILES = "SELECT COUNT(batchImportFiles) FROM BatchImportFiles batchImportFiles";
    private static final String _SQL_COUNT_BATCHIMPORTFILES_WHERE = "SELECT COUNT(batchImportFiles) FROM BatchImportFiles batchImportFiles WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "batchImportFiles.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BatchImportFiles exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BatchImportFiles exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BatchImportFilesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"batchImportLogIndex", "importFileContents"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BatchImportFilesModelArgumentsResolver implements ArgumentsResolver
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
            BatchImportFilesModelImpl batchImportFilesModelImpl = (BatchImportFilesModelImpl) baseModel;
            long columnBitmask = batchImportFilesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(batchImportFilesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= batchImportFilesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(batchImportFilesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BatchImportFilesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BatchImportFilesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BatchImportFilesModelImpl batchImportFilesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = batchImportFilesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = batchImportFilesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}