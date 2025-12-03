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

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentResponseParamsException;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.model.WebPaymentResponseParamsTable;
import com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsImpl;
import com.alepo.se.crm.pg.model.impl.WebPaymentResponseParamsModelImpl;
import com.alepo.se.crm.pg.service.persistence.WebPaymentResponseParamsPersistence;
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
 * The persistence implementation for the web payment response params service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebPaymentResponseParamsPersistence.class, BasePersistence.class})
public class WebPaymentResponseParamsPersistenceImpl extends BasePersistenceImpl<WebPaymentResponseParams>
        implements
            WebPaymentResponseParamsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebPaymentResponseParamsUtil</code> to access the web payment response params
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebPaymentResponseParamsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByfetchByPaymentLogIndex;
    private FinderPath _finderPathWithoutPaginationFindByfetchByPaymentLogIndex;
    private FinderPath _finderPathCountByfetchByPaymentLogIndex;


    /**
     * Returns all the web payment response paramses where paymentLogIndex = &#63; and
     * companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        return findByfetchByPaymentLogIndex(paymentLogIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment response paramses where paymentLogIndex =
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end)
    {
        return findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment response paramses where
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return findByfetchByPaymentLogIndex(paymentLogIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment response paramses where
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByfetchByPaymentLogIndex(long paymentLogIndex, long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache)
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
        List<WebPaymentResponseParams> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentResponseParams>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebPaymentResponseParams webPaymentResponseParams : list)
                {
                    if ((paymentLogIndex != webPaymentResponseParams.getPaymentLogIndex()) || (companyId != webPaymentResponseParams.getCompanyId()))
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
            sb.append(_SQL_SELECT_WEBPAYMENTRESPONSEPARAMS_WHERE);
            sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_PAYMENTLOGINDEX_2);
            sb.append(_FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebPaymentResponseParamsModelImpl.ORDER_BY_JPQL);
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
                list = (List<WebPaymentResponseParams>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    @Override
    public WebPaymentResponseParams findByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator) throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = fetchByfetchByPaymentLogIndex_First(paymentLogIndex, companyId, orderByComparator);
        if (webPaymentResponseParams != null)
        {
            return webPaymentResponseParams;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("paymentLogIndex=");
        sb.append(paymentLogIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentResponseParamsException(sb.toString());
    }


    /**
     * Returns the first web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    @Override
    public WebPaymentResponseParams fetchByfetchByPaymentLogIndex_First(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        List<WebPaymentResponseParams> list = findByfetchByPaymentLogIndex(paymentLogIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    @Override
    public WebPaymentResponseParams findByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator) throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = fetchByfetchByPaymentLogIndex_Last(paymentLogIndex, companyId, orderByComparator);
        if (webPaymentResponseParams != null)
        {
            return webPaymentResponseParams;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("paymentLogIndex=");
        sb.append(paymentLogIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentResponseParamsException(sb.toString());
    }


    /**
     * Returns the last web payment response params in the ordered set where
     * paymentLogIndex = &#63; and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    @Override
    public WebPaymentResponseParams fetchByfetchByPaymentLogIndex_Last(long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        int count = countByfetchByPaymentLogIndex(paymentLogIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebPaymentResponseParams> list = findByfetchByPaymentLogIndex(paymentLogIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the web payment response paramses before and after the current web payment
     * response params in the ordered set where paymentLogIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current web payment response params
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams[] findByfetchByPaymentLogIndex_PrevAndNext(long parameterIndex, long paymentLogIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator) throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = findByPrimaryKey(parameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentResponseParams[] array = new WebPaymentResponseParamsImpl[3];
            array[0] = getByfetchByPaymentLogIndex_PrevAndNext(session, webPaymentResponseParams, paymentLogIndex, companyId, orderByComparator,
                    true);
            array[1] = webPaymentResponseParams;
            array[2] = getByfetchByPaymentLogIndex_PrevAndNext(session, webPaymentResponseParams, paymentLogIndex, companyId, orderByComparator,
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


    protected WebPaymentResponseParams getByfetchByPaymentLogIndex_PrevAndNext(Session session, WebPaymentResponseParams webPaymentResponseParams,
            long paymentLogIndex, long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBPAYMENTRESPONSEPARAMS_WHERE);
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
            sb.append(WebPaymentResponseParamsModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webPaymentResponseParams))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebPaymentResponseParams> list = query.list();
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
     * Removes all the web payment response paramses where paymentLogIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     */
    @Override
    public void removeByfetchByPaymentLogIndex(long paymentLogIndex, long companyId)
    {
        for (WebPaymentResponseParams webPaymentResponseParams : findByfetchByPaymentLogIndex(paymentLogIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(webPaymentResponseParams);
        }
    }


    /**
     * Returns the number of web payment response paramses where paymentLogIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentLogIndex the payment log index
     * @param companyId the company ID
     * @return the number of matching web payment response paramses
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
            sb.append(_SQL_COUNT_WEBPAYMENTRESPONSEPARAMS_WHERE);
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

    private static final String _FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_PAYMENTLOGINDEX_2 = "webPaymentResponseParams.paymentLogIndex = ? AND ";
    private static final String _FINDER_COLUMN_FETCHBYPAYMENTLOGINDEX_COMPANYID_2 = "webPaymentResponseParams.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the web payment response paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment response paramses where companyId = &#63;.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment response paramses where companyId =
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment response paramses where companyId =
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean useFinderCache)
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
        List<WebPaymentResponseParams> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentResponseParams>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (WebPaymentResponseParams webPaymentResponseParams : list)
                {
                    if (companyId != webPaymentResponseParams.getCompanyId())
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
            sb.append(_SQL_SELECT_WEBPAYMENTRESPONSEPARAMS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(WebPaymentResponseParamsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<WebPaymentResponseParams>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    @Override
    public WebPaymentResponseParams findByCompanyId_First(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = fetchByCompanyId_First(companyId, orderByComparator);
        if (webPaymentResponseParams != null)
        {
            return webPaymentResponseParams;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentResponseParamsException(sb.toString());
    }


    /**
     * Returns the first web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    @Override
    public WebPaymentResponseParams fetchByCompanyId_First(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        List<WebPaymentResponseParams> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a matching web payment response
     *             params could not be found
     */
    @Override
    public WebPaymentResponseParams findByCompanyId_Last(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
            throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = fetchByCompanyId_Last(companyId, orderByComparator);
        if (webPaymentResponseParams != null)
        {
            return webPaymentResponseParams;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchWebPaymentResponseParamsException(sb.toString());
    }


    /**
     * Returns the last web payment response params in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching web payment response params, or <code>null</code> if a
     *         matching web payment response params could not be found
     */
    @Override
    public WebPaymentResponseParams fetchByCompanyId_Last(long companyId, OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<WebPaymentResponseParams> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the web payment response paramses before and after the current web payment
     * response params in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current web payment response params
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator) throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = findByPrimaryKey(parameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentResponseParams[] array = new WebPaymentResponseParamsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, webPaymentResponseParams, companyId, orderByComparator, true);
            array[1] = webPaymentResponseParams;
            array[2] = getByCompanyId_PrevAndNext(session, webPaymentResponseParams, companyId, orderByComparator, false);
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


    protected WebPaymentResponseParams getByCompanyId_PrevAndNext(Session session, WebPaymentResponseParams webPaymentResponseParams, long companyId,
            OrderByComparator<WebPaymentResponseParams> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_WEBPAYMENTRESPONSEPARAMS_WHERE);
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
            sb.append(WebPaymentResponseParamsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(webPaymentResponseParams))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<WebPaymentResponseParams> list = query.list();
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
     * Removes all the web payment response paramses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (WebPaymentResponseParams webPaymentResponseParams : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(webPaymentResponseParams);
        }
    }


    /**
     * Returns the number of web payment response paramses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching web payment response paramses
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
            sb.append(_SQL_COUNT_WEBPAYMENTRESPONSEPARAMS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "webPaymentResponseParams.companyId = ?";


    public WebPaymentResponseParamsPersistenceImpl()
    {
        setModelClass(WebPaymentResponseParams.class);
        setModelImplClass(WebPaymentResponseParamsImpl.class);
        setModelPKClass(long.class);
        setTable(WebPaymentResponseParamsTable.INSTANCE);
    }


    /**
     * Caches the web payment response params in the entity cache if it is enabled.
     *
     * @param webPaymentResponseParams the web payment response params
     */
    @Override
    public void cacheResult(WebPaymentResponseParams webPaymentResponseParams)
    {
        dummyEntityCache.putResult(WebPaymentResponseParamsImpl.class, webPaymentResponseParams.getPrimaryKey(), webPaymentResponseParams);
    }


    /**
     * Caches the web payment response paramses in the entity cache if it is enabled.
     *
     * @param webPaymentResponseParamses the web payment response paramses
     */
    @Override
    public void cacheResult(List<WebPaymentResponseParams> webPaymentResponseParamses)
    {
        for (WebPaymentResponseParams webPaymentResponseParams : webPaymentResponseParamses)
        {
            if (dummyEntityCache.getResult(WebPaymentResponseParamsImpl.class, webPaymentResponseParams.getPrimaryKey()) == null)
            {
                cacheResult(webPaymentResponseParams);
            }
        }
    }


    /**
     * Clears the cache for all web payment response paramses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(WebPaymentResponseParamsImpl.class);
        dummyFinderCache.clearCache(WebPaymentResponseParamsImpl.class);
    }


    /**
     * Clears the cache for the web payment response params.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebPaymentResponseParams webPaymentResponseParams)
    {
        dummyEntityCache.removeResult(WebPaymentResponseParamsImpl.class, webPaymentResponseParams);
    }


    @Override
    public void clearCache(List<WebPaymentResponseParams> webPaymentResponseParamses)
    {
        for (WebPaymentResponseParams webPaymentResponseParams : webPaymentResponseParamses)
        {
            dummyEntityCache.removeResult(WebPaymentResponseParamsImpl.class, webPaymentResponseParams);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(WebPaymentResponseParamsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(WebPaymentResponseParamsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new web payment response params with the primary key. Does not add the
     * web payment response params to the database.
     *
     * @param parameterIndex the primary key for the new web payment response params
     * @return the new web payment response params
     */
    @Override
    public WebPaymentResponseParams create(long parameterIndex)
    {
        WebPaymentResponseParams webPaymentResponseParams = new WebPaymentResponseParamsImpl();
        webPaymentResponseParams.setNew(true);
        webPaymentResponseParams.setPrimaryKey(parameterIndex);
        webPaymentResponseParams.setCompanyId(CompanyThreadLocal.getCompanyId());
        return webPaymentResponseParams;
    }


    /**
     * Removes the web payment response params with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params that was removed
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams remove(long parameterIndex) throws NoSuchWebPaymentResponseParamsException
    {
        return remove((Serializable) parameterIndex);
    }


    /**
     * Removes the web payment response params with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the web payment response params
     * @return the web payment response params that was removed
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams remove(Serializable primaryKey) throws NoSuchWebPaymentResponseParamsException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentResponseParams webPaymentResponseParams = (WebPaymentResponseParams) session.get(WebPaymentResponseParamsImpl.class,
                    primaryKey);
            if (webPaymentResponseParams == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebPaymentResponseParamsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webPaymentResponseParams);
        }
        catch (NoSuchWebPaymentResponseParamsException noSuchEntityException)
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
    protected WebPaymentResponseParams removeImpl(WebPaymentResponseParams webPaymentResponseParams)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webPaymentResponseParams))
            {
                webPaymentResponseParams = (WebPaymentResponseParams) session.get(WebPaymentResponseParamsImpl.class,
                        webPaymentResponseParams.getPrimaryKeyObj());
            }
            if (webPaymentResponseParams != null)
            {
                session.delete(webPaymentResponseParams);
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
        if (webPaymentResponseParams != null)
        {
            clearCache(webPaymentResponseParams);
        }
        return webPaymentResponseParams;
    }


    @Override
    public WebPaymentResponseParams updateImpl(WebPaymentResponseParams webPaymentResponseParams)
    {
        boolean isNew = webPaymentResponseParams.isNew();
        if (!(webPaymentResponseParams instanceof WebPaymentResponseParamsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(webPaymentResponseParams.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(webPaymentResponseParams);
                throw new IllegalArgumentException("Implement ModelWrapper in webPaymentResponseParams proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom WebPaymentResponseParams implementation " + webPaymentResponseParams.getClass());
        }
        WebPaymentResponseParamsModelImpl webPaymentResponseParamsModelImpl = (WebPaymentResponseParamsModelImpl) webPaymentResponseParams;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webPaymentResponseParams);
            }
            else
            {
                webPaymentResponseParams = (WebPaymentResponseParams) session.merge(webPaymentResponseParams);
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
        dummyEntityCache.putResult(WebPaymentResponseParamsImpl.class, webPaymentResponseParamsModelImpl, false, true);
        if (isNew)
        {
            webPaymentResponseParams.setNew(false);
        }
        webPaymentResponseParams.resetOriginalValues();
        return webPaymentResponseParams;
    }


    /**
     * Returns the web payment response params with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the web payment response params
     * @return the web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams findByPrimaryKey(Serializable primaryKey) throws NoSuchWebPaymentResponseParamsException
    {
        WebPaymentResponseParams webPaymentResponseParams = fetchByPrimaryKey(primaryKey);
        if (webPaymentResponseParams == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebPaymentResponseParamsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webPaymentResponseParams;
    }


    /**
     * Returns the web payment response params with the primary key or throws a
     * <code>NoSuchWebPaymentResponseParamsException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params
     * @throws NoSuchWebPaymentResponseParamsException if a web payment response params
     *             with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams findByPrimaryKey(long parameterIndex) throws NoSuchWebPaymentResponseParamsException
    {
        return findByPrimaryKey((Serializable) parameterIndex);
    }


    /**
     * Returns the web payment response params with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the web payment response params
     * @return the web payment response params, or <code>null</code> if a web payment
     *         response params with the primary key could not be found
     */
    @Override
    public WebPaymentResponseParams fetchByPrimaryKey(long parameterIndex)
    {
        return fetchByPrimaryKey((Serializable) parameterIndex);
    }


    /**
     * Returns all the web payment response paramses.
     *
     * @return the web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment response paramses.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @return the range of web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment response paramses.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findAll(int start, int end, OrderByComparator<WebPaymentResponseParams> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment response paramses.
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
     * <code>WebPaymentResponseParamsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment response paramses
     * @param end the upper bound of the range of web payment response paramses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment response paramses
     */
    @Override
    public List<WebPaymentResponseParams> findAll(int start, int end, OrderByComparator<WebPaymentResponseParams> orderByComparator,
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
        List<WebPaymentResponseParams> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentResponseParams>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBPAYMENTRESPONSEPARAMS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBPAYMENTRESPONSEPARAMS;
                sql = sql.concat(WebPaymentResponseParamsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebPaymentResponseParams>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the web payment response paramses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebPaymentResponseParams webPaymentResponseParams : findAll())
        {
            remove(webPaymentResponseParams);
        }
    }


    /**
     * Returns the number of web payment response paramses.
     *
     * @return the number of web payment response paramses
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
                Query query = session.createQuery(_SQL_COUNT_WEBPAYMENTRESPONSEPARAMS);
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
        return _SQL_SELECT_WEBPAYMENTRESPONSEPARAMS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebPaymentResponseParamsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the web payment response params persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new WebPaymentResponseParamsModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(WebPaymentResponseParamsImpl.class.getName());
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
    private static final String _SQL_SELECT_WEBPAYMENTRESPONSEPARAMS = "SELECT webPaymentResponseParams FROM WebPaymentResponseParams webPaymentResponseParams";
    private static final String _SQL_SELECT_WEBPAYMENTRESPONSEPARAMS_WHERE = "SELECT webPaymentResponseParams FROM WebPaymentResponseParams webPaymentResponseParams WHERE ";
    private static final String _SQL_COUNT_WEBPAYMENTRESPONSEPARAMS = "SELECT COUNT(webPaymentResponseParams) FROM WebPaymentResponseParams webPaymentResponseParams";
    private static final String _SQL_COUNT_WEBPAYMENTRESPONSEPARAMS_WHERE = "SELECT COUNT(webPaymentResponseParams) FROM WebPaymentResponseParams webPaymentResponseParams WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webPaymentResponseParams.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebPaymentResponseParams exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No WebPaymentResponseParams exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(WebPaymentResponseParamsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebPaymentResponseParamsModelArgumentsResolver implements ArgumentsResolver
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
            WebPaymentResponseParamsModelImpl webPaymentResponseParamsModelImpl = (WebPaymentResponseParamsModelImpl) baseModel;
            long columnBitmask = webPaymentResponseParamsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webPaymentResponseParamsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webPaymentResponseParamsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webPaymentResponseParamsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebPaymentResponseParamsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebPaymentResponseParamsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebPaymentResponseParamsModelImpl webPaymentResponseParamsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webPaymentResponseParamsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webPaymentResponseParamsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}