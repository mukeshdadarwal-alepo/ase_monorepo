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

import com.alepo.se.crm.subscriber.exception.NoSuchPortRequestsException;
import com.alepo.se.crm.subscriber.model.PortRequests;
import com.alepo.se.crm.subscriber.model.PortRequestsTable;
import com.alepo.se.crm.subscriber.model.impl.PortRequestsImpl;
import com.alepo.se.crm.subscriber.model.impl.PortRequestsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.PortRequestsPersistence;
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
 * The persistence implementation for the port requests service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PortRequestsPersistence.class, BasePersistence.class})
public class PortRequestsPersistenceImpl extends BasePersistenceImpl<PortRequests> implements PortRequestsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PortRequestsUtil</code> to access the port requests persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PortRequestsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByNumberToPort;
    private FinderPath _finderPathCountByNumberToPort;


    /**
     * Returns the port requests where numberToPort = &#63; or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param numberToPort the number to port
     * @return the matching port requests
     * @throws NoSuchPortRequestsException if a matching port requests could not be found
     */
    @Override
    public PortRequests findByNumberToPort(String numberToPort) throws NoSuchPortRequestsException
    {
        PortRequests portRequests = fetchByNumberToPort(numberToPort);
        if (portRequests == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("numberToPort=");
            sb.append(numberToPort);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPortRequestsException(sb.toString());
        }
        return portRequests;
    }


    /**
     * Returns the port requests where numberToPort = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param numberToPort the number to port
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    @Override
    public PortRequests fetchByNumberToPort(String numberToPort)
    {
        return fetchByNumberToPort(numberToPort, true);
    }


    /**
     * Returns the port requests where numberToPort = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param numberToPort the number to port
     * @param useFinderCache whether to use the finder cache
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    @Override
    public PortRequests fetchByNumberToPort(String numberToPort, boolean useFinderCache)
    {
        numberToPort = Objects.toString(numberToPort, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{numberToPort};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByNumberToPort, finderArgs);
        }
        if (result instanceof PortRequests)
        {
            PortRequests portRequests = (PortRequests) result;
            if (!Objects.equals(numberToPort, portRequests.getNumberToPort()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_PORTREQUESTS_WHERE);
            boolean bindNumberToPort = false;
            if (numberToPort.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NUMBERTOPORT_NUMBERTOPORT_3);
            }
            else
            {
                bindNumberToPort = true;
                sb.append(_FINDER_COLUMN_NUMBERTOPORT_NUMBERTOPORT_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindNumberToPort)
                {
                    queryPos.add(numberToPort);
                }
                List<PortRequests> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByNumberToPort, finderArgs, list);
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
                                finderArgs = new Object[]{numberToPort};
                            }
                            _log.warn("PortRequestsPersistenceImpl.fetchByNumberToPort(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    PortRequests portRequests = list.get(0);
                    result = portRequests;
                    cacheResult(portRequests);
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
            return (PortRequests) result;
        }
    }


    /**
     * Removes the port requests where numberToPort = &#63; from the database.
     *
     * @param numberToPort the number to port
     * @return the port requests that was removed
     */
    @Override
    public PortRequests removeByNumberToPort(String numberToPort) throws NoSuchPortRequestsException
    {
        PortRequests portRequests = findByNumberToPort(numberToPort);
        return remove(portRequests);
    }


    /**
     * Returns the number of port requestses where numberToPort = &#63;.
     *
     * @param numberToPort the number to port
     * @return the number of matching port requestses
     */
    @Override
    public int countByNumberToPort(String numberToPort)
    {
        numberToPort = Objects.toString(numberToPort, "");
        FinderPath finderPath = _finderPathCountByNumberToPort;
        Object[] finderArgs = new Object[]{numberToPort};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PORTREQUESTS_WHERE);
            boolean bindNumberToPort = false;
            if (numberToPort.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NUMBERTOPORT_NUMBERTOPORT_3);
            }
            else
            {
                bindNumberToPort = true;
                sb.append(_FINDER_COLUMN_NUMBERTOPORT_NUMBERTOPORT_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindNumberToPort)
                {
                    queryPos.add(numberToPort);
                }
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

    private static final String _FINDER_COLUMN_NUMBERTOPORT_NUMBERTOPORT_2 = "portRequests.numberToPort = ?";
    private static final String _FINDER_COLUMN_NUMBERTOPORT_NUMBERTOPORT_3 = "(portRequests.numberToPort IS NULL OR portRequests.numberToPort = '')";
    private FinderPath _finderPathFetchBySubscriberId;
    private FinderPath _finderPathCountBySubscriberId;


    /**
     * Returns the port requests where subscriberId = &#63; or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param subscriberId the subscriber ID
     * @return the matching port requests
     * @throws NoSuchPortRequestsException if a matching port requests could not be found
     */
    @Override
    public PortRequests findBySubscriberId(String subscriberId) throws NoSuchPortRequestsException
    {
        PortRequests portRequests = fetchBySubscriberId(subscriberId);
        if (portRequests == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberId=");
            sb.append(subscriberId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPortRequestsException(sb.toString());
        }
        return portRequests;
    }


    /**
     * Returns the port requests where subscriberId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    @Override
    public PortRequests fetchBySubscriberId(String subscriberId)
    {
        return fetchBySubscriberId(subscriberId, true);
    }


    /**
     * Returns the port requests where subscriberId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param subscriberId the subscriber ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching port requests, or <code>null</code> if a matching port
     *         requests could not be found
     */
    @Override
    public PortRequests fetchBySubscriberId(String subscriberId, boolean useFinderCache)
    {
        subscriberId = Objects.toString(subscriberId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberId, finderArgs);
        }
        if (result instanceof PortRequests)
        {
            PortRequests portRequests = (PortRequests) result;
            if (!Objects.equals(subscriberId, portRequests.getSubscriberId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_PORTREQUESTS_WHERE);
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
                List<PortRequests> list = query.list();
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
                                finderArgs = new Object[]{subscriberId};
                            }
                            _log.warn("PortRequestsPersistenceImpl.fetchBySubscriberId(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    PortRequests portRequests = list.get(0);
                    result = portRequests;
                    cacheResult(portRequests);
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
            return (PortRequests) result;
        }
    }


    /**
     * Removes the port requests where subscriberId = &#63; from the database.
     *
     * @param subscriberId the subscriber ID
     * @return the port requests that was removed
     */
    @Override
    public PortRequests removeBySubscriberId(String subscriberId) throws NoSuchPortRequestsException
    {
        PortRequests portRequests = findBySubscriberId(subscriberId);
        return remove(portRequests);
    }


    /**
     * Returns the number of port requestses where subscriberId = &#63;.
     *
     * @param subscriberId the subscriber ID
     * @return the number of matching port requestses
     */
    @Override
    public int countBySubscriberId(String subscriberId)
    {
        subscriberId = Objects.toString(subscriberId, "");
        FinderPath finderPath = _finderPathCountBySubscriberId;
        Object[] finderArgs = new Object[]{subscriberId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PORTREQUESTS_WHERE);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_2 = "portRequests.subscriberId = ?";
    private static final String _FINDER_COLUMN_SUBSCRIBERID_SUBSCRIBERID_3 = "(portRequests.subscriberId IS NULL OR portRequests.subscriberId = '')";


    public PortRequestsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("portRequestId", "PortRequestId");
        dbColumnNames.put("transactionId", "TransactionId");
        dbColumnNames.put("portDirection", "PortDirection");
        dbColumnNames.put("portStatus", "PortStatus");
        dbColumnNames.put("requestedPortDate", "RequestedPortDate");
        dbColumnNames.put("lastModifiedDate", "LastModifiedDate");
        dbColumnNames.put("numberToPort", "NumberToPort");
        dbColumnNames.put("customerFirstname", "CustomerFirstname");
        dbColumnNames.put("customerLastname", "CustomerLastname");
        dbColumnNames.put("subscriberId", "SubscriberId");
        dbColumnNames.put("currentProviderId", "CurrentProviderId");
        dbColumnNames.put("currentProviderName", "CurrentProviderName");
        dbColumnNames.put("accountNumber", "AccountNumber");
        dbColumnNames.put("email", "Email");
        dbColumnNames.put("contactNumber", "ContactNumber");
        dbColumnNames.put("validationPIN", "ValidationPIN");
        dbColumnNames.put("addressLine1", "AddressLine1");
        dbColumnNames.put("addressLine2", "AddressLine2");
        dbColumnNames.put("city", "City");
        dbColumnNames.put("state", "State");
        dbColumnNames.put("postalCode", "PostalCode");
        dbColumnNames.put("country", "Country");
        dbColumnNames.put("deviceId", "DeviceId");
        dbColumnNames.put("cancelDependencies", "CancelDependencies");
        dbColumnNames.put("preferredWindow", "PreferredWindow");
        dbColumnNames.put("dealerName", "DealerName");
        dbColumnNames.put("dealerContact", "DealerContact");
        dbColumnNames.put("dealerContactNo", "DealerContactNo");
        dbColumnNames.put("rejectionReason", "RejectionReason");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        dbColumnNames.put("customDateField1", "CustomDateField1");
        dbColumnNames.put("customDateField2", "CustomDateField2");
        dbColumnNames.put("customDateField3", "CustomDateField3");
        dbColumnNames.put("customDateField4", "CustomDateField4");
        dbColumnNames.put("customDateField5", "CustomDateField5");
        setDBColumnNames(dbColumnNames);
        setModelClass(PortRequests.class);
        setModelImplClass(PortRequestsImpl.class);
        setModelPKClass(long.class);
        setTable(PortRequestsTable.INSTANCE);
    }


    /**
     * Caches the port requests in the entity cache if it is enabled.
     *
     * @param portRequests the port requests
     */
    @Override
    public void cacheResult(PortRequests portRequests)
    {
        dummyEntityCache.putResult(PortRequestsImpl.class, portRequests.getPrimaryKey(), portRequests);
        dummyFinderCache.putResult(_finderPathFetchByNumberToPort, new Object[]{portRequests.getNumberToPort()}, portRequests);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberId, new Object[]{portRequests.getSubscriberId()}, portRequests);
    }


    /**
     * Caches the port requestses in the entity cache if it is enabled.
     *
     * @param portRequestses the port requestses
     */
    @Override
    public void cacheResult(List<PortRequests> portRequestses)
    {
        for (PortRequests portRequests : portRequestses)
        {
            if (dummyEntityCache.getResult(PortRequestsImpl.class, portRequests.getPrimaryKey()) == null)
            {
                cacheResult(portRequests);
            }
        }
    }


    /**
     * Clears the cache for all port requestses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PortRequestsImpl.class);
        dummyFinderCache.clearCache(PortRequestsImpl.class);
    }


    /**
     * Clears the cache for the port requests.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PortRequests portRequests)
    {
        dummyEntityCache.removeResult(PortRequestsImpl.class, portRequests);
    }


    @Override
    public void clearCache(List<PortRequests> portRequestses)
    {
        for (PortRequests portRequests : portRequestses)
        {
            dummyEntityCache.removeResult(PortRequestsImpl.class, portRequests);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PortRequestsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PortRequestsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PortRequestsModelImpl portRequestsModelImpl)
    {
        Object[] args = new Object[]{portRequestsModelImpl.getNumberToPort()};
        dummyFinderCache.putResult(_finderPathCountByNumberToPort, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByNumberToPort, args, portRequestsModelImpl);
        args = new Object[]{portRequestsModelImpl.getSubscriberId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberId, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberId, args, portRequestsModelImpl);
    }


    /**
     * Creates a new port requests with the primary key. Does not add the port requests to
     * the database.
     *
     * @param portRequestId the primary key for the new port requests
     * @return the new port requests
     */
    @Override
    public PortRequests create(long portRequestId)
    {
        PortRequests portRequests = new PortRequestsImpl();
        portRequests.setNew(true);
        portRequests.setPrimaryKey(portRequestId);
        return portRequests;
    }


    /**
     * Removes the port requests with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests that was removed
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    @Override
    public PortRequests remove(long portRequestId) throws NoSuchPortRequestsException
    {
        return remove((Serializable) portRequestId);
    }


    /**
     * Removes the port requests with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the port requests
     * @return the port requests that was removed
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    @Override
    public PortRequests remove(Serializable primaryKey) throws NoSuchPortRequestsException
    {
        Session session = null;
        try
        {
            session = openSession();
            PortRequests portRequests = (PortRequests) session.get(PortRequestsImpl.class, primaryKey);
            if (portRequests == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPortRequestsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(portRequests);
        }
        catch (NoSuchPortRequestsException noSuchEntityException)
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
    protected PortRequests removeImpl(PortRequests portRequests)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(portRequests))
            {
                portRequests = (PortRequests) session.get(PortRequestsImpl.class, portRequests.getPrimaryKeyObj());
            }
            if (portRequests != null)
            {
                session.delete(portRequests);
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
        if (portRequests != null)
        {
            clearCache(portRequests);
        }
        return portRequests;
    }


    @Override
    public PortRequests updateImpl(PortRequests portRequests)
    {
        boolean isNew = portRequests.isNew();
        if (!(portRequests instanceof PortRequestsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(portRequests.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(portRequests);
                throw new IllegalArgumentException("Implement ModelWrapper in portRequests proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PortRequests implementation " + portRequests.getClass());
        }
        PortRequestsModelImpl portRequestsModelImpl = (PortRequestsModelImpl) portRequests;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(portRequests);
            }
            else
            {
                portRequests = (PortRequests) session.merge(portRequests);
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
        dummyEntityCache.putResult(PortRequestsImpl.class, portRequestsModelImpl, false, true);
        cacheUniqueFindersCache(portRequestsModelImpl);
        if (isNew)
        {
            portRequests.setNew(false);
        }
        portRequests.resetOriginalValues();
        return portRequests;
    }


    /**
     * Returns the port requests with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the port requests
     * @return the port requests
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    @Override
    public PortRequests findByPrimaryKey(Serializable primaryKey) throws NoSuchPortRequestsException
    {
        PortRequests portRequests = fetchByPrimaryKey(primaryKey);
        if (portRequests == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPortRequestsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return portRequests;
    }


    /**
     * Returns the port requests with the primary key or throws a
     * <code>NoSuchPortRequestsException</code> if it could not be found.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests
     * @throws NoSuchPortRequestsException if a port requests with the primary key could
     *             not be found
     */
    @Override
    public PortRequests findByPrimaryKey(long portRequestId) throws NoSuchPortRequestsException
    {
        return findByPrimaryKey((Serializable) portRequestId);
    }


    /**
     * Returns the port requests with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param portRequestId the primary key of the port requests
     * @return the port requests, or <code>null</code> if a port requests with the primary
     *         key could not be found
     */
    @Override
    public PortRequests fetchByPrimaryKey(long portRequestId)
    {
        return fetchByPrimaryKey((Serializable) portRequestId);
    }


    /**
     * Returns all the port requestses.
     *
     * @return the port requestses
     */
    @Override
    public List<PortRequests> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the port requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @return the range of port requestses
     */
    @Override
    public List<PortRequests> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the port requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of port requestses
     */
    @Override
    public List<PortRequests> findAll(int start, int end, OrderByComparator<PortRequests> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the port requestses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PortRequestsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of port requestses
     * @param end the upper bound of the range of port requestses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of port requestses
     */
    @Override
    public List<PortRequests> findAll(int start, int end, OrderByComparator<PortRequests> orderByComparator, boolean useFinderCache)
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
        List<PortRequests> list = null;
        if (useFinderCache)
        {
            list = (List<PortRequests>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PORTREQUESTS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PORTREQUESTS;
                sql = sql.concat(PortRequestsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PortRequests>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the port requestses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PortRequests portRequests : findAll())
        {
            remove(portRequests);
        }
    }


    /**
     * Returns the number of port requestses.
     *
     * @return the number of port requestses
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
                Query query = session.createQuery(_SQL_COUNT_PORTREQUESTS);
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
        return "PortRequestId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PORTREQUESTS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PortRequestsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the port requests persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PortRequestsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByNumberToPort = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByNumberToPort", new String[]{String.class.getName()},
                new String[]{"NumberToPort"}, true);
        _finderPathCountByNumberToPort = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByNumberToPort",
                new String[]{String.class.getName()}, new String[]{"NumberToPort"}, false);
        _finderPathFetchBySubscriberId = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberId", new String[]{String.class.getName()},
                new String[]{"SubscriberId"}, true);
        _finderPathCountBySubscriberId = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberId",
                new String[]{String.class.getName()}, new String[]{"SubscriberId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(PortRequestsImpl.class.getName());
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
    private static final String _SQL_SELECT_PORTREQUESTS = "SELECT portRequests FROM PortRequests portRequests";
    private static final String _SQL_SELECT_PORTREQUESTS_WHERE = "SELECT portRequests FROM PortRequests portRequests WHERE ";
    private static final String _SQL_COUNT_PORTREQUESTS = "SELECT COUNT(portRequests) FROM PortRequests portRequests";
    private static final String _SQL_COUNT_PORTREQUESTS_WHERE = "SELECT COUNT(portRequests) FROM PortRequests portRequests WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "portRequests.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PortRequests exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PortRequests exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PortRequestsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"portRequestId", "transactionId", "portDirection", "portStatus",
            "requestedPortDate", "lastModifiedDate", "numberToPort", "customerFirstname", "customerLastname", "subscriberId", "currentProviderId",
            "currentProviderName", "accountNumber", "email", "contactNumber", "validationPIN", "addressLine1", "addressLine2", "city", "state",
            "postalCode", "country", "deviceId", "cancelDependencies", "preferredWindow", "dealerName", "dealerContact", "dealerContactNo",
            "rejectionReason", "customField1", "customField2", "customField3", "customField4", "customField5", "customNumField1", "customNumField2",
            "customNumField3", "customNumField4", "customNumField5", "customDateField1", "customDateField2", "customDateField3", "customDateField4",
            "customDateField5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PortRequestsModelArgumentsResolver implements ArgumentsResolver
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
            PortRequestsModelImpl portRequestsModelImpl = (PortRequestsModelImpl) baseModel;
            long columnBitmask = portRequestsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(portRequestsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= portRequestsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(portRequestsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PortRequestsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PortRequestsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PortRequestsModelImpl portRequestsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = portRequestsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = portRequestsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}