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

import com.alepo.se.crm.subscriber.exception.NoSuchUserBankLogException;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.model.UserBankLogTable;
import com.alepo.se.crm.subscriber.model.impl.UserBankLogImpl;
import com.alepo.se.crm.subscriber.model.impl.UserBankLogModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.UserBankLogPersistence;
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
 * The persistence implementation for the user bank log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {UserBankLogPersistence.class, BasePersistence.class})
public class UserBankLogPersistenceImpl extends BasePersistenceImpl<UserBankLog> implements UserBankLogPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>UserBankLogUtil</code> to access the user bank log persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = UserBankLogImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the user bank logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching user bank logs
     */
    @Override
    public List<UserBankLog> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user bank logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @return the range of matching user bank logs
     */
    @Override
    public List<UserBankLog> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the user bank logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching user bank logs
     */
    @Override
    public List<UserBankLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserBankLog> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user bank logs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching user bank logs
     */
    @Override
    public List<UserBankLog> findByCompanyId(long companyId, int start, int end, OrderByComparator<UserBankLog> orderByComparator,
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
        List<UserBankLog> list = null;
        if (useFinderCache)
        {
            list = (List<UserBankLog>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (UserBankLog userBankLog : list)
                {
                    if (companyId != userBankLog.getCompanyId())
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
            sb.append(_SQL_SELECT_USERBANKLOG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(UserBankLogModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<UserBankLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user bank log
     * @throws NoSuchUserBankLogException if a matching user bank log could not be found
     */
    @Override
    public UserBankLog findByCompanyId_First(long companyId, OrderByComparator<UserBankLog> orderByComparator) throws NoSuchUserBankLogException
    {
        UserBankLog userBankLog = fetchByCompanyId_First(companyId, orderByComparator);
        if (userBankLog != null)
        {
            return userBankLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUserBankLogException(sb.toString());
    }


    /**
     * Returns the first user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching user bank log, or <code>null</code> if a matching user
     *         bank log could not be found
     */
    @Override
    public UserBankLog fetchByCompanyId_First(long companyId, OrderByComparator<UserBankLog> orderByComparator)
    {
        List<UserBankLog> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user bank log
     * @throws NoSuchUserBankLogException if a matching user bank log could not be found
     */
    @Override
    public UserBankLog findByCompanyId_Last(long companyId, OrderByComparator<UserBankLog> orderByComparator) throws NoSuchUserBankLogException
    {
        UserBankLog userBankLog = fetchByCompanyId_Last(companyId, orderByComparator);
        if (userBankLog != null)
        {
            return userBankLog;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchUserBankLogException(sb.toString());
    }


    /**
     * Returns the last user bank log in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching user bank log, or <code>null</code> if a matching user
     *         bank log could not be found
     */
    @Override
    public UserBankLog fetchByCompanyId_Last(long companyId, OrderByComparator<UserBankLog> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<UserBankLog> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the user bank logs before and after the current user bank log in the
     * ordered set where companyId = &#63;.
     *
     * @param userBanklogIndex the primary key of the current user bank log
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next user bank log
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    @Override
    public UserBankLog[] findByCompanyId_PrevAndNext(long userBanklogIndex, long companyId, OrderByComparator<UserBankLog> orderByComparator)
            throws NoSuchUserBankLogException
    {
        UserBankLog userBankLog = findByPrimaryKey(userBanklogIndex);
        Session session = null;
        try
        {
            session = openSession();
            UserBankLog[] array = new UserBankLogImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, userBankLog, companyId, orderByComparator, true);
            array[1] = userBankLog;
            array[2] = getByCompanyId_PrevAndNext(session, userBankLog, companyId, orderByComparator, false);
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


    protected UserBankLog getByCompanyId_PrevAndNext(Session session, UserBankLog userBankLog, long companyId,
            OrderByComparator<UserBankLog> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_USERBANKLOG_WHERE);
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
            sb.append(UserBankLogModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(userBankLog))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<UserBankLog> list = query.list();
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
     * Removes all the user bank logs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (UserBankLog userBankLog : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(userBankLog);
        }
    }


    /**
     * Returns the number of user bank logs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching user bank logs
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
            sb.append(_SQL_COUNT_USERBANKLOG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "userBankLog.companyId = ?";


    public UserBankLogPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("userBanklogIndex", "UserBanklogIndex");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("type", "Type");
        dbColumnNames.put("creator", "Creator");
        dbColumnNames.put("remark", "Remark");
        dbColumnNames.put("bankTypeIndex", "BankTypeIndex");
        dbColumnNames.put("transactionValue", "TransactionValue");
        dbColumnNames.put("operationsEventIndex", "OperationsEventIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(UserBankLog.class);
        setModelImplClass(UserBankLogImpl.class);
        setModelPKClass(long.class);
        setTable(UserBankLogTable.INSTANCE);
    }


    /**
     * Caches the user bank log in the entity cache if it is enabled.
     *
     * @param userBankLog the user bank log
     */
    @Override
    public void cacheResult(UserBankLog userBankLog)
    {
        dummyEntityCache.putResult(UserBankLogImpl.class, userBankLog.getPrimaryKey(), userBankLog);
    }


    /**
     * Caches the user bank logs in the entity cache if it is enabled.
     *
     * @param userBankLogs the user bank logs
     */
    @Override
    public void cacheResult(List<UserBankLog> userBankLogs)
    {
        for (UserBankLog userBankLog : userBankLogs)
        {
            if (dummyEntityCache.getResult(UserBankLogImpl.class, userBankLog.getPrimaryKey()) == null)
            {
                cacheResult(userBankLog);
            }
        }
    }


    /**
     * Clears the cache for all user bank logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(UserBankLogImpl.class);
        dummyFinderCache.clearCache(UserBankLogImpl.class);
    }


    /**
     * Clears the cache for the user bank log.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(UserBankLog userBankLog)
    {
        dummyEntityCache.removeResult(UserBankLogImpl.class, userBankLog);
    }


    @Override
    public void clearCache(List<UserBankLog> userBankLogs)
    {
        for (UserBankLog userBankLog : userBankLogs)
        {
            dummyEntityCache.removeResult(UserBankLogImpl.class, userBankLog);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(UserBankLogImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(UserBankLogImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new user bank log with the primary key. Does not add the user bank log to
     * the database.
     *
     * @param userBanklogIndex the primary key for the new user bank log
     * @return the new user bank log
     */
    @Override
    public UserBankLog create(long userBanklogIndex)
    {
        UserBankLog userBankLog = new UserBankLogImpl();
        userBankLog.setNew(true);
        userBankLog.setPrimaryKey(userBanklogIndex);
        userBankLog.setCompanyId(CompanyThreadLocal.getCompanyId());
        return userBankLog;
    }


    /**
     * Removes the user bank log with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log that was removed
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    @Override
    public UserBankLog remove(long userBanklogIndex) throws NoSuchUserBankLogException
    {
        return remove((Serializable) userBanklogIndex);
    }


    /**
     * Removes the user bank log with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the user bank log
     * @return the user bank log that was removed
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    @Override
    public UserBankLog remove(Serializable primaryKey) throws NoSuchUserBankLogException
    {
        Session session = null;
        try
        {
            session = openSession();
            UserBankLog userBankLog = (UserBankLog) session.get(UserBankLogImpl.class, primaryKey);
            if (userBankLog == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchUserBankLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(userBankLog);
        }
        catch (NoSuchUserBankLogException noSuchEntityException)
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
    protected UserBankLog removeImpl(UserBankLog userBankLog)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(userBankLog))
            {
                userBankLog = (UserBankLog) session.get(UserBankLogImpl.class, userBankLog.getPrimaryKeyObj());
            }
            if (userBankLog != null)
            {
                session.delete(userBankLog);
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
        if (userBankLog != null)
        {
            clearCache(userBankLog);
        }
        return userBankLog;
    }


    @Override
    public UserBankLog updateImpl(UserBankLog userBankLog)
    {
        boolean isNew = userBankLog.isNew();
        if (!(userBankLog instanceof UserBankLogModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(userBankLog.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(userBankLog);
                throw new IllegalArgumentException("Implement ModelWrapper in userBankLog proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom UserBankLog implementation " + userBankLog.getClass());
        }
        UserBankLogModelImpl userBankLogModelImpl = (UserBankLogModelImpl) userBankLog;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(userBankLog);
            }
            else
            {
                userBankLog = (UserBankLog) session.merge(userBankLog);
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
        dummyEntityCache.putResult(UserBankLogImpl.class, userBankLogModelImpl, false, true);
        if (isNew)
        {
            userBankLog.setNew(false);
        }
        userBankLog.resetOriginalValues();
        return userBankLog;
    }


    /**
     * Returns the user bank log with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the user bank log
     * @return the user bank log
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    @Override
    public UserBankLog findByPrimaryKey(Serializable primaryKey) throws NoSuchUserBankLogException
    {
        UserBankLog userBankLog = fetchByPrimaryKey(primaryKey);
        if (userBankLog == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchUserBankLogException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return userBankLog;
    }


    /**
     * Returns the user bank log with the primary key or throws a
     * <code>NoSuchUserBankLogException</code> if it could not be found.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log
     * @throws NoSuchUserBankLogException if a user bank log with the primary key could
     *             not be found
     */
    @Override
    public UserBankLog findByPrimaryKey(long userBanklogIndex) throws NoSuchUserBankLogException
    {
        return findByPrimaryKey((Serializable) userBanklogIndex);
    }


    /**
     * Returns the user bank log with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param userBanklogIndex the primary key of the user bank log
     * @return the user bank log, or <code>null</code> if a user bank log with the primary
     *         key could not be found
     */
    @Override
    public UserBankLog fetchByPrimaryKey(long userBanklogIndex)
    {
        return fetchByPrimaryKey((Serializable) userBanklogIndex);
    }


    /**
     * Returns all the user bank logs.
     *
     * @return the user bank logs
     */
    @Override
    public List<UserBankLog> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the user bank logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @return the range of user bank logs
     */
    @Override
    public List<UserBankLog> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the user bank logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of user bank logs
     */
    @Override
    public List<UserBankLog> findAll(int start, int end, OrderByComparator<UserBankLog> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the user bank logs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>UserBankLogModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of user bank logs
     * @param end the upper bound of the range of user bank logs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of user bank logs
     */
    @Override
    public List<UserBankLog> findAll(int start, int end, OrderByComparator<UserBankLog> orderByComparator, boolean useFinderCache)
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
        List<UserBankLog> list = null;
        if (useFinderCache)
        {
            list = (List<UserBankLog>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_USERBANKLOG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_USERBANKLOG;
                sql = sql.concat(UserBankLogModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<UserBankLog>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the user bank logs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (UserBankLog userBankLog : findAll())
        {
            remove(userBankLog);
        }
    }


    /**
     * Returns the number of user bank logs.
     *
     * @return the number of user bank logs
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
                Query query = session.createQuery(_SQL_COUNT_USERBANKLOG);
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
        return "UserBanklogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_USERBANKLOG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return UserBankLogModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the user bank log persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new UserBankLogModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(UserBankLogImpl.class.getName());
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
    private static final String _SQL_SELECT_USERBANKLOG = "SELECT userBankLog FROM UserBankLog userBankLog";
    private static final String _SQL_SELECT_USERBANKLOG_WHERE = "SELECT userBankLog FROM UserBankLog userBankLog WHERE ";
    private static final String _SQL_COUNT_USERBANKLOG = "SELECT COUNT(userBankLog) FROM UserBankLog userBankLog";
    private static final String _SQL_COUNT_USERBANKLOG_WHERE = "SELECT COUNT(userBankLog) FROM UserBankLog userBankLog WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "userBankLog.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No UserBankLog exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No UserBankLog exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(UserBankLogPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"userBanklogIndex", "createDate", "userIndex", "type",
            "creator", "remark", "bankTypeIndex", "transactionValue", "operationsEventIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class UserBankLogModelArgumentsResolver implements ArgumentsResolver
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
            UserBankLogModelImpl userBankLogModelImpl = (UserBankLogModelImpl) baseModel;
            long columnBitmask = userBankLogModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(userBankLogModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= userBankLogModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(userBankLogModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return UserBankLogImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return UserBankLogTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(UserBankLogModelImpl userBankLogModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = userBankLogModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = userBankLogModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}