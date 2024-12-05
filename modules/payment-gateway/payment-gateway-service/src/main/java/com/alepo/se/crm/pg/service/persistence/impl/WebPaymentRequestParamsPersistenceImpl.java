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

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentRequestParamsException;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.model.WebPaymentRequestParamsTable;
import com.alepo.se.crm.pg.model.impl.WebPaymentRequestParamsImpl;
import com.alepo.se.crm.pg.model.impl.WebPaymentRequestParamsModelImpl;
import com.alepo.se.crm.pg.service.persistence.WebPaymentRequestParamsPersistence;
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
 * The persistence implementation for the web payment request params service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebPaymentRequestParamsPersistence.class, BasePersistence.class})
public class WebPaymentRequestParamsPersistenceImpl extends BasePersistenceImpl<WebPaymentRequestParams> implements WebPaymentRequestParamsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebPaymentRequestParamsUtil</code> to access the web payment request params
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebPaymentRequestParamsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByfetchByPaymentLogIndex;
    private FinderPath _finderPathWithoutPaginationFindByfetchByPaymentLogIndex;
    private FinderPath _finderPathCountByfetchByPaymentLogIndex;


    /**
     * Returns all the web payment request paramses where paymentLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        return findByfetchByPaymentLogIndex(paymentLogIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment request paramses where paymentLogIndex =
     * &#63; and companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end)
    {
        return findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment request paramses where
     * paymentLogIndex = &#63; and companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment request paramses where
     * paymentLogIndex = &#63; and companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByfetchByPaymentLogIndex;
                finderArgs = new Object[]{paymentLogIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByfetchByPaymentLogIndex;
            finderArgs = new Object[]{paymentLogIndex, companyId, start, end, orderByComparator};
        }
        List<WebPaymentRequestParams> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentRequestParams>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebPaymentRequestParams webPaymentRequestParams : list)
                {
                    if ((paymentLogIndex != webPaymentRequestParams.getPaymentLogIndex()) || (companyId != webPaymentRequestParams.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBPAYMENTREQUESTPARAMS_WHERE);
            sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_PAYMENTLOGINDEX_2);
            sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebPaymentRequestParamsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(paymentLogIndex);
                queryPos.add(companyId);
                list = (List<WebPaymentRequestParams>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    @Override
    public WebPaymentRequestParams findByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = fetchByfetchByPaymentLogIndex_First(paymentLogIndex, companyId, orderByComparator);
        if (webPaymentRequestParams != null)
        {
            return webPaymentRequestParams;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("paymentLogIndex=");
        sb.append(paymentLogIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentRequestParamsException(sb.toString());
    }


    /**
     * Returns the first web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    @Override
    public WebPaymentRequestParams fetchByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        List<WebPaymentRequestParams> list = findByfetchByPaymentLogIndex(paymentLogIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    @Override
    public WebPaymentRequestParams findByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = fetchByfetchByPaymentLogIndex_Last(paymentLogIndex, companyId, orderByComparator);
        if (webPaymentRequestParams != null)
        {
            return webPaymentRequestParams;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("paymentLogIndex=");
        sb.append(paymentLogIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentRequestParamsException(sb.toString());
    }


    /**
     * Returns the last web payment request params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    @Override
    public WebPaymentRequestParams fetchByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        int count = countByfetchByPaymentLogIndex(paymentLogIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebPaymentRequestParams> list = findByfetchByPaymentLogIndex(paymentLogIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the web payment request paramses before and after the current web payment
     * request params in the ordered set where paymentLogIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current web payment request params
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams[] findByfetchByPaymentLogIndex_PrevAndNext(long parameterIndex, long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = findByPrimaryKey(parameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentRequestParams[] array = new WebPaymentRequestParamsImpl[3];
            array[0] = getByfetchByPaymentLogIndex_PrevAndNext(session, webPaymentRequestParams, paymentLogIndex, companyId, orderByComparator, true);
            array[1] = webPaymentRequestParams;
            array[2] = getByfetchByPaymentLogIndex_PrevAndNext(session, webPaymentRequestParams, paymentLogIndex, companyId, orderByComparator,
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


    protected WebPaymentRequestParams getByfetchByPaymentLogIndex_PrevAndNext(Session session, WebPaymentRequestParams webPaymentRequestParams,
            long paymentLogIndex, long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBPAYMENTREQUESTPARAMS_WHERE);
        sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_PAYMENTLOGINDEX_2);
        sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_COMPANYID_2);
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
            sb.append(WebPaymentRequestParamsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(paymentLogIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webPaymentRequestParams))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebPaymentRequestParams> list = query.list();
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
     * Removes all the web payment request paramses where paymentLogIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     */
    @Override
    public void removeByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        for (WebPaymentRequestParams webPaymentRequestParams : findByfetchByPaymentLogIndex(paymentLogIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(webPaymentRequestParams);
        }
    }


    /**
     * Returns the number of web payment request paramses where paymentLogIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the number of matching web payment request paramses
     */
    @Override
    public int countByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByfetchByPaymentLogIndex;
        Object[] finderArgs = new Object[]{paymentLogIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_WEBPAYMENTREQUESTPARAMS_WHERE);
            sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_PAYMENTLOGINDEX_2);
            sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(paymentLogIndex);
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

    private static final String _FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_PAYMENTLOGINDEX_2 = "webPaymentRequestParams.paymentLogIndex = ? AND ";
    private static final String _FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_COMPANYID_2 = "webPaymentRequestParams.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the web payment request paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment request paramses where companyId = &#63;.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment request paramses where companyId =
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment request paramses where companyId =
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean useFinderCache)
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
        List<WebPaymentRequestParams> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentRequestParams>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebPaymentRequestParams webPaymentRequestParams : list)
                {
                    if (companyId != webPaymentRequestParams.getCompanyId())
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
            sb.append(_SQL_SELECT_WEBPAYMENTREQUESTPARAMS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebPaymentRequestParamsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebPaymentRequestParams>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    @Override
    public WebPaymentRequestParams findByCompanyId_First(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = fetchByCompanyId_First(companyId, orderByComparator);
        if (webPaymentRequestParams != null)
        {
            return webPaymentRequestParams;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentRequestParamsException(sb.toString());
    }


    /**
     * Returns the first web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    @Override
    public WebPaymentRequestParams fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        List<WebPaymentRequestParams> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a matching web payment request
     *             params could not be found
     */
    @Override
    public WebPaymentRequestParams findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
            throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webPaymentRequestParams != null)
        {
            return webPaymentRequestParams;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentRequestParamsException(sb.toString());
    }


    /**
     * Returns the last web payment request params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment request params, or <code>null</code> if a
     *         matching web payment request params could not be found
     */
    @Override
    public WebPaymentRequestParams fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebPaymentRequestParams> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the web payment request paramses before and after the current web payment
     * request params in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current web payment request params
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator) throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = findByPrimaryKey(parameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentRequestParams[] array = new WebPaymentRequestParamsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webPaymentRequestParams, companyId, orderByComparator, true);
            array[1] = webPaymentRequestParams;
            array[2] = getByCompanyId_PrevAndNext(session, webPaymentRequestParams, companyId, orderByComparator, false);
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


    protected WebPaymentRequestParams getByCompanyId_PrevAndNext(Session session, WebPaymentRequestParams webPaymentRequestParams, long companyId,
            OrderByComparator<WebPaymentRequestParams> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBPAYMENTREQUESTPARAMS_WHERE);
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
            sb.append(WebPaymentRequestParamsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webPaymentRequestParams))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebPaymentRequestParams> list = query.list();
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
     * Removes all the web payment request paramses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebPaymentRequestParams webPaymentRequestParams : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webPaymentRequestParams);
        }
    }


    /**
     * Returns the number of web payment request paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment request paramses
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
            sb.append(_SQL_COUNT_WEBPAYMENTREQUESTPARAMS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webPaymentRequestParams.companyId = ?";


    public WebPaymentRequestParamsPersistenceImpl()
    {
        setModelClass(WebPaymentRequestParams.class);
        setModelImplClass(WebPaymentRequestParamsImpl.class);
        setModelPKClass(long.class);
        setTable(WebPaymentRequestParamsTable.INSTANCE);
    }


    /**
     * Caches the web payment request params in the entity cache if it is enabled.
     *
     * @param webPaymentRequestParams the web payment request params
     */
    @Override
    public void cacheResult(WebPaymentRequestParams webPaymentRequestParams)
    {
        dummyEntityCache.putResult(WebPaymentRequestParamsImpl.class, webPaymentRequestParams.getPrimaryKey(), webPaymentRequestParams);
    }


    /**
     * Caches the web payment request paramses in the entity cache if it is enabled.
     *
     * @param webPaymentRequestParamses the web payment request paramses
     */
    @Override
    public void cacheResult(List<WebPaymentRequestParams> webPaymentRequestParamses)
    {
        for (WebPaymentRequestParams webPaymentRequestParams : webPaymentRequestParamses)
        {
            if (dummyEntityCache.getResult(WebPaymentRequestParamsImpl.class, webPaymentRequestParams.getPrimaryKey()) == null)
            {
                cacheResult(webPaymentRequestParams);
            }
        }
    }


    /**
     * Clears the cache for all web payment request paramses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(WebPaymentRequestParamsImpl.class);
        dummyFinderCache.clearCache(WebPaymentRequestParamsImpl.class);
    }


    /**
     * Clears the cache for the web payment request params.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebPaymentRequestParams webPaymentRequestParams)
    {
        dummyEntityCache.removeResult(WebPaymentRequestParamsImpl.class, webPaymentRequestParams);
    }


    @Override
    public void clearCache(List<WebPaymentRequestParams> webPaymentRequestParamses)
    {
        for (WebPaymentRequestParams webPaymentRequestParams : webPaymentRequestParamses)
        {
            dummyEntityCache.removeResult(WebPaymentRequestParamsImpl.class, webPaymentRequestParams);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(WebPaymentRequestParamsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(WebPaymentRequestParamsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new web payment request params with the primary key. Does not add the web
     * payment request params to the database.
     *
     * @param parameterIndex the primary key for the new web payment request params
     * @return the new web payment request params
     */
    @Override
    public WebPaymentRequestParams create(long parameterIndex)
    {
        WebPaymentRequestParams webPaymentRequestParams = new WebPaymentRequestParamsImpl();
        webPaymentRequestParams.setNew(true);
        webPaymentRequestParams.setPrimaryKey(parameterIndex);
        webPaymentRequestParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentRequestParams;
    }


    /**
     * Removes the web payment request params with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params that was removed
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams remove(long parameterIndex) throws NoSuchWebPaymentRequestParamsException
    {
        return remove((Serializable) parameterIndex);
    }


    /**
     * Removes the web payment request params with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the web payment request params
     * @return the web payment request params that was removed
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams remove(Serializable primaryKey) throws NoSuchWebPaymentRequestParamsException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentRequestParams webPaymentRequestParams = (WebPaymentRequestParams) session.get(WebPaymentRequestParamsImpl.class, primaryKey);
            if (webPaymentRequestParams == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebPaymentRequestParamsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webPaymentRequestParams);
        }
        catch (NoSuchWebPaymentRequestParamsException noSuchEntityException)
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
    protected WebPaymentRequestParams removeImpl(WebPaymentRequestParams webPaymentRequestParams)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webPaymentRequestParams))
            {
                webPaymentRequestParams = (WebPaymentRequestParams) session.get(WebPaymentRequestParamsImpl.class,
                        webPaymentRequestParams.getPrimaryKeyObj());
            }
            if (webPaymentRequestParams != null)
            {
                session.delete(webPaymentRequestParams);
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
        if (webPaymentRequestParams != null)
        {
            clearCache(webPaymentRequestParams);
        }
        return webPaymentRequestParams;
    }


    @Override
    public WebPaymentRequestParams updateImpl(WebPaymentRequestParams webPaymentRequestParams)
    {
        boolean isNew = webPaymentRequestParams.isNew();
        if (!(webPaymentRequestParams instanceof WebPaymentRequestParamsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webPaymentRequestParams.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webPaymentRequestParams);
                throw new IllegalArgumentException("Implement ModelWrapper in webPaymentRequestParams proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom WebPaymentRequestParams implementation " + webPaymentRequestParams.getClass());
        }
        WebPaymentRequestParamsModelImpl webPaymentRequestParamsModelImpl = (WebPaymentRequestParamsModelImpl) webPaymentRequestParams;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webPaymentRequestParams);
            }
            else
            {
                webPaymentRequestParams = (WebPaymentRequestParams) session.merge(webPaymentRequestParams);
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
        dummyEntityCache.putResult(WebPaymentRequestParamsImpl.class, webPaymentRequestParamsModelImpl, false, true);
        if (isNew)
        {
            webPaymentRequestParams.setNew(false);
        }
        webPaymentRequestParams.resetOriginalValues();
        return webPaymentRequestParams;
    }


    /**
     * Returns the web payment request params with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the web payment request params
     * @return the web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams findByPrimaryKey(Serializable primaryKey) throws NoSuchWebPaymentRequestParamsException
    {
        WebPaymentRequestParams webPaymentRequestParams = fetchByPrimaryKey(primaryKey);
        if (webPaymentRequestParams == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebPaymentRequestParamsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webPaymentRequestParams;
    }


    /**
     * Returns the web payment request params with the primary key or throws a
     * <code>NoSuchWebPaymentRequestParamsException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params
     * @throws NoSuchWebPaymentRequestParamsException if a web payment request params with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams findByPrimaryKey(long parameterIndex) throws NoSuchWebPaymentRequestParamsException
    {
        return findByPrimaryKey((Serializable) parameterIndex);
    }


    /**
     * Returns the web payment request params with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment request params
     * @return the web payment request params, or <code>null</code> if a web payment
     *         request params with the primary key could not be found
     */
    @Override
    public WebPaymentRequestParams fetchByPrimaryKey(long parameterIndex)
    {
        return fetchByPrimaryKey((Serializable) parameterIndex);
    }


    /**
     * Returns all the web payment request paramses.
     *
     * @return the web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment request paramses.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @return the range of web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment request paramses.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findAll(int start, int end, OrderByComparator<WebPaymentRequestParams> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment request paramses.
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
     * <code>WebPaymentRequestParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment request paramses
     * @param end the upper bound of the range of web payment request paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment request paramses
     */
    @Override
    public List<WebPaymentRequestParams> findAll(int start, int end, OrderByComparator<WebPaymentRequestParams> orderByComparator,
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
        List<WebPaymentRequestParams> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentRequestParams>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBPAYMENTREQUESTPARAMS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBPAYMENTREQUESTPARAMS;
                sql = sql.concat(WebPaymentRequestParamsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebPaymentRequestParams>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the web payment request paramses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebPaymentRequestParams webPaymentRequestParams : findAll())
        {
            remove(webPaymentRequestParams);
        }
    }


    /**
     * Returns the number of web payment request paramses.
     *
     * @return the number of web payment request paramses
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
                Query query = session.createQuery(_SQL_COUNT_WEBPAYMENTREQUESTPARAMS);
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
        return "parameterIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBPAYMENTREQUESTPARAMS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebPaymentRequestParamsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the web payment request params persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new WebPaymentRequestParamsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByfetchByPaymentLogIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByfetchByPaymentLogIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"paymentLogIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByfetchByPaymentLogIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByfetchByPaymentLogIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"paymentLogIndex", "companyId"}, true);
        _finderPathCountByfetchByPaymentLogIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByfetchByPaymentLogIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"paymentLogIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(WebPaymentRequestParamsImpl.class.getName());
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
    private static final String _SQL_SELECT_WEBPAYMENTREQUESTPARAMS = "SELECT webPaymentRequestParams FROM WebPaymentRequestParams webPaymentRequestParams";
    private static final String _SQL_SELECT_WEBPAYMENTREQUESTPARAMS_WHERE = "SELECT webPaymentRequestParams FROM WebPaymentRequestParams webPaymentRequestParams WHERE ";
    private static final String _SQL_COUNT_WEBPAYMENTREQUESTPARAMS = "SELECT COUNT(webPaymentRequestParams) FROM WebPaymentRequestParams webPaymentRequestParams";
    private static final String _SQL_COUNT_WEBPAYMENTREQUESTPARAMS_WHERE = "SELECT COUNT(webPaymentRequestParams) FROM WebPaymentRequestParams webPaymentRequestParams WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webPaymentRequestParams.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebPaymentRequestParams exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebPaymentRequestParams exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebPaymentRequestParamsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebPaymentRequestParamsModelArgumentsResolver implements ArgumentsResolver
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
            WebPaymentRequestParamsModelImpl webPaymentRequestParamsModelImpl = (WebPaymentRequestParamsModelImpl) baseModel;
            long columnBitmask = webPaymentRequestParamsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webPaymentRequestParamsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webPaymentRequestParamsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webPaymentRequestParamsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebPaymentRequestParamsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebPaymentRequestParamsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebPaymentRequestParamsModelImpl webPaymentRequestParamsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webPaymentRequestParamsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webPaymentRequestParamsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}