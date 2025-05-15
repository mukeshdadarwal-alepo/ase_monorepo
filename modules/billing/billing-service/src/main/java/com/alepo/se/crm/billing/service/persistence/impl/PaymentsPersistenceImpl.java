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

import com.alepo.se.crm.billing.exception.NoSuchPaymentsException;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.model.PaymentsTable;
import com.alepo.se.crm.billing.model.impl.PaymentsImpl;
import com.alepo.se.crm.billing.model.impl.PaymentsModelImpl;
import com.alepo.se.crm.billing.service.persistence.PaymentsPersistence;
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
 * The persistence implementation for the payments service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PaymentsPersistence.class, BasePersistence.class})
public class PaymentsPersistenceImpl extends BasePersistenceImpl<Payments> implements PaymentsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>PaymentsUtil</code>
     * to access the payments persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PaymentsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByUnAllocatedAmount;
    private FinderPath _finderPathWithPaginationCountByUnAllocatedAmount;


    /**
     * Returns all the paymentses where userIndex = &#63; and unAllocatedAmount &gt; &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the matching paymentses
     */
    @Override
    public List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId)
    {
        return findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the paymentses where userIndex = &#63; and unAllocatedAmount
     * &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    @Override
    public List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end)
    {
        return findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator)
    {
        return findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByUnAllocatedAmount;
        finderArgs = new Object[]{userIndex, unAllocatedAmount, companyId, start, end, orderByComparator};
        List<Payments> list = null;
        if (useFinderCache)
        {
            list = (List<Payments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Payments payments : list)
                {
                    if ((userIndex != payments.getUserIndex()) || (unAllocatedAmount >= payments.getUnAllocatedAmount())
                            || (companyId != payments.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_USERINDEX_2);
            sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_UNALLOCATEDAMOUNT_2);
            sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(unAllocatedAmount);
                queryPos.add(companyId);
                list = (List<Payments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findByUnAllocatedAmount_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = fetchByUnAllocatedAmount_First(userIndex, unAllocatedAmount, companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", unAllocatedAmount>");
        sb.append(unAllocatedAmount);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchByUnAllocatedAmount_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        List<Payments> list = findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findByUnAllocatedAmount_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = fetchByUnAllocatedAmount_Last(userIndex, unAllocatedAmount, companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", unAllocatedAmount>");
        sb.append(unAllocatedAmount);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchByUnAllocatedAmount_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        int count = countByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Payments> list = findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where userIndex = &#63; and unAllocatedAmount &gt; &#63; and companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments[] findByUnAllocatedAmount_PrevAndNext(long paymentNumber, long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = findByPrimaryKey(paymentNumber);
        Session session = null;
        try
        {
            session = openSession();
            Payments[] array = new PaymentsImpl[3];
            array[0] = getByUnAllocatedAmount_PrevAndNext(session, payments, userIndex, unAllocatedAmount, companyId, orderByComparator, true);
            array[1] = payments;
            array[2] = getByUnAllocatedAmount_PrevAndNext(session, payments, userIndex, unAllocatedAmount, companyId, orderByComparator, false);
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


    protected Payments getByUnAllocatedAmount_PrevAndNext(Session session, Payments payments, long userIndex, double unAllocatedAmount,
            long companyId, OrderByComparator<Payments> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_PAYMENTS_WHERE);
        sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_USERINDEX_2);
        sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_UNALLOCATEDAMOUNT_2);
        sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_COMPANYID_2);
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
            sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(unAllocatedAmount);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(payments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Payments> list = query.list();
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
     * Removes all the paymentses where userIndex = &#63; and unAllocatedAmount &gt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     */
    @Override
    public void removeByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId)
    {
        for (Payments payments : findByUnAllocatedAmount(userIndex, unAllocatedAmount, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(payments);
        }
    }


    /**
     * Returns the number of paymentses where userIndex = &#63; and unAllocatedAmount &gt;
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    @Override
    public int countByUnAllocatedAmount(long userIndex, double unAllocatedAmount, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByUnAllocatedAmount;
        Object[] finderArgs = new Object[]{userIndex, unAllocatedAmount, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_USERINDEX_2);
            sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_UNALLOCATEDAMOUNT_2);
            sb.append(_FINDER_COLUMN_UNALLOCATEDAMOUNT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(unAllocatedAmount);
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

    private static final String _FINDER_COLUMN_UNALLOCATEDAMOUNT_USERINDEX_2 = "payments.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_UNALLOCATEDAMOUNT_UNALLOCATEDAMOUNT_2 = "payments.unAllocatedAmount > ? AND ";
    private static final String _FINDER_COLUMN_UNALLOCATEDAMOUNT_COMPANYID_2 = "payments.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBydebitedPayment;
    private FinderPath _finderPathWithPaginationCountBydebitedPayment;


    /**
     * Returns all the paymentses where userIndex = &#63; and unAllocatedAmount &lt; &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the matching paymentses
     */
    @Override
    public List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId)
    {
        return findBydebitedPayment(userIndex, unAllocatedAmount, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the paymentses where userIndex = &#63; and unAllocatedAmount
     * &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    @Override
    public List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end)
    {
        return findBydebitedPayment(userIndex, unAllocatedAmount, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator)
    {
        return findBydebitedPayment(userIndex, unAllocatedAmount, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the paymentses where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBydebitedPayment;
        finderArgs = new Object[]{userIndex, unAllocatedAmount, companyId, start, end, orderByComparator};
        List<Payments> list = null;
        if (useFinderCache)
        {
            list = (List<Payments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Payments payments : list)
                {
                    if ((userIndex != payments.getUserIndex()) || (unAllocatedAmount <= payments.getUnAllocatedAmount())
                            || (companyId != payments.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_USERINDEX_2);
            sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_UNALLOCATEDAMOUNT_2);
            sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(unAllocatedAmount);
                queryPos.add(companyId);
                list = (List<Payments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findBydebitedPayment_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = fetchBydebitedPayment_First(userIndex, unAllocatedAmount, companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", unAllocatedAmount<");
        sb.append(unAllocatedAmount);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the first payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchBydebitedPayment_First(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        List<Payments> list = findBydebitedPayment(userIndex, unAllocatedAmount, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findBydebitedPayment_Last(long userIndex, double unAllocatedAmount, long companyId, OrderByComparator<Payments> orderByComparator)
            throws NoSuchPaymentsException
    {
        Payments payments = fetchBydebitedPayment_Last(userIndex, unAllocatedAmount, companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", unAllocatedAmount<");
        sb.append(unAllocatedAmount);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the last payments in the ordered set where userIndex = &#63; and
     * unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchBydebitedPayment_Last(long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator)
    {
        int count = countBydebitedPayment(userIndex, unAllocatedAmount, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Payments> list = findBydebitedPayment(userIndex, unAllocatedAmount, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where userIndex = &#63; and unAllocatedAmount &lt; &#63; and companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments[] findBydebitedPayment_PrevAndNext(long paymentNumber, long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = findByPrimaryKey(paymentNumber);
        Session session = null;
        try
        {
            session = openSession();
            Payments[] array = new PaymentsImpl[3];
            array[0] = getBydebitedPayment_PrevAndNext(session, payments, userIndex, unAllocatedAmount, companyId, orderByComparator, true);
            array[1] = payments;
            array[2] = getBydebitedPayment_PrevAndNext(session, payments, userIndex, unAllocatedAmount, companyId, orderByComparator, false);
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


    protected Payments getBydebitedPayment_PrevAndNext(Session session, Payments payments, long userIndex, double unAllocatedAmount, long companyId,
            OrderByComparator<Payments> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_PAYMENTS_WHERE);
        sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_USERINDEX_2);
        sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_UNALLOCATEDAMOUNT_2);
        sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_COMPANYID_2);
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
            sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(unAllocatedAmount);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(payments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Payments> list = query.list();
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
     * Removes all the paymentses where userIndex = &#63; and unAllocatedAmount &lt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     */
    @Override
    public void removeBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId)
    {
        for (Payments payments : findBydebitedPayment(userIndex, unAllocatedAmount, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(payments);
        }
    }


    /**
     * Returns the number of paymentses where userIndex = &#63; and unAllocatedAmount &lt;
     * &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unAllocatedAmount the un allocated amount
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    @Override
    public int countBydebitedPayment(long userIndex, double unAllocatedAmount, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountBydebitedPayment;
        Object[] finderArgs = new Object[]{userIndex, unAllocatedAmount, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_USERINDEX_2);
            sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_UNALLOCATEDAMOUNT_2);
            sb.append(_FINDER_COLUMN_DEBITEDPAYMENT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(unAllocatedAmount);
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

    private static final String _FINDER_COLUMN_DEBITEDPAYMENT_USERINDEX_2 = "payments.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_DEBITEDPAYMENT_UNALLOCATEDAMOUNT_2 = "payments.unAllocatedAmount < ? AND ";
    private static final String _FINDER_COLUMN_DEBITEDPAYMENT_COMPANYID_2 = "payments.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByReversalPaymentsList;
    private FinderPath _finderPathWithoutPaginationFindByReversalPaymentsList;
    private FinderPath _finderPathCountByReversalPaymentsList;


    /**
     * Returns all the paymentses where reversalPaymentNumber = &#63; and companyId =
     * &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @return the matching paymentses
     */
    @Override
    public List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId)
    {
        return findByReversalPaymentsList(reversalPaymentNumber, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the paymentses where reversalPaymentNumber = &#63; and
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
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    @Override
    public List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end)
    {
        return findByReversalPaymentsList(reversalPaymentNumber, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the paymentses where reversalPaymentNumber = &#63;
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
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator)
    {
        return findByReversalPaymentsList(reversalPaymentNumber, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the paymentses where reversalPaymentNumber = &#63;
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
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findByReversalPaymentsList(long reversalPaymentNumber, long companyId, int start, int end,
            OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByReversalPaymentsList;
                finderArgs = new Object[]{reversalPaymentNumber, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByReversalPaymentsList;
            finderArgs = new Object[]{reversalPaymentNumber, companyId, start, end, orderByComparator};
        }
        List<Payments> list = null;
        if (useFinderCache)
        {
            list = (List<Payments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Payments payments : list)
                {
                    if ((reversalPaymentNumber != payments.getReversalPaymentNumber()) || (companyId != payments.getCompanyId()))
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
            sb.append(_SQL_SELECT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_REVERSALPAYMENTSLIST_REVERSALPAYMENTNUMBER_2);
            sb.append(_FINDER_COLUMN_REVERSALPAYMENTSLIST_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(reversalPaymentNumber);
                queryPos.add(companyId);
                list = (List<Payments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findByReversalPaymentsList_First(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
            throws NoSuchPaymentsException
    {
        Payments payments = fetchByReversalPaymentsList_First(reversalPaymentNumber, companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("reversalPaymentNumber=");
        sb.append(reversalPaymentNumber);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the first payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchByReversalPaymentsList_First(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
    {
        List<Payments> list = findByReversalPaymentsList(reversalPaymentNumber, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findByReversalPaymentsList_Last(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
            throws NoSuchPaymentsException
    {
        Payments payments = fetchByReversalPaymentsList_Last(reversalPaymentNumber, companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("reversalPaymentNumber=");
        sb.append(reversalPaymentNumber);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the last payments in the ordered set where reversalPaymentNumber = &#63;
     * and companyId = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchByReversalPaymentsList_Last(long reversalPaymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
    {
        int count = countByReversalPaymentsList(reversalPaymentNumber, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Payments> list = findByReversalPaymentsList(reversalPaymentNumber, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where reversalPaymentNumber = &#63; and companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments[] findByReversalPaymentsList_PrevAndNext(long paymentNumber, long reversalPaymentNumber, long companyId,
            OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = findByPrimaryKey(paymentNumber);
        Session session = null;
        try
        {
            session = openSession();
            Payments[] array = new PaymentsImpl[3];
            array[0] = getByReversalPaymentsList_PrevAndNext(session, payments, reversalPaymentNumber, companyId, orderByComparator, true);
            array[1] = payments;
            array[2] = getByReversalPaymentsList_PrevAndNext(session, payments, reversalPaymentNumber, companyId, orderByComparator, false);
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


    protected Payments getByReversalPaymentsList_PrevAndNext(Session session, Payments payments, long reversalPaymentNumber, long companyId,
            OrderByComparator<Payments> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTS_WHERE);
        sb.append(_FINDER_COLUMN_REVERSALPAYMENTSLIST_REVERSALPAYMENTNUMBER_2);
        sb.append(_FINDER_COLUMN_REVERSALPAYMENTSLIST_COMPANYID_2);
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
            sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(reversalPaymentNumber);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(payments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Payments> list = query.list();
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
     * Removes all the paymentses where reversalPaymentNumber = &#63; and companyId =
     * &#63; from the database.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     */
    @Override
    public void removeByReversalPaymentsList(long reversalPaymentNumber, long companyId)
    {
        for (Payments payments : findByReversalPaymentsList(reversalPaymentNumber, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(payments);
        }
    }


    /**
     * Returns the number of paymentses where reversalPaymentNumber = &#63; and companyId
     * = &#63;.
     *
     * @param reversalPaymentNumber the reversal payment number
     * @param companyId the company ID
     * @return the number of matching paymentses
     */
    @Override
    public int countByReversalPaymentsList(long reversalPaymentNumber, long companyId)
    {
        FinderPath finderPath = _finderPathCountByReversalPaymentsList;
        Object[] finderArgs = new Object[]{reversalPaymentNumber, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_REVERSALPAYMENTSLIST_REVERSALPAYMENTNUMBER_2);
            sb.append(_FINDER_COLUMN_REVERSALPAYMENTSLIST_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(reversalPaymentNumber);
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

    private static final String _FINDER_COLUMN_REVERSALPAYMENTSLIST_REVERSALPAYMENTNUMBER_2 = "payments.reversalPaymentNumber = ? AND ";
    private static final String _FINDER_COLUMN_REVERSALPAYMENTSLIST_COMPANYID_2 = "payments.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the paymentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching paymentses
     */
    @Override
    public List<Payments> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the paymentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of matching paymentses
     */
    @Override
    public List<Payments> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the paymentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findByCompanyId(long companyId, int start, int end, OrderByComparator<Payments> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the paymentses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching paymentses
     */
    @Override
    public List<Payments> findByCompanyId(long companyId, int start, int end, OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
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
        List<Payments> list = null;
        if (useFinderCache)
        {
            list = (List<Payments>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Payments payments : list)
                {
                    if (companyId != payments.getCompanyId())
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
            sb.append(_SQL_SELECT_PAYMENTS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Payments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findByCompanyId_First(long companyId, OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = fetchByCompanyId_First(companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the first payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchByCompanyId_First(long companyId, OrderByComparator<Payments> orderByComparator)
    {
        List<Payments> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments
     * @throws NoSuchPaymentsException if a matching payments could not be found
     */
    @Override
    public Payments findByCompanyId_Last(long companyId, OrderByComparator<Payments> orderByComparator) throws NoSuchPaymentsException
    {
        Payments payments = fetchByCompanyId_Last(companyId, orderByComparator);
        if (payments != null)
        {
            return payments;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentsException(sb.toString());
    }


    /**
     * Returns the last payments in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payments, or <code>null</code> if a matching payments
     *         could not be found
     */
    @Override
    public Payments fetchByCompanyId_Last(long companyId, OrderByComparator<Payments> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Payments> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the paymentses before and after the current payments in the ordered set
     * where companyId = &#63;.
     *
     * @param paymentNumber the primary key of the current payments
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments[] findByCompanyId_PrevAndNext(long paymentNumber, long companyId, OrderByComparator<Payments> orderByComparator)
            throws NoSuchPaymentsException
    {
        Payments payments = findByPrimaryKey(paymentNumber);
        Session session = null;
        try
        {
            session = openSession();
            Payments[] array = new PaymentsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, payments, companyId, orderByComparator, true);
            array[1] = payments;
            array[2] = getByCompanyId_PrevAndNext(session, payments, companyId, orderByComparator, false);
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


    protected Payments getByCompanyId_PrevAndNext(Session session, Payments payments, long companyId, OrderByComparator<Payments> orderByComparator,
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
        sb.append(_SQL_SELECT_PAYMENTS_WHERE);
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
            sb.append(PaymentsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(payments))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Payments> list = query.list();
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
     * Removes all the paymentses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Payments payments : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(payments);
        }
    }


    /**
     * Returns the number of paymentses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching paymentses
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
            sb.append(_SQL_COUNT_PAYMENTS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "payments.companyId = ?";


    public PaymentsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("paymentNumber", "PaymentNumber");
        dbColumnNames.put("paymentMethod", "PaymentMethod");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("amount", "Amount");
        dbColumnNames.put("remark", "Remark");
        dbColumnNames.put("exported1", "Exported1");
        dbColumnNames.put("prepayCardId", "PrepayCardId");
        dbColumnNames.put("paymentId", "PaymentId");
        dbColumnNames.put("paymentReceiver", "PaymentReceiver");
        dbColumnNames.put("paymentCurrency", "PaymentCurrency");
        dbColumnNames.put("paymentAmount", "PaymentAmount");
        dbColumnNames.put("paymentCurrencyRate", "PaymentCurrencyRate");
        dbColumnNames.put("paymentInfo1", "PaymentInfo1");
        dbColumnNames.put("paymentInfo2", "PaymentInfo2");
        dbColumnNames.put("paymentInfo3", "PaymentInfo3");
        dbColumnNames.put("paymentInfo4", "PaymentInfo4");
        dbColumnNames.put("paymentInfo5", "PaymentInfo5");
        dbColumnNames.put("paymentInfo6", "PaymentInfo6");
        dbColumnNames.put("paymentInfo7", "PaymentInfo7");
        dbColumnNames.put("paymentInfo8", "PaymentInfo8");
        dbColumnNames.put("paymentInfo9", "PaymentInfo9");
        dbColumnNames.put("paymentInfo10", "PaymentInfo10");
        dbColumnNames.put("transactionFee", "Transactionfee");
        dbColumnNames.put("unAllocatedAmount", "UnAllocatedAmount");
        dbColumnNames.put("reversalPaymentNumber", "ReversalPaymentNumber");
        setDBColumnNames(dbColumnNames);
        setModelClass(Payments.class);
        setModelImplClass(PaymentsImpl.class);
        setModelPKClass(long.class);
        setTable(PaymentsTable.INSTANCE);
    }


    /**
     * Caches the payments in the entity cache if it is enabled.
     *
     * @param payments the payments
     */
    @Override
    public void cacheResult(Payments payments)
    {
        dummyEntityCache.putResult(PaymentsImpl.class, payments.getPrimaryKey(), payments);
    }


    /**
     * Caches the paymentses in the entity cache if it is enabled.
     *
     * @param paymentses the paymentses
     */
    @Override
    public void cacheResult(List<Payments> paymentses)
    {
        for (Payments payments : paymentses)
        {
            if (dummyEntityCache.getResult(PaymentsImpl.class, payments.getPrimaryKey()) == null)
            {
                cacheResult(payments);
            }
        }
    }


    /**
     * Clears the cache for all paymentses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(PaymentsImpl.class);
        dummyFinderCache.clearCache(PaymentsImpl.class);
    }


    /**
     * Clears the cache for the payments.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Payments payments)
    {
        dummyEntityCache.removeResult(PaymentsImpl.class, payments);
    }


    @Override
    public void clearCache(List<Payments> paymentses)
    {
        for (Payments payments : paymentses)
        {
            dummyEntityCache.removeResult(PaymentsImpl.class, payments);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(PaymentsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(PaymentsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new payments with the primary key. Does not add the payments to the
     * database.
     *
     * @param paymentNumber the primary key for the new payments
     * @return the new payments
     */
    @Override
    public Payments create(long paymentNumber)
    {
        Payments payments = new PaymentsImpl();
        payments.setNew(true);
        payments.setPrimaryKey(paymentNumber);
        payments.setCompanyId(CompanyThreadLocal.getCompanyId());
        return payments;
    }


    /**
     * Removes the payments with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments that was removed
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments remove(long paymentNumber) throws NoSuchPaymentsException
    {
        return remove((Serializable) paymentNumber);
    }


    /**
     * Removes the payments with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the payments
     * @return the payments that was removed
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments remove(Serializable primaryKey) throws NoSuchPaymentsException
    {
        Session session = null;
        try
        {
            session = openSession();
            Payments payments = (Payments) session.get(PaymentsImpl.class, primaryKey);
            if (payments == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPaymentsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(payments);
        }
        catch (NoSuchPaymentsException noSuchEntityException)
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
    protected Payments removeImpl(Payments payments)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(payments))
            {
                payments = (Payments) session.get(PaymentsImpl.class, payments.getPrimaryKeyObj());
            }
            if (payments != null)
            {
                session.delete(payments);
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
        if (payments != null)
        {
            clearCache(payments);
        }
        return payments;
    }


    @Override
    public Payments updateImpl(Payments payments)
    {
        boolean isNew = payments.isNew();
        if (!(payments instanceof PaymentsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(payments.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(payments);
                throw new IllegalArgumentException("Implement ModelWrapper in payments proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Payments implementation " + payments.getClass());
        }
        PaymentsModelImpl paymentsModelImpl = (PaymentsModelImpl) payments;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(payments);
            }
            else
            {
                payments = (Payments) session.merge(payments);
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
        dummyEntityCache.putResult(PaymentsImpl.class, paymentsModelImpl, false, true);
        if (isNew)
        {
            payments.setNew(false);
        }
        payments.resetOriginalValues();
        return payments;
    }


    /**
     * Returns the payments with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the payments
     * @return the payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments findByPrimaryKey(Serializable primaryKey) throws NoSuchPaymentsException
    {
        Payments payments = fetchByPrimaryKey(primaryKey);
        if (payments == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPaymentsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return payments;
    }


    /**
     * Returns the payments with the primary key or throws a
     * <code>NoSuchPaymentsException</code> if it could not be found.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments
     * @throws NoSuchPaymentsException if a payments with the primary key could not be
     *             found
     */
    @Override
    public Payments findByPrimaryKey(long paymentNumber) throws NoSuchPaymentsException
    {
        return findByPrimaryKey((Serializable) paymentNumber);
    }


    /**
     * Returns the payments with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param paymentNumber the primary key of the payments
     * @return the payments, or <code>null</code> if a payments with the primary key could
     *         not be found
     */
    @Override
    public Payments fetchByPrimaryKey(long paymentNumber)
    {
        return fetchByPrimaryKey((Serializable) paymentNumber);
    }


    /**
     * Returns all the paymentses.
     *
     * @return the paymentses
     */
    @Override
    public List<Payments> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the paymentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @return the range of paymentses
     */
    @Override
    public List<Payments> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the paymentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of paymentses
     */
    @Override
    public List<Payments> findAll(int start, int end, OrderByComparator<Payments> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the paymentses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PaymentsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of paymentses
     * @param end the upper bound of the range of paymentses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of paymentses
     */
    @Override
    public List<Payments> findAll(int start, int end, OrderByComparator<Payments> orderByComparator, boolean useFinderCache)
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
        List<Payments> list = null;
        if (useFinderCache)
        {
            list = (List<Payments>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PAYMENTS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PAYMENTS;
                sql = sql.concat(PaymentsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Payments>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the paymentses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Payments payments : findAll())
        {
            remove(payments);
        }
    }


    /**
     * Returns the number of paymentses.
     *
     * @return the number of paymentses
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
                Query query = session.createQuery(_SQL_COUNT_PAYMENTS);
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
        return "PaymentNumber";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PAYMENTS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PaymentsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the payments persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PaymentsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByUnAllocatedAmount = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUnAllocatedAmount", new String[]{Long.class.getName(), Double.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "UnAllocatedAmount", "companyId"}, true);
        _finderPathWithPaginationCountByUnAllocatedAmount = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByUnAllocatedAmount",
                new String[]{Long.class.getName(), Double.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "UnAllocatedAmount", "companyId"}, false);
        _finderPathWithPaginationFindBydebitedPayment = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBydebitedPayment", new String[]{Long.class.getName(), Double.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "UnAllocatedAmount", "companyId"}, true);
        _finderPathWithPaginationCountBydebitedPayment = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countBydebitedPayment",
                new String[]{Long.class.getName(), Double.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "UnAllocatedAmount", "companyId"}, false);
        _finderPathWithPaginationFindByReversalPaymentsList = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByReversalPaymentsList", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ReversalPaymentNumber", "companyId"}, true);
        _finderPathWithoutPaginationFindByReversalPaymentsList = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByReversalPaymentsList", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"ReversalPaymentNumber", "companyId"}, true);
        _finderPathCountByReversalPaymentsList = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByReversalPaymentsList",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ReversalPaymentNumber", "companyId"}, false);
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
        dummyEntityCache.removeCache(PaymentsImpl.class.getName());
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
    private static final String _SQL_SELECT_PAYMENTS = "SELECT payments FROM Payments payments";
    private static final String _SQL_SELECT_PAYMENTS_WHERE = "SELECT payments FROM Payments payments WHERE ";
    private static final String _SQL_COUNT_PAYMENTS = "SELECT COUNT(payments) FROM Payments payments";
    private static final String _SQL_COUNT_PAYMENTS_WHERE = "SELECT COUNT(payments) FROM Payments payments WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "payments.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Payments exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Payments exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PaymentsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"paymentNumber", "paymentMethod", "createDate", "userIndex",
            "amount", "remark", "exported1", "prepayCardId", "paymentId", "paymentReceiver", "paymentCurrency", "paymentAmount",
            "paymentCurrencyRate", "paymentInfo1", "paymentInfo2", "paymentInfo3", "paymentInfo4", "paymentInfo5", "paymentInfo6", "paymentInfo7",
            "paymentInfo8", "paymentInfo9", "paymentInfo10", "transactionFee", "unAllocatedAmount", "reversalPaymentNumber"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PaymentsModelArgumentsResolver implements ArgumentsResolver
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
            PaymentsModelImpl paymentsModelImpl = (PaymentsModelImpl) baseModel;
            long columnBitmask = paymentsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(paymentsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= paymentsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(paymentsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PaymentsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PaymentsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PaymentsModelImpl paymentsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = paymentsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = paymentsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}