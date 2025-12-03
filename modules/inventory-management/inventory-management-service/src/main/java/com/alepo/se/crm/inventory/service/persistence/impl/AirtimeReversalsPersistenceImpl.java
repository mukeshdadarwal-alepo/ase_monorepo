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
package com.alepo.se.crm.inventory.service.persistence.impl;

import com.alepo.se.crm.inventory.exception.NoSuchAirtimeReversalsException;
import com.alepo.se.crm.inventory.model.AirtimeReversals;
import com.alepo.se.crm.inventory.model.AirtimeReversalsTable;
import com.alepo.se.crm.inventory.model.impl.AirtimeReversalsImpl;
import com.alepo.se.crm.inventory.model.impl.AirtimeReversalsModelImpl;
import com.alepo.se.crm.inventory.service.persistence.AirtimeReversalsPersistence;
import com.alepo.se.crm.inventory.service.persistence.impl.constants.FOOPersistenceConstants;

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
 * The persistence implementation for the airtime reversals service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AirtimeReversalsPersistence.class, BasePersistence.class})
public class AirtimeReversalsPersistenceImpl extends BasePersistenceImpl<AirtimeReversals> implements AirtimeReversalsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AirtimeReversalsUtil</code> to access the airtime reversals persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AirtimeReversalsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByaffiliateIndex;
    private FinderPath _finderPathWithoutPaginationFindByaffiliateIndex;
    private FinderPath _finderPathCountByaffiliateIndex;


    /**
     * Returns all the airtime reversalses where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId)
    {
        return findByaffiliateIndex(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the airtime reversalses where affiliateIndex = &#63; and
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
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end)
    {
        return findByaffiliateIndex(affiliateIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return findByaffiliateIndex(affiliateIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where affiliateIndex =
     * &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByaffiliateIndex(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByaffiliateIndex;
                finderArgs = new Object[]{affiliateIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByaffiliateIndex;
            finderArgs = new Object[]{affiliateIndex, companyId, start, end, orderByComparator};
        }
        List<AirtimeReversals> list = null;
        if (useFinderCache)
        {
            list = (List<AirtimeReversals>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AirtimeReversals airtimeReversals : list)
                {
                    if ((affiliateIndex != airtimeReversals.getAffiliateIndex()) || (companyId != airtimeReversals.getCompanyId()))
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
            sb.append(_SQL_SELECT_AIRTIMEREVERSALS_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AirtimeReversalsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(companyId);
                list = (List<AirtimeReversals>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    @Override
    public AirtimeReversals findByaffiliateIndex_First(long affiliateIndex, long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
            throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = fetchByaffiliateIndex_First(affiliateIndex, companyId, orderByComparator);
        if (airtimeReversals != null)
        {
            return airtimeReversals;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAirtimeReversalsException(sb.toString());
    }


    /**
     * Returns the first airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    @Override
    public AirtimeReversals fetchByaffiliateIndex_First(long affiliateIndex, long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        List<AirtimeReversals> list = findByaffiliateIndex(affiliateIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    @Override
    public AirtimeReversals findByaffiliateIndex_Last(long affiliateIndex, long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
            throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = fetchByaffiliateIndex_Last(affiliateIndex, companyId, orderByComparator);
        if (airtimeReversals != null)
        {
            return airtimeReversals;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAirtimeReversalsException(sb.toString());
    }


    /**
     * Returns the last airtime reversals in the ordered set where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    @Override
    public AirtimeReversals fetchByaffiliateIndex_Last(long affiliateIndex, long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        int count = countByaffiliateIndex(affiliateIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<AirtimeReversals> list = findByaffiliateIndex(affiliateIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the airtime reversalses before and after the current airtime reversals in
     * the ordered set where affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param airtimeReversalIndex the primary key of the current airtime reversals
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    @Override
    public AirtimeReversals[] findByaffiliateIndex_PrevAndNext(long airtimeReversalIndex, long affiliateIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = findByPrimaryKey(airtimeReversalIndex);
        Session session = null;
        try
        {
            session = openSession();
            AirtimeReversals[] array = new AirtimeReversalsImpl[3];
            array[0] = getByaffiliateIndex_PrevAndNext(session, airtimeReversals, affiliateIndex, companyId, orderByComparator, true);
            array[1] = airtimeReversals;
            array[2] = getByaffiliateIndex_PrevAndNext(session, airtimeReversals, affiliateIndex, companyId, orderByComparator, false);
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


    protected AirtimeReversals getByaffiliateIndex_PrevAndNext(Session session, AirtimeReversals airtimeReversals, long affiliateIndex,
            long companyId, OrderByComparator<AirtimeReversals> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AIRTIMEREVERSALS_WHERE);
        sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
        sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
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
            sb.append(AirtimeReversalsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(affiliateIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(airtimeReversals))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AirtimeReversals> list = query.list();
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
     * Removes all the airtime reversalses where affiliateIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    @Override
    public void removeByaffiliateIndex(long affiliateIndex, long companyId)
    {
        for (AirtimeReversals airtimeReversals : findByaffiliateIndex(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(airtimeReversals);
        }
    }


    /**
     * Returns the number of airtime reversalses where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    @Override
    public int countByaffiliateIndex(long affiliateIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByaffiliateIndex;
        Object[] finderArgs = new Object[]{affiliateIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AIRTIMEREVERSALS_WHERE);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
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

    private static final String _FINDER_COLUMN_AFFILIATEINDEX_AFFILIATEINDEX_2 = "airtimeReversals.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_AFFILIATEINDEX_COMPANYID_2 = "airtimeReversals.companyId = ?";
    private FinderPath _finderPathFetchBydispatchOrderDetailIndex;
    private FinderPath _finderPathCountBydispatchOrderDetailIndex;


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or throws a <code>NoSuchAirtimeReversalsException</code> if it could not be
     * found.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    @Override
    public AirtimeReversals findBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId) throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = fetchBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId);
        if (airtimeReversals == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("dispatchOrderDetailIndex=");
            sb.append(dispatchOrderDetailIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchAirtimeReversalsException(sb.toString());
        }
        return airtimeReversals;
    }


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the matching airtime reversals, or <code>null</code> if a matching airtime
     *         reversals could not be found
     */
    @Override
    public AirtimeReversals fetchBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId)
    {
        return fetchBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId, true);
    }


    /**
     * Returns the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching airtime reversals, or <code>null</code> if a matching airtime
     *         reversals could not be found
     */
    @Override
    public AirtimeReversals fetchBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{dispatchOrderDetailIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBydispatchOrderDetailIndex, finderArgs);
        }
        if (result instanceof AirtimeReversals)
        {
            AirtimeReversals airtimeReversals = (AirtimeReversals) result;
            if ((dispatchOrderDetailIndex != airtimeReversals.getDispatchOrderDetailIndex()) || (companyId != airtimeReversals.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_AIRTIMEREVERSALS_WHERE);
            sb.append(_FINDER_COLUMN_DISPATCHORDERDETAILINDEX_DISPATCHORDERDETAILINDEX_2);
            sb.append(_FINDER_COLUMN_DISPATCHORDERDETAILINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(dispatchOrderDetailIndex);
                queryPos.add(companyId);
                List<AirtimeReversals> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBydispatchOrderDetailIndex, finderArgs, list);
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
                                finderArgs = new Object[]{dispatchOrderDetailIndex, companyId};
                            }
                            _log.warn("AirtimeReversalsPersistenceImpl.fetchBydispatchOrderDetailIndex(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    AirtimeReversals airtimeReversals = list.get(0);
                    result = airtimeReversals;
                    cacheResult(airtimeReversals);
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
            return (AirtimeReversals) result;
        }
    }


    /**
     * Removes the airtime reversals where dispatchOrderDetailIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the airtime reversals that was removed
     */
    @Override
    public AirtimeReversals removeBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId) throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = findBydispatchOrderDetailIndex(dispatchOrderDetailIndex, companyId);
        return remove(airtimeReversals);
    }


    /**
     * Returns the number of airtime reversalses where dispatchOrderDetailIndex = &#63;
     * and companyId = &#63;.
     *
     * @param dispatchOrderDetailIndex the dispatch order detail index
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
     */
    @Override
    public int countBydispatchOrderDetailIndex(long dispatchOrderDetailIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBydispatchOrderDetailIndex;
        Object[] finderArgs = new Object[]{dispatchOrderDetailIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_AIRTIMEREVERSALS_WHERE);
            sb.append(_FINDER_COLUMN_DISPATCHORDERDETAILINDEX_DISPATCHORDERDETAILINDEX_2);
            sb.append(_FINDER_COLUMN_DISPATCHORDERDETAILINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(dispatchOrderDetailIndex);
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

    private static final String _FINDER_COLUMN_DISPATCHORDERDETAILINDEX_DISPATCHORDERDETAILINDEX_2 = "airtimeReversals.dispatchOrderDetailIndex = ? AND ";
    private static final String _FINDER_COLUMN_DISPATCHORDERDETAILINDEX_COMPANYID_2 = "airtimeReversals.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the airtime reversalses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByCompanyId(long companyId, int start, int end, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the airtime reversalses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findByCompanyId(long companyId, int start, int end, OrderByComparator<AirtimeReversals> orderByComparator,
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
        List<AirtimeReversals> list = null;
        if (useFinderCache)
        {
            list = (List<AirtimeReversals>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AirtimeReversals airtimeReversals : list)
                {
                    if (companyId != airtimeReversals.getCompanyId())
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
            sb.append(_SQL_SELECT_AIRTIMEREVERSALS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AirtimeReversalsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AirtimeReversals>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    @Override
    public AirtimeReversals findByCompanyId_First(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
            throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = fetchByCompanyId_First(companyId, orderByComparator);
        if (airtimeReversals != null)
        {
            return airtimeReversals;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAirtimeReversalsException(sb.toString());
    }


    /**
     * Returns the first airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    @Override
    public AirtimeReversals fetchByCompanyId_First(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        List<AirtimeReversals> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals
     * @throws NoSuchAirtimeReversalsException if a matching airtime reversals could not
     *             be found
     */
    @Override
    public AirtimeReversals findByCompanyId_Last(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
            throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = fetchByCompanyId_Last(companyId, orderByComparator);
        if (airtimeReversals != null)
        {
            return airtimeReversals;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAirtimeReversalsException(sb.toString());
    }


    /**
     * Returns the last airtime reversals in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching airtime reversals, or <code>null</code> if a matching
     *         airtime reversals could not be found
     */
    @Override
    public AirtimeReversals fetchByCompanyId_Last(long companyId, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AirtimeReversals> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the airtime reversalses before and after the current airtime reversals in
     * the ordered set where companyId = &#63;.
     *
     * @param airtimeReversalIndex the primary key of the current airtime reversals
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    @Override
    public AirtimeReversals[] findByCompanyId_PrevAndNext(long airtimeReversalIndex, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator) throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = findByPrimaryKey(airtimeReversalIndex);
        Session session = null;
        try
        {
            session = openSession();
            AirtimeReversals[] array = new AirtimeReversalsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, airtimeReversals, companyId, orderByComparator, true);
            array[1] = airtimeReversals;
            array[2] = getByCompanyId_PrevAndNext(session, airtimeReversals, companyId, orderByComparator, false);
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


    protected AirtimeReversals getByCompanyId_PrevAndNext(Session session, AirtimeReversals airtimeReversals, long companyId,
            OrderByComparator<AirtimeReversals> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AIRTIMEREVERSALS_WHERE);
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
            sb.append(AirtimeReversalsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(airtimeReversals))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AirtimeReversals> list = query.list();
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
     * Removes all the airtime reversalses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AirtimeReversals airtimeReversals : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(airtimeReversals);
        }
    }


    /**
     * Returns the number of airtime reversalses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching airtime reversalses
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
            sb.append(_SQL_COUNT_AIRTIMEREVERSALS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "airtimeReversals.companyId = ?";


    public AirtimeReversalsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("airtimeReversalIndex", "AIRTIMEREVERSALINDEX");
        dbColumnNames.put("salesOrderIndex", "SALESORDERINDEX");
        dbColumnNames.put("dispatchOrderDetailIndex", "DISPATCHORDERDETAILINDEX");
        dbColumnNames.put("affiliateIndex", "AFFILIATEINDEX");
        dbColumnNames.put("systemUserIndex", "SYSTEMUSERINDEX");
        dbColumnNames.put("serialNumber", "SERIALNUMBER");
        dbColumnNames.put("transactionDate", "TRANSACTIONDATE");
        dbColumnNames.put("comments", "COMMENTS");
        dbColumnNames.put("debitedFrom", "DebitedFrom");
        dbColumnNames.put("creditedTo", "CreditedTo");
        setDBColumnNames(dbColumnNames);
        setModelClass(AirtimeReversals.class);
        setModelImplClass(AirtimeReversalsImpl.class);
        setModelPKClass(long.class);
        setTable(AirtimeReversalsTable.INSTANCE);
    }


    /**
     * Caches the airtime reversals in the entity cache if it is enabled.
     *
     * @param airtimeReversals the airtime reversals
     */
    @Override
    public void cacheResult(AirtimeReversals airtimeReversals)
    {
        dummyEntityCache.putResult(AirtimeReversalsImpl.class, airtimeReversals.getPrimaryKey(), airtimeReversals);
        dummyFinderCache.putResult(_finderPathFetchBydispatchOrderDetailIndex,
                new Object[]{airtimeReversals.getDispatchOrderDetailIndex(), airtimeReversals.getCompanyId()}, airtimeReversals);
    }


    /**
     * Caches the airtime reversalses in the entity cache if it is enabled.
     *
     * @param airtimeReversalses the airtime reversalses
     */
    @Override
    public void cacheResult(List<AirtimeReversals> airtimeReversalses)
    {
        for (AirtimeReversals airtimeReversals : airtimeReversalses)
        {
            if (dummyEntityCache.getResult(AirtimeReversalsImpl.class, airtimeReversals.getPrimaryKey()) == null)
            {
                cacheResult(airtimeReversals);
            }
        }
    }


    /**
     * Clears the cache for all airtime reversalses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(AirtimeReversalsImpl.class);
        dummyFinderCache.clearCache(AirtimeReversalsImpl.class);
    }


    /**
     * Clears the cache for the airtime reversals.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AirtimeReversals airtimeReversals)
    {
        dummyEntityCache.removeResult(AirtimeReversalsImpl.class, airtimeReversals);
    }


    @Override
    public void clearCache(List<AirtimeReversals> airtimeReversalses)
    {
        for (AirtimeReversals airtimeReversals : airtimeReversalses)
        {
            dummyEntityCache.removeResult(AirtimeReversalsImpl.class, airtimeReversals);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(AirtimeReversalsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(AirtimeReversalsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(AirtimeReversalsModelImpl airtimeReversalsModelImpl)
    {
        Object[] args = new Object[]{airtimeReversalsModelImpl.getDispatchOrderDetailIndex(), airtimeReversalsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBydispatchOrderDetailIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBydispatchOrderDetailIndex, args, airtimeReversalsModelImpl);
    }


    /**
     * Creates a new airtime reversals with the primary key. Does not add the airtime
     * reversals to the database.
     *
     * @param airtimeReversalIndex the primary key for the new airtime reversals
     * @return the new airtime reversals
     */
    @Override
    public AirtimeReversals create(long airtimeReversalIndex)
    {
        AirtimeReversals airtimeReversals = new AirtimeReversalsImpl();
        airtimeReversals.setNew(true);
        airtimeReversals.setPrimaryKey(airtimeReversalIndex);
        airtimeReversals.setCompanyId(CompanyThreadLocal.getCompanyId());
        return airtimeReversals;
    }


    /**
     * Removes the airtime reversals with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals that was removed
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    @Override
    public AirtimeReversals remove(long airtimeReversalIndex) throws NoSuchAirtimeReversalsException
    {
        return remove((Serializable) airtimeReversalIndex);
    }


    /**
     * Removes the airtime reversals with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the airtime reversals
     * @return the airtime reversals that was removed
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    @Override
    public AirtimeReversals remove(Serializable primaryKey) throws NoSuchAirtimeReversalsException
    {
        Session session = null;
        try
        {
            session = openSession();
            AirtimeReversals airtimeReversals = (AirtimeReversals) session.get(AirtimeReversalsImpl.class, primaryKey);
            if (airtimeReversals == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAirtimeReversalsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(airtimeReversals);
        }
        catch (NoSuchAirtimeReversalsException noSuchEntityException)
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
    protected AirtimeReversals removeImpl(AirtimeReversals airtimeReversals)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(airtimeReversals))
            {
                airtimeReversals = (AirtimeReversals) session.get(AirtimeReversalsImpl.class, airtimeReversals.getPrimaryKeyObj());
            }
            if (airtimeReversals != null)
            {
                session.delete(airtimeReversals);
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
        if (airtimeReversals != null)
        {
            clearCache(airtimeReversals);
        }
        return airtimeReversals;
    }


    @Override
    public AirtimeReversals updateImpl(AirtimeReversals airtimeReversals)
    {
        boolean isNew = airtimeReversals.isNew();
        if (!(airtimeReversals instanceof AirtimeReversalsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(airtimeReversals.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(airtimeReversals);
                throw new IllegalArgumentException("Implement ModelWrapper in airtimeReversals proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom AirtimeReversals implementation " + airtimeReversals.getClass());
        }
        AirtimeReversalsModelImpl airtimeReversalsModelImpl = (AirtimeReversalsModelImpl) airtimeReversals;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(airtimeReversals);
            }
            else
            {
                airtimeReversals = (AirtimeReversals) session.merge(airtimeReversals);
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
        dummyEntityCache.putResult(AirtimeReversalsImpl.class, airtimeReversalsModelImpl, false, true);
        cacheUniqueFindersCache(airtimeReversalsModelImpl);
        if (isNew)
        {
            airtimeReversals.setNew(false);
        }
        airtimeReversals.resetOriginalValues();
        return airtimeReversals;
    }


    /**
     * Returns the airtime reversals with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the airtime reversals
     * @return the airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    @Override
    public AirtimeReversals findByPrimaryKey(Serializable primaryKey) throws NoSuchAirtimeReversalsException
    {
        AirtimeReversals airtimeReversals = fetchByPrimaryKey(primaryKey);
        if (airtimeReversals == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAirtimeReversalsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return airtimeReversals;
    }


    /**
     * Returns the airtime reversals with the primary key or throws a
     * <code>NoSuchAirtimeReversalsException</code> if it could not be found.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals
     * @throws NoSuchAirtimeReversalsException if a airtime reversals with the primary key
     *             could not be found
     */
    @Override
    public AirtimeReversals findByPrimaryKey(long airtimeReversalIndex) throws NoSuchAirtimeReversalsException
    {
        return findByPrimaryKey((Serializable) airtimeReversalIndex);
    }


    /**
     * Returns the airtime reversals with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param airtimeReversalIndex the primary key of the airtime reversals
     * @return the airtime reversals, or <code>null</code> if a airtime reversals with the
     *         primary key could not be found
     */
    @Override
    public AirtimeReversals fetchByPrimaryKey(long airtimeReversalIndex)
    {
        return fetchByPrimaryKey((Serializable) airtimeReversalIndex);
    }


    /**
     * Returns all the airtime reversalses.
     *
     * @return the airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @return the range of airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findAll(int start, int end, OrderByComparator<AirtimeReversals> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the airtime reversalses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AirtimeReversalsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of airtime reversalses
     * @param end the upper bound of the range of airtime reversalses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of airtime reversalses
     */
    @Override
    public List<AirtimeReversals> findAll(int start, int end, OrderByComparator<AirtimeReversals> orderByComparator, boolean useFinderCache)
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
        List<AirtimeReversals> list = null;
        if (useFinderCache)
        {
            list = (List<AirtimeReversals>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AIRTIMEREVERSALS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AIRTIMEREVERSALS;
                sql = sql.concat(AirtimeReversalsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AirtimeReversals>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the airtime reversalses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AirtimeReversals airtimeReversals : findAll())
        {
            remove(airtimeReversals);
        }
    }


    /**
     * Returns the number of airtime reversalses.
     *
     * @return the number of airtime reversalses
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
                Query query = session.createQuery(_SQL_COUNT_AIRTIMEREVERSALS);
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
        return "AIRTIMEREVERSALINDEX";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AIRTIMEREVERSALS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AirtimeReversalsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the airtime reversals persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new AirtimeReversalsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByaffiliateIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByaffiliateIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"AFFILIATEINDEX", "companyId"}, true);
        _finderPathWithoutPaginationFindByaffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByaffiliateIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"AFFILIATEINDEX", "companyId"}, true);
        _finderPathCountByaffiliateIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByaffiliateIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"AFFILIATEINDEX", "companyId"}, false);
        _finderPathFetchBydispatchOrderDetailIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBydispatchOrderDetailIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"DISPATCHORDERDETAILINDEX", "companyId"}, true);
        _finderPathCountBydispatchOrderDetailIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBydispatchOrderDetailIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"DISPATCHORDERDETAILINDEX", "companyId"}, false);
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
        dummyEntityCache.removeCache(AirtimeReversalsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = FOOPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = FOOPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_AIRTIMEREVERSALS = "SELECT airtimeReversals FROM AirtimeReversals airtimeReversals";
    private static final String _SQL_SELECT_AIRTIMEREVERSALS_WHERE = "SELECT airtimeReversals FROM AirtimeReversals airtimeReversals WHERE ";
    private static final String _SQL_COUNT_AIRTIMEREVERSALS = "SELECT COUNT(airtimeReversals) FROM AirtimeReversals airtimeReversals";
    private static final String _SQL_COUNT_AIRTIMEREVERSALS_WHERE = "SELECT COUNT(airtimeReversals) FROM AirtimeReversals airtimeReversals WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "airtimeReversals.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AirtimeReversals exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AirtimeReversals exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AirtimeReversalsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"airtimeReversalIndex", "salesOrderIndex", "dispatchOrderDetailIndex", "affiliateIndex", "systemUserIndex",
                    "serialNumber", "transactionDate", "comments", "debitedFrom", "creditedTo"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AirtimeReversalsModelArgumentsResolver implements ArgumentsResolver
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
            AirtimeReversalsModelImpl airtimeReversalsModelImpl = (AirtimeReversalsModelImpl) baseModel;
            long columnBitmask = airtimeReversalsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(airtimeReversalsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= airtimeReversalsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(airtimeReversalsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AirtimeReversalsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AirtimeReversalsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AirtimeReversalsModelImpl airtimeReversalsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = airtimeReversalsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = airtimeReversalsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}