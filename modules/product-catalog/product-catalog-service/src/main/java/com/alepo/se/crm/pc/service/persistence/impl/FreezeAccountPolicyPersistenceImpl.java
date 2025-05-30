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

import com.alepo.se.crm.pc.exception.NoSuchFreezeAccountPolicyException;
import com.alepo.se.crm.pc.model.FreezeAccountPolicy;
import com.alepo.se.crm.pc.model.FreezeAccountPolicyTable;
import com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyImpl;
import com.alepo.se.crm.pc.model.impl.FreezeAccountPolicyModelImpl;
import com.alepo.se.crm.pc.service.persistence.FreezeAccountPolicyPersistence;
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
 * The persistence implementation for the freeze account policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {FreezeAccountPolicyPersistence.class, BasePersistence.class})
public class FreezeAccountPolicyPersistenceImpl extends BasePersistenceImpl<FreezeAccountPolicy> implements FreezeAccountPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>FreezeAccountPolicyUtil</code> to access the freeze account policy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = FreezeAccountPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByFreezeAccountPolicyName;
    private FinderPath _finderPathCountByFreezeAccountPolicyName;


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or throws a <code>NoSuchFreezeAccountPolicyException</code> if it
     * could not be found.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    @Override
    public FreezeAccountPolicy findByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId) throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = fetchByFreezeAccountPolicyName(freezeAccountPolicyName, companyId);
        if (freezeAccountPolicy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("freezeAccountPolicyName=");
            sb.append(freezeAccountPolicyName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchFreezeAccountPolicyException(sb.toString());
        }
        return freezeAccountPolicy;
    }


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
    {
        return fetchByFreezeAccountPolicyName(freezeAccountPolicyName, companyId, true);
    }


    /**
     * Returns the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId, boolean useFinderCache)
    {
        freezeAccountPolicyName = Objects.toString(freezeAccountPolicyName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{freezeAccountPolicyName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByFreezeAccountPolicyName, finderArgs);
        }
        if (result instanceof FreezeAccountPolicy)
        {
            FreezeAccountPolicy freezeAccountPolicy = (FreezeAccountPolicy) result;
            if (!Objects.equals(freezeAccountPolicyName, freezeAccountPolicy.getFreezeAccountPolicyName())
                    || (companyId != freezeAccountPolicy.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_FREEZEACCOUNTPOLICY_WHERE);
            boolean bindFreezeAccountPolicyName = false;
            if (freezeAccountPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_FREEZEACCOUNTPOLICYNAME_3);
            }
            else
            {
                bindFreezeAccountPolicyName = true;
                sb.append(_FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_FREEZEACCOUNTPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindFreezeAccountPolicyName)
                {
                    queryPos.add(freezeAccountPolicyName);
                }
                queryPos.add(companyId);
                List<FreezeAccountPolicy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByFreezeAccountPolicyName, finderArgs, list);
                    }
                }
                else
                {
                    FreezeAccountPolicy freezeAccountPolicy = list.get(0);
                    result = freezeAccountPolicy;
                    cacheResult(freezeAccountPolicy);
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
            return (FreezeAccountPolicy) result;
        }
    }


    /**
     * Removes the freeze account policy where freezeAccountPolicyName = &#63; and
     * companyId = &#63; from the database.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the freeze account policy that was removed
     */
    @Override
    public FreezeAccountPolicy removeByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
            throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = findByFreezeAccountPolicyName(freezeAccountPolicyName, companyId);
        return remove(freezeAccountPolicy);
    }


    /**
     * Returns the number of freeze account policies where freezeAccountPolicyName = &#63;
     * and companyId = &#63;.
     *
     * @param freezeAccountPolicyName the freeze account policy name
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    @Override
    public int countByFreezeAccountPolicyName(String freezeAccountPolicyName, long companyId)
    {
        freezeAccountPolicyName = Objects.toString(freezeAccountPolicyName, "");
        FinderPath finderPath = _finderPathCountByFreezeAccountPolicyName;
        Object[] finderArgs = new Object[]{freezeAccountPolicyName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_FREEZEACCOUNTPOLICY_WHERE);
            boolean bindFreezeAccountPolicyName = false;
            if (freezeAccountPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_FREEZEACCOUNTPOLICYNAME_3);
            }
            else
            {
                bindFreezeAccountPolicyName = true;
                sb.append(_FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_FREEZEACCOUNTPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindFreezeAccountPolicyName)
                {
                    queryPos.add(freezeAccountPolicyName);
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

    private static final String _FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_FREEZEACCOUNTPOLICYNAME_2 = "freezeAccountPolicy.freezeAccountPolicyName = ? AND ";
    private static final String _FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_FREEZEACCOUNTPOLICYNAME_3 = "(freezeAccountPolicy.freezeAccountPolicyName IS NULL OR freezeAccountPolicy.freezeAccountPolicyName = '') AND ";
    private static final String _FINDER_COLUMN_FREEZEACCOUNTPOLICYNAME_COMPANYID_2 = "freezeAccountPolicy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByActiveFreezePolicies;
    private FinderPath _finderPathWithoutPaginationFindByActiveFreezePolicies;
    private FinderPath _finderPathCountByActiveFreezePolicies;


    /**
     * Returns all the freeze account policies where active = &#63; and companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId)
    {
        return findByActiveFreezePolicies(active, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze account policies where active = &#63; and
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end)
    {
        return findByActiveFreezePolicies(active, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze account policies where active = &#63;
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return findByActiveFreezePolicies(active, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze account policies where active = &#63;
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByActiveFreezePolicies(boolean active, long companyId, int start, int end,
            OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByActiveFreezePolicies;
                finderArgs = new Object[]{active, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByActiveFreezePolicies;
            finderArgs = new Object[]{active, companyId, start, end, orderByComparator};
        }
        List<FreezeAccountPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeAccountPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FreezeAccountPolicy freezeAccountPolicy : list)
                {
                    if ((active != freezeAccountPolicy.isActive()) || (companyId != freezeAccountPolicy.getCompanyId()))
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
            sb.append(_SQL_SELECT_FREEZEACCOUNTPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVEFREEZEPOLICIES_ACTIVE_2);
            sb.append(_FINDER_COLUMN_ACTIVEFREEZEPOLICIES_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FreezeAccountPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(active);
                queryPos.add(companyId);
                list = (List<FreezeAccountPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    @Override
    public FreezeAccountPolicy findByActiveFreezePolicies_First(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = fetchByActiveFreezePolicies_First(active, companyId, orderByComparator);
        if (freezeAccountPolicy != null)
        {
            return freezeAccountPolicy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("active=");
        sb.append(active);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeAccountPolicyException(sb.toString());
    }


    /**
     * Returns the first freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy, or <code>null</code> if a
     *         matching freeze account policy could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByActiveFreezePolicies_First(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        List<FreezeAccountPolicy> list = findByActiveFreezePolicies(active, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    @Override
    public FreezeAccountPolicy findByActiveFreezePolicies_Last(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = fetchByActiveFreezePolicies_Last(active, companyId, orderByComparator);
        if (freezeAccountPolicy != null)
        {
            return freezeAccountPolicy;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("active=");
        sb.append(active);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeAccountPolicyException(sb.toString());
    }


    /**
     * Returns the last freeze account policy in the ordered set where active = &#63; and
     * companyId = &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByActiveFreezePolicies_Last(boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        int count = countByActiveFreezePolicies(active, companyId);
        if (count == 0)
        {
            return null;
        }
        List<FreezeAccountPolicy> list = findByActiveFreezePolicies(active, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the freeze account policies before and after the current freeze account
     * policy in the ordered set where active = &#63; and companyId = &#63;.
     *
     * @param freezeAccountPolicyIndex the primary key of the current freeze account
     *            policy
     * @param active the active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    @Override
    public FreezeAccountPolicy[] findByActiveFreezePolicies_PrevAndNext(long freezeAccountPolicyIndex, boolean active, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = findByPrimaryKey(freezeAccountPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            FreezeAccountPolicy[] array = new FreezeAccountPolicyImpl[3];
            array[0] = getByActiveFreezePolicies_PrevAndNext(session, freezeAccountPolicy, active, companyId, orderByComparator, true);
            array[1] = freezeAccountPolicy;
            array[2] = getByActiveFreezePolicies_PrevAndNext(session, freezeAccountPolicy, active, companyId, orderByComparator, false);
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


    protected FreezeAccountPolicy getByActiveFreezePolicies_PrevAndNext(Session session, FreezeAccountPolicy freezeAccountPolicy, boolean active,
            long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FREEZEACCOUNTPOLICY_WHERE);
        sb.append(_FINDER_COLUMN_ACTIVEFREEZEPOLICIES_ACTIVE_2);
        sb.append(_FINDER_COLUMN_ACTIVEFREEZEPOLICIES_COMPANYID_2);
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
            sb.append(FreezeAccountPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(active);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(freezeAccountPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FreezeAccountPolicy> list = query.list();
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
     * Removes all the freeze account policies where active = &#63; and companyId = &#63;
     * from the database.
     *
     * @param active the active
     * @param companyId the company ID
     */
    @Override
    public void removeByActiveFreezePolicies(boolean active, long companyId)
    {
        for (FreezeAccountPolicy freezeAccountPolicy : findByActiveFreezePolicies(active, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(freezeAccountPolicy);
        }
    }


    /**
     * Returns the number of freeze account policies where active = &#63; and companyId =
     * &#63;.
     *
     * @param active the active
     * @param companyId the company ID
     * @return the number of matching freeze account policies
     */
    @Override
    public int countByActiveFreezePolicies(boolean active, long companyId)
    {
        FinderPath finderPath = _finderPathCountByActiveFreezePolicies;
        Object[] finderArgs = new Object[]{active, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_FREEZEACCOUNTPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVEFREEZEPOLICIES_ACTIVE_2);
            sb.append(_FINDER_COLUMN_ACTIVEFREEZEPOLICIES_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(active);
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

    private static final String _FINDER_COLUMN_ACTIVEFREEZEPOLICIES_ACTIVE_2 = "freezeAccountPolicy.active = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVEFREEZEPOLICIES_COMPANYID_2 = "freezeAccountPolicy.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the freeze account policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze account policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze account policies where companyId =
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze account policies where companyId =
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
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<FreezeAccountPolicy> orderByComparator,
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
        List<FreezeAccountPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeAccountPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (FreezeAccountPolicy freezeAccountPolicy : list)
                {
                    if (companyId != freezeAccountPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_FREEZEACCOUNTPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(FreezeAccountPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<FreezeAccountPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    @Override
    public FreezeAccountPolicy findByCompanyId_First(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
            throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (freezeAccountPolicy != null)
        {
            return freezeAccountPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeAccountPolicyException(sb.toString());
    }


    /**
     * Returns the first freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching freeze account policy, or <code>null</code> if a
     *         matching freeze account policy could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByCompanyId_First(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        List<FreezeAccountPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a matching freeze account policy
     *             could not be found
     */
    @Override
    public FreezeAccountPolicy findByCompanyId_Last(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
            throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (freezeAccountPolicy != null)
        {
            return freezeAccountPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchFreezeAccountPolicyException(sb.toString());
    }


    /**
     * Returns the last freeze account policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching freeze account policy, or <code>null</code> if a matching
     *         freeze account policy could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<FreezeAccountPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the freeze account policies before and after the current freeze account
     * policy in the ordered set where companyId = &#63;.
     *
     * @param freezeAccountPolicyIndex the primary key of the current freeze account
     *            policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    @Override
    public FreezeAccountPolicy[] findByCompanyId_PrevAndNext(long freezeAccountPolicyIndex, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator) throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = findByPrimaryKey(freezeAccountPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            FreezeAccountPolicy[] array = new FreezeAccountPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, freezeAccountPolicy, companyId, orderByComparator, true);
            array[1] = freezeAccountPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, freezeAccountPolicy, companyId, orderByComparator, false);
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


    protected FreezeAccountPolicy getByCompanyId_PrevAndNext(Session session, FreezeAccountPolicy freezeAccountPolicy, long companyId,
            OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_FREEZEACCOUNTPOLICY_WHERE);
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
            sb.append(FreezeAccountPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(freezeAccountPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<FreezeAccountPolicy> list = query.list();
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
     * Removes all the freeze account policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (FreezeAccountPolicy freezeAccountPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(freezeAccountPolicy);
        }
    }


    /**
     * Returns the number of freeze account policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching freeze account policies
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
            sb.append(_SQL_COUNT_FREEZEACCOUNTPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "freezeAccountPolicy.companyId = ?";


    public FreezeAccountPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("freezeAccountPolicyIndex", "FreezeAccountPolicyIndex");
        dbColumnNames.put("freezeAccountPolicyName", "FreezeAccountPolicyName");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("maxFreezePeriod", "MaxFreezePeriod");
        dbColumnNames.put("minInterval", "MinInterval");
        dbColumnNames.put("maxTimesInYear", "MaxTimesInYear");
        dbColumnNames.put("fixedFreezeFee", "FixedFreezeFee");
        dbColumnNames.put("glCodeForFixedFreezeFee", "GlCodeForFixedFreezeFee");
        dbColumnNames.put("active", "Active");
        dbColumnNames.put("freezeFeePerBillingCycle", "FreezeFeePerBillingCycle");
        dbColumnNames.put("glCodePerBillingCycle", "GlCodePerBillingCycle");
        setDBColumnNames(dbColumnNames);
        setModelClass(FreezeAccountPolicy.class);
        setModelImplClass(FreezeAccountPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(FreezeAccountPolicyTable.INSTANCE);
    }


    /**
     * Caches the freeze account policy in the entity cache if it is enabled.
     *
     * @param freezeAccountPolicy the freeze account policy
     */
    @Override
    public void cacheResult(FreezeAccountPolicy freezeAccountPolicy)
    {
        entityCache.putResult(FreezeAccountPolicyImpl.class, freezeAccountPolicy.getPrimaryKey(), freezeAccountPolicy);
        finderCache.putResult(_finderPathFetchByFreezeAccountPolicyName,
                new Object[]{freezeAccountPolicy.getFreezeAccountPolicyName(), freezeAccountPolicy.getCompanyId()}, freezeAccountPolicy);
    }


    /**
     * Caches the freeze account policies in the entity cache if it is enabled.
     *
     * @param freezeAccountPolicies the freeze account policies
     */
    @Override
    public void cacheResult(List<FreezeAccountPolicy> freezeAccountPolicies)
    {
        for (FreezeAccountPolicy freezeAccountPolicy : freezeAccountPolicies)
        {
            if (entityCache.getResult(FreezeAccountPolicyImpl.class, freezeAccountPolicy.getPrimaryKey()) == null)
            {
                cacheResult(freezeAccountPolicy);
            }
        }
    }


    /**
     * Clears the cache for all freeze account policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(FreezeAccountPolicyImpl.class);
        finderCache.clearCache(FreezeAccountPolicyImpl.class);
    }


    /**
     * Clears the cache for the freeze account policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(FreezeAccountPolicy freezeAccountPolicy)
    {
        entityCache.removeResult(FreezeAccountPolicyImpl.class, freezeAccountPolicy);
    }


    @Override
    public void clearCache(List<FreezeAccountPolicy> freezeAccountPolicies)
    {
        for (FreezeAccountPolicy freezeAccountPolicy : freezeAccountPolicies)
        {
            entityCache.removeResult(FreezeAccountPolicyImpl.class, freezeAccountPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(FreezeAccountPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(FreezeAccountPolicyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(FreezeAccountPolicyModelImpl freezeAccountPolicyModelImpl)
    {
        Object[] args = new Object[]{freezeAccountPolicyModelImpl.getFreezeAccountPolicyName(), freezeAccountPolicyModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByFreezeAccountPolicyName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByFreezeAccountPolicyName, args, freezeAccountPolicyModelImpl);
    }


    /**
     * Creates a new freeze account policy with the primary key. Does not add the freeze
     * account policy to the database.
     *
     * @param freezeAccountPolicyIndex the primary key for the new freeze account policy
     * @return the new freeze account policy
     */
    @Override
    public FreezeAccountPolicy create(long freezeAccountPolicyIndex)
    {
        FreezeAccountPolicy freezeAccountPolicy = new FreezeAccountPolicyImpl();
        freezeAccountPolicy.setNew(true);
        freezeAccountPolicy.setPrimaryKey(freezeAccountPolicyIndex);
        freezeAccountPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return freezeAccountPolicy;
    }


    /**
     * Removes the freeze account policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy that was removed
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    @Override
    public FreezeAccountPolicy remove(long freezeAccountPolicyIndex) throws NoSuchFreezeAccountPolicyException
    {
        return remove((Serializable) freezeAccountPolicyIndex);
    }


    /**
     * Removes the freeze account policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the freeze account policy
     * @return the freeze account policy that was removed
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    @Override
    public FreezeAccountPolicy remove(Serializable primaryKey) throws NoSuchFreezeAccountPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            FreezeAccountPolicy freezeAccountPolicy = (FreezeAccountPolicy) session.get(FreezeAccountPolicyImpl.class, primaryKey);
            if (freezeAccountPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchFreezeAccountPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(freezeAccountPolicy);
        }
        catch (NoSuchFreezeAccountPolicyException noSuchEntityException)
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
    protected FreezeAccountPolicy removeImpl(FreezeAccountPolicy freezeAccountPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(freezeAccountPolicy))
            {
                freezeAccountPolicy = (FreezeAccountPolicy) session.get(FreezeAccountPolicyImpl.class, freezeAccountPolicy.getPrimaryKeyObj());
            }
            if (freezeAccountPolicy != null)
            {
                session.delete(freezeAccountPolicy);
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
        if (freezeAccountPolicy != null)
        {
            clearCache(freezeAccountPolicy);
        }
        return freezeAccountPolicy;
    }


    @Override
    public FreezeAccountPolicy updateImpl(FreezeAccountPolicy freezeAccountPolicy)
    {
        boolean isNew = freezeAccountPolicy.isNew();
        if (!(freezeAccountPolicy instanceof FreezeAccountPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(freezeAccountPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(freezeAccountPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in freezeAccountPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom FreezeAccountPolicy implementation " + freezeAccountPolicy.getClass());
        }
        FreezeAccountPolicyModelImpl freezeAccountPolicyModelImpl = (FreezeAccountPolicyModelImpl) freezeAccountPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(freezeAccountPolicy);
            }
            else
            {
                freezeAccountPolicy = (FreezeAccountPolicy) session.merge(freezeAccountPolicy);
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
        entityCache.putResult(FreezeAccountPolicyImpl.class, freezeAccountPolicyModelImpl, false, true);
        cacheUniqueFindersCache(freezeAccountPolicyModelImpl);
        if (isNew)
        {
            freezeAccountPolicy.setNew(false);
        }
        freezeAccountPolicy.resetOriginalValues();
        return freezeAccountPolicy;
    }


    /**
     * Returns the freeze account policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the freeze account policy
     * @return the freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    @Override
    public FreezeAccountPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchFreezeAccountPolicyException
    {
        FreezeAccountPolicy freezeAccountPolicy = fetchByPrimaryKey(primaryKey);
        if (freezeAccountPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchFreezeAccountPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return freezeAccountPolicy;
    }


    /**
     * Returns the freeze account policy with the primary key or throws a
     * <code>NoSuchFreezeAccountPolicyException</code> if it could not be found.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy
     * @throws NoSuchFreezeAccountPolicyException if a freeze account policy with the
     *             primary key could not be found
     */
    @Override
    public FreezeAccountPolicy findByPrimaryKey(long freezeAccountPolicyIndex) throws NoSuchFreezeAccountPolicyException
    {
        return findByPrimaryKey((Serializable) freezeAccountPolicyIndex);
    }


    /**
     * Returns the freeze account policy with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param freezeAccountPolicyIndex the primary key of the freeze account policy
     * @return the freeze account policy, or <code>null</code> if a freeze account policy
     *         with the primary key could not be found
     */
    @Override
    public FreezeAccountPolicy fetchByPrimaryKey(long freezeAccountPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) freezeAccountPolicyIndex);
    }


    /**
     * Returns all the freeze account policies.
     *
     * @return the freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @return the range of freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findAll(int start, int end, OrderByComparator<FreezeAccountPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the freeze account policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>FreezeAccountPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of freeze account policies
     * @param end the upper bound of the range of freeze account policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of freeze account policies
     */
    @Override
    public List<FreezeAccountPolicy> findAll(int start, int end, OrderByComparator<FreezeAccountPolicy> orderByComparator, boolean useFinderCache)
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
        List<FreezeAccountPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<FreezeAccountPolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_FREEZEACCOUNTPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_FREEZEACCOUNTPOLICY;
                sql = sql.concat(FreezeAccountPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<FreezeAccountPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the freeze account policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (FreezeAccountPolicy freezeAccountPolicy : findAll())
        {
            remove(freezeAccountPolicy);
        }
    }


    /**
     * Returns the number of freeze account policies.
     *
     * @return the number of freeze account policies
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
                Query query = session.createQuery(_SQL_COUNT_FREEZEACCOUNTPOLICY);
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
        return "FreezeAccountPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_FREEZEACCOUNTPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return FreezeAccountPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the freeze account policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new FreezeAccountPolicyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByFreezeAccountPolicyName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByFreezeAccountPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"FreezeAccountPolicyName", "companyId"}, true);
        _finderPathCountByFreezeAccountPolicyName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByFreezeAccountPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"FreezeAccountPolicyName", "companyId"}, false);
        _finderPathWithPaginationFindByActiveFreezePolicies = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByActiveFreezePolicies", new String[]{Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"Active", "companyId"}, true);
        _finderPathWithoutPaginationFindByActiveFreezePolicies = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByActiveFreezePolicies", new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"Active", "companyId"}, true);
        _finderPathCountByActiveFreezePolicies = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByActiveFreezePolicies",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"Active", "companyId"}, false);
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
        entityCache.removeCache(FreezeAccountPolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_FREEZEACCOUNTPOLICY = "SELECT freezeAccountPolicy FROM FreezeAccountPolicy freezeAccountPolicy";
    private static final String _SQL_SELECT_FREEZEACCOUNTPOLICY_WHERE = "SELECT freezeAccountPolicy FROM FreezeAccountPolicy freezeAccountPolicy WHERE ";
    private static final String _SQL_COUNT_FREEZEACCOUNTPOLICY = "SELECT COUNT(freezeAccountPolicy) FROM FreezeAccountPolicy freezeAccountPolicy";
    private static final String _SQL_COUNT_FREEZEACCOUNTPOLICY_WHERE = "SELECT COUNT(freezeAccountPolicy) FROM FreezeAccountPolicy freezeAccountPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "freezeAccountPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No FreezeAccountPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No FreezeAccountPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(FreezeAccountPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"freezeAccountPolicyIndex", "freezeAccountPolicyName", "description", "maxFreezePeriod", "minInterval",
                    "maxTimesInYear", "fixedFreezeFee", "glCodeForFixedFreezeFee", "active", "freezeFeePerBillingCycle", "glCodePerBillingCycle"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class FreezeAccountPolicyModelArgumentsResolver implements ArgumentsResolver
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
            FreezeAccountPolicyModelImpl freezeAccountPolicyModelImpl = (FreezeAccountPolicyModelImpl) baseModel;
            long columnBitmask = freezeAccountPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(freezeAccountPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= freezeAccountPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(freezeAccountPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return FreezeAccountPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return FreezeAccountPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(FreezeAccountPolicyModelImpl freezeAccountPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = freezeAccountPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = freezeAccountPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}