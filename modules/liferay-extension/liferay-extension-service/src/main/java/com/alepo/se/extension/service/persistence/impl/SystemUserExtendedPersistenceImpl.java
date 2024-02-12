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

import com.alepo.se.extension.exception.NoSuchSystemUserExtendedException;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.model.SystemUserExtendedTable;
import com.alepo.se.extension.model.impl.SystemUserExtendedImpl;
import com.alepo.se.extension.model.impl.SystemUserExtendedModelImpl;
import com.alepo.se.extension.service.persistence.SystemUserExtendedPersistence;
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
 * The persistence implementation for the system user extended service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SystemUserExtendedPersistence.class, BasePersistence.class})
public class SystemUserExtendedPersistenceImpl extends BasePersistenceImpl<SystemUserExtended> implements SystemUserExtendedPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SystemUserExtendedUtil</code> to access the system user extended persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SystemUserExtendedImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByDeviceToken;
    private FinderPath _finderPathCountByDeviceToken;


    /**
     * Returns the system user extended where deviceToken = &#63; or throws a
     * <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param deviceToken the device token
     * @return the matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    @Override
    public SystemUserExtended findByDeviceToken(String deviceToken) throws NoSuchSystemUserExtendedException
    {
        SystemUserExtended systemUserExtended = fetchByDeviceToken(deviceToken);
        if (systemUserExtended == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("deviceToken=");
            sb.append(deviceToken);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSystemUserExtendedException(sb.toString());
        }
        return systemUserExtended;
    }


    /**
     * Returns the system user extended where deviceToken = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param deviceToken the device token
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    @Override
    public SystemUserExtended fetchByDeviceToken(String deviceToken)
    {
        return fetchByDeviceToken(deviceToken, true);
    }


    /**
     * Returns the system user extended where deviceToken = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param deviceToken the device token
     * @param useFinderCache whether to use the finder cache
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    @Override
    public SystemUserExtended fetchByDeviceToken(String deviceToken, boolean useFinderCache)
    {
        deviceToken = Objects.toString(deviceToken, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{deviceToken};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByDeviceToken, finderArgs);
        }
        if (result instanceof SystemUserExtended)
        {
            SystemUserExtended systemUserExtended = (SystemUserExtended) result;
            if (!Objects.equals(deviceToken, systemUserExtended.getDeviceToken()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_SYSTEMUSEREXTENDED_WHERE);
            boolean bindDeviceToken = false;
            if (deviceToken.isEmpty())
            {
                sb.append(_FINDER_COLUMN_DEVICETOKEN_DEVICETOKEN_3);
            }
            else
            {
                bindDeviceToken = true;
                sb.append(_FINDER_COLUMN_DEVICETOKEN_DEVICETOKEN_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindDeviceToken)
                {
                    queryPos.add(deviceToken);
                }
                List<SystemUserExtended> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByDeviceToken, finderArgs, list);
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
                                finderArgs = new Object[]{deviceToken};
                            }
                            _log.warn("SystemUserExtendedPersistenceImpl.fetchByDeviceToken(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SystemUserExtended systemUserExtended = list.get(0);
                    result = systemUserExtended;
                    cacheResult(systemUserExtended);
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
            return (SystemUserExtended) result;
        }
    }


    /**
     * Removes the system user extended where deviceToken = &#63; from the database.
     *
     * @param deviceToken the device token
     * @return the system user extended that was removed
     */
    @Override
    public SystemUserExtended removeByDeviceToken(String deviceToken) throws NoSuchSystemUserExtendedException
    {
        SystemUserExtended systemUserExtended = findByDeviceToken(deviceToken);
        return remove(systemUserExtended);
    }


    /**
     * Returns the number of system user extendeds where deviceToken = &#63;.
     *
     * @param deviceToken the device token
     * @return the number of matching system user extendeds
     */
    @Override
    public int countByDeviceToken(String deviceToken)
    {
        deviceToken = Objects.toString(deviceToken, "");
        FinderPath finderPath = _finderPathCountByDeviceToken;
        Object[] finderArgs = new Object[]{deviceToken};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SYSTEMUSEREXTENDED_WHERE);
            boolean bindDeviceToken = false;
            if (deviceToken.isEmpty())
            {
                sb.append(_FINDER_COLUMN_DEVICETOKEN_DEVICETOKEN_3);
            }
            else
            {
                bindDeviceToken = true;
                sb.append(_FINDER_COLUMN_DEVICETOKEN_DEVICETOKEN_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindDeviceToken)
                {
                    queryPos.add(deviceToken);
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

    private static final String _FINDER_COLUMN_DEVICETOKEN_DEVICETOKEN_2 = "systemUserExtended.deviceToken = ?";
    private static final String _FINDER_COLUMN_DEVICETOKEN_DEVICETOKEN_3 = "(systemUserExtended.deviceToken IS NULL OR systemUserExtended.deviceToken = '')";
    private FinderPath _finderPathFetchByMobileNumber;
    private FinderPath _finderPathCountByMobileNumber;


    /**
     * Returns the system user extended where mobile = &#63; or throws a
     * <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param mobile the mobile
     * @return the matching system user extended
     * @throws NoSuchSystemUserExtendedException if a matching system user extended could
     *             not be found
     */
    @Override
    public SystemUserExtended findByMobileNumber(Long mobile) throws NoSuchSystemUserExtendedException
    {
        SystemUserExtended systemUserExtended = fetchByMobileNumber(mobile);
        if (systemUserExtended == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("mobile=");
            sb.append(mobile);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSystemUserExtendedException(sb.toString());
        }
        return systemUserExtended;
    }


    /**
     * Returns the system user extended where mobile = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param mobile the mobile
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    @Override
    public SystemUserExtended fetchByMobileNumber(Long mobile)
    {
        return fetchByMobileNumber(mobile, true);
    }


    /**
     * Returns the system user extended where mobile = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param mobile the mobile
     * @param useFinderCache whether to use the finder cache
     * @return the matching system user extended, or <code>null</code> if a matching
     *         system user extended could not be found
     */
    @Override
    public SystemUserExtended fetchByMobileNumber(Long mobile, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{mobile};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByMobileNumber, finderArgs);
        }
        if (result instanceof SystemUserExtended)
        {
            SystemUserExtended systemUserExtended = (SystemUserExtended) result;
            if (!Objects.equals(mobile, systemUserExtended.getMobile()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_SYSTEMUSEREXTENDED_WHERE);
            sb.append(_FINDER_COLUMN_MOBILENUMBER_MOBILE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(mobile.longValue());
                List<SystemUserExtended> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByMobileNumber, finderArgs, list);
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
                                finderArgs = new Object[]{mobile};
                            }
                            _log.warn("SystemUserExtendedPersistenceImpl.fetchByMobileNumber(Long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SystemUserExtended systemUserExtended = list.get(0);
                    result = systemUserExtended;
                    cacheResult(systemUserExtended);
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
            return (SystemUserExtended) result;
        }
    }


    /**
     * Removes the system user extended where mobile = &#63; from the database.
     *
     * @param mobile the mobile
     * @return the system user extended that was removed
     */
    @Override
    public SystemUserExtended removeByMobileNumber(Long mobile) throws NoSuchSystemUserExtendedException
    {
        SystemUserExtended systemUserExtended = findByMobileNumber(mobile);
        return remove(systemUserExtended);
    }


    /**
     * Returns the number of system user extendeds where mobile = &#63;.
     *
     * @param mobile the mobile
     * @return the number of matching system user extendeds
     */
    @Override
    public int countByMobileNumber(Long mobile)
    {
        FinderPath finderPath = _finderPathCountByMobileNumber;
        Object[] finderArgs = new Object[]{mobile};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SYSTEMUSEREXTENDED_WHERE);
            sb.append(_FINDER_COLUMN_MOBILENUMBER_MOBILE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(mobile.longValue());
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

    private static final String _FINDER_COLUMN_MOBILENUMBER_MOBILE_2 = "systemUserExtended.mobile = ?";


    public SystemUserExtendedPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("otpExpirationDate", "OTPExpirationDate");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customField6", "CustomField6");
        dbColumnNames.put("customField7", "CustomField7");
        dbColumnNames.put("customField8", "CustomField8");
        dbColumnNames.put("customField9", "CustomField9");
        dbColumnNames.put("customField10", "CustomField10");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("pushNotificationToken", "PushNotificationToken");
        dbColumnNames.put("pin", "Pin");
        dbColumnNames.put("mobile", "Mobile");
        dbColumnNames.put("deviceToken", "DeviceToken");
        setDBColumnNames(dbColumnNames);
        setModelClass(SystemUserExtended.class);
        setModelImplClass(SystemUserExtendedImpl.class);
        setModelPKClass(long.class);
        setTable(SystemUserExtendedTable.INSTANCE);
    }


    /**
     * Caches the system user extended in the entity cache if it is enabled.
     *
     * @param systemUserExtended the system user extended
     */
    @Override
    public void cacheResult(SystemUserExtended systemUserExtended)
    {
        entityCache.putResult(SystemUserExtendedImpl.class, systemUserExtended.getPrimaryKey(), systemUserExtended);
        finderCache.putResult(_finderPathFetchByDeviceToken, new Object[]{systemUserExtended.getDeviceToken()}, systemUserExtended);
        finderCache.putResult(_finderPathFetchByMobileNumber, new Object[]{systemUserExtended.getMobile()}, systemUserExtended);
    }


    /**
     * Caches the system user extendeds in the entity cache if it is enabled.
     *
     * @param systemUserExtendeds the system user extendeds
     */
    @Override
    public void cacheResult(List<SystemUserExtended> systemUserExtendeds)
    {
        for (SystemUserExtended systemUserExtended : systemUserExtendeds)
        {
            if (entityCache.getResult(SystemUserExtendedImpl.class, systemUserExtended.getPrimaryKey()) == null)
            {
                cacheResult(systemUserExtended);
            }
        }
    }


    /**
     * Clears the cache for all system user extendeds.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(SystemUserExtendedImpl.class);
        finderCache.clearCache(SystemUserExtendedImpl.class);
    }


    /**
     * Clears the cache for the system user extended.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SystemUserExtended systemUserExtended)
    {
        entityCache.removeResult(SystemUserExtendedImpl.class, systemUserExtended);
    }


    @Override
    public void clearCache(List<SystemUserExtended> systemUserExtendeds)
    {
        for (SystemUserExtended systemUserExtended : systemUserExtendeds)
        {
            entityCache.removeResult(SystemUserExtendedImpl.class, systemUserExtended);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(SystemUserExtendedImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(SystemUserExtendedImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SystemUserExtendedModelImpl systemUserExtendedModelImpl)
    {
        Object[] args = new Object[]{systemUserExtendedModelImpl.getDeviceToken()};
        finderCache.putResult(_finderPathCountByDeviceToken, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByDeviceToken, args, systemUserExtendedModelImpl);
        args = new Object[]{systemUserExtendedModelImpl.getMobile()};
        finderCache.putResult(_finderPathCountByMobileNumber, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByMobileNumber, args, systemUserExtendedModelImpl);
    }


    /**
     * Creates a new system user extended with the primary key. Does not add the system
     * user extended to the database.
     *
     * @param userId the primary key for the new system user extended
     * @return the new system user extended
     */
    @Override
    public SystemUserExtended create(long userId)
    {
        SystemUserExtended systemUserExtended = new SystemUserExtendedImpl();
        systemUserExtended.setNew(true);
        systemUserExtended.setPrimaryKey(userId);
        return systemUserExtended;
    }


    /**
     * Removes the system user extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended that was removed
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    @Override
    public SystemUserExtended remove(long userId) throws NoSuchSystemUserExtendedException
    {
        return remove((Serializable) userId);
    }


    /**
     * Removes the system user extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the system user extended
     * @return the system user extended that was removed
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    @Override
    public SystemUserExtended remove(Serializable primaryKey) throws NoSuchSystemUserExtendedException
    {
        Session session = null;
        try
        {
            session = openSession();
            SystemUserExtended systemUserExtended = (SystemUserExtended) session.get(SystemUserExtendedImpl.class, primaryKey);
            if (systemUserExtended == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSystemUserExtendedException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(systemUserExtended);
        }
        catch (NoSuchSystemUserExtendedException noSuchEntityException)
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
    protected SystemUserExtended removeImpl(SystemUserExtended systemUserExtended)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(systemUserExtended))
            {
                systemUserExtended = (SystemUserExtended) session.get(SystemUserExtendedImpl.class, systemUserExtended.getPrimaryKeyObj());
            }
            if (systemUserExtended != null)
            {
                session.delete(systemUserExtended);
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
        if (systemUserExtended != null)
        {
            clearCache(systemUserExtended);
        }
        return systemUserExtended;
    }


    @Override
    public SystemUserExtended updateImpl(SystemUserExtended systemUserExtended)
    {
        boolean isNew = systemUserExtended.isNew();
        if (!(systemUserExtended instanceof SystemUserExtendedModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(systemUserExtended.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(systemUserExtended);
                throw new IllegalArgumentException("Implement ModelWrapper in systemUserExtended proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SystemUserExtended implementation " + systemUserExtended.getClass());
        }
        SystemUserExtendedModelImpl systemUserExtendedModelImpl = (SystemUserExtendedModelImpl) systemUserExtended;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(systemUserExtended);
            }
            else
            {
                systemUserExtended = (SystemUserExtended) session.merge(systemUserExtended);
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
        entityCache.putResult(SystemUserExtendedImpl.class, systemUserExtendedModelImpl, false, true);
        cacheUniqueFindersCache(systemUserExtendedModelImpl);
        if (isNew)
        {
            systemUserExtended.setNew(false);
        }
        systemUserExtended.resetOriginalValues();
        return systemUserExtended;
    }


    /**
     * Returns the system user extended with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the system user extended
     * @return the system user extended
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    @Override
    public SystemUserExtended findByPrimaryKey(Serializable primaryKey) throws NoSuchSystemUserExtendedException
    {
        SystemUserExtended systemUserExtended = fetchByPrimaryKey(primaryKey);
        if (systemUserExtended == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSystemUserExtendedException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return systemUserExtended;
    }


    /**
     * Returns the system user extended with the primary key or throws a
     * <code>NoSuchSystemUserExtendedException</code> if it could not be found.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended
     * @throws NoSuchSystemUserExtendedException if a system user extended with the
     *             primary key could not be found
     */
    @Override
    public SystemUserExtended findByPrimaryKey(long userId) throws NoSuchSystemUserExtendedException
    {
        return findByPrimaryKey((Serializable) userId);
    }


    /**
     * Returns the system user extended with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param userId the primary key of the system user extended
     * @return the system user extended, or <code>null</code> if a system user extended
     *         with the primary key could not be found
     */
    @Override
    public SystemUserExtended fetchByPrimaryKey(long userId)
    {
        return fetchByPrimaryKey((Serializable) userId);
    }


    /**
     * Returns all the system user extendeds.
     *
     * @return the system user extendeds
     */
    @Override
    public List<SystemUserExtended> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @return the range of system user extendeds
     */
    @Override
    public List<SystemUserExtended> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of system user extendeds
     */
    @Override
    public List<SystemUserExtended> findAll(int start, int end, OrderByComparator<SystemUserExtended> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the system user extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SystemUserExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of system user extendeds
     * @param end the upper bound of the range of system user extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of system user extendeds
     */
    @Override
    public List<SystemUserExtended> findAll(int start, int end, OrderByComparator<SystemUserExtended> orderByComparator, boolean useFinderCache)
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
        List<SystemUserExtended> list = null;
        if (useFinderCache)
        {
            list = (List<SystemUserExtended>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SYSTEMUSEREXTENDED);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SYSTEMUSEREXTENDED;
                sql = sql.concat(SystemUserExtendedModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SystemUserExtended>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the system user extendeds from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SystemUserExtended systemUserExtended : findAll())
        {
            remove(systemUserExtended);
        }
    }


    /**
     * Returns the number of system user extendeds.
     *
     * @return the number of system user extendeds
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
                Query query = session.createQuery(_SQL_COUNT_SYSTEMUSEREXTENDED);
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
        return "userId";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SYSTEMUSEREXTENDED;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SystemUserExtendedModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the system user extended persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SystemUserExtendedModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByDeviceToken = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByDeviceToken", new String[]{String.class.getName()},
                new String[]{"DeviceToken"}, true);
        _finderPathCountByDeviceToken = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByDeviceToken",
                new String[]{String.class.getName()}, new String[]{"DeviceToken"}, false);
        _finderPathFetchByMobileNumber = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByMobileNumber", new String[]{Long.class.getName()},
                new String[]{"Mobile"}, true);
        _finderPathCountByMobileNumber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByMobileNumber",
                new String[]{Long.class.getName()}, new String[]{"Mobile"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(SystemUserExtendedImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_SYSTEMUSEREXTENDED = "SELECT systemUserExtended FROM SystemUserExtended systemUserExtended";
    private static final String _SQL_SELECT_SYSTEMUSEREXTENDED_WHERE = "SELECT systemUserExtended FROM SystemUserExtended systemUserExtended WHERE ";
    private static final String _SQL_COUNT_SYSTEMUSEREXTENDED = "SELECT COUNT(systemUserExtended) FROM SystemUserExtended systemUserExtended";
    private static final String _SQL_COUNT_SYSTEMUSEREXTENDED_WHERE = "SELECT COUNT(systemUserExtended) FROM SystemUserExtended systemUserExtended WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "systemUserExtended.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SystemUserExtended exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SystemUserExtended exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SystemUserExtendedPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"otpExpirationDate", "customField1", "customField2", "customField3", "customField4", "customField5", "customField6",
                    "customField7", "customField8", "customField9", "customField10", "customNumField1", "customNumField2", "customNumField3",
                    "customNumField4", "customNumField5", "affiliateIndex", "pushNotificationToken", "pin", "mobile", "deviceToken"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SystemUserExtendedModelArgumentsResolver implements ArgumentsResolver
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
            SystemUserExtendedModelImpl systemUserExtendedModelImpl = (SystemUserExtendedModelImpl) baseModel;
            long columnBitmask = systemUserExtendedModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(systemUserExtendedModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= systemUserExtendedModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(systemUserExtendedModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SystemUserExtendedImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SystemUserExtendedTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SystemUserExtendedModelImpl systemUserExtendedModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = systemUserExtendedModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = systemUserExtendedModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}