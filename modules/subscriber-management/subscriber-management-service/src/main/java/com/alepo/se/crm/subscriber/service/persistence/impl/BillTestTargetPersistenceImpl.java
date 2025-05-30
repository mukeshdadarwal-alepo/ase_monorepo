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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchBillTestTargetException;
import com.alepo.se.crm.subscriber.model.BillTestTarget;
import com.alepo.se.crm.subscriber.model.BillTestTargetTable;
import com.alepo.se.crm.subscriber.model.impl.BillTestTargetImpl;
import com.alepo.se.crm.subscriber.model.impl.BillTestTargetModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.BillTestTargetPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the bill test target service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BillTestTargetPersistence.class, BasePersistence.class})
public class BillTestTargetPersistenceImpl extends BasePersistenceImpl<BillTestTarget> implements BillTestTargetPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BillTestTargetUtil</code> to access the bill test target persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BillTestTargetImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByBillTestTargetByTargetName;
    private FinderPath _finderPathCountByBillTestTargetByTargetName;


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchBillTestTargetException</code> if it could not be found.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    @Override
    public BillTestTarget findByBillTestTargetByTargetName(String billTestTargetName, long companyId) throws NoSuchBillTestTargetException
    {
        BillTestTarget billTestTarget = fetchByBillTestTargetByTargetName(billTestTargetName, companyId);
        if (billTestTarget == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("billTestTargetName=");
            sb.append(billTestTargetName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBillTestTargetException(sb.toString());
        }
        return billTestTarget;
    }


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the matching bill test target, or <code>null</code> if a matching bill test
     *         target could not be found
     */
    @Override
    public BillTestTarget fetchByBillTestTargetByTargetName(String billTestTargetName, long companyId)
    {
        return fetchByBillTestTargetByTargetName(billTestTargetName, companyId, true);
    }


    /**
     * Returns the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bill test target, or <code>null</code> if a matching bill test
     *         target could not be found
     */
    @Override
    public BillTestTarget fetchByBillTestTargetByTargetName(String billTestTargetName, long companyId, boolean useFinderCache)
    {
        billTestTargetName = Objects.toString(billTestTargetName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{billTestTargetName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByBillTestTargetByTargetName, finderArgs);
        }
        if (result instanceof BillTestTarget)
        {
            BillTestTarget billTestTarget = (BillTestTarget) result;
            if (!Objects.equals(billTestTargetName, billTestTarget.getBillTestTargetName()) || (companyId != billTestTarget.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_BILLTESTTARGET_WHERE);
            boolean bindBillTestTargetName = false;
            if (billTestTargetName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_BILLTESTTARGETNAME_3);
            }
            else
            {
                bindBillTestTargetName = true;
                sb.append(_FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_BILLTESTTARGETNAME_2);
            }
            sb.append(_FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindBillTestTargetName)
                {
                    queryPos.add(billTestTargetName);
                }
                queryPos.add(companyId);
                List<BillTestTarget> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByBillTestTargetByTargetName, finderArgs, list);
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
                                finderArgs = new Object[]{billTestTargetName, companyId};
                            }
                            _log.warn("BillTestTargetPersistenceImpl.fetchByBillTestTargetByTargetName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    BillTestTarget billTestTarget = list.get(0);
                    result = billTestTarget;
                    cacheResult(billTestTarget);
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
            return (BillTestTarget) result;
        }
    }


    /**
     * Removes the bill test target where billTestTargetName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the bill test target that was removed
     */
    @Override
    public BillTestTarget removeByBillTestTargetByTargetName(String billTestTargetName, long companyId) throws NoSuchBillTestTargetException
    {
        BillTestTarget billTestTarget = findByBillTestTargetByTargetName(billTestTargetName, companyId);
        return remove(billTestTarget);
    }


    /**
     * Returns the number of bill test targets where billTestTargetName = &#63; and
     * companyId = &#63;.
     *
     * @param billTestTargetName the bill test target name
     * @param companyId the company ID
     * @return the number of matching bill test targets
     */
    @Override
    public int countByBillTestTargetByTargetName(String billTestTargetName, long companyId)
    {
        billTestTargetName = Objects.toString(billTestTargetName, "");
        FinderPath finderPath = _finderPathCountByBillTestTargetByTargetName;
        Object[] finderArgs = new Object[]{billTestTargetName, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BILLTESTTARGET_WHERE);
            boolean bindBillTestTargetName = false;
            if (billTestTargetName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_BILLTESTTARGETNAME_3);
            }
            else
            {
                bindBillTestTargetName = true;
                sb.append(_FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_BILLTESTTARGETNAME_2);
            }
            sb.append(_FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindBillTestTargetName)
                {
                    queryPos.add(billTestTargetName);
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

    private static final String _FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_BILLTESTTARGETNAME_2 = "billTestTarget.billTestTargetName = ? AND ";
    private static final String _FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_BILLTESTTARGETNAME_3 = "(billTestTarget.billTestTargetName IS NULL OR billTestTarget.billTestTargetName = '') AND ";
    private static final String _FINDER_COLUMN_BILLTESTTARGETBYTARGETNAME_COMPANYID_2 = "billTestTarget.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the bill test targets where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bill test targets
     */
    @Override
    public List<BillTestTarget> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of matching bill test targets
     */
    @Override
    public List<BillTestTarget> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bill test targets
     */
    @Override
    public List<BillTestTarget> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillTestTarget> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bill test targets where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bill test targets
     */
    @Override
    public List<BillTestTarget> findByCompanyId(long companyId, int start, int end, OrderByComparator<BillTestTarget> orderByComparator,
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
        List<BillTestTarget> list = null;
        if (useFinderCache)
        {
            list = (List<BillTestTarget>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BillTestTarget billTestTarget : list)
                {
                    if (companyId != billTestTarget.getCompanyId())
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
            sb.append(_SQL_SELECT_BILLTESTTARGET_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BillTestTargetModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BillTestTarget>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    @Override
    public BillTestTarget findByCompanyId_First(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
            throws NoSuchBillTestTargetException
    {
        BillTestTarget billTestTarget = fetchByCompanyId_First(companyId, orderByComparator);
        if (billTestTarget != null)
        {
            return billTestTarget;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillTestTargetException(sb.toString());
    }


    /**
     * Returns the first bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bill test target, or <code>null</code> if a matching
     *         bill test target could not be found
     */
    @Override
    public BillTestTarget fetchByCompanyId_First(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
    {
        List<BillTestTarget> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test target
     * @throws NoSuchBillTestTargetException if a matching bill test target could not be
     *             found
     */
    @Override
    public BillTestTarget findByCompanyId_Last(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
            throws NoSuchBillTestTargetException
    {
        BillTestTarget billTestTarget = fetchByCompanyId_Last(companyId, orderByComparator);
        if (billTestTarget != null)
        {
            return billTestTarget;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBillTestTargetException(sb.toString());
    }


    /**
     * Returns the last bill test target in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bill test target, or <code>null</code> if a matching bill
     *         test target could not be found
     */
    @Override
    public BillTestTarget fetchByCompanyId_Last(long companyId, OrderByComparator<BillTestTarget> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BillTestTarget> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bill test targets before and after the current bill test target in the
     * ordered set where companyId = &#63;.
     *
     * @param billTestTargetIndex the primary key of the current bill test target
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    @Override
    public BillTestTarget[] findByCompanyId_PrevAndNext(long billTestTargetIndex, long companyId, OrderByComparator<BillTestTarget> orderByComparator)
            throws NoSuchBillTestTargetException
    {
        BillTestTarget billTestTarget = findByPrimaryKey(billTestTargetIndex);
        Session session = null;
        try
        {
            session = openSession();
            BillTestTarget[] array = new BillTestTargetImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, billTestTarget, companyId, orderByComparator, true);
            array[1] = billTestTarget;
            array[2] = getByCompanyId_PrevAndNext(session, billTestTarget, companyId, orderByComparator, false);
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


    protected BillTestTarget getByCompanyId_PrevAndNext(Session session, BillTestTarget billTestTarget, long companyId,
            OrderByComparator<BillTestTarget> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BILLTESTTARGET_WHERE);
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
            sb.append(BillTestTargetModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(billTestTarget))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BillTestTarget> list = query.list();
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
     * Removes all the bill test targets where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BillTestTarget billTestTarget : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(billTestTarget);
        }
    }


    /**
     * Returns the number of bill test targets where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bill test targets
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
            sb.append(_SQL_COUNT_BILLTESTTARGET_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "billTestTarget.companyId = ?";


    public BillTestTargetPersistenceImpl()
    {
        setModelClass(BillTestTarget.class);
        setModelImplClass(BillTestTargetImpl.class);
        setModelPKClass(long.class);
        setTable(BillTestTargetTable.INSTANCE);
    }


    /**
     * Caches the bill test target in the entity cache if it is enabled.
     *
     * @param billTestTarget the bill test target
     */
    @Override
    public void cacheResult(BillTestTarget billTestTarget)
    {
        dummyEntityCache.putResult(BillTestTargetImpl.class, billTestTarget.getPrimaryKey(), billTestTarget);
        dummyFinderCache.putResult(_finderPathFetchByBillTestTargetByTargetName,
                new Object[]{billTestTarget.getBillTestTargetName(), billTestTarget.getCompanyId()}, billTestTarget);
    }


    /**
     * Caches the bill test targets in the entity cache if it is enabled.
     *
     * @param billTestTargets the bill test targets
     */
    @Override
    public void cacheResult(List<BillTestTarget> billTestTargets)
    {
        for (BillTestTarget billTestTarget : billTestTargets)
        {
            if (dummyEntityCache.getResult(BillTestTargetImpl.class, billTestTarget.getPrimaryKey()) == null)
            {
                cacheResult(billTestTarget);
            }
        }
    }


    /**
     * Clears the cache for all bill test targets.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BillTestTargetImpl.class);
        dummyFinderCache.clearCache(BillTestTargetImpl.class);
    }


    /**
     * Clears the cache for the bill test target.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BillTestTarget billTestTarget)
    {
        dummyEntityCache.removeResult(BillTestTargetImpl.class, billTestTarget);
    }


    @Override
    public void clearCache(List<BillTestTarget> billTestTargets)
    {
        for (BillTestTarget billTestTarget : billTestTargets)
        {
            dummyEntityCache.removeResult(BillTestTargetImpl.class, billTestTarget);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BillTestTargetImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BillTestTargetImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(BillTestTargetModelImpl billTestTargetModelImpl)
    {
        Object[] args = new Object[]{billTestTargetModelImpl.getBillTestTargetName(), billTestTargetModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByBillTestTargetByTargetName, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByBillTestTargetByTargetName, args, billTestTargetModelImpl);
    }


    /**
     * Creates a new bill test target with the primary key. Does not add the bill test
     * target to the database.
     *
     * @param billTestTargetIndex the primary key for the new bill test target
     * @return the new bill test target
     */
    @Override
    public BillTestTarget create(long billTestTargetIndex)
    {
        BillTestTarget billTestTarget = new BillTestTargetImpl();
        billTestTarget.setNew(true);
        billTestTarget.setPrimaryKey(billTestTargetIndex);
        billTestTarget.setCompanyId(CompanyThreadLocal.getCompanyId());
        return billTestTarget;
    }


    /**
     * Removes the bill test target with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target that was removed
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    @Override
    public BillTestTarget remove(long billTestTargetIndex) throws NoSuchBillTestTargetException
    {
        return remove((Serializable) billTestTargetIndex);
    }


    /**
     * Removes the bill test target with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the bill test target
     * @return the bill test target that was removed
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    @Override
    public BillTestTarget remove(Serializable primaryKey) throws NoSuchBillTestTargetException
    {
        Session session = null;
        try
        {
            session = openSession();
            BillTestTarget billTestTarget = (BillTestTarget) session.get(BillTestTargetImpl.class, primaryKey);
            if (billTestTarget == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBillTestTargetException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(billTestTarget);
        }
        catch (NoSuchBillTestTargetException noSuchEntityException)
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
    protected BillTestTarget removeImpl(BillTestTarget billTestTarget)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(billTestTarget))
            {
                billTestTarget = (BillTestTarget) session.get(BillTestTargetImpl.class, billTestTarget.getPrimaryKeyObj());
            }
            if (billTestTarget != null)
            {
                session.delete(billTestTarget);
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
        if (billTestTarget != null)
        {
            clearCache(billTestTarget);
        }
        return billTestTarget;
    }


    @Override
    public BillTestTarget updateImpl(BillTestTarget billTestTarget)
    {
        boolean isNew = billTestTarget.isNew();
        if (!(billTestTarget instanceof BillTestTargetModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(billTestTarget.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(billTestTarget);
                throw new IllegalArgumentException("Implement ModelWrapper in billTestTarget proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BillTestTarget implementation " + billTestTarget.getClass());
        }
        BillTestTargetModelImpl billTestTargetModelImpl = (BillTestTargetModelImpl) billTestTarget;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(billTestTarget);
            }
            else
            {
                billTestTarget = (BillTestTarget) session.merge(billTestTarget);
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
        dummyEntityCache.putResult(BillTestTargetImpl.class, billTestTargetModelImpl, false, true);
        cacheUniqueFindersCache(billTestTargetModelImpl);
        if (isNew)
        {
            billTestTarget.setNew(false);
        }
        billTestTarget.resetOriginalValues();
        return billTestTarget;
    }


    /**
     * Returns the bill test target with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bill test target
     * @return the bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    @Override
    public BillTestTarget findByPrimaryKey(Serializable primaryKey) throws NoSuchBillTestTargetException
    {
        BillTestTarget billTestTarget = fetchByPrimaryKey(primaryKey);
        if (billTestTarget == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBillTestTargetException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return billTestTarget;
    }


    /**
     * Returns the bill test target with the primary key or throws a
     * <code>NoSuchBillTestTargetException</code> if it could not be found.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target
     * @throws NoSuchBillTestTargetException if a bill test target with the primary key
     *             could not be found
     */
    @Override
    public BillTestTarget findByPrimaryKey(long billTestTargetIndex) throws NoSuchBillTestTargetException
    {
        return findByPrimaryKey((Serializable) billTestTargetIndex);
    }


    /**
     * Returns the bill test target with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param billTestTargetIndex the primary key of the bill test target
     * @return the bill test target, or <code>null</code> if a bill test target with the
     *         primary key could not be found
     */
    @Override
    public BillTestTarget fetchByPrimaryKey(long billTestTargetIndex)
    {
        return fetchByPrimaryKey((Serializable) billTestTargetIndex);
    }


    /**
     * Returns all the bill test targets.
     *
     * @return the bill test targets
     */
    @Override
    public List<BillTestTarget> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @return the range of bill test targets
     */
    @Override
    public List<BillTestTarget> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bill test targets
     */
    @Override
    public List<BillTestTarget> findAll(int start, int end, OrderByComparator<BillTestTarget> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bill test targets.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillTestTargetModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bill test targets
     * @param end the upper bound of the range of bill test targets (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bill test targets
     */
    @Override
    public List<BillTestTarget> findAll(int start, int end, OrderByComparator<BillTestTarget> orderByComparator, boolean useFinderCache)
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
        List<BillTestTarget> list = null;
        if (useFinderCache)
        {
            list = (List<BillTestTarget>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BILLTESTTARGET);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BILLTESTTARGET;
                sql = sql.concat(BillTestTargetModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BillTestTarget>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the bill test targets from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BillTestTarget billTestTarget : findAll())
        {
            remove(billTestTarget);
        }
    }


    /**
     * Returns the number of bill test targets.
     *
     * @return the number of bill test targets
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
                Query query = session.createQuery(_SQL_COUNT_BILLTESTTARGET);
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
        return "billTestTargetIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BILLTESTTARGET;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BillTestTargetModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bill test target persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BillTestTargetModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByBillTestTargetByTargetName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBillTestTargetByTargetName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"billTestTargetName", "companyId"}, true);
        _finderPathCountByBillTestTargetByTargetName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBillTestTargetByTargetName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"billTestTargetName", "companyId"}, false);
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
        dummyEntityCache.removeCache(BillTestTargetImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_BILLTESTTARGET = "SELECT billTestTarget FROM BillTestTarget billTestTarget";
    private static final String _SQL_SELECT_BILLTESTTARGET_WHERE = "SELECT billTestTarget FROM BillTestTarget billTestTarget WHERE ";
    private static final String _SQL_COUNT_BILLTESTTARGET = "SELECT COUNT(billTestTarget) FROM BillTestTarget billTestTarget";
    private static final String _SQL_COUNT_BILLTESTTARGET_WHERE = "SELECT COUNT(billTestTarget) FROM BillTestTarget billTestTarget WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "billTestTarget.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BillTestTarget exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BillTestTarget exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BillTestTargetPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BillTestTargetModelArgumentsResolver implements ArgumentsResolver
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
            BillTestTargetModelImpl billTestTargetModelImpl = (BillTestTargetModelImpl) baseModel;
            long columnBitmask = billTestTargetModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(billTestTargetModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= billTestTargetModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(billTestTargetModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BillTestTargetImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BillTestTargetTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BillTestTargetModelImpl billTestTargetModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = billTestTargetModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = billTestTargetModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}