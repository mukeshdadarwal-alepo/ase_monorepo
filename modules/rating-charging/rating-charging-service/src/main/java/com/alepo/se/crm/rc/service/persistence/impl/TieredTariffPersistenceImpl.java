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

import com.alepo.se.crm.rc.exception.NoSuchTieredTariffException;
import com.alepo.se.crm.rc.model.TieredTariff;
import com.alepo.se.crm.rc.model.TieredTariffTable;
import com.alepo.se.crm.rc.model.impl.TieredTariffImpl;
import com.alepo.se.crm.rc.model.impl.TieredTariffModelImpl;
import com.alepo.se.crm.rc.service.persistence.TieredTariffPersistence;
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
 * The persistence implementation for the tiered tariff service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TieredTariffPersistence.class, BasePersistence.class})
public class TieredTariffPersistenceImpl extends BasePersistenceImpl<TieredTariff> implements TieredTariffPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TieredTariffUtil</code> to access the tiered tariff persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TieredTariffImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tiered tariffs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tiered tariffs
     */
    @Override
    public List<TieredTariff> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of matching tiered tariffs
     */
    @Override
    public List<TieredTariff> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tiered tariffs
     */
    @Override
    public List<TieredTariff> findByCompanyId(long companyId, int start, int end, OrderByComparator<TieredTariff> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tiered tariffs where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tiered tariffs
     */
    @Override
    public List<TieredTariff> findByCompanyId(long companyId, int start, int end, OrderByComparator<TieredTariff> orderByComparator,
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
        List<TieredTariff> list = null;
        if (useFinderCache)
        {
            list = (List<TieredTariff>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TieredTariff tieredTariff : list)
                {
                    if (companyId != tieredTariff.getCompanyId())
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
            sb.append(_SQL_SELECT_TIEREDTARIFF_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TieredTariffModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TieredTariff>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff
     * @throws NoSuchTieredTariffException if a matching tiered tariff could not be found
     */
    @Override
    public TieredTariff findByCompanyId_First(long companyId, OrderByComparator<TieredTariff> orderByComparator) throws NoSuchTieredTariffException
    {
        TieredTariff tieredTariff = fetchByCompanyId_First(companyId, orderByComparator);
        if (tieredTariff != null)
        {
            return tieredTariff;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTieredTariffException(sb.toString());
    }


    /**
     * Returns the first tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tiered tariff, or <code>null</code> if a matching tiered
     *         tariff could not be found
     */
    @Override
    public TieredTariff fetchByCompanyId_First(long companyId, OrderByComparator<TieredTariff> orderByComparator)
    {
        List<TieredTariff> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff
     * @throws NoSuchTieredTariffException if a matching tiered tariff could not be found
     */
    @Override
    public TieredTariff findByCompanyId_Last(long companyId, OrderByComparator<TieredTariff> orderByComparator) throws NoSuchTieredTariffException
    {
        TieredTariff tieredTariff = fetchByCompanyId_Last(companyId, orderByComparator);
        if (tieredTariff != null)
        {
            return tieredTariff;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTieredTariffException(sb.toString());
    }


    /**
     * Returns the last tiered tariff in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tiered tariff, or <code>null</code> if a matching tiered
     *         tariff could not be found
     */
    @Override
    public TieredTariff fetchByCompanyId_Last(long companyId, OrderByComparator<TieredTariff> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TieredTariff> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tiered tariffs before and after the current tiered tariff in the
     * ordered set where companyId = &#63;.
     *
     * @param tieredTariffIndex the primary key of the current tiered tariff
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    @Override
    public TieredTariff[] findByCompanyId_PrevAndNext(long tieredTariffIndex, long companyId, OrderByComparator<TieredTariff> orderByComparator)
            throws NoSuchTieredTariffException
    {
        TieredTariff tieredTariff = findByPrimaryKey(tieredTariffIndex);
        Session session = null;
        try
        {
            session = openSession();
            TieredTariff[] array = new TieredTariffImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, tieredTariff, companyId, orderByComparator, true);
            array[1] = tieredTariff;
            array[2] = getByCompanyId_PrevAndNext(session, tieredTariff, companyId, orderByComparator, false);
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


    protected TieredTariff getByCompanyId_PrevAndNext(Session session, TieredTariff tieredTariff, long companyId,
            OrderByComparator<TieredTariff> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TIEREDTARIFF_WHERE);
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
            sb.append(TieredTariffModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(tieredTariff))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TieredTariff> list = query.list();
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
     * Removes all the tiered tariffs where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TieredTariff tieredTariff : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(tieredTariff);
        }
    }


    /**
     * Returns the number of tiered tariffs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tiered tariffs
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
            sb.append(_SQL_COUNT_TIEREDTARIFF_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "tieredTariff.companyId = ?";


    public TieredTariffPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("tieredTariffIndex", "TieredTariffIndex");
        dbColumnNames.put("tieredTariffPolicyIndex", "TieredTariffPolicyIndex");
        dbColumnNames.put("timeOnline", "TimeOnline");
        dbColumnNames.put("tier", "Tier");
        dbColumnNames.put("tierUnit", "TierUnit");
        dbColumnNames.put("ratePlanIndex", "RatePlanIndex");
        dbColumnNames.put("fixedCharge", "FixedCharge");
        dbColumnNames.put("bankForFixedCharge", "BankForFixedCharge");
        setDBColumnNames(dbColumnNames);
        setModelClass(TieredTariff.class);
        setModelImplClass(TieredTariffImpl.class);
        setModelPKClass(long.class);
        setTable(TieredTariffTable.INSTANCE);
    }


    /**
     * Caches the tiered tariff in the entity cache if it is enabled.
     *
     * @param tieredTariff the tiered tariff
     */
    @Override
    public void cacheResult(TieredTariff tieredTariff)
    {
        dummyEntityCache.putResult(TieredTariffImpl.class, tieredTariff.getPrimaryKey(), tieredTariff);
    }


    /**
     * Caches the tiered tariffs in the entity cache if it is enabled.
     *
     * @param tieredTariffs the tiered tariffs
     */
    @Override
    public void cacheResult(List<TieredTariff> tieredTariffs)
    {
        for (TieredTariff tieredTariff : tieredTariffs)
        {
            if (dummyEntityCache.getResult(TieredTariffImpl.class, tieredTariff.getPrimaryKey()) == null)
            {
                cacheResult(tieredTariff);
            }
        }
    }


    /**
     * Clears the cache for all tiered tariffs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TieredTariffImpl.class);
        dummyFinderCache.clearCache(TieredTariffImpl.class);
    }


    /**
     * Clears the cache for the tiered tariff.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TieredTariff tieredTariff)
    {
        dummyEntityCache.removeResult(TieredTariffImpl.class, tieredTariff);
    }


    @Override
    public void clearCache(List<TieredTariff> tieredTariffs)
    {
        for (TieredTariff tieredTariff : tieredTariffs)
        {
            dummyEntityCache.removeResult(TieredTariffImpl.class, tieredTariff);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TieredTariffImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TieredTariffImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new tiered tariff with the primary key. Does not add the tiered tariff to
     * the database.
     *
     * @param tieredTariffIndex the primary key for the new tiered tariff
     * @return the new tiered tariff
     */
    @Override
    public TieredTariff create(long tieredTariffIndex)
    {
        TieredTariff tieredTariff = new TieredTariffImpl();
        tieredTariff.setNew(true);
        tieredTariff.setPrimaryKey(tieredTariffIndex);
        tieredTariff.setCompanyId(CompanyThreadLocal.getCompanyId());
        return tieredTariff;
    }


    /**
     * Removes the tiered tariff with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff that was removed
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    @Override
    public TieredTariff remove(long tieredTariffIndex) throws NoSuchTieredTariffException
    {
        return remove((Serializable) tieredTariffIndex);
    }


    /**
     * Removes the tiered tariff with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the tiered tariff
     * @return the tiered tariff that was removed
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    @Override
    public TieredTariff remove(Serializable primaryKey) throws NoSuchTieredTariffException
    {
        Session session = null;
        try
        {
            session = openSession();
            TieredTariff tieredTariff = (TieredTariff) session.get(TieredTariffImpl.class, primaryKey);
            if (tieredTariff == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTieredTariffException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(tieredTariff);
        }
        catch (NoSuchTieredTariffException noSuchEntityException)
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
    protected TieredTariff removeImpl(TieredTariff tieredTariff)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(tieredTariff))
            {
                tieredTariff = (TieredTariff) session.get(TieredTariffImpl.class, tieredTariff.getPrimaryKeyObj());
            }
            if (tieredTariff != null)
            {
                session.delete(tieredTariff);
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
        if (tieredTariff != null)
        {
            clearCache(tieredTariff);
        }
        return tieredTariff;
    }


    @Override
    public TieredTariff updateImpl(TieredTariff tieredTariff)
    {
        boolean isNew = tieredTariff.isNew();
        if (!(tieredTariff instanceof TieredTariffModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(tieredTariff.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(tieredTariff);
                throw new IllegalArgumentException("Implement ModelWrapper in tieredTariff proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TieredTariff implementation " + tieredTariff.getClass());
        }
        TieredTariffModelImpl tieredTariffModelImpl = (TieredTariffModelImpl) tieredTariff;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(tieredTariff);
            }
            else
            {
                tieredTariff = (TieredTariff) session.merge(tieredTariff);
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
        dummyEntityCache.putResult(TieredTariffImpl.class, tieredTariffModelImpl, false, true);
        if (isNew)
        {
            tieredTariff.setNew(false);
        }
        tieredTariff.resetOriginalValues();
        return tieredTariff;
    }


    /**
     * Returns the tiered tariff with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tiered tariff
     * @return the tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    @Override
    public TieredTariff findByPrimaryKey(Serializable primaryKey) throws NoSuchTieredTariffException
    {
        TieredTariff tieredTariff = fetchByPrimaryKey(primaryKey);
        if (tieredTariff == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTieredTariffException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return tieredTariff;
    }


    /**
     * Returns the tiered tariff with the primary key or throws a
     * <code>NoSuchTieredTariffException</code> if it could not be found.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff
     * @throws NoSuchTieredTariffException if a tiered tariff with the primary key could
     *             not be found
     */
    @Override
    public TieredTariff findByPrimaryKey(long tieredTariffIndex) throws NoSuchTieredTariffException
    {
        return findByPrimaryKey((Serializable) tieredTariffIndex);
    }


    /**
     * Returns the tiered tariff with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param tieredTariffIndex the primary key of the tiered tariff
     * @return the tiered tariff, or <code>null</code> if a tiered tariff with the primary
     *         key could not be found
     */
    @Override
    public TieredTariff fetchByPrimaryKey(long tieredTariffIndex)
    {
        return fetchByPrimaryKey((Serializable) tieredTariffIndex);
    }


    /**
     * Returns all the tiered tariffs.
     *
     * @return the tiered tariffs
     */
    @Override
    public List<TieredTariff> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @return the range of tiered tariffs
     */
    @Override
    public List<TieredTariff> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tiered tariffs
     */
    @Override
    public List<TieredTariff> findAll(int start, int end, OrderByComparator<TieredTariff> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tiered tariffs.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TieredTariffModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tiered tariffs
     * @param end the upper bound of the range of tiered tariffs (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tiered tariffs
     */
    @Override
    public List<TieredTariff> findAll(int start, int end, OrderByComparator<TieredTariff> orderByComparator, boolean useFinderCache)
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
        List<TieredTariff> list = null;
        if (useFinderCache)
        {
            list = (List<TieredTariff>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TIEREDTARIFF);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TIEREDTARIFF;
                sql = sql.concat(TieredTariffModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TieredTariff>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tiered tariffs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TieredTariff tieredTariff : findAll())
        {
            remove(tieredTariff);
        }
    }


    /**
     * Returns the number of tiered tariffs.
     *
     * @return the number of tiered tariffs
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
                Query query = session.createQuery(_SQL_COUNT_TIEREDTARIFF);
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
        return "TieredTariffIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TIEREDTARIFF;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TieredTariffModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tiered tariff persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TieredTariffModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(TieredTariffImpl.class.getName());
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
    private static final String _SQL_SELECT_TIEREDTARIFF = "SELECT tieredTariff FROM TieredTariff tieredTariff";
    private static final String _SQL_SELECT_TIEREDTARIFF_WHERE = "SELECT tieredTariff FROM TieredTariff tieredTariff WHERE ";
    private static final String _SQL_COUNT_TIEREDTARIFF = "SELECT COUNT(tieredTariff) FROM TieredTariff tieredTariff";
    private static final String _SQL_COUNT_TIEREDTARIFF_WHERE = "SELECT COUNT(tieredTariff) FROM TieredTariff tieredTariff WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "tieredTariff.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TieredTariff exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TieredTariff exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TieredTariffPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"tieredTariffIndex", "tieredTariffPolicyIndex", "timeOnline",
            "tier", "tierUnit", "ratePlanIndex", "fixedCharge", "bankForFixedCharge"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TieredTariffModelArgumentsResolver implements ArgumentsResolver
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
            TieredTariffModelImpl tieredTariffModelImpl = (TieredTariffModelImpl) baseModel;
            long columnBitmask = tieredTariffModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(tieredTariffModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= tieredTariffModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(tieredTariffModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TieredTariffImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TieredTariffTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TieredTariffModelImpl tieredTariffModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = tieredTariffModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = tieredTariffModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}