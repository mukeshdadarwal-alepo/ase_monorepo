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

import com.alepo.se.crm.pc.exception.NoSuchBillingPolicyException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.BillingPolicyTable;
import com.alepo.se.crm.pc.model.impl.BillingPolicyImpl;
import com.alepo.se.crm.pc.model.impl.BillingPolicyModelImpl;
import com.alepo.se.crm.pc.service.persistence.BillingPolicyPersistence;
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
 * The persistence implementation for the billing policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BillingPolicyPersistence.class, BasePersistence.class})
public class BillingPolicyPersistenceImpl extends BasePersistenceImpl<BillingPolicy> implements BillingPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BillingPolicyUtil</code> to access the billing policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BillingPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBytaxTypeIndex;
    private FinderPath _finderPathWithoutPaginationFindBytaxTypeIndex;
    private FinderPath _finderPathCountBytaxTypeIndex;


    /**
     * Returns all the billing policies where taxPolicyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @return the matching billing policies
     */
    @Override
    public List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId)
    {
        return findBytaxTypeIndex(taxPolicyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billing policies where taxPolicyIndex = &#63; and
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
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of matching billing policies
     */
    @Override
    public List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId, int start, int end)
    {
        return findBytaxTypeIndex(taxPolicyIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the billing policies where taxPolicyIndex = &#63;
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
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing policies
     */
    @Override
    public List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId, int start, int end,
            OrderByComparator<BillingPolicy> orderByComparator)
    {
        return findBytaxTypeIndex(taxPolicyIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billing policies where taxPolicyIndex = &#63;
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
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing policies
     */
    @Override
    public List<BillingPolicy> findBytaxTypeIndex(int taxPolicyIndex, long companyId, int start, int end,
            OrderByComparator<BillingPolicy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBytaxTypeIndex;
                finderArgs = new Object[]{taxPolicyIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBytaxTypeIndex;
            finderArgs = new Object[]{taxPolicyIndex, companyId, start, end, orderByComparator};
        }
        List<BillingPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<BillingPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BillingPolicy billingPolicy : list)
                {
                    if ((taxPolicyIndex != billingPolicy.getTaxPolicyIndex()) || (companyId != billingPolicy.getCompanyId()))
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
            sb.append(_SQL_SELECT_BILLINGPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_TAXPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillingPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(taxPolicyIndex);
                queryPos.add(companyId);
                list = (List<BillingPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first billing policy in the ordered set where taxPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    @Override
    public BillingPolicy findBytaxTypeIndex_First(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = fetchBytaxTypeIndex_First(taxPolicyIndex, companyId, orderByComparator);
        if (billingPolicy != null)
        {
            return billingPolicy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("taxPolicyIndex=");
        sb.append(taxPolicyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillingPolicyException(sb.toString());
    }


    /**
     * Returns the first billing policy in the ordered set where taxPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    @Override
    public BillingPolicy fetchBytaxTypeIndex_First(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        List<BillingPolicy> list = findBytaxTypeIndex(taxPolicyIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last billing policy in the ordered set where taxPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    @Override
    public BillingPolicy findBytaxTypeIndex_Last(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = fetchBytaxTypeIndex_Last(taxPolicyIndex, companyId, orderByComparator);
        if (billingPolicy != null)
        {
            return billingPolicy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("taxPolicyIndex=");
        sb.append(taxPolicyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillingPolicyException(sb.toString());
    }


    /**
     * Returns the last billing policy in the ordered set where taxPolicyIndex = &#63; and
     * companyId = &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    @Override
    public BillingPolicy fetchBytaxTypeIndex_Last(int taxPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        int count = countBytaxTypeIndex(taxPolicyIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BillingPolicy> list = findBytaxTypeIndex(taxPolicyIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the billing policies before and after the current billing policy in the
     * ordered set where taxPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param billingPolicyIndex the primary key of the current billing policy
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    @Override
    public BillingPolicy[] findBytaxTypeIndex_PrevAndNext(long billingPolicyIndex, int taxPolicyIndex, long companyId,
            OrderByComparator<BillingPolicy> orderByComparator) throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = findByPrimaryKey(billingPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            BillingPolicy[] array = new BillingPolicyImpl[3];
            array[0] = getBytaxTypeIndex_PrevAndNext(session, billingPolicy, taxPolicyIndex, companyId, orderByComparator, true);
            array[1] = billingPolicy;
            array[2] = getBytaxTypeIndex_PrevAndNext(session, billingPolicy, taxPolicyIndex, companyId, orderByComparator, false);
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


    protected BillingPolicy getBytaxTypeIndex_PrevAndNext(Session session, BillingPolicy billingPolicy, int taxPolicyIndex, long companyId,
            OrderByComparator<BillingPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BILLINGPOLICY_WHERE);
        sb.append(_FINDER_COLUMN_TAXTYPEINDEX_TAXPOLICYINDEX_2);
        sb.append(_FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2);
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
            sb.append(BillingPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(taxPolicyIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(billingPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BillingPolicy> list = query.list();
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
     * Removes all the billing policies where taxPolicyIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     */
    @Override
    public void removeBytaxTypeIndex(int taxPolicyIndex, long companyId)
    {
        for (BillingPolicy billingPolicy : findBytaxTypeIndex(taxPolicyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(billingPolicy);
        }
    }


    /**
     * Returns the number of billing policies where taxPolicyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param taxPolicyIndex the tax policy index
     * @param companyId the company ID
     * @return the number of matching billing policies
     */
    @Override
    public int countBytaxTypeIndex(int taxPolicyIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBytaxTypeIndex;
        Object[] finderArgs = new Object[]{taxPolicyIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BILLINGPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_TAXPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(taxPolicyIndex);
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

    private static final String _FINDER_COLUMN_TAXTYPEINDEX_TAXPOLICYINDEX_2 = "billingPolicy.taxPolicyIndex = ? AND ";
    private static final String _FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2 = "billingPolicy.companyId = ?";
    private FinderPath _finderPathFetchByBillingPolicyName;
    private FinderPath _finderPathCountByBillingPolicyName;


    /**
     * Returns the billing policy where billingPolicyName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchBillingPolicyException</code> if it could not be found.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    @Override
    public BillingPolicy findByBillingPolicyName(String billingPolicyName, long companyId) throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = fetchByBillingPolicyName(billingPolicyName, companyId);
        if (billingPolicy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("billingPolicyName=");
            sb.append(billingPolicyName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBillingPolicyException(sb.toString());
        }
        return billingPolicy;
    }


    /**
     * Returns the billing policy where billingPolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the matching billing policy, or <code>null</code> if a matching billing
     *         policy could not be found
     */
    @Override
    public BillingPolicy fetchByBillingPolicyName(String billingPolicyName, long companyId)
    {
        return fetchByBillingPolicyName(billingPolicyName, companyId, true);
    }


    /**
     * Returns the billing policy where billingPolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching billing policy, or <code>null</code> if a matching billing
     *         policy could not be found
     */
    @Override
    public BillingPolicy fetchByBillingPolicyName(String billingPolicyName, long companyId, boolean useFinderCache)
    {
        billingPolicyName = Objects.toString(billingPolicyName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{billingPolicyName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByBillingPolicyName, finderArgs);
        }
        if (result instanceof BillingPolicy)
        {
            BillingPolicy billingPolicy = (BillingPolicy) result;
            if (!Objects.equals(billingPolicyName, billingPolicy.getBillingPolicyName()) || (companyId != billingPolicy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_BILLINGPOLICY_WHERE);
            boolean bindBillingPolicyName = false;
            if (billingPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BILLINGPOLICYNAME_BILLINGPOLICYNAME_3);
            }
            else
            {
                bindBillingPolicyName = true;
                sb.append(_FINDER_COLUMN_BILLINGPOLICYNAME_BILLINGPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_BILLINGPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindBillingPolicyName)
                {
                    queryPos.add(billingPolicyName);
                }
                queryPos.add(companyId);
                List<BillingPolicy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByBillingPolicyName, finderArgs, list);
                    }
                }
                else
                {
                    BillingPolicy billingPolicy = list.get(0);
                    result = billingPolicy;
                    cacheResult(billingPolicy);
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
            return (BillingPolicy) result;
        }
    }


    /**
     * Removes the billing policy where billingPolicyName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the billing policy that was removed
     */
    @Override
    public BillingPolicy removeByBillingPolicyName(String billingPolicyName, long companyId) throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = findByBillingPolicyName(billingPolicyName, companyId);
        return remove(billingPolicy);
    }


    /**
     * Returns the number of billing policies where billingPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param billingPolicyName the billing policy name
     * @param companyId the company ID
     * @return the number of matching billing policies
     */
    @Override
    public int countByBillingPolicyName(String billingPolicyName, long companyId)
    {
        billingPolicyName = Objects.toString(billingPolicyName, "");
        FinderPath finderPath = _finderPathCountByBillingPolicyName;
        Object[] finderArgs = new Object[]{billingPolicyName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BILLINGPOLICY_WHERE);
            boolean bindBillingPolicyName = false;
            if (billingPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BILLINGPOLICYNAME_BILLINGPOLICYNAME_3);
            }
            else
            {
                bindBillingPolicyName = true;
                sb.append(_FINDER_COLUMN_BILLINGPOLICYNAME_BILLINGPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_BILLINGPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindBillingPolicyName)
                {
                    queryPos.add(billingPolicyName);
                }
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

    private static final String _FINDER_COLUMN_BILLINGPOLICYNAME_BILLINGPOLICYNAME_2 = "billingPolicy.billingPolicyName = ? AND ";
    private static final String _FINDER_COLUMN_BILLINGPOLICYNAME_BILLINGPOLICYNAME_3 = "(billingPolicy.billingPolicyName IS NULL OR billingPolicy.billingPolicyName = '') AND ";
    private static final String _FINDER_COLUMN_BILLINGPOLICYNAME_COMPANYID_2 = "billingPolicy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the billing policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billing policies
     */
    @Override
    public List<BillingPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billing policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of matching billing policies
     */
    @Override
    public List<BillingPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the billing policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billing policies
     */
    @Override
    public List<BillingPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billing policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billing policies
     */
    @Override
    public List<BillingPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillingPolicy> orderByComparator,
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
        List<BillingPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<BillingPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BillingPolicy billingPolicy : list)
                {
                    if (companyId != billingPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_BILLINGPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillingPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BillingPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    @Override
    public BillingPolicy findByCompanyId_First(long companyId, OrderByComparator<BillingPolicy> orderByComparator) throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (billingPolicy != null)
        {
            return billingPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillingPolicyException(sb.toString());
    }


    /**
     * Returns the first billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    @Override
    public BillingPolicy fetchByCompanyId_First(long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        List<BillingPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy
     * @throws NoSuchBillingPolicyException if a matching billing policy could not be
     *             found
     */
    @Override
    public BillingPolicy findByCompanyId_Last(long companyId, OrderByComparator<BillingPolicy> orderByComparator) throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (billingPolicy != null)
        {
            return billingPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillingPolicyException(sb.toString());
    }


    /**
     * Returns the last billing policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching billing policy, or <code>null</code> if a matching
     *         billing policy could not be found
     */
    @Override
    public BillingPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<BillingPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BillingPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the billing policies before and after the current billing policy in the
     * ordered set where companyId = &#63;.
     *
     * @param billingPolicyIndex the primary key of the current billing policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    @Override
    public BillingPolicy[] findByCompanyId_PrevAndNext(long billingPolicyIndex, long companyId, OrderByComparator<BillingPolicy> orderByComparator)
            throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = findByPrimaryKey(billingPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            BillingPolicy[] array = new BillingPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, billingPolicy, companyId, orderByComparator, true);
            array[1] = billingPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, billingPolicy, companyId, orderByComparator, false);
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


    protected BillingPolicy getByCompanyId_PrevAndNext(Session session, BillingPolicy billingPolicy, long companyId,
            OrderByComparator<BillingPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BILLINGPOLICY_WHERE);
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
            sb.append(BillingPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(billingPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BillingPolicy> list = query.list();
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
     * Removes all the billing policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BillingPolicy billingPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(billingPolicy);
        }
    }


    /**
     * Returns the number of billing policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billing policies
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
            sb.append(_SQL_COUNT_BILLINGPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "billingPolicy.companyId = ?";


    public BillingPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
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
        dbColumnNames.put("customNumField6", "CustomNumField6");
        dbColumnNames.put("customNumField7", "CustomNumField7");
        dbColumnNames.put("customNumField8", "CustomNumField8");
        dbColumnNames.put("customNumField9", "CustomNumField9");
        dbColumnNames.put("customNumField10", "CustomNumField10");
        dbColumnNames.put("freezeAccountPolicyIndex", "FreezeAccountPolicyIndex");
        dbColumnNames.put("refundRecurringFee", "RefundRecurringFee");
        setDBColumnNames(dbColumnNames);
        setModelClass(BillingPolicy.class);
        setModelImplClass(BillingPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(BillingPolicyTable.INSTANCE);
    }


    /**
     * Caches the billing policy in the entity cache if it is enabled.
     *
     * @param billingPolicy the billing policy
     */
    @Override
    public void cacheResult(BillingPolicy billingPolicy)
    {
        entityCache.putResult(BillingPolicyImpl.class, billingPolicy.getPrimaryKey(), billingPolicy);
        finderCache.putResult(_finderPathFetchByBillingPolicyName, new Object[]{billingPolicy.getBillingPolicyName(), billingPolicy.getCompanyId()},
                billingPolicy);
    }


    /**
     * Caches the billing policies in the entity cache if it is enabled.
     *
     * @param billingPolicies the billing policies
     */
    @Override
    public void cacheResult(List<BillingPolicy> billingPolicies)
    {
        for (BillingPolicy billingPolicy : billingPolicies)
        {
            if (entityCache.getResult(BillingPolicyImpl.class, billingPolicy.getPrimaryKey()) == null)
            {
                cacheResult(billingPolicy);
            }
        }
    }


    /**
     * Clears the cache for all billing policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(BillingPolicyImpl.class);
        finderCache.clearCache(BillingPolicyImpl.class);
    }


    /**
     * Clears the cache for the billing policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BillingPolicy billingPolicy)
    {
        entityCache.removeResult(BillingPolicyImpl.class, billingPolicy);
    }


    @Override
    public void clearCache(List<BillingPolicy> billingPolicies)
    {
        for (BillingPolicy billingPolicy : billingPolicies)
        {
            entityCache.removeResult(BillingPolicyImpl.class, billingPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(BillingPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(BillingPolicyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(BillingPolicyModelImpl billingPolicyModelImpl)
    {
        Object[] args = new Object[]{billingPolicyModelImpl.getBillingPolicyName(), billingPolicyModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByBillingPolicyName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByBillingPolicyName, args, billingPolicyModelImpl);
    }


    /**
     * Creates a new billing policy with the primary key. Does not add the billing policy
     * to the database.
     *
     * @param billingPolicyIndex the primary key for the new billing policy
     * @return the new billing policy
     */
    @Override
    public BillingPolicy create(long billingPolicyIndex)
    {
        BillingPolicy billingPolicy = new BillingPolicyImpl();
        billingPolicy.setNew(true);
        billingPolicy.setPrimaryKey(billingPolicyIndex);
        billingPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billingPolicy;
    }


    /**
     * Removes the billing policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy that was removed
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    @Override
    public BillingPolicy remove(long billingPolicyIndex) throws NoSuchBillingPolicyException
    {
        return remove((Serializable) billingPolicyIndex);
    }


    /**
     * Removes the billing policy with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the billing policy
     * @return the billing policy that was removed
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    @Override
    public BillingPolicy remove(Serializable primaryKey) throws NoSuchBillingPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            BillingPolicy billingPolicy = (BillingPolicy) session.get(BillingPolicyImpl.class, primaryKey);
            if (billingPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBillingPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(billingPolicy);
        }
        catch (NoSuchBillingPolicyException noSuchEntityException)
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
    protected BillingPolicy removeImpl(BillingPolicy billingPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(billingPolicy))
            {
                billingPolicy = (BillingPolicy) session.get(BillingPolicyImpl.class, billingPolicy.getPrimaryKeyObj());
            }
            if (billingPolicy != null)
            {
                session.delete(billingPolicy);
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
        if (billingPolicy != null)
        {
            clearCache(billingPolicy);
        }
        return billingPolicy;
    }


    @Override
    public BillingPolicy updateImpl(BillingPolicy billingPolicy)
    {
        boolean isNew = billingPolicy.isNew();
        if (!(billingPolicy instanceof BillingPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(billingPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(billingPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in billingPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BillingPolicy implementation " + billingPolicy.getClass());
        }
        BillingPolicyModelImpl billingPolicyModelImpl = (BillingPolicyModelImpl) billingPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(billingPolicy);
            }
            else
            {
                billingPolicy = (BillingPolicy) session.merge(billingPolicy);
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
        entityCache.putResult(BillingPolicyImpl.class, billingPolicyModelImpl, false, true);
        cacheUniqueFindersCache(billingPolicyModelImpl);
        if (isNew)
        {
            billingPolicy.setNew(false);
        }
        billingPolicy.resetOriginalValues();
        return billingPolicy;
    }


    /**
     * Returns the billing policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the billing policy
     * @return the billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    @Override
    public BillingPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchBillingPolicyException
    {
        BillingPolicy billingPolicy = fetchByPrimaryKey(primaryKey);
        if (billingPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBillingPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return billingPolicy;
    }


    /**
     * Returns the billing policy with the primary key or throws a
     * <code>NoSuchBillingPolicyException</code> if it could not be found.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy
     * @throws NoSuchBillingPolicyException if a billing policy with the primary key could
     *             not be found
     */
    @Override
    public BillingPolicy findByPrimaryKey(long billingPolicyIndex) throws NoSuchBillingPolicyException
    {
        return findByPrimaryKey((Serializable) billingPolicyIndex);
    }


    /**
     * Returns the billing policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billingPolicyIndex the primary key of the billing policy
     * @return the billing policy, or <code>null</code> if a billing policy with the
     *         primary key could not be found
     */
    @Override
    public BillingPolicy fetchByPrimaryKey(long billingPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) billingPolicyIndex);
    }


    /**
     * Returns all the billing policies.
     *
     * @return the billing policies
     */
    @Override
    public List<BillingPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billing policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @return the range of billing policies
     */
    @Override
    public List<BillingPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the billing policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billing policies
     */
    @Override
    public List<BillingPolicy> findAll(int start, int end, OrderByComparator<BillingPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billing policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillingPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing policies
     * @param end the upper bound of the range of billing policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billing policies
     */
    @Override
    public List<BillingPolicy> findAll(int start, int end, OrderByComparator<BillingPolicy> orderByComparator, boolean useFinderCache)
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
        List<BillingPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<BillingPolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BILLINGPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BILLINGPOLICY;
                sql = sql.concat(BillingPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BillingPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the billing policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BillingPolicy billingPolicy : findAll())
        {
            remove(billingPolicy);
        }
    }


    /**
     * Returns the number of billing policies.
     *
     * @return the number of billing policies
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
                Query query = session.createQuery(_SQL_COUNT_BILLINGPOLICY);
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
        return "billingPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BILLINGPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BillingPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the billing policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BillingPolicyModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBytaxTypeIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBytaxTypeIndex", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"taxPolicyIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBytaxTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBytaxTypeIndex",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"taxPolicyIndex", "companyId"}, true);
        _finderPathCountBytaxTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBytaxTypeIndex",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"taxPolicyIndex", "companyId"}, false);
        _finderPathFetchByBillingPolicyName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBillingPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"billingPolicyName", "companyId"}, true);
        _finderPathCountByBillingPolicyName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBillingPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"billingPolicyName", "companyId"}, false);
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
        entityCache.removeCache(BillingPolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_BILLINGPOLICY = "SELECT billingPolicy FROM BillingPolicy billingPolicy";
    private static final String _SQL_SELECT_BILLINGPOLICY_WHERE = "SELECT billingPolicy FROM BillingPolicy billingPolicy WHERE ";
    private static final String _SQL_COUNT_BILLINGPOLICY = "SELECT COUNT(billingPolicy) FROM BillingPolicy billingPolicy";
    private static final String _SQL_COUNT_BILLINGPOLICY_WHERE = "SELECT COUNT(billingPolicy) FROM BillingPolicy billingPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "billingPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BillingPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BillingPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BillingPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"customField1", "customField2", "customField3", "customField4",
            "customField5", "customNumField1", "customNumField2", "customNumField3", "customNumField4", "customNumField5", "customNumField6",
            "customNumField7", "customNumField8", "customNumField9", "customNumField10", "freezeAccountPolicyIndex", "refundRecurringFee"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BillingPolicyModelArgumentsResolver implements ArgumentsResolver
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
            BillingPolicyModelImpl billingPolicyModelImpl = (BillingPolicyModelImpl) baseModel;
            long columnBitmask = billingPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(billingPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= billingPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(billingPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BillingPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BillingPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BillingPolicyModelImpl billingPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = billingPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = billingPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}