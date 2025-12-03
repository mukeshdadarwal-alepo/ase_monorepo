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

import com.alepo.se.crm.subscriber.exception.NoSuchDunningNotificationLogsException;
import com.alepo.se.crm.subscriber.model.DunningNotificationLogs;
import com.alepo.se.crm.subscriber.model.DunningNotificationLogsTable;
import com.alepo.se.crm.subscriber.model.impl.DunningNotificationLogsImpl;
import com.alepo.se.crm.subscriber.model.impl.DunningNotificationLogsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.DunningNotificationLogsPersistence;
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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the dunning notification logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {DunningNotificationLogsPersistence.class, BasePersistence.class})
public class DunningNotificationLogsPersistenceImpl extends BasePersistenceImpl<DunningNotificationLogs> implements DunningNotificationLogsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>DunningNotificationLogsUtil</code> to access the dunning notification logs
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = DunningNotificationLogsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the dunning notification logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the dunning notification logses where companyId = &#63;.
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
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of matching dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the dunning notification logses where companyId =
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
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the dunning notification logses where companyId =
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
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<DunningNotificationLogs> orderByComparator, boolean useFinderCache)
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
        List<DunningNotificationLogs> list = null;
        if (useFinderCache)
        {
            list = (List<DunningNotificationLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (DunningNotificationLogs dunningNotificationLogs : list)
                {
                    if (companyId != dunningNotificationLogs.getCompanyId())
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
            sb.append(_SQL_SELECT_DUNNINGNOTIFICATIONLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(DunningNotificationLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<DunningNotificationLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a matching dunning notification
     *             logs could not be found
     */
    @Override
    public DunningNotificationLogs findByCompanyId_First(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws NoSuchDunningNotificationLogsException
    {
        DunningNotificationLogs dunningNotificationLogs = fetchByCompanyId_First(companyId, orderByComparator);
        if (dunningNotificationLogs != null)
        {
            return dunningNotificationLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDunningNotificationLogsException(sb.toString());
    }


    /**
     * Returns the first dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dunning notification logs, or <code>null</code> if a
     *         matching dunning notification logs could not be found
     */
    @Override
    public DunningNotificationLogs fetchByCompanyId_First(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        List<DunningNotificationLogs> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a matching dunning notification
     *             logs could not be found
     */
    @Override
    public DunningNotificationLogs findByCompanyId_Last(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
            throws NoSuchDunningNotificationLogsException
    {
        DunningNotificationLogs dunningNotificationLogs = fetchByCompanyId_Last(companyId, orderByComparator);
        if (dunningNotificationLogs != null)
        {
            return dunningNotificationLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDunningNotificationLogsException(sb.toString());
    }


    /**
     * Returns the last dunning notification logs in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dunning notification logs, or <code>null</code> if a
     *         matching dunning notification logs could not be found
     */
    @Override
    public DunningNotificationLogs fetchByCompanyId_Last(long companyId, OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<DunningNotificationLogs> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the dunning notification logses before and after the current dunning
     * notification logs in the ordered set where companyId = &#63;.
     *
     * @param notificationLogIndex the primary key of the current dunning notification
     *            logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    @Override
    public DunningNotificationLogs[] findByCompanyId_PrevAndNext(long notificationLogIndex, long companyId,
            OrderByComparator<DunningNotificationLogs> orderByComparator) throws NoSuchDunningNotificationLogsException
    {
        DunningNotificationLogs dunningNotificationLogs = findByPrimaryKey(notificationLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            DunningNotificationLogs[] array = new DunningNotificationLogsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, dunningNotificationLogs, companyId, orderByComparator, true);
            array[1] = dunningNotificationLogs;
            array[2] = getByCompanyId_PrevAndNext(session, dunningNotificationLogs, companyId, orderByComparator, false);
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


    protected DunningNotificationLogs getByCompanyId_PrevAndNext(Session session, DunningNotificationLogs dunningNotificationLogs, long companyId,
            OrderByComparator<DunningNotificationLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_DUNNINGNOTIFICATIONLOGS_WHERE);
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
            sb.append(DunningNotificationLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(dunningNotificationLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<DunningNotificationLogs> list = query.list();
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
     * Removes all the dunning notification logses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (DunningNotificationLogs dunningNotificationLogs : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(dunningNotificationLogs);
        }
    }


    /**
     * Returns the number of dunning notification logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dunning notification logses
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
            sb.append(_SQL_COUNT_DUNNINGNOTIFICATIONLOGS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "dunningNotificationLogs.companyId = ?";


    public DunningNotificationLogsPersistenceImpl()
    {
        setModelClass(DunningNotificationLogs.class);
        setModelImplClass(DunningNotificationLogsImpl.class);
        setModelPKClass(long.class);
        setTable(DunningNotificationLogsTable.INSTANCE);
    }


    /**
     * Caches the dunning notification logs in the entity cache if it is enabled.
     *
     * @param dunningNotificationLogs the dunning notification logs
     */
    @Override
    public void cacheResult(DunningNotificationLogs dunningNotificationLogs)
    {
        dummyEntityCache.putResult(DunningNotificationLogsImpl.class, dunningNotificationLogs.getPrimaryKey(), dunningNotificationLogs);
    }


    /**
     * Caches the dunning notification logses in the entity cache if it is enabled.
     *
     * @param dunningNotificationLogses the dunning notification logses
     */
    @Override
    public void cacheResult(List<DunningNotificationLogs> dunningNotificationLogses)
    {
        for (DunningNotificationLogs dunningNotificationLogs : dunningNotificationLogses)
        {
            if (dummyEntityCache.getResult(DunningNotificationLogsImpl.class, dunningNotificationLogs.getPrimaryKey()) == null)
            {
                cacheResult(dunningNotificationLogs);
            }
        }
    }


    /**
     * Clears the cache for all dunning notification logses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(DunningNotificationLogsImpl.class);
        dummyFinderCache.clearCache(DunningNotificationLogsImpl.class);
    }


    /**
     * Clears the cache for the dunning notification logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(DunningNotificationLogs dunningNotificationLogs)
    {
        dummyEntityCache.removeResult(DunningNotificationLogsImpl.class, dunningNotificationLogs);
    }


    @Override
    public void clearCache(List<DunningNotificationLogs> dunningNotificationLogses)
    {
        for (DunningNotificationLogs dunningNotificationLogs : dunningNotificationLogses)
        {
            dummyEntityCache.removeResult(DunningNotificationLogsImpl.class, dunningNotificationLogs);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(DunningNotificationLogsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(DunningNotificationLogsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new dunning notification logs with the primary key. Does not add the
     * dunning notification logs to the database.
     *
     * @param notificationLogIndex the primary key for the new dunning notification logs
     * @return the new dunning notification logs
     */
    @Override
    public DunningNotificationLogs create(long notificationLogIndex)
    {
        DunningNotificationLogs dunningNotificationLogs = new DunningNotificationLogsImpl();
        dunningNotificationLogs.setNew(true);
        dunningNotificationLogs.setPrimaryKey(notificationLogIndex);
        dunningNotificationLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dunningNotificationLogs;
    }


    /**
     * Removes the dunning notification logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs that was removed
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    @Override
    public DunningNotificationLogs remove(long notificationLogIndex) throws NoSuchDunningNotificationLogsException
    {
        return remove((Serializable) notificationLogIndex);
    }


    /**
     * Removes the dunning notification logs with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the dunning notification logs
     * @return the dunning notification logs that was removed
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    @Override
    public DunningNotificationLogs remove(Serializable primaryKey) throws NoSuchDunningNotificationLogsException
    {
        Session session = null;
        try
        {
            session = openSession();
            DunningNotificationLogs dunningNotificationLogs = (DunningNotificationLogs) session.get(DunningNotificationLogsImpl.class, primaryKey);
            if (dunningNotificationLogs == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchDunningNotificationLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(dunningNotificationLogs);
        }
        catch (NoSuchDunningNotificationLogsException noSuchEntityException)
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
    protected DunningNotificationLogs removeImpl(DunningNotificationLogs dunningNotificationLogs)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(dunningNotificationLogs))
            {
                dunningNotificationLogs = (DunningNotificationLogs) session.get(DunningNotificationLogsImpl.class,
                        dunningNotificationLogs.getPrimaryKeyObj());
            }
            if (dunningNotificationLogs != null)
            {
                session.delete(dunningNotificationLogs);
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
        if (dunningNotificationLogs != null)
        {
            clearCache(dunningNotificationLogs);
        }
        return dunningNotificationLogs;
    }


    @Override
    public DunningNotificationLogs updateImpl(DunningNotificationLogs dunningNotificationLogs)
    {
        boolean isNew = dunningNotificationLogs.isNew();
        if (!(dunningNotificationLogs instanceof DunningNotificationLogsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(dunningNotificationLogs.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(dunningNotificationLogs);
                throw new IllegalArgumentException("Implement ModelWrapper in dunningNotificationLogs proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom DunningNotificationLogs implementation " + dunningNotificationLogs.getClass());
        }
        DunningNotificationLogsModelImpl dunningNotificationLogsModelImpl = (DunningNotificationLogsModelImpl) dunningNotificationLogs;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(dunningNotificationLogs);
            }
            else
            {
                dunningNotificationLogs = (DunningNotificationLogs) session.merge(dunningNotificationLogs);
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
        dummyEntityCache.putResult(DunningNotificationLogsImpl.class, dunningNotificationLogsModelImpl, false, true);
        if (isNew)
        {
            dunningNotificationLogs.setNew(false);
        }
        dunningNotificationLogs.resetOriginalValues();
        return dunningNotificationLogs;
    }


    /**
     * Returns the dunning notification logs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the dunning notification logs
     * @return the dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    @Override
    public DunningNotificationLogs findByPrimaryKey(Serializable primaryKey) throws NoSuchDunningNotificationLogsException
    {
        DunningNotificationLogs dunningNotificationLogs = fetchByPrimaryKey(primaryKey);
        if (dunningNotificationLogs == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchDunningNotificationLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return dunningNotificationLogs;
    }


    /**
     * Returns the dunning notification logs with the primary key or throws a
     * <code>NoSuchDunningNotificationLogsException</code> if it could not be found.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs
     * @throws NoSuchDunningNotificationLogsException if a dunning notification logs with
     *             the primary key could not be found
     */
    @Override
    public DunningNotificationLogs findByPrimaryKey(long notificationLogIndex) throws NoSuchDunningNotificationLogsException
    {
        return findByPrimaryKey((Serializable) notificationLogIndex);
    }


    /**
     * Returns the dunning notification logs with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param notificationLogIndex the primary key of the dunning notification logs
     * @return the dunning notification logs, or <code>null</code> if a dunning
     *         notification logs with the primary key could not be found
     */
    @Override
    public DunningNotificationLogs fetchByPrimaryKey(long notificationLogIndex)
    {
        return fetchByPrimaryKey((Serializable) notificationLogIndex);
    }


    /**
     * Returns all the dunning notification logses.
     *
     * @return the dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the dunning notification logses.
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
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @return the range of dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the dunning notification logses.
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
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findAll(int start, int end, OrderByComparator<DunningNotificationLogs> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the dunning notification logses.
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
     * <code>DunningNotificationLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dunning notification logses
     * @param end the upper bound of the range of dunning notification logses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dunning notification logses
     */
    @Override
    public List<DunningNotificationLogs> findAll(int start, int end, OrderByComparator<DunningNotificationLogs> orderByComparator,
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
        List<DunningNotificationLogs> list = null;
        if (useFinderCache)
        {
            list = (List<DunningNotificationLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_DUNNINGNOTIFICATIONLOGS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_DUNNINGNOTIFICATIONLOGS;
                sql = sql.concat(DunningNotificationLogsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<DunningNotificationLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the dunning notification logses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (DunningNotificationLogs dunningNotificationLogs : findAll())
        {
            remove(dunningNotificationLogs);
        }
    }


    /**
     * Returns the number of dunning notification logses.
     *
     * @return the number of dunning notification logses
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
                Query query = session.createQuery(_SQL_COUNT_DUNNINGNOTIFICATIONLOGS);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "notificationLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_DUNNINGNOTIFICATIONLOGS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return DunningNotificationLogsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the dunning notification logs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new DunningNotificationLogsModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(DunningNotificationLogsImpl.class.getName());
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
    private static final String _SQL_SELECT_DUNNINGNOTIFICATIONLOGS = "SELECT dunningNotificationLogs FROM DunningNotificationLogs dunningNotificationLogs";
    private static final String _SQL_SELECT_DUNNINGNOTIFICATIONLOGS_WHERE = "SELECT dunningNotificationLogs FROM DunningNotificationLogs dunningNotificationLogs WHERE ";
    private static final String _SQL_COUNT_DUNNINGNOTIFICATIONLOGS = "SELECT COUNT(dunningNotificationLogs) FROM DunningNotificationLogs dunningNotificationLogs";
    private static final String _SQL_COUNT_DUNNINGNOTIFICATIONLOGS_WHERE = "SELECT COUNT(dunningNotificationLogs) FROM DunningNotificationLogs dunningNotificationLogs WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "dunningNotificationLogs.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No DunningNotificationLogs exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No DunningNotificationLogs exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(DunningNotificationLogsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class DunningNotificationLogsModelArgumentsResolver implements ArgumentsResolver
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
            DunningNotificationLogsModelImpl dunningNotificationLogsModelImpl = (DunningNotificationLogsModelImpl) baseModel;
            long columnBitmask = dunningNotificationLogsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(dunningNotificationLogsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= dunningNotificationLogsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(dunningNotificationLogsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return DunningNotificationLogsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return DunningNotificationLogsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(DunningNotificationLogsModelImpl dunningNotificationLogsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = dunningNotificationLogsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = dunningNotificationLogsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}