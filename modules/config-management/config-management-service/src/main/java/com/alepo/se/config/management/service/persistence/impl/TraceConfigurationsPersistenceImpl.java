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
package com.alepo.se.config.management.service.persistence.impl;

import com.alepo.se.config.management.exception.NoSuchTraceConfigurationsException;
import com.alepo.se.config.management.model.TraceConfigurations;
import com.alepo.se.config.management.model.TraceConfigurationsTable;
import com.alepo.se.config.management.model.impl.TraceConfigurationsImpl;
import com.alepo.se.config.management.model.impl.TraceConfigurationsModelImpl;
import com.alepo.se.config.management.service.persistence.TraceConfigurationsPersistence;
import com.alepo.se.config.management.service.persistence.impl.constants.asePersistenceConstants;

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
 * The persistence implementation for the trace configurations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TraceConfigurationsPersistence.class, BasePersistence.class})
public class TraceConfigurationsPersistenceImpl extends BasePersistenceImpl<TraceConfigurations> implements TraceConfigurationsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TraceConfigurationsUtil</code> to access the trace configurations
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TraceConfigurationsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the trace configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trace configurationses
     */
    @Override
    public List<TraceConfigurations> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of matching trace configurationses
     */
    @Override
    public List<TraceConfigurations> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trace configurationses
     */
    @Override
    public List<TraceConfigurations> findByCompanyId(long companyId, int start, int end, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trace configurationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trace configurationses
     */
    @Override
    public List<TraceConfigurations> findByCompanyId(long companyId, int start, int end, OrderByComparator<TraceConfigurations> orderByComparator,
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
        List<TraceConfigurations> list = null;
        if (useFinderCache)
        {
            list = (List<TraceConfigurations>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TraceConfigurations traceConfigurations : list)
                {
                    if (companyId != traceConfigurations.getCompanyId())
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
            sb.append(_SQL_SELECT_TRACECONFIGURATIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TraceConfigurationsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TraceConfigurations>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trace configurations
     * @throws NoSuchTraceConfigurationsException if a matching trace configurations could
     *             not be found
     */
    @Override
    public TraceConfigurations findByCompanyId_First(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
            throws NoSuchTraceConfigurationsException
    {
        TraceConfigurations traceConfigurations = fetchByCompanyId_First(companyId, orderByComparator);
        if (traceConfigurations != null)
        {
            return traceConfigurations;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTraceConfigurationsException(sb.toString());
    }


    /**
     * Returns the first trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trace configurations, or <code>null</code> if a matching
     *         trace configurations could not be found
     */
    @Override
    public TraceConfigurations fetchByCompanyId_First(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        List<TraceConfigurations> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trace configurations
     * @throws NoSuchTraceConfigurationsException if a matching trace configurations could
     *             not be found
     */
    @Override
    public TraceConfigurations findByCompanyId_Last(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
            throws NoSuchTraceConfigurationsException
    {
        TraceConfigurations traceConfigurations = fetchByCompanyId_Last(companyId, orderByComparator);
        if (traceConfigurations != null)
        {
            return traceConfigurations;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTraceConfigurationsException(sb.toString());
    }


    /**
     * Returns the last trace configurations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trace configurations, or <code>null</code> if a matching
     *         trace configurations could not be found
     */
    @Override
    public TraceConfigurations fetchByCompanyId_Last(long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TraceConfigurations> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trace configurationses before and after the current trace
     * configurations in the ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current trace configurations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    @Override
    public TraceConfigurations[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<TraceConfigurations> orderByComparator)
            throws NoSuchTraceConfigurationsException
    {
        TraceConfigurations traceConfigurations = findByPrimaryKey(recId);
        Session session = null;
        try
        {
            session = openSession();
            TraceConfigurations[] array = new TraceConfigurationsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, traceConfigurations, companyId, orderByComparator, true);
            array[1] = traceConfigurations;
            array[2] = getByCompanyId_PrevAndNext(session, traceConfigurations, companyId, orderByComparator, false);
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


    protected TraceConfigurations getByCompanyId_PrevAndNext(Session session, TraceConfigurations traceConfigurations, long companyId,
            OrderByComparator<TraceConfigurations> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TRACECONFIGURATIONS_WHERE);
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
            sb.append(TraceConfigurationsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(traceConfigurations))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TraceConfigurations> list = query.list();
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
     * Removes all the trace configurationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TraceConfigurations traceConfigurations : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(traceConfigurations);
        }
    }


    /**
     * Returns the number of trace configurationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trace configurationses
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
            sb.append(_SQL_COUNT_TRACECONFIGURATIONS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "traceConfigurations.companyId = ?";


    public TraceConfigurationsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        setDBColumnNames(dbColumnNames);
        setModelClass(TraceConfigurations.class);
        setModelImplClass(TraceConfigurationsImpl.class);
        setModelPKClass(long.class);
        setTable(TraceConfigurationsTable.INSTANCE);
    }


    /**
     * Caches the trace configurations in the entity cache if it is enabled.
     *
     * @param traceConfigurations the trace configurations
     */
    @Override
    public void cacheResult(TraceConfigurations traceConfigurations)
    {
        dummyEntityCache.putResult(TraceConfigurationsImpl.class, traceConfigurations.getPrimaryKey(), traceConfigurations);
    }


    /**
     * Caches the trace configurationses in the entity cache if it is enabled.
     *
     * @param traceConfigurationses the trace configurationses
     */
    @Override
    public void cacheResult(List<TraceConfigurations> traceConfigurationses)
    {
        for (TraceConfigurations traceConfigurations : traceConfigurationses)
        {
            if (dummyEntityCache.getResult(TraceConfigurationsImpl.class, traceConfigurations.getPrimaryKey()) == null)
            {
                cacheResult(traceConfigurations);
            }
        }
    }


    /**
     * Clears the cache for all trace configurationses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TraceConfigurationsImpl.class);
        dummyFinderCache.clearCache(TraceConfigurationsImpl.class);
    }


    /**
     * Clears the cache for the trace configurations.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TraceConfigurations traceConfigurations)
    {
        dummyEntityCache.removeResult(TraceConfigurationsImpl.class, traceConfigurations);
    }


    @Override
    public void clearCache(List<TraceConfigurations> traceConfigurationses)
    {
        for (TraceConfigurations traceConfigurations : traceConfigurationses)
        {
            dummyEntityCache.removeResult(TraceConfigurationsImpl.class, traceConfigurations);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TraceConfigurationsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TraceConfigurationsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new trace configurations with the primary key. Does not add the trace
     * configurations to the database.
     *
     * @param recId the primary key for the new trace configurations
     * @return the new trace configurations
     */
    @Override
    public TraceConfigurations create(long recId)
    {
        TraceConfigurations traceConfigurations = new TraceConfigurationsImpl();
        traceConfigurations.setNew(true);
        traceConfigurations.setPrimaryKey(recId);
        traceConfigurations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return traceConfigurations;
    }


    /**
     * Removes the trace configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations that was removed
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    @Override
    public TraceConfigurations remove(long recId) throws NoSuchTraceConfigurationsException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the trace configurations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the trace configurations
     * @return the trace configurations that was removed
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    @Override
    public TraceConfigurations remove(Serializable primaryKey) throws NoSuchTraceConfigurationsException
    {
        Session session = null;
        try
        {
            session = openSession();
            TraceConfigurations traceConfigurations = (TraceConfigurations) session.get(TraceConfigurationsImpl.class, primaryKey);
            if (traceConfigurations == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTraceConfigurationsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(traceConfigurations);
        }
        catch (NoSuchTraceConfigurationsException noSuchEntityException)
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
    protected TraceConfigurations removeImpl(TraceConfigurations traceConfigurations)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(traceConfigurations))
            {
                traceConfigurations = (TraceConfigurations) session.get(TraceConfigurationsImpl.class, traceConfigurations.getPrimaryKeyObj());
            }
            if (traceConfigurations != null)
            {
                session.delete(traceConfigurations);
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
        if (traceConfigurations != null)
        {
            clearCache(traceConfigurations);
        }
        return traceConfigurations;
    }


    @Override
    public TraceConfigurations updateImpl(TraceConfigurations traceConfigurations)
    {
        boolean isNew = traceConfigurations.isNew();
        if (!(traceConfigurations instanceof TraceConfigurationsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(traceConfigurations.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(traceConfigurations);
                throw new IllegalArgumentException("Implement ModelWrapper in traceConfigurations proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom TraceConfigurations implementation " + traceConfigurations.getClass());
        }
        TraceConfigurationsModelImpl traceConfigurationsModelImpl = (TraceConfigurationsModelImpl) traceConfigurations;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(traceConfigurations);
            }
            else
            {
                traceConfigurations = (TraceConfigurations) session.merge(traceConfigurations);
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
        dummyEntityCache.putResult(TraceConfigurationsImpl.class, traceConfigurationsModelImpl, false, true);
        if (isNew)
        {
            traceConfigurations.setNew(false);
        }
        traceConfigurations.resetOriginalValues();
        return traceConfigurations;
    }


    /**
     * Returns the trace configurations with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the trace configurations
     * @return the trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    @Override
    public TraceConfigurations findByPrimaryKey(Serializable primaryKey) throws NoSuchTraceConfigurationsException
    {
        TraceConfigurations traceConfigurations = fetchByPrimaryKey(primaryKey);
        if (traceConfigurations == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTraceConfigurationsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return traceConfigurations;
    }


    /**
     * Returns the trace configurations with the primary key or throws a
     * <code>NoSuchTraceConfigurationsException</code> if it could not be found.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations
     * @throws NoSuchTraceConfigurationsException if a trace configurations with the
     *             primary key could not be found
     */
    @Override
    public TraceConfigurations findByPrimaryKey(long recId) throws NoSuchTraceConfigurationsException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the trace configurations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param recId the primary key of the trace configurations
     * @return the trace configurations, or <code>null</code> if a trace configurations
     *         with the primary key could not be found
     */
    @Override
    public TraceConfigurations fetchByPrimaryKey(long recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the trace configurationses.
     *
     * @return the trace configurationses
     */
    @Override
    public List<TraceConfigurations> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @return the range of trace configurationses
     */
    @Override
    public List<TraceConfigurations> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trace configurationses
     */
    @Override
    public List<TraceConfigurations> findAll(int start, int end, OrderByComparator<TraceConfigurations> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trace configurationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TraceConfigurationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trace configurationses
     * @param end the upper bound of the range of trace configurationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trace configurationses
     */
    @Override
    public List<TraceConfigurations> findAll(int start, int end, OrderByComparator<TraceConfigurations> orderByComparator, boolean useFinderCache)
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
        List<TraceConfigurations> list = null;
        if (useFinderCache)
        {
            list = (List<TraceConfigurations>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TRACECONFIGURATIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TRACECONFIGURATIONS;
                sql = sql.concat(TraceConfigurationsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TraceConfigurations>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the trace configurationses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TraceConfigurations traceConfigurations : findAll())
        {
            remove(traceConfigurations);
        }
    }


    /**
     * Returns the number of trace configurationses.
     *
     * @return the number of trace configurationses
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
                Query query = session.createQuery(_SQL_COUNT_TRACECONFIGURATIONS);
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
        return "recid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TRACECONFIGURATIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TraceConfigurationsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the trace configurations persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TraceConfigurationsModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(TraceConfigurationsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = asePersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_TRACECONFIGURATIONS = "SELECT traceConfigurations FROM TraceConfigurations traceConfigurations";
    private static final String _SQL_SELECT_TRACECONFIGURATIONS_WHERE = "SELECT traceConfigurations FROM TraceConfigurations traceConfigurations WHERE ";
    private static final String _SQL_COUNT_TRACECONFIGURATIONS = "SELECT COUNT(traceConfigurations) FROM TraceConfigurations traceConfigurations";
    private static final String _SQL_COUNT_TRACECONFIGURATIONS_WHERE = "SELECT COUNT(traceConfigurations) FROM TraceConfigurations traceConfigurations WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "traceConfigurations.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TraceConfigurations exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TraceConfigurations exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TraceConfigurationsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TraceConfigurationsModelArgumentsResolver implements ArgumentsResolver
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
            TraceConfigurationsModelImpl traceConfigurationsModelImpl = (TraceConfigurationsModelImpl) baseModel;
            long columnBitmask = traceConfigurationsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(traceConfigurationsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= traceConfigurationsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(traceConfigurationsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TraceConfigurationsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TraceConfigurationsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TraceConfigurationsModelImpl traceConfigurationsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = traceConfigurationsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = traceConfigurationsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}