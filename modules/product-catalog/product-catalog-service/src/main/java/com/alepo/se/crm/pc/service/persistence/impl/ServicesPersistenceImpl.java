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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.model.ServicesTable;
import com.alepo.se.crm.pc.model.impl.ServicesImpl;
import com.alepo.se.crm.pc.model.impl.ServicesModelImpl;
import com.alepo.se.crm.pc.service.persistence.ServicesPersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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
 * The persistence implementation for the services service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServicesPersistence.class, BasePersistence.class})
public class ServicesPersistenceImpl extends BasePersistenceImpl<Services> implements ServicesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>ServicesUtil</code>
     * to access the services persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServicesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByServiceName;
    private FinderPath _finderPathCountByServiceName;


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServicesException</code> if it could not be found.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    @Override
    public Services findByServiceName(String serviceName, long companyId) throws NoSuchServicesException
    {
        Services services = fetchByServiceName(serviceName, companyId);
        if (services == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serviceName=");
            sb.append(serviceName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServicesException(sb.toString());
        }
        return services;
    }


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    @Override
    public Services fetchByServiceName(String serviceName, long companyId)
    {
        return fetchByServiceName(serviceName, companyId, true);
    }


    /**
     * Returns the services where serviceName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    @Override
    public Services fetchByServiceName(String serviceName, long companyId, boolean useFinderCache)
    {
        serviceName = Objects.toString(serviceName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serviceName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByServiceName, finderArgs);
        }
        if (result instanceof Services)
        {
            Services services = (Services) result;
            if (!Objects.equals(serviceName, services.getServiceName()) || (companyId != services.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SERVICES_WHERE);
            boolean bindServiceName = false;
            if (serviceName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICENAME_SERVICENAME_3);
            }
            else
            {
                bindServiceName = true;
                sb.append(_FINDER_COLUMN_SERVICENAME_SERVICENAME_2);
            }
            sb.append(_FINDER_COLUMN_SERVICENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindServiceName)
                {
                    queryPos.add(serviceName);
                }
                queryPos.add(companyId);
                List<Services> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByServiceName, finderArgs, list);
                    }
                }
                else
                {
                    Services services = list.get(0);
                    result = services;
                    cacheResult(services);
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
            return (Services) result;
        }
    }


    /**
     * Removes the services where serviceName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the services that was removed
     */
    @Override
    public Services removeByServiceName(String serviceName, long companyId) throws NoSuchServicesException
    {
        Services services = findByServiceName(serviceName, companyId);
        return remove(services);
    }


    /**
     * Returns the number of serviceses where serviceName = &#63; and companyId = &#63;.
     *
     * @param serviceName the service name
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    @Override
    public int countByServiceName(String serviceName, long companyId)
    {
        serviceName = Objects.toString(serviceName, "");
        FinderPath finderPath = _finderPathCountByServiceName;
        Object[] finderArgs = new Object[]{serviceName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICES_WHERE);
            boolean bindServiceName = false;
            if (serviceName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICENAME_SERVICENAME_3);
            }
            else
            {
                bindServiceName = true;
                sb.append(_FINDER_COLUMN_SERVICENAME_SERVICENAME_2);
            }
            sb.append(_FINDER_COLUMN_SERVICENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindServiceName)
                {
                    queryPos.add(serviceName);
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_SERVICENAME_SERVICENAME_2 = "services.serviceName = ? AND ";
    private static final String _FINDER_COLUMN_SERVICENAME_SERVICENAME_3 = "(services.serviceName IS NULL OR services.serviceName = '') AND ";
    private static final String _FINDER_COLUMN_SERVICENAME_COMPANYID_2 = "services.companyId = ?";
    private FinderPath _finderPathFetchBySubscriptionTypeAndServiceIndex;
    private FinderPath _finderPathCountBySubscriptionTypeAndServiceIndex;


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or throws a <code>NoSuchServicesException</code> if it could not
     * be found.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    @Override
    public Services findBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId) throws NoSuchServicesException
    {
        Services services = fetchBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId);
        if (services == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriptionType=");
            sb.append(subscriptionType);
            sb.append(", serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServicesException(sb.toString());
        }
        return services;
    }


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    @Override
    public Services fetchBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
    {
        return fetchBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId, true);
    }


    /**
     * Returns the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services, or <code>null</code> if a matching services could
     *         not be found
     */
    @Override
    public Services fetchBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId, boolean useFinderCache)
    {
        subscriptionType = Objects.toString(subscriptionType, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriptionType, serviceIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchBySubscriptionTypeAndServiceIndex, finderArgs);
        }
        if (result instanceof Services)
        {
            Services services = (Services) result;
            if (!Objects.equals(subscriptionType, services.getSubscriptionType()) || (serviceIndex != services.getServiceIndex())
                    || (companyId != services.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SERVICES_WHERE);
            boolean bindSubscriptionType = false;
            if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SUBSCRIPTIONTYPE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                queryPos.add(serviceIndex);
                queryPos.add(companyId);
                List<Services> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchBySubscriptionTypeAndServiceIndex, finderArgs, list);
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
                                finderArgs = new Object[]{subscriptionType, serviceIndex, companyId};
                            }
                            _log.warn("ServicesPersistenceImpl.fetchBySubscriptionTypeAndServiceIndex(String, long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Services services = list.get(0);
                    result = services;
                    cacheResult(services);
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
            return (Services) result;
        }
    }


    /**
     * Removes the services where subscriptionType = &#63; and serviceIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the services that was removed
     */
    @Override
    public Services removeBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId) throws NoSuchServicesException
    {
        Services services = findBySubscriptionTypeAndServiceIndex(subscriptionType, serviceIndex, companyId);
        return remove(services);
    }


    /**
     * Returns the number of serviceses where subscriptionType = &#63; and serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    @Override
    public int countBySubscriptionTypeAndServiceIndex(String subscriptionType, long serviceIndex, long companyId)
    {
        subscriptionType = Objects.toString(subscriptionType, "");
        FinderPath finderPath = _finderPathCountBySubscriptionTypeAndServiceIndex;
        Object[] finderArgs = new Object[]{subscriptionType, serviceIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICES_WHERE);
            boolean bindSubscriptionType = false;
            if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SUBSCRIPTIONTYPE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                queryPos.add(serviceIndex);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SUBSCRIPTIONTYPE_2 = "services.subscriptionType = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SUBSCRIPTIONTYPE_3 = "(services.subscriptionType IS NULL OR services.subscriptionType = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_SERVICEINDEX_2 = "services.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPEANDSERVICEINDEX_COMPANYID_2 = "services.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionType;
    private FinderPath _finderPathWithoutPaginationFindBySubscriptionType;
    private FinderPath _finderPathCountBySubscriptionType;


    /**
     * Returns all the serviceses where subscriptionType = &#63; and companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the matching serviceses
     */
    @Override
    public List<Services> findBySubscriptionType(String subscriptionType, long companyId)
    {
        return findBySubscriptionType(subscriptionType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the serviceses where subscriptionType = &#63; and companyId
     * = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of matching serviceses
     */
    @Override
    public List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end)
    {
        return findBySubscriptionType(subscriptionType, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the serviceses where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching serviceses
     */
    @Override
    public List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end,
            OrderByComparator<Services> orderByComparator)
    {
        return findBySubscriptionType(subscriptionType, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the serviceses where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching serviceses
     */
    @Override
    public List<Services> findBySubscriptionType(String subscriptionType, long companyId, int start, int end,
            OrderByComparator<Services> orderByComparator, boolean useFinderCache)
    {
        subscriptionType = Objects.toString(subscriptionType, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriptionType;
                finderArgs = new Object[]{subscriptionType, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriptionType;
            finderArgs = new Object[]{subscriptionType, companyId, start, end, orderByComparator};
        }
        List<Services> list = null;
        if (useFinderCache)
        {
            list = (List<Services>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Services services : list)
                {
                    if (!subscriptionType.equals(services.getSubscriptionType()) || (companyId != services.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICES_WHERE);
            boolean bindSubscriptionType = false;
            if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                queryPos.add(companyId);
                list = (List<Services>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    @Override
    public Services findBySubscriptionType_First(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
            throws NoSuchServicesException
    {
        Services services = fetchBySubscriptionType_First(subscriptionType, companyId, orderByComparator);
        if (services != null)
        {
            return services;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionType=");
        sb.append(subscriptionType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesException(sb.toString());
    }


    /**
     * Returns the first services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    @Override
    public Services fetchBySubscriptionType_First(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
    {
        List<Services> list = findBySubscriptionType(subscriptionType, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    @Override
    public Services findBySubscriptionType_Last(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
            throws NoSuchServicesException
    {
        Services services = fetchBySubscriptionType_Last(subscriptionType, companyId, orderByComparator);
        if (services != null)
        {
            return services;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionType=");
        sb.append(subscriptionType);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesException(sb.toString());
    }


    /**
     * Returns the last services in the ordered set where subscriptionType = &#63; and
     * companyId = &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    @Override
    public Services fetchBySubscriptionType_Last(String subscriptionType, long companyId, OrderByComparator<Services> orderByComparator)
    {
        int count = countBySubscriptionType(subscriptionType, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Services> list = findBySubscriptionType(subscriptionType, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the serviceses before and after the current services in the ordered set
     * where subscriptionType = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the primary key of the current services
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    @Override
    public Services[] findBySubscriptionType_PrevAndNext(long serviceIndex, String subscriptionType, long companyId,
            OrderByComparator<Services> orderByComparator) throws NoSuchServicesException
    {
        subscriptionType = Objects.toString(subscriptionType, "");
        Services services = findByPrimaryKey(serviceIndex);
        Session session = null;
        try
        {
            session = openSession();
            Services[] array = new ServicesImpl[3];
            array[0] = getBySubscriptionType_PrevAndNext(session, services, subscriptionType, companyId, orderByComparator, true);
            array[1] = services;
            array[2] = getBySubscriptionType_PrevAndNext(session, services, subscriptionType, companyId, orderByComparator, false);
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


    protected Services getBySubscriptionType_PrevAndNext(Session session, Services services, String subscriptionType, long companyId,
            OrderByComparator<Services> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICES_WHERE);
        boolean bindSubscriptionType = false;
        if (subscriptionType.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3);
        }
        else
        {
            bindSubscriptionType = true;
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_COMPANYID_2);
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
            sb.append(ServicesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindSubscriptionType)
        {
            queryPos.add(subscriptionType);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(services))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Services> list = query.list();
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
     * Removes all the serviceses where subscriptionType = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionType(String subscriptionType, long companyId)
    {
        for (Services services : findBySubscriptionType(subscriptionType, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(services);
        }
    }


    /**
     * Returns the number of serviceses where subscriptionType = &#63; and companyId =
     * &#63;.
     *
     * @param subscriptionType the subscription type
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    @Override
    public int countBySubscriptionType(String subscriptionType, long companyId)
    {
        subscriptionType = Objects.toString(subscriptionType, "");
        FinderPath finderPath = _finderPathCountBySubscriptionType;
        Object[] finderArgs = new Object[]{subscriptionType, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICES_WHERE);
            boolean bindSubscriptionType = false;
            if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONTYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2 = "services.subscriptionType = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3 = "(services.subscriptionType IS NULL OR services.subscriptionType = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONTYPE_COMPANYID_2 = "services.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the serviceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching serviceses
     */
    @Override
    public List<Services> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of matching serviceses
     */
    @Override
    public List<Services> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching serviceses
     */
    @Override
    public List<Services> findByCompanyId(long companyId, int start, int end, OrderByComparator<Services> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the serviceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching serviceses
     */
    @Override
    public List<Services> findByCompanyId(long companyId, int start, int end, OrderByComparator<Services> orderByComparator, boolean useFinderCache)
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
        List<Services> list = null;
        if (useFinderCache)
        {
            list = (List<Services>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Services services : list)
                {
                    if (companyId != services.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Services>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    @Override
    public Services findByCompanyId_First(long companyId, OrderByComparator<Services> orderByComparator) throws NoSuchServicesException
    {
        Services services = fetchByCompanyId_First(companyId, orderByComparator);
        if (services != null)
        {
            return services;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesException(sb.toString());
    }


    /**
     * Returns the first services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    @Override
    public Services fetchByCompanyId_First(long companyId, OrderByComparator<Services> orderByComparator)
    {
        List<Services> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services
     * @throws NoSuchServicesException if a matching services could not be found
     */
    @Override
    public Services findByCompanyId_Last(long companyId, OrderByComparator<Services> orderByComparator) throws NoSuchServicesException
    {
        Services services = fetchByCompanyId_Last(companyId, orderByComparator);
        if (services != null)
        {
            return services;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesException(sb.toString());
    }


    /**
     * Returns the last services in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services, or <code>null</code> if a matching services
     *         could not be found
     */
    @Override
    public Services fetchByCompanyId_Last(long companyId, OrderByComparator<Services> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Services> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the serviceses before and after the current services in the ordered set
     * where companyId = &#63;.
     *
     * @param serviceIndex the primary key of the current services
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    @Override
    public Services[] findByCompanyId_PrevAndNext(long serviceIndex, long companyId, OrderByComparator<Services> orderByComparator)
            throws NoSuchServicesException
    {
        Services services = findByPrimaryKey(serviceIndex);
        Session session = null;
        try
        {
            session = openSession();
            Services[] array = new ServicesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, services, companyId, orderByComparator, true);
            array[1] = services;
            array[2] = getByCompanyId_PrevAndNext(session, services, companyId, orderByComparator, false);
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


    protected Services getByCompanyId_PrevAndNext(Session session, Services services, long companyId, OrderByComparator<Services> orderByComparator,
            boolean previous)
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
        sb.append(_SQL_SELECT_SERVICES_WHERE);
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
            sb.append(ServicesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(services))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Services> list = query.list();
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
     * Removes all the serviceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Services services : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(services);
        }
    }


    /**
     * Returns the number of serviceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching serviceses
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SERVICES_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "services.companyId = ?";


    public ServicesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceIndex", "ServiceIndex");
        dbColumnNames.put("serviceName", "ServiceName");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("serviceType", "ServiceType");
        dbColumnNames.put("onAddCommand", "OnAddCommand");
        dbColumnNames.put("onUpdateCommand", "OnUpdateCommand");
        dbColumnNames.put("onRemoveCommand", "OnRemoveCommand");
        dbColumnNames.put("serviceDisplayName", "ServiceDisplayName");
        setDBColumnNames(dbColumnNames);
        setModelClass(Services.class);
        setModelImplClass(ServicesImpl.class);
        setModelPKClass(long.class);
        setTable(ServicesTable.INSTANCE);
    }


    /**
     * Caches the services in the entity cache if it is enabled.
     *
     * @param services the services
     */
    @Override
    public void cacheResult(Services services)
    {
        entityCache.putResult(ServicesImpl.class, services.getPrimaryKey(), services);
        finderCache.putResult(_finderPathFetchByServiceName, new Object[]{services.getServiceName(), services.getCompanyId()}, services);
        finderCache.putResult(_finderPathFetchBySubscriptionTypeAndServiceIndex,
                new Object[]{services.getSubscriptionType(), services.getServiceIndex(), services.getCompanyId()}, services);
    }


    /**
     * Caches the serviceses in the entity cache if it is enabled.
     *
     * @param serviceses the serviceses
     */
    @Override
    public void cacheResult(List<Services> serviceses)
    {
        for (Services services : serviceses)
        {
            if (entityCache.getResult(ServicesImpl.class, services.getPrimaryKey()) == null)
            {
                cacheResult(services);
            }
        }
    }


    /**
     * Clears the cache for all serviceses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServicesImpl.class);
        finderCache.clearCache(ServicesImpl.class);
    }


    /**
     * Clears the cache for the services.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Services services)
    {
        entityCache.removeResult(ServicesImpl.class, services);
    }


    @Override
    public void clearCache(List<Services> serviceses)
    {
        for (Services services : serviceses)
        {
            entityCache.removeResult(ServicesImpl.class, services);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServicesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServicesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ServicesModelImpl servicesModelImpl)
    {
        Object[] args = new Object[]{servicesModelImpl.getServiceName(), servicesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByServiceName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByServiceName, args, servicesModelImpl);
        args = new Object[]{servicesModelImpl.getSubscriptionType(), servicesModelImpl.getServiceIndex(), servicesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountBySubscriptionTypeAndServiceIndex, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchBySubscriptionTypeAndServiceIndex, args, servicesModelImpl);
    }


    /**
     * Creates a new services with the primary key. Does not add the services to the
     * database.
     *
     * @param serviceIndex the primary key for the new services
     * @return the new services
     */
    @Override
    public Services create(long serviceIndex)
    {
        Services services = new ServicesImpl();
        services.setNew(true);
        services.setPrimaryKey(serviceIndex);
        services.setCompanyId(CompanyThreadLocal.getCompanyId());
        return services;
    }


    /**
     * Removes the services with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param serviceIndex the primary key of the services
     * @return the services that was removed
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    @Override
    public Services remove(long serviceIndex) throws NoSuchServicesException
    {
        return remove((Serializable) serviceIndex);
    }


    /**
     * Removes the services with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the services
     * @return the services that was removed
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    @Override
    public Services remove(Serializable primaryKey) throws NoSuchServicesException
    {
        Session session = null;
        try
        {
            session = openSession();
            Services services = (Services) session.get(ServicesImpl.class, primaryKey);
            if (services == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServicesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(services);
        }
        catch (NoSuchServicesException noSuchEntityException)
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
    protected Services removeImpl(Services services)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(services))
            {
                services = (Services) session.get(ServicesImpl.class, services.getPrimaryKeyObj());
            }
            if (services != null)
            {
                session.delete(services);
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
        if (services != null)
        {
            clearCache(services);
        }
        return services;
    }


    @Override
    public Services updateImpl(Services services)
    {
        boolean isNew = services.isNew();
        if (!(services instanceof ServicesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(services.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(services);
                throw new IllegalArgumentException("Implement ModelWrapper in services proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Services implementation " + services.getClass());
        }
        ServicesModelImpl servicesModelImpl = (ServicesModelImpl) services;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(services);
            }
            else
            {
                services = (Services) session.merge(services);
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
        entityCache.putResult(ServicesImpl.class, servicesModelImpl, false, true);
        cacheUniqueFindersCache(servicesModelImpl);
        if (isNew)
        {
            services.setNew(false);
        }
        services.resetOriginalValues();
        return services;
    }


    /**
     * Returns the services with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the services
     * @return the services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    @Override
    public Services findByPrimaryKey(Serializable primaryKey) throws NoSuchServicesException
    {
        Services services = fetchByPrimaryKey(primaryKey);
        if (services == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServicesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return services;
    }


    /**
     * Returns the services with the primary key or throws a
     * <code>NoSuchServicesException</code> if it could not be found.
     *
     * @param serviceIndex the primary key of the services
     * @return the services
     * @throws NoSuchServicesException if a services with the primary key could not be
     *             found
     */
    @Override
    public Services findByPrimaryKey(long serviceIndex) throws NoSuchServicesException
    {
        return findByPrimaryKey((Serializable) serviceIndex);
    }


    /**
     * Returns the services with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param serviceIndex the primary key of the services
     * @return the services, or <code>null</code> if a services with the primary key could
     *         not be found
     */
    @Override
    public Services fetchByPrimaryKey(long serviceIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceIndex);
    }


    /**
     * Returns all the serviceses.
     *
     * @return the serviceses
     */
    @Override
    public List<Services> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @return the range of serviceses
     */
    @Override
    public List<Services> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of serviceses
     */
    @Override
    public List<Services> findAll(int start, int end, OrderByComparator<Services> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the serviceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of serviceses
     * @param end the upper bound of the range of serviceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of serviceses
     */
    @Override
    public List<Services> findAll(int start, int end, OrderByComparator<Services> orderByComparator, boolean useFinderCache)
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
        List<Services> list = null;
        if (useFinderCache)
        {
            list = (List<Services>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICES;
                sql = sql.concat(ServicesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Services>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the serviceses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Services services : findAll())
        {
            remove(services);
        }
    }


    /**
     * Returns the number of serviceses.
     *
     * @return the number of serviceses
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_SERVICES);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "ServiceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServicesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the services persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ServicesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByServiceName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByServiceName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ServiceName", "companyId"}, true);
        _finderPathCountByServiceName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ServiceName", "companyId"}, false);
        _finderPathFetchBySubscriptionTypeAndServiceIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriptionTypeAndServiceIndex",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"subscriptionType", "ServiceIndex", "companyId"}, true);
        _finderPathCountBySubscriptionTypeAndServiceIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriptionTypeAndServiceIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"subscriptionType", "ServiceIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriptionType", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriptionType", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriptionType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriptionType",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"subscriptionType", "companyId"}, true);
        _finderPathCountBySubscriptionType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriptionType",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"subscriptionType", "companyId"}, false);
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
        entityCache.removeCache(ServicesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_SERVICES = "SELECT services FROM Services services";
    private static final String _SQL_SELECT_SERVICES_WHERE = "SELECT services FROM Services services WHERE ";
    private static final String _SQL_COUNT_SERVICES = "SELECT COUNT(services) FROM Services services";
    private static final String _SQL_COUNT_SERVICES_WHERE = "SELECT COUNT(services) FROM Services services WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "services.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Services exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Services exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServicesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceIndex", "serviceName", "description", "serviceType",
            "onAddCommand", "onUpdateCommand", "onRemoveCommand", "serviceDisplayName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServicesModelArgumentsResolver implements ArgumentsResolver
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
            ServicesModelImpl servicesModelImpl = (ServicesModelImpl) baseModel;
            long columnBitmask = servicesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(servicesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= servicesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(servicesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServicesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServicesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServicesModelImpl servicesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = servicesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = servicesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}