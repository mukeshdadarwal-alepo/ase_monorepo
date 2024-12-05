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

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningRetryLogsException;
import com.alepo.se.crm.provisioning.model.ProvisioningRetryLogs;
import com.alepo.se.crm.provisioning.model.ProvisioningRetryLogsTable;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningRetryLogsImpl;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningRetryLogsModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningRetryLogsPersistence;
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
 * The persistence implementation for the provisioning retry logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ProvisioningRetryLogsPersistence.class, BasePersistence.class})
public class ProvisioningRetryLogsPersistenceImpl extends BasePersistenceImpl<ProvisioningRetryLogs> implements ProvisioningRetryLogsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ProvisioningRetryLogsUtil</code> to access the provisioning retry logs
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ProvisioningRetryLogsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the provisioning retry logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning retry logses where companyId = &#63;.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of matching provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses where companyId =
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses where companyId =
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<ProvisioningRetryLogs> orderByComparator,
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
        List<ProvisioningRetryLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningRetryLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningRetryLogs provisioningRetryLogs : list)
                {
                    if (companyId != provisioningRetryLogs.getCompanyId())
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
            sb.append(_SQL_SELECT_PROVISIONINGRETRYLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningRetryLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ProvisioningRetryLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a matching provisioning retry logs
     *             could not be found
     */
    @Override
    public ProvisioningRetryLogs findByCompanyId_First(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
            throws NoSuchProvisioningRetryLogsException
    {
        ProvisioningRetryLogs provisioningRetryLogs = fetchByCompanyId_First(companyId, orderByComparator);
        if (provisioningRetryLogs != null)
        {
            return provisioningRetryLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningRetryLogsException(sb.toString());
    }


    /**
     * Returns the first provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning retry logs, or <code>null</code> if a
     *         matching provisioning retry logs could not be found
     */
    @Override
    public ProvisioningRetryLogs fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        List<ProvisioningRetryLogs> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a matching provisioning retry logs
     *             could not be found
     */
    @Override
    public ProvisioningRetryLogs findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
            throws NoSuchProvisioningRetryLogsException
    {
        ProvisioningRetryLogs provisioningRetryLogs = fetchByCompanyId_Last(companyId, orderByComparator);
        if (provisioningRetryLogs != null)
        {
            return provisioningRetryLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningRetryLogsException(sb.toString());
    }


    /**
     * Returns the last provisioning retry logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning retry logs, or <code>null</code> if a
     *         matching provisioning retry logs could not be found
     */
    @Override
    public ProvisioningRetryLogs fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningRetryLogs> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning retry logses before and after the current provisioning
     * retry logs in the ordered set where companyId = &#63;.
     *
     * @param provisioningRetryLogIndex the primary key of the current provisioning retry
     *            logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningRetryLogs[] findByCompanyId_PrevAndNext(long provisioningRetryLogIndex, long companyId,
            OrderByComparator<ProvisioningRetryLogs> orderByComparator) throws NoSuchProvisioningRetryLogsException
    {
        ProvisioningRetryLogs provisioningRetryLogs = findByPrimaryKey(provisioningRetryLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningRetryLogs[] array = new ProvisioningRetryLogsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, provisioningRetryLogs, companyId, orderByComparator, true);
            array[1] = provisioningRetryLogs;
            array[2] = getByCompanyId_PrevAndNext(session, provisioningRetryLogs, companyId, orderByComparator, false);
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


    protected ProvisioningRetryLogs getByCompanyId_PrevAndNext(Session session, ProvisioningRetryLogs provisioningRetryLogs, long companyId,
            OrderByComparator<ProvisioningRetryLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGRETRYLOGS_WHERE);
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
            sb.append(ProvisioningRetryLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningRetryLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningRetryLogs> list = query.list();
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
     * Removes all the provisioning retry logses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ProvisioningRetryLogs provisioningRetryLogs : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningRetryLogs);
        }
    }


    /**
     * Returns the number of provisioning retry logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning retry logses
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
            sb.append(_SQL_COUNT_PROVISIONINGRETRYLOGS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "provisioningRetryLogs.companyId = ?";


    public ProvisioningRetryLogsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("errorMessage", "ErrorMessage");
        dbColumnNames.put("errorCode", "ErrorCode");
        setDBColumnNames(dbColumnNames);
        setModelClass(ProvisioningRetryLogs.class);
        setModelImplClass(ProvisioningRetryLogsImpl.class);
        setModelPKClass(long.class);
        setTable(ProvisioningRetryLogsTable.INSTANCE);
    }


    /**
     * Caches the provisioning retry logs in the entity cache if it is enabled.
     *
     * @param provisioningRetryLogs the provisioning retry logs
     */
    @Override
    public void cacheResult(ProvisioningRetryLogs provisioningRetryLogs)
    {
        dummyEntityCache.putResult(ProvisioningRetryLogsImpl.class, provisioningRetryLogs.getPrimaryKey(), provisioningRetryLogs);
    }


    /**
     * Caches the provisioning retry logses in the entity cache if it is enabled.
     *
     * @param provisioningRetryLogses the provisioning retry logses
     */
    @Override
    public void cacheResult(List<ProvisioningRetryLogs> provisioningRetryLogses)
    {
        for (ProvisioningRetryLogs provisioningRetryLogs : provisioningRetryLogses)
        {
            if (dummyEntityCache.getResult(ProvisioningRetryLogsImpl.class, provisioningRetryLogs.getPrimaryKey()) == null)
            {
                cacheResult(provisioningRetryLogs);
            }
        }
    }


    /**
     * Clears the cache for all provisioning retry logses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ProvisioningRetryLogsImpl.class);
        dummyFinderCache.clearCache(ProvisioningRetryLogsImpl.class);
    }


    /**
     * Clears the cache for the provisioning retry logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ProvisioningRetryLogs provisioningRetryLogs)
    {
        dummyEntityCache.removeResult(ProvisioningRetryLogsImpl.class, provisioningRetryLogs);
    }


    @Override
    public void clearCache(List<ProvisioningRetryLogs> provisioningRetryLogses)
    {
        for (ProvisioningRetryLogs provisioningRetryLogs : provisioningRetryLogses)
        {
            dummyEntityCache.removeResult(ProvisioningRetryLogsImpl.class, provisioningRetryLogs);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ProvisioningRetryLogsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ProvisioningRetryLogsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new provisioning retry logs with the primary key. Does not add the
     * provisioning retry logs to the database.
     *
     * @param provisioningRetryLogIndex the primary key for the new provisioning retry
     *            logs
     * @return the new provisioning retry logs
     */
    @Override
    public ProvisioningRetryLogs create(long provisioningRetryLogIndex)
    {
        ProvisioningRetryLogs provisioningRetryLogs = new ProvisioningRetryLogsImpl();
        provisioningRetryLogs.setNew(true);
        provisioningRetryLogs.setPrimaryKey(provisioningRetryLogIndex);
        provisioningRetryLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningRetryLogs;
    }


    /**
     * Removes the provisioning retry logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs that was removed
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningRetryLogs remove(long provisioningRetryLogIndex) throws NoSuchProvisioningRetryLogsException
    {
        return remove((Serializable) provisioningRetryLogIndex);
    }


    /**
     * Removes the provisioning retry logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the provisioning retry logs
     * @return the provisioning retry logs that was removed
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningRetryLogs remove(Serializable primaryKey) throws NoSuchProvisioningRetryLogsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningRetryLogs provisioningRetryLogs = (ProvisioningRetryLogs) session.get(ProvisioningRetryLogsImpl.class, primaryKey);
            if (provisioningRetryLogs == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchProvisioningRetryLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(provisioningRetryLogs);
        }
        catch (NoSuchProvisioningRetryLogsException noSuchEntityException)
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
    protected ProvisioningRetryLogs removeImpl(ProvisioningRetryLogs provisioningRetryLogs)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(provisioningRetryLogs))
            {
                provisioningRetryLogs = (ProvisioningRetryLogs) session.get(ProvisioningRetryLogsImpl.class,
                        provisioningRetryLogs.getPrimaryKeyObj());
            }
            if (provisioningRetryLogs != null)
            {
                session.delete(provisioningRetryLogs);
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
        if (provisioningRetryLogs != null)
        {
            clearCache(provisioningRetryLogs);
        }
        return provisioningRetryLogs;
    }


    @Override
    public ProvisioningRetryLogs updateImpl(ProvisioningRetryLogs provisioningRetryLogs)
    {
        boolean isNew = provisioningRetryLogs.isNew();
        if (!(provisioningRetryLogs instanceof ProvisioningRetryLogsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(provisioningRetryLogs.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(provisioningRetryLogs);
                throw new IllegalArgumentException("Implement ModelWrapper in provisioningRetryLogs proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ProvisioningRetryLogs implementation " + provisioningRetryLogs.getClass());
        }
        ProvisioningRetryLogsModelImpl provisioningRetryLogsModelImpl = (ProvisioningRetryLogsModelImpl) provisioningRetryLogs;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(provisioningRetryLogs);
            }
            else
            {
                provisioningRetryLogs = (ProvisioningRetryLogs) session.merge(provisioningRetryLogs);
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
        dummyEntityCache.putResult(ProvisioningRetryLogsImpl.class, provisioningRetryLogsModelImpl, false, true);
        if (isNew)
        {
            provisioningRetryLogs.setNew(false);
        }
        provisioningRetryLogs.resetOriginalValues();
        return provisioningRetryLogs;
    }


    /**
     * Returns the provisioning retry logs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the provisioning retry logs
     * @return the provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningRetryLogs findByPrimaryKey(Serializable primaryKey) throws NoSuchProvisioningRetryLogsException
    {
        ProvisioningRetryLogs provisioningRetryLogs = fetchByPrimaryKey(primaryKey);
        if (provisioningRetryLogs == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchProvisioningRetryLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return provisioningRetryLogs;
    }


    /**
     * Returns the provisioning retry logs with the primary key or throws a
     * <code>NoSuchProvisioningRetryLogsException</code> if it could not be found.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs
     * @throws NoSuchProvisioningRetryLogsException if a provisioning retry logs with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningRetryLogs findByPrimaryKey(long provisioningRetryLogIndex) throws NoSuchProvisioningRetryLogsException
    {
        return findByPrimaryKey((Serializable) provisioningRetryLogIndex);
    }


    /**
     * Returns the provisioning retry logs with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param provisioningRetryLogIndex the primary key of the provisioning retry logs
     * @return the provisioning retry logs, or <code>null</code> if a provisioning retry
     *         logs with the primary key could not be found
     */
    @Override
    public ProvisioningRetryLogs fetchByPrimaryKey(long provisioningRetryLogIndex)
    {
        return fetchByPrimaryKey((Serializable) provisioningRetryLogIndex);
    }


    /**
     * Returns all the provisioning retry logses.
     *
     * @return the provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @return the range of provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findAll(int start, int end, OrderByComparator<ProvisioningRetryLogs> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning retry logses.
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
     * <code>ProvisioningRetryLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning retry logses
     * @param end the upper bound of the range of provisioning retry logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning retry logses
     */
    @Override
    public List<ProvisioningRetryLogs> findAll(int start, int end, OrderByComparator<ProvisioningRetryLogs> orderByComparator, boolean useFinderCache)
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
        List<ProvisioningRetryLogs> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningRetryLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROVISIONINGRETRYLOGS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROVISIONINGRETRYLOGS;
                sql = sql.concat(ProvisioningRetryLogsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ProvisioningRetryLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the provisioning retry logses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ProvisioningRetryLogs provisioningRetryLogs : findAll())
        {
            remove(provisioningRetryLogs);
        }
    }


    /**
     * Returns the number of provisioning retry logses.
     *
     * @return the number of provisioning retry logses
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
                Query query = session.createQuery(_SQL_COUNT_PROVISIONINGRETRYLOGS);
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
        return "provisioningRetryLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROVISIONINGRETRYLOGS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ProvisioningRetryLogsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the provisioning retry logs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ProvisioningRetryLogsModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(ProvisioningRetryLogsImpl.class.getName());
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
    private static final String _SQL_SELECT_PROVISIONINGRETRYLOGS = "SELECT provisioningRetryLogs FROM ProvisioningRetryLogs provisioningRetryLogs";
    private static final String _SQL_SELECT_PROVISIONINGRETRYLOGS_WHERE = "SELECT provisioningRetryLogs FROM ProvisioningRetryLogs provisioningRetryLogs WHERE ";
    private static final String _SQL_COUNT_PROVISIONINGRETRYLOGS = "SELECT COUNT(provisioningRetryLogs) FROM ProvisioningRetryLogs provisioningRetryLogs";
    private static final String _SQL_COUNT_PROVISIONINGRETRYLOGS_WHERE = "SELECT COUNT(provisioningRetryLogs) FROM ProvisioningRetryLogs provisioningRetryLogs WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "provisioningRetryLogs.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ProvisioningRetryLogs exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ProvisioningRetryLogs exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ProvisioningRetryLogsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"errorMessage", "errorCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ProvisioningRetryLogsModelArgumentsResolver implements ArgumentsResolver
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
            ProvisioningRetryLogsModelImpl provisioningRetryLogsModelImpl = (ProvisioningRetryLogsModelImpl) baseModel;
            long columnBitmask = provisioningRetryLogsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(provisioningRetryLogsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= provisioningRetryLogsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(provisioningRetryLogsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ProvisioningRetryLogsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ProvisioningRetryLogsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ProvisioningRetryLogsModelImpl provisioningRetryLogsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = provisioningRetryLogsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = provisioningRetryLogsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}