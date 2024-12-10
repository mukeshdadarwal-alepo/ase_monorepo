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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryDepletionThresholdException;
import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;
import com.alepo.se.crm.inventory.model.InventoryDepletionThresholdTable;
import com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdImpl;
import com.alepo.se.crm.inventory.model.impl.InventoryDepletionThresholdModelImpl;
import com.alepo.se.crm.inventory.service.persistence.InventoryDepletionThresholdPersistence;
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
 * The persistence implementation for the inventory depletion threshold service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InventoryDepletionThresholdPersistence.class, BasePersistence.class})
public class InventoryDepletionThresholdPersistenceImpl extends BasePersistenceImpl<InventoryDepletionThreshold>
        implements
            InventoryDepletionThresholdPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InventoryDepletionThresholdUtil</code> to access the inventory depletion
     * threshold persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InventoryDepletionThresholdImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByInventoryDepletionThresholds;
    private FinderPath _finderPathWithoutPaginationFindByInventoryDepletionThresholds;
    private FinderPath _finderPathCountByInventoryDepletionThresholds;


    /**
     * Returns all the inventory depletion thresholds where affiliateIndex = &#63; and
     * companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId)
    {
        return findByInventoryDepletionThresholds(affiliateIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory depletion thresholds where affiliateIndex =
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
     * include the default ORDER BY logic from
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end)
    {
        return findByInventoryDepletionThresholds(affiliateIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where
     * affiliateIndex = &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return findByInventoryDepletionThresholds(affiliateIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where
     * affiliateIndex = &#63; and companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByInventoryDepletionThresholds(long affiliateIndex, long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByInventoryDepletionThresholds;
                finderArgs = new Object[]{affiliateIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByInventoryDepletionThresholds;
            finderArgs = new Object[]{affiliateIndex, companyId, start, end, orderByComparator};
        }
        List<InventoryDepletionThreshold> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryDepletionThreshold>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryDepletionThreshold inventoryDepletionThreshold : list)
                {
                    if ((affiliateIndex != inventoryDepletionThreshold.getAffiliateIndex())
                            || (companyId != inventoryDepletionThreshold.getCompanyId()))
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
            sb.append(_SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryDepletionThresholdModelImpl.ORDER_BY_JPQL);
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
                list = (List<InventoryDepletionThreshold>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold findByInventoryDepletionThresholds_First(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator) throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = fetchByInventoryDepletionThresholds_First(affiliateIndex, companyId,
                orderByComparator);
        if (inventoryDepletionThreshold != null)
        {
            return inventoryDepletionThreshold;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryDepletionThresholdException(sb.toString());
    }


    /**
     * Returns the first inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByInventoryDepletionThresholds_First(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        List<InventoryDepletionThreshold> list = findByInventoryDepletionThresholds(affiliateIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold findByInventoryDepletionThresholds_Last(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator) throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = fetchByInventoryDepletionThresholds_Last(affiliateIndex, companyId,
                orderByComparator);
        if (inventoryDepletionThreshold != null)
        {
            return inventoryDepletionThreshold;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("affiliateIndex=");
        sb.append(affiliateIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryDepletionThresholdException(sb.toString());
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where
     * affiliateIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByInventoryDepletionThresholds_Last(long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        int count = countByInventoryDepletionThresholds(affiliateIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryDepletionThreshold> list = findByInventoryDepletionThresholds(affiliateIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory depletion thresholds before and after the current inventory
     * depletion threshold in the ordered set where affiliateIndex = &#63; and companyId =
     * &#63;.
     *
     * @param thresholdIndex the primary key of the current inventory depletion threshold
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold[] findByInventoryDepletionThresholds_PrevAndNext(long thresholdIndex, long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator) throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = findByPrimaryKey(thresholdIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryDepletionThreshold[] array = new InventoryDepletionThresholdImpl[3];
            array[0] = getByInventoryDepletionThresholds_PrevAndNext(session, inventoryDepletionThreshold, affiliateIndex, companyId,
                    orderByComparator, true);
            array[1] = inventoryDepletionThreshold;
            array[2] = getByInventoryDepletionThresholds_PrevAndNext(session, inventoryDepletionThreshold, affiliateIndex, companyId,
                    orderByComparator, false);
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


    protected InventoryDepletionThreshold getByInventoryDepletionThresholds_PrevAndNext(Session session,
            InventoryDepletionThreshold inventoryDepletionThreshold, long affiliateIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
        sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_AFFILIATEINDEX_2);
        sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_COMPANYID_2);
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
            sb.append(InventoryDepletionThresholdModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryDepletionThreshold))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryDepletionThreshold> list = query.list();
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
     * Removes all the inventory depletion thresholds where affiliateIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     */
    @Override
    public void removeByInventoryDepletionThresholds(long affiliateIndex, long companyId)
    {
        for (InventoryDepletionThreshold inventoryDepletionThreshold : findByInventoryDepletionThresholds(affiliateIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryDepletionThreshold);
        }
    }


    /**
     * Returns the number of inventory depletion thresholds where affiliateIndex = &#63;
     * and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    @Override
    public int countByInventoryDepletionThresholds(long affiliateIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByInventoryDepletionThresholds;
        Object[] finderArgs = new Object[]{affiliateIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_AFFILIATEINDEX_2 = "inventoryDepletionThreshold.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLDS_COMPANYID_2 = "inventoryDepletionThreshold.companyId = ?";
    private FinderPath _finderPathFetchByInventoryDepletionThreshold;
    private FinderPath _finderPathCountByInventoryDepletionThreshold;


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchInventoryDepletionThresholdException</code> if it could not be found.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold findByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = fetchByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId);
        if (inventoryDepletionThreshold == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("affiliateIndex=");
            sb.append(affiliateIndex);
            sb.append(", inventoryTypeIndex=");
            sb.append(inventoryTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryDepletionThresholdException(sb.toString());
        }
        return inventoryDepletionThreshold;
    }


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
    {
        return fetchByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId, true);
    }


    /**
     * Returns the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{affiliateIndex, inventoryTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByInventoryDepletionThreshold, finderArgs);
        }
        if (result instanceof InventoryDepletionThreshold)
        {
            InventoryDepletionThreshold inventoryDepletionThreshold = (InventoryDepletionThreshold) result;
            if ((affiliateIndex != inventoryDepletionThreshold.getAffiliateIndex())
                    || (inventoryTypeIndex != inventoryDepletionThreshold.getInventoryTypeIndex())
                    || (companyId != inventoryDepletionThreshold.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(inventoryTypeIndex);
                queryPos.add(companyId);
                List<InventoryDepletionThreshold> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByInventoryDepletionThreshold, finderArgs, list);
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
                                finderArgs = new Object[]{affiliateIndex, inventoryTypeIndex, companyId};
                            }
                            _log.warn(
                                    "InventoryDepletionThresholdPersistenceImpl.fetchByInventoryDepletionThreshold(long, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryDepletionThreshold inventoryDepletionThreshold = list.get(0);
                    result = inventoryDepletionThreshold;
                    cacheResult(inventoryDepletionThreshold);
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
            return (InventoryDepletionThreshold) result;
        }
    }


    /**
     * Removes the inventory depletion threshold where affiliateIndex = &#63; and
     * inventoryTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the inventory depletion threshold that was removed
     */
    @Override
    public InventoryDepletionThreshold removeByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
            throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = findByInventoryDepletionThreshold(affiliateIndex, inventoryTypeIndex, companyId);
        return remove(inventoryDepletionThreshold);
    }


    /**
     * Returns the number of inventory depletion thresholds where affiliateIndex = &#63;
     * and inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param affiliateIndex the affiliate index
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
     */
    @Override
    public int countByInventoryDepletionThreshold(long affiliateIndex, long inventoryTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByInventoryDepletionThreshold;
        Object[] finderArgs = new Object[]{affiliateIndex, inventoryTypeIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_AFFILIATEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(affiliateIndex);
                queryPos.add(inventoryTypeIndex);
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

    private static final String _FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_AFFILIATEINDEX_2 = "inventoryDepletionThreshold.affiliateIndex = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_INVENTORYTYPEINDEX_2 = "inventoryDepletionThreshold.inventoryTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYDEPLETIONTHRESHOLD_COMPANYID_2 = "inventoryDepletionThreshold.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the inventory depletion thresholds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory depletion thresholds where companyId = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where companyId
     * = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds where companyId
     * = &#63;.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean useFinderCache)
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
        List<InventoryDepletionThreshold> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryDepletionThreshold>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryDepletionThreshold inventoryDepletionThreshold : list)
                {
                    if (companyId != inventoryDepletionThreshold.getCompanyId())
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
            sb.append(_SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryDepletionThresholdModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<InventoryDepletionThreshold>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory depletion threshold in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold findByCompanyId_First(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = fetchByCompanyId_First(companyId, orderByComparator);
        if (inventoryDepletionThreshold != null)
        {
            return inventoryDepletionThreshold;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryDepletionThresholdException(sb.toString());
    }


    /**
     * Returns the first inventory depletion threshold in the ordered set where companyId
     * = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByCompanyId_First(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        List<InventoryDepletionThreshold> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a matching inventory
     *             depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold findByCompanyId_Last(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
            throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = fetchByCompanyId_Last(companyId, orderByComparator);
        if (inventoryDepletionThreshold != null)
        {
            return inventoryDepletionThreshold;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryDepletionThresholdException(sb.toString());
    }


    /**
     * Returns the last inventory depletion threshold in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory depletion threshold, or <code>null</code> if a
     *         matching inventory depletion threshold could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryDepletionThreshold> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory depletion thresholds before and after the current inventory
     * depletion threshold in the ordered set where companyId = &#63;.
     *
     * @param thresholdIndex the primary key of the current inventory depletion threshold
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold[] findByCompanyId_PrevAndNext(long thresholdIndex, long companyId,
            OrderByComparator<InventoryDepletionThreshold> orderByComparator) throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = findByPrimaryKey(thresholdIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryDepletionThreshold[] array = new InventoryDepletionThresholdImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, inventoryDepletionThreshold, companyId, orderByComparator, true);
            array[1] = inventoryDepletionThreshold;
            array[2] = getByCompanyId_PrevAndNext(session, inventoryDepletionThreshold, companyId, orderByComparator, false);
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


    protected InventoryDepletionThreshold getByCompanyId_PrevAndNext(Session session, InventoryDepletionThreshold inventoryDepletionThreshold,
            long companyId, OrderByComparator<InventoryDepletionThreshold> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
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
            sb.append(InventoryDepletionThresholdModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryDepletionThreshold))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryDepletionThreshold> list = query.list();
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
     * Removes all the inventory depletion thresholds where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (InventoryDepletionThreshold inventoryDepletionThreshold : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryDepletionThreshold);
        }
    }


    /**
     * Returns the number of inventory depletion thresholds where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory depletion thresholds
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
            sb.append(_SQL_COUNT_INVENTORYDEPLETIONTHRESHOLD_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "inventoryDepletionThreshold.companyId = ?";


    public InventoryDepletionThresholdPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(InventoryDepletionThreshold.class);
        setModelImplClass(InventoryDepletionThresholdImpl.class);
        setModelPKClass(long.class);
        setTable(InventoryDepletionThresholdTable.INSTANCE);
    }


    /**
     * Caches the inventory depletion threshold in the entity cache if it is enabled.
     *
     * @param inventoryDepletionThreshold the inventory depletion threshold
     */
    @Override
    public void cacheResult(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        dummyEntityCache.putResult(InventoryDepletionThresholdImpl.class, inventoryDepletionThreshold.getPrimaryKey(), inventoryDepletionThreshold);
        dummyFinderCache.putResult(
                _finderPathFetchByInventoryDepletionThreshold, new Object[]{inventoryDepletionThreshold.getAffiliateIndex(),
                        inventoryDepletionThreshold.getInventoryTypeIndex(), inventoryDepletionThreshold.getCompanyId()},
                inventoryDepletionThreshold);
    }


    /**
     * Caches the inventory depletion thresholds in the entity cache if it is enabled.
     *
     * @param inventoryDepletionThresholds the inventory depletion thresholds
     */
    @Override
    public void cacheResult(List<InventoryDepletionThreshold> inventoryDepletionThresholds)
    {
        for (InventoryDepletionThreshold inventoryDepletionThreshold : inventoryDepletionThresholds)
        {
            if (dummyEntityCache.getResult(InventoryDepletionThresholdImpl.class, inventoryDepletionThreshold.getPrimaryKey()) == null)
            {
                cacheResult(inventoryDepletionThreshold);
            }
        }
    }


    /**
     * Clears the cache for all inventory depletion thresholds.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(InventoryDepletionThresholdImpl.class);
        dummyFinderCache.clearCache(InventoryDepletionThresholdImpl.class);
    }


    /**
     * Clears the cache for the inventory depletion threshold.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        dummyEntityCache.removeResult(InventoryDepletionThresholdImpl.class, inventoryDepletionThreshold);
    }


    @Override
    public void clearCache(List<InventoryDepletionThreshold> inventoryDepletionThresholds)
    {
        for (InventoryDepletionThreshold inventoryDepletionThreshold : inventoryDepletionThresholds)
        {
            dummyEntityCache.removeResult(InventoryDepletionThresholdImpl.class, inventoryDepletionThreshold);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(InventoryDepletionThresholdImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(InventoryDepletionThresholdImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(InventoryDepletionThresholdModelImpl inventoryDepletionThresholdModelImpl)
    {
        Object[] args = new Object[]{inventoryDepletionThresholdModelImpl.getAffiliateIndex(),
                inventoryDepletionThresholdModelImpl.getInventoryTypeIndex(), inventoryDepletionThresholdModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByInventoryDepletionThreshold, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByInventoryDepletionThreshold, args, inventoryDepletionThresholdModelImpl);
    }


    /**
     * Creates a new inventory depletion threshold with the primary key. Does not add the
     * inventory depletion threshold to the database.
     *
     * @param thresholdIndex the primary key for the new inventory depletion threshold
     * @return the new inventory depletion threshold
     */
    @Override
    public InventoryDepletionThreshold create(long thresholdIndex)
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = new InventoryDepletionThresholdImpl();
        inventoryDepletionThreshold.setNew(true);
        inventoryDepletionThreshold.setPrimaryKey(thresholdIndex);
        inventoryDepletionThreshold.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryDepletionThreshold;
    }


    /**
     * Removes the inventory depletion threshold with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold remove(long thresholdIndex) throws NoSuchInventoryDepletionThresholdException
    {
        return remove((Serializable) thresholdIndex);
    }


    /**
     * Removes the inventory depletion threshold with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold that was removed
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold remove(Serializable primaryKey) throws NoSuchInventoryDepletionThresholdException
    {
        Session session = null;
        try
        {
            session = openSession();
            InventoryDepletionThreshold inventoryDepletionThreshold = (InventoryDepletionThreshold) session.get(InventoryDepletionThresholdImpl.class,
                    primaryKey);
            if (inventoryDepletionThreshold == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInventoryDepletionThresholdException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(inventoryDepletionThreshold);
        }
        catch (NoSuchInventoryDepletionThresholdException noSuchEntityException)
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
    protected InventoryDepletionThreshold removeImpl(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(inventoryDepletionThreshold))
            {
                inventoryDepletionThreshold = (InventoryDepletionThreshold) session.get(InventoryDepletionThresholdImpl.class,
                        inventoryDepletionThreshold.getPrimaryKeyObj());
            }
            if (inventoryDepletionThreshold != null)
            {
                session.delete(inventoryDepletionThreshold);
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
        if (inventoryDepletionThreshold != null)
        {
            clearCache(inventoryDepletionThreshold);
        }
        return inventoryDepletionThreshold;
    }


    @Override
    public InventoryDepletionThreshold updateImpl(InventoryDepletionThreshold inventoryDepletionThreshold)
    {
        boolean isNew = inventoryDepletionThreshold.isNew();
        if (!(inventoryDepletionThreshold instanceof InventoryDepletionThresholdModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(inventoryDepletionThreshold.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(inventoryDepletionThreshold);
                throw new IllegalArgumentException("Implement ModelWrapper in inventoryDepletionThreshold proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom InventoryDepletionThreshold implementation " + inventoryDepletionThreshold.getClass());
        }
        InventoryDepletionThresholdModelImpl inventoryDepletionThresholdModelImpl = (InventoryDepletionThresholdModelImpl) inventoryDepletionThreshold;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(inventoryDepletionThreshold);
            }
            else
            {
                inventoryDepletionThreshold = (InventoryDepletionThreshold) session.merge(inventoryDepletionThreshold);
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
        dummyEntityCache.putResult(InventoryDepletionThresholdImpl.class, inventoryDepletionThresholdModelImpl, false, true);
        cacheUniqueFindersCache(inventoryDepletionThresholdModelImpl);
        if (isNew)
        {
            inventoryDepletionThreshold.setNew(false);
        }
        inventoryDepletionThreshold.resetOriginalValues();
        return inventoryDepletionThreshold;
    }


    /**
     * Returns the inventory depletion threshold with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold findByPrimaryKey(Serializable primaryKey) throws NoSuchInventoryDepletionThresholdException
    {
        InventoryDepletionThreshold inventoryDepletionThreshold = fetchByPrimaryKey(primaryKey);
        if (inventoryDepletionThreshold == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInventoryDepletionThresholdException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return inventoryDepletionThreshold;
    }


    /**
     * Returns the inventory depletion threshold with the primary key or throws a
     * <code>NoSuchInventoryDepletionThresholdException</code> if it could not be found.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold
     * @throws NoSuchInventoryDepletionThresholdException if a inventory depletion
     *             threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold findByPrimaryKey(long thresholdIndex) throws NoSuchInventoryDepletionThresholdException
    {
        return findByPrimaryKey((Serializable) thresholdIndex);
    }


    /**
     * Returns the inventory depletion threshold with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param thresholdIndex the primary key of the inventory depletion threshold
     * @return the inventory depletion threshold, or <code>null</code> if a inventory
     *         depletion threshold with the primary key could not be found
     */
    @Override
    public InventoryDepletionThreshold fetchByPrimaryKey(long thresholdIndex)
    {
        return fetchByPrimaryKey((Serializable) thresholdIndex);
    }


    /**
     * Returns all the inventory depletion thresholds.
     *
     * @return the inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @return the range of inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findAll(int start, int end, OrderByComparator<InventoryDepletionThreshold> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory depletion thresholds.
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
     * <code>InventoryDepletionThresholdModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory depletion thresholds
     * @param end the upper bound of the range of inventory depletion thresholds (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory depletion thresholds
     */
    @Override
    public List<InventoryDepletionThreshold> findAll(int start, int end, OrderByComparator<InventoryDepletionThreshold> orderByComparator,
            boolean useFinderCache)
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
        List<InventoryDepletionThreshold> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryDepletionThreshold>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD;
                sql = sql.concat(InventoryDepletionThresholdModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InventoryDepletionThreshold>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the inventory depletion thresholds from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InventoryDepletionThreshold inventoryDepletionThreshold : findAll())
        {
            remove(inventoryDepletionThreshold);
        }
    }


    /**
     * Returns the number of inventory depletion thresholds.
     *
     * @return the number of inventory depletion thresholds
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
                Query query = session.createQuery(_SQL_COUNT_INVENTORYDEPLETIONTHRESHOLD);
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
        return "thresholdIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InventoryDepletionThresholdModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the inventory depletion threshold persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new InventoryDepletionThresholdModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByInventoryDepletionThresholds = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByInventoryDepletionThresholds", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"affiliateIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByInventoryDepletionThresholds = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByInventoryDepletionThresholds", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"affiliateIndex", "companyId"}, true);
        _finderPathCountByInventoryDepletionThresholds = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByInventoryDepletionThresholds", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"affiliateIndex", "companyId"}, false);
        _finderPathFetchByInventoryDepletionThreshold = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByInventoryDepletionThreshold",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"affiliateIndex", "InventoryTypeIndex", "companyId"}, true);
        _finderPathCountByInventoryDepletionThreshold = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByInventoryDepletionThreshold", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"affiliateIndex", "InventoryTypeIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(InventoryDepletionThresholdImpl.class.getName());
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
    private static final String _SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD = "SELECT inventoryDepletionThreshold FROM InventoryDepletionThreshold inventoryDepletionThreshold";
    private static final String _SQL_SELECT_INVENTORYDEPLETIONTHRESHOLD_WHERE = "SELECT inventoryDepletionThreshold FROM InventoryDepletionThreshold inventoryDepletionThreshold WHERE ";
    private static final String _SQL_COUNT_INVENTORYDEPLETIONTHRESHOLD = "SELECT COUNT(inventoryDepletionThreshold) FROM InventoryDepletionThreshold inventoryDepletionThreshold";
    private static final String _SQL_COUNT_INVENTORYDEPLETIONTHRESHOLD_WHERE = "SELECT COUNT(inventoryDepletionThreshold) FROM InventoryDepletionThreshold inventoryDepletionThreshold WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "inventoryDepletionThreshold.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InventoryDepletionThreshold exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InventoryDepletionThreshold exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InventoryDepletionThresholdPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"inventoryTypeIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InventoryDepletionThresholdModelArgumentsResolver implements ArgumentsResolver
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
            InventoryDepletionThresholdModelImpl inventoryDepletionThresholdModelImpl = (InventoryDepletionThresholdModelImpl) baseModel;
            long columnBitmask = inventoryDepletionThresholdModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(inventoryDepletionThresholdModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= inventoryDepletionThresholdModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(inventoryDepletionThresholdModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InventoryDepletionThresholdImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InventoryDepletionThresholdTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InventoryDepletionThresholdModelImpl inventoryDepletionThresholdModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = inventoryDepletionThresholdModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = inventoryDepletionThresholdModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}