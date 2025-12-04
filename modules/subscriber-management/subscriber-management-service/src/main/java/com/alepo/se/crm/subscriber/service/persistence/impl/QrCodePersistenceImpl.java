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

import com.alepo.se.crm.subscriber.exception.NoSuchQrCodeException;
import com.alepo.se.crm.subscriber.model.QrCode;
import com.alepo.se.crm.subscriber.model.QrCodeTable;
import com.alepo.se.crm.subscriber.model.impl.QrCodeImpl;
import com.alepo.se.crm.subscriber.model.impl.QrCodeModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.QrCodePersistence;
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
 * The persistence implementation for the qr code service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {QrCodePersistence.class, BasePersistence.class})
public class QrCodePersistenceImpl extends BasePersistenceImpl<QrCode> implements QrCodePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>QrCodeUtil</code>
     * to access the qr code persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = QrCodeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchQrCodeException</code> if it could not be found.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    @Override
    public QrCode findBySubscriberIndex(Long subscriberIndex, long companyId) throws NoSuchQrCodeException
    {
        QrCode qrCode = fetchBySubscriberIndex(subscriberIndex, companyId);
        if (qrCode == null)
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
            throw new NoSuchQrCodeException(sb.toString());
        }
        return qrCode;
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    @Override
    public QrCode fetchBySubscriberIndex(Long subscriberIndex, long companyId)
    {
        return fetchBySubscriberIndex(subscriberIndex, companyId, true);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    @Override
    public QrCode fetchBySubscriberIndex(Long subscriberIndex, long companyId, boolean useFinderCache)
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
        if (result instanceof QrCode)
        {
            QrCode qrCode = (QrCode) result;
            if (!Objects.equals(subscriberIndex, qrCode.getSubscriberIndex()) || (companyId != qrCode.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_QRCODE_WHERE);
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
                List<QrCode> list = query.list();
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
                            _log.warn("QrCodePersistenceImpl.fetchBySubscriberIndex(Long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    QrCode qrCode = list.get(0);
                    result = qrCode;
                    cacheResult(qrCode);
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
            return (QrCode) result;
        }
    }


    /**
     * Removes the qr code where subscriberIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the qr code that was removed
     */
    @Override
    public QrCode removeBySubscriberIndex(Long subscriberIndex, long companyId) throws NoSuchQrCodeException
    {
        QrCode qrCode = findBySubscriberIndex(subscriberIndex, companyId);
        return remove(qrCode);
    }


    /**
     * Returns the number of qr codes where subscriberIndex = &#63; and companyId = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param companyId the company ID
     * @return the number of matching qr codes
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
            sb.append(_SQL_COUNT_QRCODE_WHERE);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_SUBSCRIBERINDEX_2 = "qrCode.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "qrCode.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the qr codes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching qr codes
     */
    @Override
    public List<QrCode> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of matching qr codes
     */
    @Override
    public List<QrCode> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching qr codes
     */
    @Override
    public List<QrCode> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCode> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the qr codes where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching qr codes
     */
    @Override
    public List<QrCode> findByCompanyId(long companyId, int start, int end, OrderByComparator<QrCode> orderByComparator, boolean useFinderCache)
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
        List<QrCode> list = null;
        if (useFinderCache)
        {
            list = (List<QrCode>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (QrCode qrCode : list)
                {
                    if (companyId != qrCode.getCompanyId())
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
            sb.append(_SQL_SELECT_QRCODE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(QrCodeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<QrCode>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    @Override
    public QrCode findByCompanyId_First(long companyId, OrderByComparator<QrCode> orderByComparator) throws NoSuchQrCodeException
    {
        QrCode qrCode = fetchByCompanyId_First(companyId, orderByComparator);
        if (qrCode != null)
        {
            return qrCode;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchQrCodeException(sb.toString());
    }


    /**
     * Returns the first qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching qr code, or <code>null</code> if a matching qr code
     *         could not be found
     */
    @Override
    public QrCode fetchByCompanyId_First(long companyId, OrderByComparator<QrCode> orderByComparator)
    {
        List<QrCode> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    @Override
    public QrCode findByCompanyId_Last(long companyId, OrderByComparator<QrCode> orderByComparator) throws NoSuchQrCodeException
    {
        QrCode qrCode = fetchByCompanyId_Last(companyId, orderByComparator);
        if (qrCode != null)
        {
            return qrCode;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchQrCodeException(sb.toString());
    }


    /**
     * Returns the last qr code in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching qr code, or <code>null</code> if a matching qr code could
     *         not be found
     */
    @Override
    public QrCode fetchByCompanyId_Last(long companyId, OrderByComparator<QrCode> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<QrCode> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the qr codes before and after the current qr code in the ordered set where
     * companyId = &#63;.
     *
     * @param qrCodeIndex the primary key of the current qr code
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    @Override
    public QrCode[] findByCompanyId_PrevAndNext(long qrCodeIndex, long companyId, OrderByComparator<QrCode> orderByComparator)
            throws NoSuchQrCodeException
    {
        QrCode qrCode = findByPrimaryKey(qrCodeIndex);
        Session session = null;
        try
        {
            session = openSession();
            QrCode[] array = new QrCodeImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, qrCode, companyId, orderByComparator, true);
            array[1] = qrCode;
            array[2] = getByCompanyId_PrevAndNext(session, qrCode, companyId, orderByComparator, false);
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


    protected QrCode getByCompanyId_PrevAndNext(Session session, QrCode qrCode, long companyId, OrderByComparator<QrCode> orderByComparator,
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
        sb.append(_SQL_SELECT_QRCODE_WHERE);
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
            sb.append(QrCodeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(qrCode))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<QrCode> list = query.list();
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
     * Removes all the qr codes where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (QrCode qrCode : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(qrCode);
        }
    }


    /**
     * Returns the number of qr codes where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching qr codes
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
            sb.append(_SQL_COUNT_QRCODE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "qrCode.companyId = ?";
    private FinderPath _finderPathFetchBysubscriberAndEntity;
    private FinderPath _finderPathCountBysubscriberAndEntity;


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or throws a <code>NoSuchQrCodeException</code> if it could not
     * be found.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the matching qr code
     * @throws NoSuchQrCodeException if a matching qr code could not be found
     */
    @Override
    public QrCode findBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex) throws NoSuchQrCodeException
    {
        QrCode qrCode = fetchBysubscriberAndEntity(subscriberIndex, entity, entityIndex);
        if (qrCode == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("subscriberIndex=");
            sb.append(subscriberIndex);
            sb.append(", entity=");
            sb.append(entity);
            sb.append(", entityIndex=");
            sb.append(entityIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchQrCodeException(sb.toString());
        }
        return qrCode;
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    @Override
    public QrCode fetchBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex)
    {
        return fetchBysubscriberAndEntity(subscriberIndex, entity, entityIndex, true);
    }


    /**
     * Returns the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @param useFinderCache whether to use the finder cache
     * @return the matching qr code, or <code>null</code> if a matching qr code could not
     *         be found
     */
    @Override
    public QrCode fetchBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex, boolean useFinderCache)
    {
        entity = Objects.toString(entity, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{subscriberIndex, entity, entityIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBysubscriberAndEntity, finderArgs);
        }
        if (result instanceof QrCode)
        {
            QrCode qrCode = (QrCode) result;
            if (!Objects.equals(subscriberIndex, qrCode.getSubscriberIndex()) || !Objects.equals(entity, qrCode.getEntity())
                    || !Objects.equals(entityIndex, qrCode.getEntityIndex()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_QRCODE_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_SUBSCRIBERINDEX_2);
            boolean bindEntity = false;
            if (entity.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITY_3);
            }
            else
            {
                bindEntity = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITY_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITYINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex.longValue());
                if (bindEntity)
                {
                    queryPos.add(entity);
                }
                queryPos.add(entityIndex.longValue());
                List<QrCode> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBysubscriberAndEntity, finderArgs, list);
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
                                finderArgs = new Object[]{subscriberIndex, entity, entityIndex};
                            }
                            _log.warn("QrCodePersistenceImpl.fetchBysubscriberAndEntity(Long, String, Long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    QrCode qrCode = list.get(0);
                    result = qrCode;
                    cacheResult(qrCode);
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
            return (QrCode) result;
        }
    }


    /**
     * Removes the qr code where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63; from the database.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the qr code that was removed
     */
    @Override
    public QrCode removeBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex) throws NoSuchQrCodeException
    {
        QrCode qrCode = findBysubscriberAndEntity(subscriberIndex, entity, entityIndex);
        return remove(qrCode);
    }


    /**
     * Returns the number of qr codes where subscriberIndex = &#63; and entity = &#63; and
     * entityIndex = &#63;.
     *
     * @param subscriberIndex the subscriber index
     * @param entity the entity
     * @param entityIndex the entity index
     * @return the number of matching qr codes
     */
    @Override
    public int countBysubscriberAndEntity(Long subscriberIndex, String entity, Long entityIndex)
    {
        entity = Objects.toString(entity, "");
        FinderPath finderPath = _finderPathCountBysubscriberAndEntity;
        Object[] finderArgs = new Object[]{subscriberIndex, entity, entityIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_QRCODE_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_SUBSCRIBERINDEX_2);
            boolean bindEntity = false;
            if (entity.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITY_3);
            }
            else
            {
                bindEntity = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITY_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITYINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriberIndex.longValue());
                if (bindEntity)
                {
                    queryPos.add(entity);
                }
                queryPos.add(entityIndex.longValue());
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

    private static final String _FINDER_COLUMN_SUBSCRIBERANDENTITY_SUBSCRIBERINDEX_2 = "qrCode.subscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITY_2 = "qrCode.entity = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITY_3 = "(qrCode.entity IS NULL OR qrCode.entity = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDENTITY_ENTITYINDEX_2 = "qrCode.entityIndex = ?";


    public QrCodePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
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
        setModelClass(QrCode.class);
        setModelImplClass(QrCodeImpl.class);
        setModelPKClass(long.class);
        setTable(QrCodeTable.INSTANCE);
    }


    /**
     * Caches the qr code in the entity cache if it is enabled.
     *
     * @param qrCode the qr code
     */
    @Override
    public void cacheResult(QrCode qrCode)
    {
        dummyEntityCache.putResult(QrCodeImpl.class, qrCode.getPrimaryKey(), qrCode);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndex, new Object[]{qrCode.getSubscriberIndex(), qrCode.getCompanyId()}, qrCode);
        dummyFinderCache.putResult(_finderPathFetchBysubscriberAndEntity,
                new Object[]{qrCode.getSubscriberIndex(), qrCode.getEntity(), qrCode.getEntityIndex()}, qrCode);
    }


    /**
     * Caches the qr codes in the entity cache if it is enabled.
     *
     * @param qrCodes the qr codes
     */
    @Override
    public void cacheResult(List<QrCode> qrCodes)
    {
        for (QrCode qrCode : qrCodes)
        {
            if (dummyEntityCache.getResult(QrCodeImpl.class, qrCode.getPrimaryKey()) == null)
            {
                cacheResult(qrCode);
            }
        }
    }


    /**
     * Clears the cache for all qr codes.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(QrCodeImpl.class);
        dummyFinderCache.clearCache(QrCodeImpl.class);
    }


    /**
     * Clears the cache for the qr code.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(QrCode qrCode)
    {
        dummyEntityCache.removeResult(QrCodeImpl.class, qrCode);
    }


    @Override
    public void clearCache(List<QrCode> qrCodes)
    {
        for (QrCode qrCode : qrCodes)
        {
            dummyEntityCache.removeResult(QrCodeImpl.class, qrCode);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(QrCodeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(QrCodeImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(QrCodeModelImpl qrCodeModelImpl)
    {
        Object[] args = new Object[]{qrCodeModelImpl.getSubscriberIndex(), qrCodeModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndex, args, qrCodeModelImpl);
        args = new Object[]{qrCodeModelImpl.getSubscriberIndex(), qrCodeModelImpl.getEntity(), qrCodeModelImpl.getEntityIndex()};
        dummyFinderCache.putResult(_finderPathCountBysubscriberAndEntity, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBysubscriberAndEntity, args, qrCodeModelImpl);
    }


    /**
     * Creates a new qr code with the primary key. Does not add the qr code to the
     * database.
     *
     * @param qrCodeIndex the primary key for the new qr code
     * @return the new qr code
     */
    @Override
    public QrCode create(long qrCodeIndex)
    {
        QrCode qrCode = new QrCodeImpl();
        qrCode.setNew(true);
        qrCode.setPrimaryKey(qrCodeIndex);
        qrCode.setCompanyId(CompanyThreadLocal.getCompanyId());
        return qrCode;
    }


    /**
     * Removes the qr code with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code that was removed
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    @Override
    public QrCode remove(long qrCodeIndex) throws NoSuchQrCodeException
    {
        return remove((Serializable) qrCodeIndex);
    }


    /**
     * Removes the qr code with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the qr code
     * @return the qr code that was removed
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    @Override
    public QrCode remove(Serializable primaryKey) throws NoSuchQrCodeException
    {
        Session session = null;
        try
        {
            session = openSession();
            QrCode qrCode = (QrCode) session.get(QrCodeImpl.class, primaryKey);
            if (qrCode == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchQrCodeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(qrCode);
        }
        catch (NoSuchQrCodeException noSuchEntityException)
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
    protected QrCode removeImpl(QrCode qrCode)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(qrCode))
            {
                qrCode = (QrCode) session.get(QrCodeImpl.class, qrCode.getPrimaryKeyObj());
            }
            if (qrCode != null)
            {
                session.delete(qrCode);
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
        if (qrCode != null)
        {
            clearCache(qrCode);
        }
        return qrCode;
    }


    @Override
    public QrCode updateImpl(QrCode qrCode)
    {
        boolean isNew = qrCode.isNew();
        if (!(qrCode instanceof QrCodeModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(qrCode.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(qrCode);
                throw new IllegalArgumentException("Implement ModelWrapper in qrCode proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom QrCode implementation " + qrCode.getClass());
        }
        QrCodeModelImpl qrCodeModelImpl = (QrCodeModelImpl) qrCode;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(qrCode);
            }
            else
            {
                qrCode = (QrCode) session.merge(qrCode);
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
        dummyEntityCache.putResult(QrCodeImpl.class, qrCodeModelImpl, false, true);
        cacheUniqueFindersCache(qrCodeModelImpl);
        if (isNew)
        {
            qrCode.setNew(false);
        }
        qrCode.resetOriginalValues();
        return qrCode;
    }


    /**
     * Returns the qr code with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the qr code
     * @return the qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    @Override
    public QrCode findByPrimaryKey(Serializable primaryKey) throws NoSuchQrCodeException
    {
        QrCode qrCode = fetchByPrimaryKey(primaryKey);
        if (qrCode == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchQrCodeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return qrCode;
    }


    /**
     * Returns the qr code with the primary key or throws a
     * <code>NoSuchQrCodeException</code> if it could not be found.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code
     * @throws NoSuchQrCodeException if a qr code with the primary key could not be found
     */
    @Override
    public QrCode findByPrimaryKey(long qrCodeIndex) throws NoSuchQrCodeException
    {
        return findByPrimaryKey((Serializable) qrCodeIndex);
    }


    /**
     * Returns the qr code with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param qrCodeIndex the primary key of the qr code
     * @return the qr code, or <code>null</code> if a qr code with the primary key could
     *         not be found
     */
    @Override
    public QrCode fetchByPrimaryKey(long qrCodeIndex)
    {
        return fetchByPrimaryKey((Serializable) qrCodeIndex);
    }


    /**
     * Returns all the qr codes.
     *
     * @return the qr codes
     */
    @Override
    public List<QrCode> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @return the range of qr codes
     */
    @Override
    public List<QrCode> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of qr codes
     */
    @Override
    public List<QrCode> findAll(int start, int end, OrderByComparator<QrCode> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the qr codes.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>QrCodeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of qr codes
     * @param end the upper bound of the range of qr codes (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of qr codes
     */
    @Override
    public List<QrCode> findAll(int start, int end, OrderByComparator<QrCode> orderByComparator, boolean useFinderCache)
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
        List<QrCode> list = null;
        if (useFinderCache)
        {
            list = (List<QrCode>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_QRCODE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_QRCODE;
                sql = sql.concat(QrCodeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<QrCode>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the qr codes from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (QrCode qrCode : findAll())
        {
            remove(qrCode);
        }
    }


    /**
     * Returns the number of qr codes.
     *
     * @return the number of qr codes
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
                Query query = session.createQuery(_SQL_COUNT_QRCODE);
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
        return "QrCodeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_QRCODE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return QrCodeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the qr code persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new QrCodeModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberIndex",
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
        _finderPathFetchBysubscriberAndEntity = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBysubscriberAndEntity",
                new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"SubscriberIndex", "Entity", "EntityIndex"}, true);
        _finderPathCountBysubscriberAndEntity = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBysubscriberAndEntity",
                new String[]{Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"SubscriberIndex", "Entity", "EntityIndex"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(QrCodeImpl.class.getName());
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
    private static final String _SQL_SELECT_QRCODE = "SELECT qrCode FROM QrCode qrCode";
    private static final String _SQL_SELECT_QRCODE_WHERE = "SELECT qrCode FROM QrCode qrCode WHERE ";
    private static final String _SQL_COUNT_QRCODE = "SELECT COUNT(qrCode) FROM QrCode qrCode";
    private static final String _SQL_COUNT_QRCODE_WHERE = "SELECT COUNT(qrCode) FROM QrCode qrCode WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "qrCode.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No QrCode exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No QrCode exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(QrCodePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"qrCodeIndex", "generateDate", "expiryDate", "sentTime",
            "status", "qrcodeString", "subscriberIndex", "entity", "entityIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class QrCodeModelArgumentsResolver implements ArgumentsResolver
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
            QrCodeModelImpl qrCodeModelImpl = (QrCodeModelImpl) baseModel;
            long columnBitmask = qrCodeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(qrCodeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= qrCodeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(qrCodeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return QrCodeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return QrCodeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(QrCodeModelImpl qrCodeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = qrCodeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = qrCodeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}