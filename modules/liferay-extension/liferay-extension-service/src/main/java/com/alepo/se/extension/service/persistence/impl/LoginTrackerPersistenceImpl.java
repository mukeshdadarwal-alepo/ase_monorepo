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
package com.alepo.se.extension.service.persistence.impl;

import com.alepo.se.extension.exception.NoSuchLoginTrackerException;
import com.alepo.se.extension.model.LoginTracker;
import com.alepo.se.extension.model.LoginTrackerTable;
import com.alepo.se.extension.model.impl.LoginTrackerImpl;
import com.alepo.se.extension.model.impl.LoginTrackerModelImpl;
import com.alepo.se.extension.service.persistence.LoginTrackerPersistence;
import com.alepo.se.extension.service.persistence.impl.constants.liferayextensionPersistenceConstants;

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
 * The persistence implementation for the login tracker service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {LoginTrackerPersistence.class, BasePersistence.class})
public class LoginTrackerPersistenceImpl extends BasePersistenceImpl<LoginTracker> implements LoginTrackerPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>LoginTrackerUtil</code> to access the login tracker persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = LoginTrackerImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the login trackers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching login trackers
     */
    @Override
    public List<LoginTracker> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of matching login trackers
     */
    @Override
    public List<LoginTracker> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching login trackers
     */
    @Override
    public List<LoginTracker> findByCompanyId(long companyId, int start, int end, OrderByComparator<LoginTracker> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the login trackers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching login trackers
     */
    @Override
    public List<LoginTracker> findByCompanyId(long companyId, int start, int end, OrderByComparator<LoginTracker> orderByComparator,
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
        List<LoginTracker> list = null;
        if (useFinderCache)
        {
            list = (List<LoginTracker>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (LoginTracker loginTracker : list)
                {
                    if (companyId != loginTracker.getCompanyId())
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
            sb.append(_SQL_SELECT_LOGINTRACKER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(LoginTrackerModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<LoginTracker>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching login tracker
     * @throws NoSuchLoginTrackerException if a matching login tracker could not be found
     */
    @Override
    public LoginTracker findByCompanyId_First(long companyId, OrderByComparator<LoginTracker> orderByComparator) throws NoSuchLoginTrackerException
    {
        LoginTracker loginTracker = fetchByCompanyId_First(companyId, orderByComparator);
        if (loginTracker != null)
        {
            return loginTracker;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLoginTrackerException(sb.toString());
    }


    /**
     * Returns the first login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching login tracker, or <code>null</code> if a matching login
     *         tracker could not be found
     */
    @Override
    public LoginTracker fetchByCompanyId_First(long companyId, OrderByComparator<LoginTracker> orderByComparator)
    {
        List<LoginTracker> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching login tracker
     * @throws NoSuchLoginTrackerException if a matching login tracker could not be found
     */
    @Override
    public LoginTracker findByCompanyId_Last(long companyId, OrderByComparator<LoginTracker> orderByComparator) throws NoSuchLoginTrackerException
    {
        LoginTracker loginTracker = fetchByCompanyId_Last(companyId, orderByComparator);
        if (loginTracker != null)
        {
            return loginTracker;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLoginTrackerException(sb.toString());
    }


    /**
     * Returns the last login tracker in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching login tracker, or <code>null</code> if a matching login
     *         tracker could not be found
     */
    @Override
    public LoginTracker fetchByCompanyId_Last(long companyId, OrderByComparator<LoginTracker> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<LoginTracker> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the login trackers before and after the current login tracker in the
     * ordered set where companyId = &#63;.
     *
     * @param loginTrackerIndex the primary key of the current login tracker
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    @Override
    public LoginTracker[] findByCompanyId_PrevAndNext(long loginTrackerIndex, long companyId, OrderByComparator<LoginTracker> orderByComparator)
            throws NoSuchLoginTrackerException
    {
        LoginTracker loginTracker = findByPrimaryKey(loginTrackerIndex);
        Session session = null;
        try
        {
            session = openSession();
            LoginTracker[] array = new LoginTrackerImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, loginTracker, companyId, orderByComparator, true);
            array[1] = loginTracker;
            array[2] = getByCompanyId_PrevAndNext(session, loginTracker, companyId, orderByComparator, false);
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


    protected LoginTracker getByCompanyId_PrevAndNext(Session session, LoginTracker loginTracker, long companyId,
            OrderByComparator<LoginTracker> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_LOGINTRACKER_WHERE);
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
            sb.append(LoginTrackerModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(loginTracker))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<LoginTracker> list = query.list();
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
     * Removes all the login trackers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (LoginTracker loginTracker : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(loginTracker);
        }
    }


    /**
     * Returns the number of login trackers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching login trackers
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
            sb.append(_SQL_COUNT_LOGINTRACKER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "loginTracker.companyId = ?";


    public LoginTrackerPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("loginTrackerIndex", "LoginTrackerIndex");
        dbColumnNames.put("eventDate", "EventDate");
        dbColumnNames.put("userId", "UserId");
        dbColumnNames.put("host", "Host");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("comments", "Comments");
        setDBColumnNames(dbColumnNames);
        setModelClass(LoginTracker.class);
        setModelImplClass(LoginTrackerImpl.class);
        setModelPKClass(long.class);
        setTable(LoginTrackerTable.INSTANCE);
    }


    /**
     * Caches the login tracker in the entity cache if it is enabled.
     *
     * @param loginTracker the login tracker
     */
    @Override
    public void cacheResult(LoginTracker loginTracker)
    {
        dummyEntityCache.putResult(LoginTrackerImpl.class, loginTracker.getPrimaryKey(), loginTracker);
    }


    /**
     * Caches the login trackers in the entity cache if it is enabled.
     *
     * @param loginTrackers the login trackers
     */
    @Override
    public void cacheResult(List<LoginTracker> loginTrackers)
    {
        for (LoginTracker loginTracker : loginTrackers)
        {
            if (dummyEntityCache.getResult(LoginTrackerImpl.class, loginTracker.getPrimaryKey()) == null)
            {
                cacheResult(loginTracker);
            }
        }
    }


    /**
     * Clears the cache for all login trackers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(LoginTrackerImpl.class);
        dummyFinderCache.clearCache(LoginTrackerImpl.class);
    }


    /**
     * Clears the cache for the login tracker.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(LoginTracker loginTracker)
    {
        dummyEntityCache.removeResult(LoginTrackerImpl.class, loginTracker);
    }


    @Override
    public void clearCache(List<LoginTracker> loginTrackers)
    {
        for (LoginTracker loginTracker : loginTrackers)
        {
            dummyEntityCache.removeResult(LoginTrackerImpl.class, loginTracker);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(LoginTrackerImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(LoginTrackerImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new login tracker with the primary key. Does not add the login tracker to
     * the database.
     *
     * @param loginTrackerIndex the primary key for the new login tracker
     * @return the new login tracker
     */
    @Override
    public LoginTracker create(long loginTrackerIndex)
    {
        LoginTracker loginTracker = new LoginTrackerImpl();
        loginTracker.setNew(true);
        loginTracker.setPrimaryKey(loginTrackerIndex);
        loginTracker.setCompanyId(CompanyThreadLocal.getCompanyId());
        return loginTracker;
    }


    /**
     * Removes the login tracker with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker that was removed
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    @Override
    public LoginTracker remove(long loginTrackerIndex) throws NoSuchLoginTrackerException
    {
        return remove((Serializable) loginTrackerIndex);
    }


    /**
     * Removes the login tracker with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the login tracker
     * @return the login tracker that was removed
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    @Override
    public LoginTracker remove(Serializable primaryKey) throws NoSuchLoginTrackerException
    {
        Session session = null;
        try
        {
            session = openSession();
            LoginTracker loginTracker = (LoginTracker) session.get(LoginTrackerImpl.class, primaryKey);
            if (loginTracker == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchLoginTrackerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(loginTracker);
        }
        catch (NoSuchLoginTrackerException noSuchEntityException)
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
    protected LoginTracker removeImpl(LoginTracker loginTracker)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(loginTracker))
            {
                loginTracker = (LoginTracker) session.get(LoginTrackerImpl.class, loginTracker.getPrimaryKeyObj());
            }
            if (loginTracker != null)
            {
                session.delete(loginTracker);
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
        if (loginTracker != null)
        {
            clearCache(loginTracker);
        }
        return loginTracker;
    }


    @Override
    public LoginTracker updateImpl(LoginTracker loginTracker)
    {
        boolean isNew = loginTracker.isNew();
        if (!(loginTracker instanceof LoginTrackerModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(loginTracker.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(loginTracker);
                throw new IllegalArgumentException("Implement ModelWrapper in loginTracker proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom LoginTracker implementation " + loginTracker.getClass());
        }
        LoginTrackerModelImpl loginTrackerModelImpl = (LoginTrackerModelImpl) loginTracker;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(loginTracker);
            }
            else
            {
                loginTracker = (LoginTracker) session.merge(loginTracker);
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
        dummyEntityCache.putResult(LoginTrackerImpl.class, loginTrackerModelImpl, false, true);
        if (isNew)
        {
            loginTracker.setNew(false);
        }
        loginTracker.resetOriginalValues();
        return loginTracker;
    }


    /**
     * Returns the login tracker with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the login tracker
     * @return the login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    @Override
    public LoginTracker findByPrimaryKey(Serializable primaryKey) throws NoSuchLoginTrackerException
    {
        LoginTracker loginTracker = fetchByPrimaryKey(primaryKey);
        if (loginTracker == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchLoginTrackerException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return loginTracker;
    }


    /**
     * Returns the login tracker with the primary key or throws a
     * <code>NoSuchLoginTrackerException</code> if it could not be found.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker
     * @throws NoSuchLoginTrackerException if a login tracker with the primary key could
     *             not be found
     */
    @Override
    public LoginTracker findByPrimaryKey(long loginTrackerIndex) throws NoSuchLoginTrackerException
    {
        return findByPrimaryKey((Serializable) loginTrackerIndex);
    }


    /**
     * Returns the login tracker with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param loginTrackerIndex the primary key of the login tracker
     * @return the login tracker, or <code>null</code> if a login tracker with the primary
     *         key could not be found
     */
    @Override
    public LoginTracker fetchByPrimaryKey(long loginTrackerIndex)
    {
        return fetchByPrimaryKey((Serializable) loginTrackerIndex);
    }


    /**
     * Returns all the login trackers.
     *
     * @return the login trackers
     */
    @Override
    public List<LoginTracker> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @return the range of login trackers
     */
    @Override
    public List<LoginTracker> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of login trackers
     */
    @Override
    public List<LoginTracker> findAll(int start, int end, OrderByComparator<LoginTracker> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the login trackers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LoginTrackerModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of login trackers
     * @param end the upper bound of the range of login trackers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of login trackers
     */
    @Override
    public List<LoginTracker> findAll(int start, int end, OrderByComparator<LoginTracker> orderByComparator, boolean useFinderCache)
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
        List<LoginTracker> list = null;
        if (useFinderCache)
        {
            list = (List<LoginTracker>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_LOGINTRACKER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_LOGINTRACKER;
                sql = sql.concat(LoginTrackerModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<LoginTracker>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the login trackers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (LoginTracker loginTracker : findAll())
        {
            remove(loginTracker);
        }
    }


    /**
     * Returns the number of login trackers.
     *
     * @return the number of login trackers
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
                Query query = session.createQuery(_SQL_COUNT_LOGINTRACKER);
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
        return "LoginTrackerIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_LOGINTRACKER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return LoginTrackerModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the login tracker persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new LoginTrackerModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(LoginTrackerImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = liferayextensionPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_LOGINTRACKER = "SELECT loginTracker FROM LoginTracker loginTracker";
    private static final String _SQL_SELECT_LOGINTRACKER_WHERE = "SELECT loginTracker FROM LoginTracker loginTracker WHERE ";
    private static final String _SQL_COUNT_LOGINTRACKER = "SELECT COUNT(loginTracker) FROM LoginTracker loginTracker";
    private static final String _SQL_COUNT_LOGINTRACKER_WHERE = "SELECT COUNT(loginTracker) FROM LoginTracker loginTracker WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "loginTracker.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No LoginTracker exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No LoginTracker exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(LoginTrackerPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"loginTrackerIndex", "eventDate", "userId", "host", "status", "comments"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class LoginTrackerModelArgumentsResolver implements ArgumentsResolver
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
            LoginTrackerModelImpl loginTrackerModelImpl = (LoginTrackerModelImpl) baseModel;
            long columnBitmask = loginTrackerModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(loginTrackerModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= loginTrackerModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(loginTrackerModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return LoginTrackerImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return LoginTrackerTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(LoginTrackerModelImpl loginTrackerModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = loginTrackerModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = loginTrackerModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}