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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchSystemActionHistoryException;
import com.alepo.se.crm.billing.model.SystemActionHistory;
import com.alepo.se.crm.billing.model.SystemActionHistoryTable;
import com.alepo.se.crm.billing.model.impl.SystemActionHistoryImpl;
import com.alepo.se.crm.billing.model.impl.SystemActionHistoryModelImpl;
import com.alepo.se.crm.billing.service.persistence.SystemActionHistoryPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the system action history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SystemActionHistoryPersistence.class, BasePersistence.class})
public class SystemActionHistoryPersistenceImpl extends BasePersistenceImpl<SystemActionHistory> implements SystemActionHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SystemActionHistoryUtil</code> to access the system action history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SystemActionHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the system action histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching system action histories
     */
    @Override
    public List<SystemActionHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the system action histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @return the range of matching system action histories
     */
    @Override
    public List<SystemActionHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the system action histories where companyId =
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
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching system action histories
     */
    @Override
    public List<SystemActionHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<SystemActionHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the system action histories where companyId =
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
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching system action histories
     */
    @Override
    public List<SystemActionHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<SystemActionHistory> orderByComparator,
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
        List<SystemActionHistory> list = null;
        if (useFinderCache)
        {
            list = (List<SystemActionHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SystemActionHistory systemActionHistory : list)
                {
                    if (companyId != systemActionHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_SYSTEMACTIONHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SystemActionHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SystemActionHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system action history
     * @throws NoSuchSystemActionHistoryException if a matching system action history
     *             could not be found
     */
    @Override
    public SystemActionHistory findByCompanyId_First(long companyId, OrderByComparator<SystemActionHistory> orderByComparator)
            throws NoSuchSystemActionHistoryException
    {
        SystemActionHistory systemActionHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (systemActionHistory != null)
        {
            return systemActionHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSystemActionHistoryException(sb.toString());
    }


    /**
     * Returns the first system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching system action history, or <code>null</code> if a
     *         matching system action history could not be found
     */
    @Override
    public SystemActionHistory fetchByCompanyId_First(long companyId, OrderByComparator<SystemActionHistory> orderByComparator)
    {
        List<SystemActionHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system action history
     * @throws NoSuchSystemActionHistoryException if a matching system action history
     *             could not be found
     */
    @Override
    public SystemActionHistory findByCompanyId_Last(long companyId, OrderByComparator<SystemActionHistory> orderByComparator)
            throws NoSuchSystemActionHistoryException
    {
        SystemActionHistory systemActionHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (systemActionHistory != null)
        {
            return systemActionHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSystemActionHistoryException(sb.toString());
    }


    /**
     * Returns the last system action history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching system action history, or <code>null</code> if a matching
     *         system action history could not be found
     */
    @Override
    public SystemActionHistory fetchByCompanyId_Last(long companyId, OrderByComparator<SystemActionHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SystemActionHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the system action histories before and after the current system action
     * history in the ordered set where companyId = &#63;.
     *
     * @param actionType the primary key of the current system action history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next system action history
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    @Override
    public SystemActionHistory[] findByCompanyId_PrevAndNext(int actionType, long companyId, OrderByComparator<SystemActionHistory> orderByComparator)
            throws NoSuchSystemActionHistoryException
    {
        SystemActionHistory systemActionHistory = findByPrimaryKey(actionType);
        Session session = null;
        try
        {
            session = openSession();
            SystemActionHistory[] array = new SystemActionHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, systemActionHistory, companyId, orderByComparator, true);
            array[1] = systemActionHistory;
            array[2] = getByCompanyId_PrevAndNext(session, systemActionHistory, companyId, orderByComparator, false);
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


    protected SystemActionHistory getByCompanyId_PrevAndNext(Session session, SystemActionHistory systemActionHistory, long companyId,
            OrderByComparator<SystemActionHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SYSTEMACTIONHISTORY_WHERE);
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
            sb.append(SystemActionHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(systemActionHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SystemActionHistory> list = query.list();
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
     * Removes all the system action histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SystemActionHistory systemActionHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(systemActionHistory);
        }
    }


    /**
     * Returns the number of system action histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching system action histories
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
            sb.append(_SQL_COUNT_SYSTEMACTIONHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "systemActionHistory.companyId = ?";


    public SystemActionHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("actionType", "ActionType");
        dbColumnNames.put("actionDate", "ActionDate");
        dbColumnNames.put("startTime", "StartTime");
        dbColumnNames.put("endTime", "EndTime");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("maxBillingErrorAllowed", "MaxBillingErrorAllowed");
        setDBColumnNames(dbColumnNames);
        setModelClass(SystemActionHistory.class);
        setModelImplClass(SystemActionHistoryImpl.class);
        setModelPKClass(int.class);
        setTable(SystemActionHistoryTable.INSTANCE);
    }


    /**
     * Caches the system action history in the entity cache if it is enabled.
     *
     * @param systemActionHistory the system action history
     */
    @Override
    public void cacheResult(SystemActionHistory systemActionHistory)
    {
        dummyEntityCache.putResult(SystemActionHistoryImpl.class, systemActionHistory.getPrimaryKey(), systemActionHistory);
    }


    /**
     * Caches the system action histories in the entity cache if it is enabled.
     *
     * @param systemActionHistories the system action histories
     */
    @Override
    public void cacheResult(List<SystemActionHistory> systemActionHistories)
    {
        for (SystemActionHistory systemActionHistory : systemActionHistories)
        {
            if (dummyEntityCache.getResult(SystemActionHistoryImpl.class, systemActionHistory.getPrimaryKey()) == null)
            {
                cacheResult(systemActionHistory);
            }
        }
    }


    /**
     * Clears the cache for all system action histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SystemActionHistoryImpl.class);
        dummyFinderCache.clearCache(SystemActionHistoryImpl.class);
    }


    /**
     * Clears the cache for the system action history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SystemActionHistory systemActionHistory)
    {
        dummyEntityCache.removeResult(SystemActionHistoryImpl.class, systemActionHistory);
    }


    @Override
    public void clearCache(List<SystemActionHistory> systemActionHistories)
    {
        for (SystemActionHistory systemActionHistory : systemActionHistories)
        {
            dummyEntityCache.removeResult(SystemActionHistoryImpl.class, systemActionHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SystemActionHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SystemActionHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new system action history with the primary key. Does not add the system
     * action history to the database.
     *
     * @param actionType the primary key for the new system action history
     * @return the new system action history
     */
    @Override
    public SystemActionHistory create(int actionType)
    {
        SystemActionHistory systemActionHistory = new SystemActionHistoryImpl();
        systemActionHistory.setNew(true);
        systemActionHistory.setPrimaryKey(actionType);
        systemActionHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return systemActionHistory;
    }


    /**
     * Removes the system action history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history that was removed
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    @Override
    public SystemActionHistory remove(int actionType) throws NoSuchSystemActionHistoryException
    {
        return remove((Serializable) actionType);
    }


    /**
     * Removes the system action history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the system action history
     * @return the system action history that was removed
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    @Override
    public SystemActionHistory remove(Serializable primaryKey) throws NoSuchSystemActionHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            SystemActionHistory systemActionHistory = (SystemActionHistory) session.get(SystemActionHistoryImpl.class, primaryKey);
            if (systemActionHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSystemActionHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(systemActionHistory);
        }
        catch (NoSuchSystemActionHistoryException noSuchEntityException)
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
    protected SystemActionHistory removeImpl(SystemActionHistory systemActionHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(systemActionHistory))
            {
                systemActionHistory = (SystemActionHistory) session.get(SystemActionHistoryImpl.class, systemActionHistory.getPrimaryKeyObj());
            }
            if (systemActionHistory != null)
            {
                session.delete(systemActionHistory);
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
        if (systemActionHistory != null)
        {
            clearCache(systemActionHistory);
        }
        return systemActionHistory;
    }


    @Override
    public SystemActionHistory updateImpl(SystemActionHistory systemActionHistory)
    {
        boolean isNew = systemActionHistory.isNew();
        if (!(systemActionHistory instanceof SystemActionHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(systemActionHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(systemActionHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in systemActionHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SystemActionHistory implementation " + systemActionHistory.getClass());
        }
        SystemActionHistoryModelImpl systemActionHistoryModelImpl = (SystemActionHistoryModelImpl) systemActionHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(systemActionHistory);
            }
            else
            {
                systemActionHistory = (SystemActionHistory) session.merge(systemActionHistory);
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
        dummyEntityCache.putResult(SystemActionHistoryImpl.class, systemActionHistoryModelImpl, false, true);
        if (isNew)
        {
            systemActionHistory.setNew(false);
        }
        systemActionHistory.resetOriginalValues();
        return systemActionHistory;
    }


    /**
     * Returns the system action history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the system action history
     * @return the system action history
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    @Override
    public SystemActionHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchSystemActionHistoryException
    {
        SystemActionHistory systemActionHistory = fetchByPrimaryKey(primaryKey);
        if (systemActionHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSystemActionHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return systemActionHistory;
    }


    /**
     * Returns the system action history with the primary key or throws a
     * <code>NoSuchSystemActionHistoryException</code> if it could not be found.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history
     * @throws NoSuchSystemActionHistoryException if a system action history with the
     *             primary key could not be found
     */
    @Override
    public SystemActionHistory findByPrimaryKey(int actionType) throws NoSuchSystemActionHistoryException
    {
        return findByPrimaryKey((Serializable) actionType);
    }


    /**
     * Returns the system action history with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param actionType the primary key of the system action history
     * @return the system action history, or <code>null</code> if a system action history
     *         with the primary key could not be found
     */
    @Override
    public SystemActionHistory fetchByPrimaryKey(int actionType)
    {
        return fetchByPrimaryKey((Serializable) actionType);
    }


    /**
     * Returns all the system action histories.
     *
     * @return the system action histories
     */
    @Override
    public List<SystemActionHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the system action histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @return the range of system action histories
     */
    @Override
    public List<SystemActionHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the system action histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of system action histories
     */
    @Override
    public List<SystemActionHistory> findAll(int start, int end, OrderByComparator<SystemActionHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the system action histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemActionHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system action histories
     * @param end the upper bound of the range of system action histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of system action histories
     */
    @Override
    public List<SystemActionHistory> findAll(int start, int end, OrderByComparator<SystemActionHistory> orderByComparator, boolean useFinderCache)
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
        List<SystemActionHistory> list = null;
        if (useFinderCache)
        {
            list = (List<SystemActionHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SYSTEMACTIONHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SYSTEMACTIONHISTORY;
                sql = sql.concat(SystemActionHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SystemActionHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the system action histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SystemActionHistory systemActionHistory : findAll())
        {
            remove(systemActionHistory);
        }
    }


    /**
     * Returns the number of system action histories.
     *
     * @return the number of system action histories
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
                Query query = session.createQuery(_SQL_COUNT_SYSTEMACTIONHISTORY);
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
        return "ActionType";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SYSTEMACTIONHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SystemActionHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the system action history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SystemActionHistoryModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(SystemActionHistoryImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_SYSTEMACTIONHISTORY = "SELECT systemActionHistory FROM SystemActionHistory systemActionHistory";
    private static final String _SQL_SELECT_SYSTEMACTIONHISTORY_WHERE = "SELECT systemActionHistory FROM SystemActionHistory systemActionHistory WHERE ";
    private static final String _SQL_COUNT_SYSTEMACTIONHISTORY = "SELECT COUNT(systemActionHistory) FROM SystemActionHistory systemActionHistory";
    private static final String _SQL_COUNT_SYSTEMACTIONHISTORY_WHERE = "SELECT COUNT(systemActionHistory) FROM SystemActionHistory systemActionHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "systemActionHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SystemActionHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SystemActionHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SystemActionHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"actionType", "actionDate", "startTime", "endTime", "status", "maxBillingErrorAllowed"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SystemActionHistoryModelArgumentsResolver implements ArgumentsResolver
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
            SystemActionHistoryModelImpl systemActionHistoryModelImpl = (SystemActionHistoryModelImpl) baseModel;
            long columnBitmask = systemActionHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(systemActionHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= systemActionHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(systemActionHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SystemActionHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SystemActionHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SystemActionHistoryModelImpl systemActionHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = systemActionHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = systemActionHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}