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

import com.alepo.se.crm.billing.exception.NoSuchCurrencyExchangeRatesException;
import com.alepo.se.crm.billing.model.CurrencyExchangeRates;
import com.alepo.se.crm.billing.model.CurrencyExchangeRatesTable;
import com.alepo.se.crm.billing.model.impl.CurrencyExchangeRatesImpl;
import com.alepo.se.crm.billing.model.impl.CurrencyExchangeRatesModelImpl;
import com.alepo.se.crm.billing.service.persistence.CurrencyExchangeRatesPersistence;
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
 * The persistence implementation for the currency exchange rates service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CurrencyExchangeRatesPersistence.class, BasePersistence.class})
public class CurrencyExchangeRatesPersistenceImpl extends BasePersistenceImpl<CurrencyExchangeRates> implements CurrencyExchangeRatesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CurrencyExchangeRatesUtil</code> to access the currency exchange rates
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CurrencyExchangeRatesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the currency exchange rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the currency exchange rateses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @return the range of matching currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses where companyId =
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
     * include the default ORDER BY logic from
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findByCompanyId(long companyId, int start, int end, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses where companyId =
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
     * include the default ORDER BY logic from
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findByCompanyId(long companyId, int start, int end, OrderByComparator<CurrencyExchangeRates> orderByComparator,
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
        List<CurrencyExchangeRates> list = null;
        if (useFinderCache)
        {
            list = (List<CurrencyExchangeRates>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CurrencyExchangeRates currencyExchangeRates : list)
                {
                    if (companyId != currencyExchangeRates.getCompanyId())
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
            sb.append(_SQL_SELECT_CURRENCYEXCHANGERATES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CurrencyExchangeRatesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CurrencyExchangeRates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a matching currency exchange rates
     *             could not be found
     */
    @Override
    public CurrencyExchangeRates findByCompanyId_First(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
            throws NoSuchCurrencyExchangeRatesException
    {
        CurrencyExchangeRates currencyExchangeRates = fetchByCompanyId_First(companyId, orderByComparator);
        if (currencyExchangeRates != null)
        {
            return currencyExchangeRates;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCurrencyExchangeRatesException(sb.toString());
    }


    /**
     * Returns the first currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching currency exchange rates, or <code>null</code> if a
     *         matching currency exchange rates could not be found
     */
    @Override
    public CurrencyExchangeRates fetchByCompanyId_First(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        List<CurrencyExchangeRates> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a matching currency exchange rates
     *             could not be found
     */
    @Override
    public CurrencyExchangeRates findByCompanyId_Last(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
            throws NoSuchCurrencyExchangeRatesException
    {
        CurrencyExchangeRates currencyExchangeRates = fetchByCompanyId_Last(companyId, orderByComparator);
        if (currencyExchangeRates != null)
        {
            return currencyExchangeRates;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCurrencyExchangeRatesException(sb.toString());
    }


    /**
     * Returns the last currency exchange rates in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching currency exchange rates, or <code>null</code> if a
     *         matching currency exchange rates could not be found
     */
    @Override
    public CurrencyExchangeRates fetchByCompanyId_Last(long companyId, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CurrencyExchangeRates> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the currency exchange rateses before and after the current currency
     * exchange rates in the ordered set where companyId = &#63;.
     *
     * @param currencyRatesIndex the primary key of the current currency exchange rates
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    @Override
    public CurrencyExchangeRates[] findByCompanyId_PrevAndNext(long currencyRatesIndex, long companyId,
            OrderByComparator<CurrencyExchangeRates> orderByComparator) throws NoSuchCurrencyExchangeRatesException
    {
        CurrencyExchangeRates currencyExchangeRates = findByPrimaryKey(currencyRatesIndex);
        Session session = null;
        try
        {
            session = openSession();
            CurrencyExchangeRates[] array = new CurrencyExchangeRatesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, currencyExchangeRates, companyId, orderByComparator, true);
            array[1] = currencyExchangeRates;
            array[2] = getByCompanyId_PrevAndNext(session, currencyExchangeRates, companyId, orderByComparator, false);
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


    protected CurrencyExchangeRates getByCompanyId_PrevAndNext(Session session, CurrencyExchangeRates currencyExchangeRates, long companyId,
            OrderByComparator<CurrencyExchangeRates> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CURRENCYEXCHANGERATES_WHERE);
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
            sb.append(CurrencyExchangeRatesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(currencyExchangeRates))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CurrencyExchangeRates> list = query.list();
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
     * Removes all the currency exchange rateses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CurrencyExchangeRates currencyExchangeRates : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(currencyExchangeRates);
        }
    }


    /**
     * Returns the number of currency exchange rateses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching currency exchange rateses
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
            sb.append(_SQL_COUNT_CURRENCYEXCHANGERATES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "currencyExchangeRates.companyId = ?";


    public CurrencyExchangeRatesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("currencyRatesIndex", "CurrencyRatesIndex");
        dbColumnNames.put("fromCurrencyName", "FromCurrencyName");
        dbColumnNames.put("toCurrencyName", "ToCurrencyName");
        dbColumnNames.put("exchangeRate", "ExchangeRate");
        dbColumnNames.put("importDate", "ImportDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(CurrencyExchangeRates.class);
        setModelImplClass(CurrencyExchangeRatesImpl.class);
        setModelPKClass(long.class);
        setTable(CurrencyExchangeRatesTable.INSTANCE);
    }


    /**
     * Caches the currency exchange rates in the entity cache if it is enabled.
     *
     * @param currencyExchangeRates the currency exchange rates
     */
    @Override
    public void cacheResult(CurrencyExchangeRates currencyExchangeRates)
    {
        dummyEntityCache.putResult(CurrencyExchangeRatesImpl.class, currencyExchangeRates.getPrimaryKey(), currencyExchangeRates);
    }


    /**
     * Caches the currency exchange rateses in the entity cache if it is enabled.
     *
     * @param currencyExchangeRateses the currency exchange rateses
     */
    @Override
    public void cacheResult(List<CurrencyExchangeRates> currencyExchangeRateses)
    {
        for (CurrencyExchangeRates currencyExchangeRates : currencyExchangeRateses)
        {
            if (dummyEntityCache.getResult(CurrencyExchangeRatesImpl.class, currencyExchangeRates.getPrimaryKey()) == null)
            {
                cacheResult(currencyExchangeRates);
            }
        }
    }


    /**
     * Clears the cache for all currency exchange rateses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(CurrencyExchangeRatesImpl.class);
        dummyFinderCache.clearCache(CurrencyExchangeRatesImpl.class);
    }


    /**
     * Clears the cache for the currency exchange rates.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CurrencyExchangeRates currencyExchangeRates)
    {
        dummyEntityCache.removeResult(CurrencyExchangeRatesImpl.class, currencyExchangeRates);
    }


    @Override
    public void clearCache(List<CurrencyExchangeRates> currencyExchangeRateses)
    {
        for (CurrencyExchangeRates currencyExchangeRates : currencyExchangeRateses)
        {
            dummyEntityCache.removeResult(CurrencyExchangeRatesImpl.class, currencyExchangeRates);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(CurrencyExchangeRatesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(CurrencyExchangeRatesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new currency exchange rates with the primary key. Does not add the
     * currency exchange rates to the database.
     *
     * @param currencyRatesIndex the primary key for the new currency exchange rates
     * @return the new currency exchange rates
     */
    @Override
    public CurrencyExchangeRates create(long currencyRatesIndex)
    {
        CurrencyExchangeRates currencyExchangeRates = new CurrencyExchangeRatesImpl();
        currencyExchangeRates.setNew(true);
        currencyExchangeRates.setPrimaryKey(currencyRatesIndex);
        currencyExchangeRates.setCompanyId(CompanyThreadLocal.getCompanyId());
        return currencyExchangeRates;
    }


    /**
     * Removes the currency exchange rates with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates that was removed
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    @Override
    public CurrencyExchangeRates remove(long currencyRatesIndex) throws NoSuchCurrencyExchangeRatesException
    {
        return remove((Serializable) currencyRatesIndex);
    }


    /**
     * Removes the currency exchange rates with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the currency exchange rates
     * @return the currency exchange rates that was removed
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    @Override
    public CurrencyExchangeRates remove(Serializable primaryKey) throws NoSuchCurrencyExchangeRatesException
    {
        Session session = null;
        try
        {
            session = openSession();
            CurrencyExchangeRates currencyExchangeRates = (CurrencyExchangeRates) session.get(CurrencyExchangeRatesImpl.class, primaryKey);
            if (currencyExchangeRates == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCurrencyExchangeRatesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(currencyExchangeRates);
        }
        catch (NoSuchCurrencyExchangeRatesException noSuchEntityException)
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
    protected CurrencyExchangeRates removeImpl(CurrencyExchangeRates currencyExchangeRates)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(currencyExchangeRates))
            {
                currencyExchangeRates = (CurrencyExchangeRates) session.get(CurrencyExchangeRatesImpl.class,
                        currencyExchangeRates.getPrimaryKeyObj());
            }
            if (currencyExchangeRates != null)
            {
                session.delete(currencyExchangeRates);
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
        if (currencyExchangeRates != null)
        {
            clearCache(currencyExchangeRates);
        }
        return currencyExchangeRates;
    }


    @Override
    public CurrencyExchangeRates updateImpl(CurrencyExchangeRates currencyExchangeRates)
    {
        boolean isNew = currencyExchangeRates.isNew();
        if (!(currencyExchangeRates instanceof CurrencyExchangeRatesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(currencyExchangeRates.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(currencyExchangeRates);
                throw new IllegalArgumentException("Implement ModelWrapper in currencyExchangeRates proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom CurrencyExchangeRates implementation " + currencyExchangeRates.getClass());
        }
        CurrencyExchangeRatesModelImpl currencyExchangeRatesModelImpl = (CurrencyExchangeRatesModelImpl) currencyExchangeRates;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(currencyExchangeRates);
            }
            else
            {
                currencyExchangeRates = (CurrencyExchangeRates) session.merge(currencyExchangeRates);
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
        dummyEntityCache.putResult(CurrencyExchangeRatesImpl.class, currencyExchangeRatesModelImpl, false, true);
        if (isNew)
        {
            currencyExchangeRates.setNew(false);
        }
        currencyExchangeRates.resetOriginalValues();
        return currencyExchangeRates;
    }


    /**
     * Returns the currency exchange rates with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the currency exchange rates
     * @return the currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    @Override
    public CurrencyExchangeRates findByPrimaryKey(Serializable primaryKey) throws NoSuchCurrencyExchangeRatesException
    {
        CurrencyExchangeRates currencyExchangeRates = fetchByPrimaryKey(primaryKey);
        if (currencyExchangeRates == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCurrencyExchangeRatesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return currencyExchangeRates;
    }


    /**
     * Returns the currency exchange rates with the primary key or throws a
     * <code>NoSuchCurrencyExchangeRatesException</code> if it could not be found.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates
     * @throws NoSuchCurrencyExchangeRatesException if a currency exchange rates with the
     *             primary key could not be found
     */
    @Override
    public CurrencyExchangeRates findByPrimaryKey(long currencyRatesIndex) throws NoSuchCurrencyExchangeRatesException
    {
        return findByPrimaryKey((Serializable) currencyRatesIndex);
    }


    /**
     * Returns the currency exchange rates with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param currencyRatesIndex the primary key of the currency exchange rates
     * @return the currency exchange rates, or <code>null</code> if a currency exchange
     *         rates with the primary key could not be found
     */
    @Override
    public CurrencyExchangeRates fetchByPrimaryKey(long currencyRatesIndex)
    {
        return fetchByPrimaryKey((Serializable) currencyRatesIndex);
    }


    /**
     * Returns all the currency exchange rateses.
     *
     * @return the currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the currency exchange rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @return the range of currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findAll(int start, int end, OrderByComparator<CurrencyExchangeRates> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the currency exchange rateses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from
     * <code>CurrencyExchangeRatesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of currency exchange rateses
     * @param end the upper bound of the range of currency exchange rateses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of currency exchange rateses
     */
    @Override
    public List<CurrencyExchangeRates> findAll(int start, int end, OrderByComparator<CurrencyExchangeRates> orderByComparator, boolean useFinderCache)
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
        List<CurrencyExchangeRates> list = null;
        if (useFinderCache)
        {
            list = (List<CurrencyExchangeRates>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CURRENCYEXCHANGERATES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CURRENCYEXCHANGERATES;
                sql = sql.concat(CurrencyExchangeRatesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CurrencyExchangeRates>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the currency exchange rateses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CurrencyExchangeRates currencyExchangeRates : findAll())
        {
            remove(currencyExchangeRates);
        }
    }


    /**
     * Returns the number of currency exchange rateses.
     *
     * @return the number of currency exchange rateses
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
                Query query = session.createQuery(_SQL_COUNT_CURRENCYEXCHANGERATES);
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
        return "CurrencyRatesIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CURRENCYEXCHANGERATES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CurrencyExchangeRatesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the currency exchange rates persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CurrencyExchangeRatesModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(CurrencyExchangeRatesImpl.class.getName());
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
    private static final String _SQL_SELECT_CURRENCYEXCHANGERATES = "SELECT currencyExchangeRates FROM CurrencyExchangeRates currencyExchangeRates";
    private static final String _SQL_SELECT_CURRENCYEXCHANGERATES_WHERE = "SELECT currencyExchangeRates FROM CurrencyExchangeRates currencyExchangeRates WHERE ";
    private static final String _SQL_COUNT_CURRENCYEXCHANGERATES = "SELECT COUNT(currencyExchangeRates) FROM CurrencyExchangeRates currencyExchangeRates";
    private static final String _SQL_COUNT_CURRENCYEXCHANGERATES_WHERE = "SELECT COUNT(currencyExchangeRates) FROM CurrencyExchangeRates currencyExchangeRates WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "currencyExchangeRates.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CurrencyExchangeRates exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CurrencyExchangeRates exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CurrencyExchangeRatesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"currencyRatesIndex", "fromCurrencyName", "toCurrencyName", "exchangeRate", "importDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CurrencyExchangeRatesModelArgumentsResolver implements ArgumentsResolver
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
            CurrencyExchangeRatesModelImpl currencyExchangeRatesModelImpl = (CurrencyExchangeRatesModelImpl) baseModel;
            long columnBitmask = currencyExchangeRatesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(currencyExchangeRatesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= currencyExchangeRatesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(currencyExchangeRatesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CurrencyExchangeRatesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CurrencyExchangeRatesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CurrencyExchangeRatesModelImpl currencyExchangeRatesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = currencyExchangeRatesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = currencyExchangeRatesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}