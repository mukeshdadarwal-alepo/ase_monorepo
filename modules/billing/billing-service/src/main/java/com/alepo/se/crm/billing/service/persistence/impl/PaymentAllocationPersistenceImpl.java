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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchPaymentAllocationException;
import com.alepo.se.crm.billing.model.PaymentAllocation;
import com.alepo.se.crm.billing.model.PaymentAllocationTable;
import com.alepo.se.crm.billing.model.impl.PaymentAllocationImpl;
import com.alepo.se.crm.billing.model.impl.PaymentAllocationModelImpl;
import com.alepo.se.crm.billing.service.persistence.PaymentAllocationPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the payment allocation service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PaymentAllocationPersistence.class, BasePersistence.class})
public class PaymentAllocationPersistenceImpl extends BasePersistenceImpl<PaymentAllocation> implements PaymentAllocationPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PaymentAllocationUtil</code> to access the payment allocation persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PaymentAllocationImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByAllocatedPaymentDetails;
    private FinderPath _finderPathWithoutPaginationFindByAllocatedPaymentDetails;
    private FinderPath _finderPathCountByAllocatedPaymentDetails;


    /**
     * Returns all the payment allocations where paymentIndex = &#63; and companyId =
     * &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @return the matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId)
    {
        return findByAllocatedPaymentDetails(paymentIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment allocations where paymentIndex = &#63; and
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
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end)
    {
        return findByAllocatedPaymentDetails(paymentIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment allocations where paymentIndex = &#63;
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
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return findByAllocatedPaymentDetails(paymentIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment allocations where paymentIndex = &#63;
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
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByAllocatedPaymentDetails(long paymentIndex, long companyId, int start, int end,
            OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAllocatedPaymentDetails;
                finderArgs = new Object[]{paymentIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAllocatedPaymentDetails;
            finderArgs = new Object[]{paymentIndex, companyId, start, end, orderByComparator};
        }
        List<PaymentAllocation> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentAllocation>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentAllocation paymentAllocation : list)
                {
                    if ((paymentIndex != paymentAllocation.getPaymentIndex()) || (companyId != paymentAllocation.getCompanyId()))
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
            sb.append(_SQL_SELECT_PAYMENTALLOCATION_WHERE);
            sb.append(_FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_PAYMENTINDEX_2);
            sb.append(_FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentAllocationModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(paymentIndex);
                queryPos.add(companyId);
                list = (List<PaymentAllocation>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    @Override
    public PaymentAllocation findByAllocatedPaymentDetails_First(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = fetchByAllocatedPaymentDetails_First(paymentIndex, companyId, orderByComparator);
        if (paymentAllocation != null)
        {
            return paymentAllocation;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("paymentIndex=");
        sb.append(paymentIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentAllocationException(sb.toString());
    }


    /**
     * Returns the first payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    @Override
    public PaymentAllocation fetchByAllocatedPaymentDetails_First(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        List<PaymentAllocation> list = findByAllocatedPaymentDetails(paymentIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    @Override
    public PaymentAllocation findByAllocatedPaymentDetails_Last(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = fetchByAllocatedPaymentDetails_Last(paymentIndex, companyId, orderByComparator);
        if (paymentAllocation != null)
        {
            return paymentAllocation;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("paymentIndex=");
        sb.append(paymentIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentAllocationException(sb.toString());
    }


    /**
     * Returns the last payment allocation in the ordered set where paymentIndex = &#63;
     * and companyId = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    @Override
    public PaymentAllocation fetchByAllocatedPaymentDetails_Last(long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator)
    {
        int count = countByAllocatedPaymentDetails(paymentIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentAllocation> list = findByAllocatedPaymentDetails(paymentIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment allocations before and after the current payment allocation in
     * the ordered set where paymentIndex = &#63; and companyId = &#63;.
     *
     * @param paymentAllocationIndex the primary key of the current payment allocation
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    @Override
    public PaymentAllocation[] findByAllocatedPaymentDetails_PrevAndNext(long paymentAllocationIndex, long paymentIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = findByPrimaryKey(paymentAllocationIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentAllocation[] array = new PaymentAllocationImpl[3];
            array[0] = getByAllocatedPaymentDetails_PrevAndNext(session, paymentAllocation, paymentIndex, companyId, orderByComparator, true);
            array[1] = paymentAllocation;
            array[2] = getByAllocatedPaymentDetails_PrevAndNext(session, paymentAllocation, paymentIndex, companyId, orderByComparator, false);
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


    protected PaymentAllocation getByAllocatedPaymentDetails_PrevAndNext(Session session, PaymentAllocation paymentAllocation, long paymentIndex,
            long companyId, OrderByComparator<PaymentAllocation> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTALLOCATION_WHERE);
        sb.append(_FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_PAYMENTINDEX_2);
        sb.append(_FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_COMPANYID_2);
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
            sb.append(PaymentAllocationModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(paymentIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentAllocation))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentAllocation> list = query.list();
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
     * Removes all the payment allocations where paymentIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     */
    @Override
    public void removeByAllocatedPaymentDetails(long paymentIndex, long companyId)
    {
        for (PaymentAllocation paymentAllocation : findByAllocatedPaymentDetails(paymentIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(paymentAllocation);
        }
    }


    /**
     * Returns the number of payment allocations where paymentIndex = &#63; and companyId
     * = &#63;.
     *
     * @param paymentIndex the payment index
     * @param companyId the company ID
     * @return the number of matching payment allocations
     */
    @Override
    public int countByAllocatedPaymentDetails(long paymentIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAllocatedPaymentDetails;
        Object[] finderArgs = new Object[]{paymentIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PAYMENTALLOCATION_WHERE);
            sb.append(_FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_PAYMENTINDEX_2);
            sb.append(_FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(paymentIndex);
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

    private static final String _FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_PAYMENTINDEX_2 = "paymentAllocation.paymentIndex = ? AND ";
    private static final String _FINDER_COLUMN_ALLOCATEDPAYMENTDETAILS_COMPANYID_2 = "paymentAllocation.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the payment allocations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment allocations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment allocations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByCompanyId(long companyId, int start, int end, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment allocations where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment allocations
     */
    @Override
    public List<PaymentAllocation> findByCompanyId(long companyId, int start, int end, OrderByComparator<PaymentAllocation> orderByComparator,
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
        List<PaymentAllocation> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentAllocation>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentAllocation paymentAllocation : list)
                {
                    if (companyId != paymentAllocation.getCompanyId())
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
            sb.append(_SQL_SELECT_PAYMENTALLOCATION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentAllocationModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PaymentAllocation>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    @Override
    public PaymentAllocation findByCompanyId_First(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
            throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = fetchByCompanyId_First(companyId, orderByComparator);
        if (paymentAllocation != null)
        {
            return paymentAllocation;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentAllocationException(sb.toString());
    }


    /**
     * Returns the first payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    @Override
    public PaymentAllocation fetchByCompanyId_First(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        List<PaymentAllocation> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation
     * @throws NoSuchPaymentAllocationException if a matching payment allocation could not
     *             be found
     */
    @Override
    public PaymentAllocation findByCompanyId_Last(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
            throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = fetchByCompanyId_Last(companyId, orderByComparator);
        if (paymentAllocation != null)
        {
            return paymentAllocation;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentAllocationException(sb.toString());
    }


    /**
     * Returns the last payment allocation in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment allocation, or <code>null</code> if a matching
     *         payment allocation could not be found
     */
    @Override
    public PaymentAllocation fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentAllocation> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment allocations before and after the current payment allocation in
     * the ordered set where companyId = &#63;.
     *
     * @param paymentAllocationIndex the primary key of the current payment allocation
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    @Override
    public PaymentAllocation[] findByCompanyId_PrevAndNext(long paymentAllocationIndex, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator) throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = findByPrimaryKey(paymentAllocationIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentAllocation[] array = new PaymentAllocationImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, paymentAllocation, companyId, orderByComparator, true);
            array[1] = paymentAllocation;
            array[2] = getByCompanyId_PrevAndNext(session, paymentAllocation, companyId, orderByComparator, false);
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


    protected PaymentAllocation getByCompanyId_PrevAndNext(Session session, PaymentAllocation paymentAllocation, long companyId,
            OrderByComparator<PaymentAllocation> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTALLOCATION_WHERE);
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
            sb.append(PaymentAllocationModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentAllocation))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentAllocation> list = query.list();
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
     * Removes all the payment allocations where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PaymentAllocation paymentAllocation : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(paymentAllocation);
        }
    }


    /**
     * Returns the number of payment allocations where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment allocations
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
            sb.append(_SQL_COUNT_PAYMENTALLOCATION_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "paymentAllocation.companyId = ?";


    public PaymentAllocationPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("paymentAllocationIndex", "PaymentAllocationIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("paymentIndex", "PaymentIndex");
        dbColumnNames.put("billIndex", "BillIndex");
        dbColumnNames.put("allocatedAmount", "AllocatedAmount");
        dbColumnNames.put("billDueDate", "BillDueDate");
        dbColumnNames.put("discrepancyAdjusted", "DiscrepancyAdjusted");
        dbColumnNames.put("adjustedGlCode", "AdjustedGLCode");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        setDBColumnNames(dbColumnNames);
        setModelClass(PaymentAllocation.class);
        setModelImplClass(PaymentAllocationImpl.class);
        setModelPKClass(long.class);
        setTable(PaymentAllocationTable.INSTANCE);
    }


    /**
     * Caches the payment allocation in the entity cache if it is enabled.
     *
     * @param paymentAllocation the payment allocation
     */
    @Override
    public void cacheResult(PaymentAllocation paymentAllocation)
    {
        dummyEntityCache.putResult(PaymentAllocationImpl.class, paymentAllocation.getPrimaryKey(), paymentAllocation);
    }


    /**
     * Caches the payment allocations in the entity cache if it is enabled.
     *
     * @param paymentAllocations the payment allocations
     */
    @Override
    public void cacheResult(List<PaymentAllocation> paymentAllocations)
    {
        for (PaymentAllocation paymentAllocation : paymentAllocations)
        {
            if (dummyEntityCache.getResult(PaymentAllocationImpl.class, paymentAllocation.getPrimaryKey()) == null)
            {
                cacheResult(paymentAllocation);
            }
        }
    }


    /**
     * Clears the cache for all payment allocations.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PaymentAllocationImpl.class);
        dummyFinderCache.clearCache(PaymentAllocationImpl.class);
    }


    /**
     * Clears the cache for the payment allocation.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PaymentAllocation paymentAllocation)
    {
        dummyEntityCache.removeResult(PaymentAllocationImpl.class, paymentAllocation);
    }


    @Override
    public void clearCache(List<PaymentAllocation> paymentAllocations)
    {
        for (PaymentAllocation paymentAllocation : paymentAllocations)
        {
            dummyEntityCache.removeResult(PaymentAllocationImpl.class, paymentAllocation);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PaymentAllocationImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PaymentAllocationImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new payment allocation with the primary key. Does not add the payment
     * allocation to the database.
     *
     * @param paymentAllocationIndex the primary key for the new payment allocation
     * @return the new payment allocation
     */
    @Override
    public PaymentAllocation create(long paymentAllocationIndex)
    {
        PaymentAllocation paymentAllocation = new PaymentAllocationImpl();
        paymentAllocation.setNew(true);
        paymentAllocation.setPrimaryKey(paymentAllocationIndex);
        paymentAllocation.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentAllocation;
    }


    /**
     * Removes the payment allocation with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation that was removed
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    @Override
    public PaymentAllocation remove(long paymentAllocationIndex) throws NoSuchPaymentAllocationException
    {
        return remove((Serializable) paymentAllocationIndex);
    }


    /**
     * Removes the payment allocation with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the payment allocation
     * @return the payment allocation that was removed
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    @Override
    public PaymentAllocation remove(Serializable primaryKey) throws NoSuchPaymentAllocationException
    {
        Session session = null;
        try
        {
            session = openSession();
            PaymentAllocation paymentAllocation = (PaymentAllocation) session.get(PaymentAllocationImpl.class, primaryKey);
            if (paymentAllocation == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPaymentAllocationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(paymentAllocation);
        }
        catch (NoSuchPaymentAllocationException noSuchEntityException)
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
    protected PaymentAllocation removeImpl(PaymentAllocation paymentAllocation)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(paymentAllocation))
            {
                paymentAllocation = (PaymentAllocation) session.get(PaymentAllocationImpl.class, paymentAllocation.getPrimaryKeyObj());
            }
            if (paymentAllocation != null)
            {
                session.delete(paymentAllocation);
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
        if (paymentAllocation != null)
        {
            clearCache(paymentAllocation);
        }
        return paymentAllocation;
    }


    @Override
    public PaymentAllocation updateImpl(PaymentAllocation paymentAllocation)
    {
        boolean isNew = paymentAllocation.isNew();
        if (!(paymentAllocation instanceof PaymentAllocationModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(paymentAllocation.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(paymentAllocation);
                throw new IllegalArgumentException("Implement ModelWrapper in paymentAllocation proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PaymentAllocation implementation " + paymentAllocation.getClass());
        }
        PaymentAllocationModelImpl paymentAllocationModelImpl = (PaymentAllocationModelImpl) paymentAllocation;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(paymentAllocation);
            }
            else
            {
                paymentAllocation = (PaymentAllocation) session.merge(paymentAllocation);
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
        dummyEntityCache.putResult(PaymentAllocationImpl.class, paymentAllocationModelImpl, false, true);
        if (isNew)
        {
            paymentAllocation.setNew(false);
        }
        paymentAllocation.resetOriginalValues();
        return paymentAllocation;
    }


    /**
     * Returns the payment allocation with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the payment allocation
     * @return the payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    @Override
    public PaymentAllocation findByPrimaryKey(Serializable primaryKey) throws NoSuchPaymentAllocationException
    {
        PaymentAllocation paymentAllocation = fetchByPrimaryKey(primaryKey);
        if (paymentAllocation == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPaymentAllocationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return paymentAllocation;
    }


    /**
     * Returns the payment allocation with the primary key or throws a
     * <code>NoSuchPaymentAllocationException</code> if it could not be found.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation
     * @throws NoSuchPaymentAllocationException if a payment allocation with the primary
     *             key could not be found
     */
    @Override
    public PaymentAllocation findByPrimaryKey(long paymentAllocationIndex) throws NoSuchPaymentAllocationException
    {
        return findByPrimaryKey((Serializable) paymentAllocationIndex);
    }


    /**
     * Returns the payment allocation with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param paymentAllocationIndex the primary key of the payment allocation
     * @return the payment allocation, or <code>null</code> if a payment allocation with
     *         the primary key could not be found
     */
    @Override
    public PaymentAllocation fetchByPrimaryKey(long paymentAllocationIndex)
    {
        return fetchByPrimaryKey((Serializable) paymentAllocationIndex);
    }


    /**
     * Returns all the payment allocations.
     *
     * @return the payment allocations
     */
    @Override
    public List<PaymentAllocation> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @return the range of payment allocations
     */
    @Override
    public List<PaymentAllocation> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment allocations
     */
    @Override
    public List<PaymentAllocation> findAll(int start, int end, OrderByComparator<PaymentAllocation> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment allocations.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentAllocationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment allocations
     * @param end the upper bound of the range of payment allocations (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment allocations
     */
    @Override
    public List<PaymentAllocation> findAll(int start, int end, OrderByComparator<PaymentAllocation> orderByComparator, boolean useFinderCache)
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
        List<PaymentAllocation> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentAllocation>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PAYMENTALLOCATION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PAYMENTALLOCATION;
                sql = sql.concat(PaymentAllocationModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PaymentAllocation>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the payment allocations from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PaymentAllocation paymentAllocation : findAll())
        {
            remove(paymentAllocation);
        }
    }


    /**
     * Returns the number of payment allocations.
     *
     * @return the number of payment allocations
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
                Query query = session.createQuery(_SQL_COUNT_PAYMENTALLOCATION);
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
        return "PaymentAllocationIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PAYMENTALLOCATION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PaymentAllocationModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the payment allocation persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PaymentAllocationModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByAllocatedPaymentDetails = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAllocatedPaymentDetails", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PaymentIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByAllocatedPaymentDetails = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByAllocatedPaymentDetails", new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PaymentIndex", "companyId"},
                true);
        _finderPathCountByAllocatedPaymentDetails = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAllocatedPaymentDetails",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PaymentIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(PaymentAllocationImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_PAYMENTALLOCATION = "SELECT paymentAllocation FROM PaymentAllocation paymentAllocation";
    private static final String _SQL_SELECT_PAYMENTALLOCATION_WHERE = "SELECT paymentAllocation FROM PaymentAllocation paymentAllocation WHERE ";
    private static final String _SQL_COUNT_PAYMENTALLOCATION = "SELECT COUNT(paymentAllocation) FROM PaymentAllocation paymentAllocation";
    private static final String _SQL_COUNT_PAYMENTALLOCATION_WHERE = "SELECT COUNT(paymentAllocation) FROM PaymentAllocation paymentAllocation WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "paymentAllocation.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PaymentAllocation exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PaymentAllocation exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PaymentAllocationPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"paymentAllocationIndex", "userIndex", "paymentIndex",
            "billIndex", "allocatedAmount", "billDueDate", "discrepancyAdjusted", "adjustedGlCode", "customField1", "customField2", "customField3",
            "customField4", "customField5", "customNumField1", "customNumField2", "customNumField3", "customNumField4", "customNumField5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PaymentAllocationModelArgumentsResolver implements ArgumentsResolver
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
            PaymentAllocationModelImpl paymentAllocationModelImpl = (PaymentAllocationModelImpl) baseModel;
            long columnBitmask = paymentAllocationModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(paymentAllocationModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= paymentAllocationModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(paymentAllocationModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PaymentAllocationImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PaymentAllocationTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PaymentAllocationModelImpl paymentAllocationModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = paymentAllocationModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = paymentAllocationModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}