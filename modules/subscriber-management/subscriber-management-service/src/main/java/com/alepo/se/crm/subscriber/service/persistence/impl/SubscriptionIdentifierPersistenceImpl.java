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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriptionIdentifierException;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifierTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriptionIdentifierModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriptionIdentifierPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the subscription identifier service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriptionIdentifierPersistence.class, BasePersistence.class})
public class SubscriptionIdentifierPersistenceImpl extends BasePersistenceImpl<SubscriptionIdentifier> implements SubscriptionIdentifierPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriptionIdentifierUtil</code> to access the subscription identifier
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriptionIdentifierImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBySubscriberIdentifierAndSubscriptionType;
    private FinderPath _finderPathCountBySubscriberIdentifierAndSubscriptionType;


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey,
                identifierValue, subscriptionType);
        if (subscriptionIdentifier == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberIndex=");
            sb.append(subscriberIndex);
            sb.append(", identifierKey=");
            sb.append(identifierKey);
            sb.append(", identifierValue=");
            sb.append(identifierValue);
            sb.append(", subscriptionType=");
            sb.append(subscriptionType);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriptionIdentifierException(sb.toString());
        }
        return subscriptionIdentifier;
    }


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType)
    {
        return fetchBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue, subscriptionType, true);
    }


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType, boolean useFinderCache)
    {
        identifierKey = Objects.toString(identifierKey, "");
        identifierValue = Objects.toString(identifierValue, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberIndex, identifierKey, identifierValue, subscriptionType};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberIdentifierAndSubscriptionType, finderArgs);
        }
        if (result instanceof SubscriptionIdentifier)
        {
            SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) result;
            if ((subscriberIndex != subscriptionIdentifier.getSubscriberIndex())
                    || !Objects.equals(identifierKey, subscriptionIdentifier.getIdentifierKey())
                    || !Objects.equals(identifierValue, subscriptionIdentifier.getIdentifierValue())
                    || !Objects.equals(subscriptionType, subscriptionIdentifier.getSubscriptionType()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERKEY_2);
            }
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERVALUE_2);
            }
            boolean bindSubscriptionType = false;
            if (subscriptionType == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_1);
            }
            else if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
                }
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                List<SubscriptionIdentifier> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberIdentifierAndSubscriptionType, finderArgs, list);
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
                                finderArgs = new Object[]{subscriberIndex, identifierKey, identifierValue, subscriptionType};
                            }
                            _log.warn(
                                    "SubscriptionIdentifierPersistenceImpl.fetchBySubscriberIdentifierAndSubscriptionType(long, String, String, String, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriptionIdentifier subscriptionIdentifier = list.get(0);
                    result = subscriptionIdentifier;
                    cacheResult(subscriptionIdentifier);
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
            return (SubscriptionIdentifier) result;
        }
    }


    /**
     * Removes the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; and subscriptionType = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @return the subscription identifier that was removed
     */
    @Override
    public SubscriptionIdentifier removeBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = findBySubscriberIdentifierAndSubscriptionType(subscriberIndex, identifierKey, identifierValue,
                subscriptionType);
        return remove(subscriptionIdentifier);
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and identifierValue = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param subscriptionType the subscription type
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countBySubscriberIdentifierAndSubscriptionType(long subscriberIndex, String identifierKey, String identifierValue,
            String subscriptionType)
    {
        identifierKey = Objects.toString(identifierKey, "");
        identifierValue = Objects.toString(identifierValue, "");
        FinderPath finderPath = _finderPathCountBySubscriberIdentifierAndSubscriptionType;
        Object[] finderArgs = new Object[]{subscriberIndex, identifierKey, identifierValue, subscriptionType};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERKEY_2);
            }
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERVALUE_2);
            }
            boolean bindSubscriptionType = false;
            if (subscriptionType == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_1);
            }
            else if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
                }
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIBERINDEX_2 = "subscriptionIdentifier.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERKEY_2 = "subscriptionIdentifier.identifierKey = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERKEY_3 = "(subscriptionIdentifier.identifierKey IS NULL OR subscriptionIdentifier.identifierKey = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERVALUE_2 = "subscriptionIdentifier.identifierValue = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_IDENTIFIERVALUE_3 = "(subscriptionIdentifier.identifierValue IS NULL OR subscriptionIdentifier.identifierValue = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_1 = "subscriptionIdentifier.subscriptionType IS NULL";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_2 = "subscriptionIdentifier.subscriptionType = ?";
    private static final String _FINDER_COLUMN_SUBSCRIBERIDENTIFIERANDSUBSCRIPTIONTYPE_SUBSCRIPTIONTYPE_3 = "(subscriptionIdentifier.subscriptionType IS NULL OR subscriptionIdentifier.subscriptionType = '')";
    private FinderPath _finderPathFetchBySubscriberAndIdentifier;
    private FinderPath _finderPathCountBySubscriberAndIdentifier;


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
            throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
        if (subscriptionIdentifier == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberIndex=");
            sb.append(subscriberIndex);
            sb.append(", identifierKey=");
            sb.append(identifierKey);
            sb.append(", identifierValue=");
            sb.append(identifierValue);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriptionIdentifierException(sb.toString());
        }
        return subscriptionIdentifier;
    }


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
    {
        return fetchBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue, true);
    }


    /**
     * Returns the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue,
            boolean useFinderCache)
    {
        identifierKey = Objects.toString(identifierKey, "");
        identifierValue = Objects.toString(identifierValue, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberIndex, identifierKey, identifierValue};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberAndIdentifier, finderArgs);
        }
        if (result instanceof SubscriptionIdentifier)
        {
            SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) result;
            if ((subscriberIndex != subscriptionIdentifier.getSubscriberIndex())
                    || !Objects.equals(identifierKey, subscriptionIdentifier.getIdentifierKey())
                    || !Objects.equals(identifierValue, subscriptionIdentifier.getIdentifierValue()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERKEY_2);
            }
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERVALUE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
                }
                List<SubscriptionIdentifier> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberAndIdentifier, finderArgs, list);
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
                                finderArgs = new Object[]{subscriberIndex, identifierKey, identifierValue};
                            }
                            _log.warn(
                                    "SubscriptionIdentifierPersistenceImpl.fetchBySubscriberAndIdentifier(long, String, String, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriptionIdentifier subscriptionIdentifier = list.get(0);
                    result = subscriptionIdentifier;
                    cacheResult(subscriptionIdentifier);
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
            return (SubscriptionIdentifier) result;
        }
    }


    /**
     * Removes the subscription identifier where subscriberIndex = &#63; and identifierKey
     * = &#63; and identifierValue = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the subscription identifier that was removed
     */
    @Override
    public SubscriptionIdentifier removeBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
            throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = findBySubscriberAndIdentifier(subscriberIndex, identifierKey, identifierValue);
        return remove(subscriptionIdentifier);
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and identifierValue = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countBySubscriberAndIdentifier(long subscriberIndex, String identifierKey, String identifierValue)
    {
        identifierKey = Objects.toString(identifierKey, "");
        identifierValue = Objects.toString(identifierValue, "");
        FinderPath finderPath = _finderPathCountBySubscriberAndIdentifier;
        Object[] finderArgs = new Object[]{subscriberIndex, identifierKey, identifierValue};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERKEY_2);
            }
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERVALUE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_SUBSCRIBERINDEX_2 = "subscriptionIdentifier.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERKEY_2 = "subscriptionIdentifier.identifierKey = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERKEY_3 = "(subscriptionIdentifier.identifierKey IS NULL OR subscriptionIdentifier.identifierKey = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERVALUE_2 = "subscriptionIdentifier.identifierValue = ?";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIER_IDENTIFIERVALUE_3 = "(subscriptionIdentifier.identifierValue IS NULL OR subscriptionIdentifier.identifierValue = '')";
    private FinderPath _finderPathWithPaginationFindBySubscriberTypeAndIdentifier;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberTypeAndIdentifier;
    private FinderPath _finderPathCountBySubscriberTypeAndIdentifier;


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @return the matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        return findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            int start, int end)
    {
        return findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType,
            int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        identifierKey = Objects.toString(identifierKey, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberTypeAndIdentifier;
                finderArgs = new Object[]{subscriberIndex, identifierKey, subscriptionType};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberTypeAndIdentifier;
            finderArgs = new Object[]{subscriberIndex, identifierKey, subscriptionType, start, end, orderByComparator};
        }
        List<SubscriptionIdentifier> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriptionIdentifier>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriptionIdentifier subscriptionIdentifier : list)
                {
                    if ((subscriberIndex != subscriptionIdentifier.getSubscriberIndex())
                            || !identifierKey.equals(subscriptionIdentifier.getIdentifierKey())
                            || !Objects.equals(subscriptionType, subscriptionIdentifier.getSubscriptionType()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_2);
            }
            boolean bindSubscriptionType = false;
            if (subscriptionType == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_1);
            }
            else if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_2);
            }
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                list = (List<SubscriptionIdentifier>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberTypeAndIdentifier_First(long subscriberIndex, String identifierKey, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberTypeAndIdentifier_First(subscriberIndex, identifierKey, subscriptionType,
                orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", identifierKey=");
        sb.append(identifierKey);
        sb.append(", subscriptionType=");
        sb.append(subscriptionType);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberTypeAndIdentifier_First(long subscriberIndex, String identifierKey, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        List<SubscriptionIdentifier> list = findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberTypeAndIdentifier_Last(long subscriberIndex, String identifierKey, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberTypeAndIdentifier_Last(subscriberIndex, identifierKey, subscriptionType,
                orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", identifierKey=");
        sb.append(identifierKey);
        sb.append(", subscriptionType=");
        sb.append(subscriptionType);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberTypeAndIdentifier_Last(long subscriberIndex, String identifierKey, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        int count = countBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType);
        if (count == 0)
        {
            return null;
        }
        List<SubscriptionIdentifier> list = findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and identifierKey =
     * &#63; and subscriptionType = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier[] findBySubscriberTypeAndIdentifier_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String identifierKey, String subscriptionType, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException
    {
        identifierKey = Objects.toString(identifierKey, "");
        SubscriptionIdentifier subscriptionIdentifier = findByPrimaryKey(subscriptionIdentifierIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriptionIdentifier[] array = new SubscriptionIdentifierImpl[3];
            array[0] = getBySubscriberTypeAndIdentifier_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, identifierKey, subscriptionType,
                    orderByComparator, true);
            array[1] = subscriptionIdentifier;
            array[2] = getBySubscriberTypeAndIdentifier_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, identifierKey, subscriptionType,
                    orderByComparator, false);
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


    protected SubscriptionIdentifier getBySubscriberTypeAndIdentifier_PrevAndNext(Session session, SubscriptionIdentifier subscriptionIdentifier,
            long subscriberIndex, String identifierKey, String subscriptionType, OrderByComparator<SubscriptionIdentifier> orderByComparator,
            boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIBERINDEX_2);
        boolean bindIdentifierKey = false;
        if (identifierKey.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_3);
        }
        else
        {
            bindIdentifierKey = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_2);
        }
        boolean bindSubscriptionType = false;
        if (subscriptionType == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_1);
        }
        else if (subscriptionType.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_3);
        }
        else
        {
            bindSubscriptionType = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_2);
        }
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
            sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        if (bindIdentifierKey)
        {
            queryPos.add(identifierKey);
        }
        if (bindSubscriptionType)
        {
            queryPos.add(subscriptionType);
        }
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriptionIdentifier))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriptionIdentifier> list = query.list();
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
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and subscriptionType = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     */
    @Override
    public void removeBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        for (SubscriptionIdentifier subscriptionIdentifier : findBySubscriberTypeAndIdentifier(subscriberIndex, identifierKey, subscriptionType,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriptionIdentifier);
        }
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param subscriptionType the subscription type
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countBySubscriberTypeAndIdentifier(long subscriberIndex, String identifierKey, String subscriptionType)
    {
        identifierKey = Objects.toString(identifierKey, "");
        FinderPath finderPath = _finderPathCountBySubscriberTypeAndIdentifier;
        Object[] finderArgs = new Object[]{subscriberIndex, identifierKey, subscriptionType};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_2);
            }
            boolean bindSubscriptionType = false;
            if (subscriptionType == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_1);
            }
            else if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIBERINDEX_2 = "subscriptionIdentifier.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_2 = "subscriptionIdentifier.identifierKey = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_IDENTIFIERKEY_3 = "(subscriptionIdentifier.identifierKey IS NULL OR subscriptionIdentifier.identifierKey = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_1 = "subscriptionIdentifier.subscriptionType IS NULL";
    private static final String _FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_2 = "subscriptionIdentifier.subscriptionType = ?";
    private static final String _FINDER_COLUMN_SUBSCRIBERTYPEANDIDENTIFIER_SUBSCRIPTIONTYPE_3 = "(subscriptionIdentifier.subscriptionType IS NULL OR subscriptionIdentifier.subscriptionType = '')";
    private FinderPath _finderPathWithPaginationFindBySubscriberIndexAndType;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndexAndType;
    private FinderPath _finderPathCountBySubscriberIndexAndType;


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @return the matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType)
    {
        return findBySubscriberIndexAndType(subscriberIndex, subscriptionType, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and subscriptionType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, int start, int end)
    {
        return findBySubscriberIndexAndType(subscriberIndex, subscriptionType, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and subscriptionType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return findBySubscriberIndexAndType(subscriberIndex, subscriptionType, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and subscriptionType = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndexAndType(long subscriberIndex, String subscriptionType, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberIndexAndType;
                finderArgs = new Object[]{subscriberIndex, subscriptionType};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberIndexAndType;
            finderArgs = new Object[]{subscriberIndex, subscriptionType, start, end, orderByComparator};
        }
        List<SubscriptionIdentifier> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriptionIdentifier>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriptionIdentifier subscriptionIdentifier : list)
                {
                    if ((subscriberIndex != subscriptionIdentifier.getSubscriberIndex())
                            || !Objects.equals(subscriptionType, subscriptionIdentifier.getSubscriptionType()))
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
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIBERINDEX_2);
            boolean bindSubscriptionType = false;
            if (subscriptionType == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_1);
            }
            else if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_2);
            }
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
                }
                list = (List<SubscriptionIdentifier>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberIndexAndType_First(long subscriberIndex, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberIndexAndType_First(subscriberIndex, subscriptionType, orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", subscriptionType=");
        sb.append(subscriptionType);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberIndexAndType_First(long subscriberIndex, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        List<SubscriptionIdentifier> list = findBySubscriberIndexAndType(subscriberIndex, subscriptionType, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberIndexAndType_Last(long subscriberIndex, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberIndexAndType_Last(subscriberIndex, subscriptionType, orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", subscriptionType=");
        sb.append(subscriptionType);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberIndexAndType_Last(long subscriberIndex, String subscriptionType,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        int count = countBySubscriberIndexAndType(subscriberIndex, subscriptionType);
        if (count == 0)
        {
            return null;
        }
        List<SubscriptionIdentifier> list = findBySubscriberIndexAndType(subscriberIndex, subscriptionType, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and subscriptionType =
     * &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier[] findBySubscriberIndexAndType_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String subscriptionType, OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = findByPrimaryKey(subscriptionIdentifierIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriptionIdentifier[] array = new SubscriptionIdentifierImpl[3];
            array[0] = getBySubscriberIndexAndType_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, subscriptionType, orderByComparator,
                    true);
            array[1] = subscriptionIdentifier;
            array[2] = getBySubscriberIndexAndType_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, subscriptionType, orderByComparator,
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


    protected SubscriptionIdentifier getBySubscriberIndexAndType_PrevAndNext(Session session, SubscriptionIdentifier subscriptionIdentifier,
            long subscriberIndex, String subscriptionType, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIBERINDEX_2);
        boolean bindSubscriptionType = false;
        if (subscriptionType == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_1);
        }
        else if (subscriptionType.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_3);
        }
        else
        {
            bindSubscriptionType = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_2);
        }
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
            sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        if (bindSubscriptionType)
        {
            queryPos.add(subscriptionType);
        }
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriptionIdentifier))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriptionIdentifier> list = query.list();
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
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     */
    @Override
    public void removeBySubscriberIndexAndType(long subscriberIndex, String subscriptionType)
    {
        for (SubscriptionIdentifier subscriptionIdentifier : findBySubscriberIndexAndType(subscriberIndex, subscriptionType, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(subscriptionIdentifier);
        }
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * subscriptionType = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param subscriptionType the subscription type
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countBySubscriberIndexAndType(long subscriberIndex, String subscriptionType)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndexAndType;
        Object[] finderArgs = new Object[]{subscriberIndex, subscriptionType};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIBERINDEX_2);
            boolean bindSubscriptionType = false;
            if (subscriptionType == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_1);
            }
            else if (subscriptionType.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_3);
            }
            else
            {
                bindSubscriptionType = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindSubscriptionType)
                {
                    queryPos.add(subscriptionType);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIBERINDEX_2 = "subscriptionIdentifier.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_1 = "subscriptionIdentifier.subscriptionType IS NULL";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_2 = "subscriptionIdentifier.subscriptionType = ?";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDTYPE_SUBSCRIPTIONTYPE_3 = "(subscriptionIdentifier.subscriptionType IS NULL OR subscriptionIdentifier.subscriptionType = '')";
    private FinderPath _finderPathWithPaginationFindBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex)
    {
        return findBySubscriberIndex(subscriberIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, int start, int end)
    {
        return findBySubscriberIndex(subscriberIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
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
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return findBySubscriberIndex(subscriberIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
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
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberIndex(long subscriberIndex, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberIndex;
                finderArgs = new Object[]{subscriberIndex};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberIndex;
            finderArgs = new Object[]{subscriberIndex, start, end, orderByComparator};
        }
        List<SubscriptionIdentifier> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriptionIdentifier>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriptionIdentifier subscriptionIdentifier : list)
                {
                    if (subscriberIndex != subscriptionIdentifier.getSubscriberIndex())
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
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                list = (List<SubscriptionIdentifier>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberIndex_First(long subscriberIndex, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberIndex_First(subscriberIndex, orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberIndex_First(long subscriberIndex, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        List<SubscriptionIdentifier> list = findBySubscriberIndex(subscriberIndex, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberIndex_Last(long subscriberIndex, OrderByComparator<SubscriptionIdentifier> orderByComparator)
            throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberIndex_Last(subscriberIndex, orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberIndex_Last(long subscriberIndex, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        int count = countBySubscriberIndex(subscriberIndex);
        if (count == 0)
        {
            return null;
        }
        List<SubscriptionIdentifier> list = findBySubscriberIndex(subscriberIndex, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier[] findBySubscriberIndex_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = findByPrimaryKey(subscriptionIdentifierIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriptionIdentifier[] array = new SubscriptionIdentifierImpl[3];
            array[0] = getBySubscriberIndex_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, orderByComparator, true);
            array[1] = subscriptionIdentifier;
            array[2] = getBySubscriberIndex_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, orderByComparator, false);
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


    protected SubscriptionIdentifier getBySubscriberIndex_PrevAndNext(Session session, SubscriptionIdentifier subscriptionIdentifier,
            long subscriberIndex, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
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
            sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriptionIdentifier))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriptionIdentifier> list = query.list();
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
     * Removes all the subscription identifiers where subscriberIndex = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     */
    @Override
    public void removeBySubscriberIndex(long subscriberIndex)
    {
        for (SubscriptionIdentifier subscriptionIdentifier : findBySubscriberIndex(subscriberIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriptionIdentifier);
        }
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countBySubscriberIndex(long subscriberIndex)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndex;
        Object[] finderArgs = new Object[]{subscriberIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "subscriptionIdentifier.subscriberIndex = ?";
    private FinderPath _finderPathFetchByIdentifierKeyAndValue;
    private FinderPath _finderPathCountByIdentifierKeyAndValue;


    /**
     * Returns the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; or throws a <code>NoSuchSubscriptionIdentifierException</code> if it could
     * not be found.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findByIdentifierKeyAndValue(String identifierKey, String identifierValue)
            throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchByIdentifierKeyAndValue(identifierKey, identifierValue);
        if (subscriptionIdentifier == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("identifierKey=");
            sb.append(identifierKey);
            sb.append(", identifierValue=");
            sb.append(identifierValue);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriptionIdentifierException(sb.toString());
        }
        return subscriptionIdentifier;
    }


    /**
     * Returns the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchByIdentifierKeyAndValue(String identifierKey, String identifierValue)
    {
        return fetchByIdentifierKeyAndValue(identifierKey, identifierValue, true);
    }


    /**
     * Returns the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchByIdentifierKeyAndValue(String identifierKey, String identifierValue, boolean useFinderCache)
    {
        identifierKey = Objects.toString(identifierKey, "");
        identifierValue = Objects.toString(identifierValue, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{identifierKey, identifierValue};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByIdentifierKeyAndValue, finderArgs);
        }
        if (result instanceof SubscriptionIdentifier)
        {
            SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) result;
            if (!Objects.equals(identifierKey, subscriptionIdentifier.getIdentifierKey())
                    || !Objects.equals(identifierValue, subscriptionIdentifier.getIdentifierValue()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERKEY_2);
            }
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERVALUE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
                }
                List<SubscriptionIdentifier> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByIdentifierKeyAndValue, finderArgs, list);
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
                                finderArgs = new Object[]{identifierKey, identifierValue};
                            }
                            _log.warn("SubscriptionIdentifierPersistenceImpl.fetchByIdentifierKeyAndValue(String, String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriptionIdentifier subscriptionIdentifier = list.get(0);
                    result = subscriptionIdentifier;
                    cacheResult(subscriptionIdentifier);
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
            return (SubscriptionIdentifier) result;
        }
    }


    /**
     * Removes the subscription identifier where identifierKey = &#63; and identifierValue
     * = &#63; from the database.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the subscription identifier that was removed
     */
    @Override
    public SubscriptionIdentifier removeByIdentifierKeyAndValue(String identifierKey, String identifierValue)
            throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = findByIdentifierKeyAndValue(identifierKey, identifierValue);
        return remove(subscriptionIdentifier);
    }


    /**
     * Returns the number of subscription identifiers where identifierKey = &#63; and
     * identifierValue = &#63;.
     *
     * @param identifierKey the identifier key
     * @param identifierValue the identifier value
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countByIdentifierKeyAndValue(String identifierKey, String identifierValue)
    {
        identifierKey = Objects.toString(identifierKey, "");
        identifierValue = Objects.toString(identifierValue, "");
        FinderPath finderPath = _finderPathCountByIdentifierKeyAndValue;
        Object[] finderArgs = new Object[]{identifierKey, identifierValue};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERKEY_2);
            }
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERVALUE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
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

    private static final String _FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERKEY_2 = "subscriptionIdentifier.identifierKey = ? AND ";
    private static final String _FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERKEY_3 = "(subscriptionIdentifier.identifierKey IS NULL OR subscriptionIdentifier.identifierKey = '') AND ";
    private static final String _FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERVALUE_2 = "subscriptionIdentifier.identifierValue = ?";
    private static final String _FINDER_COLUMN_IDENTIFIERKEYANDVALUE_IDENTIFIERVALUE_3 = "(subscriptionIdentifier.identifierValue IS NULL OR subscriptionIdentifier.identifierValue = '')";
    private FinderPath _finderPathWithPaginationFindBySubscriberAndIdentifierKey;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberAndIdentifierKey;
    private FinderPath _finderPathCountBySubscriberAndIdentifierKey;


    /**
     * Returns all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @return the matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        return findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscription identifiers where subscriberIndex = &#63;
     * and identifierKey = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, int start, int end)
    {
        return findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscription identifiers where subscriberIndex
     * = &#63; and identifierKey = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey, int start, int end,
            OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean useFinderCache)
    {
        identifierKey = Objects.toString(identifierKey, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberAndIdentifierKey;
                finderArgs = new Object[]{subscriberIndex, identifierKey};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberAndIdentifierKey;
            finderArgs = new Object[]{subscriberIndex, identifierKey, start, end, orderByComparator};
        }
        List<SubscriptionIdentifier> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriptionIdentifier>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriptionIdentifier subscriptionIdentifier : list)
                {
                    if ((subscriberIndex != subscriptionIdentifier.getSubscriberIndex())
                            || !identifierKey.equals(subscriptionIdentifier.getIdentifierKey()))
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
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_2);
            }
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
                }
                list = (List<SubscriptionIdentifier>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberAndIdentifierKey_First(long subscriberIndex, String identifierKey,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberAndIdentifierKey_First(subscriberIndex, identifierKey, orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", identifierKey=");
        sb.append(identifierKey);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the first subscription identifier in the ordered set where subscriberIndex
     * = &#63; and identifierKey = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberAndIdentifierKey_First(long subscriberIndex, String identifierKey,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        List<SubscriptionIdentifier> list = findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findBySubscriberAndIdentifierKey_Last(long subscriberIndex, String identifierKey,
            OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchBySubscriberAndIdentifierKey_Last(subscriberIndex, identifierKey, orderByComparator);
        if (subscriptionIdentifier != null)
        {
            return subscriptionIdentifier;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", identifierKey=");
        sb.append(identifierKey);
        sb.append("}");
        throw new NoSuchSubscriptionIdentifierException(sb.toString());
    }


    /**
     * Returns the last subscription identifier in the ordered set where subscriberIndex =
     * &#63; and identifierKey = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscription identifier, or <code>null</code> if a
     *         matching subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchBySubscriberAndIdentifierKey_Last(long subscriberIndex, String identifierKey,
            OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        int count = countBySubscriberAndIdentifierKey(subscriberIndex, identifierKey);
        if (count == 0)
        {
            return null;
        }
        List<SubscriptionIdentifier> list = findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscription identifiers before and after the current subscription
     * identifier in the ordered set where subscriberIndex = &#63; and identifierKey =
     * &#63;.
     *
     * @param subscriptionIdentifierIndex the primary key of the current subscription
     *            identifier
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier[] findBySubscriberAndIdentifierKey_PrevAndNext(long subscriptionIdentifierIndex, long subscriberIndex,
            String identifierKey, OrderByComparator<SubscriptionIdentifier> orderByComparator) throws NoSuchSubscriptionIdentifierException
    {
        identifierKey = Objects.toString(identifierKey, "");
        SubscriptionIdentifier subscriptionIdentifier = findByPrimaryKey(subscriptionIdentifierIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriptionIdentifier[] array = new SubscriptionIdentifierImpl[3];
            array[0] = getBySubscriberAndIdentifierKey_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, identifierKey, orderByComparator,
                    true);
            array[1] = subscriptionIdentifier;
            array[2] = getBySubscriberAndIdentifierKey_PrevAndNext(session, subscriptionIdentifier, subscriberIndex, identifierKey, orderByComparator,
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


    protected SubscriptionIdentifier getBySubscriberAndIdentifierKey_PrevAndNext(Session session, SubscriptionIdentifier subscriptionIdentifier,
            long subscriberIndex, String identifierKey, OrderByComparator<SubscriptionIdentifier> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_SUBSCRIBERINDEX_2);
        boolean bindIdentifierKey = false;
        if (identifierKey.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_3);
        }
        else
        {
            bindIdentifierKey = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_2);
        }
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
            sb.append(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        if (bindIdentifierKey)
        {
            queryPos.add(identifierKey);
        }
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriptionIdentifier))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriptionIdentifier> list = query.list();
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
     * Removes all the subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     */
    @Override
    public void removeBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        for (SubscriptionIdentifier subscriptionIdentifier : findBySubscriberAndIdentifierKey(subscriberIndex, identifierKey, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(subscriptionIdentifier);
        }
    }


    /**
     * Returns the number of subscription identifiers where subscriberIndex = &#63; and
     * identifierKey = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param identifierKey the identifier key
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countBySubscriberAndIdentifierKey(long subscriberIndex, String identifierKey)
    {
        identifierKey = Objects.toString(identifierKey, "");
        FinderPath finderPath = _finderPathCountBySubscriberAndIdentifierKey;
        Object[] finderArgs = new Object[]{subscriberIndex, identifierKey};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_SUBSCRIBERINDEX_2);
            boolean bindIdentifierKey = false;
            if (identifierKey.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_3);
            }
            else
            {
                bindIdentifierKey = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                if (bindIdentifierKey)
                {
                    queryPos.add(identifierKey);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_SUBSCRIBERINDEX_2 = "subscriptionIdentifier.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_2 = "subscriptionIdentifier.identifierKey = ?";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDIDENTIFIERKEY_IDENTIFIERKEY_3 = "(subscriptionIdentifier.identifierKey IS NULL OR subscriptionIdentifier.identifierKey = '')";
    private FinderPath _finderPathFetchByIdentifierValue;
    private FinderPath _finderPathCountByIdentifierValue;


    /**
     * Returns the subscription identifier where identifierValue = &#63; or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param identifierValue the identifier value
     * @return the matching subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a matching subscription identifier
     *             could not be found
     */
    @Override
    public SubscriptionIdentifier findByIdentifierValue(String identifierValue) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchByIdentifierValue(identifierValue);
        if (subscriptionIdentifier == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("identifierValue=");
            sb.append(identifierValue);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchSubscriptionIdentifierException(sb.toString());
        }
        return subscriptionIdentifier;
    }


    /**
     * Returns the subscription identifier where identifierValue = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param identifierValue the identifier value
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchByIdentifierValue(String identifierValue)
    {
        return fetchByIdentifierValue(identifierValue, true);
    }


    /**
     * Returns the subscription identifier where identifierValue = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param identifierValue the identifier value
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscription identifier, or <code>null</code> if a matching
     *         subscription identifier could not be found
     */
    @Override
    public SubscriptionIdentifier fetchByIdentifierValue(String identifierValue, boolean useFinderCache)
    {
        identifierValue = Objects.toString(identifierValue, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{identifierValue};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByIdentifierValue, finderArgs);
        }
        if (result instanceof SubscriptionIdentifier)
        {
            SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) result;
            if (!Objects.equals(identifierValue, subscriptionIdentifier.getIdentifierValue()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE);
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_IDENTIFIERVALUE_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_IDENTIFIERVALUE_IDENTIFIERVALUE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
                }
                List<SubscriptionIdentifier> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByIdentifierValue, finderArgs, list);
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
                                finderArgs = new Object[]{identifierValue};
                            }
                            _log.warn("SubscriptionIdentifierPersistenceImpl.fetchByIdentifierValue(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriptionIdentifier subscriptionIdentifier = list.get(0);
                    result = subscriptionIdentifier;
                    cacheResult(subscriptionIdentifier);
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
            return (SubscriptionIdentifier) result;
        }
    }


    /**
     * Removes the subscription identifier where identifierValue = &#63; from the
     * database.
     *
     * @param identifierValue the identifier value
     * @return the subscription identifier that was removed
     */
    @Override
    public SubscriptionIdentifier removeByIdentifierValue(String identifierValue) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = findByIdentifierValue(identifierValue);
        return remove(subscriptionIdentifier);
    }


    /**
     * Returns the number of subscription identifiers where identifierValue = &#63;.
     *
     * @param identifierValue the identifier value
     * @return the number of matching subscription identifiers
     */
    @Override
    public int countByIdentifierValue(String identifierValue)
    {
        identifierValue = Objects.toString(identifierValue, "");
        FinderPath finderPath = _finderPathCountByIdentifierValue;
        Object[] finderArgs = new Object[]{identifierValue};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE);
            boolean bindIdentifierValue = false;
            if (identifierValue.isEmpty())
            {
                sb.append(_FINDER_COLUMN_IDENTIFIERVALUE_IDENTIFIERVALUE_3);
            }
            else
            {
                bindIdentifierValue = true;
                sb.append(_FINDER_COLUMN_IDENTIFIERVALUE_IDENTIFIERVALUE_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindIdentifierValue)
                {
                    queryPos.add(identifierValue);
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

    private static final String _FINDER_COLUMN_IDENTIFIERVALUE_IDENTIFIERVALUE_2 = "subscriptionIdentifier.identifierValue = ?";
    private static final String _FINDER_COLUMN_IDENTIFIERVALUE_IDENTIFIERVALUE_3 = "(subscriptionIdentifier.identifierValue IS NULL OR subscriptionIdentifier.identifierValue = '')";


    public SubscriptionIdentifierPersistenceImpl()
    {
        setModelClass(SubscriptionIdentifier.class);
        setModelImplClass(SubscriptionIdentifierImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriptionIdentifierTable.INSTANCE);
    }


    /**
     * Caches the subscription identifier in the entity cache if it is enabled.
     *
     * @param subscriptionIdentifier the subscription identifier
     */
    @Override
    public void cacheResult(SubscriptionIdentifier subscriptionIdentifier)
    {
        dummyEntityCache.putResult(SubscriptionIdentifierImpl.class, subscriptionIdentifier.getPrimaryKey(), subscriptionIdentifier);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIdentifierAndSubscriptionType,
                new Object[]{subscriptionIdentifier.getSubscriberIndex(), subscriptionIdentifier.getIdentifierKey(),
                        subscriptionIdentifier.getIdentifierValue(), subscriptionIdentifier.getSubscriptionType()},
                subscriptionIdentifier);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAndIdentifier, new Object[]{subscriptionIdentifier.getSubscriberIndex(),
                subscriptionIdentifier.getIdentifierKey(), subscriptionIdentifier.getIdentifierValue()}, subscriptionIdentifier);
        dummyFinderCache.putResult(_finderPathFetchByIdentifierKeyAndValue,
                new Object[]{subscriptionIdentifier.getIdentifierKey(), subscriptionIdentifier.getIdentifierValue()}, subscriptionIdentifier);
        dummyFinderCache.putResult(_finderPathFetchByIdentifierValue, new Object[]{subscriptionIdentifier.getIdentifierValue()},
                subscriptionIdentifier);
    }


    /**
     * Caches the subscription identifiers in the entity cache if it is enabled.
     *
     * @param subscriptionIdentifiers the subscription identifiers
     */
    @Override
    public void cacheResult(List<SubscriptionIdentifier> subscriptionIdentifiers)
    {
        for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifiers)
        {
            if (dummyEntityCache.getResult(SubscriptionIdentifierImpl.class, subscriptionIdentifier.getPrimaryKey()) == null)
            {
                cacheResult(subscriptionIdentifier);
            }
        }
    }


    /**
     * Clears the cache for all subscription identifiers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriptionIdentifierImpl.class);
        dummyFinderCache.clearCache(SubscriptionIdentifierImpl.class);
    }


    /**
     * Clears the cache for the subscription identifier.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriptionIdentifier subscriptionIdentifier)
    {
        dummyEntityCache.removeResult(SubscriptionIdentifierImpl.class, subscriptionIdentifier);
    }


    @Override
    public void clearCache(List<SubscriptionIdentifier> subscriptionIdentifiers)
    {
        for (SubscriptionIdentifier subscriptionIdentifier : subscriptionIdentifiers)
        {
            dummyEntityCache.removeResult(SubscriptionIdentifierImpl.class, subscriptionIdentifier);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriptionIdentifierImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriptionIdentifierImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriptionIdentifierModelImpl subscriptionIdentifierModelImpl)
    {
        Object[] args = new Object[]{subscriptionIdentifierModelImpl.getSubscriberIndex(), subscriptionIdentifierModelImpl.getIdentifierKey(),
                subscriptionIdentifierModelImpl.getIdentifierValue(), subscriptionIdentifierModelImpl.getSubscriptionType()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberIdentifierAndSubscriptionType, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIdentifierAndSubscriptionType, args, subscriptionIdentifierModelImpl);
        args = new Object[]{subscriptionIdentifierModelImpl.getSubscriberIndex(), subscriptionIdentifierModelImpl.getIdentifierKey(),
                subscriptionIdentifierModelImpl.getIdentifierValue()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberAndIdentifier, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAndIdentifier, args, subscriptionIdentifierModelImpl);
        args = new Object[]{subscriptionIdentifierModelImpl.getIdentifierKey(), subscriptionIdentifierModelImpl.getIdentifierValue()};
        dummyFinderCache.putResult(_finderPathCountByIdentifierKeyAndValue, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByIdentifierKeyAndValue, args, subscriptionIdentifierModelImpl);
        args = new Object[]{subscriptionIdentifierModelImpl.getIdentifierValue()};
        dummyFinderCache.putResult(_finderPathCountByIdentifierValue, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByIdentifierValue, args, subscriptionIdentifierModelImpl);
    }


    /**
     * Creates a new subscription identifier with the primary key. Does not add the
     * subscription identifier to the database.
     *
     * @param subscriptionIdentifierIndex the primary key for the new subscription
     *            identifier
     * @return the new subscription identifier
     */
    @Override
    public SubscriptionIdentifier create(long subscriptionIdentifierIndex)
    {
        SubscriptionIdentifier subscriptionIdentifier = new SubscriptionIdentifierImpl();
        subscriptionIdentifier.setNew(true);
        subscriptionIdentifier.setPrimaryKey(subscriptionIdentifierIndex);
        return subscriptionIdentifier;
    }


    /**
     * Removes the subscription identifier with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier that was removed
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier remove(long subscriptionIdentifierIndex) throws NoSuchSubscriptionIdentifierException
    {
        return remove((Serializable) subscriptionIdentifierIndex);
    }


    /**
     * Removes the subscription identifier with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscription identifier
     * @return the subscription identifier that was removed
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier remove(Serializable primaryKey) throws NoSuchSubscriptionIdentifierException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriptionIdentifier subscriptionIdentifier = (SubscriptionIdentifier) session.get(SubscriptionIdentifierImpl.class, primaryKey);
            if (subscriptionIdentifier == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriptionIdentifierException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriptionIdentifier);
        }
        catch (NoSuchSubscriptionIdentifierException noSuchEntityException)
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
    protected SubscriptionIdentifier removeImpl(SubscriptionIdentifier subscriptionIdentifier)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriptionIdentifier))
            {
                subscriptionIdentifier = (SubscriptionIdentifier) session.get(SubscriptionIdentifierImpl.class,
                        subscriptionIdentifier.getPrimaryKeyObj());
            }
            if (subscriptionIdentifier != null)
            {
                session.delete(subscriptionIdentifier);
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
        if (subscriptionIdentifier != null)
        {
            clearCache(subscriptionIdentifier);
        }
        return subscriptionIdentifier;
    }


    @Override
    public SubscriptionIdentifier updateImpl(SubscriptionIdentifier subscriptionIdentifier)
    {
        boolean isNew = subscriptionIdentifier.isNew();
        if (!(subscriptionIdentifier instanceof SubscriptionIdentifierModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriptionIdentifier.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriptionIdentifier);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriptionIdentifier proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom SubscriptionIdentifier implementation " + subscriptionIdentifier.getClass());
        }
        SubscriptionIdentifierModelImpl subscriptionIdentifierModelImpl = (SubscriptionIdentifierModelImpl) subscriptionIdentifier;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriptionIdentifier);
            }
            else
            {
                subscriptionIdentifier = (SubscriptionIdentifier) session.merge(subscriptionIdentifier);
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
        dummyEntityCache.putResult(SubscriptionIdentifierImpl.class, subscriptionIdentifierModelImpl, false, true);
        cacheUniqueFindersCache(subscriptionIdentifierModelImpl);
        if (isNew)
        {
            subscriptionIdentifier.setNew(false);
        }
        subscriptionIdentifier.resetOriginalValues();
        return subscriptionIdentifier;
    }


    /**
     * Returns the subscription identifier with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriptionIdentifierException
    {
        SubscriptionIdentifier subscriptionIdentifier = fetchByPrimaryKey(primaryKey);
        if (subscriptionIdentifier == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriptionIdentifierException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriptionIdentifier;
    }


    /**
     * Returns the subscription identifier with the primary key or throws a
     * <code>NoSuchSubscriptionIdentifierException</code> if it could not be found.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier
     * @throws NoSuchSubscriptionIdentifierException if a subscription identifier with the
     *             primary key could not be found
     */
    @Override
    public SubscriptionIdentifier findByPrimaryKey(long subscriptionIdentifierIndex) throws NoSuchSubscriptionIdentifierException
    {
        return findByPrimaryKey((Serializable) subscriptionIdentifierIndex);
    }


    /**
     * Returns the subscription identifier with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param subscriptionIdentifierIndex the primary key of the subscription identifier
     * @return the subscription identifier, or <code>null</code> if a subscription
     *         identifier with the primary key could not be found
     */
    @Override
    public SubscriptionIdentifier fetchByPrimaryKey(long subscriptionIdentifierIndex)
    {
        return fetchByPrimaryKey((Serializable) subscriptionIdentifierIndex);
    }


    /**
     * Returns all the subscription identifiers.
     *
     * @return the subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscription identifiers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @return the range of subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscription identifiers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findAll(int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscription identifiers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>SubscriptionIdentifierModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscription identifiers
     * @param end the upper bound of the range of subscription identifiers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscription identifiers
     */
    @Override
    public List<SubscriptionIdentifier> findAll(int start, int end, OrderByComparator<SubscriptionIdentifier> orderByComparator,
            boolean useFinderCache)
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
        List<SubscriptionIdentifier> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriptionIdentifier>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIPTIONIDENTIFIER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIPTIONIDENTIFIER;
                sql = sql.concat(SubscriptionIdentifierModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriptionIdentifier>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscription identifiers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriptionIdentifier subscriptionIdentifier : findAll())
        {
            remove(subscriptionIdentifier);
        }
    }


    /**
     * Returns the number of subscription identifiers.
     *
     * @return the number of subscription identifiers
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIPTIONIDENTIFIER);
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
        return "subscriptionIdentifierIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIPTIONIDENTIFIER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriptionIdentifierModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscription identifier persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new SubscriptionIdentifierModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBySubscriberIdentifierAndSubscriptionType = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchBySubscriberIdentifierAndSubscriptionType",
                new String[]{Long.class.getName(), String.class.getName(), String.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "identifierValue", "subscriptionType"}, true);
        _finderPathCountBySubscriberIdentifierAndSubscriptionType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberIdentifierAndSubscriptionType",
                new String[]{Long.class.getName(), String.class.getName(), String.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "identifierValue", "subscriptionType"}, false);
        _finderPathFetchBySubscriberAndIdentifier = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberAndIdentifier",
                new String[]{Long.class.getName(), String.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "identifierValue"}, true);
        _finderPathCountBySubscriberAndIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberAndIdentifier",
                new String[]{Long.class.getName(), String.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "identifierValue"}, false);
        _finderPathWithPaginationFindBySubscriberTypeAndIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriberTypeAndIdentifier", new String[]{Long.class.getName(), String.class.getName(), String.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "subscriptionType"}, true);
        _finderPathWithoutPaginationFindBySubscriberTypeAndIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriberTypeAndIdentifier", new String[]{Long.class.getName(), String.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "subscriptionType"}, true);
        _finderPathCountBySubscriberTypeAndIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberTypeAndIdentifier", new String[]{Long.class.getName(), String.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey", "subscriptionType"}, false);
        _finderPathWithPaginationFindBySubscriberIndexAndType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndexAndType", new String[]{Long.class.getName(), String.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberIndex", "subscriptionType"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndexAndType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriberIndexAndType", new String[]{Long.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "subscriptionType"}, true);
        _finderPathCountBySubscriberIndexAndType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndexAndType",
                new String[]{Long.class.getName(), String.class.getName()}, new String[]{"subscriberIndex", "subscriptionType"}, false);
        _finderPathWithPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberIndex"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName()}, new String[]{"subscriberIndex"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName()}, new String[]{"subscriberIndex"}, false);
        _finderPathFetchByIdentifierKeyAndValue = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByIdentifierKeyAndValue",
                new String[]{String.class.getName(), String.class.getName()}, new String[]{"identifierKey", "identifierValue"}, true);
        _finderPathCountByIdentifierKeyAndValue = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByIdentifierKeyAndValue",
                new String[]{String.class.getName(), String.class.getName()}, new String[]{"identifierKey", "identifierValue"}, false);
        _finderPathWithPaginationFindBySubscriberAndIdentifierKey = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberAndIdentifierKey", new String[]{Long.class.getName(), String.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberIndex", "identifierKey"}, true);
        _finderPathWithoutPaginationFindBySubscriberAndIdentifierKey = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriberAndIdentifierKey", new String[]{Long.class.getName(), String.class.getName()},
                new String[]{"subscriberIndex", "identifierKey"}, true);
        _finderPathCountBySubscriberAndIdentifierKey = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberAndIdentifierKey",
                new String[]{Long.class.getName(), String.class.getName()}, new String[]{"subscriberIndex", "identifierKey"}, false);
        _finderPathFetchByIdentifierValue = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByIdentifierValue", new String[]{String.class.getName()},
                new String[]{"identifierValue"}, true);
        _finderPathCountByIdentifierValue = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByIdentifierValue",
                new String[]{String.class.getName()}, new String[]{"identifierValue"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(SubscriptionIdentifierImpl.class.getName());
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
    private static final String _SQL_SELECT_SUBSCRIPTIONIDENTIFIER = "SELECT subscriptionIdentifier FROM SubscriptionIdentifier subscriptionIdentifier";
    private static final String _SQL_SELECT_SUBSCRIPTIONIDENTIFIER_WHERE = "SELECT subscriptionIdentifier FROM SubscriptionIdentifier subscriptionIdentifier WHERE ";
    private static final String _SQL_COUNT_SUBSCRIPTIONIDENTIFIER = "SELECT COUNT(subscriptionIdentifier) FROM SubscriptionIdentifier subscriptionIdentifier";
    private static final String _SQL_COUNT_SUBSCRIPTIONIDENTIFIER_WHERE = "SELECT COUNT(subscriptionIdentifier) FROM SubscriptionIdentifier subscriptionIdentifier WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriptionIdentifier.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriptionIdentifier exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriptionIdentifier exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriptionIdentifierPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriptionIdentifierModelArgumentsResolver implements ArgumentsResolver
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
            SubscriptionIdentifierModelImpl subscriptionIdentifierModelImpl = (SubscriptionIdentifierModelImpl) baseModel;
            long columnBitmask = subscriptionIdentifierModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subscriptionIdentifierModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subscriptionIdentifierModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subscriptionIdentifierModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriptionIdentifierImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriptionIdentifierTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriptionIdentifierModelImpl subscriptionIdentifierModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriptionIdentifierModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriptionIdentifierModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}