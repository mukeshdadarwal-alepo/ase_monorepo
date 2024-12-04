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

import com.alepo.se.crm.rc.exception.NoSuchZoneRatesException;
import com.alepo.se.crm.rc.model.ZoneRates;
import com.alepo.se.crm.rc.model.ZoneRatesTable;
import com.alepo.se.crm.rc.model.impl.ZoneRatesImpl;
import com.alepo.se.crm.rc.model.impl.ZoneRatesModelImpl;
import com.alepo.se.crm.rc.service.persistence.ZoneRatesPK;
import com.alepo.se.crm.rc.service.persistence.ZoneRatesPersistence;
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
 * The persistence implementation for the zone rates service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ZoneRatesPersistence.class, BasePersistence.class})
public class ZoneRatesPersistenceImpl extends BasePersistenceImpl<ZoneRates> implements ZoneRatesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ZoneRatesUtil</code> to access the zone rates persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ZoneRatesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the zone rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching zone rateses
     */
    @Override
    public List<ZoneRates> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of matching zone rateses
     */
    @Override
    public List<ZoneRates> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching zone rateses
     */
    @Override
    public List<ZoneRates> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRates> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the zone rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching zone rateses
     */
    @Override
    public List<ZoneRates> findByCompanyId(long companyId, int start, int end, OrderByComparator<ZoneRates> orderByComparator, boolean useFinderCache)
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
        List<ZoneRates> list = null;
        if (useFinderCache)
        {
            list = (List<ZoneRates>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ZoneRates zoneRates : list)
                {
                    if (companyId != zoneRates.getCompanyId())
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
            sb.append(_SQL_SELECT_ZONERATES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ZoneRatesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ZoneRates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rates
     * @throws NoSuchZoneRatesException if a matching zone rates could not be found
     */
    @Override
    public ZoneRates findByCompanyId_First(long companyId, OrderByComparator<ZoneRates> orderByComparator) throws NoSuchZoneRatesException
    {
        ZoneRates zoneRates = fetchByCompanyId_First(companyId, orderByComparator);
        if (zoneRates != null)
        {
            return zoneRates;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchZoneRatesException(sb.toString());
    }


    /**
     * Returns the first zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching zone rates, or <code>null</code> if a matching zone
     *         rates could not be found
     */
    @Override
    public ZoneRates fetchByCompanyId_First(long companyId, OrderByComparator<ZoneRates> orderByComparator)
    {
        List<ZoneRates> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rates
     * @throws NoSuchZoneRatesException if a matching zone rates could not be found
     */
    @Override
    public ZoneRates findByCompanyId_Last(long companyId, OrderByComparator<ZoneRates> orderByComparator) throws NoSuchZoneRatesException
    {
        ZoneRates zoneRates = fetchByCompanyId_Last(companyId, orderByComparator);
        if (zoneRates != null)
        {
            return zoneRates;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchZoneRatesException(sb.toString());
    }


    /**
     * Returns the last zone rates in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching zone rates, or <code>null</code> if a matching zone rates
     *         could not be found
     */
    @Override
    public ZoneRates fetchByCompanyId_Last(long companyId, OrderByComparator<ZoneRates> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ZoneRates> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the zone rateses before and after the current zone rates in the ordered set
     * where companyId = &#63;.
     *
     * @param zoneRatesPK the primary key of the current zone rates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    @Override
    public ZoneRates[] findByCompanyId_PrevAndNext(ZoneRatesPK zoneRatesPK, long companyId, OrderByComparator<ZoneRates> orderByComparator)
            throws NoSuchZoneRatesException
    {
        ZoneRates zoneRates = findByPrimaryKey(zoneRatesPK);
        Session session = null;
        try
        {
            session = openSession();
            ZoneRates[] array = new ZoneRatesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, zoneRates, companyId, orderByComparator, true);
            array[1] = zoneRates;
            array[2] = getByCompanyId_PrevAndNext(session, zoneRates, companyId, orderByComparator, false);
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


    protected ZoneRates getByCompanyId_PrevAndNext(Session session, ZoneRates zoneRates, long companyId,
            OrderByComparator<ZoneRates> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ZONERATES_WHERE);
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
            sb.append(ZoneRatesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(zoneRates))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ZoneRates> list = query.list();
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
     * Removes all the zone rateses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ZoneRates zoneRates : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(zoneRates);
        }
    }


    /**
     * Returns the number of zone rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching zone rateses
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
            sb.append(_SQL_COUNT_ZONERATES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "zoneRates.companyId = ?";


    public ZoneRatesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("zoneRateID", "ZoneRateID");
        dbColumnNames.put("numberPrefix", "NumberPrefix");
        dbColumnNames.put("connectFee", "ConnectFee");
        dbColumnNames.put("firstUnitSec", "FirstUnitSec");
        dbColumnNames.put("nextUnitSec", "NextUnitSec");
        dbColumnNames.put("perMinFeeFirstUnit", "PerMinFeeFirstUnit");
        dbColumnNames.put("perMinFeeNextUnit", "PerMinFeeNextUnit");
        dbColumnNames.put("countryCode", "CountryCode");
        dbColumnNames.put("area", "Area");
        dbColumnNames.put("routeHints", "RouteHints");
        dbColumnNames.put("blockNumberPrefix", "BlockNumberPrefix");
        dbColumnNames.put("timeBillingMetaGroupIndex", "TimeBillingMetaGroupIndex");
        dbColumnNames.put("destinationBanks", "DestinationBanks");
        setDBColumnNames(dbColumnNames);
        setModelClass(ZoneRates.class);
        setModelImplClass(ZoneRatesImpl.class);
        setModelPKClass(ZoneRatesPK.class);
        setTable(ZoneRatesTable.INSTANCE);
    }


    /**
     * Caches the zone rates in the entity cache if it is enabled.
     *
     * @param zoneRates the zone rates
     */
    @Override
    public void cacheResult(ZoneRates zoneRates)
    {
        dummyEntityCache.putResult(ZoneRatesImpl.class, zoneRates.getPrimaryKey(), zoneRates);
    }


    /**
     * Caches the zone rateses in the entity cache if it is enabled.
     *
     * @param zoneRateses the zone rateses
     */
    @Override
    public void cacheResult(List<ZoneRates> zoneRateses)
    {
        for (ZoneRates zoneRates : zoneRateses)
        {
            if (dummyEntityCache.getResult(ZoneRatesImpl.class, zoneRates.getPrimaryKey()) == null)
            {
                cacheResult(zoneRates);
            }
        }
    }


    /**
     * Clears the cache for all zone rateses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ZoneRatesImpl.class);
        dummyFinderCache.clearCache(ZoneRatesImpl.class);
    }


    /**
     * Clears the cache for the zone rates.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ZoneRates zoneRates)
    {
        dummyEntityCache.removeResult(ZoneRatesImpl.class, zoneRates);
    }


    @Override
    public void clearCache(List<ZoneRates> zoneRateses)
    {
        for (ZoneRates zoneRates : zoneRateses)
        {
            dummyEntityCache.removeResult(ZoneRatesImpl.class, zoneRates);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ZoneRatesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ZoneRatesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new zone rates with the primary key. Does not add the zone rates to the
     * database.
     *
     * @param zoneRatesPK the primary key for the new zone rates
     * @return the new zone rates
     */
    @Override
    public ZoneRates create(ZoneRatesPK zoneRatesPK)
    {
        ZoneRates zoneRates = new ZoneRatesImpl();
        zoneRates.setNew(true);
        zoneRates.setPrimaryKey(zoneRatesPK);
        zoneRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return zoneRates;
    }


    /**
     * Removes the zone rates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates that was removed
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    @Override
    public ZoneRates remove(ZoneRatesPK zoneRatesPK) throws NoSuchZoneRatesException
    {
        return remove((Serializable) zoneRatesPK);
    }


    /**
     * Removes the zone rates with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the zone rates
     * @return the zone rates that was removed
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    @Override
    public ZoneRates remove(Serializable primaryKey) throws NoSuchZoneRatesException
    {
        Session session = null;
        try
        {
            session = openSession();
            ZoneRates zoneRates = (ZoneRates) session.get(ZoneRatesImpl.class, primaryKey);
            if (zoneRates == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchZoneRatesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(zoneRates);
        }
        catch (NoSuchZoneRatesException noSuchEntityException)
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
    protected ZoneRates removeImpl(ZoneRates zoneRates)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(zoneRates))
            {
                zoneRates = (ZoneRates) session.get(ZoneRatesImpl.class, zoneRates.getPrimaryKeyObj());
            }
            if (zoneRates != null)
            {
                session.delete(zoneRates);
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
        if (zoneRates != null)
        {
            clearCache(zoneRates);
        }
        return zoneRates;
    }


    @Override
    public ZoneRates updateImpl(ZoneRates zoneRates)
    {
        boolean isNew = zoneRates.isNew();
        if (!(zoneRates instanceof ZoneRatesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(zoneRates.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(zoneRates);
                throw new IllegalArgumentException("Implement ModelWrapper in zoneRates proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ZoneRates implementation " + zoneRates.getClass());
        }
        ZoneRatesModelImpl zoneRatesModelImpl = (ZoneRatesModelImpl) zoneRates;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(zoneRates);
            }
            else
            {
                zoneRates = (ZoneRates) session.merge(zoneRates);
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
        dummyEntityCache.putResult(ZoneRatesImpl.class, zoneRatesModelImpl, false, true);
        if (isNew)
        {
            zoneRates.setNew(false);
        }
        zoneRates.resetOriginalValues();
        return zoneRates;
    }


    /**
     * Returns the zone rates with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the zone rates
     * @return the zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    @Override
    public ZoneRates findByPrimaryKey(Serializable primaryKey) throws NoSuchZoneRatesException
    {
        ZoneRates zoneRates = fetchByPrimaryKey(primaryKey);
        if (zoneRates == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchZoneRatesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return zoneRates;
    }


    /**
     * Returns the zone rates with the primary key or throws a
     * <code>NoSuchZoneRatesException</code> if it could not be found.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates
     * @throws NoSuchZoneRatesException if a zone rates with the primary key could not be
     *             found
     */
    @Override
    public ZoneRates findByPrimaryKey(ZoneRatesPK zoneRatesPK) throws NoSuchZoneRatesException
    {
        return findByPrimaryKey((Serializable) zoneRatesPK);
    }


    /**
     * Returns the zone rates with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param zoneRatesPK the primary key of the zone rates
     * @return the zone rates, or <code>null</code> if a zone rates with the primary key
     *         could not be found
     */
    @Override
    public ZoneRates fetchByPrimaryKey(ZoneRatesPK zoneRatesPK)
    {
        return fetchByPrimaryKey((Serializable) zoneRatesPK);
    }


    /**
     * Returns all the zone rateses.
     *
     * @return the zone rateses
     */
    @Override
    public List<ZoneRates> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @return the range of zone rateses
     */
    @Override
    public List<ZoneRates> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of zone rateses
     */
    @Override
    public List<ZoneRates> findAll(int start, int end, OrderByComparator<ZoneRates> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the zone rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ZoneRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of zone rateses
     * @param end the upper bound of the range of zone rateses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of zone rateses
     */
    @Override
    public List<ZoneRates> findAll(int start, int end, OrderByComparator<ZoneRates> orderByComparator, boolean useFinderCache)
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
        List<ZoneRates> list = null;
        if (useFinderCache)
        {
            list = (List<ZoneRates>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ZONERATES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ZONERATES;
                sql = sql.concat(ZoneRatesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ZoneRates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the zone rateses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ZoneRates zoneRates : findAll())
        {
            remove(zoneRates);
        }
    }


    /**
     * Returns the number of zone rateses.
     *
     * @return the number of zone rateses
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
                Query query = session.createQuery(_SQL_COUNT_ZONERATES);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "zoneRatesPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ZONERATES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ZoneRatesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the zone rates persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ZoneRatesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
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
        dummyEntityCache.removeCache(ZoneRatesImpl.class.getName());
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
    private static final String _SQL_SELECT_ZONERATES = "SELECT zoneRates FROM ZoneRates zoneRates";
    private static final String _SQL_SELECT_ZONERATES_WHERE = "SELECT zoneRates FROM ZoneRates zoneRates WHERE ";
    private static final String _SQL_COUNT_ZONERATES = "SELECT COUNT(zoneRates) FROM ZoneRates zoneRates";
    private static final String _SQL_COUNT_ZONERATES_WHERE = "SELECT COUNT(zoneRates) FROM ZoneRates zoneRates WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "zoneRates.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ZoneRates exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ZoneRates exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ZoneRatesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"zoneRateID", "numberPrefix", "connectFee", "firstUnitSec", "nextUnitSec", "perMinFeeFirstUnit",
                    "perMinFeeNextUnit", "countryCode", "area", "routeHints", "blockNumberPrefix", "timeBillingMetaGroupIndex", "destinationBanks"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"zoneRateID", "numberPrefix"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ZoneRatesModelArgumentsResolver implements ArgumentsResolver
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
            ZoneRatesModelImpl zoneRatesModelImpl = (ZoneRatesModelImpl) baseModel;
            long columnBitmask = zoneRatesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(zoneRatesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= zoneRatesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(zoneRatesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ZoneRatesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ZoneRatesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ZoneRatesModelImpl zoneRatesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = zoneRatesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = zoneRatesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}