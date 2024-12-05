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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryHistoryException;
import com.alepo.se.crm.inventory.model.InventoryRepositoryHistory;
import com.alepo.se.crm.inventory.model.InventoryRepositoryHistoryTable;
import com.alepo.se.crm.inventory.model.impl.InventoryRepositoryHistoryImpl;
import com.alepo.se.crm.inventory.model.impl.InventoryRepositoryHistoryModelImpl;
import com.alepo.se.crm.inventory.service.persistence.InventoryRepositoryHistoryPersistence;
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
 * The persistence implementation for the inventory repository history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InventoryRepositoryHistoryPersistence.class, BasePersistence.class})
public class InventoryRepositoryHistoryPersistenceImpl extends BasePersistenceImpl<InventoryRepositoryHistory>
        implements
            InventoryRepositoryHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InventoryRepositoryHistoryUtil</code> to access the inventory repository
     * history persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InventoryRepositoryHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the inventory repository histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repository histories where companyId = &#63;.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @return the range of matching inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repository histories where companyId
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repository histories where companyId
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator, boolean useFinderCache)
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
        List<InventoryRepositoryHistory> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepositoryHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryRepositoryHistory inventoryRepositoryHistory : list)
                {
                    if (companyId != inventoryRepositoryHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_INVENTORYREPOSITORYHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryRepositoryHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<InventoryRepositoryHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a matching inventory
     *             repository history could not be found
     */
    @Override
    public InventoryRepositoryHistory findByCompanyId_First(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws NoSuchInventoryRepositoryHistoryException
    {
        InventoryRepositoryHistory inventoryRepositoryHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (inventoryRepositoryHistory != null)
        {
            return inventoryRepositoryHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryRepositoryHistoryException(sb.toString());
    }


    /**
     * Returns the first inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository history, or <code>null</code> if a
     *         matching inventory repository history could not be found
     */
    @Override
    public InventoryRepositoryHistory fetchByCompanyId_First(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        List<InventoryRepositoryHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a matching inventory
     *             repository history could not be found
     */
    @Override
    public InventoryRepositoryHistory findByCompanyId_Last(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
            throws NoSuchInventoryRepositoryHistoryException
    {
        InventoryRepositoryHistory inventoryRepositoryHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (inventoryRepositoryHistory != null)
        {
            return inventoryRepositoryHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryRepositoryHistoryException(sb.toString());
    }


    /**
     * Returns the last inventory repository history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository history, or <code>null</code> if a
     *         matching inventory repository history could not be found
     */
    @Override
    public InventoryRepositoryHistory fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryRepositoryHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory repository histories before and after the current inventory
     * repository history in the ordered set where companyId = &#63;.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the current inventory
     *            repository history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    @Override
    public InventoryRepositoryHistory[] findByCompanyId_PrevAndNext(long inventoryRepositoryHistoryIndex, long companyId,
            OrderByComparator<InventoryRepositoryHistory> orderByComparator) throws NoSuchInventoryRepositoryHistoryException
    {
        InventoryRepositoryHistory inventoryRepositoryHistory = findByPrimaryKey(inventoryRepositoryHistoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepositoryHistory[] array = new InventoryRepositoryHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, inventoryRepositoryHistory, companyId, orderByComparator, true);
            array[1] = inventoryRepositoryHistory;
            array[2] = getByCompanyId_PrevAndNext(session, inventoryRepositoryHistory, companyId, orderByComparator, false);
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


    protected InventoryRepositoryHistory getByCompanyId_PrevAndNext(Session session, InventoryRepositoryHistory inventoryRepositoryHistory,
            long companyId, OrderByComparator<InventoryRepositoryHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYREPOSITORYHISTORY_WHERE);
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
            sb.append(InventoryRepositoryHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryRepositoryHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryRepositoryHistory> list = query.list();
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
     * Removes all the inventory repository histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (InventoryRepositoryHistory inventoryRepositoryHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryRepositoryHistory);
        }
    }


    /**
     * Returns the number of inventory repository histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory repository histories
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
            sb.append(_SQL_COUNT_INVENTORYREPOSITORYHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "inventoryRepositoryHistory.companyId = ?";


    public InventoryRepositoryHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("quarantinePeriod", "QuarantinePeriod");
        dbColumnNames.put("releaseDate", "ReleaseDate");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        dbColumnNames.put("customDate1", "customDateField1");
        dbColumnNames.put("customDate2", "customDateField2");
        dbColumnNames.put("customDate3", "customDateField3");
        dbColumnNames.put("customDate4", "customDateField4");
        dbColumnNames.put("customDate5", "customDateField5");
        setDBColumnNames(dbColumnNames);
        setModelClass(InventoryRepositoryHistory.class);
        setModelImplClass(InventoryRepositoryHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(InventoryRepositoryHistoryTable.INSTANCE);
    }


    /**
     * Caches the inventory repository history in the entity cache if it is enabled.
     *
     * @param inventoryRepositoryHistory the inventory repository history
     */
    @Override
    public void cacheResult(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        dummyEntityCache.putResult(InventoryRepositoryHistoryImpl.class, inventoryRepositoryHistory.getPrimaryKey(), inventoryRepositoryHistory);
    }


    /**
     * Caches the inventory repository histories in the entity cache if it is enabled.
     *
     * @param inventoryRepositoryHistories the inventory repository histories
     */
    @Override
    public void cacheResult(List<InventoryRepositoryHistory> inventoryRepositoryHistories)
    {
        for (InventoryRepositoryHistory inventoryRepositoryHistory : inventoryRepositoryHistories)
        {
            if (dummyEntityCache.getResult(InventoryRepositoryHistoryImpl.class, inventoryRepositoryHistory.getPrimaryKey()) == null)
            {
                cacheResult(inventoryRepositoryHistory);
            }
        }
    }


    /**
     * Clears the cache for all inventory repository histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(InventoryRepositoryHistoryImpl.class);
        dummyFinderCache.clearCache(InventoryRepositoryHistoryImpl.class);
    }


    /**
     * Clears the cache for the inventory repository history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        dummyEntityCache.removeResult(InventoryRepositoryHistoryImpl.class, inventoryRepositoryHistory);
    }


    @Override
    public void clearCache(List<InventoryRepositoryHistory> inventoryRepositoryHistories)
    {
        for (InventoryRepositoryHistory inventoryRepositoryHistory : inventoryRepositoryHistories)
        {
            dummyEntityCache.removeResult(InventoryRepositoryHistoryImpl.class, inventoryRepositoryHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(InventoryRepositoryHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(InventoryRepositoryHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new inventory repository history with the primary key. Does not add the
     * inventory repository history to the database.
     *
     * @param inventoryRepositoryHistoryIndex the primary key for the new inventory
     *            repository history
     * @return the new inventory repository history
     */
    @Override
    public InventoryRepositoryHistory create(long inventoryRepositoryHistoryIndex)
    {
        InventoryRepositoryHistory inventoryRepositoryHistory = new InventoryRepositoryHistoryImpl();
        inventoryRepositoryHistory.setNew(true);
        inventoryRepositoryHistory.setPrimaryKey(inventoryRepositoryHistoryIndex);
        inventoryRepositoryHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryRepositoryHistory;
    }


    /**
     * Removes the inventory repository history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history that was removed
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    @Override
    public InventoryRepositoryHistory remove(long inventoryRepositoryHistoryIndex) throws NoSuchInventoryRepositoryHistoryException
    {
        return remove((Serializable) inventoryRepositoryHistoryIndex);
    }


    /**
     * Removes the inventory repository history with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the inventory repository history
     * @return the inventory repository history that was removed
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    @Override
    public InventoryRepositoryHistory remove(Serializable primaryKey) throws NoSuchInventoryRepositoryHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepositoryHistory inventoryRepositoryHistory = (InventoryRepositoryHistory) session.get(InventoryRepositoryHistoryImpl.class,
                    primaryKey);
            if (inventoryRepositoryHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInventoryRepositoryHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(inventoryRepositoryHistory);
        }
        catch (NoSuchInventoryRepositoryHistoryException noSuchEntityException)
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
    protected InventoryRepositoryHistory removeImpl(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(inventoryRepositoryHistory))
            {
                inventoryRepositoryHistory = (InventoryRepositoryHistory) session.get(InventoryRepositoryHistoryImpl.class,
                        inventoryRepositoryHistory.getPrimaryKeyObj());
            }
            if (inventoryRepositoryHistory != null)
            {
                session.delete(inventoryRepositoryHistory);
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
        if (inventoryRepositoryHistory != null)
        {
            clearCache(inventoryRepositoryHistory);
        }
        return inventoryRepositoryHistory;
    }


    @Override
    public InventoryRepositoryHistory updateImpl(InventoryRepositoryHistory inventoryRepositoryHistory)
    {
        boolean isNew = inventoryRepositoryHistory.isNew();
        if (!(inventoryRepositoryHistory instanceof InventoryRepositoryHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(inventoryRepositoryHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(inventoryRepositoryHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in inventoryRepositoryHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom InventoryRepositoryHistory implementation " + inventoryRepositoryHistory.getClass());
        }
        InventoryRepositoryHistoryModelImpl inventoryRepositoryHistoryModelImpl = (InventoryRepositoryHistoryModelImpl) inventoryRepositoryHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(inventoryRepositoryHistory);
            }
            else
            {
                inventoryRepositoryHistory = (InventoryRepositoryHistory) session.merge(inventoryRepositoryHistory);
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
        dummyEntityCache.putResult(InventoryRepositoryHistoryImpl.class, inventoryRepositoryHistoryModelImpl, false, true);
        if (isNew)
        {
            inventoryRepositoryHistory.setNew(false);
        }
        inventoryRepositoryHistory.resetOriginalValues();
        return inventoryRepositoryHistory;
    }


    /**
     * Returns the inventory repository history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the inventory repository history
     * @return the inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    @Override
    public InventoryRepositoryHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchInventoryRepositoryHistoryException
    {
        InventoryRepositoryHistory inventoryRepositoryHistory = fetchByPrimaryKey(primaryKey);
        if (inventoryRepositoryHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInventoryRepositoryHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return inventoryRepositoryHistory;
    }


    /**
     * Returns the inventory repository history with the primary key or throws a
     * <code>NoSuchInventoryRepositoryHistoryException</code> if it could not be found.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history
     * @throws NoSuchInventoryRepositoryHistoryException if a inventory repository history
     *             with the primary key could not be found
     */
    @Override
    public InventoryRepositoryHistory findByPrimaryKey(long inventoryRepositoryHistoryIndex) throws NoSuchInventoryRepositoryHistoryException
    {
        return findByPrimaryKey((Serializable) inventoryRepositoryHistoryIndex);
    }


    /**
     * Returns the inventory repository history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param inventoryRepositoryHistoryIndex the primary key of the inventory repository
     *            history
     * @return the inventory repository history, or <code>null</code> if a inventory
     *         repository history with the primary key could not be found
     */
    @Override
    public InventoryRepositoryHistory fetchByPrimaryKey(long inventoryRepositoryHistoryIndex)
    {
        return fetchByPrimaryKey((Serializable) inventoryRepositoryHistoryIndex);
    }


    /**
     * Returns all the inventory repository histories.
     *
     * @return the inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repository histories.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @return the range of inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repository histories.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findAll(int start, int end, OrderByComparator<InventoryRepositoryHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repository histories.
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
     * <code>InventoryRepositoryHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repository histories
     * @param end the upper bound of the range of inventory repository histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory repository histories
     */
    @Override
    public List<InventoryRepositoryHistory> findAll(int start, int end, OrderByComparator<InventoryRepositoryHistory> orderByComparator,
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
        List<InventoryRepositoryHistory> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepositoryHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INVENTORYREPOSITORYHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INVENTORYREPOSITORYHISTORY;
                sql = sql.concat(InventoryRepositoryHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InventoryRepositoryHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the inventory repository histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InventoryRepositoryHistory inventoryRepositoryHistory : findAll())
        {
            remove(inventoryRepositoryHistory);
        }
    }


    /**
     * Returns the number of inventory repository histories.
     *
     * @return the number of inventory repository histories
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
                Query query = session.createQuery(_SQL_COUNT_INVENTORYREPOSITORYHISTORY);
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
        return "inventoryRepositoryHistoryIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INVENTORYREPOSITORYHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InventoryRepositoryHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the inventory repository history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new InventoryRepositoryHistoryModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(InventoryRepositoryHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_INVENTORYREPOSITORYHISTORY = "SELECT inventoryRepositoryHistory FROM InventoryRepositoryHistory inventoryRepositoryHistory";
    private static final String _SQL_SELECT_INVENTORYREPOSITORYHISTORY_WHERE = "SELECT inventoryRepositoryHistory FROM InventoryRepositoryHistory inventoryRepositoryHistory WHERE ";
    private static final String _SQL_COUNT_INVENTORYREPOSITORYHISTORY = "SELECT COUNT(inventoryRepositoryHistory) FROM InventoryRepositoryHistory inventoryRepositoryHistory";
    private static final String _SQL_COUNT_INVENTORYREPOSITORYHISTORY_WHERE = "SELECT COUNT(inventoryRepositoryHistory) FROM InventoryRepositoryHistory inventoryRepositoryHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "inventoryRepositoryHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InventoryRepositoryHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InventoryRepositoryHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InventoryRepositoryHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"quarantinePeriod", "releaseDate", "customField1",
            "customField2", "customField3", "customField4", "customField5", "customNumField1", "customNumField2", "customNumField3",
            "customNumField4", "customNumField5", "customDate1", "customDate2", "customDate3", "customDate4", "customDate5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InventoryRepositoryHistoryModelArgumentsResolver implements ArgumentsResolver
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
            InventoryRepositoryHistoryModelImpl inventoryRepositoryHistoryModelImpl = (InventoryRepositoryHistoryModelImpl) baseModel;
            long columnBitmask = inventoryRepositoryHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(inventoryRepositoryHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= inventoryRepositoryHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(inventoryRepositoryHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InventoryRepositoryHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InventoryRepositoryHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InventoryRepositoryHistoryModelImpl inventoryRepositoryHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = inventoryRepositoryHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = inventoryRepositoryHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}