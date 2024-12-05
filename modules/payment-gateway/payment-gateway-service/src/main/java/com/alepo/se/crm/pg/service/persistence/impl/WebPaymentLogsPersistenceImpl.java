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
package com.alepo.se.crm.pg.service.persistence.impl;

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentLogsException;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentLogsTable;
import com.alepo.se.crm.pg.model.impl.WebPaymentLogsImpl;
import com.alepo.se.crm.pg.model.impl.WebPaymentLogsModelImpl;
import com.alepo.se.crm.pg.service.persistence.WebPaymentLogsPersistence;
import com.alepo.se.crm.pg.service.persistence.impl.constants.paymentgatewayPersistenceConstants;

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
 * The persistence implementation for the web payment logs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebPaymentLogsPersistence.class, BasePersistence.class})
public class WebPaymentLogsPersistenceImpl extends BasePersistenceImpl<WebPaymentLogs> implements WebPaymentLogsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebPaymentLogsUtil</code> to access the web payment logs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebPaymentLogsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the web payment logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment logses
     */
    @Override
    public List<WebPaymentLogs> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @return the range of matching web payment logses
     */
    @Override
    public List<WebPaymentLogs> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment logses
     */
    @Override
    public List<WebPaymentLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebPaymentLogs> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment logses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment logses
     */
    @Override
    public List<WebPaymentLogs> findByCompanyId(long companyId, int start, int end, OrderByComparator<WebPaymentLogs> orderByComparator,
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
        List<WebPaymentLogs> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebPaymentLogs webPaymentLogs : list)
                {
                    if (companyId != webPaymentLogs.getCompanyId())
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
            sb.append(_SQL_SELECT_WEBPAYMENTLOGS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebPaymentLogsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebPaymentLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment logs
     * @throws NoSuchWebPaymentLogsException if a matching web payment logs could not be
     *             found
     */
    @Override
    public WebPaymentLogs findByCompanyId_First(long companyId, OrderByComparator<WebPaymentLogs> orderByComparator)
            throws NoSuchWebPaymentLogsException
    {
        WebPaymentLogs webPaymentLogs = fetchByCompanyId_First(companyId, orderByComparator);
        if (webPaymentLogs != null)
        {
            return webPaymentLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentLogsException(sb.toString());
    }


    /**
     * Returns the first web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment logs, or <code>null</code> if a matching web
     *         payment logs could not be found
     */
    @Override
    public WebPaymentLogs fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentLogs> orderByComparator)
    {
        List<WebPaymentLogs> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment logs
     * @throws NoSuchWebPaymentLogsException if a matching web payment logs could not be
     *             found
     */
    @Override
    public WebPaymentLogs findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentLogs> orderByComparator)
            throws NoSuchWebPaymentLogsException
    {
        WebPaymentLogs webPaymentLogs = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webPaymentLogs != null)
        {
            return webPaymentLogs;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentLogsException(sb.toString());
    }


    /**
     * Returns the last web payment logs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment logs, or <code>null</code> if a matching web
     *         payment logs could not be found
     */
    @Override
    public WebPaymentLogs fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentLogs> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebPaymentLogs> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the web payment logses before and after the current web payment logs in the
     * ordered set where companyId = &#63;.
     *
     * @param paymentLogIndex the primary key of the current web payment logs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment logs
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    @Override
    public WebPaymentLogs[] findByCompanyId_PrevAndNext(long paymentLogIndex, long companyId, OrderByComparator<WebPaymentLogs> orderByComparator)
            throws NoSuchWebPaymentLogsException
    {
        WebPaymentLogs webPaymentLogs = findByPrimaryKey(paymentLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentLogs[] array = new WebPaymentLogsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webPaymentLogs, companyId, orderByComparator, true);
            array[1] = webPaymentLogs;
            array[2] = getByCompanyId_PrevAndNext(session, webPaymentLogs, companyId, orderByComparator, false);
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


    protected WebPaymentLogs getByCompanyId_PrevAndNext(Session session, WebPaymentLogs webPaymentLogs, long companyId,
            OrderByComparator<WebPaymentLogs> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBPAYMENTLOGS_WHERE);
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
            sb.append(WebPaymentLogsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webPaymentLogs))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebPaymentLogs> list = query.list();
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
     * Removes all the web payment logses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebPaymentLogs webPaymentLogs : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webPaymentLogs);
        }
    }


    /**
     * Returns the number of web payment logses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment logses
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
            sb.append(_SQL_COUNT_WEBPAYMENTLOGS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webPaymentLogs.companyId = ?";


    public WebPaymentLogsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("transactionFee", "Transactionfee");
        dbColumnNames.put("invoiceNumber", "InvoiceNumber");
        setDBColumnNames(dbColumnNames);
        setModelClass(WebPaymentLogs.class);
        setModelImplClass(WebPaymentLogsImpl.class);
        setModelPKClass(long.class);
        setTable(WebPaymentLogsTable.INSTANCE);
    }


    /**
     * Caches the web payment logs in the entity cache if it is enabled.
     *
     * @param webPaymentLogs the web payment logs
     */
    @Override
    public void cacheResult(WebPaymentLogs webPaymentLogs)
    {
        dummyEntityCache.putResult(WebPaymentLogsImpl.class, webPaymentLogs.getPrimaryKey(), webPaymentLogs);
    }


    /**
     * Caches the web payment logses in the entity cache if it is enabled.
     *
     * @param webPaymentLogses the web payment logses
     */
    @Override
    public void cacheResult(List<WebPaymentLogs> webPaymentLogses)
    {
        for (WebPaymentLogs webPaymentLogs : webPaymentLogses)
        {
            if (dummyEntityCache.getResult(WebPaymentLogsImpl.class, webPaymentLogs.getPrimaryKey()) == null)
            {
                cacheResult(webPaymentLogs);
            }
        }
    }


    /**
     * Clears the cache for all web payment logses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(WebPaymentLogsImpl.class);
        dummyFinderCache.clearCache(WebPaymentLogsImpl.class);
    }


    /**
     * Clears the cache for the web payment logs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebPaymentLogs webPaymentLogs)
    {
        dummyEntityCache.removeResult(WebPaymentLogsImpl.class, webPaymentLogs);
    }


    @Override
    public void clearCache(List<WebPaymentLogs> webPaymentLogses)
    {
        for (WebPaymentLogs webPaymentLogs : webPaymentLogses)
        {
            dummyEntityCache.removeResult(WebPaymentLogsImpl.class, webPaymentLogs);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(WebPaymentLogsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(WebPaymentLogsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new web payment logs with the primary key. Does not add the web payment
     * logs to the database.
     *
     * @param paymentLogIndex the primary key for the new web payment logs
     * @return the new web payment logs
     */
    @Override
    public WebPaymentLogs create(long paymentLogIndex)
    {
        WebPaymentLogs webPaymentLogs = new WebPaymentLogsImpl();
        webPaymentLogs.setNew(true);
        webPaymentLogs.setPrimaryKey(paymentLogIndex);
        webPaymentLogs.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentLogs;
    }


    /**
     * Removes the web payment logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs that was removed
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    @Override
    public WebPaymentLogs remove(long paymentLogIndex) throws NoSuchWebPaymentLogsException
    {
        return remove((Serializable) paymentLogIndex);
    }


    /**
     * Removes the web payment logs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the web payment logs
     * @return the web payment logs that was removed
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    @Override
    public WebPaymentLogs remove(Serializable primaryKey) throws NoSuchWebPaymentLogsException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentLogs webPaymentLogs = (WebPaymentLogs) session.get(WebPaymentLogsImpl.class, primaryKey);
            if (webPaymentLogs == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebPaymentLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webPaymentLogs);
        }
        catch (NoSuchWebPaymentLogsException noSuchEntityException)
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
    protected WebPaymentLogs removeImpl(WebPaymentLogs webPaymentLogs)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webPaymentLogs))
            {
                webPaymentLogs = (WebPaymentLogs) session.get(WebPaymentLogsImpl.class, webPaymentLogs.getPrimaryKeyObj());
            }
            if (webPaymentLogs != null)
            {
                session.delete(webPaymentLogs);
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
        if (webPaymentLogs != null)
        {
            clearCache(webPaymentLogs);
        }
        return webPaymentLogs;
    }


    @Override
    public WebPaymentLogs updateImpl(WebPaymentLogs webPaymentLogs)
    {
        boolean isNew = webPaymentLogs.isNew();
        if (!(webPaymentLogs instanceof WebPaymentLogsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webPaymentLogs.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webPaymentLogs);
                throw new IllegalArgumentException("Implement ModelWrapper in webPaymentLogs proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom WebPaymentLogs implementation " + webPaymentLogs.getClass());
        }
        WebPaymentLogsModelImpl webPaymentLogsModelImpl = (WebPaymentLogsModelImpl) webPaymentLogs;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webPaymentLogs);
            }
            else
            {
                webPaymentLogs = (WebPaymentLogs) session.merge(webPaymentLogs);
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
        dummyEntityCache.putResult(WebPaymentLogsImpl.class, webPaymentLogsModelImpl, false, true);
        if (isNew)
        {
            webPaymentLogs.setNew(false);
        }
        webPaymentLogs.resetOriginalValues();
        return webPaymentLogs;
    }


    /**
     * Returns the web payment logs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the web payment logs
     * @return the web payment logs
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    @Override
    public WebPaymentLogs findByPrimaryKey(Serializable primaryKey) throws NoSuchWebPaymentLogsException
    {
        WebPaymentLogs webPaymentLogs = fetchByPrimaryKey(primaryKey);
        if (webPaymentLogs == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebPaymentLogsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webPaymentLogs;
    }


    /**
     * Returns the web payment logs with the primary key or throws a
     * <code>NoSuchWebPaymentLogsException</code> if it could not be found.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs
     * @throws NoSuchWebPaymentLogsException if a web payment logs with the primary key
     *             could not be found
     */
    @Override
    public WebPaymentLogs findByPrimaryKey(long paymentLogIndex) throws NoSuchWebPaymentLogsException
    {
        return findByPrimaryKey((Serializable) paymentLogIndex);
    }


    /**
     * Returns the web payment logs with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param paymentLogIndex the primary key of the web payment logs
     * @return the web payment logs, or <code>null</code> if a web payment logs with the
     *         primary key could not be found
     */
    @Override
    public WebPaymentLogs fetchByPrimaryKey(long paymentLogIndex)
    {
        return fetchByPrimaryKey((Serializable) paymentLogIndex);
    }


    /**
     * Returns all the web payment logses.
     *
     * @return the web payment logses
     */
    @Override
    public List<WebPaymentLogs> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @return the range of web payment logses
     */
    @Override
    public List<WebPaymentLogs> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment logses
     */
    @Override
    public List<WebPaymentLogs> findAll(int start, int end, OrderByComparator<WebPaymentLogs> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment logses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>WebPaymentLogsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment logses
     * @param end the upper bound of the range of web payment logses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment logses
     */
    @Override
    public List<WebPaymentLogs> findAll(int start, int end, OrderByComparator<WebPaymentLogs> orderByComparator, boolean useFinderCache)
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
        List<WebPaymentLogs> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentLogs>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBPAYMENTLOGS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBPAYMENTLOGS;
                sql = sql.concat(WebPaymentLogsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebPaymentLogs>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the web payment logses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebPaymentLogs webPaymentLogs : findAll())
        {
            remove(webPaymentLogs);
        }
    }


    /**
     * Returns the number of web payment logses.
     *
     * @return the number of web payment logses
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
                Query query = session.createQuery(_SQL_COUNT_WEBPAYMENTLOGS);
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
        return "paymentLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBPAYMENTLOGS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebPaymentLogsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the web payment logs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new WebPaymentLogsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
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
        dummyEntityCache.removeCache(WebPaymentLogsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = paymentgatewayPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = paymentgatewayPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = paymentgatewayPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_WEBPAYMENTLOGS = "SELECT webPaymentLogs FROM WebPaymentLogs webPaymentLogs";
    private static final String _SQL_SELECT_WEBPAYMENTLOGS_WHERE = "SELECT webPaymentLogs FROM WebPaymentLogs webPaymentLogs WHERE ";
    private static final String _SQL_COUNT_WEBPAYMENTLOGS = "SELECT COUNT(webPaymentLogs) FROM WebPaymentLogs webPaymentLogs";
    private static final String _SQL_COUNT_WEBPAYMENTLOGS_WHERE = "SELECT COUNT(webPaymentLogs) FROM WebPaymentLogs webPaymentLogs WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webPaymentLogs.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebPaymentLogs exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebPaymentLogs exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebPaymentLogsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"transactionFee", "invoiceNumber"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebPaymentLogsModelArgumentsResolver implements ArgumentsResolver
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
            WebPaymentLogsModelImpl webPaymentLogsModelImpl = (WebPaymentLogsModelImpl) baseModel;
            long columnBitmask = webPaymentLogsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webPaymentLogsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webPaymentLogsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webPaymentLogsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebPaymentLogsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebPaymentLogsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebPaymentLogsModelImpl webPaymentLogsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webPaymentLogsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webPaymentLogsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}