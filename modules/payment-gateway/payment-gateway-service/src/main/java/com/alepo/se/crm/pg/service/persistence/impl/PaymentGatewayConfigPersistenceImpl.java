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

import com.alepo.se.crm.pg.exception.NoSuchPaymentGatewayConfigException;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayConfigTable;
import com.alepo.se.crm.pg.model.impl.PaymentGatewayConfigImpl;
import com.alepo.se.crm.pg.model.impl.PaymentGatewayConfigModelImpl;
import com.alepo.se.crm.pg.service.persistence.PaymentGatewayConfigPersistence;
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
 * The persistence implementation for the payment gateway config service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PaymentGatewayConfigPersistence.class, BasePersistence.class})
public class PaymentGatewayConfigPersistenceImpl extends BasePersistenceImpl<PaymentGatewayConfig> implements PaymentGatewayConfigPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PaymentGatewayConfigUtil</code> to access the payment gateway config
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PaymentGatewayConfigImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByName;
    private FinderPath _finderPathCountByName;


    /**
     * Returns the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchPaymentGatewayConfigException</code> if it could not be
     * found.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the matching payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a matching payment gateway config
     *             could not be found
     */
    @Override
    public PaymentGatewayConfig findByName(String gatewayName, long companyId) throws NoSuchPaymentGatewayConfigException
    {
        PaymentGatewayConfig paymentGatewayConfig = fetchByName(gatewayName, companyId);
        if (paymentGatewayConfig == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("gatewayName=");
            sb.append(gatewayName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPaymentGatewayConfigException(sb.toString());
        }
        return paymentGatewayConfig;
    }


    /**
     * Returns the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the matching payment gateway config, or <code>null</code> if a matching
     *         payment gateway config could not be found
     */
    @Override
    public PaymentGatewayConfig fetchByName(String gatewayName, long companyId)
    {
        return fetchByName(gatewayName, companyId, true);
    }


    /**
     * Returns the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment gateway config, or <code>null</code> if a matching
     *         payment gateway config could not be found
     */
    @Override
    public PaymentGatewayConfig fetchByName(String gatewayName, long companyId, boolean useFinderCache)
    {
        gatewayName = Objects.toString(gatewayName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{gatewayName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByName, finderArgs);
        }
        if (result instanceof PaymentGatewayConfig)
        {
            PaymentGatewayConfig paymentGatewayConfig = (PaymentGatewayConfig) result;
            if (!Objects.equals(gatewayName, paymentGatewayConfig.getGatewayName()) || (companyId != paymentGatewayConfig.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PAYMENTGATEWAYCONFIG_WHERE);
            boolean bindGatewayName = false;
            if (gatewayName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_GATEWAYNAME_3);
            }
            else
            {
                bindGatewayName = true;
                sb.append(_FINDER_COLUMN_NAME_GATEWAYNAME_2);
            }
            sb.append(_FINDER_COLUMN_NAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindGatewayName)
                {
                    queryPos.add(gatewayName);
                }
                queryPos.add(companyId);
                List<PaymentGatewayConfig> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByName, finderArgs, list);
                    }
                }
                else
                {
                    PaymentGatewayConfig paymentGatewayConfig = list.get(0);
                    result = paymentGatewayConfig;
                    cacheResult(paymentGatewayConfig);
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
            return (PaymentGatewayConfig) result;
        }
    }


    /**
     * Removes the payment gateway config where gatewayName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the payment gateway config that was removed
     */
    @Override
    public PaymentGatewayConfig removeByName(String gatewayName, long companyId) throws NoSuchPaymentGatewayConfigException
    {
        PaymentGatewayConfig paymentGatewayConfig = findByName(gatewayName, companyId);
        return remove(paymentGatewayConfig);
    }


    /**
     * Returns the number of payment gateway configs where gatewayName = &#63; and
     * companyId = &#63;.
     *
     * @param gatewayName the gateway name
     * @param companyId the company ID
     * @return the number of matching payment gateway configs
     */
    @Override
    public int countByName(String gatewayName, long companyId)
    {
        gatewayName = Objects.toString(gatewayName, "");
        FinderPath finderPath = _finderPathCountByName;
        Object[] finderArgs = new Object[]{gatewayName, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PAYMENTGATEWAYCONFIG_WHERE);
            boolean bindGatewayName = false;
            if (gatewayName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_GATEWAYNAME_3);
            }
            else
            {
                bindGatewayName = true;
                sb.append(_FINDER_COLUMN_NAME_GATEWAYNAME_2);
            }
            sb.append(_FINDER_COLUMN_NAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindGatewayName)
                {
                    queryPos.add(gatewayName);
                }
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

    private static final String _FINDER_COLUMN_NAME_GATEWAYNAME_2 = "paymentGatewayConfig.gatewayName = ? AND ";
    private static final String _FINDER_COLUMN_NAME_GATEWAYNAME_3 = "(paymentGatewayConfig.gatewayName IS NULL OR paymentGatewayConfig.gatewayName = '') AND ";
    private static final String _FINDER_COLUMN_NAME_COMPANYID_2 = "paymentGatewayConfig.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the payment gateway configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment gateway configs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @return the range of matching payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment gateway configs where companyId =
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
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<PaymentGatewayConfig> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment gateway configs where companyId =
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
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findByCompanyId(long companyId, int start, int end, OrderByComparator<PaymentGatewayConfig> orderByComparator,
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
        List<PaymentGatewayConfig> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentGatewayConfig>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentGatewayConfig paymentGatewayConfig : list)
                {
                    if (companyId != paymentGatewayConfig.getCompanyId())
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
            sb.append(_SQL_SELECT_PAYMENTGATEWAYCONFIG_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentGatewayConfigModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PaymentGatewayConfig>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment gateway config in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a matching payment gateway config
     *             could not be found
     */
    @Override
    public PaymentGatewayConfig findByCompanyId_First(long companyId, OrderByComparator<PaymentGatewayConfig> orderByComparator)
            throws NoSuchPaymentGatewayConfigException
    {
        PaymentGatewayConfig paymentGatewayConfig = fetchByCompanyId_First(companyId, orderByComparator);
        if (paymentGatewayConfig != null)
        {
            return paymentGatewayConfig;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentGatewayConfigException(sb.toString());
    }


    /**
     * Returns the first payment gateway config in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment gateway config, or <code>null</code> if a
     *         matching payment gateway config could not be found
     */
    @Override
    public PaymentGatewayConfig fetchByCompanyId_First(long companyId, OrderByComparator<PaymentGatewayConfig> orderByComparator)
    {
        List<PaymentGatewayConfig> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment gateway config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a matching payment gateway config
     *             could not be found
     */
    @Override
    public PaymentGatewayConfig findByCompanyId_Last(long companyId, OrderByComparator<PaymentGatewayConfig> orderByComparator)
            throws NoSuchPaymentGatewayConfigException
    {
        PaymentGatewayConfig paymentGatewayConfig = fetchByCompanyId_Last(companyId, orderByComparator);
        if (paymentGatewayConfig != null)
        {
            return paymentGatewayConfig;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentGatewayConfigException(sb.toString());
    }


    /**
     * Returns the last payment gateway config in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment gateway config, or <code>null</code> if a
     *         matching payment gateway config could not be found
     */
    @Override
    public PaymentGatewayConfig fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentGatewayConfig> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentGatewayConfig> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment gateway configs before and after the current payment gateway
     * config in the ordered set where companyId = &#63;.
     *
     * @param gatewayIndex the primary key of the current payment gateway config
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    @Override
    public PaymentGatewayConfig[] findByCompanyId_PrevAndNext(long gatewayIndex, long companyId,
            OrderByComparator<PaymentGatewayConfig> orderByComparator) throws NoSuchPaymentGatewayConfigException
    {
        PaymentGatewayConfig paymentGatewayConfig = findByPrimaryKey(gatewayIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentGatewayConfig[] array = new PaymentGatewayConfigImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, paymentGatewayConfig, companyId, orderByComparator, true);
            array[1] = paymentGatewayConfig;
            array[2] = getByCompanyId_PrevAndNext(session, paymentGatewayConfig, companyId, orderByComparator, false);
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


    protected PaymentGatewayConfig getByCompanyId_PrevAndNext(Session session, PaymentGatewayConfig paymentGatewayConfig, long companyId,
            OrderByComparator<PaymentGatewayConfig> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTGATEWAYCONFIG_WHERE);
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
            sb.append(PaymentGatewayConfigModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentGatewayConfig))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentGatewayConfig> list = query.list();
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
     * Removes all the payment gateway configs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PaymentGatewayConfig paymentGatewayConfig : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(paymentGatewayConfig);
        }
    }


    /**
     * Returns the number of payment gateway configs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment gateway configs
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
            sb.append(_SQL_COUNT_PAYMENTGATEWAYCONFIG_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "paymentGatewayConfig.companyId = ?";


    public PaymentGatewayConfigPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("responseValidationURL", "ResponseValidationURL");
        dbColumnNames.put("responseValidURLParameters", "ResponseValidURLParameters");
        dbColumnNames.put("responseValidHashKey", "ResponseValidHashKey");
        dbColumnNames.put("responseValidHashParameters", "ResponseValidHashParameters");
        dbColumnNames.put("responseValidHashMethod", "ResponseValidHashMethod");
        dbColumnNames.put("responseValidOtherParameters", "ResponseValidOtherParameters");
        dbColumnNames.put("clientId", "ClientId");
        dbColumnNames.put("secretkey", "Secretkey");
        setDBColumnNames(dbColumnNames);
        setModelClass(PaymentGatewayConfig.class);
        setModelImplClass(PaymentGatewayConfigImpl.class);
        setModelPKClass(long.class);
        setTable(PaymentGatewayConfigTable.INSTANCE);
    }


    /**
     * Caches the payment gateway config in the entity cache if it is enabled.
     *
     * @param paymentGatewayConfig the payment gateway config
     */
    @Override
    public void cacheResult(PaymentGatewayConfig paymentGatewayConfig)
    {
        dummyEntityCache.putResult(PaymentGatewayConfigImpl.class, paymentGatewayConfig.getPrimaryKey(), paymentGatewayConfig);
        dummyFinderCache.putResult(_finderPathFetchByName, new Object[]{paymentGatewayConfig.getGatewayName(), paymentGatewayConfig.getCompanyId()},
                paymentGatewayConfig);
    }


    /**
     * Caches the payment gateway configs in the entity cache if it is enabled.
     *
     * @param paymentGatewayConfigs the payment gateway configs
     */
    @Override
    public void cacheResult(List<PaymentGatewayConfig> paymentGatewayConfigs)
    {
        for (PaymentGatewayConfig paymentGatewayConfig : paymentGatewayConfigs)
        {
            if (dummyEntityCache.getResult(PaymentGatewayConfigImpl.class, paymentGatewayConfig.getPrimaryKey()) == null)
            {
                cacheResult(paymentGatewayConfig);
            }
        }
    }


    /**
     * Clears the cache for all payment gateway configs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PaymentGatewayConfigImpl.class);
        dummyFinderCache.clearCache(PaymentGatewayConfigImpl.class);
    }


    /**
     * Clears the cache for the payment gateway config.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PaymentGatewayConfig paymentGatewayConfig)
    {
        dummyEntityCache.removeResult(PaymentGatewayConfigImpl.class, paymentGatewayConfig);
    }


    @Override
    public void clearCache(List<PaymentGatewayConfig> paymentGatewayConfigs)
    {
        for (PaymentGatewayConfig paymentGatewayConfig : paymentGatewayConfigs)
        {
            dummyEntityCache.removeResult(PaymentGatewayConfigImpl.class, paymentGatewayConfig);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PaymentGatewayConfigImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PaymentGatewayConfigImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PaymentGatewayConfigModelImpl paymentGatewayConfigModelImpl)
    {
        Object[] args = new Object[]{paymentGatewayConfigModelImpl.getGatewayName(), paymentGatewayConfigModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByName, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByName, args, paymentGatewayConfigModelImpl);
    }


    /**
     * Creates a new payment gateway config with the primary key. Does not add the payment
     * gateway config to the database.
     *
     * @param gatewayIndex the primary key for the new payment gateway config
     * @return the new payment gateway config
     */
    @Override
    public PaymentGatewayConfig create(long gatewayIndex)
    {
        PaymentGatewayConfig paymentGatewayConfig = new PaymentGatewayConfigImpl();
        paymentGatewayConfig.setNew(true);
        paymentGatewayConfig.setPrimaryKey(gatewayIndex);
        paymentGatewayConfig.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentGatewayConfig;
    }


    /**
     * Removes the payment gateway config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config that was removed
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    @Override
    public PaymentGatewayConfig remove(long gatewayIndex) throws NoSuchPaymentGatewayConfigException
    {
        return remove((Serializable) gatewayIndex);
    }


    /**
     * Removes the payment gateway config with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the payment gateway config
     * @return the payment gateway config that was removed
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    @Override
    public PaymentGatewayConfig remove(Serializable primaryKey) throws NoSuchPaymentGatewayConfigException
    {
        Session session = null;
        try
        {
            session = openSession();
            PaymentGatewayConfig paymentGatewayConfig = (PaymentGatewayConfig) session.get(PaymentGatewayConfigImpl.class, primaryKey);
            if (paymentGatewayConfig == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPaymentGatewayConfigException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(paymentGatewayConfig);
        }
        catch (NoSuchPaymentGatewayConfigException noSuchEntityException)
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
    protected PaymentGatewayConfig removeImpl(PaymentGatewayConfig paymentGatewayConfig)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(paymentGatewayConfig))
            {
                paymentGatewayConfig = (PaymentGatewayConfig) session.get(PaymentGatewayConfigImpl.class, paymentGatewayConfig.getPrimaryKeyObj());
            }
            if (paymentGatewayConfig != null)
            {
                session.delete(paymentGatewayConfig);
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
        if (paymentGatewayConfig != null)
        {
            clearCache(paymentGatewayConfig);
        }
        return paymentGatewayConfig;
    }


    @Override
    public PaymentGatewayConfig updateImpl(PaymentGatewayConfig paymentGatewayConfig)
    {
        boolean isNew = paymentGatewayConfig.isNew();
        if (!(paymentGatewayConfig instanceof PaymentGatewayConfigModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(paymentGatewayConfig.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(paymentGatewayConfig);
                throw new IllegalArgumentException("Implement ModelWrapper in paymentGatewayConfig proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PaymentGatewayConfig implementation " + paymentGatewayConfig.getClass());
        }
        PaymentGatewayConfigModelImpl paymentGatewayConfigModelImpl = (PaymentGatewayConfigModelImpl) paymentGatewayConfig;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(paymentGatewayConfig);
            }
            else
            {
                paymentGatewayConfig = (PaymentGatewayConfig) session.merge(paymentGatewayConfig);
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
        dummyEntityCache.putResult(PaymentGatewayConfigImpl.class, paymentGatewayConfigModelImpl, false, true);
        cacheUniqueFindersCache(paymentGatewayConfigModelImpl);
        if (isNew)
        {
            paymentGatewayConfig.setNew(false);
        }
        paymentGatewayConfig.resetOriginalValues();
        return paymentGatewayConfig;
    }


    /**
     * Returns the payment gateway config with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the payment gateway config
     * @return the payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    @Override
    public PaymentGatewayConfig findByPrimaryKey(Serializable primaryKey) throws NoSuchPaymentGatewayConfigException
    {
        PaymentGatewayConfig paymentGatewayConfig = fetchByPrimaryKey(primaryKey);
        if (paymentGatewayConfig == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPaymentGatewayConfigException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return paymentGatewayConfig;
    }


    /**
     * Returns the payment gateway config with the primary key or throws a
     * <code>NoSuchPaymentGatewayConfigException</code> if it could not be found.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config
     * @throws NoSuchPaymentGatewayConfigException if a payment gateway config with the
     *             primary key could not be found
     */
    @Override
    public PaymentGatewayConfig findByPrimaryKey(long gatewayIndex) throws NoSuchPaymentGatewayConfigException
    {
        return findByPrimaryKey((Serializable) gatewayIndex);
    }


    /**
     * Returns the payment gateway config with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param gatewayIndex the primary key of the payment gateway config
     * @return the payment gateway config, or <code>null</code> if a payment gateway
     *         config with the primary key could not be found
     */
    @Override
    public PaymentGatewayConfig fetchByPrimaryKey(long gatewayIndex)
    {
        return fetchByPrimaryKey((Serializable) gatewayIndex);
    }


    /**
     * Returns all the payment gateway configs.
     *
     * @return the payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment gateway configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @return the range of payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the payment gateway configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findAll(int start, int end, OrderByComparator<PaymentGatewayConfig> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment gateway configs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentGatewayConfigModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment gateway configs
     * @param end the upper bound of the range of payment gateway configs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment gateway configs
     */
    @Override
    public List<PaymentGatewayConfig> findAll(int start, int end, OrderByComparator<PaymentGatewayConfig> orderByComparator, boolean useFinderCache)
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
        List<PaymentGatewayConfig> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentGatewayConfig>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PAYMENTGATEWAYCONFIG);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PAYMENTGATEWAYCONFIG;
                sql = sql.concat(PaymentGatewayConfigModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PaymentGatewayConfig>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the payment gateway configs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PaymentGatewayConfig paymentGatewayConfig : findAll())
        {
            remove(paymentGatewayConfig);
        }
    }


    /**
     * Returns the number of payment gateway configs.
     *
     * @return the number of payment gateway configs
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
                Query query = session.createQuery(_SQL_COUNT_PAYMENTGATEWAYCONFIG);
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
        return "gatewayIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PAYMENTGATEWAYCONFIG;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PaymentGatewayConfigModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the payment gateway config persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PaymentGatewayConfigModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByName", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"gatewayName", "companyId"}, true);
        _finderPathCountByName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"gatewayName", "companyId"}, false);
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
        dummyEntityCache.removeCache(PaymentGatewayConfigImpl.class.getName());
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
    private static final String _SQL_SELECT_PAYMENTGATEWAYCONFIG = "SELECT paymentGatewayConfig FROM PaymentGatewayConfig paymentGatewayConfig";
    private static final String _SQL_SELECT_PAYMENTGATEWAYCONFIG_WHERE = "SELECT paymentGatewayConfig FROM PaymentGatewayConfig paymentGatewayConfig WHERE ";
    private static final String _SQL_COUNT_PAYMENTGATEWAYCONFIG = "SELECT COUNT(paymentGatewayConfig) FROM PaymentGatewayConfig paymentGatewayConfig";
    private static final String _SQL_COUNT_PAYMENTGATEWAYCONFIG_WHERE = "SELECT COUNT(paymentGatewayConfig) FROM PaymentGatewayConfig paymentGatewayConfig WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "paymentGatewayConfig.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PaymentGatewayConfig exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PaymentGatewayConfig exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PaymentGatewayConfigPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"responseValidationURL", "responseValidURLParameters", "responseValidHashKey", "responseValidHashParameters",
                    "responseValidHashMethod", "responseValidOtherParameters", "clientId", "secretkey"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PaymentGatewayConfigModelArgumentsResolver implements ArgumentsResolver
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
            PaymentGatewayConfigModelImpl paymentGatewayConfigModelImpl = (PaymentGatewayConfigModelImpl) baseModel;
            long columnBitmask = paymentGatewayConfigModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(paymentGatewayConfigModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= paymentGatewayConfigModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(paymentGatewayConfigModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PaymentGatewayConfigImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PaymentGatewayConfigTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PaymentGatewayConfigModelImpl paymentGatewayConfigModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = paymentGatewayConfigModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = paymentGatewayConfigModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}