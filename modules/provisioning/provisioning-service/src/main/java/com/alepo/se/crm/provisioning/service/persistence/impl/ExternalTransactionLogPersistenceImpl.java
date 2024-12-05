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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchExternalTransactionLogException;
import com.alepo.se.crm.provisioning.model.ExternalTransactionLog;
import com.alepo.se.crm.provisioning.model.ExternalTransactionLogTable;
import com.alepo.se.crm.provisioning.model.impl.ExternalTransactionLogImpl;
import com.alepo.se.crm.provisioning.model.impl.ExternalTransactionLogModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.ExternalTransactionLogPersistence;
import com.alepo.se.crm.provisioning.service.persistence.impl.constants.provisioningPersistenceConstants;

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
 * The persistence implementation for the external transaction log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ExternalTransactionLogPersistence.class, BasePersistence.class})
public class ExternalTransactionLogPersistenceImpl extends BasePersistenceImpl<ExternalTransactionLog> implements ExternalTransactionLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ExternalTransactionLogUtil</code> to access the external transaction log
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ExternalTransactionLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the external transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the external transaction logs where companyId = &#63;.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of matching external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the external transaction logs where companyId =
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the external transaction logs where companyId =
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ExternalTransactionLog> orderByComparator, boolean useFinderCache)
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
        List<ExternalTransactionLog> list = null;
        if (useFinderCache)
        {
            list = (List<ExternalTransactionLog>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ExternalTransactionLog externalTransactionLog : list)
                {
                    if (companyId != externalTransactionLog.getCompanyId())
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
            sb.append(_SQL_SELECT_EXTERNALTRANSACTIONLOG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ExternalTransactionLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ExternalTransactionLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching external transaction log
     * @throws NoSuchExternalTransactionLogException if a matching external transaction
     *             log could not be found
     */
    @Override
    public ExternalTransactionLog findByCompanyId_First(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
            throws NoSuchExternalTransactionLogException
    {
        ExternalTransactionLog externalTransactionLog = fetchByCompanyId_First(companyId, orderByComparator);
        if (externalTransactionLog != null)
        {
            return externalTransactionLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchExternalTransactionLogException(sb.toString());
    }


    /**
     * Returns the first external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching external transaction log, or <code>null</code> if a
     *         matching external transaction log could not be found
     */
    @Override
    public ExternalTransactionLog fetchByCompanyId_First(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        List<ExternalTransactionLog> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching external transaction log
     * @throws NoSuchExternalTransactionLogException if a matching external transaction
     *             log could not be found
     */
    @Override
    public ExternalTransactionLog findByCompanyId_Last(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
            throws NoSuchExternalTransactionLogException
    {
        ExternalTransactionLog externalTransactionLog = fetchByCompanyId_Last(companyId, orderByComparator);
        if (externalTransactionLog != null)
        {
            return externalTransactionLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchExternalTransactionLogException(sb.toString());
    }


    /**
     * Returns the last external transaction log in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching external transaction log, or <code>null</code> if a
     *         matching external transaction log could not be found
     */
    @Override
    public ExternalTransactionLog fetchByCompanyId_Last(long companyId, OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ExternalTransactionLog> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the external transaction logs before and after the current external
     * transaction log in the ordered set where companyId = &#63;.
     *
     * @param transactionLogIndex the primary key of the current external transaction log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    @Override
    public ExternalTransactionLog[] findByCompanyId_PrevAndNext(int transactionLogIndex, long companyId,
            OrderByComparator<ExternalTransactionLog> orderByComparator) throws NoSuchExternalTransactionLogException
    {
        ExternalTransactionLog externalTransactionLog = findByPrimaryKey(transactionLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ExternalTransactionLog[] array = new ExternalTransactionLogImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, externalTransactionLog, companyId, orderByComparator, true);
            array[1] = externalTransactionLog;
            array[2] = getByCompanyId_PrevAndNext(session, externalTransactionLog, companyId, orderByComparator, false);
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


    protected ExternalTransactionLog getByCompanyId_PrevAndNext(Session session, ExternalTransactionLog externalTransactionLog, long companyId,
            OrderByComparator<ExternalTransactionLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_EXTERNALTRANSACTIONLOG_WHERE);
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
            sb.append(ExternalTransactionLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(externalTransactionLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ExternalTransactionLog> list = query.list();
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
     * Removes all the external transaction logs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ExternalTransactionLog externalTransactionLog : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(externalTransactionLog);
        }
    }


    /**
     * Returns the number of external transaction logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching external transaction logs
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
            sb.append(_SQL_COUNT_EXTERNALTRANSACTIONLOG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "externalTransactionLog.companyId = ?";


    public ExternalTransactionLogPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("transactionLogIndex", "TransactionLogIndex");
        dbColumnNames.put("transactionTime", "TransactionTime");
        dbColumnNames.put("userId", "UserId");
        dbColumnNames.put("transactionType", "TransactionType");
        dbColumnNames.put("transactionData", "TransactionData");
        dbColumnNames.put("externalSystem", "ExternalSystem");
        dbColumnNames.put("transactionResult", "TransactionResult");
        dbColumnNames.put("responseCode", "ResponseCode");
        dbColumnNames.put("requestType", "RequestType");
        setDBColumnNames(dbColumnNames);
        setModelClass(ExternalTransactionLog.class);
        setModelImplClass(ExternalTransactionLogImpl.class);
        setModelPKClass(int.class);
        setTable(ExternalTransactionLogTable.INSTANCE);
    }


    /**
     * Caches the external transaction log in the entity cache if it is enabled.
     *
     * @param externalTransactionLog the external transaction log
     */
    @Override
    public void cacheResult(ExternalTransactionLog externalTransactionLog)
    {
        dummyEntityCache.putResult(ExternalTransactionLogImpl.class, externalTransactionLog.getPrimaryKey(), externalTransactionLog);
    }


    /**
     * Caches the external transaction logs in the entity cache if it is enabled.
     *
     * @param externalTransactionLogs the external transaction logs
     */
    @Override
    public void cacheResult(List<ExternalTransactionLog> externalTransactionLogs)
    {
        for (ExternalTransactionLog externalTransactionLog : externalTransactionLogs)
        {
            if (dummyEntityCache.getResult(ExternalTransactionLogImpl.class, externalTransactionLog.getPrimaryKey()) == null)
            {
                cacheResult(externalTransactionLog);
            }
        }
    }


    /**
     * Clears the cache for all external transaction logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ExternalTransactionLogImpl.class);
        dummyFinderCache.clearCache(ExternalTransactionLogImpl.class);
    }


    /**
     * Clears the cache for the external transaction log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ExternalTransactionLog externalTransactionLog)
    {
        dummyEntityCache.removeResult(ExternalTransactionLogImpl.class, externalTransactionLog);
    }


    @Override
    public void clearCache(List<ExternalTransactionLog> externalTransactionLogs)
    {
        for (ExternalTransactionLog externalTransactionLog : externalTransactionLogs)
        {
            dummyEntityCache.removeResult(ExternalTransactionLogImpl.class, externalTransactionLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ExternalTransactionLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ExternalTransactionLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new external transaction log with the primary key. Does not add the
     * external transaction log to the database.
     *
     * @param transactionLogIndex the primary key for the new external transaction log
     * @return the new external transaction log
     */
    @Override
    public ExternalTransactionLog create(int transactionLogIndex)
    {
        ExternalTransactionLog externalTransactionLog = new ExternalTransactionLogImpl();
        externalTransactionLog.setNew(true);
        externalTransactionLog.setPrimaryKey(transactionLogIndex);
        externalTransactionLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return externalTransactionLog;
    }


    /**
     * Removes the external transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log that was removed
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    @Override
    public ExternalTransactionLog remove(int transactionLogIndex) throws NoSuchExternalTransactionLogException
    {
        return remove((Serializable) transactionLogIndex);
    }


    /**
     * Removes the external transaction log with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the external transaction log
     * @return the external transaction log that was removed
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    @Override
    public ExternalTransactionLog remove(Serializable primaryKey) throws NoSuchExternalTransactionLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            ExternalTransactionLog externalTransactionLog = (ExternalTransactionLog) session.get(ExternalTransactionLogImpl.class, primaryKey);
            if (externalTransactionLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchExternalTransactionLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(externalTransactionLog);
        }
        catch (NoSuchExternalTransactionLogException noSuchEntityException)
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
    protected ExternalTransactionLog removeImpl(ExternalTransactionLog externalTransactionLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(externalTransactionLog))
            {
                externalTransactionLog = (ExternalTransactionLog) session.get(ExternalTransactionLogImpl.class,
                        externalTransactionLog.getPrimaryKeyObj());
            }
            if (externalTransactionLog != null)
            {
                session.delete(externalTransactionLog);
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
        if (externalTransactionLog != null)
        {
            clearCache(externalTransactionLog);
        }
        return externalTransactionLog;
    }


    @Override
    public ExternalTransactionLog updateImpl(ExternalTransactionLog externalTransactionLog)
    {
        boolean isNew = externalTransactionLog.isNew();
        if (!(externalTransactionLog instanceof ExternalTransactionLogModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(externalTransactionLog.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(externalTransactionLog);
                throw new IllegalArgumentException("Implement ModelWrapper in externalTransactionLog proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ExternalTransactionLog implementation " + externalTransactionLog.getClass());
        }
        ExternalTransactionLogModelImpl externalTransactionLogModelImpl = (ExternalTransactionLogModelImpl) externalTransactionLog;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(externalTransactionLog);
            }
            else
            {
                externalTransactionLog = (ExternalTransactionLog) session.merge(externalTransactionLog);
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
        dummyEntityCache.putResult(ExternalTransactionLogImpl.class, externalTransactionLogModelImpl, false, true);
        if (isNew)
        {
            externalTransactionLog.setNew(false);
        }
        externalTransactionLog.resetOriginalValues();
        return externalTransactionLog;
    }


    /**
     * Returns the external transaction log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the external transaction log
     * @return the external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    @Override
    public ExternalTransactionLog findByPrimaryKey(Serializable primaryKey) throws NoSuchExternalTransactionLogException
    {
        ExternalTransactionLog externalTransactionLog = fetchByPrimaryKey(primaryKey);
        if (externalTransactionLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchExternalTransactionLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return externalTransactionLog;
    }


    /**
     * Returns the external transaction log with the primary key or throws a
     * <code>NoSuchExternalTransactionLogException</code> if it could not be found.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log
     * @throws NoSuchExternalTransactionLogException if a external transaction log with
     *             the primary key could not be found
     */
    @Override
    public ExternalTransactionLog findByPrimaryKey(int transactionLogIndex) throws NoSuchExternalTransactionLogException
    {
        return findByPrimaryKey((Serializable) transactionLogIndex);
    }


    /**
     * Returns the external transaction log with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param transactionLogIndex the primary key of the external transaction log
     * @return the external transaction log, or <code>null</code> if a external
     *         transaction log with the primary key could not be found
     */
    @Override
    public ExternalTransactionLog fetchByPrimaryKey(int transactionLogIndex)
    {
        return fetchByPrimaryKey((Serializable) transactionLogIndex);
    }


    /**
     * Returns all the external transaction logs.
     *
     * @return the external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @return the range of external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findAll(int start, int end, OrderByComparator<ExternalTransactionLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the external transaction logs.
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
     * <code>ExternalTransactionLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of external transaction logs
     * @param end the upper bound of the range of external transaction logs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of external transaction logs
     */
    @Override
    public List<ExternalTransactionLog> findAll(int start, int end, OrderByComparator<ExternalTransactionLog> orderByComparator,
            boolean useFinderCache)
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
        List<ExternalTransactionLog> list = null;
        if (useFinderCache)
        {
            list = (List<ExternalTransactionLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EXTERNALTRANSACTIONLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EXTERNALTRANSACTIONLOG;
                sql = sql.concat(ExternalTransactionLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ExternalTransactionLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the external transaction logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ExternalTransactionLog externalTransactionLog : findAll())
        {
            remove(externalTransactionLog);
        }
    }


    /**
     * Returns the number of external transaction logs.
     *
     * @return the number of external transaction logs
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
                Query query = session.createQuery(_SQL_COUNT_EXTERNALTRANSACTIONLOG);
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
        return "TransactionLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EXTERNALTRANSACTIONLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ExternalTransactionLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the external transaction log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ExternalTransactionLogModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(ExternalTransactionLogImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_EXTERNALTRANSACTIONLOG = "SELECT externalTransactionLog FROM ExternalTransactionLog externalTransactionLog";
    private static final String _SQL_SELECT_EXTERNALTRANSACTIONLOG_WHERE = "SELECT externalTransactionLog FROM ExternalTransactionLog externalTransactionLog WHERE ";
    private static final String _SQL_COUNT_EXTERNALTRANSACTIONLOG = "SELECT COUNT(externalTransactionLog) FROM ExternalTransactionLog externalTransactionLog";
    private static final String _SQL_COUNT_EXTERNALTRANSACTIONLOG_WHERE = "SELECT COUNT(externalTransactionLog) FROM ExternalTransactionLog externalTransactionLog WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "externalTransactionLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ExternalTransactionLog exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ExternalTransactionLog exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ExternalTransactionLogPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"transactionLogIndex", "transactionTime", "userId",
            "transactionType", "transactionData", "externalSystem", "transactionResult", "responseCode", "requestType"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ExternalTransactionLogModelArgumentsResolver implements ArgumentsResolver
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
            ExternalTransactionLogModelImpl externalTransactionLogModelImpl = (ExternalTransactionLogModelImpl) baseModel;
            long columnBitmask = externalTransactionLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(externalTransactionLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= externalTransactionLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(externalTransactionLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ExternalTransactionLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ExternalTransactionLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ExternalTransactionLogModelImpl externalTransactionLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = externalTransactionLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = externalTransactionLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}