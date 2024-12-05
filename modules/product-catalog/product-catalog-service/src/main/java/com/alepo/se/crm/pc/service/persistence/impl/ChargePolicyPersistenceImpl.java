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

import com.alepo.se.crm.pc.exception.NoSuchChargePolicyException;
import com.alepo.se.crm.pc.model.ChargePolicy;
import com.alepo.se.crm.pc.model.ChargePolicyTable;
import com.alepo.se.crm.pc.model.impl.ChargePolicyImpl;
import com.alepo.se.crm.pc.model.impl.ChargePolicyModelImpl;
import com.alepo.se.crm.pc.service.persistence.ChargePolicyPersistence;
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
 * The persistence implementation for the charge policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ChargePolicyPersistence.class, BasePersistence.class})
public class ChargePolicyPersistenceImpl extends BasePersistenceImpl<ChargePolicy> implements ChargePolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ChargePolicyUtil</code> to access the charge policy persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ChargePolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByChargePolicyName;
    private FinderPath _finderPathCountByChargePolicyName;


    /**
     * Returns the charge policy where chargePolicyName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchChargePolicyException</code> if it could not be found.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    @Override
    public ChargePolicy findByChargePolicyName(String chargePolicyName, long companyId) throws NoSuchChargePolicyException
    {
        ChargePolicy chargePolicy = fetchByChargePolicyName(chargePolicyName, companyId);
        if (chargePolicy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("chargePolicyName=");
            sb.append(chargePolicyName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchChargePolicyException(sb.toString());
        }
        return chargePolicy;
    }


    /**
     * Returns the charge policy where chargePolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    @Override
    public ChargePolicy fetchByChargePolicyName(String chargePolicyName, long companyId)
    {
        return fetchByChargePolicyName(chargePolicyName, companyId, true);
    }


    /**
     * Returns the charge policy where chargePolicyName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    @Override
    public ChargePolicy fetchByChargePolicyName(String chargePolicyName, long companyId, boolean useFinderCache)
    {
        chargePolicyName = Objects.toString(chargePolicyName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{chargePolicyName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByChargePolicyName, finderArgs);
        }
        if (result instanceof ChargePolicy)
        {
            ChargePolicy chargePolicy = (ChargePolicy) result;
            if (!Objects.equals(chargePolicyName, chargePolicy.getChargePolicyName()) || (companyId != chargePolicy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_CHARGEPOLICY_WHERE);
            boolean bindChargePolicyName = false;
            if (chargePolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_CHARGEPOLICYNAME_CHARGEPOLICYNAME_3);
            }
            else
            {
                bindChargePolicyName = true;
                sb.append(_FINDER_COLUMN_CHARGEPOLICYNAME_CHARGEPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_CHARGEPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindChargePolicyName)
                {
                    queryPos.add(chargePolicyName);
                }
                queryPos.add(companyId);
                List<ChargePolicy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByChargePolicyName, finderArgs, list);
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
                                finderArgs = new Object[]{chargePolicyName, companyId};
                            }
                            _log.warn("ChargePolicyPersistenceImpl.fetchByChargePolicyName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ChargePolicy chargePolicy = list.get(0);
                    result = chargePolicy;
                    cacheResult(chargePolicy);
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
            return (ChargePolicy) result;
        }
    }


    /**
     * Removes the charge policy where chargePolicyName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the charge policy that was removed
     */
    @Override
    public ChargePolicy removeByChargePolicyName(String chargePolicyName, long companyId) throws NoSuchChargePolicyException
    {
        ChargePolicy chargePolicy = findByChargePolicyName(chargePolicyName, companyId);
        return remove(chargePolicy);
    }


    /**
     * Returns the number of charge policies where chargePolicyName = &#63; and companyId
     * = &#63;.
     *
     * @param chargePolicyName the charge policy name
     * @param companyId the company ID
     * @return the number of matching charge policies
     */
    @Override
    public int countByChargePolicyName(String chargePolicyName, long companyId)
    {
        chargePolicyName = Objects.toString(chargePolicyName, "");
        FinderPath finderPath = _finderPathCountByChargePolicyName;
        Object[] finderArgs = new Object[]{chargePolicyName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CHARGEPOLICY_WHERE);
            boolean bindChargePolicyName = false;
            if (chargePolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_CHARGEPOLICYNAME_CHARGEPOLICYNAME_3);
            }
            else
            {
                bindChargePolicyName = true;
                sb.append(_FINDER_COLUMN_CHARGEPOLICYNAME_CHARGEPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_CHARGEPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindChargePolicyName)
                {
                    queryPos.add(chargePolicyName);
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

    private static final String _FINDER_COLUMN_CHARGEPOLICYNAME_CHARGEPOLICYNAME_2 = "chargePolicy.chargePolicyName = ? AND ";
    private static final String _FINDER_COLUMN_CHARGEPOLICYNAME_CHARGEPOLICYNAME_3 = "(chargePolicy.chargePolicyName IS NULL OR chargePolicy.chargePolicyName = '') AND ";
    private static final String _FINDER_COLUMN_CHARGEPOLICYNAME_COMPANYID_2 = "chargePolicy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the charge policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching charge policies
     */
    @Override
    public List<ChargePolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the charge policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @return the range of matching charge policies
     */
    @Override
    public List<ChargePolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the charge policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching charge policies
     */
    @Override
    public List<ChargePolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChargePolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the charge policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching charge policies
     */
    @Override
    public List<ChargePolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<ChargePolicy> orderByComparator,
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
        List<ChargePolicy> list = null;
        if (useFinderCache)
        {
            list = (List<ChargePolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ChargePolicy chargePolicy : list)
                {
                    if (companyId != chargePolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_CHARGEPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ChargePolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ChargePolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    @Override
    public ChargePolicy findByCompanyId_First(long companyId, OrderByComparator<ChargePolicy> orderByComparator) throws NoSuchChargePolicyException
    {
        ChargePolicy chargePolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (chargePolicy != null)
        {
            return chargePolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChargePolicyException(sb.toString());
    }


    /**
     * Returns the first charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    @Override
    public ChargePolicy fetchByCompanyId_First(long companyId, OrderByComparator<ChargePolicy> orderByComparator)
    {
        List<ChargePolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching charge policy
     * @throws NoSuchChargePolicyException if a matching charge policy could not be found
     */
    @Override
    public ChargePolicy findByCompanyId_Last(long companyId, OrderByComparator<ChargePolicy> orderByComparator) throws NoSuchChargePolicyException
    {
        ChargePolicy chargePolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (chargePolicy != null)
        {
            return chargePolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchChargePolicyException(sb.toString());
    }


    /**
     * Returns the last charge policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching charge policy, or <code>null</code> if a matching charge
     *         policy could not be found
     */
    @Override
    public ChargePolicy fetchByCompanyId_Last(long companyId, OrderByComparator<ChargePolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ChargePolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the charge policies before and after the current charge policy in the
     * ordered set where companyId = &#63;.
     *
     * @param chargePolicyIndex the primary key of the current charge policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next charge policy
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    @Override
    public ChargePolicy[] findByCompanyId_PrevAndNext(long chargePolicyIndex, long companyId, OrderByComparator<ChargePolicy> orderByComparator)
            throws NoSuchChargePolicyException
    {
        ChargePolicy chargePolicy = findByPrimaryKey(chargePolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            ChargePolicy[] array = new ChargePolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, chargePolicy, companyId, orderByComparator, true);
            array[1] = chargePolicy;
            array[2] = getByCompanyId_PrevAndNext(session, chargePolicy, companyId, orderByComparator, false);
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


    protected ChargePolicy getByCompanyId_PrevAndNext(Session session, ChargePolicy chargePolicy, long companyId,
            OrderByComparator<ChargePolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CHARGEPOLICY_WHERE);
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
            sb.append(ChargePolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(chargePolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ChargePolicy> list = query.list();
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
     * Removes all the charge policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ChargePolicy chargePolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(chargePolicy);
        }
    }


    /**
     * Returns the number of charge policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching charge policies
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
            sb.append(_SQL_COUNT_CHARGEPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "chargePolicy.companyId = ?";


    public ChargePolicyPersistenceImpl()
    {
        setModelClass(ChargePolicy.class);
        setModelImplClass(ChargePolicyImpl.class);
        setModelPKClass(long.class);
        setTable(ChargePolicyTable.INSTANCE);
    }


    /**
     * Caches the charge policy in the entity cache if it is enabled.
     *
     * @param chargePolicy the charge policy
     */
    @Override
    public void cacheResult(ChargePolicy chargePolicy)
    {
        entityCache.putResult(ChargePolicyImpl.class, chargePolicy.getPrimaryKey(), chargePolicy);
        finderCache.putResult(_finderPathFetchByChargePolicyName, new Object[]{chargePolicy.getChargePolicyName(), chargePolicy.getCompanyId()},
                chargePolicy);
    }


    /**
     * Caches the charge policies in the entity cache if it is enabled.
     *
     * @param chargePolicies the charge policies
     */
    @Override
    public void cacheResult(List<ChargePolicy> chargePolicies)
    {
        for (ChargePolicy chargePolicy : chargePolicies)
        {
            if (entityCache.getResult(ChargePolicyImpl.class, chargePolicy.getPrimaryKey()) == null)
            {
                cacheResult(chargePolicy);
            }
        }
    }


    /**
     * Clears the cache for all charge policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ChargePolicyImpl.class);
        finderCache.clearCache(ChargePolicyImpl.class);
    }


    /**
     * Clears the cache for the charge policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ChargePolicy chargePolicy)
    {
        entityCache.removeResult(ChargePolicyImpl.class, chargePolicy);
    }


    @Override
    public void clearCache(List<ChargePolicy> chargePolicies)
    {
        for (ChargePolicy chargePolicy : chargePolicies)
        {
            entityCache.removeResult(ChargePolicyImpl.class, chargePolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ChargePolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ChargePolicyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ChargePolicyModelImpl chargePolicyModelImpl)
    {
        Object[] args = new Object[]{chargePolicyModelImpl.getChargePolicyName(), chargePolicyModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByChargePolicyName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByChargePolicyName, args, chargePolicyModelImpl);
    }


    /**
     * Creates a new charge policy with the primary key. Does not add the charge policy to
     * the database.
     *
     * @param chargePolicyIndex the primary key for the new charge policy
     * @return the new charge policy
     */
    @Override
    public ChargePolicy create(long chargePolicyIndex)
    {
        ChargePolicy chargePolicy = new ChargePolicyImpl();
        chargePolicy.setNew(true);
        chargePolicy.setPrimaryKey(chargePolicyIndex);
        chargePolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return chargePolicy;
    }


    /**
     * Removes the charge policy with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy that was removed
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    @Override
    public ChargePolicy remove(long chargePolicyIndex) throws NoSuchChargePolicyException
    {
        return remove((Serializable) chargePolicyIndex);
    }


    /**
     * Removes the charge policy with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the charge policy
     * @return the charge policy that was removed
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    @Override
    public ChargePolicy remove(Serializable primaryKey) throws NoSuchChargePolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            ChargePolicy chargePolicy = (ChargePolicy) session.get(ChargePolicyImpl.class, primaryKey);
            if (chargePolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchChargePolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(chargePolicy);
        }
        catch (NoSuchChargePolicyException noSuchEntityException)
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
    protected ChargePolicy removeImpl(ChargePolicy chargePolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(chargePolicy))
            {
                chargePolicy = (ChargePolicy) session.get(ChargePolicyImpl.class, chargePolicy.getPrimaryKeyObj());
            }
            if (chargePolicy != null)
            {
                session.delete(chargePolicy);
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
        if (chargePolicy != null)
        {
            clearCache(chargePolicy);
        }
        return chargePolicy;
    }


    @Override
    public ChargePolicy updateImpl(ChargePolicy chargePolicy)
    {
        boolean isNew = chargePolicy.isNew();
        if (!(chargePolicy instanceof ChargePolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(chargePolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(chargePolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in chargePolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ChargePolicy implementation " + chargePolicy.getClass());
        }
        ChargePolicyModelImpl chargePolicyModelImpl = (ChargePolicyModelImpl) chargePolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(chargePolicy);
            }
            else
            {
                chargePolicy = (ChargePolicy) session.merge(chargePolicy);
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
        entityCache.putResult(ChargePolicyImpl.class, chargePolicyModelImpl, false, true);
        cacheUniqueFindersCache(chargePolicyModelImpl);
        if (isNew)
        {
            chargePolicy.setNew(false);
        }
        chargePolicy.resetOriginalValues();
        return chargePolicy;
    }


    /**
     * Returns the charge policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the charge policy
     * @return the charge policy
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    @Override
    public ChargePolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchChargePolicyException
    {
        ChargePolicy chargePolicy = fetchByPrimaryKey(primaryKey);
        if (chargePolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchChargePolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return chargePolicy;
    }


    /**
     * Returns the charge policy with the primary key or throws a
     * <code>NoSuchChargePolicyException</code> if it could not be found.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy
     * @throws NoSuchChargePolicyException if a charge policy with the primary key could
     *             not be found
     */
    @Override
    public ChargePolicy findByPrimaryKey(long chargePolicyIndex) throws NoSuchChargePolicyException
    {
        return findByPrimaryKey((Serializable) chargePolicyIndex);
    }


    /**
     * Returns the charge policy with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param chargePolicyIndex the primary key of the charge policy
     * @return the charge policy, or <code>null</code> if a charge policy with the primary
     *         key could not be found
     */
    @Override
    public ChargePolicy fetchByPrimaryKey(long chargePolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) chargePolicyIndex);
    }


    /**
     * Returns all the charge policies.
     *
     * @return the charge policies
     */
    @Override
    public List<ChargePolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @return the range of charge policies
     */
    @Override
    public List<ChargePolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of charge policies
     */
    @Override
    public List<ChargePolicy> findAll(int start, int end, OrderByComparator<ChargePolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the charge policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ChargePolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of charge policies
     * @param end the upper bound of the range of charge policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of charge policies
     */
    @Override
    public List<ChargePolicy> findAll(int start, int end, OrderByComparator<ChargePolicy> orderByComparator, boolean useFinderCache)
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
        List<ChargePolicy> list = null;
        if (useFinderCache)
        {
            list = (List<ChargePolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CHARGEPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CHARGEPOLICY;
                sql = sql.concat(ChargePolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ChargePolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the charge policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ChargePolicy chargePolicy : findAll())
        {
            remove(chargePolicy);
        }
    }


    /**
     * Returns the number of charge policies.
     *
     * @return the number of charge policies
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
                Query query = session.createQuery(_SQL_COUNT_CHARGEPOLICY);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "chargePolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CHARGEPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ChargePolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the charge policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ChargePolicyModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByChargePolicyName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByChargePolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"chargePolicyName", "companyId"}, true);
        _finderPathCountByChargePolicyName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByChargePolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"chargePolicyName", "companyId"}, false);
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
        entityCache.removeCache(ChargePolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_CHARGEPOLICY = "SELECT chargePolicy FROM ChargePolicy chargePolicy";
    private static final String _SQL_SELECT_CHARGEPOLICY_WHERE = "SELECT chargePolicy FROM ChargePolicy chargePolicy WHERE ";
    private static final String _SQL_COUNT_CHARGEPOLICY = "SELECT COUNT(chargePolicy) FROM ChargePolicy chargePolicy";
    private static final String _SQL_COUNT_CHARGEPOLICY_WHERE = "SELECT COUNT(chargePolicy) FROM ChargePolicy chargePolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "chargePolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ChargePolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ChargePolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ChargePolicyPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ChargePolicyModelArgumentsResolver implements ArgumentsResolver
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
            ChargePolicyModelImpl chargePolicyModelImpl = (ChargePolicyModelImpl) baseModel;
            long columnBitmask = chargePolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(chargePolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= chargePolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(chargePolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ChargePolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ChargePolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ChargePolicyModelImpl chargePolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = chargePolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = chargePolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}