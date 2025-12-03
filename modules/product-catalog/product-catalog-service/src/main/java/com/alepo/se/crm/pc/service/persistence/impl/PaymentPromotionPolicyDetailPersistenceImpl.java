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

import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyDetailException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetailTable;
import com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailImpl;
import com.alepo.se.crm.pc.model.impl.PaymentPromotionPolicyDetailModelImpl;
import com.alepo.se.crm.pc.service.persistence.PaymentPromotionPolicyDetailPersistence;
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
 * The persistence implementation for the payment promotion policy detail service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PaymentPromotionPolicyDetailPersistence.class, BasePersistence.class})
public class PaymentPromotionPolicyDetailPersistenceImpl extends BasePersistenceImpl<PaymentPromotionPolicyDetail>
        implements
            PaymentPromotionPolicyDetailPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PaymentPromotionPolicyDetailUtil</code> to access the payment promotion
     * policy detail persistence. Modify <code>service.xml</code> and rerun ServiceBuilder
     * to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PaymentPromotionPolicyDetailImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPromotionIndex;
    private FinderPath _finderPathWithoutPaginationFindByPromotionIndex;
    private FinderPath _finderPathCountByPromotionIndex;


    /**
     * Returns all the payment promotion policy details where promotionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId)
    {
        return findByPromotionIndex(promotionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment promotion policy details where promotionIndex =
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end)
    {
        return findByPromotionIndex(promotionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
     * promotionIndex = &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return findByPromotionIndex(promotionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
     * promotionIndex = &#63; and companyId = &#63;.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByPromotionIndex(long promotionIndex, long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPromotionIndex;
                finderArgs = new Object[]{promotionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPromotionIndex;
            finderArgs = new Object[]{promotionIndex, companyId, start, end, orderByComparator};
        }
        List<PaymentPromotionPolicyDetail> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentPromotionPolicyDetail>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : list)
                {
                    if ((promotionIndex != paymentPromotionPolicyDetail.getPromotionIndex())
                            || (companyId != paymentPromotionPolicyDetail.getCompanyId()))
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
            sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_PROMOTIONINDEX_PROMOTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PROMOTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentPromotionPolicyDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(promotionIndex);
                queryPos.add(companyId);
                list = (List<PaymentPromotionPolicyDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByPromotionIndex_First(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator) throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = fetchByPromotionIndex_First(promotionIndex, companyId, orderByComparator);
        if (paymentPromotionPolicyDetail != null)
        {
            return paymentPromotionPolicyDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("promotionIndex=");
        sb.append(promotionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentPromotionPolicyDetailException(sb.toString());
    }


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByPromotionIndex_First(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        List<PaymentPromotionPolicyDetail> list = findByPromotionIndex(promotionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByPromotionIndex_Last(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator) throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = fetchByPromotionIndex_Last(promotionIndex, companyId, orderByComparator);
        if (paymentPromotionPolicyDetail != null)
        {
            return paymentPromotionPolicyDetail;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("promotionIndex=");
        sb.append(promotionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentPromotionPolicyDetailException(sb.toString());
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where
     * promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByPromotionIndex_Last(long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        int count = countByPromotionIndex(promotionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentPromotionPolicyDetail> list = findByPromotionIndex(promotionIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment promotion policy details before and after the current payment
     * promotion policy detail in the ordered set where promotionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param promotionDetailIndex the primary key of the current payment promotion policy
     *            detail
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail[] findByPromotionIndex_PrevAndNext(long promotionDetailIndex, long promotionIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator) throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = findByPrimaryKey(promotionDetailIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentPromotionPolicyDetail[] array = new PaymentPromotionPolicyDetailImpl[3];
            array[0] = getByPromotionIndex_PrevAndNext(session, paymentPromotionPolicyDetail, promotionIndex, companyId, orderByComparator, true);
            array[1] = paymentPromotionPolicyDetail;
            array[2] = getByPromotionIndex_PrevAndNext(session, paymentPromotionPolicyDetail, promotionIndex, companyId, orderByComparator, false);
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


    protected PaymentPromotionPolicyDetail getByPromotionIndex_PrevAndNext(Session session, PaymentPromotionPolicyDetail paymentPromotionPolicyDetail,
            long promotionIndex, long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
        sb.append(_FINDER_COLUMN_PROMOTIONINDEX_PROMOTIONINDEX_2);
        sb.append(_FINDER_COLUMN_PROMOTIONINDEX_COMPANYID_2);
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
            sb.append(PaymentPromotionPolicyDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(promotionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentPromotionPolicyDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentPromotionPolicyDetail> list = query.list();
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
     * Removes all the payment promotion policy details where promotionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     */
    @Override
    public void removeByPromotionIndex(long promotionIndex, long companyId)
    {
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : findByPromotionIndex(promotionIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(paymentPromotionPolicyDetail);
        }
    }


    /**
     * Returns the number of payment promotion policy details where promotionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    @Override
    public int countByPromotionIndex(long promotionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPromotionIndex;
        Object[] finderArgs = new Object[]{promotionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_PROMOTIONINDEX_PROMOTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PROMOTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(promotionIndex);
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

    private static final String _FINDER_COLUMN_PROMOTIONINDEX_PROMOTIONINDEX_2 = "paymentPromotionPolicyDetail.promotionIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROMOTIONINDEX_COMPANYID_2 = "paymentPromotionPolicyDetail.companyId = ?";
    private FinderPath _finderPathFetchByPromotionAndDetail;
    private FinderPath _finderPathCountByPromotionAndDetail;


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchPaymentPromotionPolicyDetailException</code> if it could not be found.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
            throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = fetchByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId);
        if (paymentPromotionPolicyDetail == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("promotionDetailIndex=");
            sb.append(promotionDetailIndex);
            sb.append(", promotionIndex=");
            sb.append(promotionIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPaymentPromotionPolicyDetailException(sb.toString());
        }
        return paymentPromotionPolicyDetail;
    }


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the matching payment promotion policy detail, or <code>null</code> if a
     *         matching payment promotion policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
    {
        return fetchByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId, true);
    }


    /**
     * Returns the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching payment promotion policy detail, or <code>null</code> if a
     *         matching payment promotion policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{promotionDetailIndex, promotionIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByPromotionAndDetail, finderArgs);
        }
        if (result instanceof PaymentPromotionPolicyDetail)
        {
            PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = (PaymentPromotionPolicyDetail) result;
            if ((promotionDetailIndex != paymentPromotionPolicyDetail.getPromotionDetailIndex())
                    || (promotionIndex != paymentPromotionPolicyDetail.getPromotionIndex())
                    || (companyId != paymentPromotionPolicyDetail.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_PROMOTIONANDDETAIL_PROMOTIONDETAILINDEX_2);
            sb.append(_FINDER_COLUMN_PROMOTIONANDDETAIL_PROMOTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PROMOTIONANDDETAIL_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(promotionDetailIndex);
                queryPos.add(promotionIndex);
                queryPos.add(companyId);
                List<PaymentPromotionPolicyDetail> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByPromotionAndDetail, finderArgs, list);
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
                                finderArgs = new Object[]{promotionDetailIndex, promotionIndex, companyId};
                            }
                            _log.warn(
                                    "PaymentPromotionPolicyDetailPersistenceImpl.fetchByPromotionAndDetail(long, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = list.get(0);
                    result = paymentPromotionPolicyDetail;
                    cacheResult(paymentPromotionPolicyDetail);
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
            return (PaymentPromotionPolicyDetail) result;
        }
    }


    /**
     * Removes the payment promotion policy detail where promotionDetailIndex = &#63; and
     * promotionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the payment promotion policy detail that was removed
     */
    @Override
    public PaymentPromotionPolicyDetail removeByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
            throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = findByPromotionAndDetail(promotionDetailIndex, promotionIndex, companyId);
        return remove(paymentPromotionPolicyDetail);
    }


    /**
     * Returns the number of payment promotion policy details where promotionDetailIndex =
     * &#63; and promotionIndex = &#63; and companyId = &#63;.
     *
     * @param promotionDetailIndex the promotion detail index
     * @param promotionIndex the promotion index
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
     */
    @Override
    public int countByPromotionAndDetail(long promotionDetailIndex, long promotionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPromotionAndDetail;
        Object[] finderArgs = new Object[]{promotionDetailIndex, promotionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_PROMOTIONANDDETAIL_PROMOTIONDETAILINDEX_2);
            sb.append(_FINDER_COLUMN_PROMOTIONANDDETAIL_PROMOTIONINDEX_2);
            sb.append(_FINDER_COLUMN_PROMOTIONANDDETAIL_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(promotionDetailIndex);
                queryPos.add(promotionIndex);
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

    private static final String _FINDER_COLUMN_PROMOTIONANDDETAIL_PROMOTIONDETAILINDEX_2 = "paymentPromotionPolicyDetail.promotionDetailIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROMOTIONANDDETAIL_PROMOTIONINDEX_2 = "paymentPromotionPolicyDetail.promotionIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROMOTIONANDDETAIL_COMPANYID_2 = "paymentPromotionPolicyDetail.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the payment promotion policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment promotion policy details where companyId =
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details where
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
     * include the default ORDER BY logic from
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean useFinderCache)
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
        List<PaymentPromotionPolicyDetail> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentPromotionPolicyDetail>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : list)
                {
                    if (companyId != paymentPromotionPolicyDetail.getCompanyId())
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
            sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PaymentPromotionPolicyDetailModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PaymentPromotionPolicyDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first payment promotion policy detail in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByCompanyId_First(long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = fetchByCompanyId_First(companyId, orderByComparator);
        if (paymentPromotionPolicyDetail != null)
        {
            return paymentPromotionPolicyDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentPromotionPolicyDetailException(sb.toString());
    }


    /**
     * Returns the first payment promotion policy detail in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByCompanyId_First(long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        List<PaymentPromotionPolicyDetail> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a matching payment promotion
     *             policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
            throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = fetchByCompanyId_Last(companyId, orderByComparator);
        if (paymentPromotionPolicyDetail != null)
        {
            return paymentPromotionPolicyDetail;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPaymentPromotionPolicyDetailException(sb.toString());
    }


    /**
     * Returns the last payment promotion policy detail in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching payment promotion policy detail, or <code>null</code> if
     *         a matching payment promotion policy detail could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByCompanyId_Last(long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PaymentPromotionPolicyDetail> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the payment promotion policy details before and after the current payment
     * promotion policy detail in the ordered set where companyId = &#63;.
     *
     * @param promotionDetailIndex the primary key of the current payment promotion policy
     *            detail
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail[] findByCompanyId_PrevAndNext(long promotionDetailIndex, long companyId,
            OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator) throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = findByPrimaryKey(promotionDetailIndex);
        Session session = null;
        try
        {
            session = openSession();
            PaymentPromotionPolicyDetail[] array = new PaymentPromotionPolicyDetailImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, paymentPromotionPolicyDetail, companyId, orderByComparator, true);
            array[1] = paymentPromotionPolicyDetail;
            array[2] = getByCompanyId_PrevAndNext(session, paymentPromotionPolicyDetail, companyId, orderByComparator, false);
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


    protected PaymentPromotionPolicyDetail getByCompanyId_PrevAndNext(Session session, PaymentPromotionPolicyDetail paymentPromotionPolicyDetail,
            long companyId, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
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
            sb.append(PaymentPromotionPolicyDetailModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(paymentPromotionPolicyDetail))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PaymentPromotionPolicyDetail> list = query.list();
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
     * Removes all the payment promotion policy details where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(paymentPromotionPolicyDetail);
        }
    }


    /**
     * Returns the number of payment promotion policy details where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching payment promotion policy details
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
            sb.append(_SQL_COUNT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "paymentPromotionPolicyDetail.companyId = ?";


    public PaymentPromotionPolicyDetailPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("promotionDetailIndex", "PromotionDetailIndex");
        dbColumnNames.put("promotionIndex", "PromotionIndex");
        dbColumnNames.put("minAmount", "MinAmount");
        dbColumnNames.put("maxAmount", "MaxAmount");
        dbColumnNames.put("cashback", "Cashback");
        dbColumnNames.put("cashbackType", "CashbackType");
        dbColumnNames.put("rewardPoints", "RewardPoints");
        setDBColumnNames(dbColumnNames);
        setModelClass(PaymentPromotionPolicyDetail.class);
        setModelImplClass(PaymentPromotionPolicyDetailImpl.class);
        setModelPKClass(long.class);
        setTable(PaymentPromotionPolicyDetailTable.INSTANCE);
    }


    /**
     * Caches the payment promotion policy detail in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicyDetail the payment promotion policy detail
     */
    @Override
    public void cacheResult(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        entityCache.putResult(PaymentPromotionPolicyDetailImpl.class, paymentPromotionPolicyDetail.getPrimaryKey(), paymentPromotionPolicyDetail);
        finderCache
                .putResult(
                        _finderPathFetchByPromotionAndDetail, new Object[]{paymentPromotionPolicyDetail.getPromotionDetailIndex(),
                                paymentPromotionPolicyDetail.getPromotionIndex(), paymentPromotionPolicyDetail.getCompanyId()},
                        paymentPromotionPolicyDetail);
    }


    /**
     * Caches the payment promotion policy details in the entity cache if it is enabled.
     *
     * @param paymentPromotionPolicyDetails the payment promotion policy details
     */
    @Override
    public void cacheResult(List<PaymentPromotionPolicyDetail> paymentPromotionPolicyDetails)
    {
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : paymentPromotionPolicyDetails)
        {
            if (entityCache.getResult(PaymentPromotionPolicyDetailImpl.class, paymentPromotionPolicyDetail.getPrimaryKey()) == null)
            {
                cacheResult(paymentPromotionPolicyDetail);
            }
        }
    }


    /**
     * Clears the cache for all payment promotion policy details.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PaymentPromotionPolicyDetailImpl.class);
        finderCache.clearCache(PaymentPromotionPolicyDetailImpl.class);
    }


    /**
     * Clears the cache for the payment promotion policy detail.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        entityCache.removeResult(PaymentPromotionPolicyDetailImpl.class, paymentPromotionPolicyDetail);
    }


    @Override
    public void clearCache(List<PaymentPromotionPolicyDetail> paymentPromotionPolicyDetails)
    {
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : paymentPromotionPolicyDetails)
        {
            entityCache.removeResult(PaymentPromotionPolicyDetailImpl.class, paymentPromotionPolicyDetail);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PaymentPromotionPolicyDetailImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PaymentPromotionPolicyDetailImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PaymentPromotionPolicyDetailModelImpl paymentPromotionPolicyDetailModelImpl)
    {
        Object[] args = new Object[]{paymentPromotionPolicyDetailModelImpl.getPromotionDetailIndex(),
                paymentPromotionPolicyDetailModelImpl.getPromotionIndex(), paymentPromotionPolicyDetailModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByPromotionAndDetail, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByPromotionAndDetail, args, paymentPromotionPolicyDetailModelImpl);
    }


    /**
     * Creates a new payment promotion policy detail with the primary key. Does not add
     * the payment promotion policy detail to the database.
     *
     * @param promotionDetailIndex the primary key for the new payment promotion policy
     *            detail
     * @return the new payment promotion policy detail
     */
    @Override
    public PaymentPromotionPolicyDetail create(long promotionDetailIndex)
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = new PaymentPromotionPolicyDetailImpl();
        paymentPromotionPolicyDetail.setNew(true);
        paymentPromotionPolicyDetail.setPrimaryKey(promotionDetailIndex);
        paymentPromotionPolicyDetail.setCompanyId(CompanyThreadLocal.getCompanyId());
        return paymentPromotionPolicyDetail;
    }


    /**
     * Removes the payment promotion policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail remove(long promotionDetailIndex) throws NoSuchPaymentPromotionPolicyDetailException
    {
        return remove((Serializable) promotionDetailIndex);
    }


    /**
     * Removes the payment promotion policy detail with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail that was removed
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail remove(Serializable primaryKey) throws NoSuchPaymentPromotionPolicyDetailException
    {
        Session session = null;
        try
        {
            session = openSession();
            PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = (PaymentPromotionPolicyDetail) session
                    .get(PaymentPromotionPolicyDetailImpl.class, primaryKey);
            if (paymentPromotionPolicyDetail == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPaymentPromotionPolicyDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(paymentPromotionPolicyDetail);
        }
        catch (NoSuchPaymentPromotionPolicyDetailException noSuchEntityException)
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
    protected PaymentPromotionPolicyDetail removeImpl(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(paymentPromotionPolicyDetail))
            {
                paymentPromotionPolicyDetail = (PaymentPromotionPolicyDetail) session.get(PaymentPromotionPolicyDetailImpl.class,
                        paymentPromotionPolicyDetail.getPrimaryKeyObj());
            }
            if (paymentPromotionPolicyDetail != null)
            {
                session.delete(paymentPromotionPolicyDetail);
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
        if (paymentPromotionPolicyDetail != null)
        {
            clearCache(paymentPromotionPolicyDetail);
        }
        return paymentPromotionPolicyDetail;
    }


    @Override
    public PaymentPromotionPolicyDetail updateImpl(PaymentPromotionPolicyDetail paymentPromotionPolicyDetail)
    {
        boolean isNew = paymentPromotionPolicyDetail.isNew();
        if (!(paymentPromotionPolicyDetail instanceof PaymentPromotionPolicyDetailModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(paymentPromotionPolicyDetail.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(paymentPromotionPolicyDetail);
                throw new IllegalArgumentException("Implement ModelWrapper in paymentPromotionPolicyDetail proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom PaymentPromotionPolicyDetail implementation " + paymentPromotionPolicyDetail.getClass());
        }
        PaymentPromotionPolicyDetailModelImpl paymentPromotionPolicyDetailModelImpl = (PaymentPromotionPolicyDetailModelImpl) paymentPromotionPolicyDetail;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(paymentPromotionPolicyDetail);
            }
            else
            {
                paymentPromotionPolicyDetail = (PaymentPromotionPolicyDetail) session.merge(paymentPromotionPolicyDetail);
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
        entityCache.putResult(PaymentPromotionPolicyDetailImpl.class, paymentPromotionPolicyDetailModelImpl, false, true);
        cacheUniqueFindersCache(paymentPromotionPolicyDetailModelImpl);
        if (isNew)
        {
            paymentPromotionPolicyDetail.setNew(false);
        }
        paymentPromotionPolicyDetail.resetOriginalValues();
        return paymentPromotionPolicyDetail;
    }


    /**
     * Returns the payment promotion policy detail with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByPrimaryKey(Serializable primaryKey) throws NoSuchPaymentPromotionPolicyDetailException
    {
        PaymentPromotionPolicyDetail paymentPromotionPolicyDetail = fetchByPrimaryKey(primaryKey);
        if (paymentPromotionPolicyDetail == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPaymentPromotionPolicyDetailException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return paymentPromotionPolicyDetail;
    }


    /**
     * Returns the payment promotion policy detail with the primary key or throws a
     * <code>NoSuchPaymentPromotionPolicyDetailException</code> if it could not be found.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail
     * @throws NoSuchPaymentPromotionPolicyDetailException if a payment promotion policy
     *             detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail findByPrimaryKey(long promotionDetailIndex) throws NoSuchPaymentPromotionPolicyDetailException
    {
        return findByPrimaryKey((Serializable) promotionDetailIndex);
    }


    /**
     * Returns the payment promotion policy detail with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionDetailIndex the primary key of the payment promotion policy detail
     * @return the payment promotion policy detail, or <code>null</code> if a payment
     *         promotion policy detail with the primary key could not be found
     */
    @Override
    public PaymentPromotionPolicyDetail fetchByPrimaryKey(long promotionDetailIndex)
    {
        return fetchByPrimaryKey((Serializable) promotionDetailIndex);
    }


    /**
     * Returns all the payment promotion policy details.
     *
     * @return the payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @return the range of payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the payment promotion policy details.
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
     * <code>PaymentPromotionPolicyDetailModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of payment promotion policy details
     * @param end the upper bound of the range of payment promotion policy details (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of payment promotion policy details
     */
    @Override
    public List<PaymentPromotionPolicyDetail> findAll(int start, int end, OrderByComparator<PaymentPromotionPolicyDetail> orderByComparator,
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
        List<PaymentPromotionPolicyDetail> list = null;
        if (useFinderCache)
        {
            list = (List<PaymentPromotionPolicyDetail>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL;
                sql = sql.concat(PaymentPromotionPolicyDetailModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PaymentPromotionPolicyDetail>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the payment promotion policy details from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PaymentPromotionPolicyDetail paymentPromotionPolicyDetail : findAll())
        {
            remove(paymentPromotionPolicyDetail);
        }
    }


    /**
     * Returns the number of payment promotion policy details.
     *
     * @return the number of payment promotion policy details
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
                Query query = session.createQuery(_SQL_COUNT_PAYMENTPROMOTIONPOLICYDETAIL);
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
        return "PromotionDetailIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PaymentPromotionPolicyDetailModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the payment promotion policy detail persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PaymentPromotionPolicyDetailModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPromotionIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPromotionIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"PromotionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPromotionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPromotionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PromotionIndex", "companyId"}, true);
        _finderPathCountByPromotionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPromotionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"PromotionIndex", "companyId"}, false);
        _finderPathFetchByPromotionAndDetail = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByPromotionAndDetail",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"PromotionDetailIndex", "PromotionIndex", "companyId"}, true);
        _finderPathCountByPromotionAndDetail = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPromotionAndDetail",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"PromotionDetailIndex", "PromotionIndex", "companyId"}, false);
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
        entityCache.removeCache(PaymentPromotionPolicyDetailImpl.class.getName());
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
    private static final String _SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL = "SELECT paymentPromotionPolicyDetail FROM PaymentPromotionPolicyDetail paymentPromotionPolicyDetail";
    private static final String _SQL_SELECT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE = "SELECT paymentPromotionPolicyDetail FROM PaymentPromotionPolicyDetail paymentPromotionPolicyDetail WHERE ";
    private static final String _SQL_COUNT_PAYMENTPROMOTIONPOLICYDETAIL = "SELECT COUNT(paymentPromotionPolicyDetail) FROM PaymentPromotionPolicyDetail paymentPromotionPolicyDetail";
    private static final String _SQL_COUNT_PAYMENTPROMOTIONPOLICYDETAIL_WHERE = "SELECT COUNT(paymentPromotionPolicyDetail) FROM PaymentPromotionPolicyDetail paymentPromotionPolicyDetail WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "paymentPromotionPolicyDetail.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PaymentPromotionPolicyDetail exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PaymentPromotionPolicyDetail exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PaymentPromotionPolicyDetailPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"promotionDetailIndex", "promotionIndex", "minAmount", "maxAmount", "cashback", "cashbackType", "rewardPoints"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PaymentPromotionPolicyDetailModelArgumentsResolver implements ArgumentsResolver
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
            PaymentPromotionPolicyDetailModelImpl paymentPromotionPolicyDetailModelImpl = (PaymentPromotionPolicyDetailModelImpl) baseModel;
            long columnBitmask = paymentPromotionPolicyDetailModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(paymentPromotionPolicyDetailModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= paymentPromotionPolicyDetailModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(paymentPromotionPolicyDetailModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PaymentPromotionPolicyDetailImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PaymentPromotionPolicyDetailTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PaymentPromotionPolicyDetailModelImpl paymentPromotionPolicyDetailModelImpl, String[] columnNames,
                boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = paymentPromotionPolicyDetailModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = paymentPromotionPolicyDetailModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}