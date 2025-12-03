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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyTable;
import com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyImpl;
import com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyModelImpl;
import com.alepo.se.crm.pc.service.persistence.PaymentPromotionPolicyPersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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
 * The persistence implementation for the payment promotion policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PaymentPromotionPolicyPersistence.class, BasePersistence.class})
public class PaymentPromotionPolicyPersistenceImpl extends BasePersistenceImpl<PaymentPromotionPolicy> implements PaymentPromotionPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PaymentPromotionPolicyUtil</code> to access the payment promotion policy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PaymentPromotionPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByPaymentMethod;
    private FinderPath _finderPathCountByPaymentMethod;


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or throws a <code>NoSuchPaymentPromotionPolicyException</code> if it could
     * not be found.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    @Override
    public PaymentPromotionPolicy findByPaymentMethod(long paymentMethod, long companyId) throws NoSuchPaymentPromotionPolicyException
    {
        PaymentPromotionPolicy paymentPromotionPolicy = fetchByPaymentMethod(paymentMethod, companyId);
        if (paymentPromotionPolicy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("paymentMethod=");
            sb.append(paymentMethod);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPaymentPromotionPolicyException(sb.toString());
        }
        return paymentPromotionPolicy;
    }


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the matching payment promotion policy, or <code>null</code> if a matching
     *         payment promotion policy could not be found
     */
    @Override
    public PaymentPromotionPolicy fetchByPaymentMethod(long paymentMethod, long companyId)
    {
        return fetchByPaymentMethod(paymentMethod, companyId, true);
    }


    /**
     * Returns the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment promotion policy, or <code>null</code> if a matching
     *         payment promotion policy could not be found
     */
    @Override
    public PaymentPromotionPolicy fetchByPaymentMethod(long paymentMethod, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{paymentMethod, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByPaymentMethod, finderArgs);
        }
        if (result instanceof PaymentPromotionPolicy)
        {
            PaymentPromotionPolicy paymentPromotionPolicy = (PaymentPromotionPolicy) result;
            if ((paymentMethod != paymentPromotionPolicy.getPaymentMethod()) || (companyId != paymentPromotionPolicy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_PAYMENTMETHOD_PAYMENTMETHOD_2);
            sb.append(_FINDER_COLUMN_PAYMENTMETHOD_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(paymentMethod);
                queryPos.add(companyId);
                List<PaymentPromotionPolicy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByPaymentMethod, finderArgs, list);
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
                                finderArgs = new Object[]{paymentMethod, companyId};
                            }
                            _log.warn("PaymentPromotionPolicyPersistenceImpl.fetchByPaymentMethod(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    PaymentPromotionPolicy paymentPromotionPolicy = list.get(0);
                    result = paymentPromotionPolicy;
                    cacheResult(paymentPromotionPolicy);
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
            return (PaymentPromotionPolicy) result;
        }
    }


    /**
     * Removes the payment promotion policy where paymentMethod = &#63; and companyId =
     * &#63; from the database.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the payment promotion policy that was removed
     */
    @Override
    public PaymentPromotionPolicy removeByPaymentMethod(long paymentMethod, long companyId) throws NoSuchPaymentPromotionPolicyException
    {
        PaymentPromotionPolicy paymentPromotionPolicy = findByPaymentMethod(paymentMethod, companyId);
        return remove(paymentPromotionPolicy);
    }


    /**
     * Returns the number of payment promotion policies where paymentMethod = &#63; and
     * companyId = &#63;.
     *
     * @param paymentMethod the payment method
     * @param companyId the company ID
     * @return the number of matching payment promotion policies
     */
    @Override
    public int countByPaymentMethod(long paymentMethod, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPaymentMethod;
        Object[] finderArgs = new Object[]{paymentMethod, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PAYMENTPROMOTIONPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_PAYMENTMETHOD_PAYMENTMETHOD_2);
            sb.append(_FINDER_COLUMN_PAYMENTMETHOD_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(paymentMethod);
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_PAYMENTMETHOD_PAYMENTMETHOD_2 = "paymentPromotionPolicy.paymentMethod = ? AND ";
    private static final String _FINDER_COLUMN_PAYMENTMETHOD_COMPANYID_2 = "paymentPromotionPolicy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the payment promotion policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment promotion policies where companyId = &#63;.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of matching payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment promotion policies where companyId =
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment promotion policies where companyId =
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator, boolean useFinderCache)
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
        List<PaymentPromotionPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentPromotionPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentPromotionPolicy paymentPromotionPolicy : list)
                {
                    if (companyId != paymentPromotionPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentPromotionPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PaymentPromotionPolicy>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    @Override
    public PaymentPromotionPolicy findByCompanyId_First(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
            throws NoSuchPaymentPromotionPolicyException
    {
        PaymentPromotionPolicy paymentPromotionPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (paymentPromotionPolicy != null)
        {
            return paymentPromotionPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentPromotionPolicyException(sb.toString());
    }


    /**
     * Returns the first payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy, or <code>null</code> if a
     *         matching payment promotion policy could not be found
     */
    @Override
    public PaymentPromotionPolicy fetchByCompanyId_First(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        List<PaymentPromotionPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a matching payment promotion
     *             policy could not be found
     */
    @Override
    public PaymentPromotionPolicy findByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
            throws NoSuchPaymentPromotionPolicyException
    {
        PaymentPromotionPolicy paymentPromotionPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (paymentPromotionPolicy != null)
        {
            return paymentPromotionPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentPromotionPolicyException(sb.toString());
    }


    /**
     * Returns the last payment promotion policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy, or <code>null</code> if a
     *         matching payment promotion policy could not be found
     */
    @Override
    public PaymentPromotionPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentPromotionPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment promotion policies before and after the current payment
     * promotion policy in the ordered set where companyId = &#63;.
     *
     * @param promotionIndex the primary key of the current payment promotion policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicy[] findByCompanyId_PrevAndNext(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator) throws NoSuchPaymentPromotionPolicyException
    {
        PaymentPromotionPolicy paymentPromotionPolicy = findByPrimaryKey(promotionIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentPromotionPolicy[] array = new PaymentPromotionPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, paymentPromotionPolicy, companyId, orderByComparator, true);
            array[1] = paymentPromotionPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, paymentPromotionPolicy, companyId, orderByComparator, false);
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


    protected PaymentPromotionPolicy getByCompanyId_PrevAndNext(Session session, PaymentPromotionPolicy paymentPromotionPolicy, long companyId,
            OrderByComparator<PaymentPromotionPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICY_WHERE);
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
            sb.append(PaymentPromotionPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentPromotionPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentPromotionPolicy> list = query.list();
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
     * Removes all the payment promotion policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PaymentPromotionPolicy paymentPromotionPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(paymentPromotionPolicy);
        }
    }


    /**
     * Returns the number of payment promotion policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment promotion policies
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PAYMENTPROMOTIONPOLICY_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "paymentPromotionPolicy.companyId = ?";


    public PaymentPromotionPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("promotionIndex", "PromotionIndex");
        dbColumnNames.put("paymentMethod", "PaymentMethod");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("availableFrom", "AvailableFrom");
        dbColumnNames.put("availableUpto", "AvailableUpto");
        dbColumnNames.put("promotionType", "PromotionType");
        dbColumnNames.put("createDate", "CreateDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(PaymentPromotionPolicy.class);
        setModelImplClass(PaymentPromotionPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(PaymentPromotionPolicyTable.INSTANCE);
    }


    /**
     * Caches the payment promotion policy in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicy the payment promotion policy
     */
    @Override
    public void cacheResult(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        entityCache.putResult(PaymentPromotionPolicyImpl.class, paymentPromotionPolicy.getPrimaryKey(), paymentPromotionPolicy);
        finderCache.putResult(_finderPathFetchByPaymentMethod,
                new Object[]{paymentPromotionPolicy.getPaymentMethod(), paymentPromotionPolicy.getCompanyId()}, paymentPromotionPolicy);
    }


    /**
     * Caches the payment promotion policies in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicies the payment promotion policies
     */
    @Override
    public void cacheResult(List<PaymentPromotionPolicy> paymentPromotionPolicies)
    {
        for (PaymentPromotionPolicy paymentPromotionPolicy : paymentPromotionPolicies)
        {
            if (entityCache.getResult(PaymentPromotionPolicyImpl.class, paymentPromotionPolicy.getPrimaryKey()) == null)
            {
                cacheResult(paymentPromotionPolicy);
            }
        }
    }


    /**
     * Clears the cache for all payment promotion policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PaymentPromotionPolicyImpl.class);
        finderCache.clearCache(PaymentPromotionPolicyImpl.class);
    }


    /**
     * Clears the cache for the payment promotion policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        entityCache.removeResult(PaymentPromotionPolicyImpl.class, paymentPromotionPolicy);
    }


    @Override
    public void clearCache(List<PaymentPromotionPolicy> paymentPromotionPolicies)
    {
        for (PaymentPromotionPolicy paymentPromotionPolicy : paymentPromotionPolicies)
        {
            entityCache.removeResult(PaymentPromotionPolicyImpl.class, paymentPromotionPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PaymentPromotionPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PaymentPromotionPolicyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PaymentPromotionPolicyModelImpl paymentPromotionPolicyModelImpl)
    {
        Object[] args = new Object[]{paymentPromotionPolicyModelImpl.getPaymentMethod(), paymentPromotionPolicyModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByPaymentMethod, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByPaymentMethod, args, paymentPromotionPolicyModelImpl);
    }


    /**
     * Creates a new payment promotion policy with the primary key. Does not add the
     * payment promotion policy to the database.
     *
     * @param promotionIndex the primary key for the new payment promotion policy
     * @return the new payment promotion policy
     */
    @Override
    public PaymentPromotionPolicy create(long promotionIndex)
    {
        PaymentPromotionPolicy paymentPromotionPolicy = new PaymentPromotionPolicyImpl();
        paymentPromotionPolicy.setNew(true);
        paymentPromotionPolicy.setPrimaryKey(promotionIndex);
        paymentPromotionPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentPromotionPolicy;
    }


    /**
     * Removes the payment promotion policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy that was removed
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicy remove(long promotionIndex) throws NoSuchPaymentPromotionPolicyException
    {
        return remove((Serializable) promotionIndex);
    }


    /**
     * Removes the payment promotion policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the payment promotion policy
     * @return the payment promotion policy that was removed
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicy remove(Serializable primaryKey) throws NoSuchPaymentPromotionPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            PaymentPromotionPolicy paymentPromotionPolicy = (PaymentPromotionPolicy) session.get(PaymentPromotionPolicyImpl.class, primaryKey);
            if (paymentPromotionPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPaymentPromotionPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(paymentPromotionPolicy);
        }
        catch (NoSuchPaymentPromotionPolicyException noSuchEntityException)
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
    protected PaymentPromotionPolicy removeImpl(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(paymentPromotionPolicy))
            {
                paymentPromotionPolicy = (PaymentPromotionPolicy) session.get(PaymentPromotionPolicyImpl.class,
                        paymentPromotionPolicy.getPrimaryKeyObj());
            }
            if (paymentPromotionPolicy != null)
            {
                session.delete(paymentPromotionPolicy);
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
        if (paymentPromotionPolicy != null)
        {
            clearCache(paymentPromotionPolicy);
        }
        return paymentPromotionPolicy;
    }


    @Override
    public PaymentPromotionPolicy updateImpl(PaymentPromotionPolicy paymentPromotionPolicy)
    {
        boolean isNew = paymentPromotionPolicy.isNew();
        if (!(paymentPromotionPolicy instanceof PaymentPromotionPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(paymentPromotionPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(paymentPromotionPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in paymentPromotionPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PaymentPromotionPolicy implementation " + paymentPromotionPolicy.getClass());
        }
        PaymentPromotionPolicyModelImpl paymentPromotionPolicyModelImpl = (PaymentPromotionPolicyModelImpl) paymentPromotionPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(paymentPromotionPolicy);
            }
            else
            {
                paymentPromotionPolicy = (PaymentPromotionPolicy) session.merge(paymentPromotionPolicy);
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
        entityCache.putResult(PaymentPromotionPolicyImpl.class, paymentPromotionPolicyModelImpl, false, true);
        cacheUniqueFindersCache(paymentPromotionPolicyModelImpl);
        if (isNew)
        {
            paymentPromotionPolicy.setNew(false);
        }
        paymentPromotionPolicy.resetOriginalValues();
        return paymentPromotionPolicy;
    }


    /**
     * Returns the payment promotion policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the payment promotion policy
     * @return the payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchPaymentPromotionPolicyException
    {
        PaymentPromotionPolicy paymentPromotionPolicy = fetchByPrimaryKey(primaryKey);
        if (paymentPromotionPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPaymentPromotionPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return paymentPromotionPolicy;
    }


    /**
     * Returns the payment promotion policy with the primary key or throws a
     * <code>NoSuchPaymentPromotionPolicyException</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy
     * @throws NoSuchPaymentPromotionPolicyException if a payment promotion policy with
     *             the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicy findByPrimaryKey(long promotionIndex) throws NoSuchPaymentPromotionPolicyException
    {
        return findByPrimaryKey((Serializable) promotionIndex);
    }


    /**
     * Returns the payment promotion policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the payment promotion policy
     * @return the payment promotion policy, or <code>null</code> if a payment promotion
     *         policy with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicy fetchByPrimaryKey(long promotionIndex)
    {
        return fetchByPrimaryKey((Serializable) promotionIndex);
    }


    /**
     * Returns all the payment promotion policies.
     *
     * @return the payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @return the range of payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment promotion policies.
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
     * <code>PaymentPromotionPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policies
     * @param end the upper bound of the range of payment promotion policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment promotion policies
     */
    @Override
    public List<PaymentPromotionPolicy> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicy> orderByComparator,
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
        List<PaymentPromotionPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentPromotionPolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PAYMENTPROMOTIONPOLICY;
                sql = sql.concat(PaymentPromotionPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PaymentPromotionPolicy>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the payment promotion policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PaymentPromotionPolicy paymentPromotionPolicy : findAll())
        {
            remove(paymentPromotionPolicy);
        }
    }


    /**
     * Returns the number of payment promotion policies.
     *
     * @return the number of payment promotion policies
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_PAYMENTPROMOTIONPOLICY);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "PromotionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PAYMENTPROMOTIONPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PaymentPromotionPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the payment promotion policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PaymentPromotionPolicyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByPaymentMethod = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByPaymentMethod",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PaymentMethod", "companyId"}, true);
        _finderPathCountByPaymentMethod = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPaymentMethod",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PaymentMethod", "companyId"}, false);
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
        entityCache.removeCache(PaymentPromotionPolicyImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_PAYMENTPROMOTIONPOLICY = "SELECT paymentPromotionPolicy FROM PaymentPromotionPolicy paymentPromotionPolicy";
    private static final String _SQL_SELECT_PAYMENTPROMOTIONPOLICY_WHERE = "SELECT paymentPromotionPolicy FROM PaymentPromotionPolicy paymentPromotionPolicy WHERE ";
    private static final String _SQL_COUNT_PAYMENTPROMOTIONPOLICY = "SELECT COUNT(paymentPromotionPolicy) FROM PaymentPromotionPolicy paymentPromotionPolicy";
    private static final String _SQL_COUNT_PAYMENTPROMOTIONPOLICY_WHERE = "SELECT COUNT(paymentPromotionPolicy) FROM PaymentPromotionPolicy paymentPromotionPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "paymentPromotionPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PaymentPromotionPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PaymentPromotionPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PaymentPromotionPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(
            new String[]{"promotionIndex", "paymentMethod", "description", "availableFrom", "availableUpto", "promotionType", "createDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PaymentPromotionPolicyModelArgumentsResolver implements ArgumentsResolver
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
            PaymentPromotionPolicyModelImpl paymentPromotionPolicyModelImpl = (PaymentPromotionPolicyModelImpl) baseModel;
            long columnBitmask = paymentPromotionPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(paymentPromotionPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= paymentPromotionPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(paymentPromotionPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PaymentPromotionPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PaymentPromotionPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PaymentPromotionPolicyModelImpl paymentPromotionPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = paymentPromotionPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = paymentPromotionPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}