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

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponseTable;
import com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseImpl;
import com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseModelImpl;
import com.alepo.se.crm.pg.service.persistence.WebPaymentRetryResponsePersistence;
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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the web payment retry response service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebPaymentRetryResponsePersistence.class, BasePersistence.class})
public class WebPaymentRetryResponsePersistenceImpl extends BasePersistenceImpl<WebPaymentRetryResponse> implements WebPaymentRetryResponsePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebPaymentRetryResponseUtil</code> to access the web payment retry response
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebPaymentRetryResponseImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the web payment retry responses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment retry responses where companyId = &#63;.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @return the range of matching web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment retry responses where companyId =
     * &#63;.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment retry responses where companyId =
     * &#63;.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator, boolean useFinderCache)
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
        List<WebPaymentRetryResponse> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentRetryResponse>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebPaymentRetryResponse webPaymentRetryResponse : list)
                {
                    if (companyId != webPaymentRetryResponse.getCompanyId())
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
            sb.append(_SQL_SELECT_WEBPAYMENTRETRYRESPONSE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebPaymentRetryResponseModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebPaymentRetryResponse>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a matching web payment retry
     *             response could not be found
     */
    @Override
    public WebPaymentRetryResponse findByCompanyId_First(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws NoSuchWebPaymentRetryResponseException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = fetchByCompanyId_First(companyId, orderByComparator);
        if (webPaymentRetryResponse != null)
        {
            return webPaymentRetryResponse;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentRetryResponseException(sb.toString());
    }


    /**
     * Returns the first web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment retry response, or <code>null</code> if a
     *         matching web payment retry response could not be found
     */
    @Override
    public WebPaymentRetryResponse fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        List<WebPaymentRetryResponse> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a matching web payment retry
     *             response could not be found
     */
    @Override
    public WebPaymentRetryResponse findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
            throws NoSuchWebPaymentRetryResponseException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webPaymentRetryResponse != null)
        {
            return webPaymentRetryResponse;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentRetryResponseException(sb.toString());
    }


    /**
     * Returns the last web payment retry response in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment retry response, or <code>null</code> if a
     *         matching web payment retry response could not be found
     */
    @Override
    public WebPaymentRetryResponse fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebPaymentRetryResponse> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the web payment retry responses before and after the current web payment
     * retry response in the ordered set where companyId = &#63;.
     *
     * @param responseLogIndex the primary key of the current web payment retry response
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse[] findByCompanyId_PrevAndNext(long responseLogIndex, long companyId,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator) throws NoSuchWebPaymentRetryResponseException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = findByPrimaryKey(responseLogIndex);
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentRetryResponse[] array = new WebPaymentRetryResponseImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webPaymentRetryResponse, companyId, orderByComparator, true);
            array[1] = webPaymentRetryResponse;
            array[2] = getByCompanyId_PrevAndNext(session, webPaymentRetryResponse, companyId, orderByComparator, false);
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


    protected WebPaymentRetryResponse getByCompanyId_PrevAndNext(Session session, WebPaymentRetryResponse webPaymentRetryResponse, long companyId,
            OrderByComparator<WebPaymentRetryResponse> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBPAYMENTRETRYRESPONSE_WHERE);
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
            sb.append(WebPaymentRetryResponseModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webPaymentRetryResponse))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebPaymentRetryResponse> list = query.list();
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
     * Removes all the web payment retry responses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webPaymentRetryResponse);
        }
    }


    /**
     * Returns the number of web payment retry responses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment retry responses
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
            sb.append(_SQL_COUNT_WEBPAYMENTRETRYRESPONSE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webPaymentRetryResponse.companyId = ?";


    public WebPaymentRetryResponsePersistenceImpl()
    {
        setModelClass(WebPaymentRetryResponse.class);
        setModelImplClass(WebPaymentRetryResponseImpl.class);
        setModelPKClass(long.class);
        setTable(WebPaymentRetryResponseTable.INSTANCE);
    }


    /**
     * Caches the web payment retry response in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponse the web payment retry response
     */
    @Override
    public void cacheResult(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        dummyEntityCache.putResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse.getPrimaryKey(), webPaymentRetryResponse);
    }


    /**
     * Caches the web payment retry responses in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponses the web payment retry responses
     */
    @Override
    public void cacheResult(List<WebPaymentRetryResponse> webPaymentRetryResponses)
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : webPaymentRetryResponses)
        {
            if (dummyEntityCache.getResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse.getPrimaryKey()) == null)
            {
                cacheResult(webPaymentRetryResponse);
            }
        }
    }


    /**
     * Clears the cache for all web payment retry responses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(WebPaymentRetryResponseImpl.class);
        dummyFinderCache.clearCache(WebPaymentRetryResponseImpl.class);
    }


    /**
     * Clears the cache for the web payment retry response.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        dummyEntityCache.removeResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse);
    }


    @Override
    public void clearCache(List<WebPaymentRetryResponse> webPaymentRetryResponses)
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : webPaymentRetryResponses)
        {
            dummyEntityCache.removeResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(WebPaymentRetryResponseImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(WebPaymentRetryResponseImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new web payment retry response with the primary key. Does not add the web
     * payment retry response to the database.
     *
     * @param responseLogIndex the primary key for the new web payment retry response
     * @return the new web payment retry response
     */
    @Override
    public WebPaymentRetryResponse create(long responseLogIndex)
    {
        WebPaymentRetryResponse webPaymentRetryResponse = new WebPaymentRetryResponseImpl();
        webPaymentRetryResponse.setNew(true);
        webPaymentRetryResponse.setPrimaryKey(responseLogIndex);
        webPaymentRetryResponse.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentRetryResponse;
    }


    /**
     * Removes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse remove(long responseLogIndex) throws NoSuchWebPaymentRetryResponseException
    {
        return remove((Serializable) responseLogIndex);
    }


    /**
     * Removes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse remove(Serializable primaryKey) throws NoSuchWebPaymentRetryResponseException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentRetryResponse webPaymentRetryResponse = (WebPaymentRetryResponse) session.get(WebPaymentRetryResponseImpl.class, primaryKey);
            if (webPaymentRetryResponse == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebPaymentRetryResponseException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webPaymentRetryResponse);
        }
        catch (NoSuchWebPaymentRetryResponseException noSuchEntityException)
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
    protected WebPaymentRetryResponse removeImpl(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webPaymentRetryResponse))
            {
                webPaymentRetryResponse = (WebPaymentRetryResponse) session.get(WebPaymentRetryResponseImpl.class,
                        webPaymentRetryResponse.getPrimaryKeyObj());
            }
            if (webPaymentRetryResponse != null)
            {
                session.delete(webPaymentRetryResponse);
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
        if (webPaymentRetryResponse != null)
        {
            clearCache(webPaymentRetryResponse);
        }
        return webPaymentRetryResponse;
    }


    @Override
    public WebPaymentRetryResponse updateImpl(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        boolean isNew = webPaymentRetryResponse.isNew();
        if (!(webPaymentRetryResponse instanceof WebPaymentRetryResponseModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webPaymentRetryResponse.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webPaymentRetryResponse);
                throw new IllegalArgumentException("Implement ModelWrapper in webPaymentRetryResponse proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom WebPaymentRetryResponse implementation " + webPaymentRetryResponse.getClass());
        }
        WebPaymentRetryResponseModelImpl webPaymentRetryResponseModelImpl = (WebPaymentRetryResponseModelImpl) webPaymentRetryResponse;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webPaymentRetryResponse);
            }
            else
            {
                webPaymentRetryResponse = (WebPaymentRetryResponse) session.merge(webPaymentRetryResponse);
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
        dummyEntityCache.putResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponseModelImpl, false, true);
        if (isNew)
        {
            webPaymentRetryResponse.setNew(false);
        }
        webPaymentRetryResponse.resetOriginalValues();
        return webPaymentRetryResponse;
    }


    /**
     * Returns the web payment retry response with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse findByPrimaryKey(Serializable primaryKey) throws NoSuchWebPaymentRetryResponseException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = fetchByPrimaryKey(primaryKey);
        if (webPaymentRetryResponse == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebPaymentRetryResponseException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webPaymentRetryResponse;
    }


    /**
     * Returns the web payment retry response with the primary key or throws a
     * <code>NoSuchWebPaymentRetryResponseException</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse findByPrimaryKey(long responseLogIndex) throws NoSuchWebPaymentRetryResponseException
    {
        return findByPrimaryKey((Serializable) responseLogIndex);
    }


    /**
     * Returns the web payment retry response with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response, or <code>null</code> if a web payment retry
     *         response with the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse fetchByPrimaryKey(long responseLogIndex)
    {
        return fetchByPrimaryKey((Serializable) responseLogIndex);
    }


    /**
     * Returns all the web payment retry responses.
     *
     * @return the web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @return the range of web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll(int start, int end, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll(int start, int end, OrderByComparator<WebPaymentRetryResponse> orderByComparator,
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
        List<WebPaymentRetryResponse> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentRetryResponse>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBPAYMENTRETRYRESPONSE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBPAYMENTRETRYRESPONSE;
                sql = sql.concat(WebPaymentRetryResponseModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebPaymentRetryResponse>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the web payment retry responses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : findAll())
        {
            remove(webPaymentRetryResponse);
        }
    }


    /**
     * Returns the number of web payment retry responses.
     *
     * @return the number of web payment retry responses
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
                Query query = session.createQuery(_SQL_COUNT_WEBPAYMENTRETRYRESPONSE);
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
        return "responseLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBPAYMENTRETRYRESPONSE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebPaymentRetryResponseModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the web payment retry response persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new WebPaymentRetryResponseModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(WebPaymentRetryResponseImpl.class.getName());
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
    private static final String _SQL_SELECT_WEBPAYMENTRETRYRESPONSE = "SELECT webPaymentRetryResponse FROM WebPaymentRetryResponse webPaymentRetryResponse";
    private static final String _SQL_SELECT_WEBPAYMENTRETRYRESPONSE_WHERE = "SELECT webPaymentRetryResponse FROM WebPaymentRetryResponse webPaymentRetryResponse WHERE ";
    private static final String _SQL_COUNT_WEBPAYMENTRETRYRESPONSE = "SELECT COUNT(webPaymentRetryResponse) FROM WebPaymentRetryResponse webPaymentRetryResponse";
    private static final String _SQL_COUNT_WEBPAYMENTRETRYRESPONSE_WHERE = "SELECT COUNT(webPaymentRetryResponse) FROM WebPaymentRetryResponse webPaymentRetryResponse WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webPaymentRetryResponse.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebPaymentRetryResponse exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebPaymentRetryResponse exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebPaymentRetryResponsePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebPaymentRetryResponseModelArgumentsResolver implements ArgumentsResolver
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
            WebPaymentRetryResponseModelImpl webPaymentRetryResponseModelImpl = (WebPaymentRetryResponseModelImpl) baseModel;
            long columnBitmask = webPaymentRetryResponseModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webPaymentRetryResponseModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webPaymentRetryResponseModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webPaymentRetryResponseModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebPaymentRetryResponseImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebPaymentRetryResponseTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebPaymentRetryResponseModelImpl webPaymentRetryResponseModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webPaymentRetryResponseModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webPaymentRetryResponseModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}