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

import com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayParametersException;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.PaymentGatewayParametersTable;
import com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersImpl;
import com.alepo.se.crm.pg.model.impl.PaymentGatewayParametersModelImpl;
import com.alepo.se.crm.pg.service.persistence.PaymentGatewayParametersPersistence;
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
 * The persistence implementation for the payment gateway parameters service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PaymentGatewayParametersPersistence.class, BasePersistence.class})
public class PaymentGatewayParametersPersistenceImpl extends BasePersistenceImpl<PaymentGatewayParameters>
        implements
            PaymentGatewayParametersPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PaymentGatewayParametersUtil</code> to access the payment gateway parameters
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PaymentGatewayParametersImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByfetchByGatewayIndex;
    private FinderPath _finderPathWithoutPaginationFindByfetchByGatewayIndex;
    private FinderPath _finderPathCountByfetchByGatewayIndex;


    /**
     * Returns all the payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @return the matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId)
    {
        return findByfetchByGatewayIndex(gatewayIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment gateway parameterses where gatewayIndex = &#63;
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
     * include the default ORDER BY logic from
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end)
    {
        return findByfetchByGatewayIndex(gatewayIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where gatewayIndex
     * = &#63; and companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return findByfetchByGatewayIndex(gatewayIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where gatewayIndex
     * = &#63; and companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByfetchByGatewayIndex(long gatewayIndex, long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByfetchByGatewayIndex;
                finderArgs = new Object[]{gatewayIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByfetchByGatewayIndex;
            finderArgs = new Object[]{gatewayIndex, companyId, start, end, orderByComparator};
        }
        List<PaymentGatewayParameters> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentGatewayParameters>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentGatewayParameters paymentGatewayParameters : list)
                {
                    if ((gatewayIndex != paymentGatewayParameters.getGatewayIndex()) || (companyId != paymentGatewayParameters.getCompanyId()))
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
            sb.append(_SQL_SELECT_PAYMENTGATEWAYPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_FETCHBYGATEWAYINDEX_GATEWAYINDEX_2);
            sb.append(_FINDER_COLUMN_FETCHBYGATEWAYINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentGatewayParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(gatewayIndex);
                queryPos.add(companyId);
                list = (List<PaymentGatewayParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment gateway parameters in the ordered set where gatewayIndex
     * = &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    @Override
    public PaymentGatewayParameters findByfetchByGatewayIndex_First(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator) throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = fetchByfetchByGatewayIndex_First(gatewayIndex, companyId, orderByComparator);
        if (paymentGatewayParameters != null)
        {
            return paymentGatewayParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gatewayIndex=");
        sb.append(gatewayIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentGatewayParametersException(sb.toString());
    }


    /**
     * Returns the first payment gateway parameters in the ordered set where gatewayIndex
     * = &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    @Override
    public PaymentGatewayParameters fetchByfetchByGatewayIndex_First(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        List<PaymentGatewayParameters> list = findByfetchByGatewayIndex(gatewayIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where gatewayIndex =
     * &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    @Override
    public PaymentGatewayParameters findByfetchByGatewayIndex_Last(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator) throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = fetchByfetchByGatewayIndex_Last(gatewayIndex, companyId, orderByComparator);
        if (paymentGatewayParameters != null)
        {
            return paymentGatewayParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gatewayIndex=");
        sb.append(gatewayIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentGatewayParametersException(sb.toString());
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where gatewayIndex =
     * &#63; and companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    @Override
    public PaymentGatewayParameters fetchByfetchByGatewayIndex_Last(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        int count = countByfetchByGatewayIndex(gatewayIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentGatewayParameters> list = findByfetchByGatewayIndex(gatewayIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment gateway parameterses before and after the current payment
     * gateway parameters in the ordered set where gatewayIndex = &#63; and companyId =
     * &#63;.
     *
     * @param parameterIndex the primary key of the current payment gateway parameters
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters[] findByfetchByGatewayIndex_PrevAndNext(long parameterIndex, long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator) throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = findByPrimaryKey(parameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentGatewayParameters[] array = new PaymentGatewayParametersImpl[3];
            array[0] = getByfetchByGatewayIndex_PrevAndNext(session, paymentGatewayParameters, gatewayIndex, companyId, orderByComparator, true);
            array[1] = paymentGatewayParameters;
            array[2] = getByfetchByGatewayIndex_PrevAndNext(session, paymentGatewayParameters, gatewayIndex, companyId, orderByComparator, false);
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


    protected PaymentGatewayParameters getByfetchByGatewayIndex_PrevAndNext(Session session, PaymentGatewayParameters paymentGatewayParameters,
            long gatewayIndex, long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTGATEWAYPARAMETERS_WHERE);
        sb.append(_FINDER_COLUMN_FETCHBYGATEWAYINDEX_GATEWAYINDEX_2);
        sb.append(_FINDER_COLUMN_FETCHBYGATEWAYINDEX_COMPANYID_2);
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
            sb.append(PaymentGatewayParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(gatewayIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentGatewayParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentGatewayParameters> list = query.list();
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
     * Removes all the payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     */
    @Override
    public void removeByfetchByGatewayIndex(long gatewayIndex, long companyId)
    {
        for (PaymentGatewayParameters paymentGatewayParameters : findByfetchByGatewayIndex(gatewayIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(paymentGatewayParameters);
        }
    }


    /**
     * Returns the number of payment gateway parameterses where gatewayIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayIndex the gateway index
     * @param companyId the company ID
     * @return the number of matching payment gateway parameterses
     */
    @Override
    public int countByfetchByGatewayIndex(long gatewayIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByfetchByGatewayIndex;
        Object[] finderArgs = new Object[]{gatewayIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PAYMENTGATEWAYPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_FETCHBYGATEWAYINDEX_GATEWAYINDEX_2);
            sb.append(_FINDER_COLUMN_FETCHBYGATEWAYINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(gatewayIndex);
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

    private static final String _FINDER_COLUMN_FETCHBYGATEWAYINDEX_GATEWAYINDEX_2 = "paymentGatewayParameters.gatewayIndex = ? AND ";
    private static final String _FINDER_COLUMN_FETCHBYGATEWAYINDEX_COMPANYID_2 = "paymentGatewayParameters.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the payment gateway parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment gateway parameterses where companyId = &#63;.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where companyId =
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses where companyId =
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean useFinderCache)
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
        List<PaymentGatewayParameters> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentGatewayParameters>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentGatewayParameters paymentGatewayParameters : list)
                {
                    if (companyId != paymentGatewayParameters.getCompanyId())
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
            sb.append(_SQL_SELECT_PAYMENTGATEWAYPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentGatewayParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PaymentGatewayParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    @Override
    public PaymentGatewayParameters findByCompanyId_First(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = fetchByCompanyId_First(companyId, orderByComparator);
        if (paymentGatewayParameters != null)
        {
            return paymentGatewayParameters;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentGatewayParametersException(sb.toString());
    }


    /**
     * Returns the first payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    @Override
    public PaymentGatewayParameters fetchByCompanyId_First(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        List<PaymentGatewayParameters> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a matching payment gateway
     *             parameters could not be found
     */
    @Override
    public PaymentGatewayParameters findByCompanyId_Last(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
            throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = fetchByCompanyId_Last(companyId, orderByComparator);
        if (paymentGatewayParameters != null)
        {
            return paymentGatewayParameters;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentGatewayParametersException(sb.toString());
    }


    /**
     * Returns the last payment gateway parameters in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway parameters, or <code>null</code> if a
     *         matching payment gateway parameters could not be found
     */
    @Override
    public PaymentGatewayParameters fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentGatewayParameters> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment gateway parameterses before and after the current payment
     * gateway parameters in the ordered set where companyId = &#63;.
     *
     * @param parameterIndex the primary key of the current payment gateway parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters[] findByCompanyId_PrevAndNext(long parameterIndex, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator) throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = findByPrimaryKey(parameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentGatewayParameters[] array = new PaymentGatewayParametersImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, paymentGatewayParameters, companyId, orderByComparator, true);
            array[1] = paymentGatewayParameters;
            array[2] = getByCompanyId_PrevAndNext(session, paymentGatewayParameters, companyId, orderByComparator, false);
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


    protected PaymentGatewayParameters getByCompanyId_PrevAndNext(Session session, PaymentGatewayParameters paymentGatewayParameters, long companyId,
            OrderByComparator<PaymentGatewayParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTGATEWAYPARAMETERS_WHERE);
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
            sb.append(PaymentGatewayParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentGatewayParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentGatewayParameters> list = query.list();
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
     * Removes all the payment gateway parameterses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PaymentGatewayParameters paymentGatewayParameters : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(paymentGatewayParameters);
        }
    }


    /**
     * Returns the number of payment gateway parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment gateway parameterses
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
            sb.append(_SQL_COUNT_PAYMENTGATEWAYPARAMETERS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "paymentGatewayParameters.companyId = ?";


    public PaymentGatewayParametersPersistenceImpl()
    {
        setModelClass(PaymentGatewayParameters.class);
        setModelImplClass(PaymentGatewayParametersImpl.class);
        setModelPKClass(long.class);
        setTable(PaymentGatewayParametersTable.INSTANCE);
    }


    /**
     * Caches the payment gateway parameters in the entity cache if it is enabled.
     *
     * @param paymentGatewayParameters the payment gateway parameters
     */
    @Override
    public void cacheResult(PaymentGatewayParameters paymentGatewayParameters)
    {
        dummyEntityCache.putResult(PaymentGatewayParametersImpl.class, paymentGatewayParameters.getPrimaryKey(), paymentGatewayParameters);
    }


    /**
     * Caches the payment gateway parameterses in the entity cache if it is enabled.
     *
     * @param paymentGatewayParameterses the payment gateway parameterses
     */
    @Override
    public void cacheResult(List<PaymentGatewayParameters> paymentGatewayParameterses)
    {
        for (PaymentGatewayParameters paymentGatewayParameters : paymentGatewayParameterses)
        {
            if (dummyEntityCache.getResult(PaymentGatewayParametersImpl.class, paymentGatewayParameters.getPrimaryKey()) == null)
            {
                cacheResult(paymentGatewayParameters);
            }
        }
    }


    /**
     * Clears the cache for all payment gateway parameterses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PaymentGatewayParametersImpl.class);
        dummyFinderCache.clearCache(PaymentGatewayParametersImpl.class);
    }


    /**
     * Clears the cache for the payment gateway parameters.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PaymentGatewayParameters paymentGatewayParameters)
    {
        dummyEntityCache.removeResult(PaymentGatewayParametersImpl.class, paymentGatewayParameters);
    }


    @Override
    public void clearCache(List<PaymentGatewayParameters> paymentGatewayParameterses)
    {
        for (PaymentGatewayParameters paymentGatewayParameters : paymentGatewayParameterses)
        {
            dummyEntityCache.removeResult(PaymentGatewayParametersImpl.class, paymentGatewayParameters);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PaymentGatewayParametersImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PaymentGatewayParametersImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new payment gateway parameters with the primary key. Does not add the
     * payment gateway parameters to the database.
     *
     * @param parameterIndex the primary key for the new payment gateway parameters
     * @return the new payment gateway parameters
     */
    @Override
    public PaymentGatewayParameters create(long parameterIndex)
    {
        PaymentGatewayParameters paymentGatewayParameters = new PaymentGatewayParametersImpl();
        paymentGatewayParameters.setNew(true);
        paymentGatewayParameters.setPrimaryKey(parameterIndex);
        paymentGatewayParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentGatewayParameters;
    }


    /**
     * Removes the payment gateway parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters that was removed
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters remove(long parameterIndex) throws NoSuchPaymentGatewayParametersException
    {
        return remove((Serializable) parameterIndex);
    }


    /**
     * Removes the payment gateway parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the payment gateway parameters
     * @return the payment gateway parameters that was removed
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters remove(Serializable primaryKey) throws NoSuchPaymentGatewayParametersException
    {
        Session session = null;
        try
        {
            session = openSession();
            PaymentGatewayParameters paymentGatewayParameters = (PaymentGatewayParameters) session.get(PaymentGatewayParametersImpl.class,
                    primaryKey);
            if (paymentGatewayParameters == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPaymentGatewayParametersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(paymentGatewayParameters);
        }
        catch (NoSuchPaymentGatewayParametersException noSuchEntityException)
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
    protected PaymentGatewayParameters removeImpl(PaymentGatewayParameters paymentGatewayParameters)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(paymentGatewayParameters))
            {
                paymentGatewayParameters = (PaymentGatewayParameters) session.get(PaymentGatewayParametersImpl.class,
                        paymentGatewayParameters.getPrimaryKeyObj());
            }
            if (paymentGatewayParameters != null)
            {
                session.delete(paymentGatewayParameters);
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
        if (paymentGatewayParameters != null)
        {
            clearCache(paymentGatewayParameters);
        }
        return paymentGatewayParameters;
    }


    @Override
    public PaymentGatewayParameters updateImpl(PaymentGatewayParameters paymentGatewayParameters)
    {
        boolean isNew = paymentGatewayParameters.isNew();
        if (!(paymentGatewayParameters instanceof PaymentGatewayParametersModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(paymentGatewayParameters.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(paymentGatewayParameters);
                throw new IllegalArgumentException("Implement ModelWrapper in paymentGatewayParameters proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PaymentGatewayParameters implementation " + paymentGatewayParameters.getClass());
        }
        PaymentGatewayParametersModelImpl paymentGatewayParametersModelImpl = (PaymentGatewayParametersModelImpl) paymentGatewayParameters;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(paymentGatewayParameters);
            }
            else
            {
                paymentGatewayParameters = (PaymentGatewayParameters) session.merge(paymentGatewayParameters);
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
        dummyEntityCache.putResult(PaymentGatewayParametersImpl.class, paymentGatewayParametersModelImpl, false, true);
        if (isNew)
        {
            paymentGatewayParameters.setNew(false);
        }
        paymentGatewayParameters.resetOriginalValues();
        return paymentGatewayParameters;
    }


    /**
     * Returns the payment gateway parameters with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the payment gateway parameters
     * @return the payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters findByPrimaryKey(Serializable primaryKey) throws NoSuchPaymentGatewayParametersException
    {
        PaymentGatewayParameters paymentGatewayParameters = fetchByPrimaryKey(primaryKey);
        if (paymentGatewayParameters == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPaymentGatewayParametersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return paymentGatewayParameters;
    }


    /**
     * Returns the payment gateway parameters with the primary key or throws a
     * <code>NoSuchPaymentGatewayParametersException</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters
     * @throws NoSuchPaymentGatewayParametersException if a payment gateway parameters
     *             with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters findByPrimaryKey(long parameterIndex) throws NoSuchPaymentGatewayParametersException
    {
        return findByPrimaryKey((Serializable) parameterIndex);
    }


    /**
     * Returns the payment gateway parameters with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param parameterIndex the primary key of the payment gateway parameters
     * @return the payment gateway parameters, or <code>null</code> if a payment gateway
     *         parameters with the primary key could not be found
     */
    @Override
    public PaymentGatewayParameters fetchByPrimaryKey(long parameterIndex)
    {
        return fetchByPrimaryKey((Serializable) parameterIndex);
    }


    /**
     * Returns all the payment gateway parameterses.
     *
     * @return the payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment gateway parameterses.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @return the range of payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findAll(int start, int end, OrderByComparator<PaymentGatewayParameters> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment gateway parameterses.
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
     * <code>PaymentGatewayParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway parameterses
     * @param end the upper bound of the range of payment gateway parameterses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment gateway parameterses
     */
    @Override
    public List<PaymentGatewayParameters> findAll(int start, int end, OrderByComparator<PaymentGatewayParameters> orderByComparator,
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
        List<PaymentGatewayParameters> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentGatewayParameters>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PAYMENTGATEWAYPARAMETERS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PAYMENTGATEWAYPARAMETERS;
                sql = sql.concat(PaymentGatewayParametersModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PaymentGatewayParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the payment gateway parameterses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PaymentGatewayParameters paymentGatewayParameters : findAll())
        {
            remove(paymentGatewayParameters);
        }
    }


    /**
     * Returns the number of payment gateway parameterses.
     *
     * @return the number of payment gateway parameterses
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
                Query query = session.createQuery(_SQL_COUNT_PAYMENTGATEWAYPARAMETERS);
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
        return _SQL_SELECT_PAYMENTGATEWAYPARAMETERS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PaymentGatewayParametersModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the payment gateway parameters persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PaymentGatewayParametersModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByfetchByGatewayIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByfetchByGatewayIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"gatewayIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByfetchByGatewayIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByfetchByGatewayIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"gatewayIndex", "companyId"}, true);
        _finderPathCountByfetchByGatewayIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByfetchByGatewayIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"gatewayIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(PaymentGatewayParametersImpl.class.getName());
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
    private static final String _SQL_SELECT_PAYMENTGATEWAYPARAMETERS = "SELECT paymentGatewayParameters FROM PaymentGatewayParameters paymentGatewayParameters";
    private static final String _SQL_SELECT_PAYMENTGATEWAYPARAMETERS_WHERE = "SELECT paymentGatewayParameters FROM PaymentGatewayParameters paymentGatewayParameters WHERE ";
    private static final String _SQL_COUNT_PAYMENTGATEWAYPARAMETERS = "SELECT COUNT(paymentGatewayParameters) FROM PaymentGatewayParameters paymentGatewayParameters";
    private static final String _SQL_COUNT_PAYMENTGATEWAYPARAMETERS_WHERE = "SELECT COUNT(paymentGatewayParameters) FROM PaymentGatewayParameters paymentGatewayParameters WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "paymentGatewayParameters.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PaymentGatewayParameters exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PaymentGatewayParameters exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PaymentGatewayParametersPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PaymentGatewayParametersModelArgumentsResolver implements ArgumentsResolver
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
            PaymentGatewayParametersModelImpl paymentGatewayParametersModelImpl = (PaymentGatewayParametersModelImpl) baseModel;
            long columnBitmask = paymentGatewayParametersModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(paymentGatewayParametersModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= paymentGatewayParametersModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(paymentGatewayParametersModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PaymentGatewayParametersImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PaymentGatewayParametersTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PaymentGatewayParametersModelImpl paymentGatewayParametersModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = paymentGatewayParametersModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = paymentGatewayParametersModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}