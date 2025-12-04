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

import com.alepo.se.crm.subscriber.exception.NoSuchQrCodeHistoryException;
import com.alepo.se.crm.subscriber.model.QrCodeHistory;
import com.alepo.se.crm.subscriber.model.QrCodeHistoryTable;
import com.alepo.se.crm.subscriber.model.impl.QrCodeHistoryImpl;
import com.alepo.se.crm.subscriber.model.impl.QrCodeHistoryModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.QrCodeHistoryPersistence;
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
 * The persistence implementation for the qr code history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {QrCodeHistoryPersistence.class, BasePersistence.class})
public class QrCodeHistoryPersistenceImpl extends BasePersistenceImpl<QrCodeHistory> implements QrCodeHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>QrCodeHistoryUtil</code> to access the qr code history persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = QrCodeHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns all the qr code histories where subscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the qr code histories where subscriberIndex = &#63; and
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
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId, int start, int end)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the qr code histories where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return findBySubscriberIndex(subscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the qr code histories where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findBySubscriberIndex(Long subscriberIndex, long companyId, int start, int end,
            OrderByComparator<QrCodeHistory> orderByComparator, boolean useFinderCache)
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
        List<QrCodeHistory> list = null;
        if (useFinderCache)
        {
            list = (List<QrCodeHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (QrCodeHistory qrCodeHistory : list)
                {
                    if (!Objects.equals(subscriberIndex, qrCodeHistory.getSubscriberIndex()) || (companyId != qrCodeHistory.getCompanyId()))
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
            sb.append(_SQL_SELECT_QRCODEHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(QrCodeHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex.longValue());
                queryPos.add(companyId);
                list = (List<QrCodeHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    @Override
    public QrCodeHistory findBySubscriberIndex_First(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = fetchBySubscriberIndex_First(subscriberIndex, companyId, orderByComparator);
        if (qrCodeHistory != null)
        {
            return qrCodeHistory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchQrCodeHistoryException(sb.toString());
    }


    /**
     * Returns the first qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    @Override
    public QrCodeHistory fetchBySubscriberIndex_First(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        List<QrCodeHistory> list = findBySubscriberIndex(subscriberIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    @Override
    public QrCodeHistory findBySubscriberIndex_Last(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = fetchBySubscriberIndex_Last(subscriberIndex, companyId, orderByComparator);
        if (qrCodeHistory != null)
        {
            return qrCodeHistory;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriberIndex=");
        sb.append(subscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchQrCodeHistoryException(sb.toString());
    }


    /**
     * Returns the last qr code history in the ordered set where subscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    @Override
    public QrCodeHistory fetchBySubscriberIndex_Last(Long subscriberIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        int count = countBySubscriberIndex(subscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<QrCodeHistory> list = findBySubscriberIndex(subscriberIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the qr code histories before and after the current qr code history in the
     * ordered set where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param qrCodeHistoryIndex the primary key of the current qr code history
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    @Override
    public QrCodeHistory[] findBySubscriberIndex_PrevAndNext(long qrCodeHistoryIndex, Long subscriberIndex, long companyId,
            OrderByComparator<QrCodeHistory> orderByComparator) throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = findByPrimaryKey(qrCodeHistoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            QrCodeHistory[] array = new QrCodeHistoryImpl[3];
            array[0] = getBySubscriberIndex_PrevAndNext(session, qrCodeHistory, subscriberIndex, companyId, orderByComparator, true);
            array[1] = qrCodeHistory;
            array[2] = getBySubscriberIndex_PrevAndNext(session, qrCodeHistory, subscriberIndex, companyId, orderByComparator, false);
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


    protected QrCodeHistory getBySubscriberIndex_PrevAndNext(Session session, QrCodeHistory qrCodeHistory, Long subscriberIndex, long companyId,
            OrderByComparator<QrCodeHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_QRCODEHISTORY_WHERE);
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
            sb.append(QrCodeHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriberIndex.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(qrCodeHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<QrCodeHistory> list = query.list();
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
     * Removes all the qr code histories where subscriberIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        for (QrCodeHistory qrCodeHistory : findBySubscriberIndex(subscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(qrCodeHistory);
        }
    }


    /**
     * Returns the number of qr code histories where subscriberIndex = &#63; and companyId
     * = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching qr code histories
     */
    @Override
    public int countBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndex;
        Object[] finderArgs = new Object[]{subscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_QRCODEHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex.longValue());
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "qrCodeHistory.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "qrCodeHistory.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the qr code histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the qr code histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the qr code histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the qr code histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr code histories
     */
    @Override
    public List<QrCodeHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCodeHistory> orderByComparator,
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
        List<QrCodeHistory> list = null;
        if (useFinderCache)
        {
            list = (List<QrCodeHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (QrCodeHistory qrCodeHistory : list)
                {
                    if (companyId != qrCodeHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_QRCODEHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(QrCodeHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<QrCodeHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    @Override
    public QrCodeHistory findByCompanyId_First(long companyId, OrderByComparator<QrCodeHistory> orderByComparator) throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (qrCodeHistory != null)
        {
            return qrCodeHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchQrCodeHistoryException(sb.toString());
    }


    /**
     * Returns the first qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    @Override
    public QrCodeHistory fetchByCompanyId_First(long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        List<QrCodeHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history
     * @throws NoSuchQrCodeHistoryException if a matching qr code history could not be
     *             found
     */
    @Override
    public QrCodeHistory findByCompanyId_Last(long companyId, OrderByComparator<QrCodeHistory> orderByComparator) throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (qrCodeHistory != null)
        {
            return qrCodeHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchQrCodeHistoryException(sb.toString());
    }


    /**
     * Returns the last qr code history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code history, or <code>null</code> if a matching qr
     *         code history could not be found
     */
    @Override
    public QrCodeHistory fetchByCompanyId_Last(long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<QrCodeHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the qr code histories before and after the current qr code history in the
     * ordered set where companyId = &#63;.
     *
     * @param qrCodeHistoryIndex the primary key of the current qr code history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    @Override
    public QrCodeHistory[] findByCompanyId_PrevAndNext(long qrCodeHistoryIndex, long companyId, OrderByComparator<QrCodeHistory> orderByComparator)
            throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = findByPrimaryKey(qrCodeHistoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            QrCodeHistory[] array = new QrCodeHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, qrCodeHistory, companyId, orderByComparator, true);
            array[1] = qrCodeHistory;
            array[2] = getByCompanyId_PrevAndNext(session, qrCodeHistory, companyId, orderByComparator, false);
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


    protected QrCodeHistory getByCompanyId_PrevAndNext(Session session, QrCodeHistory qrCodeHistory, long companyId,
            OrderByComparator<QrCodeHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_QRCODEHISTORY_WHERE);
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
            sb.append(QrCodeHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(qrCodeHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<QrCodeHistory> list = query.list();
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
     * Removes all the qr code histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (QrCodeHistory qrCodeHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(qrCodeHistory);
        }
    }


    /**
     * Returns the number of qr code histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching qr code histories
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
            sb.append(_SQL_COUNT_QRCODEHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "qrCodeHistory.companyId = ?";


    public QrCodeHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("qrCodeHistoryIndex", "QrCodeHistoryIndex");
        dbColumnNames.put("historyDate", "HistoryDate");
        dbColumnNames.put("qrCodeIndex", "QrCodeIndex");
        dbColumnNames.put("generateDate", "GenerateDate");
        dbColumnNames.put("expiryDate", "ExpiryDate");
        dbColumnNames.put("sentTime", "SentTime");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("qrcodeString", "QrCodeString");
        dbColumnNames.put("subscriberIndex", "SubscriberIndex");
        dbColumnNames.put("entity", "Entity");
        dbColumnNames.put("entityIndex", "EntityIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(QrCodeHistory.class);
        setModelImplClass(QrCodeHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(QrCodeHistoryTable.INSTANCE);
    }


    /**
     * Caches the qr code history in the entity cache if it is enabled.
     *
     * @param qrCodeHistory the qr code history
     */
    @Override
    public void cacheResult(QrCodeHistory qrCodeHistory)
    {
        dummyEntityCache.putResult(QrCodeHistoryImpl.class, qrCodeHistory.getPrimaryKey(), qrCodeHistory);
    }


    /**
     * Caches the qr code histories in the entity cache if it is enabled.
     *
     * @param qrCodeHistories the qr code histories
     */
    @Override
    public void cacheResult(List<QrCodeHistory> qrCodeHistories)
    {
        for (QrCodeHistory qrCodeHistory : qrCodeHistories)
        {
            if (dummyEntityCache.getResult(QrCodeHistoryImpl.class, qrCodeHistory.getPrimaryKey()) == null)
            {
                cacheResult(qrCodeHistory);
            }
        }
    }


    /**
     * Clears the cache for all qr code histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(QrCodeHistoryImpl.class);
        dummyFinderCache.clearCache(QrCodeHistoryImpl.class);
    }


    /**
     * Clears the cache for the qr code history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(QrCodeHistory qrCodeHistory)
    {
        dummyEntityCache.removeResult(QrCodeHistoryImpl.class, qrCodeHistory);
    }


    @Override
    public void clearCache(List<QrCodeHistory> qrCodeHistories)
    {
        for (QrCodeHistory qrCodeHistory : qrCodeHistories)
        {
            dummyEntityCache.removeResult(QrCodeHistoryImpl.class, qrCodeHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(QrCodeHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(QrCodeHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new qr code history with the primary key. Does not add the qr code
     * history to the database.
     *
     * @param qrCodeHistoryIndex the primary key for the new qr code history
     * @return the new qr code history
     */
    @Override
    public QrCodeHistory create(long qrCodeHistoryIndex)
    {
        QrCodeHistory qrCodeHistory = new QrCodeHistoryImpl();
        qrCodeHistory.setNew(true);
        qrCodeHistory.setPrimaryKey(qrCodeHistoryIndex);
        qrCodeHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return qrCodeHistory;
    }


    /**
     * Removes the qr code history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history that was removed
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    @Override
    public QrCodeHistory remove(long qrCodeHistoryIndex) throws NoSuchQrCodeHistoryException
    {
        return remove((Serializable) qrCodeHistoryIndex);
    }


    /**
     * Removes the qr code history with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the qr code history
     * @return the qr code history that was removed
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    @Override
    public QrCodeHistory remove(Serializable primaryKey) throws NoSuchQrCodeHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            QrCodeHistory qrCodeHistory = (QrCodeHistory) session.get(QrCodeHistoryImpl.class, primaryKey);
            if (qrCodeHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchQrCodeHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(qrCodeHistory);
        }
        catch (NoSuchQrCodeHistoryException noSuchEntityException)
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
    protected QrCodeHistory removeImpl(QrCodeHistory qrCodeHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(qrCodeHistory))
            {
                qrCodeHistory = (QrCodeHistory) session.get(QrCodeHistoryImpl.class, qrCodeHistory.getPrimaryKeyObj());
            }
            if (qrCodeHistory != null)
            {
                session.delete(qrCodeHistory);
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
        if (qrCodeHistory != null)
        {
            clearCache(qrCodeHistory);
        }
        return qrCodeHistory;
    }


    @Override
    public QrCodeHistory updateImpl(QrCodeHistory qrCodeHistory)
    {
        boolean isNew = qrCodeHistory.isNew();
        if (!(qrCodeHistory instanceof QrCodeHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(qrCodeHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(qrCodeHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in qrCodeHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom QrCodeHistory implementation " + qrCodeHistory.getClass());
        }
        QrCodeHistoryModelImpl qrCodeHistoryModelImpl = (QrCodeHistoryModelImpl) qrCodeHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(qrCodeHistory);
            }
            else
            {
                qrCodeHistory = (QrCodeHistory) session.merge(qrCodeHistory);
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
        dummyEntityCache.putResult(QrCodeHistoryImpl.class, qrCodeHistoryModelImpl, false, true);
        if (isNew)
        {
            qrCodeHistory.setNew(false);
        }
        qrCodeHistory.resetOriginalValues();
        return qrCodeHistory;
    }


    /**
     * Returns the qr code history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the qr code history
     * @return the qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    @Override
    public QrCodeHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchQrCodeHistoryException
    {
        QrCodeHistory qrCodeHistory = fetchByPrimaryKey(primaryKey);
        if (qrCodeHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchQrCodeHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return qrCodeHistory;
    }


    /**
     * Returns the qr code history with the primary key or throws a
     * <code>NoSuchQrCodeHistoryException</code> if it could not be found.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history
     * @throws NoSuchQrCodeHistoryException if a qr code history with the primary key
     *             could not be found
     */
    @Override
    public QrCodeHistory findByPrimaryKey(long qrCodeHistoryIndex) throws NoSuchQrCodeHistoryException
    {
        return findByPrimaryKey((Serializable) qrCodeHistoryIndex);
    }


    /**
     * Returns the qr code history with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param qrCodeHistoryIndex the primary key of the qr code history
     * @return the qr code history, or <code>null</code> if a qr code history with the
     *         primary key could not be found
     */
    @Override
    public QrCodeHistory fetchByPrimaryKey(long qrCodeHistoryIndex)
    {
        return fetchByPrimaryKey((Serializable) qrCodeHistoryIndex);
    }


    /**
     * Returns all the qr code histories.
     *
     * @return the qr code histories
     */
    @Override
    public List<QrCodeHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the qr code histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @return the range of qr code histories
     */
    @Override
    public List<QrCodeHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the qr code histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of qr code histories
     */
    @Override
    public List<QrCodeHistory> findAll(int start, int end, OrderByComparator<QrCodeHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the qr code histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr code histories
     * @param end the upper bound of the range of qr code histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of qr code histories
     */
    @Override
    public List<QrCodeHistory> findAll(int start, int end, OrderByComparator<QrCodeHistory> orderByComparator, boolean useFinderCache)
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
        List<QrCodeHistory> list = null;
        if (useFinderCache)
        {
            list = (List<QrCodeHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_QRCODEHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_QRCODEHISTORY;
                sql = sql.concat(QrCodeHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<QrCodeHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the qr code histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (QrCodeHistory qrCodeHistory : findAll())
        {
            remove(qrCodeHistory);
        }
    }


    /**
     * Returns the number of qr code histories.
     *
     * @return the number of qr code histories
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
                Query query = session.createQuery(_SQL_COUNT_QRCODEHISTORY);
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
        return "QrCodeHistoryIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_QRCODEHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return QrCodeHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the qr code history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new QrCodeHistoryModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SubscriberIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SubscriberIndex", "companyId"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"SubscriberIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(QrCodeHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_QRCODEHISTORY = "SELECT qrCodeHistory FROM QrCodeHistory qrCodeHistory";
    private static final String _SQL_SELECT_QRCODEHISTORY_WHERE = "SELECT qrCodeHistory FROM QrCodeHistory qrCodeHistory WHERE ";
    private static final String _SQL_COUNT_QRCODEHISTORY = "SELECT COUNT(qrCodeHistory) FROM QrCodeHistory qrCodeHistory";
    private static final String _SQL_COUNT_QRCODEHISTORY_WHERE = "SELECT COUNT(qrCodeHistory) FROM QrCodeHistory qrCodeHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "qrCodeHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No QrCodeHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No QrCodeHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(QrCodeHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"qrCodeHistoryIndex", "historyDate", "qrCodeIndex",
            "generateDate", "expiryDate", "sentTime", "status", "qrcodeString", "subscriberIndex", "entity", "entityIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class QrCodeHistoryModelArgumentsResolver implements ArgumentsResolver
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
            QrCodeHistoryModelImpl qrCodeHistoryModelImpl = (QrCodeHistoryModelImpl) baseModel;
            long columnBitmask = qrCodeHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(qrCodeHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= qrCodeHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(qrCodeHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return QrCodeHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return QrCodeHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(QrCodeHistoryModelImpl qrCodeHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = qrCodeHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = qrCodeHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}