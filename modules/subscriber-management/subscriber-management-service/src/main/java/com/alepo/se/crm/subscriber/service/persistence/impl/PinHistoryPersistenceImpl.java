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

import com.alepo.se.crm.subscriber.exception.NoSuchPinHistoryException;
import com.alepo.se.crm.subscriber.model.PinHistory;
import com.alepo.se.crm.subscriber.model.PinHistoryTable;
import com.alepo.se.crm.subscriber.model.impl.PinHistoryImpl;
import com.alepo.se.crm.subscriber.model.impl.PinHistoryModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.PinHistoryPersistence;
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
 * The persistence implementation for the pin history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PinHistoryPersistence.class, BasePersistence.class})
public class PinHistoryPersistenceImpl extends BasePersistenceImpl<PinHistory> implements PinHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PinHistoryUtil</code> to access the pin history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PinHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns all the pin histories where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching pin histories
     */
    @Override
    public List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of matching pin histories
     */
    @Override
    public List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pin histories
     */
    @Override
    public List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<PinHistory> orderByComparator)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the pin histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pin histories
     */
    @Override
    public List<PinHistory> findBySubscriberIndex(long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<PinHistory> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberIndex;
                finderArgs = new Object[]{subscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberIndex;
            finderArgs = new Object[]{subscriberIndex, companyId, start, end, orderByComparator};
        }
        List<PinHistory> list = null;
        if (useFinderCache)
        {
            list = (List<PinHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PinHistory pinHistory : list)
                {
                    if ((subscriberIndex != pinHistory.getSubscriberIndex()) || (companyId != pinHistory.getCompanyId()))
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
            sb.append(_SQL_SELECT_PINHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PinHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex);
                queryPos.add(companyId);
                list = (List<PinHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    @Override
    public PinHistory findBySubscriberIndex_First(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
        if (pinHistory != null)
        {
            return pinHistory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPinHistoryException(sb.toString());
    }


    /**
     * Returns the first pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    @Override
    public PinHistory fetchBySubscriberIndex_First(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        List<PinHistory> list = findBySubscriberIndex(subscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    @Override
    public PinHistory findBySubscriberIndex_Last(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
        if (pinHistory != null)
        {
            return pinHistory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPinHistoryException(sb.toString());
    }


    /**
     * Returns the last pin history in the ordered set where subscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    @Override
    public PinHistory fetchBySubscriberIndex_Last(long subscriberIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        int count = countBySubscriberIndex(subscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PinHistory> list = findBySubscriberIndex(subscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the pin histories before and after the current pin history in the ordered
     * set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param pinHistoryIndex the primary key of the current pin history
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    @Override
    public PinHistory[] findBySubscriberIndex_PrevAndNext(long pinHistoryIndex, long subscriberIndex, long companyId,
            OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = findByPrimaryKey(pinHistoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            PinHistory[] array = new PinHistoryImpl[3];
            array[0] = getBySubscriberIndex_PrevAndNext(session, pinHistory, subscriberIndex, companyId, orderByComparator, true);
            array[1] = pinHistory;
            array[2] = getBySubscriberIndex_PrevAndNext(session, pinHistory, subscriberIndex, companyId, orderByComparator, false);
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


    protected PinHistory getBySubscriberIndex_PrevAndNext(Session session, PinHistory pinHistory, long subscriberIndex, long companyId,
            OrderByComparator<PinHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PINHISTORY_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(PinHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(pinHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PinHistory> list = query.list();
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
     * Removes all the pin histories where subscriberIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberIndex(long subscriberIndex, long companyId)
    {
        for (PinHistory pinHistory : findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(pinHistory);
        }
    }


    /**
     * Returns the number of pin histories where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching pin histories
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
            sb.append(_SQL_COUNT_PINHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "pinHistory.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "pinHistory.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the pin histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pin histories
     */
    @Override
    public List<PinHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of matching pin histories
     */
    @Override
    public List<PinHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pin histories
     */
    @Override
    public List<PinHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<PinHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the pin histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pin histories
     */
    @Override
    public List<PinHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<PinHistory> orderByComparator,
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
        List<PinHistory> list = null;
        if (useFinderCache)
        {
            list = (List<PinHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PinHistory pinHistory : list)
                {
                    if (companyId != pinHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_PINHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PinHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PinHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    @Override
    public PinHistory findByCompanyId_First(long companyId, OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (pinHistory != null)
        {
            return pinHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPinHistoryException(sb.toString());
    }


    /**
     * Returns the first pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    @Override
    public PinHistory fetchByCompanyId_First(long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        List<PinHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history
     * @throws NoSuchPinHistoryException if a matching pin history could not be found
     */
    @Override
    public PinHistory findByCompanyId_Last(long companyId, OrderByComparator<PinHistory> orderByComparator) throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (pinHistory != null)
        {
            return pinHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPinHistoryException(sb.toString());
    }


    /**
     * Returns the last pin history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pin history, or <code>null</code> if a matching pin
     *         history could not be found
     */
    @Override
    public PinHistory fetchByCompanyId_Last(long companyId, OrderByComparator<PinHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PinHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the pin histories before and after the current pin history in the ordered
     * set where companyId = &#63;.
     *
     * @param pinHistoryIndex the primary key of the current pin history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    @Override
    public PinHistory[] findByCompanyId_PrevAndNext(long pinHistoryIndex, long companyId, OrderByComparator<PinHistory> orderByComparator)
            throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = findByPrimaryKey(pinHistoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            PinHistory[] array = new PinHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, pinHistory, companyId, orderByComparator, true);
            array[1] = pinHistory;
            array[2] = getByCompanyId_PrevAndNext(session, pinHistory, companyId, orderByComparator, false);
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


    protected PinHistory getByCompanyId_PrevAndNext(Session session, PinHistory pinHistory, long companyId,
            OrderByComparator<PinHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PINHISTORY_WHERE);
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
            sb.append(PinHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(pinHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PinHistory> list = query.list();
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
     * Removes all the pin histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PinHistory pinHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(pinHistory);
        }
    }


    /**
     * Returns the number of pin histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pin histories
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
            sb.append(_SQL_COUNT_PINHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "pinHistory.companyId = ?";


    public PinHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("pinHistoryIndex", "pinhistoryindex");
        dbColumnNames.put("subscriberIndex", "subscriberindex");
        dbColumnNames.put("updatedTimeStamp", "updatedtimestamp");
        setDBColumnNames(dbColumnNames);
        setModelClass(PinHistory.class);
        setModelImplClass(PinHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(PinHistoryTable.INSTANCE);
    }


    /**
     * Caches the pin history in the entity cache if it is enabled.
     *
     * @param pinHistory the pin history
     */
    @Override
    public void cacheResult(PinHistory pinHistory)
    {
        dummyEntityCache.putResult(PinHistoryImpl.class, pinHistory.getPrimaryKey(), pinHistory);
    }


    /**
     * Caches the pin histories in the entity cache if it is enabled.
     *
     * @param pinHistories the pin histories
     */
    @Override
    public void cacheResult(List<PinHistory> pinHistories)
    {
        for (PinHistory pinHistory : pinHistories)
        {
            if (dummyEntityCache.getResult(PinHistoryImpl.class, pinHistory.getPrimaryKey()) == null)
            {
                cacheResult(pinHistory);
            }
        }
    }


    /**
     * Clears the cache for all pin histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PinHistoryImpl.class);
        dummyFinderCache.clearCache(PinHistoryImpl.class);
    }


    /**
     * Clears the cache for the pin history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PinHistory pinHistory)
    {
        dummyEntityCache.removeResult(PinHistoryImpl.class, pinHistory);
    }


    @Override
    public void clearCache(List<PinHistory> pinHistories)
    {
        for (PinHistory pinHistory : pinHistories)
        {
            dummyEntityCache.removeResult(PinHistoryImpl.class, pinHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PinHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PinHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new pin history with the primary key. Does not add the pin history to the
     * database.
     *
     * @param pinHistoryIndex the primary key for the new pin history
     * @return the new pin history
     */
    @Override
    public PinHistory create(long pinHistoryIndex)
    {
        PinHistory pinHistory = new PinHistoryImpl();
        pinHistory.setNew(true);
        pinHistory.setPrimaryKey(pinHistoryIndex);
        pinHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return pinHistory;
    }


    /**
     * Removes the pin history with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history that was removed
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    @Override
    public PinHistory remove(long pinHistoryIndex) throws NoSuchPinHistoryException
    {
        return remove((Serializable) pinHistoryIndex);
    }


    /**
     * Removes the pin history with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the pin history
     * @return the pin history that was removed
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    @Override
    public PinHistory remove(Serializable primaryKey) throws NoSuchPinHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            PinHistory pinHistory = (PinHistory) session.get(PinHistoryImpl.class, primaryKey);
            if (pinHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPinHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(pinHistory);
        }
        catch (NoSuchPinHistoryException noSuchEntityException)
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
    protected PinHistory removeImpl(PinHistory pinHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(pinHistory))
            {
                pinHistory = (PinHistory) session.get(PinHistoryImpl.class, pinHistory.getPrimaryKeyObj());
            }
            if (pinHistory != null)
            {
                session.delete(pinHistory);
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
        if (pinHistory != null)
        {
            clearCache(pinHistory);
        }
        return pinHistory;
    }


    @Override
    public PinHistory updateImpl(PinHistory pinHistory)
    {
        boolean isNew = pinHistory.isNew();
        if (!(pinHistory instanceof PinHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(pinHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(pinHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in pinHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PinHistory implementation " + pinHistory.getClass());
        }
        PinHistoryModelImpl pinHistoryModelImpl = (PinHistoryModelImpl) pinHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(pinHistory);
            }
            else
            {
                pinHistory = (PinHistory) session.merge(pinHistory);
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
        dummyEntityCache.putResult(PinHistoryImpl.class, pinHistoryModelImpl, false, true);
        if (isNew)
        {
            pinHistory.setNew(false);
        }
        pinHistory.resetOriginalValues();
        return pinHistory;
    }


    /**
     * Returns the pin history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the pin history
     * @return the pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    @Override
    public PinHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchPinHistoryException
    {
        PinHistory pinHistory = fetchByPrimaryKey(primaryKey);
        if (pinHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPinHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return pinHistory;
    }


    /**
     * Returns the pin history with the primary key or throws a
     * <code>NoSuchPinHistoryException</code> if it could not be found.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history
     * @throws NoSuchPinHistoryException if a pin history with the primary key could not
     *             be found
     */
    @Override
    public PinHistory findByPrimaryKey(long pinHistoryIndex) throws NoSuchPinHistoryException
    {
        return findByPrimaryKey((Serializable) pinHistoryIndex);
    }


    /**
     * Returns the pin history with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param pinHistoryIndex the primary key of the pin history
     * @return the pin history, or <code>null</code> if a pin history with the primary key
     *         could not be found
     */
    @Override
    public PinHistory fetchByPrimaryKey(long pinHistoryIndex)
    {
        return fetchByPrimaryKey((Serializable) pinHistoryIndex);
    }


    /**
     * Returns all the pin histories.
     *
     * @return the pin histories
     */
    @Override
    public List<PinHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @return the range of pin histories
     */
    @Override
    public List<PinHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pin histories
     */
    @Override
    public List<PinHistory> findAll(int start, int end, OrderByComparator<PinHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the pin histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PinHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pin histories
     * @param end the upper bound of the range of pin histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pin histories
     */
    @Override
    public List<PinHistory> findAll(int start, int end, OrderByComparator<PinHistory> orderByComparator, boolean useFinderCache)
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
        List<PinHistory> list = null;
        if (useFinderCache)
        {
            list = (List<PinHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PINHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PINHISTORY;
                sql = sql.concat(PinHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PinHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the pin histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PinHistory pinHistory : findAll())
        {
            remove(pinHistory);
        }
    }


    /**
     * Returns the number of pin histories.
     *
     * @return the number of pin histories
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
                Query query = session.createQuery(_SQL_COUNT_PINHISTORY);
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
        return "pinhistoryindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PINHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PinHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the pin history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PinHistoryModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriberindex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"subscriberindex", "companyId"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"subscriberindex", "companyId"}, false);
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
        dummyEntityCache.removeCache(PinHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_PINHISTORY = "SELECT pinHistory FROM PinHistory pinHistory";
    private static final String _SQL_SELECT_PINHISTORY_WHERE = "SELECT pinHistory FROM PinHistory pinHistory WHERE ";
    private static final String _SQL_COUNT_PINHISTORY = "SELECT COUNT(pinHistory) FROM PinHistory pinHistory";
    private static final String _SQL_COUNT_PINHISTORY_WHERE = "SELECT COUNT(pinHistory) FROM PinHistory pinHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "pinHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PinHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PinHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PinHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"pinHistoryIndex", "subscriberIndex", "updatedTimeStamp"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PinHistoryModelArgumentsResolver implements ArgumentsResolver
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
            PinHistoryModelImpl pinHistoryModelImpl = (PinHistoryModelImpl) baseModel;
            long columnBitmask = pinHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(pinHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= pinHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(pinHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PinHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PinHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PinHistoryModelImpl pinHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = pinHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = pinHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}