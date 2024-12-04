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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchZoneRateNamesException;
import com.alepo.se.crm.rc.model.ZoneRateNames;
import com.alepo.se.crm.rc.model.ZoneRateNamesTable;
import com.alepo.se.crm.rc.model.impl.ZoneRateNamesImpl;
import com.alepo.se.crm.rc.model.impl.ZoneRateNamesModelImpl;
import com.alepo.se.crm.rc.service.persistence.ZoneRateNamesPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the zone rate names service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ZoneRateNamesPersistence.class, BasePersistence.class})
public class ZoneRateNamesPersistenceImpl extends BasePersistenceImpl<ZoneRateNames> implements ZoneRateNamesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ZoneRateNamesUtil</code> to access the zone rate names persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ZoneRateNamesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByZoneRateName;
    private FinderPath _finderPathCountByZoneRateName;


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchZoneRateNamesException</code> if it could not be found.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    @Override
    public ZoneRateNames findByZoneRateName(String zoneRateName, long companyId) throws NoSuchZoneRateNamesException
    {
        ZoneRateNames zoneRateNames = fetchByZoneRateName(zoneRateName, companyId);
        if (zoneRateNames == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("zoneRateName=");
            sb.append(zoneRateName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchZoneRateNamesException(sb.toString());
        }
        return zoneRateNames;
    }


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the matching zone rate names, or <code>null</code> if a matching zone rate
     *         names could not be found
     */
    @Override
    public ZoneRateNames fetchByZoneRateName(String zoneRateName, long companyId)
    {
        return fetchByZoneRateName(zoneRateName, companyId, true);
    }


    /**
     * Returns the zone rate names where zoneRateName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching zone rate names, or <code>null</code> if a matching zone rate
     *         names could not be found
     */
    @Override
    public ZoneRateNames fetchByZoneRateName(String zoneRateName, long companyId, boolean useFinderCache)
    {
        zoneRateName = Objects.toString(zoneRateName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{zoneRateName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByZoneRateName, finderArgs);
        }
        if (result instanceof ZoneRateNames)
        {
            ZoneRateNames zoneRateNames = (ZoneRateNames) result;
            if (!Objects.equals(zoneRateName, zoneRateNames.getZoneRateName()) || (companyId != zoneRateNames.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_ZONERATENAMES_WHERE);
            boolean bindZoneRateName = false;
            if (zoneRateName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ZONERATENAME_ZONERATENAME_3);
            }
            else
            {
                bindZoneRateName = true;
                sb.append(_FINDER_COLUMN_ZONERATENAME_ZONERATENAME_2);
            }
            sb.append(_FINDER_COLUMN_ZONERATENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindZoneRateName)
                {
                    queryPos.add(zoneRateName);
                }
                queryPos.add(companyId);
                List<ZoneRateNames> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByZoneRateName, finderArgs, list);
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
                                finderArgs = new Object[]{zoneRateName, companyId};
                            }
                            _log.warn("ZoneRateNamesPersistenceImpl.fetchByZoneRateName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ZoneRateNames zoneRateNames = list.get(0);
                    result = zoneRateNames;
                    cacheResult(zoneRateNames);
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
            return (ZoneRateNames) result;
        }
    }


    /**
     * Removes the zone rate names where zoneRateName = &#63; and companyId = &#63; from
     * the database.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the zone rate names that was removed
     */
    @Override
    public ZoneRateNames removeByZoneRateName(String zoneRateName, long companyId) throws NoSuchZoneRateNamesException
    {
        ZoneRateNames zoneRateNames = findByZoneRateName(zoneRateName, companyId);
        return remove(zoneRateNames);
    }


    /**
     * Returns the number of zone rate nameses where zoneRateName = &#63; and companyId =
     * &#63;.
     *
     * @param zoneRateName the zone rate name
     * @param companyId the company ID
     * @return the number of matching zone rate nameses
     */
    @Override
    public int countByZoneRateName(String zoneRateName, long companyId)
    {
        zoneRateName = Objects.toString(zoneRateName, "");
        FinderPath finderPath = _finderPathCountByZoneRateName;
        Object[] finderArgs = new Object[]{zoneRateName, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_ZONERATENAMES_WHERE);
            boolean bindZoneRateName = false;
            if (zoneRateName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_ZONERATENAME_ZONERATENAME_3);
            }
            else
            {
                bindZoneRateName = true;
                sb.append(_FINDER_COLUMN_ZONERATENAME_ZONERATENAME_2);
            }
            sb.append(_FINDER_COLUMN_ZONERATENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindZoneRateName)
                {
                    queryPos.add(zoneRateName);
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

    private static final String _FINDER_COLUMN_ZONERATENAME_ZONERATENAME_2 = "zoneRateNames.zoneRateName = ? AND ";
    private static final String _FINDER_COLUMN_ZONERATENAME_ZONERATENAME_3 = "(zoneRateNames.zoneRateName IS NULL OR zoneRateNames.zoneRateName = '') AND ";
    private static final String _FINDER_COLUMN_ZONERATENAME_COMPANYID_2 = "zoneRateNames.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the zone rate nameses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of matching zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the zone rate nameses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRateNames> orderByComparator,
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
        List<ZoneRateNames> list = null;
        if (useFinderCache)
        {
            list = (List<ZoneRateNames>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ZoneRateNames zoneRateNames : list)
                {
                    if (companyId != zoneRateNames.getCompanyId())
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
            sb.append(_SQL_SELECT_ZONERATENAMES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ZoneRateNamesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ZoneRateNames>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    @Override
    public ZoneRateNames findByCompanyId_First(long companyId, OrderByComparator<ZoneRateNames> orderByComparator) throws NoSuchZoneRateNamesException
    {
        ZoneRateNames zoneRateNames = fetchByCompanyId_First(companyId, orderByComparator);
        if (zoneRateNames != null)
        {
            return zoneRateNames;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchZoneRateNamesException(sb.toString());
    }


    /**
     * Returns the first zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rate names, or <code>null</code> if a matching zone
     *         rate names could not be found
     */
    @Override
    public ZoneRateNames fetchByCompanyId_First(long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        List<ZoneRateNames> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rate names
     * @throws NoSuchZoneRateNamesException if a matching zone rate names could not be
     *             found
     */
    @Override
    public ZoneRateNames findByCompanyId_Last(long companyId, OrderByComparator<ZoneRateNames> orderByComparator) throws NoSuchZoneRateNamesException
    {
        ZoneRateNames zoneRateNames = fetchByCompanyId_Last(companyId, orderByComparator);
        if (zoneRateNames != null)
        {
            return zoneRateNames;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchZoneRateNamesException(sb.toString());
    }


    /**
     * Returns the last zone rate names in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rate names, or <code>null</code> if a matching zone
     *         rate names could not be found
     */
    @Override
    public ZoneRateNames fetchByCompanyId_Last(long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ZoneRateNames> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the zone rate nameses before and after the current zone rate names in the
     * ordered set where companyId = &#63;.
     *
     * @param zoneRateID the primary key of the current zone rate names
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    @Override
    public ZoneRateNames[] findByCompanyId_PrevAndNext(long zoneRateID, long companyId, OrderByComparator<ZoneRateNames> orderByComparator)
            throws NoSuchZoneRateNamesException
    {
        ZoneRateNames zoneRateNames = findByPrimaryKey(zoneRateID);
        Session session = null;
        try
        {
            session = openSession();
            ZoneRateNames[] array = new ZoneRateNamesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, zoneRateNames, companyId, orderByComparator, true);
            array[1] = zoneRateNames;
            array[2] = getByCompanyId_PrevAndNext(session, zoneRateNames, companyId, orderByComparator, false);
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


    protected ZoneRateNames getByCompanyId_PrevAndNext(Session session, ZoneRateNames zoneRateNames, long companyId,
            OrderByComparator<ZoneRateNames> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ZONERATENAMES_WHERE);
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
            sb.append(ZoneRateNamesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(zoneRateNames))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ZoneRateNames> list = query.list();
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
     * Removes all the zone rate nameses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ZoneRateNames zoneRateNames : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(zoneRateNames);
        }
    }


    /**
     * Returns the number of zone rate nameses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching zone rate nameses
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
            sb.append(_SQL_COUNT_ZONERATENAMES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "zoneRateNames.companyId = ?";


    public ZoneRateNamesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("zoneRateID", "ZoneRateID");
        dbColumnNames.put("zoneRateName", "ZoneRateName");
        dbColumnNames.put("zoneRateDescription", "ZoneRateDescription");
        dbColumnNames.put("affiliateIndex", "AffiliateIndex");
        dbColumnNames.put("isRoute", "IsRoute");
        setDBColumnNames(dbColumnNames);
        setModelClass(ZoneRateNames.class);
        setModelImplClass(ZoneRateNamesImpl.class);
        setModelPKClass(long.class);
        setTable(ZoneRateNamesTable.INSTANCE);
    }


    /**
     * Caches the zone rate names in the entity cache if it is enabled.
     *
     * @param zoneRateNames the zone rate names
     */
    @Override
    public void cacheResult(ZoneRateNames zoneRateNames)
    {
        dummyEntityCache.putResult(ZoneRateNamesImpl.class, zoneRateNames.getPrimaryKey(), zoneRateNames);
        dummyFinderCache.putResult(_finderPathFetchByZoneRateName, new Object[]{zoneRateNames.getZoneRateName(), zoneRateNames.getCompanyId()},
                zoneRateNames);
    }


    /**
     * Caches the zone rate nameses in the entity cache if it is enabled.
     *
     * @param zoneRateNameses the zone rate nameses
     */
    @Override
    public void cacheResult(List<ZoneRateNames> zoneRateNameses)
    {
        for (ZoneRateNames zoneRateNames : zoneRateNameses)
        {
            if (dummyEntityCache.getResult(ZoneRateNamesImpl.class, zoneRateNames.getPrimaryKey()) == null)
            {
                cacheResult(zoneRateNames);
            }
        }
    }


    /**
     * Clears the cache for all zone rate nameses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ZoneRateNamesImpl.class);
        dummyFinderCache.clearCache(ZoneRateNamesImpl.class);
    }


    /**
     * Clears the cache for the zone rate names.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ZoneRateNames zoneRateNames)
    {
        dummyEntityCache.removeResult(ZoneRateNamesImpl.class, zoneRateNames);
    }


    @Override
    public void clearCache(List<ZoneRateNames> zoneRateNameses)
    {
        for (ZoneRateNames zoneRateNames : zoneRateNameses)
        {
            dummyEntityCache.removeResult(ZoneRateNamesImpl.class, zoneRateNames);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ZoneRateNamesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ZoneRateNamesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ZoneRateNamesModelImpl zoneRateNamesModelImpl)
    {
        Object[] args = new Object[]{zoneRateNamesModelImpl.getZoneRateName(), zoneRateNamesModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByZoneRateName, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByZoneRateName, args, zoneRateNamesModelImpl);
    }


    /**
     * Creates a new zone rate names with the primary key. Does not add the zone rate
     * names to the database.
     *
     * @param zoneRateID the primary key for the new zone rate names
     * @return the new zone rate names
     */
    @Override
    public ZoneRateNames create(long zoneRateID)
    {
        ZoneRateNames zoneRateNames = new ZoneRateNamesImpl();
        zoneRateNames.setNew(true);
        zoneRateNames.setPrimaryKey(zoneRateID);
        zoneRateNames.setCompanyId(CompanyThreadLocal.getCompanyId());
        return zoneRateNames;
    }


    /**
     * Removes the zone rate names with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names that was removed
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    @Override
    public ZoneRateNames remove(long zoneRateID) throws NoSuchZoneRateNamesException
    {
        return remove((Serializable) zoneRateID);
    }


    /**
     * Removes the zone rate names with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the zone rate names
     * @return the zone rate names that was removed
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    @Override
    public ZoneRateNames remove(Serializable primaryKey) throws NoSuchZoneRateNamesException
    {
        Session session = null;
        try
        {
            session = openSession();
            ZoneRateNames zoneRateNames = (ZoneRateNames) session.get(ZoneRateNamesImpl.class, primaryKey);
            if (zoneRateNames == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchZoneRateNamesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(zoneRateNames);
        }
        catch (NoSuchZoneRateNamesException noSuchEntityException)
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
    protected ZoneRateNames removeImpl(ZoneRateNames zoneRateNames)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(zoneRateNames))
            {
                zoneRateNames = (ZoneRateNames) session.get(ZoneRateNamesImpl.class, zoneRateNames.getPrimaryKeyObj());
            }
            if (zoneRateNames != null)
            {
                session.delete(zoneRateNames);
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
        if (zoneRateNames != null)
        {
            clearCache(zoneRateNames);
        }
        return zoneRateNames;
    }


    @Override
    public ZoneRateNames updateImpl(ZoneRateNames zoneRateNames)
    {
        boolean isNew = zoneRateNames.isNew();
        if (!(zoneRateNames instanceof ZoneRateNamesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(zoneRateNames.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(zoneRateNames);
                throw new IllegalArgumentException("Implement ModelWrapper in zoneRateNames proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ZoneRateNames implementation " + zoneRateNames.getClass());
        }
        ZoneRateNamesModelImpl zoneRateNamesModelImpl = (ZoneRateNamesModelImpl) zoneRateNames;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(zoneRateNames);
            }
            else
            {
                zoneRateNames = (ZoneRateNames) session.merge(zoneRateNames);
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
        dummyEntityCache.putResult(ZoneRateNamesImpl.class, zoneRateNamesModelImpl, false, true);
        cacheUniqueFindersCache(zoneRateNamesModelImpl);
        if (isNew)
        {
            zoneRateNames.setNew(false);
        }
        zoneRateNames.resetOriginalValues();
        return zoneRateNames;
    }


    /**
     * Returns the zone rate names with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the zone rate names
     * @return the zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    @Override
    public ZoneRateNames findByPrimaryKey(Serializable primaryKey) throws NoSuchZoneRateNamesException
    {
        ZoneRateNames zoneRateNames = fetchByPrimaryKey(primaryKey);
        if (zoneRateNames == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchZoneRateNamesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return zoneRateNames;
    }


    /**
     * Returns the zone rate names with the primary key or throws a
     * <code>NoSuchZoneRateNamesException</code> if it could not be found.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names
     * @throws NoSuchZoneRateNamesException if a zone rate names with the primary key
     *             could not be found
     */
    @Override
    public ZoneRateNames findByPrimaryKey(long zoneRateID) throws NoSuchZoneRateNamesException
    {
        return findByPrimaryKey((Serializable) zoneRateID);
    }


    /**
     * Returns the zone rate names with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param zoneRateID the primary key of the zone rate names
     * @return the zone rate names, or <code>null</code> if a zone rate names with the
     *         primary key could not be found
     */
    @Override
    public ZoneRateNames fetchByPrimaryKey(long zoneRateID)
    {
        return fetchByPrimaryKey((Serializable) zoneRateID);
    }


    /**
     * Returns all the zone rate nameses.
     *
     * @return the zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @return the range of zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findAll(int start, int end, OrderByComparator<ZoneRateNames> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the zone rate nameses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRateNamesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rate nameses
     * @param end the upper bound of the range of zone rate nameses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of zone rate nameses
     */
    @Override
    public List<ZoneRateNames> findAll(int start, int end, OrderByComparator<ZoneRateNames> orderByComparator, boolean useFinderCache)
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
        List<ZoneRateNames> list = null;
        if (useFinderCache)
        {
            list = (List<ZoneRateNames>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ZONERATENAMES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ZONERATENAMES;
                sql = sql.concat(ZoneRateNamesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ZoneRateNames>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the zone rate nameses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ZoneRateNames zoneRateNames : findAll())
        {
            remove(zoneRateNames);
        }
    }


    /**
     * Returns the number of zone rate nameses.
     *
     * @return the number of zone rate nameses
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
                Query query = session.createQuery(_SQL_COUNT_ZONERATENAMES);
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
        return "ZoneRateID";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ZONERATENAMES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ZoneRateNamesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the zone rate names persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ZoneRateNamesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByZoneRateName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByZoneRateName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ZoneRateName", "companyId"}, true);
        _finderPathCountByZoneRateName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByZoneRateName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"ZoneRateName", "companyId"}, false);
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
        dummyEntityCache.removeCache(ZoneRateNamesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_ZONERATENAMES = "SELECT zoneRateNames FROM ZoneRateNames zoneRateNames";
    private static final String _SQL_SELECT_ZONERATENAMES_WHERE = "SELECT zoneRateNames FROM ZoneRateNames zoneRateNames WHERE ";
    private static final String _SQL_COUNT_ZONERATENAMES = "SELECT COUNT(zoneRateNames) FROM ZoneRateNames zoneRateNames";
    private static final String _SQL_COUNT_ZONERATENAMES_WHERE = "SELECT COUNT(zoneRateNames) FROM ZoneRateNames zoneRateNames WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "zoneRateNames.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ZoneRateNames exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ZoneRateNames exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ZoneRateNamesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"zoneRateID", "zoneRateName", "zoneRateDescription", "affiliateIndex", "isRoute"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ZoneRateNamesModelArgumentsResolver implements ArgumentsResolver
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
            ZoneRateNamesModelImpl zoneRateNamesModelImpl = (ZoneRateNamesModelImpl) baseModel;
            long columnBitmask = zoneRateNamesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(zoneRateNamesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= zoneRateNamesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(zoneRateNamesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ZoneRateNamesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ZoneRateNamesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ZoneRateNamesModelImpl zoneRateNamesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = zoneRateNamesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = zoneRateNamesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}