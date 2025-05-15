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

import com.alepo.se.crm.pc.exception.NoSuchTaxTypesExtendedException;
import com.alepo.se.crm.pc.model.TaxTypesExtended;
import com.alepo.se.crm.pc.model.TaxTypesExtendedTable;
import com.alepo.se.crm.pc.model.impl.TaxTypesExtendedImpl;
import com.alepo.se.crm.pc.model.impl.TaxTypesExtendedModelImpl;
import com.alepo.se.crm.pc.service.persistence.TaxTypesExtendedPersistence;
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
 * The persistence implementation for the tax types extended service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TaxTypesExtendedPersistence.class, BasePersistence.class})
public class TaxTypesExtendedPersistenceImpl extends BasePersistenceImpl<TaxTypesExtended> implements TaxTypesExtendedPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TaxTypesExtendedUtil</code> to access the tax types extended persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TaxTypesExtendedImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByTaxTypeIndex;
    private FinderPath _finderPathCountByTaxTypeIndex;


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; and companyId = &#63; or
     * throws a <code>NoSuchTaxTypesExtendedException</code> if it could not be found.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    @Override
    public TaxTypesExtended findByTaxTypeIndex(long taxTypeIndex, long companyId) throws NoSuchTaxTypesExtendedException
    {
        TaxTypesExtended taxTypesExtended = fetchByTaxTypeIndex(taxTypeIndex, companyId);
        if (taxTypesExtended == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("taxTypeIndex=");
            sb.append(taxTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchTaxTypesExtendedException(sb.toString());
        }
        return taxTypesExtended;
    }


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the matching tax types extended, or <code>null</code> if a matching tax
     *         types extended could not be found
     */
    @Override
    public TaxTypesExtended fetchByTaxTypeIndex(long taxTypeIndex, long companyId)
    {
        return fetchByTaxTypeIndex(taxTypeIndex, companyId, true);
    }


    /**
     * Returns the tax types extended where taxTypeIndex = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching tax types extended, or <code>null</code> if a matching tax
     *         types extended could not be found
     */
    @Override
    public TaxTypesExtended fetchByTaxTypeIndex(long taxTypeIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{taxTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByTaxTypeIndex, finderArgs);
        }
        if (result instanceof TaxTypesExtended)
        {
            TaxTypesExtended taxTypesExtended = (TaxTypesExtended) result;
            if ((taxTypeIndex != taxTypesExtended.getTaxTypeIndex()) || (companyId != taxTypesExtended.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_TAXTYPESEXTENDED_WHERE);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_TAXTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(taxTypeIndex);
                queryPos.add(companyId);
                List<TaxTypesExtended> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByTaxTypeIndex, finderArgs, list);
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
                                finderArgs = new Object[]{taxTypeIndex, companyId};
                            }
                            _log.warn("TaxTypesExtendedPersistenceImpl.fetchByTaxTypeIndex(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    TaxTypesExtended taxTypesExtended = list.get(0);
                    result = taxTypesExtended;
                    cacheResult(taxTypesExtended);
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
            return (TaxTypesExtended) result;
        }
    }


    /**
     * Removes the tax types extended where taxTypeIndex = &#63; and companyId = &#63;
     * from the database.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the tax types extended that was removed
     */
    @Override
    public TaxTypesExtended removeByTaxTypeIndex(long taxTypeIndex, long companyId) throws NoSuchTaxTypesExtendedException
    {
        TaxTypesExtended taxTypesExtended = findByTaxTypeIndex(taxTypeIndex, companyId);
        return remove(taxTypesExtended);
    }


    /**
     * Returns the number of tax types extendeds where taxTypeIndex = &#63; and companyId
     * = &#63;.
     *
     * @param taxTypeIndex the tax type index
     * @param companyId the company ID
     * @return the number of matching tax types extendeds
     */
    @Override
    public int countByTaxTypeIndex(long taxTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByTaxTypeIndex;
        Object[] finderArgs = new Object[]{taxTypeIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_TAXTYPESEXTENDED_WHERE);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_TAXTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(taxTypeIndex);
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

    private static final String _FINDER_COLUMN_TAXTYPEINDEX_TAXTYPEINDEX_2 = "taxTypesExtended.taxTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_TAXTYPEINDEX_COMPANYID_2 = "taxTypesExtended.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the tax types extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tax types extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @return the range of matching tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the tax types extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tax types extendeds where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findByCompanyId(long companyId, int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator,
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
        List<TaxTypesExtended> list = null;
        if (useFinderCache)
        {
            list = (List<TaxTypesExtended>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TaxTypesExtended taxTypesExtended : list)
                {
                    if (companyId != taxTypesExtended.getCompanyId())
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
            sb.append(_SQL_SELECT_TAXTYPESEXTENDED_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TaxTypesExtendedModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TaxTypesExtended>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    @Override
    public TaxTypesExtended findByCompanyId_First(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
            throws NoSuchTaxTypesExtendedException
    {
        TaxTypesExtended taxTypesExtended = fetchByCompanyId_First(companyId, orderByComparator);
        if (taxTypesExtended != null)
        {
            return taxTypesExtended;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTaxTypesExtendedException(sb.toString());
    }


    /**
     * Returns the first tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching tax types extended, or <code>null</code> if a matching
     *         tax types extended could not be found
     */
    @Override
    public TaxTypesExtended fetchByCompanyId_First(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        List<TaxTypesExtended> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types extended
     * @throws NoSuchTaxTypesExtendedException if a matching tax types extended could not
     *             be found
     */
    @Override
    public TaxTypesExtended findByCompanyId_Last(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
            throws NoSuchTaxTypesExtendedException
    {
        TaxTypesExtended taxTypesExtended = fetchByCompanyId_Last(companyId, orderByComparator);
        if (taxTypesExtended != null)
        {
            return taxTypesExtended;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTaxTypesExtendedException(sb.toString());
    }


    /**
     * Returns the last tax types extended in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching tax types extended, or <code>null</code> if a matching
     *         tax types extended could not be found
     */
    @Override
    public TaxTypesExtended fetchByCompanyId_Last(long companyId, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TaxTypesExtended> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the tax types extendeds before and after the current tax types extended in
     * the ordered set where companyId = &#63;.
     *
     * @param taxTypeExtendedIndex the primary key of the current tax types extended
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next tax types extended
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    @Override
    public TaxTypesExtended[] findByCompanyId_PrevAndNext(long taxTypeExtendedIndex, long companyId,
            OrderByComparator<TaxTypesExtended> orderByComparator) throws NoSuchTaxTypesExtendedException
    {
        TaxTypesExtended taxTypesExtended = findByPrimaryKey(taxTypeExtendedIndex);
        Session session = null;
        try
        {
            session = openSession();
            TaxTypesExtended[] array = new TaxTypesExtendedImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, taxTypesExtended, companyId, orderByComparator, true);
            array[1] = taxTypesExtended;
            array[2] = getByCompanyId_PrevAndNext(session, taxTypesExtended, companyId, orderByComparator, false);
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


    protected TaxTypesExtended getByCompanyId_PrevAndNext(Session session, TaxTypesExtended taxTypesExtended, long companyId,
            OrderByComparator<TaxTypesExtended> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TAXTYPESEXTENDED_WHERE);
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
            sb.append(TaxTypesExtendedModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(taxTypesExtended))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TaxTypesExtended> list = query.list();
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
     * Removes all the tax types extendeds where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TaxTypesExtended taxTypesExtended : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(taxTypesExtended);
        }
    }


    /**
     * Returns the number of tax types extendeds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching tax types extendeds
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
            sb.append(_SQL_COUNT_TAXTYPESEXTENDED_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "taxTypesExtended.companyId = ?";


    public TaxTypesExtendedPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("taxTypeExtendedIndex", "TAXTYPEEXTENDEDINDEX");
        dbColumnNames.put("taxTypeIndex", "TAXTYPEINDEX");
        dbColumnNames.put("taxFourDesc", "TAX4DESC");
        dbColumnNames.put("taxFourRate", "TAX4RATE");
        dbColumnNames.put("taxFourApplyState", "TAX4APPLYSTATE");
        dbColumnNames.put("taxFourGlCode", "TAX4GLCODE");
        dbColumnNames.put("taxFiveDesc", "TAX5DESC");
        dbColumnNames.put("taxFiveRate", "TAX5RATE");
        dbColumnNames.put("taxFiveApplyState", "TAX5APPLYSTATE");
        dbColumnNames.put("taxFiveGlCode", "TAX5GLCODE");
        dbColumnNames.put("taxSixDesc", "TAX6DESC");
        dbColumnNames.put("taxSixRate", "TAX6RATE");
        dbColumnNames.put("taxSixApplyState", "TAX6APPLYSTATE");
        dbColumnNames.put("taxSixGlCode", "TAX6GLCODE");
        dbColumnNames.put("taxSevenDesc", "TAX7DESC");
        dbColumnNames.put("taxSevenRate", "TAX7RATE");
        dbColumnNames.put("taxSevenApplyState", "TAX7APPLYSTATE");
        dbColumnNames.put("taxSevenGlCode", "TAX7GLCODE");
        dbColumnNames.put("taxEightDesc", "TAX8DESC");
        dbColumnNames.put("taxEightRate", "TAX8RATE");
        dbColumnNames.put("taxEightApplyState", "TAX8APPLYSTATE");
        dbColumnNames.put("taxEightGlCode", "TAX8GLCODE");
        dbColumnNames.put("taxNineDesc", "TAX9DESC");
        dbColumnNames.put("taxNineRate", "TAX9RATE");
        dbColumnNames.put("taxNineApplyState", "TAX9APPLYSTATE");
        dbColumnNames.put("taxNineGlCode", "TAX9GLCODE");
        dbColumnNames.put("taxTenDesc", "TAX10DESC");
        dbColumnNames.put("taxTenRate", "TAX10RATE");
        dbColumnNames.put("taxTenApplyState", "TAX10APPLYSTATE");
        dbColumnNames.put("taxTenGlCode", "TAX10GLCODE");
        setDBColumnNames(dbColumnNames);
        setModelClass(TaxTypesExtended.class);
        setModelImplClass(TaxTypesExtendedImpl.class);
        setModelPKClass(long.class);
        setTable(TaxTypesExtendedTable.INSTANCE);
    }


    /**
     * Caches the tax types extended in the entity cache if it is enabled.
     *
     * @param taxTypesExtended the tax types extended
     */
    @Override
    public void cacheResult(TaxTypesExtended taxTypesExtended)
    {
        entityCache.putResult(TaxTypesExtendedImpl.class, taxTypesExtended.getPrimaryKey(), taxTypesExtended);
        finderCache.putResult(_finderPathFetchByTaxTypeIndex, new Object[]{taxTypesExtended.getTaxTypeIndex(), taxTypesExtended.getCompanyId()},
                taxTypesExtended);
    }


    /**
     * Caches the tax types extendeds in the entity cache if it is enabled.
     *
     * @param taxTypesExtendeds the tax types extendeds
     */
    @Override
    public void cacheResult(List<TaxTypesExtended> taxTypesExtendeds)
    {
        for (TaxTypesExtended taxTypesExtended : taxTypesExtendeds)
        {
            if (entityCache.getResult(TaxTypesExtendedImpl.class, taxTypesExtended.getPrimaryKey()) == null)
            {
                cacheResult(taxTypesExtended);
            }
        }
    }


    /**
     * Clears the cache for all tax types extendeds.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(TaxTypesExtendedImpl.class);
        finderCache.clearCache(TaxTypesExtendedImpl.class);
    }


    /**
     * Clears the cache for the tax types extended.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TaxTypesExtended taxTypesExtended)
    {
        entityCache.removeResult(TaxTypesExtendedImpl.class, taxTypesExtended);
    }


    @Override
    public void clearCache(List<TaxTypesExtended> taxTypesExtendeds)
    {
        for (TaxTypesExtended taxTypesExtended : taxTypesExtendeds)
        {
            entityCache.removeResult(TaxTypesExtendedImpl.class, taxTypesExtended);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(TaxTypesExtendedImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(TaxTypesExtendedImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(TaxTypesExtendedModelImpl taxTypesExtendedModelImpl)
    {
        Object[] args = new Object[]{taxTypesExtendedModelImpl.getTaxTypeIndex(), taxTypesExtendedModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByTaxTypeIndex, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByTaxTypeIndex, args, taxTypesExtendedModelImpl);
    }


    /**
     * Creates a new tax types extended with the primary key. Does not add the tax types
     * extended to the database.
     *
     * @param taxTypeExtendedIndex the primary key for the new tax types extended
     * @return the new tax types extended
     */
    @Override
    public TaxTypesExtended create(long taxTypeExtendedIndex)
    {
        TaxTypesExtended taxTypesExtended = new TaxTypesExtendedImpl();
        taxTypesExtended.setNew(true);
        taxTypesExtended.setPrimaryKey(taxTypeExtendedIndex);
        taxTypesExtended.setCompanyId(CompanyThreadLocal.getCompanyId());
        return taxTypesExtended;
    }


    /**
     * Removes the tax types extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended that was removed
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    @Override
    public TaxTypesExtended remove(long taxTypeExtendedIndex) throws NoSuchTaxTypesExtendedException
    {
        return remove((Serializable) taxTypeExtendedIndex);
    }


    /**
     * Removes the tax types extended with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the tax types extended
     * @return the tax types extended that was removed
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    @Override
    public TaxTypesExtended remove(Serializable primaryKey) throws NoSuchTaxTypesExtendedException
    {
        Session session = null;
        try
        {
            session = openSession();
            TaxTypesExtended taxTypesExtended = (TaxTypesExtended) session.get(TaxTypesExtendedImpl.class, primaryKey);
            if (taxTypesExtended == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTaxTypesExtendedException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(taxTypesExtended);
        }
        catch (NoSuchTaxTypesExtendedException noSuchEntityException)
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
    protected TaxTypesExtended removeImpl(TaxTypesExtended taxTypesExtended)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(taxTypesExtended))
            {
                taxTypesExtended = (TaxTypesExtended) session.get(TaxTypesExtendedImpl.class, taxTypesExtended.getPrimaryKeyObj());
            }
            if (taxTypesExtended != null)
            {
                session.delete(taxTypesExtended);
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
        if (taxTypesExtended != null)
        {
            clearCache(taxTypesExtended);
        }
        return taxTypesExtended;
    }


    @Override
    public TaxTypesExtended updateImpl(TaxTypesExtended taxTypesExtended)
    {
        boolean isNew = taxTypesExtended.isNew();
        if (!(taxTypesExtended instanceof TaxTypesExtendedModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(taxTypesExtended.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(taxTypesExtended);
                throw new IllegalArgumentException("Implement ModelWrapper in taxTypesExtended proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TaxTypesExtended implementation " + taxTypesExtended.getClass());
        }
        TaxTypesExtendedModelImpl taxTypesExtendedModelImpl = (TaxTypesExtendedModelImpl) taxTypesExtended;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(taxTypesExtended);
            }
            else
            {
                taxTypesExtended = (TaxTypesExtended) session.merge(taxTypesExtended);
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
        entityCache.putResult(TaxTypesExtendedImpl.class, taxTypesExtendedModelImpl, false, true);
        cacheUniqueFindersCache(taxTypesExtendedModelImpl);
        if (isNew)
        {
            taxTypesExtended.setNew(false);
        }
        taxTypesExtended.resetOriginalValues();
        return taxTypesExtended;
    }


    /**
     * Returns the tax types extended with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the tax types extended
     * @return the tax types extended
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    @Override
    public TaxTypesExtended findByPrimaryKey(Serializable primaryKey) throws NoSuchTaxTypesExtendedException
    {
        TaxTypesExtended taxTypesExtended = fetchByPrimaryKey(primaryKey);
        if (taxTypesExtended == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTaxTypesExtendedException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return taxTypesExtended;
    }


    /**
     * Returns the tax types extended with the primary key or throws a
     * <code>NoSuchTaxTypesExtendedException</code> if it could not be found.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended
     * @throws NoSuchTaxTypesExtendedException if a tax types extended with the primary
     *             key could not be found
     */
    @Override
    public TaxTypesExtended findByPrimaryKey(long taxTypeExtendedIndex) throws NoSuchTaxTypesExtendedException
    {
        return findByPrimaryKey((Serializable) taxTypeExtendedIndex);
    }


    /**
     * Returns the tax types extended with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param taxTypeExtendedIndex the primary key of the tax types extended
     * @return the tax types extended, or <code>null</code> if a tax types extended with
     *         the primary key could not be found
     */
    @Override
    public TaxTypesExtended fetchByPrimaryKey(long taxTypeExtendedIndex)
    {
        return fetchByPrimaryKey((Serializable) taxTypeExtendedIndex);
    }


    /**
     * Returns all the tax types extendeds.
     *
     * @return the tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @return the range of tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findAll(int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the tax types extendeds.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TaxTypesExtendedModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of tax types extendeds
     * @param end the upper bound of the range of tax types extendeds (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of tax types extendeds
     */
    @Override
    public List<TaxTypesExtended> findAll(int start, int end, OrderByComparator<TaxTypesExtended> orderByComparator, boolean useFinderCache)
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
        List<TaxTypesExtended> list = null;
        if (useFinderCache)
        {
            list = (List<TaxTypesExtended>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TAXTYPESEXTENDED);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TAXTYPESEXTENDED;
                sql = sql.concat(TaxTypesExtendedModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TaxTypesExtended>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the tax types extendeds from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TaxTypesExtended taxTypesExtended : findAll())
        {
            remove(taxTypesExtended);
        }
    }


    /**
     * Returns the number of tax types extendeds.
     *
     * @return the number of tax types extendeds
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
                Query query = session.createQuery(_SQL_COUNT_TAXTYPESEXTENDED);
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
        return "TAXTYPEEXTENDEDINDEX";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TAXTYPESEXTENDED;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TaxTypesExtendedModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the tax types extended persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TaxTypesExtendedModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByTaxTypeIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByTaxTypeIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"TAXTYPEINDEX", "companyId"}, true);
        _finderPathCountByTaxTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByTaxTypeIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"TAXTYPEINDEX", "companyId"}, false);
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
        entityCache.removeCache(TaxTypesExtendedImpl.class.getName());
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
    private static final String _SQL_SELECT_TAXTYPESEXTENDED = "SELECT taxTypesExtended FROM TaxTypesExtended taxTypesExtended";
    private static final String _SQL_SELECT_TAXTYPESEXTENDED_WHERE = "SELECT taxTypesExtended FROM TaxTypesExtended taxTypesExtended WHERE ";
    private static final String _SQL_COUNT_TAXTYPESEXTENDED = "SELECT COUNT(taxTypesExtended) FROM TaxTypesExtended taxTypesExtended";
    private static final String _SQL_COUNT_TAXTYPESEXTENDED_WHERE = "SELECT COUNT(taxTypesExtended) FROM TaxTypesExtended taxTypesExtended WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "taxTypesExtended.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TaxTypesExtended exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TaxTypesExtended exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TaxTypesExtendedPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"taxTypeExtendedIndex", "taxTypeIndex", "taxFourDesc",
            "taxFourRate", "taxFourApplyState", "taxFourGlCode", "taxFiveDesc", "taxFiveRate", "taxFiveApplyState", "taxFiveGlCode", "taxSixDesc",
            "taxSixRate", "taxSixApplyState", "taxSixGlCode", "taxSevenDesc", "taxSevenRate", "taxSevenApplyState", "taxSevenGlCode", "taxEightDesc",
            "taxEightRate", "taxEightApplyState", "taxEightGlCode", "taxNineDesc", "taxNineRate", "taxNineApplyState", "taxNineGlCode", "taxTenDesc",
            "taxTenRate", "taxTenApplyState", "taxTenGlCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TaxTypesExtendedModelArgumentsResolver implements ArgumentsResolver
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
            TaxTypesExtendedModelImpl taxTypesExtendedModelImpl = (TaxTypesExtendedModelImpl) baseModel;
            long columnBitmask = taxTypesExtendedModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(taxTypesExtendedModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= taxTypesExtendedModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(taxTypesExtendedModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TaxTypesExtendedImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TaxTypesExtendedTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TaxTypesExtendedModelImpl taxTypesExtendedModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = taxTypesExtendedModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = taxTypesExtendedModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}