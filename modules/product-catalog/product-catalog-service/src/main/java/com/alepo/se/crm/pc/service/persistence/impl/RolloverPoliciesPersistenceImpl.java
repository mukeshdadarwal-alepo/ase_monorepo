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

import com.alepo.se.crm.pc.exception.NoSuchRolloverPoliciesException;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.model.RolloverPoliciesTable;
import com.alepo.se.crm.pc.model.impl.RolloverPoliciesImpl;
import com.alepo.se.crm.pc.model.impl.RolloverPoliciesModelImpl;
import com.alepo.se.crm.pc.service.persistence.RolloverPoliciesPersistence;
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
 * The persistence implementation for the rollover policies service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RolloverPoliciesPersistence.class, BasePersistence.class})
public class RolloverPoliciesPersistenceImpl extends BasePersistenceImpl<RolloverPolicies> implements RolloverPoliciesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RolloverPoliciesUtil</code> to access the rollover policies persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RolloverPoliciesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByRolloverPoliciesName;
    private FinderPath _finderPathCountByRolloverPoliciesName;


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or throws a <code>NoSuchRolloverPoliciesException</code> if it could not be
     * found.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    @Override
    public RolloverPolicies findByRolloverPoliciesName(String rolloverPolicyName, long companyId) throws NoSuchRolloverPoliciesException
    {
        RolloverPolicies rolloverPolicies = fetchByRolloverPoliciesName(rolloverPolicyName, companyId);
        if (rolloverPolicies == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("rolloverPolicyName=");
            sb.append(rolloverPolicyName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchRolloverPoliciesException(sb.toString());
        }
        return rolloverPolicies;
    }


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the matching rollover policies, or <code>null</code> if a matching rollover
     *         policies could not be found
     */
    @Override
    public RolloverPolicies fetchByRolloverPoliciesName(String rolloverPolicyName, long companyId)
    {
        return fetchByRolloverPoliciesName(rolloverPolicyName, companyId, true);
    }


    /**
     * Returns the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching rollover policies, or <code>null</code> if a matching rollover
     *         policies could not be found
     */
    @Override
    public RolloverPolicies fetchByRolloverPoliciesName(String rolloverPolicyName, long companyId, boolean useFinderCache)
    {
        rolloverPolicyName = Objects.toString(rolloverPolicyName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{rolloverPolicyName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByRolloverPoliciesName, finderArgs);
        }
        if (result instanceof RolloverPolicies)
        {
            RolloverPolicies rolloverPolicies = (RolloverPolicies) result;
            if (!Objects.equals(rolloverPolicyName, rolloverPolicies.getRolloverPolicyName()) || (companyId != rolloverPolicies.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_ROLLOVERPOLICIES_WHERE);
            boolean bindRolloverPolicyName = false;
            if (rolloverPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ROLLOVERPOLICIESNAME_ROLLOVERPOLICYNAME_3);
            }
            else
            {
                bindRolloverPolicyName = true;
                sb.append(_FINDER_COLUMN_ROLLOVERPOLICIESNAME_ROLLOVERPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_ROLLOVERPOLICIESNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRolloverPolicyName)
                {
                    queryPos.add(rolloverPolicyName);
                }
                queryPos.add(companyId);
                List<RolloverPolicies> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByRolloverPoliciesName, finderArgs, list);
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
                                finderArgs = new Object[]{rolloverPolicyName, companyId};
                            }
                            _log.warn("RolloverPoliciesPersistenceImpl.fetchByRolloverPoliciesName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    RolloverPolicies rolloverPolicies = list.get(0);
                    result = rolloverPolicies;
                    cacheResult(rolloverPolicies);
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
            return (RolloverPolicies) result;
        }
    }


    /**
     * Removes the rollover policies where rolloverPolicyName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the rollover policies that was removed
     */
    @Override
    public RolloverPolicies removeByRolloverPoliciesName(String rolloverPolicyName, long companyId) throws NoSuchRolloverPoliciesException
    {
        RolloverPolicies rolloverPolicies = findByRolloverPoliciesName(rolloverPolicyName, companyId);
        return remove(rolloverPolicies);
    }


    /**
     * Returns the number of rollover policieses where rolloverPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param rolloverPolicyName the rollover policy name
     * @param companyId the company ID
     * @return the number of matching rollover policieses
     */
    @Override
    public int countByRolloverPoliciesName(String rolloverPolicyName, long companyId)
    {
        rolloverPolicyName = Objects.toString(rolloverPolicyName, "");
        FinderPath finderPath = _finderPathCountByRolloverPoliciesName;
        Object[] finderArgs = new Object[]{rolloverPolicyName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_ROLLOVERPOLICIES_WHERE);
            boolean bindRolloverPolicyName = false;
            if (rolloverPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ROLLOVERPOLICIESNAME_ROLLOVERPOLICYNAME_3);
            }
            else
            {
                bindRolloverPolicyName = true;
                sb.append(_FINDER_COLUMN_ROLLOVERPOLICIESNAME_ROLLOVERPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_ROLLOVERPOLICIESNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindRolloverPolicyName)
                {
                    queryPos.add(rolloverPolicyName);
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

    private static final String _FINDER_COLUMN_ROLLOVERPOLICIESNAME_ROLLOVERPOLICYNAME_2 = "rolloverPolicies.rolloverPolicyName = ? AND ";
    private static final String _FINDER_COLUMN_ROLLOVERPOLICIESNAME_ROLLOVERPOLICYNAME_3 = "(rolloverPolicies.rolloverPolicyName IS NULL OR rolloverPolicies.rolloverPolicyName = '') AND ";
    private static final String _FINDER_COLUMN_ROLLOVERPOLICIESNAME_COMPANYID_2 = "rolloverPolicies.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the rollover policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching rollover policieses
     */
    @Override
    public List<RolloverPolicies> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @return the range of matching rollover policieses
     */
    @Override
    public List<RolloverPolicies> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rollover policieses
     */
    @Override
    public List<RolloverPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rollover policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching rollover policieses
     */
    @Override
    public List<RolloverPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<RolloverPolicies> orderByComparator,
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
        List<RolloverPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<RolloverPolicies>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RolloverPolicies rolloverPolicies : list)
                {
                    if (companyId != rolloverPolicies.getCompanyId())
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
            sb.append(_SQL_SELECT_ROLLOVERPOLICIES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RolloverPoliciesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RolloverPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    @Override
    public RolloverPolicies findByCompanyId_First(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
            throws NoSuchRolloverPoliciesException
    {
        RolloverPolicies rolloverPolicies = fetchByCompanyId_First(companyId, orderByComparator);
        if (rolloverPolicies != null)
        {
            return rolloverPolicies;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRolloverPoliciesException(sb.toString());
    }


    /**
     * Returns the first rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching rollover policies, or <code>null</code> if a matching
     *         rollover policies could not be found
     */
    @Override
    public RolloverPolicies fetchByCompanyId_First(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        List<RolloverPolicies> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rollover policies
     * @throws NoSuchRolloverPoliciesException if a matching rollover policies could not
     *             be found
     */
    @Override
    public RolloverPolicies findByCompanyId_Last(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
            throws NoSuchRolloverPoliciesException
    {
        RolloverPolicies rolloverPolicies = fetchByCompanyId_Last(companyId, orderByComparator);
        if (rolloverPolicies != null)
        {
            return rolloverPolicies;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRolloverPoliciesException(sb.toString());
    }


    /**
     * Returns the last rollover policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching rollover policies, or <code>null</code> if a matching
     *         rollover policies could not be found
     */
    @Override
    public RolloverPolicies fetchByCompanyId_Last(long companyId, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RolloverPolicies> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the rollover policieses before and after the current rollover policies in
     * the ordered set where companyId = &#63;.
     *
     * @param rolloverPolicyIndex the primary key of the current rollover policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    @Override
    public RolloverPolicies[] findByCompanyId_PrevAndNext(long rolloverPolicyIndex, long companyId,
            OrderByComparator<RolloverPolicies> orderByComparator) throws NoSuchRolloverPoliciesException
    {
        RolloverPolicies rolloverPolicies = findByPrimaryKey(rolloverPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            RolloverPolicies[] array = new RolloverPoliciesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, rolloverPolicies, companyId, orderByComparator, true);
            array[1] = rolloverPolicies;
            array[2] = getByCompanyId_PrevAndNext(session, rolloverPolicies, companyId, orderByComparator, false);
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


    protected RolloverPolicies getByCompanyId_PrevAndNext(Session session, RolloverPolicies rolloverPolicies, long companyId,
            OrderByComparator<RolloverPolicies> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ROLLOVERPOLICIES_WHERE);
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
            sb.append(RolloverPoliciesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(rolloverPolicies))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RolloverPolicies> list = query.list();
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
     * Removes all the rollover policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RolloverPolicies rolloverPolicies : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(rolloverPolicies);
        }
    }


    /**
     * Returns the number of rollover policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching rollover policieses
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
            sb.append(_SQL_COUNT_ROLLOVERPOLICIES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "rolloverPolicies.companyId = ?";


    public RolloverPoliciesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("rolloverPolicyIndex", "rolloverpolicyindex");
        dbColumnNames.put("rolloverPolicyName", "rolloverpolicyname");
        dbColumnNames.put("bankCategory", "bankcategory");
        dbColumnNames.put("rolloverAmountType", "rolloveramounttype");
        dbColumnNames.put("rolloverAmount", "rolloveramount");
        dbColumnNames.put("carryForwardRolloverAmountInto", "carryforwardrolloveramountinto");
        dbColumnNames.put("rolloverBank", "rolloverbank");
        dbColumnNames.put("maxBankLimit", "maxbanklimit");
        dbColumnNames.put("validFor", "validfor");
        dbColumnNames.put("carryForwardAcrossCycles", "carryforwardacrosscycles");
        setDBColumnNames(dbColumnNames);
        setModelClass(RolloverPolicies.class);
        setModelImplClass(RolloverPoliciesImpl.class);
        setModelPKClass(long.class);
        setTable(RolloverPoliciesTable.INSTANCE);
    }


    /**
     * Caches the rollover policies in the entity cache if it is enabled.
     *
     * @param rolloverPolicies the rollover policies
     */
    @Override
    public void cacheResult(RolloverPolicies rolloverPolicies)
    {
        entityCache.putResult(RolloverPoliciesImpl.class, rolloverPolicies.getPrimaryKey(), rolloverPolicies);
        finderCache.putResult(_finderPathFetchByRolloverPoliciesName,
                new Object[]{rolloverPolicies.getRolloverPolicyName(), rolloverPolicies.getCompanyId()}, rolloverPolicies);
    }


    /**
     * Caches the rollover policieses in the entity cache if it is enabled.
     *
     * @param rolloverPolicieses the rollover policieses
     */
    @Override
    public void cacheResult(List<RolloverPolicies> rolloverPolicieses)
    {
        for (RolloverPolicies rolloverPolicies : rolloverPolicieses)
        {
            if (entityCache.getResult(RolloverPoliciesImpl.class, rolloverPolicies.getPrimaryKey()) == null)
            {
                cacheResult(rolloverPolicies);
            }
        }
    }


    /**
     * Clears the cache for all rollover policieses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(RolloverPoliciesImpl.class);
        finderCache.clearCache(RolloverPoliciesImpl.class);
    }


    /**
     * Clears the cache for the rollover policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RolloverPolicies rolloverPolicies)
    {
        entityCache.removeResult(RolloverPoliciesImpl.class, rolloverPolicies);
    }


    @Override
    public void clearCache(List<RolloverPolicies> rolloverPolicieses)
    {
        for (RolloverPolicies rolloverPolicies : rolloverPolicieses)
        {
            entityCache.removeResult(RolloverPoliciesImpl.class, rolloverPolicies);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(RolloverPoliciesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(RolloverPoliciesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(RolloverPoliciesModelImpl rolloverPoliciesModelImpl)
    {
        Object[] args = new Object[]{rolloverPoliciesModelImpl.getRolloverPolicyName(), rolloverPoliciesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByRolloverPoliciesName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByRolloverPoliciesName, args, rolloverPoliciesModelImpl);
    }


    /**
     * Creates a new rollover policies with the primary key. Does not add the rollover
     * policies to the database.
     *
     * @param rolloverPolicyIndex the primary key for the new rollover policies
     * @return the new rollover policies
     */
    @Override
    public RolloverPolicies create(long rolloverPolicyIndex)
    {
        RolloverPolicies rolloverPolicies = new RolloverPoliciesImpl();
        rolloverPolicies.setNew(true);
        rolloverPolicies.setPrimaryKey(rolloverPolicyIndex);
        rolloverPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return rolloverPolicies;
    }


    /**
     * Removes the rollover policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies that was removed
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    @Override
    public RolloverPolicies remove(long rolloverPolicyIndex) throws NoSuchRolloverPoliciesException
    {
        return remove((Serializable) rolloverPolicyIndex);
    }


    /**
     * Removes the rollover policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the rollover policies
     * @return the rollover policies that was removed
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    @Override
    public RolloverPolicies remove(Serializable primaryKey) throws NoSuchRolloverPoliciesException
    {
        Session session = null;
        try
        {
            session = openSession();
            RolloverPolicies rolloverPolicies = (RolloverPolicies) session.get(RolloverPoliciesImpl.class, primaryKey);
            if (rolloverPolicies == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRolloverPoliciesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(rolloverPolicies);
        }
        catch (NoSuchRolloverPoliciesException noSuchEntityException)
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
    protected RolloverPolicies removeImpl(RolloverPolicies rolloverPolicies)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(rolloverPolicies))
            {
                rolloverPolicies = (RolloverPolicies) session.get(RolloverPoliciesImpl.class, rolloverPolicies.getPrimaryKeyObj());
            }
            if (rolloverPolicies != null)
            {
                session.delete(rolloverPolicies);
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
        if (rolloverPolicies != null)
        {
            clearCache(rolloverPolicies);
        }
        return rolloverPolicies;
    }


    @Override
    public RolloverPolicies updateImpl(RolloverPolicies rolloverPolicies)
    {
        boolean isNew = rolloverPolicies.isNew();
        if (!(rolloverPolicies instanceof RolloverPoliciesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(rolloverPolicies.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(rolloverPolicies);
                throw new IllegalArgumentException("Implement ModelWrapper in rolloverPolicies proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom RolloverPolicies implementation " + rolloverPolicies.getClass());
        }
        RolloverPoliciesModelImpl rolloverPoliciesModelImpl = (RolloverPoliciesModelImpl) rolloverPolicies;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(rolloverPolicies);
            }
            else
            {
                rolloverPolicies = (RolloverPolicies) session.merge(rolloverPolicies);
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
        entityCache.putResult(RolloverPoliciesImpl.class, rolloverPoliciesModelImpl, false, true);
        cacheUniqueFindersCache(rolloverPoliciesModelImpl);
        if (isNew)
        {
            rolloverPolicies.setNew(false);
        }
        rolloverPolicies.resetOriginalValues();
        return rolloverPolicies;
    }


    /**
     * Returns the rollover policies with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the rollover policies
     * @return the rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    @Override
    public RolloverPolicies findByPrimaryKey(Serializable primaryKey) throws NoSuchRolloverPoliciesException
    {
        RolloverPolicies rolloverPolicies = fetchByPrimaryKey(primaryKey);
        if (rolloverPolicies == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRolloverPoliciesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return rolloverPolicies;
    }


    /**
     * Returns the rollover policies with the primary key or throws a
     * <code>NoSuchRolloverPoliciesException</code> if it could not be found.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies
     * @throws NoSuchRolloverPoliciesException if a rollover policies with the primary key
     *             could not be found
     */
    @Override
    public RolloverPolicies findByPrimaryKey(long rolloverPolicyIndex) throws NoSuchRolloverPoliciesException
    {
        return findByPrimaryKey((Serializable) rolloverPolicyIndex);
    }


    /**
     * Returns the rollover policies with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param rolloverPolicyIndex the primary key of the rollover policies
     * @return the rollover policies, or <code>null</code> if a rollover policies with the
     *         primary key could not be found
     */
    @Override
    public RolloverPolicies fetchByPrimaryKey(long rolloverPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) rolloverPolicyIndex);
    }


    /**
     * Returns all the rollover policieses.
     *
     * @return the rollover policieses
     */
    @Override
    public List<RolloverPolicies> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @return the range of rollover policieses
     */
    @Override
    public List<RolloverPolicies> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of rollover policieses
     */
    @Override
    public List<RolloverPolicies> findAll(int start, int end, OrderByComparator<RolloverPolicies> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the rollover policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>RolloverPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of rollover policieses
     * @param end the upper bound of the range of rollover policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of rollover policieses
     */
    @Override
    public List<RolloverPolicies> findAll(int start, int end, OrderByComparator<RolloverPolicies> orderByComparator, boolean useFinderCache)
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
        List<RolloverPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<RolloverPolicies>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ROLLOVERPOLICIES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ROLLOVERPOLICIES;
                sql = sql.concat(RolloverPoliciesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RolloverPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the rollover policieses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RolloverPolicies rolloverPolicies : findAll())
        {
            remove(rolloverPolicies);
        }
    }


    /**
     * Returns the number of rollover policieses.
     *
     * @return the number of rollover policieses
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
                Query query = session.createQuery(_SQL_COUNT_ROLLOVERPOLICIES);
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
        return "rolloverpolicyindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ROLLOVERPOLICIES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RolloverPoliciesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the rollover policies persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new RolloverPoliciesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByRolloverPoliciesName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByRolloverPoliciesName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"rolloverpolicyname", "companyId"}, true);
        _finderPathCountByRolloverPoliciesName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRolloverPoliciesName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"rolloverpolicyname", "companyId"}, false);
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
        entityCache.removeCache(RolloverPoliciesImpl.class.getName());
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
    private static final String _SQL_SELECT_ROLLOVERPOLICIES = "SELECT rolloverPolicies FROM RolloverPolicies rolloverPolicies";
    private static final String _SQL_SELECT_ROLLOVERPOLICIES_WHERE = "SELECT rolloverPolicies FROM RolloverPolicies rolloverPolicies WHERE ";
    private static final String _SQL_COUNT_ROLLOVERPOLICIES = "SELECT COUNT(rolloverPolicies) FROM RolloverPolicies rolloverPolicies";
    private static final String _SQL_COUNT_ROLLOVERPOLICIES_WHERE = "SELECT COUNT(rolloverPolicies) FROM RolloverPolicies rolloverPolicies WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "rolloverPolicies.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RolloverPolicies exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RolloverPolicies exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RolloverPoliciesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"rolloverPolicyIndex", "rolloverPolicyName", "bankCategory", "rolloverAmountType", "rolloverAmount",
                    "carryForwardRolloverAmountInto", "rolloverBank", "maxBankLimit", "validFor", "carryForwardAcrossCycles"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RolloverPoliciesModelArgumentsResolver implements ArgumentsResolver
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
            RolloverPoliciesModelImpl rolloverPoliciesModelImpl = (RolloverPoliciesModelImpl) baseModel;
            long columnBitmask = rolloverPoliciesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(rolloverPoliciesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= rolloverPoliciesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(rolloverPoliciesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RolloverPoliciesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RolloverPoliciesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RolloverPoliciesModelImpl rolloverPoliciesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = rolloverPoliciesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = rolloverPoliciesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}