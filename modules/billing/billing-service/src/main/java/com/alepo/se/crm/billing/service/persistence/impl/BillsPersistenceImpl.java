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

import com.alepo.se.crm.billing.exception.NoSuchBillsException;
import com.alepo.se.crm.billing.model.Bills;
import com.alepo.se.crm.billing.model.BillsTable;
import com.alepo.se.crm.billing.model.impl.BillsImpl;
import com.alepo.se.crm.billing.model.impl.BillsModelImpl;
import com.alepo.se.crm.billing.service.persistence.BillsPersistence;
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
 * The persistence implementation for the bills service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BillsPersistence.class, BasePersistence.class})
public class BillsPersistenceImpl extends BasePersistenceImpl<Bills> implements BillsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>BillsUtil</code> to
     * access the bills persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BillsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByBills;
    private FinderPath _finderPathCountByBills;


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; or throws a <code>NoSuchBillsException</code> if it could not be found.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByBills(long billIndex, long userIndex, long companyId) throws NoSuchBillsException
    {
        Bills bills = fetchByBills(billIndex, userIndex, companyId);
        if (bills == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("billIndex=");
            sb.append(billIndex);
            sb.append(", userIndex=");
            sb.append(userIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBillsException(sb.toString());
        }
        return bills;
    }


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching bills, or <code>null</code> if a matching bills could not be
     *         found
     */
    @Override
    public Bills fetchByBills(long billIndex, long userIndex, long companyId)
    {
        return fetchByBills(billIndex, userIndex, companyId, true);
    }


    /**
     * Returns the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bills, or <code>null</code> if a matching bills could not be
     *         found
     */
    @Override
    public Bills fetchByBills(long billIndex, long userIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{billIndex, userIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByBills, finderArgs);
        }
        if (result instanceof Bills)
        {
            Bills bills = (Bills) result;
            if ((billIndex != bills.getBillIndex()) || (userIndex != bills.getUserIndex()) || (companyId != bills.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_BILLS_BILLINDEX_2);
            sb.append(_FINDER_COLUMN_BILLS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BILLS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(billIndex);
                queryPos.add(userIndex);
                queryPos.add(companyId);
                List<Bills> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByBills, finderArgs, list);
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
                                finderArgs = new Object[]{billIndex, userIndex, companyId};
                            }
                            _log.warn("BillsPersistenceImpl.fetchByBills(long, long, long, boolean) with parameters (" + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Bills bills = list.get(0);
                    result = bills;
                    cacheResult(bills);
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
            return (Bills) result;
        }
    }


    /**
     * Removes the bills where billIndex = &#63; and userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the bills that was removed
     */
    @Override
    public Bills removeByBills(long billIndex, long userIndex, long companyId) throws NoSuchBillsException
    {
        Bills bills = findByBills(billIndex, userIndex, companyId);
        return remove(bills);
    }


    /**
     * Returns the number of billses where billIndex = &#63; and userIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching billses
     */
    @Override
    public int countByBills(long billIndex, long userIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBills;
        Object[] finderArgs = new Object[]{billIndex, userIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_BILLS_BILLINDEX_2);
            sb.append(_FINDER_COLUMN_BILLS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BILLS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(billIndex);
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_BILLS_BILLINDEX_2 = "bills.billIndex = ? AND ";
    private static final String _FINDER_COLUMN_BILLS_USERINDEX_2 = "bills.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_BILLS_COMPANYID_2 = "bills.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByBillsBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindByBillsBySubscriberIndex;
    private FinderPath _finderPathCountByBillsBySubscriberIndex;


    /**
     * Returns all the billses where userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching billses
     */
    @Override
    public List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId)
    {
        return findByBillsBySubscriberIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billses where userIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    @Override
    public List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId, int start, int end)
    {
        return findByBillsBySubscriberIndex(userIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    @Override
    public List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId, int start, int end, OrderByComparator<Bills> orderByComparator)
    {
        return findByBillsBySubscriberIndex(userIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    @Override
    public List<Bills> findByBillsBySubscriberIndex(long userIndex, long companyId, int start, int end, OrderByComparator<Bills> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByBillsBySubscriberIndex;
                finderArgs = new Object[]{userIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByBillsBySubscriberIndex;
            finderArgs = new Object[]{userIndex, companyId, start, end, orderByComparator};
        }
        List<Bills> list = null;
        if (useFinderCache)
        {
            list = (List<Bills>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Bills bills : list)
                {
                    if ((userIndex != bills.getUserIndex()) || (companyId != bills.getCompanyId()))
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
            sb.append(_SQL_SELECT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(companyId);
                list = (List<Bills>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByBillsBySubscriberIndex_First(long userIndex, long companyId, OrderByComparator<Bills> orderByComparator)
            throws NoSuchBillsException
    {
        Bills bills = fetchByBillsBySubscriberIndex_First(userIndex, companyId, orderByComparator);
        if (bills != null)
        {
            return bills;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsException(sb.toString());
    }


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    @Override
    public Bills fetchByBillsBySubscriberIndex_First(long userIndex, long companyId, OrderByComparator<Bills> orderByComparator)
    {
        List<Bills> list = findByBillsBySubscriberIndex(userIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByBillsBySubscriberIndex_Last(long userIndex, long companyId, OrderByComparator<Bills> orderByComparator)
            throws NoSuchBillsException
    {
        Bills bills = fetchByBillsBySubscriberIndex_Last(userIndex, companyId, orderByComparator);
        if (bills != null)
        {
            return bills;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsException(sb.toString());
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    @Override
    public Bills fetchByBillsBySubscriberIndex_Last(long userIndex, long companyId, OrderByComparator<Bills> orderByComparator)
    {
        int count = countByBillsBySubscriberIndex(userIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Bills> list = findByBillsBySubscriberIndex(userIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * userIndex = &#63; and companyId = &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills[] findByBillsBySubscriberIndex_PrevAndNext(long billIndex, long userIndex, long companyId,
            OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException
    {
        Bills bills = findByPrimaryKey(billIndex);
        Session session = null;
        try
        {
            session = openSession();
            Bills[] array = new BillsImpl[3];
            array[0] = getByBillsBySubscriberIndex_PrevAndNext(session, bills, userIndex, companyId, orderByComparator, true);
            array[1] = bills;
            array[2] = getByBillsBySubscriberIndex_PrevAndNext(session, bills, userIndex, companyId, orderByComparator, false);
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


    protected Bills getByBillsBySubscriberIndex_PrevAndNext(Session session, Bills bills, long userIndex, long companyId,
            OrderByComparator<Bills> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BILLS_WHERE);
        sb.append(_FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(BillsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bills))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Bills> list = query.list();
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
     * Removes all the billses where userIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    @Override
    public void removeByBillsBySubscriberIndex(long userIndex, long companyId)
    {
        for (Bills bills : findByBillsBySubscriberIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bills);
        }
    }


    /**
     * Returns the number of billses where userIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching billses
     */
    @Override
    public int countByBillsBySubscriberIndex(long userIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBillsBySubscriberIndex;
        Object[] finderArgs = new Object[]{userIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_USERINDEX_2 = "bills.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_BILLSBYSUBSCRIBERINDEX_COMPANYID_2 = "bills.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByUnPaidAmount;
    private FinderPath _finderPathWithPaginationCountByUnPaidAmount;


    /**
     * Returns all the billses where userIndex = &#63; and unpaidAmount &gt; &#63; and
     * status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @return the matching billses
     */
    @Override
    public List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId)
    {
        return findByUnPaidAmount(userIndex, unpaidAmount, status, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billses where userIndex = &#63; and unpaidAmount &gt;
     * &#63; and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    @Override
    public List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId, int start, int end)
    {
        return findByUnPaidAmount(userIndex, unpaidAmount, status, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and
     * unpaidAmount &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    @Override
    public List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId, int start, int end,
            OrderByComparator<Bills> orderByComparator)
    {
        return findByUnPaidAmount(userIndex, unpaidAmount, status, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billses where userIndex = &#63; and
     * unpaidAmount &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    @Override
    public List<Bills> findByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId, int start, int end,
            OrderByComparator<Bills> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByUnPaidAmount;
        finderArgs = new Object[]{userIndex, unpaidAmount, status, companyId, start, end, orderByComparator};
        List<Bills> list = null;
        if (useFinderCache)
        {
            list = (List<Bills>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Bills bills : list)
                {
                    if ((userIndex != bills.getUserIndex()) || (unpaidAmount >= bills.getUnpaidAmount()) || (status != bills.getStatus())
                            || (companyId != bills.getCompanyId()))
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
                sb = new StringBundler(6 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(6);
            }
            sb.append(_SQL_SELECT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_USERINDEX_2);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_UNPAIDAMOUNT_2);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_STATUS_2);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(unpaidAmount);
                queryPos.add(status);
                queryPos.add(companyId);
                list = (List<Bills>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByUnPaidAmount_First(long userIndex, double unpaidAmount, int status, long companyId, OrderByComparator<Bills> orderByComparator)
            throws NoSuchBillsException
    {
        Bills bills = fetchByUnPaidAmount_First(userIndex, unpaidAmount, status, companyId, orderByComparator);
        if (bills != null)
        {
            return bills;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", unpaidAmount>");
        sb.append(unpaidAmount);
        sb.append(", status=");
        sb.append(status);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsException(sb.toString());
    }


    /**
     * Returns the first bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    @Override
    public Bills fetchByUnPaidAmount_First(long userIndex, double unpaidAmount, int status, long companyId,
            OrderByComparator<Bills> orderByComparator)
    {
        List<Bills> list = findByUnPaidAmount(userIndex, unpaidAmount, status, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByUnPaidAmount_Last(long userIndex, double unpaidAmount, int status, long companyId, OrderByComparator<Bills> orderByComparator)
            throws NoSuchBillsException
    {
        Bills bills = fetchByUnPaidAmount_Last(userIndex, unpaidAmount, status, companyId, orderByComparator);
        if (bills != null)
        {
            return bills;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", unpaidAmount>");
        sb.append(unpaidAmount);
        sb.append(", status=");
        sb.append(status);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsException(sb.toString());
    }


    /**
     * Returns the last bills in the ordered set where userIndex = &#63; and unpaidAmount
     * &gt; &#63; and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    @Override
    public Bills fetchByUnPaidAmount_Last(long userIndex, double unpaidAmount, int status, long companyId, OrderByComparator<Bills> orderByComparator)
    {
        int count = countByUnPaidAmount(userIndex, unpaidAmount, status, companyId);
        if (count == 0)
        {
            return null;
        }
        List<Bills> list = findByUnPaidAmount(userIndex, unpaidAmount, status, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * userIndex = &#63; and unpaidAmount &gt; &#63; and status = &#63; and companyId =
     * &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills[] findByUnPaidAmount_PrevAndNext(long billIndex, long userIndex, double unpaidAmount, int status, long companyId,
            OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException
    {
        Bills bills = findByPrimaryKey(billIndex);
        Session session = null;
        try
        {
            session = openSession();
            Bills[] array = new BillsImpl[3];
            array[0] = getByUnPaidAmount_PrevAndNext(session, bills, userIndex, unpaidAmount, status, companyId, orderByComparator, true);
            array[1] = bills;
            array[2] = getByUnPaidAmount_PrevAndNext(session, bills, userIndex, unpaidAmount, status, companyId, orderByComparator, false);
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


    protected Bills getByUnPaidAmount_PrevAndNext(Session session, Bills bills, long userIndex, double unpaidAmount, int status, long companyId,
            OrderByComparator<Bills> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    7 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(6);
        }
        sb.append(_SQL_SELECT_BILLS_WHERE);
        sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_USERINDEX_2);
        sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_UNPAIDAMOUNT_2);
        sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_STATUS_2);
        sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_COMPANYID_2);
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
            sb.append(BillsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(unpaidAmount);
        queryPos.add(status);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bills))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Bills> list = query.list();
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
     * Removes all the billses where userIndex = &#63; and unpaidAmount &gt; &#63; and
     * status = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     */
    @Override
    public void removeByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId)
    {
        for (Bills bills : findByUnPaidAmount(userIndex, unpaidAmount, status, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bills);
        }
    }


    /**
     * Returns the number of billses where userIndex = &#63; and unpaidAmount &gt; &#63;
     * and status = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param unpaidAmount the unpaid amount
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching billses
     */
    @Override
    public int countByUnPaidAmount(long userIndex, double unpaidAmount, int status, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByUnPaidAmount;
        Object[] finderArgs = new Object[]{userIndex, unpaidAmount, status, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_USERINDEX_2);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_UNPAIDAMOUNT_2);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_STATUS_2);
            sb.append(_FINDER_COLUMN_UNPAIDAMOUNT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(unpaidAmount);
                queryPos.add(status);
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

    private static final String _FINDER_COLUMN_UNPAIDAMOUNT_USERINDEX_2 = "bills.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_UNPAIDAMOUNT_UNPAIDAMOUNT_2 = "bills.unpaidAmount > ? AND ";
    private static final String _FINDER_COLUMN_UNPAIDAMOUNT_STATUS_2 = "bills.status = ? AND ";
    private static final String _FINDER_COLUMN_UNPAIDAMOUNT_COMPANYID_2 = "bills.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the billses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching billses
     */
    @Override
    public List<Bills> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of matching billses
     */
    @Override
    public List<Bills> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the billses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching billses
     */
    @Override
    public List<Bills> findByCompanyId(long companyId, int start, int end, OrderByComparator<Bills> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching billses
     */
    @Override
    public List<Bills> findByCompanyId(long companyId, int start, int end, OrderByComparator<Bills> orderByComparator, boolean useFinderCache)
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
        List<Bills> list = null;
        if (useFinderCache)
        {
            list = (List<Bills>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Bills bills : list)
                {
                    if (companyId != bills.getCompanyId())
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
            sb.append(_SQL_SELECT_BILLS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Bills>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByCompanyId_First(long companyId, OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException
    {
        Bills bills = fetchByCompanyId_First(companyId, orderByComparator);
        if (bills != null)
        {
            return bills;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsException(sb.toString());
    }


    /**
     * Returns the first bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bills, or <code>null</code> if a matching bills could
     *         not be found
     */
    @Override
    public Bills fetchByCompanyId_First(long companyId, OrderByComparator<Bills> orderByComparator)
    {
        List<Bills> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills
     * @throws NoSuchBillsException if a matching bills could not be found
     */
    @Override
    public Bills findByCompanyId_Last(long companyId, OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException
    {
        Bills bills = fetchByCompanyId_Last(companyId, orderByComparator);
        if (bills != null)
        {
            return bills;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillsException(sb.toString());
    }


    /**
     * Returns the last bills in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bills, or <code>null</code> if a matching bills could not
     *         be found
     */
    @Override
    public Bills fetchByCompanyId_Last(long companyId, OrderByComparator<Bills> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Bills> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the billses before and after the current bills in the ordered set where
     * companyId = &#63;.
     *
     * @param billIndex the primary key of the current bills
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills[] findByCompanyId_PrevAndNext(long billIndex, long companyId, OrderByComparator<Bills> orderByComparator) throws NoSuchBillsException
    {
        Bills bills = findByPrimaryKey(billIndex);
        Session session = null;
        try
        {
            session = openSession();
            Bills[] array = new BillsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, bills, companyId, orderByComparator, true);
            array[1] = bills;
            array[2] = getByCompanyId_PrevAndNext(session, bills, companyId, orderByComparator, false);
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


    protected Bills getByCompanyId_PrevAndNext(Session session, Bills bills, long companyId, OrderByComparator<Bills> orderByComparator,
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
        sb.append(_SQL_SELECT_BILLS_WHERE);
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
            sb.append(BillsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bills))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Bills> list = query.list();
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
     * Removes all the billses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Bills bills : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bills);
        }
    }


    /**
     * Returns the number of billses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching billses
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
            sb.append(_SQL_COUNT_BILLS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "bills.companyId = ?";


    public BillsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("billIndex", "BillIndex");
        dbColumnNames.put("billType", "BillType");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("paymentNumber", "PaymentNumber");
        dbColumnNames.put("billStartDate", "BillStartDate");
        dbColumnNames.put("billEndDate", "BillEndDate");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("emailed", "Emailed");
        dbColumnNames.put("charged", "Charged");
        dbColumnNames.put("emailedSessions", "EmailedSessions");
        dbColumnNames.put("exported1", "Exported1");
        dbColumnNames.put("exported2", "Exported2");
        dbColumnNames.put("paymentBalance", "PaymentBalance");
        dbColumnNames.put("total", "Total");
        dbColumnNames.put("subTotal", "SubTotal");
        dbColumnNames.put("exported3", "Exported3");
        dbColumnNames.put("dueDate", "DueDate");
        dbColumnNames.put("invoicePath", "InvoicePath");
        dbColumnNames.put("preferredCurrency", "PreferredCurrency");
        dbColumnNames.put("totalForeignCurrencyCharge", "TotalForeignCurrencyCharge");
        dbColumnNames.put("toForeignCurrencyExchRate", "ToForeignCurrencyExchRate");
        dbColumnNames.put("fromForeignCurrencyExchRate", "FromForeignCurrencyExchRate");
        dbColumnNames.put("foreignCurrencyTotal", "ForeignCurrencyTotal");
        dbColumnNames.put("foreignCurrencySubTotal", "ForeignCurrencySubTotal");
        dbColumnNames.put("unpaidAmount", "UnpaidAmount");
        dbColumnNames.put("payBydate", "PayBydate");
        dbColumnNames.put("sendForAllocation", "SendForAllocation");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("referenceBillIndex", "ReferenceBillIndex");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("lastUpdateDate", "LastUpdateDate");
        dbColumnNames.put("externalRefNo", "ExternalRefNo");
        dbColumnNames.put("usagePeriodStartDate", "UsagePeriodStartDate");
        dbColumnNames.put("usagePeriodEndDate", "UsagePeriodEndDate");
        dbColumnNames.put("srcAcctIndex", "SrcAcctIndex");
        dbColumnNames.put("descAcctIndex", "destAcctIndex");
        dbColumnNames.put("billingFunctionalCode", "billingFunctionCode");
        dbColumnNames.put("billTestTargetIndex", "BillTestTargetIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(Bills.class);
        setModelImplClass(BillsImpl.class);
        setModelPKClass(long.class);
        setTable(BillsTable.INSTANCE);
    }


    /**
     * Caches the bills in the entity cache if it is enabled.
     *
     * @param bills the bills
     */
    @Override
    public void cacheResult(Bills bills)
    {
        dummyEntityCache.putResult(BillsImpl.class, bills.getPrimaryKey(), bills);
        dummyFinderCache.putResult(_finderPathFetchByBills, new Object[]{bills.getBillIndex(), bills.getUserIndex(), bills.getCompanyId()}, bills);
    }


    /**
     * Caches the billses in the entity cache if it is enabled.
     *
     * @param billses the billses
     */
    @Override
    public void cacheResult(List<Bills> billses)
    {
        for (Bills bills : billses)
        {
            if (dummyEntityCache.getResult(BillsImpl.class, bills.getPrimaryKey()) == null)
            {
                cacheResult(bills);
            }
        }
    }


    /**
     * Clears the cache for all billses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BillsImpl.class);
        dummyFinderCache.clearCache(BillsImpl.class);
    }


    /**
     * Clears the cache for the bills.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Bills bills)
    {
        dummyEntityCache.removeResult(BillsImpl.class, bills);
    }


    @Override
    public void clearCache(List<Bills> billses)
    {
        for (Bills bills : billses)
        {
            dummyEntityCache.removeResult(BillsImpl.class, bills);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BillsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BillsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(BillsModelImpl billsModelImpl)
    {
        Object[] args = new Object[]{billsModelImpl.getBillIndex(), billsModelImpl.getUserIndex(), billsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByBills, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByBills, args, billsModelImpl);
    }


    /**
     * Creates a new bills with the primary key. Does not add the bills to the database.
     *
     * @param billIndex the primary key for the new bills
     * @return the new bills
     */
    @Override
    public Bills create(long billIndex)
    {
        Bills bills = new BillsImpl();
        bills.setNew(true);
        bills.setPrimaryKey(billIndex);
        bills.setCompanyId(CompanyThreadLocal.getCompanyId());
        return bills;
    }


    /**
     * Removes the bills with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param billIndex the primary key of the bills
     * @return the bills that was removed
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills remove(long billIndex) throws NoSuchBillsException
    {
        return remove((Serializable) billIndex);
    }


    /**
     * Removes the bills with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the bills
     * @return the bills that was removed
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills remove(Serializable primaryKey) throws NoSuchBillsException
    {
        Session session = null;
        try
        {
            session = openSession();
            Bills bills = (Bills) session.get(BillsImpl.class, primaryKey);
            if (bills == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBillsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(bills);
        }
        catch (NoSuchBillsException noSuchEntityException)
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
    protected Bills removeImpl(Bills bills)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(bills))
            {
                bills = (Bills) session.get(BillsImpl.class, bills.getPrimaryKeyObj());
            }
            if (bills != null)
            {
                session.delete(bills);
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
        if (bills != null)
        {
            clearCache(bills);
        }
        return bills;
    }


    @Override
    public Bills updateImpl(Bills bills)
    {
        boolean isNew = bills.isNew();
        if (!(bills instanceof BillsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(bills.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(bills);
                throw new IllegalArgumentException("Implement ModelWrapper in bills proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Bills implementation " + bills.getClass());
        }
        BillsModelImpl billsModelImpl = (BillsModelImpl) bills;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(bills);
            }
            else
            {
                bills = (Bills) session.merge(bills);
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
        dummyEntityCache.putResult(BillsImpl.class, billsModelImpl, false, true);
        cacheUniqueFindersCache(billsModelImpl);
        if (isNew)
        {
            bills.setNew(false);
        }
        bills.resetOriginalValues();
        return bills;
    }


    /**
     * Returns the bills with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bills
     * @return the bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills findByPrimaryKey(Serializable primaryKey) throws NoSuchBillsException
    {
        Bills bills = fetchByPrimaryKey(primaryKey);
        if (bills == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBillsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return bills;
    }


    /**
     * Returns the bills with the primary key or throws a
     * <code>NoSuchBillsException</code> if it could not be found.
     *
     * @param billIndex the primary key of the bills
     * @return the bills
     * @throws NoSuchBillsException if a bills with the primary key could not be found
     */
    @Override
    public Bills findByPrimaryKey(long billIndex) throws NoSuchBillsException
    {
        return findByPrimaryKey((Serializable) billIndex);
    }


    /**
     * Returns the bills with the primary key or returns <code>null</code> if it could not
     * be found.
     *
     * @param billIndex the primary key of the bills
     * @return the bills, or <code>null</code> if a bills with the primary key could not
     *         be found
     */
    @Override
    public Bills fetchByPrimaryKey(long billIndex)
    {
        return fetchByPrimaryKey((Serializable) billIndex);
    }


    /**
     * Returns all the billses.
     *
     * @return the billses
     */
    @Override
    public List<Bills> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @return the range of billses
     */
    @Override
    public List<Bills> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the billses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billses
     */
    @Override
    public List<Bills> findAll(int start, int end, OrderByComparator<Bills> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billses
     * @param end the upper bound of the range of billses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billses
     */
    @Override
    public List<Bills> findAll(int start, int end, OrderByComparator<Bills> orderByComparator, boolean useFinderCache)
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
        List<Bills> list = null;
        if (useFinderCache)
        {
            list = (List<Bills>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BILLS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BILLS;
                sql = sql.concat(BillsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Bills>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the billses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Bills bills : findAll())
        {
            remove(bills);
        }
    }


    /**
     * Returns the number of billses.
     *
     * @return the number of billses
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
                Query query = session.createQuery(_SQL_COUNT_BILLS);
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
        return "BillIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BILLS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BillsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bills persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BillsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByBills = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBills",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()}, new String[]{"BillIndex", "UserIndex", "companyId"},
                true);
        _finderPathCountByBills = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBills",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()}, new String[]{"BillIndex", "UserIndex", "companyId"},
                false);
        _finderPathWithPaginationFindByBillsBySubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByBillsBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByBillsBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByBillsBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"UserIndex", "companyId"},
                true);
        _finderPathCountByBillsBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBillsBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"UserIndex", "companyId"}, false);
        _finderPathWithPaginationFindByUnPaidAmount = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUnPaidAmount",
                new String[]{Long.class.getName(), Double.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "UnpaidAmount", "Status", "companyId"}, true);
        _finderPathWithPaginationCountByUnPaidAmount = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByUnPaidAmount",
                new String[]{Long.class.getName(), Double.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"UserIndex", "UnpaidAmount", "Status", "companyId"}, false);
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
        dummyEntityCache.removeCache(BillsImpl.class.getName());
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
    private static final String _SQL_SELECT_BILLS = "SELECT bills FROM Bills bills";
    private static final String _SQL_SELECT_BILLS_WHERE = "SELECT bills FROM Bills bills WHERE ";
    private static final String _SQL_COUNT_BILLS = "SELECT COUNT(bills) FROM Bills bills";
    private static final String _SQL_COUNT_BILLS_WHERE = "SELECT COUNT(bills) FROM Bills bills WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "bills.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Bills exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Bills exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BillsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"billIndex", "billType", "userIndex", "paymentNumber",
            "billStartDate", "billEndDate", "createDate", "emailed", "charged", "emailedSessions", "exported1", "exported2", "paymentBalance",
            "total", "subTotal", "exported3", "dueDate", "invoicePath", "preferredCurrency", "totalForeignCurrencyCharge",
            "toForeignCurrencyExchRate", "fromForeignCurrencyExchRate", "foreignCurrencyTotal", "foreignCurrencySubTotal", "unpaidAmount",
            "payBydate", "sendForAllocation", "status", "referenceBillIndex", "customField1", "customField2", "customField3", "customField4",
            "customField5", "lastUpdateDate", "externalRefNo", "usagePeriodStartDate", "usagePeriodEndDate", "srcAcctIndex", "descAcctIndex",
            "billingFunctionalCode", "billTestTargetIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BillsModelArgumentsResolver implements ArgumentsResolver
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
            BillsModelImpl billsModelImpl = (BillsModelImpl) baseModel;
            long columnBitmask = billsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(billsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= billsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(billsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BillsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BillsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BillsModelImpl billsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = billsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = billsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}