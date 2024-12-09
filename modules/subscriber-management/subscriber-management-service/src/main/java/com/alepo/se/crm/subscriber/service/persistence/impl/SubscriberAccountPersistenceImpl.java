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

import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberAccountException;
import com.alepo.se.crm.subscriber.model.SubscriberAccount;
import com.alepo.se.crm.subscriber.model.SubscriberAccountTable;
import com.alepo.se.crm.subscriber.model.impl.SubscriberAccountImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberAccountModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.SubscriberAccountPersistence;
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
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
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
import java.util.Date;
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
 * The persistence implementation for the subscriber account service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberAccountPersistence.class, BasePersistence.class})
public class SubscriberAccountPersistenceImpl extends BasePersistenceImpl<SubscriberAccount> implements SubscriberAccountPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberAccountUtil</code> to access the subscriber account persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberAccountImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBySubscriberAccountBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberAccountBySubscriberIndex;


    /**
     * Returns the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * or throws a <code>NoSuchSubscriberAccountException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber account
     * @throws NoSuchSubscriberAccountException if a matching subscriber account could not
     *             be found
     */
    @Override
    public SubscriberAccount findBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberAccountException
    {
        SubscriberAccount subscriberAccount = fetchBySubscriberAccountBySubscriberIndex(subscriberIndex, companyId);
        if (subscriberAccount == null)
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
            throw new NoSuchSubscriberAccountException(sb.toString());
        }
        return subscriberAccount;
    }


    /**
     * Returns the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    @Override
    public SubscriberAccount fetchBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return fetchBySubscriberAccountBySubscriberIndex(subscriberIndex, companyId, true);
    }


    /**
     * Returns the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    @Override
    public SubscriberAccount fetchBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberAccountBySubscriberIndex, finderArgs);
        }
        if (result instanceof SubscriberAccount)
        {
            SubscriberAccount subscriberAccount = (SubscriberAccount) result;
            if ((subscriberIndex != subscriberAccount.getSubscriberIndex()) || (companyId != subscriberAccount.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SUBSCRIBERACCOUNT_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACCOUNTBYSUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACCOUNTBYSUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                List<SubscriberAccount> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberAccountBySubscriberIndex, finderArgs, list);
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
                            _log.warn(
                                    "SubscriberAccountPersistenceImpl.fetchBySubscriberAccountBySubscriberIndex(long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    SubscriberAccount subscriberAccount = list.get(0);
                    result = subscriberAccount;
                    cacheResult(subscriberAccount);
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
            return (SubscriberAccount) result;
        }
    }


    /**
     * Removes the subscriber account where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the subscriber account that was removed
     */
    @Override
    public SubscriberAccount removeBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId) throws NoSuchSubscriberAccountException
    {
        SubscriberAccount subscriberAccount = findBySubscriberAccountBySubscriberIndex(subscriberIndex, companyId);
        return remove(subscriberAccount);
    }


    /**
     * Returns the number of subscriber accounts where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching subscriber accounts
     */
    @Override
    public int countBySubscriberAccountBySubscriberIndex(long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberAccountBySubscriberIndex;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SUBSCRIBERACCOUNT_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACCOUNTBYSUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERACCOUNTBYSUBSCRIBERINDEX_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERACCOUNTBYSUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "subscriberAccount.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACCOUNTBYSUBSCRIBERINDEX_COMPANYID_2 = "subscriberAccount.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber accounts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber accounts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @return the range of matching subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber accounts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberAccount> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber accounts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberAccount> orderByComparator,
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
        List<SubscriberAccount> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberAccount>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberAccount subscriberAccount : list)
                {
                    if (companyId != subscriberAccount.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERACCOUNT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberAccountModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberAccount>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber account
     * @throws NoSuchSubscriberAccountException if a matching subscriber account could not
     *             be found
     */
    @Override
    public SubscriberAccount findByCompanyId_First(long companyId, OrderByComparator<SubscriberAccount> orderByComparator)
            throws NoSuchSubscriberAccountException
    {
        SubscriberAccount subscriberAccount = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberAccount != null)
        {
            return subscriberAccount;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberAccountException(sb.toString());
    }


    /**
     * Returns the first subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    @Override
    public SubscriberAccount fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberAccount> orderByComparator)
    {
        List<SubscriberAccount> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber account
     * @throws NoSuchSubscriberAccountException if a matching subscriber account could not
     *             be found
     */
    @Override
    public SubscriberAccount findByCompanyId_Last(long companyId, OrderByComparator<SubscriberAccount> orderByComparator)
            throws NoSuchSubscriberAccountException
    {
        SubscriberAccount subscriberAccount = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberAccount != null)
        {
            return subscriberAccount;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberAccountException(sb.toString());
    }


    /**
     * Returns the last subscriber account in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber account, or <code>null</code> if a matching
     *         subscriber account could not be found
     */
    @Override
    public SubscriberAccount fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberAccount> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberAccount> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber accounts before and after the current subscriber account in
     * the ordered set where companyId = &#63;.
     *
     * @param accountIndex the primary key of the current subscriber account
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber account
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    @Override
    public SubscriberAccount[] findByCompanyId_PrevAndNext(long accountIndex, long companyId, OrderByComparator<SubscriberAccount> orderByComparator)
            throws NoSuchSubscriberAccountException
    {
        SubscriberAccount subscriberAccount = findByPrimaryKey(accountIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberAccount[] array = new SubscriberAccountImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberAccount, companyId, orderByComparator, true);
            array[1] = subscriberAccount;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberAccount, companyId, orderByComparator, false);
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


    protected SubscriberAccount getByCompanyId_PrevAndNext(Session session, SubscriberAccount subscriberAccount, long companyId,
            OrderByComparator<SubscriberAccount> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERACCOUNT_WHERE);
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
            sb.append(SubscriberAccountModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberAccount))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberAccount> list = query.list();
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
     * Removes all the subscriber accounts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberAccount subscriberAccount : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberAccount);
        }
    }


    /**
     * Returns the number of subscriber accounts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber accounts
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
            sb.append(_SQL_COUNT_SUBSCRIBERACCOUNT_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberAccount.companyId = ?";


    public SubscriberAccountPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("accountIndex", "BlogIndex");
        dbColumnNames.put("subscriberIndex", "CNF1");
        dbColumnNames.put("status", "CNF2");
        dbColumnNames.put("encryptionMethod", "CNF3");
        dbColumnNames.put("directDebitDays", "CNF4");
        dbColumnNames.put("createDate", "DF1");
        dbColumnNames.put("modifiedDate", "DF2");
        dbColumnNames.put("encryptedAccountHoldersName", "CF1");
        dbColumnNames.put("encryptedAccountNumber", "CF2");
        dbColumnNames.put("encryptedBankName", "CF3");
        dbColumnNames.put("encryptedBranchCode", "CF4");
        dbColumnNames.put("encryptedBranchAddress", "CF5");
        dbColumnNames.put("encryptedAccountType", "CF6");
        dbColumnNames.put("encryptedCustomField7", "CF7");
        dbColumnNames.put("encryptedCustomField8", "CF8");
        dbColumnNames.put("encryptedCustomField9", "CF9");
        dbColumnNames.put("encryptedCustomField10", "CF10");
        dbColumnNames.put("encryptedCustomField11", "CF11");
        dbColumnNames.put("encryptedCustomField12", "CF12");
        dbColumnNames.put("encryptedCustomField13", "CF13");
        dbColumnNames.put("encryptedCustomField14", "CF14");
        dbColumnNames.put("encryptedCustomField15", "CF15");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberAccount.class);
        setModelImplClass(SubscriberAccountImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberAccountTable.INSTANCE);
    }


    /**
     * Caches the subscriber account in the entity cache if it is enabled.
     *
     * @param subscriberAccount the subscriber account
     */
    @Override
    public void cacheResult(SubscriberAccount subscriberAccount)
    {
        dummyEntityCache.putResult(SubscriberAccountImpl.class, subscriberAccount.getPrimaryKey(), subscriberAccount);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAccountBySubscriberIndex,
                new Object[]{subscriberAccount.getSubscriberIndex(), subscriberAccount.getCompanyId()}, subscriberAccount);
    }


    /**
     * Caches the subscriber accounts in the entity cache if it is enabled.
     *
     * @param subscriberAccounts the subscriber accounts
     */
    @Override
    public void cacheResult(List<SubscriberAccount> subscriberAccounts)
    {
        for (SubscriberAccount subscriberAccount : subscriberAccounts)
        {
            if (dummyEntityCache.getResult(SubscriberAccountImpl.class, subscriberAccount.getPrimaryKey()) == null)
            {
                cacheResult(subscriberAccount);
            }
        }
    }


    /**
     * Clears the cache for all subscriber accounts.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberAccountImpl.class);
        dummyFinderCache.clearCache(SubscriberAccountImpl.class);
    }


    /**
     * Clears the cache for the subscriber account.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberAccount subscriberAccount)
    {
        dummyEntityCache.removeResult(SubscriberAccountImpl.class, subscriberAccount);
    }


    @Override
    public void clearCache(List<SubscriberAccount> subscriberAccounts)
    {
        for (SubscriberAccount subscriberAccount : subscriberAccounts)
        {
            dummyEntityCache.removeResult(SubscriberAccountImpl.class, subscriberAccount);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberAccountImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberAccountImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(SubscriberAccountModelImpl subscriberAccountModelImpl)
    {
        Object[] args = new Object[]{subscriberAccountModelImpl.getSubscriberIndex(), subscriberAccountModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberAccountBySubscriberIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAccountBySubscriberIndex, args, subscriberAccountModelImpl);
    }


    /**
     * Creates a new subscriber account with the primary key. Does not add the subscriber
     * account to the database.
     *
     * @param accountIndex the primary key for the new subscriber account
     * @return the new subscriber account
     */
    @Override
    public SubscriberAccount create(long accountIndex)
    {
        SubscriberAccount subscriberAccount = new SubscriberAccountImpl();
        subscriberAccount.setNew(true);
        subscriberAccount.setPrimaryKey(accountIndex);
        subscriberAccount.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberAccount;
    }


    /**
     * Removes the subscriber account with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account that was removed
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    @Override
    public SubscriberAccount remove(long accountIndex) throws NoSuchSubscriberAccountException
    {
        return remove((Serializable) accountIndex);
    }


    /**
     * Removes the subscriber account with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber account
     * @return the subscriber account that was removed
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    @Override
    public SubscriberAccount remove(Serializable primaryKey) throws NoSuchSubscriberAccountException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberAccount subscriberAccount = (SubscriberAccount) session.get(SubscriberAccountImpl.class, primaryKey);
            if (subscriberAccount == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberAccountException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberAccount);
        }
        catch (NoSuchSubscriberAccountException noSuchEntityException)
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
    protected SubscriberAccount removeImpl(SubscriberAccount subscriberAccount)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberAccount))
            {
                subscriberAccount = (SubscriberAccount) session.get(SubscriberAccountImpl.class, subscriberAccount.getPrimaryKeyObj());
            }
            if (subscriberAccount != null)
            {
                session.delete(subscriberAccount);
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
        if (subscriberAccount != null)
        {
            clearCache(subscriberAccount);
        }
        return subscriberAccount;
    }


    @Override
    public SubscriberAccount updateImpl(SubscriberAccount subscriberAccount)
    {
        boolean isNew = subscriberAccount.isNew();
        if (!(subscriberAccount instanceof SubscriberAccountModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberAccount.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberAccount);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberAccount proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SubscriberAccount implementation " + subscriberAccount.getClass());
        }
        SubscriberAccountModelImpl subscriberAccountModelImpl = (SubscriberAccountModelImpl) subscriberAccount;
        ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
        Date now = new Date();
        if (isNew && (subscriberAccount.getCreateDate() == null))
        {
            if (serviceContext == null)
            {
                subscriberAccount.setCreateDate(now);
            }
            else
            {
                subscriberAccount.setCreateDate(serviceContext.getCreateDate(now));
            }
        }
        if (!subscriberAccountModelImpl.hasSetModifiedDate())
        {
            if (serviceContext == null)
            {
                subscriberAccount.setModifiedDate(now);
            }
            else
            {
                subscriberAccount.setModifiedDate(serviceContext.getModifiedDate(now));
            }
        }
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberAccount);
            }
            else
            {
                subscriberAccount = (SubscriberAccount) session.merge(subscriberAccount);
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
        dummyEntityCache.putResult(SubscriberAccountImpl.class, subscriberAccountModelImpl, false, true);
        cacheUniqueFindersCache(subscriberAccountModelImpl);
        if (isNew)
        {
            subscriberAccount.setNew(false);
        }
        subscriberAccount.resetOriginalValues();
        return subscriberAccount;
    }


    /**
     * Returns the subscriber account with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber account
     * @return the subscriber account
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    @Override
    public SubscriberAccount findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberAccountException
    {
        SubscriberAccount subscriberAccount = fetchByPrimaryKey(primaryKey);
        if (subscriberAccount == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberAccountException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberAccount;
    }


    /**
     * Returns the subscriber account with the primary key or throws a
     * <code>NoSuchSubscriberAccountException</code> if it could not be found.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account
     * @throws NoSuchSubscriberAccountException if a subscriber account with the primary
     *             key could not be found
     */
    @Override
    public SubscriberAccount findByPrimaryKey(long accountIndex) throws NoSuchSubscriberAccountException
    {
        return findByPrimaryKey((Serializable) accountIndex);
    }


    /**
     * Returns the subscriber account with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param accountIndex the primary key of the subscriber account
     * @return the subscriber account, or <code>null</code> if a subscriber account with
     *         the primary key could not be found
     */
    @Override
    public SubscriberAccount fetchByPrimaryKey(long accountIndex)
    {
        return fetchByPrimaryKey((Serializable) accountIndex);
    }


    /**
     * Returns all the subscriber accounts.
     *
     * @return the subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber accounts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @return the range of subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber accounts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findAll(int start, int end, OrderByComparator<SubscriberAccount> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber accounts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberAccountModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber accounts
     * @param end the upper bound of the range of subscriber accounts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber accounts
     */
    @Override
    public List<SubscriberAccount> findAll(int start, int end, OrderByComparator<SubscriberAccount> orderByComparator, boolean useFinderCache)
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
        List<SubscriberAccount> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberAccount>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERACCOUNT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERACCOUNT;
                sql = sql.concat(SubscriberAccountModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberAccount>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber accounts from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberAccount subscriberAccount : findAll())
        {
            remove(subscriberAccount);
        }
    }


    /**
     * Returns the number of subscriber accounts.
     *
     * @return the number of subscriber accounts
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERACCOUNT);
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
        return "BlogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBERACCOUNT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberAccountModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber account persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SubscriberAccountModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBySubscriberAccountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberAccountBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"CNF1", "companyId"}, true);
        _finderPathCountBySubscriberAccountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberAccountBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"CNF1", "companyId"}, false);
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
        dummyEntityCache.removeCache(SubscriberAccountImpl.class.getName());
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
    private static final String _SQL_SELECT_SUBSCRIBERACCOUNT = "SELECT subscriberAccount FROM SubscriberAccount subscriberAccount";
    private static final String _SQL_SELECT_SUBSCRIBERACCOUNT_WHERE = "SELECT subscriberAccount FROM SubscriberAccount subscriberAccount WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERACCOUNT = "SELECT COUNT(subscriberAccount) FROM SubscriberAccount subscriberAccount";
    private static final String _SQL_COUNT_SUBSCRIBERACCOUNT_WHERE = "SELECT COUNT(subscriberAccount) FROM SubscriberAccount subscriberAccount WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberAccount.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberAccount exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberAccount exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberAccountPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"accountIndex", "subscriberIndex", "status", "encryptionMethod",
            "directDebitDays", "createDate", "modifiedDate", "encryptedAccountHoldersName", "encryptedAccountNumber", "encryptedBankName",
            "encryptedBranchCode", "encryptedBranchAddress", "encryptedAccountType", "encryptedCustomField7", "encryptedCustomField8",
            "encryptedCustomField9", "encryptedCustomField10", "encryptedCustomField11", "encryptedCustomField12", "encryptedCustomField13",
            "encryptedCustomField14", "encryptedCustomField15"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberAccountModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberAccountModelImpl subscriberAccountModelImpl = (SubscriberAccountModelImpl) baseModel;
            long columnBitmask = subscriberAccountModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(subscriberAccountModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= subscriberAccountModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(subscriberAccountModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberAccountImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberAccountTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberAccountModelImpl subscriberAccountModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberAccountModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberAccountModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}