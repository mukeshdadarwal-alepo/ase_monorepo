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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.model.ProvisioningTargetsTable;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsImpl;
import com.alepo.se.crm.provisioning.model.impl.ProvisioningTargetsModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.ProvisioningTargetsPersistence;
import com.alepo.se.crm.provisioning.service.persistence.impl.constants.provisioningPersistenceConstants;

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
 * The persistence implementation for the provisioning targets service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ProvisioningTargetsPersistence.class, BasePersistence.class})
public class ProvisioningTargetsPersistenceImpl extends BasePersistenceImpl<ProvisioningTargets> implements ProvisioningTargetsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ProvisioningTargetsUtil</code> to access the provisioning targets
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ProvisioningTargetsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByprovisioningTargetName;
    private FinderPath _finderPathCountByprovisioningTargetName;


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; or throws a
     * <code>NoSuchProvisioningTargetsException</code> if it could not be found.
     *
     * @param provisioningTargetName the provisioning target name
     * @return the matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    @Override
    public ProvisioningTargets findByprovisioningTargetName(String provisioningTargetName) throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = fetchByprovisioningTargetName(provisioningTargetName);
        if (provisioningTargets == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("provisioningTargetName=");
            sb.append(provisioningTargetName);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchProvisioningTargetsException(sb.toString());
        }
        return provisioningTargets;
    }


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param provisioningTargetName the provisioning target name
     * @return the matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    @Override
    public ProvisioningTargets fetchByprovisioningTargetName(String provisioningTargetName)
    {
        return fetchByprovisioningTargetName(provisioningTargetName, true);
    }


    /**
     * Returns the provisioning targets where provisioningTargetName = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param provisioningTargetName the provisioning target name
     * @param useFinderCache whether to use the finder cache
     * @return the matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    @Override
    public ProvisioningTargets fetchByprovisioningTargetName(String provisioningTargetName, boolean useFinderCache)
    {
        provisioningTargetName = Objects.toString(provisioningTargetName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{provisioningTargetName};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByprovisioningTargetName, finderArgs);
        }
        if (result instanceof ProvisioningTargets)
        {
            ProvisioningTargets provisioningTargets = (ProvisioningTargets) result;
            if (!Objects.equals(provisioningTargetName, provisioningTargets.getProvisioningTargetName()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_PROVISIONINGTARGETS_WHERE);
            boolean bindProvisioningTargetName = false;
            if (provisioningTargetName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTARGETNAME_PROVISIONINGTARGETNAME_3);
            }
            else
            {
                bindProvisioningTargetName = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTARGETNAME_PROVISIONINGTARGETNAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTargetName)
                {
                    queryPos.add(provisioningTargetName);
                }
                List<ProvisioningTargets> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByprovisioningTargetName, finderArgs, list);
                    }
                }
                else
                {
                    ProvisioningTargets provisioningTargets = list.get(0);
                    result = provisioningTargets;
                    cacheResult(provisioningTargets);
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
            return (ProvisioningTargets) result;
        }
    }


    /**
     * Removes the provisioning targets where provisioningTargetName = &#63; from the
     * database.
     *
     * @param provisioningTargetName the provisioning target name
     * @return the provisioning targets that was removed
     */
    @Override
    public ProvisioningTargets removeByprovisioningTargetName(String provisioningTargetName) throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = findByprovisioningTargetName(provisioningTargetName);
        return remove(provisioningTargets);
    }


    /**
     * Returns the number of provisioning targetses where provisioningTargetName = &#63;.
     *
     * @param provisioningTargetName the provisioning target name
     * @return the number of matching provisioning targetses
     */
    @Override
    public int countByprovisioningTargetName(String provisioningTargetName)
    {
        provisioningTargetName = Objects.toString(provisioningTargetName, "");
        FinderPath finderPath = _finderPathCountByprovisioningTargetName;
        Object[] finderArgs = new Object[]{provisioningTargetName};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PROVISIONINGTARGETS_WHERE);
            boolean bindProvisioningTargetName = false;
            if (provisioningTargetName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_PROVISIONINGTARGETNAME_PROVISIONINGTARGETNAME_3);
            }
            else
            {
                bindProvisioningTargetName = true;
                sb.append(_FINDER_COLUMN_PROVISIONINGTARGETNAME_PROVISIONINGTARGETNAME_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindProvisioningTargetName)
                {
                    queryPos.add(provisioningTargetName);
                }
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

    private static final String _FINDER_COLUMN_PROVISIONINGTARGETNAME_PROVISIONINGTARGETNAME_2 = "provisioningTargets.provisioningTargetName = ?";
    private static final String _FINDER_COLUMN_PROVISIONINGTARGETNAME_PROVISIONINGTARGETNAME_3 = "(provisioningTargets.provisioningTargetName IS NULL OR provisioningTargets.provisioningTargetName = '')";
    private FinderPath _finderPathWithPaginationFindByStatus;
    private FinderPath _finderPathWithoutPaginationFindByStatus;
    private FinderPath _finderPathCountByStatus;


    /**
     * Returns all the provisioning targetses where active = &#63;.
     *
     * @param active the active
     * @return the matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByStatus(boolean active)
    {
        return findByStatus(active, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning targetses where active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByStatus(boolean active, int start, int end)
    {
        return findByStatus(active, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByStatus(boolean active, int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return findByStatus(active, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where active = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param active the active
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByStatus(boolean active, int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByStatus;
                finderArgs = new Object[]{active};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByStatus;
            finderArgs = new Object[]{active, start, end, orderByComparator};
        }
        List<ProvisioningTargets> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTargets>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningTargets provisioningTargets : list)
                {
                    if (active != provisioningTargets.isActive())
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
            sb.append(_SQL_SELECT_PROVISIONINGTARGETS_WHERE);
            sb.append(_FINDER_COLUMN_STATUS_ACTIVE_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningTargetsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(active);
                list = (List<ProvisioningTargets>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning targets in the ordered set where active = &#63;.
     *
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    @Override
    public ProvisioningTargets findByStatus_First(boolean active, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = fetchByStatus_First(active, orderByComparator);
        if (provisioningTargets != null)
        {
            return provisioningTargets;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("active=");
        sb.append(active);
        sb.append("}");
        throw new NoSuchProvisioningTargetsException(sb.toString());
    }


    /**
     * Returns the first provisioning targets in the ordered set where active = &#63;.
     *
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    @Override
    public ProvisioningTargets fetchByStatus_First(boolean active, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        List<ProvisioningTargets> list = findByStatus(active, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning targets in the ordered set where active = &#63;.
     *
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    @Override
    public ProvisioningTargets findByStatus_Last(boolean active, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = fetchByStatus_Last(active, orderByComparator);
        if (provisioningTargets != null)
        {
            return provisioningTargets;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("active=");
        sb.append(active);
        sb.append("}");
        throw new NoSuchProvisioningTargetsException(sb.toString());
    }


    /**
     * Returns the last provisioning targets in the ordered set where active = &#63;.
     *
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    @Override
    public ProvisioningTargets fetchByStatus_Last(boolean active, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        int count = countByStatus(active);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningTargets> list = findByStatus(active, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where active = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param active the active
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningTargets[] findByStatus_PrevAndNext(long provisioningTargetIndex, boolean active,
            OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = findByPrimaryKey(provisioningTargetIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTargets[] array = new ProvisioningTargetsImpl[3];
            array[0] = getByStatus_PrevAndNext(session, provisioningTargets, active, orderByComparator, true);
            array[1] = provisioningTargets;
            array[2] = getByStatus_PrevAndNext(session, provisioningTargets, active, orderByComparator, false);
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


    protected ProvisioningTargets getByStatus_PrevAndNext(Session session, ProvisioningTargets provisioningTargets, boolean active,
            OrderByComparator<ProvisioningTargets> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGTARGETS_WHERE);
        sb.append(_FINDER_COLUMN_STATUS_ACTIVE_2);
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
            sb.append(ProvisioningTargetsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(active);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningTargets))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningTargets> list = query.list();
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
     * Removes all the provisioning targetses where active = &#63; from the database.
     *
     * @param active the active
     */
    @Override
    public void removeByStatus(boolean active)
    {
        for (ProvisioningTargets provisioningTargets : findByStatus(active, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningTargets);
        }
    }


    /**
     * Returns the number of provisioning targetses where active = &#63;.
     *
     * @param active the active
     * @return the number of matching provisioning targetses
     */
    @Override
    public int countByStatus(boolean active)
    {
        FinderPath finderPath = _finderPathCountByStatus;
        Object[] finderArgs = new Object[]{active};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PROVISIONINGTARGETS_WHERE);
            sb.append(_FINDER_COLUMN_STATUS_ACTIVE_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(active);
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

    private static final String _FINDER_COLUMN_STATUS_ACTIVE_2 = "provisioningTargets.active = ?";
    private FinderPath _finderPathWithPaginationFindByIsAsync;
    private FinderPath _finderPathWithoutPaginationFindByIsAsync;
    private FinderPath _finderPathCountByIsAsync;


    /**
     * Returns all the provisioning targetses where async = &#63;.
     *
     * @param async the async
     * @return the matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByIsAsync(boolean async)
    {
        return findByIsAsync(async, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning targetses where async = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByIsAsync(boolean async, int start, int end)
    {
        return findByIsAsync(async, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where async = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByIsAsync(boolean async, int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return findByIsAsync(async, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning targetses where async = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param async the async
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findByIsAsync(boolean async, int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByIsAsync;
                finderArgs = new Object[]{async};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByIsAsync;
            finderArgs = new Object[]{async, start, end, orderByComparator};
        }
        List<ProvisioningTargets> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTargets>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningTargets provisioningTargets : list)
                {
                    if (async != provisioningTargets.isAsync())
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
            sb.append(_SQL_SELECT_PROVISIONINGTARGETS_WHERE);
            sb.append(_FINDER_COLUMN_ISASYNC_ASYNC_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningTargetsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(async);
                list = (List<ProvisioningTargets>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning targets in the ordered set where async = &#63;.
     *
     * @param async the async
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    @Override
    public ProvisioningTargets findByIsAsync_First(boolean async, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = fetchByIsAsync_First(async, orderByComparator);
        if (provisioningTargets != null)
        {
            return provisioningTargets;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("async=");
        sb.append(async);
        sb.append("}");
        throw new NoSuchProvisioningTargetsException(sb.toString());
    }


    /**
     * Returns the first provisioning targets in the ordered set where async = &#63;.
     *
     * @param async the async
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    @Override
    public ProvisioningTargets fetchByIsAsync_First(boolean async, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        List<ProvisioningTargets> list = findByIsAsync(async, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning targets in the ordered set where async = &#63;.
     *
     * @param async the async
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets
     * @throws NoSuchProvisioningTargetsException if a matching provisioning targets could
     *             not be found
     */
    @Override
    public ProvisioningTargets findByIsAsync_Last(boolean async, OrderByComparator<ProvisioningTargets> orderByComparator)
            throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = fetchByIsAsync_Last(async, orderByComparator);
        if (provisioningTargets != null)
        {
            return provisioningTargets;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("async=");
        sb.append(async);
        sb.append("}");
        throw new NoSuchProvisioningTargetsException(sb.toString());
    }


    /**
     * Returns the last provisioning targets in the ordered set where async = &#63;.
     *
     * @param async the async
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning targets, or <code>null</code> if a matching
     *         provisioning targets could not be found
     */
    @Override
    public ProvisioningTargets fetchByIsAsync_Last(boolean async, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        int count = countByIsAsync(async);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningTargets> list = findByIsAsync(async, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning targetses before and after the current provisioning
     * targets in the ordered set where async = &#63;.
     *
     * @param provisioningTargetIndex the primary key of the current provisioning targets
     * @param async the async
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningTargets[] findByIsAsync_PrevAndNext(long provisioningTargetIndex, boolean async,
            OrderByComparator<ProvisioningTargets> orderByComparator) throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = findByPrimaryKey(provisioningTargetIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTargets[] array = new ProvisioningTargetsImpl[3];
            array[0] = getByIsAsync_PrevAndNext(session, provisioningTargets, async, orderByComparator, true);
            array[1] = provisioningTargets;
            array[2] = getByIsAsync_PrevAndNext(session, provisioningTargets, async, orderByComparator, false);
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


    protected ProvisioningTargets getByIsAsync_PrevAndNext(Session session, ProvisioningTargets provisioningTargets, boolean async,
            OrderByComparator<ProvisioningTargets> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGTARGETS_WHERE);
        sb.append(_FINDER_COLUMN_ISASYNC_ASYNC_2);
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
            sb.append(ProvisioningTargetsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(async);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningTargets))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningTargets> list = query.list();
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
     * Removes all the provisioning targetses where async = &#63; from the database.
     *
     * @param async the async
     */
    @Override
    public void removeByIsAsync(boolean async)
    {
        for (ProvisioningTargets provisioningTargets : findByIsAsync(async, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningTargets);
        }
    }


    /**
     * Returns the number of provisioning targetses where async = &#63;.
     *
     * @param async the async
     * @return the number of matching provisioning targetses
     */
    @Override
    public int countByIsAsync(boolean async)
    {
        FinderPath finderPath = _finderPathCountByIsAsync;
        Object[] finderArgs = new Object[]{async};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PROVISIONINGTARGETS_WHERE);
            sb.append(_FINDER_COLUMN_ISASYNC_ASYNC_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(async);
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

    private static final String _FINDER_COLUMN_ISASYNC_ASYNC_2 = "provisioningTargets.async = ?";


    public ProvisioningTargetsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("targetDescription", "description");
        dbColumnNames.put("encryptedWebServiceEndPointPassword", "webServiceEndPointPassword");
        dbColumnNames.put("basicAuth", "BasicAuth");
        setDBColumnNames(dbColumnNames);
        setModelClass(ProvisioningTargets.class);
        setModelImplClass(ProvisioningTargetsImpl.class);
        setModelPKClass(long.class);
        setTable(ProvisioningTargetsTable.INSTANCE);
    }


    /**
     * Caches the provisioning targets in the entity cache if it is enabled.
     *
     * @param provisioningTargets the provisioning targets
     */
    @Override
    public void cacheResult(ProvisioningTargets provisioningTargets)
    {
        entityCache.putResult(ProvisioningTargetsImpl.class, provisioningTargets.getPrimaryKey(), provisioningTargets);
        finderCache.putResult(_finderPathFetchByprovisioningTargetName, new Object[]{provisioningTargets.getProvisioningTargetName()},
                provisioningTargets);
    }


    /**
     * Caches the provisioning targetses in the entity cache if it is enabled.
     *
     * @param provisioningTargetses the provisioning targetses
     */
    @Override
    public void cacheResult(List<ProvisioningTargets> provisioningTargetses)
    {
        for (ProvisioningTargets provisioningTargets : provisioningTargetses)
        {
            if (entityCache.getResult(ProvisioningTargetsImpl.class, provisioningTargets.getPrimaryKey()) == null)
            {
                cacheResult(provisioningTargets);
            }
        }
    }


    /**
     * Clears the cache for all provisioning targetses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ProvisioningTargetsImpl.class);
        finderCache.clearCache(ProvisioningTargetsImpl.class);
    }


    /**
     * Clears the cache for the provisioning targets.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ProvisioningTargets provisioningTargets)
    {
        entityCache.removeResult(ProvisioningTargetsImpl.class, provisioningTargets);
    }


    @Override
    public void clearCache(List<ProvisioningTargets> provisioningTargetses)
    {
        for (ProvisioningTargets provisioningTargets : provisioningTargetses)
        {
            entityCache.removeResult(ProvisioningTargetsImpl.class, provisioningTargets);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ProvisioningTargetsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ProvisioningTargetsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ProvisioningTargetsModelImpl provisioningTargetsModelImpl)
    {
        Object[] args = new Object[]{provisioningTargetsModelImpl.getProvisioningTargetName()};
        finderCache.putResult(_finderPathCountByprovisioningTargetName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByprovisioningTargetName, args, provisioningTargetsModelImpl);
    }


    /**
     * Creates a new provisioning targets with the primary key. Does not add the
     * provisioning targets to the database.
     *
     * @param provisioningTargetIndex the primary key for the new provisioning targets
     * @return the new provisioning targets
     */
    @Override
    public ProvisioningTargets create(long provisioningTargetIndex)
    {
        ProvisioningTargets provisioningTargets = new ProvisioningTargetsImpl();
        provisioningTargets.setNew(true);
        provisioningTargets.setPrimaryKey(provisioningTargetIndex);
        return provisioningTargets;
    }


    /**
     * Removes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningTargets remove(long provisioningTargetIndex) throws NoSuchProvisioningTargetsException
    {
        return remove((Serializable) provisioningTargetIndex);
    }


    /**
     * Removes the provisioning targets with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the provisioning targets
     * @return the provisioning targets that was removed
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningTargets remove(Serializable primaryKey) throws NoSuchProvisioningTargetsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTargets provisioningTargets = (ProvisioningTargets) session.get(ProvisioningTargetsImpl.class, primaryKey);
            if (provisioningTargets == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchProvisioningTargetsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(provisioningTargets);
        }
        catch (NoSuchProvisioningTargetsException noSuchEntityException)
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
    protected ProvisioningTargets removeImpl(ProvisioningTargets provisioningTargets)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(provisioningTargets))
            {
                provisioningTargets = (ProvisioningTargets) session.get(ProvisioningTargetsImpl.class, provisioningTargets.getPrimaryKeyObj());
            }
            if (provisioningTargets != null)
            {
                session.delete(provisioningTargets);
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
        if (provisioningTargets != null)
        {
            clearCache(provisioningTargets);
        }
        return provisioningTargets;
    }


    @Override
    public ProvisioningTargets updateImpl(ProvisioningTargets provisioningTargets)
    {
        boolean isNew = provisioningTargets.isNew();
        if (!(provisioningTargets instanceof ProvisioningTargetsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(provisioningTargets.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(provisioningTargets);
                throw new IllegalArgumentException("Implement ModelWrapper in provisioningTargets proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ProvisioningTargets implementation " + provisioningTargets.getClass());
        }
        ProvisioningTargetsModelImpl provisioningTargetsModelImpl = (ProvisioningTargetsModelImpl) provisioningTargets;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(provisioningTargets);
            }
            else
            {
                provisioningTargets = (ProvisioningTargets) session.merge(provisioningTargets);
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
        entityCache.putResult(ProvisioningTargetsImpl.class, provisioningTargetsModelImpl, false, true);
        cacheUniqueFindersCache(provisioningTargetsModelImpl);
        if (isNew)
        {
            provisioningTargets.setNew(false);
        }
        provisioningTargets.resetOriginalValues();
        return provisioningTargets;
    }


    /**
     * Returns the provisioning targets with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningTargets findByPrimaryKey(Serializable primaryKey) throws NoSuchProvisioningTargetsException
    {
        ProvisioningTargets provisioningTargets = fetchByPrimaryKey(primaryKey);
        if (provisioningTargets == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchProvisioningTargetsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return provisioningTargets;
    }


    /**
     * Returns the provisioning targets with the primary key or throws a
     * <code>NoSuchProvisioningTargetsException</code> if it could not be found.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets
     * @throws NoSuchProvisioningTargetsException if a provisioning targets with the
     *             primary key could not be found
     */
    @Override
    public ProvisioningTargets findByPrimaryKey(long provisioningTargetIndex) throws NoSuchProvisioningTargetsException
    {
        return findByPrimaryKey((Serializable) provisioningTargetIndex);
    }


    /**
     * Returns the provisioning targets with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param provisioningTargetIndex the primary key of the provisioning targets
     * @return the provisioning targets, or <code>null</code> if a provisioning targets
     *         with the primary key could not be found
     */
    @Override
    public ProvisioningTargets fetchByPrimaryKey(long provisioningTargetIndex)
    {
        return fetchByPrimaryKey((Serializable) provisioningTargetIndex);
    }


    /**
     * Returns all the provisioning targetses.
     *
     * @return the provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @return the range of provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findAll(int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning targetses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ProvisioningTargetsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning targetses
     * @param end the upper bound of the range of provisioning targetses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning targetses
     */
    @Override
    public List<ProvisioningTargets> findAll(int start, int end, OrderByComparator<ProvisioningTargets> orderByComparator, boolean useFinderCache)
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
        List<ProvisioningTargets> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTargets>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROVISIONINGTARGETS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROVISIONINGTARGETS;
                sql = sql.concat(ProvisioningTargetsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ProvisioningTargets>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the provisioning targetses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ProvisioningTargets provisioningTargets : findAll())
        {
            remove(provisioningTargets);
        }
    }


    /**
     * Returns the number of provisioning targetses.
     *
     * @return the number of provisioning targetses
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
                Query query = session.createQuery(_SQL_COUNT_PROVISIONINGTARGETS);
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
        return "provisioningTargetIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROVISIONINGTARGETS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ProvisioningTargetsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the provisioning targets persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ProvisioningTargetsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByprovisioningTargetName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByprovisioningTargetName",
                new String[]{String.class.getName()}, new String[]{"provisioningTargetName"}, true);
        _finderPathCountByprovisioningTargetName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByprovisioningTargetName",
                new String[]{String.class.getName()}, new String[]{"provisioningTargetName"}, false);
        _finderPathWithPaginationFindByStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByStatus",
                new String[]{Boolean.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"active"}, true);
        _finderPathWithoutPaginationFindByStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByStatus",
                new String[]{Boolean.class.getName()}, new String[]{"active"}, true);
        _finderPathCountByStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByStatus", new String[]{Boolean.class.getName()},
                new String[]{"active"}, false);
        _finderPathWithPaginationFindByIsAsync = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByIsAsync",
                new String[]{Boolean.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"async"}, true);
        _finderPathWithoutPaginationFindByIsAsync = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByIsAsync",
                new String[]{Boolean.class.getName()}, new String[]{"async"}, true);
        _finderPathCountByIsAsync = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByIsAsync", new String[]{Boolean.class.getName()},
                new String[]{"async"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(ProvisioningTargetsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_PROVISIONINGTARGETS = "SELECT provisioningTargets FROM ProvisioningTargets provisioningTargets";
    private static final String _SQL_SELECT_PROVISIONINGTARGETS_WHERE = "SELECT provisioningTargets FROM ProvisioningTargets provisioningTargets WHERE ";
    private static final String _SQL_COUNT_PROVISIONINGTARGETS = "SELECT COUNT(provisioningTargets) FROM ProvisioningTargets provisioningTargets";
    private static final String _SQL_COUNT_PROVISIONINGTARGETS_WHERE = "SELECT COUNT(provisioningTargets) FROM ProvisioningTargets provisioningTargets WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "provisioningTargets.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ProvisioningTargets exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ProvisioningTargets exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ProvisioningTargetsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"targetDescription", "encryptedWebServiceEndPointPassword", "basicAuth"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ProvisioningTargetsModelArgumentsResolver implements ArgumentsResolver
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
            ProvisioningTargetsModelImpl provisioningTargetsModelImpl = (ProvisioningTargetsModelImpl) baseModel;
            long columnBitmask = provisioningTargetsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(provisioningTargetsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= provisioningTargetsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(provisioningTargetsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ProvisioningTargetsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ProvisioningTargetsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ProvisioningTargetsModelImpl provisioningTargetsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = provisioningTargetsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = provisioningTargetsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}