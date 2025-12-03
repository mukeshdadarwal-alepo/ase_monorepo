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

import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsTable;
import com.alepo.se.crm.pc.model.impl.ServiceOptionsImpl;
import com.alepo.se.crm.pc.model.impl.ServiceOptionsModelImpl;
import com.alepo.se.crm.pc.service.persistence.ServiceOptionsPersistence;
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
 * The persistence implementation for the service options service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServiceOptionsPersistence.class, BasePersistence.class})
public class ServiceOptionsPersistenceImpl extends BasePersistenceImpl<ServiceOptions> implements ServiceOptionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServiceOptionsUtil</code> to access the service options persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServiceOptionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByServiceIndexAndServiceOptionName;
    private FinderPath _finderPathCountByServiceIndexAndServiceOptionName;


    /**
     * Returns the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; or throws a <code>NoSuchServiceOptionsException</code> if it could not be
     * found.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @return the matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    @Override
    public ServiceOptions findByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName) throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = fetchByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName);
        if (serviceOptions == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", serviceOptionName=");
            sb.append(serviceOptionName);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceOptionsException(sb.toString());
        }
        return serviceOptions;
    }


    /**
     * Returns the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    @Override
    public ServiceOptions fetchByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName)
    {
        return fetchByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName, true);
    }


    /**
     * Returns the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    @Override
    public ServiceOptions fetchByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName, boolean useFinderCache)
    {
        serviceOptionName = Objects.toString(serviceOptionName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serviceIndex, serviceOptionName};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByServiceIndexAndServiceOptionName, finderArgs);
        }
        if (result instanceof ServiceOptions)
        {
            ServiceOptions serviceOptions = (ServiceOptions) result;
            if ((serviceIndex != serviceOptions.getServiceIndex()) || !Objects.equals(serviceOptionName, serviceOptions.getServiceOptionName()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEINDEX_2);
            boolean bindServiceOptionName = false;
            if (serviceOptionName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEOPTIONNAME_3);
            }
            else
            {
                bindServiceOptionName = true;
                sb.append(_FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEOPTIONNAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                if (bindServiceOptionName)
                {
                    queryPos.add(serviceOptionName);
                }
                List<ServiceOptions> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByServiceIndexAndServiceOptionName, finderArgs, list);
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
                                finderArgs = new Object[]{serviceIndex, serviceOptionName};
                            }
                            _log.warn("ServiceOptionsPersistenceImpl.fetchByServiceIndexAndServiceOptionName(int, String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceOptions serviceOptions = list.get(0);
                    result = serviceOptions;
                    cacheResult(serviceOptions);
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
            return (ServiceOptions) result;
        }
    }


    /**
     * Removes the service options where serviceIndex = &#63; and serviceOptionName =
     * &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @return the service options that was removed
     */
    @Override
    public ServiceOptions removeByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName) throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = findByServiceIndexAndServiceOptionName(serviceIndex, serviceOptionName);
        return remove(serviceOptions);
    }


    /**
     * Returns the number of service optionses where serviceIndex = &#63; and
     * serviceOptionName = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionName the service option name
     * @return the number of matching service optionses
     */
    @Override
    public int countByServiceIndexAndServiceOptionName(int serviceIndex, String serviceOptionName)
    {
        serviceOptionName = Objects.toString(serviceOptionName, "");
        FinderPath finderPath = _finderPathCountByServiceIndexAndServiceOptionName;
        Object[] finderArgs = new Object[]{serviceIndex, serviceOptionName};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEINDEX_2);
            boolean bindServiceOptionName = false;
            if (serviceOptionName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEOPTIONNAME_3);
            }
            else
            {
                bindServiceOptionName = true;
                sb.append(_FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEOPTIONNAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                if (bindServiceOptionName)
                {
                    queryPos.add(serviceOptionName);
                }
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

    private static final String _FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEINDEX_2 = "serviceOptions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEOPTIONNAME_2 = "serviceOptions.serviceOptionName = ?";
    private static final String _FINDER_COLUMN_SERVICEINDEXANDSERVICEOPTIONNAME_SERVICEOPTIONNAME_3 = "(serviceOptions.serviceOptionName IS NULL OR serviceOptions.serviceOptionName = '')";
    private FinderPath _finderPathFetchByServiceOptionName;
    private FinderPath _finderPathCountByServiceOptionName;


    /**
     * Returns the service options where serviceOptionName = &#63; or throws a
     * <code>NoSuchServiceOptionsException</code> if it could not be found.
     *
     * @param serviceOptionName the service option name
     * @return the matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    @Override
    public ServiceOptions findByServiceOptionName(String serviceOptionName) throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = fetchByServiceOptionName(serviceOptionName);
        if (serviceOptions == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serviceOptionName=");
            sb.append(serviceOptionName);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceOptionsException(sb.toString());
        }
        return serviceOptions;
    }


    /**
     * Returns the service options where serviceOptionName = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceOptionName the service option name
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    @Override
    public ServiceOptions fetchByServiceOptionName(String serviceOptionName)
    {
        return fetchByServiceOptionName(serviceOptionName, true);
    }


    /**
     * Returns the service options where serviceOptionName = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceOptionName the service option name
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options, or <code>null</code> if a matching service
     *         options could not be found
     */
    @Override
    public ServiceOptions fetchByServiceOptionName(String serviceOptionName, boolean useFinderCache)
    {
        serviceOptionName = Objects.toString(serviceOptionName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serviceOptionName};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByServiceOptionName, finderArgs);
        }
        if (result instanceof ServiceOptions)
        {
            ServiceOptions serviceOptions = (ServiceOptions) result;
            if (!Objects.equals(serviceOptionName, serviceOptions.getServiceOptionName()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_SERVICEOPTIONS_WHERE);
            boolean bindServiceOptionName = false;
            if (serviceOptionName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICEOPTIONNAME_SERVICEOPTIONNAME_3);
            }
            else
            {
                bindServiceOptionName = true;
                sb.append(_FINDER_COLUMN_SERVICEOPTIONNAME_SERVICEOPTIONNAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindServiceOptionName)
                {
                    queryPos.add(serviceOptionName);
                }
                List<ServiceOptions> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByServiceOptionName, finderArgs, list);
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
                                finderArgs = new Object[]{serviceOptionName};
                            }
                            _log.warn("ServiceOptionsPersistenceImpl.fetchByServiceOptionName(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceOptions serviceOptions = list.get(0);
                    result = serviceOptions;
                    cacheResult(serviceOptions);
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
            return (ServiceOptions) result;
        }
    }


    /**
     * Removes the service options where serviceOptionName = &#63; from the database.
     *
     * @param serviceOptionName the service option name
     * @return the service options that was removed
     */
    @Override
    public ServiceOptions removeByServiceOptionName(String serviceOptionName) throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = findByServiceOptionName(serviceOptionName);
        return remove(serviceOptions);
    }


    /**
     * Returns the number of service optionses where serviceOptionName = &#63;.
     *
     * @param serviceOptionName the service option name
     * @return the number of matching service optionses
     */
    @Override
    public int countByServiceOptionName(String serviceOptionName)
    {
        serviceOptionName = Objects.toString(serviceOptionName, "");
        FinderPath finderPath = _finderPathCountByServiceOptionName;
        Object[] finderArgs = new Object[]{serviceOptionName};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SERVICEOPTIONS_WHERE);
            boolean bindServiceOptionName = false;
            if (serviceOptionName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICEOPTIONNAME_SERVICEOPTIONNAME_3);
            }
            else
            {
                bindServiceOptionName = true;
                sb.append(_FINDER_COLUMN_SERVICEOPTIONNAME_SERVICEOPTIONNAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindServiceOptionName)
                {
                    queryPos.add(serviceOptionName);
                }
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

    private static final String _FINDER_COLUMN_SERVICEOPTIONNAME_SERVICEOPTIONNAME_2 = "serviceOptions.serviceOptionName = ?";
    private static final String _FINDER_COLUMN_SERVICEOPTIONNAME_SERVICEOPTIONNAME_3 = "(serviceOptions.serviceOptionName IS NULL OR serviceOptions.serviceOptionName = '')";
    private FinderPath _finderPathWithPaginationFindByServiceOptionNames;
    private FinderPath _finderPathWithoutPaginationFindByServiceOptionNames;
    private FinderPath _finderPathCountByServiceOptionNames;


    /**
     * Returns all the service optionses where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @return the matching service optionses
     */
    @Override
    public List<ServiceOptions> findByServiceOptionNames(int serviceIndex)
    {
        return findByServiceOptionNames(serviceIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service optionses where serviceIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of matching service optionses
     */
    @Override
    public List<ServiceOptions> findByServiceOptionNames(int serviceIndex, int start, int end)
    {
        return findByServiceOptionNames(serviceIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the service optionses where serviceIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service optionses
     */
    @Override
    public List<ServiceOptions> findByServiceOptionNames(int serviceIndex, int start, int end, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return findByServiceOptionNames(serviceIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service optionses where serviceIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service optionses
     */
    @Override
    public List<ServiceOptions> findByServiceOptionNames(int serviceIndex, int start, int end, OrderByComparator<ServiceOptions> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceOptionNames;
                finderArgs = new Object[]{serviceIndex};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceOptionNames;
            finderArgs = new Object[]{serviceIndex, start, end, orderByComparator};
        }
        List<ServiceOptions> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptions>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptions serviceOptions : list)
                {
                    if (serviceIndex != serviceOptions.getServiceIndex())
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
            sb.append(_SQL_SELECT_SERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONNAMES_SERVICEINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                list = (List<ServiceOptions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service options in the ordered set where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    @Override
    public ServiceOptions findByServiceOptionNames_First(int serviceIndex, OrderByComparator<ServiceOptions> orderByComparator)
            throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = fetchByServiceOptionNames_First(serviceIndex, orderByComparator);
        if (serviceOptions != null)
        {
            return serviceOptions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append("}");
        throw new NoSuchServiceOptionsException(sb.toString());
    }


    /**
     * Returns the first service options in the ordered set where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    @Override
    public ServiceOptions fetchByServiceOptionNames_First(int serviceIndex, OrderByComparator<ServiceOptions> orderByComparator)
    {
        List<ServiceOptions> list = findByServiceOptionNames(serviceIndex, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service options in the ordered set where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options
     * @throws NoSuchServiceOptionsException if a matching service options could not be
     *             found
     */
    @Override
    public ServiceOptions findByServiceOptionNames_Last(int serviceIndex, OrderByComparator<ServiceOptions> orderByComparator)
            throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = fetchByServiceOptionNames_Last(serviceIndex, orderByComparator);
        if (serviceOptions != null)
        {
            return serviceOptions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append("}");
        throw new NoSuchServiceOptionsException(sb.toString());
    }


    /**
     * Returns the last service options in the ordered set where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options, or <code>null</code> if a matching
     *         service options could not be found
     */
    @Override
    public ServiceOptions fetchByServiceOptionNames_Last(int serviceIndex, OrderByComparator<ServiceOptions> orderByComparator)
    {
        int count = countByServiceOptionNames(serviceIndex);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptions> list = findByServiceOptionNames(serviceIndex, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service optionses before and after the current service options in the
     * ordered set where serviceIndex = &#63;.
     *
     * @param serviceOptionIndex the primary key of the current service options
     * @param serviceIndex the service index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    @Override
    public ServiceOptions[] findByServiceOptionNames_PrevAndNext(long serviceOptionIndex, int serviceIndex,
            OrderByComparator<ServiceOptions> orderByComparator) throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = findByPrimaryKey(serviceOptionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptions[] array = new ServiceOptionsImpl[3];
            array[0] = getByServiceOptionNames_PrevAndNext(session, serviceOptions, serviceIndex, orderByComparator, true);
            array[1] = serviceOptions;
            array[2] = getByServiceOptionNames_PrevAndNext(session, serviceOptions, serviceIndex, orderByComparator, false);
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


    protected ServiceOptions getByServiceOptionNames_PrevAndNext(Session session, ServiceOptions serviceOptions, int serviceIndex,
            OrderByComparator<ServiceOptions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONNAMES_SERVICEINDEX_2);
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
            sb.append(ServiceOptionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptions> list = query.list();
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
     * Removes all the service optionses where serviceIndex = &#63; from the database.
     *
     * @param serviceIndex the service index
     */
    @Override
    public void removeByServiceOptionNames(int serviceIndex)
    {
        for (ServiceOptions serviceOptions : findByServiceOptionNames(serviceIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceOptions);
        }
    }


    /**
     * Returns the number of service optionses where serviceIndex = &#63;.
     *
     * @param serviceIndex the service index
     * @return the number of matching service optionses
     */
    @Override
    public int countByServiceOptionNames(int serviceIndex)
    {
        FinderPath finderPath = _finderPathCountByServiceOptionNames;
        Object[] finderArgs = new Object[]{serviceIndex};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SERVICEOPTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONNAMES_SERVICEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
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

    private static final String _FINDER_COLUMN_SERVICEOPTIONNAMES_SERVICEINDEX_2 = "serviceOptions.serviceIndex = ?";


    public ServiceOptionsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("serviceIndex", "ServiceIndex");
        dbColumnNames.put("active", "Active");
        dbColumnNames.put("autoRenew", "AutoRenew");
        dbColumnNames.put("purchaseOption", "PurchaseOption");
        dbColumnNames.put("purchaseCount", "PurchaseCount");
        dbColumnNames.put("recurringFeeCycle", "RecurringFeeCycle");
        dbColumnNames.put("serviceOptionName", "ServiceOptionName");
        dbColumnNames.put("serviceOptionDisplayName", "ServiceOptionDisplayName");
        dbColumnNames.put("providesTokens", "ProvidesTokens");
        dbColumnNames.put("requiredTokens", "RequiredTokens");
        dbColumnNames.put("disallowedTokens", "DisallowedTokens");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("reactivationAfterDays", "ReactivationAfterDays");
        dbColumnNames.put("blockAllowed", "BlockAllowed");
        dbColumnNames.put("setupFeeInstalmentPeriod", "SetupFeeInstalmentPeriod");
        dbColumnNames.put("taxPolicyIndex", "TaxPolicyIndex");
        dbColumnNames.put("isPlanLevelTaxApplied", "ISPLANLEVELTAXAPPLIED");
        dbColumnNames.put("isPlanLevelDiscountApplied", "ISPLANLEVELDISCOUNTAPPLIED");
        dbColumnNames.put("discountPolicyIndexes", "DISCOUNTPOLICYINDEXES");
        dbColumnNames.put("commitmentPeriod", "CommitmentPeriod");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServiceOptions.class);
        setModelImplClass(ServiceOptionsImpl.class);
        setModelPKClass(long.class);
        setTable(ServiceOptionsTable.INSTANCE);
    }


    /**
     * Caches the service options in the entity cache if it is enabled.
     *
     * @param serviceOptions the service options
     */
    @Override
    public void cacheResult(ServiceOptions serviceOptions)
    {
        entityCache.putResult(ServiceOptionsImpl.class, serviceOptions.getPrimaryKey(), serviceOptions);
        finderCache.putResult(_finderPathFetchByServiceIndexAndServiceOptionName,
                new Object[]{serviceOptions.getServiceIndex(), serviceOptions.getServiceOptionName()}, serviceOptions);
        finderCache.putResult(_finderPathFetchByServiceOptionName, new Object[]{serviceOptions.getServiceOptionName()}, serviceOptions);
    }


    /**
     * Caches the service optionses in the entity cache if it is enabled.
     *
     * @param serviceOptionses the service optionses
     */
    @Override
    public void cacheResult(List<ServiceOptions> serviceOptionses)
    {
        for (ServiceOptions serviceOptions : serviceOptionses)
        {
            if (entityCache.getResult(ServiceOptionsImpl.class, serviceOptions.getPrimaryKey()) == null)
            {
                cacheResult(serviceOptions);
            }
        }
    }


    /**
     * Clears the cache for all service optionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServiceOptionsImpl.class);
        finderCache.clearCache(ServiceOptionsImpl.class);
    }


    /**
     * Clears the cache for the service options.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServiceOptions serviceOptions)
    {
        entityCache.removeResult(ServiceOptionsImpl.class, serviceOptions);
    }


    @Override
    public void clearCache(List<ServiceOptions> serviceOptionses)
    {
        for (ServiceOptions serviceOptions : serviceOptionses)
        {
            entityCache.removeResult(ServiceOptionsImpl.class, serviceOptions);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServiceOptionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServiceOptionsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ServiceOptionsModelImpl serviceOptionsModelImpl)
    {
        Object[] args = new Object[]{serviceOptionsModelImpl.getServiceIndex(), serviceOptionsModelImpl.getServiceOptionName()};
        finderCache.putResult(_finderPathCountByServiceIndexAndServiceOptionName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByServiceIndexAndServiceOptionName, args, serviceOptionsModelImpl);
        args = new Object[]{serviceOptionsModelImpl.getServiceOptionName()};
        finderCache.putResult(_finderPathCountByServiceOptionName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByServiceOptionName, args, serviceOptionsModelImpl);
    }


    /**
     * Creates a new service options with the primary key. Does not add the service
     * options to the database.
     *
     * @param serviceOptionIndex the primary key for the new service options
     * @return the new service options
     */
    @Override
    public ServiceOptions create(long serviceOptionIndex)
    {
        ServiceOptions serviceOptions = new ServiceOptionsImpl();
        serviceOptions.setNew(true);
        serviceOptions.setPrimaryKey(serviceOptionIndex);
        return serviceOptions;
    }


    /**
     * Removes the service options with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options that was removed
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    @Override
    public ServiceOptions remove(long serviceOptionIndex) throws NoSuchServiceOptionsException
    {
        return remove((Serializable) serviceOptionIndex);
    }


    /**
     * Removes the service options with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the service options
     * @return the service options that was removed
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    @Override
    public ServiceOptions remove(Serializable primaryKey) throws NoSuchServiceOptionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptions serviceOptions = (ServiceOptions) session.get(ServiceOptionsImpl.class, primaryKey);
            if (serviceOptions == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServiceOptionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serviceOptions);
        }
        catch (NoSuchServiceOptionsException noSuchEntityException)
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
    protected ServiceOptions removeImpl(ServiceOptions serviceOptions)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serviceOptions))
            {
                serviceOptions = (ServiceOptions) session.get(ServiceOptionsImpl.class, serviceOptions.getPrimaryKeyObj());
            }
            if (serviceOptions != null)
            {
                session.delete(serviceOptions);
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
        if (serviceOptions != null)
        {
            clearCache(serviceOptions);
        }
        return serviceOptions;
    }


    @Override
    public ServiceOptions updateImpl(ServiceOptions serviceOptions)
    {
        boolean isNew = serviceOptions.isNew();
        if (!(serviceOptions instanceof ServiceOptionsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serviceOptions.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serviceOptions);
                throw new IllegalArgumentException("Implement ModelWrapper in serviceOptions proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ServiceOptions implementation " + serviceOptions.getClass());
        }
        ServiceOptionsModelImpl serviceOptionsModelImpl = (ServiceOptionsModelImpl) serviceOptions;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serviceOptions);
            }
            else
            {
                serviceOptions = (ServiceOptions) session.merge(serviceOptions);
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
        entityCache.putResult(ServiceOptionsImpl.class, serviceOptionsModelImpl, false, true);
        cacheUniqueFindersCache(serviceOptionsModelImpl);
        if (isNew)
        {
            serviceOptions.setNew(false);
        }
        serviceOptions.resetOriginalValues();
        return serviceOptions;
    }


    /**
     * Returns the service options with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the service options
     * @return the service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    @Override
    public ServiceOptions findByPrimaryKey(Serializable primaryKey) throws NoSuchServiceOptionsException
    {
        ServiceOptions serviceOptions = fetchByPrimaryKey(primaryKey);
        if (serviceOptions == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServiceOptionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serviceOptions;
    }


    /**
     * Returns the service options with the primary key or throws a
     * <code>NoSuchServiceOptionsException</code> if it could not be found.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options
     * @throws NoSuchServiceOptionsException if a service options with the primary key
     *             could not be found
     */
    @Override
    public ServiceOptions findByPrimaryKey(long serviceOptionIndex) throws NoSuchServiceOptionsException
    {
        return findByPrimaryKey((Serializable) serviceOptionIndex);
    }


    /**
     * Returns the service options with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param serviceOptionIndex the primary key of the service options
     * @return the service options, or <code>null</code> if a service options with the
     *         primary key could not be found
     */
    @Override
    public ServiceOptions fetchByPrimaryKey(long serviceOptionIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceOptionIndex);
    }


    /**
     * Returns all the service optionses.
     *
     * @return the service optionses
     */
    @Override
    public List<ServiceOptions> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @return the range of service optionses
     */
    @Override
    public List<ServiceOptions> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service optionses
     */
    @Override
    public List<ServiceOptions> findAll(int start, int end, OrderByComparator<ServiceOptions> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service optionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service optionses
     * @param end the upper bound of the range of service optionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service optionses
     */
    @Override
    public List<ServiceOptions> findAll(int start, int end, OrderByComparator<ServiceOptions> orderByComparator, boolean useFinderCache)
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
        List<ServiceOptions> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptions>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICEOPTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICEOPTIONS;
                sql = sql.concat(ServiceOptionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServiceOptions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the service optionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServiceOptions serviceOptions : findAll())
        {
            remove(serviceOptions);
        }
    }


    /**
     * Returns the number of service optionses.
     *
     * @return the number of service optionses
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
                Query query = session.createQuery(_SQL_COUNT_SERVICEOPTIONS);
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
        return "ServiceOptionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICEOPTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServiceOptionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the service options persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ServiceOptionsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByServiceIndexAndServiceOptionName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByServiceIndexAndServiceOptionName",
                new String[]{Integer.class.getName(), String.class.getName()}, new String[]{"ServiceIndex", "ServiceOptionName"}, true);
        _finderPathCountByServiceIndexAndServiceOptionName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByServiceIndexAndServiceOptionName", new String[]{Integer.class.getName(), String.class.getName()},
                new String[]{"ServiceIndex", "ServiceOptionName"}, false);
        _finderPathFetchByServiceOptionName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByServiceOptionName",
                new String[]{String.class.getName()}, new String[]{"ServiceOptionName"}, true);
        _finderPathCountByServiceOptionName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOptionName",
                new String[]{String.class.getName()}, new String[]{"ServiceOptionName"}, false);
        _finderPathWithPaginationFindByServiceOptionNames = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceOptionNames",
                new String[]{Integer.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ServiceIndex"}, true);
        _finderPathWithoutPaginationFindByServiceOptionNames = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByServiceOptionNames",
                new String[]{Integer.class.getName()}, new String[]{"ServiceIndex"}, true);
        _finderPathCountByServiceOptionNames = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOptionNames",
                new String[]{Integer.class.getName()}, new String[]{"ServiceIndex"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(ServiceOptionsImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVICEOPTIONS = "SELECT serviceOptions FROM ServiceOptions serviceOptions";
    private static final String _SQL_SELECT_SERVICEOPTIONS_WHERE = "SELECT serviceOptions FROM ServiceOptions serviceOptions WHERE ";
    private static final String _SQL_COUNT_SERVICEOPTIONS = "SELECT COUNT(serviceOptions) FROM ServiceOptions serviceOptions";
    private static final String _SQL_COUNT_SERVICEOPTIONS_WHERE = "SELECT COUNT(serviceOptions) FROM ServiceOptions serviceOptions WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serviceOptions.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServiceOptions exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServiceOptions exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServiceOptionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceOptionIndex", "serviceIndex", "active", "autoRenew",
            "purchaseOption", "purchaseCount", "recurringFeeCycle", "serviceOptionName", "serviceOptionDisplayName", "providesTokens",
            "requiredTokens", "disallowedTokens", "description", "reactivationAfterDays", "blockAllowed", "setupFeeInstalmentPeriod",
            "taxPolicyIndex", "isPlanLevelTaxApplied", "isPlanLevelDiscountApplied", "discountPolicyIndexes", "commitmentPeriod"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServiceOptionsModelArgumentsResolver implements ArgumentsResolver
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
            ServiceOptionsModelImpl serviceOptionsModelImpl = (ServiceOptionsModelImpl) baseModel;
            long columnBitmask = serviceOptionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serviceOptionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serviceOptionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serviceOptionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServiceOptionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServiceOptionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServiceOptionsModelImpl serviceOptionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serviceOptionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serviceOptionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}