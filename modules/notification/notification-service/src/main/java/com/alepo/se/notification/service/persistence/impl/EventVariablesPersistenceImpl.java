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
package com.alepo.se.notification.service.persistence.impl;

import com.alepo.se.notification.exception.NoSuchEventVariablesException;
import com.alepo.se.notification.model.EventVariables;
import com.alepo.se.notification.model.EventVariablesTable;
import com.alepo.se.notification.model.impl.EventVariablesImpl;
import com.alepo.se.notification.model.impl.EventVariablesModelImpl;
import com.alepo.se.notification.service.persistence.EventVariablesPersistence;
import com.alepo.se.notification.service.persistence.impl.constants.notificationPersistenceConstants;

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
 * The persistence implementation for the event variables service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EventVariablesPersistence.class, BasePersistence.class})
public class EventVariablesPersistenceImpl extends BasePersistenceImpl<EventVariables> implements EventVariablesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EventVariablesUtil</code> to access the event variables persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EventVariablesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the event variableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching event variableses
     */
    @Override
    public List<EventVariables> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the event variableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @return the range of matching event variableses
     */
    @Override
    public List<EventVariables> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the event variableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching event variableses
     */
    @Override
    public List<EventVariables> findByCompanyId(long companyId, int start, int end, OrderByComparator<EventVariables> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the event variableses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching event variableses
     */
    @Override
    public List<EventVariables> findByCompanyId(long companyId, int start, int end, OrderByComparator<EventVariables> orderByComparator,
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
        List<EventVariables> list = null;
        if (useFinderCache)
        {
            list = (List<EventVariables>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (EventVariables eventVariables : list)
                {
                    if (companyId != eventVariables.getCompanyId())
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
            sb.append(_SQL_SELECT_EVENTVARIABLES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(EventVariablesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<EventVariables>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event variables
     * @throws NoSuchEventVariablesException if a matching event variables could not be
     *             found
     */
    @Override
    public EventVariables findByCompanyId_First(long companyId, OrderByComparator<EventVariables> orderByComparator)
            throws NoSuchEventVariablesException
    {
        EventVariables eventVariables = fetchByCompanyId_First(companyId, orderByComparator);
        if (eventVariables != null)
        {
            return eventVariables;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEventVariablesException(sb.toString());
    }


    /**
     * Returns the first event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching event variables, or <code>null</code> if a matching
     *         event variables could not be found
     */
    @Override
    public EventVariables fetchByCompanyId_First(long companyId, OrderByComparator<EventVariables> orderByComparator)
    {
        List<EventVariables> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event variables
     * @throws NoSuchEventVariablesException if a matching event variables could not be
     *             found
     */
    @Override
    public EventVariables findByCompanyId_Last(long companyId, OrderByComparator<EventVariables> orderByComparator)
            throws NoSuchEventVariablesException
    {
        EventVariables eventVariables = fetchByCompanyId_Last(companyId, orderByComparator);
        if (eventVariables != null)
        {
            return eventVariables;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchEventVariablesException(sb.toString());
    }


    /**
     * Returns the last event variables in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching event variables, or <code>null</code> if a matching event
     *         variables could not be found
     */
    @Override
    public EventVariables fetchByCompanyId_Last(long companyId, OrderByComparator<EventVariables> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<EventVariables> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the event variableses before and after the current event variables in the
     * ordered set where companyId = &#63;.
     *
     * @param variableName the primary key of the current event variables
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables[] findByCompanyId_PrevAndNext(String variableName, long companyId, OrderByComparator<EventVariables> orderByComparator)
            throws NoSuchEventVariablesException
    {
        EventVariables eventVariables = findByPrimaryKey(variableName);
        Session session = null;
        try
        {
            session = openSession();
            EventVariables[] array = new EventVariablesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, eventVariables, companyId, orderByComparator, true);
            array[1] = eventVariables;
            array[2] = getByCompanyId_PrevAndNext(session, eventVariables, companyId, orderByComparator, false);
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


    protected EventVariables getByCompanyId_PrevAndNext(Session session, EventVariables eventVariables, long companyId,
            OrderByComparator<EventVariables> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_EVENTVARIABLES_WHERE);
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
            sb.append(EventVariablesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(eventVariables))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<EventVariables> list = query.list();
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
     * Removes all the event variableses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (EventVariables eventVariables : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(eventVariables);
        }
    }


    /**
     * Returns the number of event variableses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching event variableses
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
            sb.append(_SQL_COUNT_EVENTVARIABLES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "eventVariables.companyId = ?";


    public EventVariablesPersistenceImpl()
    {
        setModelClass(EventVariables.class);
        setModelImplClass(EventVariablesImpl.class);
        setModelPKClass(String.class);
        setTable(EventVariablesTable.INSTANCE);
    }


    /**
     * Caches the event variables in the entity cache if it is enabled.
     *
     * @param eventVariables the event variables
     */
    @Override
    public void cacheResult(EventVariables eventVariables)
    {
        dummyEntityCache.putResult(EventVariablesImpl.class, eventVariables.getPrimaryKey(), eventVariables);
    }


    /**
     * Caches the event variableses in the entity cache if it is enabled.
     *
     * @param eventVariableses the event variableses
     */
    @Override
    public void cacheResult(List<EventVariables> eventVariableses)
    {
        for (EventVariables eventVariables : eventVariableses)
        {
            if (dummyEntityCache.getResult(EventVariablesImpl.class, eventVariables.getPrimaryKey()) == null)
            {
                cacheResult(eventVariables);
            }
        }
    }


    /**
     * Clears the cache for all event variableses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(EventVariablesImpl.class);
        dummyFinderCache.clearCache(EventVariablesImpl.class);
    }


    /**
     * Clears the cache for the event variables.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EventVariables eventVariables)
    {
        dummyEntityCache.removeResult(EventVariablesImpl.class, eventVariables);
    }


    @Override
    public void clearCache(List<EventVariables> eventVariableses)
    {
        for (EventVariables eventVariables : eventVariableses)
        {
            dummyEntityCache.removeResult(EventVariablesImpl.class, eventVariables);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(EventVariablesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(EventVariablesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new event variables with the primary key. Does not add the event
     * variables to the database.
     *
     * @param variableName the primary key for the new event variables
     * @return the new event variables
     */
    @Override
    public EventVariables create(String variableName)
    {
        EventVariables eventVariables = new EventVariablesImpl();
        eventVariables.setNew(true);
        eventVariables.setPrimaryKey(variableName);
        eventVariables.setCompanyId(CompanyThreadLocal.getCompanyId());
        return eventVariables;
    }


    /**
     * Removes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables that was removed
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables remove(String variableName) throws NoSuchEventVariablesException
    {
        return remove((Serializable) variableName);
    }


    /**
     * Removes the event variables with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the event variables
     * @return the event variables that was removed
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables remove(Serializable primaryKey) throws NoSuchEventVariablesException
    {
        Session session = null;
        try
        {
            session = openSession();
            EventVariables eventVariables = (EventVariables) session.get(EventVariablesImpl.class, primaryKey);
            if (eventVariables == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEventVariablesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(eventVariables);
        }
        catch (NoSuchEventVariablesException noSuchEntityException)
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
    protected EventVariables removeImpl(EventVariables eventVariables)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(eventVariables))
            {
                eventVariables = (EventVariables) session.get(EventVariablesImpl.class, eventVariables.getPrimaryKeyObj());
            }
            if (eventVariables != null)
            {
                session.delete(eventVariables);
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
        if (eventVariables != null)
        {
            clearCache(eventVariables);
        }
        return eventVariables;
    }


    @Override
    public EventVariables updateImpl(EventVariables eventVariables)
    {
        boolean isNew = eventVariables.isNew();
        if (!(eventVariables instanceof EventVariablesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(eventVariables.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(eventVariables);
                throw new IllegalArgumentException("Implement ModelWrapper in eventVariables proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom EventVariables implementation " + eventVariables.getClass());
        }
        EventVariablesModelImpl eventVariablesModelImpl = (EventVariablesModelImpl) eventVariables;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(eventVariables);
            }
            else
            {
                eventVariables = (EventVariables) session.merge(eventVariables);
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
        dummyEntityCache.putResult(EventVariablesImpl.class, eventVariablesModelImpl, false, true);
        if (isNew)
        {
            eventVariables.setNew(false);
        }
        eventVariables.resetOriginalValues();
        return eventVariables;
    }


    /**
     * Returns the event variables with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the event variables
     * @return the event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables findByPrimaryKey(Serializable primaryKey) throws NoSuchEventVariablesException
    {
        EventVariables eventVariables = fetchByPrimaryKey(primaryKey);
        if (eventVariables == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEventVariablesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return eventVariables;
    }


    /**
     * Returns the event variables with the primary key or throws a
     * <code>NoSuchEventVariablesException</code> if it could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables
     * @throws NoSuchEventVariablesException if a event variables with the primary key
     *             could not be found
     */
    @Override
    public EventVariables findByPrimaryKey(String variableName) throws NoSuchEventVariablesException
    {
        return findByPrimaryKey((Serializable) variableName);
    }


    /**
     * Returns the event variables with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param variableName the primary key of the event variables
     * @return the event variables, or <code>null</code> if a event variables with the
     *         primary key could not be found
     */
    @Override
    public EventVariables fetchByPrimaryKey(String variableName)
    {
        return fetchByPrimaryKey((Serializable) variableName);
    }


    /**
     * Returns all the event variableses.
     *
     * @return the event variableses
     */
    @Override
    public List<EventVariables> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @return the range of event variableses
     */
    @Override
    public List<EventVariables> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of event variableses
     */
    @Override
    public List<EventVariables> findAll(int start, int end, OrderByComparator<EventVariables> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the event variableses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EventVariablesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of event variableses
     * @param end the upper bound of the range of event variableses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of event variableses
     */
    @Override
    public List<EventVariables> findAll(int start, int end, OrderByComparator<EventVariables> orderByComparator, boolean useFinderCache)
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
        List<EventVariables> list = null;
        if (useFinderCache)
        {
            list = (List<EventVariables>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EVENTVARIABLES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EVENTVARIABLES;
                sql = sql.concat(EventVariablesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EventVariables>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the event variableses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EventVariables eventVariables : findAll())
        {
            remove(eventVariables);
        }
    }


    /**
     * Returns the number of event variableses.
     *
     * @return the number of event variableses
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
                Query query = session.createQuery(_SQL_COUNT_EVENTVARIABLES);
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
        return "variableName";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EVENTVARIABLES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EventVariablesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the event variables persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EventVariablesModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(EventVariablesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = notificationPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_EVENTVARIABLES = "SELECT eventVariables FROM EventVariables eventVariables";
    private static final String _SQL_SELECT_EVENTVARIABLES_WHERE = "SELECT eventVariables FROM EventVariables eventVariables WHERE ";
    private static final String _SQL_COUNT_EVENTVARIABLES = "SELECT COUNT(eventVariables) FROM EventVariables eventVariables";
    private static final String _SQL_COUNT_EVENTVARIABLES_WHERE = "SELECT COUNT(eventVariables) FROM EventVariables eventVariables WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "eventVariables.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EventVariables exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No EventVariables exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(EventVariablesPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EventVariablesModelArgumentsResolver implements ArgumentsResolver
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
            EventVariablesModelImpl eventVariablesModelImpl = (EventVariablesModelImpl) baseModel;
            long columnBitmask = eventVariablesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(eventVariablesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= eventVariablesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(eventVariablesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EventVariablesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EventVariablesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EventVariablesModelImpl eventVariablesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = eventVariablesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = eventVariablesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}