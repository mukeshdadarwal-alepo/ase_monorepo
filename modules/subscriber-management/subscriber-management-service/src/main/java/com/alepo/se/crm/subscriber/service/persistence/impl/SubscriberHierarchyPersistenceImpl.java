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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberHierarchyException;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchy;
import com.alepo.se.crm.subscriber.model.SubscriberHierarchyTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberHierarchyModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberHierarchyPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
 * The persistence implementation for the subscriber hierarchy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberHierarchyPersistence.class, BasePersistence.class})
public class SubscriberHierarchyPersistenceImpl extends BasePersistenceImpl<SubscriberHierarchy> implements SubscriberHierarchyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberHierarchyUtil</code> to access the subscriber hierarchy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberHierarchyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBySubscriberId;
    private FinderPath _finderPathCountBySubscriberId;


    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or throws a <code>NoSuchSubscriberHierarchyException</code> if it could not be
     * found.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    @Override
    public SubscriberHierarchy findBySubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchBySubscriberId(subscriberId, companyId);
        if (subscriberHierarchy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberId=");
            sb.append(subscriberId);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberHierarchyException(sb.toString());
        }
        return subscriberHierarchy;
    }


    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchBySubscriberId(String subscriberId, long companyId)
    {
        return fetchBySubscriberId(subscriberId, companyId, true);
    }


    /**
     * Returns the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchBySubscriberId(String subscriberId, long companyId, boolean useFinderCache)
    {
        subscriberId = Objects.toString(subscriberId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberId, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberId, finderArgs);
        }
        if (result instanceof SubscriberHierarchy)
        {
            SubscriberHierarchy subscriberHierarchy = (SubscriberHierarchy) result;
            if (!Objects.equals(subscriberId, subscriberHierarchy.getSubscriberId()) || (companyId != subscriberHierarchy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE);
            boolean bindSubscriberId = false;
            if (subscriberId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
            }
            else
            {
                bindSubscriberId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriberId)
                {
                    queryPos.add(subscriberId);
                }
                queryPos.add(companyId);
                List<SubscriberHierarchy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberId, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{subscriberId, companyId};
                            }
                            _log.warn("SubscriberHierarchyPersistenceImpl.fetchBySubscriberId(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberHierarchy subscriberHierarchy = list.get(0);
                    result = subscriberHierarchy;
                    cacheResult(subscriberHierarchy);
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
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (SubscriberHierarchy) result;
        }
    }


    /**
     * Removes the subscriber hierarchy where subscriberId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the subscriber hierarchy that was removed
     */
    @Override
    public SubscriberHierarchy removeBySubscriberId(String subscriberId, long companyId) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = findBySubscriberId(subscriberId, companyId);
        return remove(subscriberHierarchy);
    }


    /**
     * Returns the number of subscriber hierarchies where subscriberId = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    @Override
    public int countBySubscriberId(String subscriberId, long companyId)
    {
        subscriberId = Objects.toString(subscriberId, "");
        FinderPath finderPath = _finderPathCountBySubscriberId;
        Object[] finderArgs = new Object[]{subscriberId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERHIERARCHY_WHERE);
            boolean bindSubscriberId = false;
            if (subscriberId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3);
            }
            else
            {
                bindSubscriberId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriberId)
                {
                    queryPos.add(subscriberId);
                }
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

    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2 = "subscriberHierarchy.subscriberId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3 = "(subscriberHierarchy.subscriberId IS NULL OR subscriberHierarchy.subscriberId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_COMPANYID_2 = "subscriberHierarchy.companyId = ?";
    private FinderPath _finderPathFetchBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchSubscriberHierarchyException</code> if it could not
     * be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    @Override
    public SubscriberHierarchy findBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchBySubscriberIndex(subscriberIndex, companyId);
        if (subscriberHierarchy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberIndex=");
            sb.append(subscriberIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriberHierarchyException(sb.toString());
        }
        return subscriberHierarchy;
    }


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return fetchBySubscriberIndex(subscriberIndex, companyId, true);
    }


    /**
     * Returns the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchBySubscriberIndex(long subscriberIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberIndex, finderArgs);
        }
        if (result instanceof SubscriberHierarchy)
        {
            SubscriberHierarchy subscriberHierarchy = (SubscriberHierarchy) result;
            if ((subscriberIndex != subscriberHierarchy.getSubscriberIndex()) || (companyId != subscriberHierarchy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                List<SubscriberHierarchy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndex, finderArgs, list);
                    }
                }
                else
                {
                    if (list.size() > 1)
                    {
                        Collections.sort(list, Collections.reverseOrder());
                        if (_log.isWarnEnabled())
                        {
                            if (!useFinderCache)
                            {
                                finderArgs = new Object[]{subscriberIndex, companyId};
                            }
                            _log.warn("SubscriberHierarchyPersistenceImpl.fetchBySubscriberIndex(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberHierarchy subscriberHierarchy = list.get(0);
                    result = subscriberHierarchy;
                    cacheResult(subscriberHierarchy);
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
        if (result instanceof List<?>)
        {
            return null;
        }
        else
        {
            return (SubscriberHierarchy) result;
        }
    }


    /**
     * Removes the subscriber hierarchy where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber hierarchy that was removed
     */
    @Override
    public SubscriberHierarchy removeBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = findBySubscriberIndex(subscriberIndex, companyId);
        return remove(subscriberHierarchy);
    }


    /**
     * Returns the number of subscriber hierarchies where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    @Override
    public int countBySubscriberIndex(long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndex;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "subscriberHierarchy.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "subscriberHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByParentSubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindByParentSubscriberIndex;
    private FinderPath _finderPathCountByParentSubscriberIndex;


    /**
     * Returns all the subscriber hierarchies where parentSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @return the matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId)
    {
        return findByParentSubscriberIndex(parentSubscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber hierarchies where parentSubscriberIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end)
    {
        return findByParentSubscriberIndex(parentSubscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber hierarchies where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return findByParentSubscriberIndex(parentSubscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber hierarchies where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByParentSubscriberIndex(long parentSubscriberIndex, long companyId, int start, int end,
            OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByParentSubscriberIndex;
                finderArgs = new Object[]{parentSubscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByParentSubscriberIndex;
            finderArgs = new Object[]{parentSubscriberIndex, companyId, start, end, orderByComparator};
        }
        List<SubscriberHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberHierarchy subscriberHierarchy : list)
                {
                    if ((parentSubscriberIndex != subscriberHierarchy.getParentSubscriberIndex())
                            || (companyId != subscriberHierarchy.getCompanyId()))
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
                sb = new StringBundler(4 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(4);
            }
            sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTSUBSCRIBERINDEX_PARENTSUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTSUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentSubscriberIndex);
                queryPos.add(companyId);
                list = (List<SubscriberHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    @Override
    public SubscriberHierarchy findByParentSubscriberIndex_First(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchByParentSubscriberIndex_First(parentSubscriberIndex, companyId, orderByComparator);
        if (subscriberHierarchy != null)
        {
            return subscriberHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentSubscriberIndex=");
        sb.append(parentSubscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberHierarchyException(sb.toString());
    }


    /**
     * Returns the first subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchByParentSubscriberIndex_First(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        List<SubscriberHierarchy> list = findByParentSubscriberIndex(parentSubscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    @Override
    public SubscriberHierarchy findByParentSubscriberIndex_Last(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchByParentSubscriberIndex_Last(parentSubscriberIndex, companyId, orderByComparator);
        if (subscriberHierarchy != null)
        {
            return subscriberHierarchy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("parentSubscriberIndex=");
        sb.append(parentSubscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberHierarchyException(sb.toString());
    }


    /**
     * Returns the last subscriber hierarchy in the ordered set where
     * parentSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchByParentSubscriberIndex_Last(long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        int count = countByParentSubscriberIndex(parentSubscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberHierarchy> list = findByParentSubscriberIndex(parentSubscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber hierarchies before and after the current subscriber
     * hierarchy in the ordered set where parentSubscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber hierarchy
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    @Override
    public SubscriberHierarchy[] findByParentSubscriberIndex_PrevAndNext(long subscriberIndex, long parentSubscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = findByPrimaryKey(subscriberIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberHierarchy[] array = new SubscriberHierarchyImpl[3];
            array[0] = getByParentSubscriberIndex_PrevAndNext(session, subscriberHierarchy, parentSubscriberIndex, companyId, orderByComparator,
                    true);
            array[1] = subscriberHierarchy;
            array[2] = getByParentSubscriberIndex_PrevAndNext(session, subscriberHierarchy, parentSubscriberIndex, companyId, orderByComparator,
                    false);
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


    protected SubscriberHierarchy getByParentSubscriberIndex_PrevAndNext(Session session, SubscriberHierarchy subscriberHierarchy,
            long parentSubscriberIndex, long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    5 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(4);
        }
        sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE);
        sb.append(_FINDER_COLUMN_PARENTSUBSCRIBERINDEX_PARENTSUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_PARENTSUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(SubscriberHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(parentSubscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberHierarchy> list = query.list();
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
     * Removes all the subscriber hierarchies where parentSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeByParentSubscriberIndex(long parentSubscriberIndex, long companyId)
    {
        for (SubscriberHierarchy subscriberHierarchy : findByParentSubscriberIndex(parentSubscriberIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(subscriberHierarchy);
        }
    }


    /**
     * Returns the number of subscriber hierarchies where parentSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param parentSubscriberIndex the parent subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
     */
    @Override
    public int countByParentSubscriberIndex(long parentSubscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByParentSubscriberIndex;
        Object[] finderArgs = new Object[]{parentSubscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_PARENTSUBSCRIBERINDEX_PARENTSUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_PARENTSUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(parentSubscriberIndex);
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

    private static final String _FINDER_COLUMN_PARENTSUBSCRIBERINDEX_PARENTSUBSCRIBERINDEX_2 = "subscriberHierarchy.parentSubscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_PARENTSUBSCRIBERINDEX_COMPANYID_2 = "subscriberHierarchy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber hierarchies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberHierarchy> orderByComparator,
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
        List<SubscriberHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberHierarchy subscriberHierarchy : list)
                {
                    if (companyId != subscriberHierarchy.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberHierarchyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    @Override
    public SubscriberHierarchy findByCompanyId_First(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
            throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberHierarchy != null)
        {
            return subscriberHierarchy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberHierarchyException(sb.toString());
    }


    /**
     * Returns the first subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        List<SubscriberHierarchy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a matching subscriber hierarchy could
     *             not be found
     */
    @Override
    public SubscriberHierarchy findByCompanyId_Last(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
            throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberHierarchy != null)
        {
            return subscriberHierarchy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberHierarchyException(sb.toString());
    }


    /**
     * Returns the last subscriber hierarchy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber hierarchy, or <code>null</code> if a matching
     *         subscriber hierarchy could not be found
     */
    @Override
    public SubscriberHierarchy fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberHierarchy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber hierarchies before and after the current subscriber
     * hierarchy in the ordered set where companyId = &#63;.
     *
     * @param subscriberIndex the primary key of the current subscriber hierarchy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    @Override
    public SubscriberHierarchy[] findByCompanyId_PrevAndNext(long subscriberIndex, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = findByPrimaryKey(subscriberIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberHierarchy[] array = new SubscriberHierarchyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberHierarchy, companyId, orderByComparator, true);
            array[1] = subscriberHierarchy;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberHierarchy, companyId, orderByComparator, false);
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


    protected SubscriberHierarchy getByCompanyId_PrevAndNext(Session session, SubscriberHierarchy subscriberHierarchy, long companyId,
            OrderByComparator<SubscriberHierarchy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE);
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
            sb.append(SubscriberHierarchyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberHierarchy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberHierarchy> list = query.list();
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
     * Removes all the subscriber hierarchies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberHierarchy subscriberHierarchy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberHierarchy);
        }
    }


    /**
     * Returns the number of subscriber hierarchies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber hierarchies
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
            sb.append(_SQL_COUNT_SUBSCRIBERHIERARCHY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberHierarchy.companyId = ?";


    public SubscriberHierarchyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("subscriberIndex", "subscriberindex");
        dbColumnNames.put("subscriberId", "subscriberid");
        dbColumnNames.put("subscriberName", "subscribername");
        dbColumnNames.put("parentSubscriberIndex", "parentsubscriberindex");
        dbColumnNames.put("rootUserIndex", "rootuserindex");
        dbColumnNames.put("isRoot", "isroot");
        dbColumnNames.put("isParent", "isparent");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberHierarchy.class);
        setModelImplClass(SubscriberHierarchyImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberHierarchyTable.INSTANCE);
    }


    /**
     * Caches the subscriber hierarchy in the entity cache if it is enabled.
     *
     * @param subscriberHierarchy the subscriber hierarchy
     */
    @Override
    public void cacheResult(SubscriberHierarchy subscriberHierarchy)
    {
        dummyEntityCache.putResult(SubscriberHierarchyImpl.class, subscriberHierarchy.getPrimaryKey(), subscriberHierarchy);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberId,
                new Object[]{subscriberHierarchy.getSubscriberId(), subscriberHierarchy.getCompanyId()}, subscriberHierarchy);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndex,
                new Object[]{subscriberHierarchy.getSubscriberIndex(), subscriberHierarchy.getCompanyId()}, subscriberHierarchy);
    }


    /**
     * Caches the subscriber hierarchies in the entity cache if it is enabled.
     *
     * @param subscriberHierarchies the subscriber hierarchies
     */
    @Override
    public void cacheResult(List<SubscriberHierarchy> subscriberHierarchies)
    {
        for (SubscriberHierarchy subscriberHierarchy : subscriberHierarchies)
        {
            if (dummyEntityCache.getResult(SubscriberHierarchyImpl.class, subscriberHierarchy.getPrimaryKey()) == null)
            {
                cacheResult(subscriberHierarchy);
            }
        }
    }


    /**
     * Clears the cache for all subscriber hierarchies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberHierarchyImpl.class);
        dummyFinderCache.clearCache(SubscriberHierarchyImpl.class);
    }


    /**
     * Clears the cache for the subscriber hierarchy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberHierarchy subscriberHierarchy)
    {
        dummyEntityCache.removeResult(SubscriberHierarchyImpl.class, subscriberHierarchy);
    }


    @Override
    public void clearCache(List<SubscriberHierarchy> subscriberHierarchies)
    {
        for (SubscriberHierarchy subscriberHierarchy : subscriberHierarchies)
        {
            dummyEntityCache.removeResult(SubscriberHierarchyImpl.class, subscriberHierarchy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberHierarchyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberHierarchyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriberHierarchyModelImpl subscriberHierarchyModelImpl)
    {
        Object[] args = new Object[]{subscriberHierarchyModelImpl.getSubscriberId(), subscriberHierarchyModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberId, args, subscriberHierarchyModelImpl);
        args = new Object[]{subscriberHierarchyModelImpl.getSubscriberIndex(), subscriberHierarchyModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndex, args, subscriberHierarchyModelImpl);
    }


    /**
     * Creates a new subscriber hierarchy with the primary key. Does not add the
     * subscriber hierarchy to the database.
     *
     * @param subscriberIndex the primary key for the new subscriber hierarchy
     * @return the new subscriber hierarchy
     */
    @Override
    public SubscriberHierarchy create(long subscriberIndex)
    {
        SubscriberHierarchy subscriberHierarchy = new SubscriberHierarchyImpl();
        subscriberHierarchy.setNew(true);
        subscriberHierarchy.setPrimaryKey(subscriberIndex);
        subscriberHierarchy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberHierarchy;
    }


    /**
     * Removes the subscriber hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    @Override
    public SubscriberHierarchy remove(long subscriberIndex) throws NoSuchSubscriberHierarchyException
    {
        return remove((Serializable) subscriberIndex);
    }


    /**
     * Removes the subscriber hierarchy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy that was removed
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    @Override
    public SubscriberHierarchy remove(Serializable primaryKey) throws NoSuchSubscriberHierarchyException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberHierarchy subscriberHierarchy = (SubscriberHierarchy) session.get(SubscriberHierarchyImpl.class, primaryKey);
            if (subscriberHierarchy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberHierarchyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberHierarchy);
        }
        catch (NoSuchSubscriberHierarchyException noSuchEntityException)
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
    protected SubscriberHierarchy removeImpl(SubscriberHierarchy subscriberHierarchy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberHierarchy))
            {
                subscriberHierarchy = (SubscriberHierarchy) session.get(SubscriberHierarchyImpl.class, subscriberHierarchy.getPrimaryKeyObj());
            }
            if (subscriberHierarchy != null)
            {
                session.delete(subscriberHierarchy);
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
        if (subscriberHierarchy != null)
        {
            clearCache(subscriberHierarchy);
        }
        return subscriberHierarchy;
    }


    @Override
    public SubscriberHierarchy updateImpl(SubscriberHierarchy subscriberHierarchy)
    {
        boolean isNew = subscriberHierarchy.isNew();
        if (!(subscriberHierarchy instanceof SubscriberHierarchyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberHierarchy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberHierarchy);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberHierarchy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SubscriberHierarchy implementation " + subscriberHierarchy.getClass());
        }
        SubscriberHierarchyModelImpl subscriberHierarchyModelImpl = (SubscriberHierarchyModelImpl) subscriberHierarchy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberHierarchy);
            }
            else
            {
                subscriberHierarchy = (SubscriberHierarchy) session.merge(subscriberHierarchy);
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
        dummyEntityCache.putResult(SubscriberHierarchyImpl.class, subscriberHierarchyModelImpl, false, true);
        cacheUniqueFindersCache(subscriberHierarchyModelImpl);
        if (isNew)
        {
            subscriberHierarchy.setNew(false);
        }
        subscriberHierarchy.resetOriginalValues();
        return subscriberHierarchy;
    }


    /**
     * Returns the subscriber hierarchy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    @Override
    public SubscriberHierarchy findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberHierarchyException
    {
        SubscriberHierarchy subscriberHierarchy = fetchByPrimaryKey(primaryKey);
        if (subscriberHierarchy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberHierarchyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberHierarchy;
    }


    /**
     * Returns the subscriber hierarchy with the primary key or throws a
     * <code>NoSuchSubscriberHierarchyException</code> if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy
     * @throws NoSuchSubscriberHierarchyException if a subscriber hierarchy with the
     *             primary key could not be found
     */
    @Override
    public SubscriberHierarchy findByPrimaryKey(long subscriberIndex) throws NoSuchSubscriberHierarchyException
    {
        return findByPrimaryKey((Serializable) subscriberIndex);
    }


    /**
     * Returns the subscriber hierarchy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param subscriberIndex the primary key of the subscriber hierarchy
     * @return the subscriber hierarchy, or <code>null</code> if a subscriber hierarchy
     *         with the primary key could not be found
     */
    @Override
    public SubscriberHierarchy fetchByPrimaryKey(long subscriberIndex)
    {
        return fetchByPrimaryKey((Serializable) subscriberIndex);
    }


    /**
     * Returns all the subscriber hierarchies.
     *
     * @return the subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @return the range of subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findAll(int start, int end, OrderByComparator<SubscriberHierarchy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber hierarchies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHierarchyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber hierarchies
     * @param end the upper bound of the range of subscriber hierarchies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber hierarchies
     */
    @Override
    public List<SubscriberHierarchy> findAll(int start, int end, OrderByComparator<SubscriberHierarchy> orderByComparator, boolean useFinderCache)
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
        List<SubscriberHierarchy> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberHierarchy>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERHIERARCHY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERHIERARCHY;
                sql = sql.concat(SubscriberHierarchyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberHierarchy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber hierarchies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberHierarchy subscriberHierarchy : findAll())
        {
            remove(subscriberHierarchy);
        }
    }


    /**
     * Returns the number of subscriber hierarchies.
     *
     * @return the number of subscriber hierarchies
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERHIERARCHY);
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
        return "subscriberindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBERHIERARCHY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberHierarchyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber hierarchy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SubscriberHierarchyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBySubscriberId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"subscriberid", "companyId"}, true);
        _finderPathCountBySubscriberId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberId",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"subscriberid", "companyId"}, false);
        _finderPathFetchBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"subscriberindex", "companyId"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"subscriberindex", "companyId"}, false);
        _finderPathWithPaginationFindByParentSubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByParentSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"parentsubscriberindex", "companyId"}, true);
        _finderPathWithoutPaginationFindByParentSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByParentSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"parentsubscriberindex", "companyId"}, true);
        _finderPathCountByParentSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByParentSubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"parentsubscriberindex", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberHierarchyImpl.class.getName());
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
    private static final String _SQL_SELECT_SUBSCRIBERHIERARCHY = "SELECT subscriberHierarchy FROM SubscriberHierarchy subscriberHierarchy";
    private static final String _SQL_SELECT_SUBSCRIBERHIERARCHY_WHERE = "SELECT subscriberHierarchy FROM SubscriberHierarchy subscriberHierarchy WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERHIERARCHY = "SELECT COUNT(subscriberHierarchy) FROM SubscriberHierarchy subscriberHierarchy";
    private static final String _SQL_COUNT_SUBSCRIBERHIERARCHY_WHERE = "SELECT COUNT(subscriberHierarchy) FROM SubscriberHierarchy subscriberHierarchy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberHierarchy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberHierarchy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberHierarchy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberHierarchyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"subscriberIndex", "subscriberId", "subscriberName", "parentSubscriberIndex", "rootUserIndex", "isRoot", "isParent"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberHierarchyModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberHierarchyModelImpl subscriberHierarchyModelImpl = (SubscriberHierarchyModelImpl) baseModel;
            long columnBitmask = subscriberHierarchyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subscriberHierarchyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subscriberHierarchyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subscriberHierarchyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberHierarchyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberHierarchyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberHierarchyModelImpl subscriberHierarchyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberHierarchyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberHierarchyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}