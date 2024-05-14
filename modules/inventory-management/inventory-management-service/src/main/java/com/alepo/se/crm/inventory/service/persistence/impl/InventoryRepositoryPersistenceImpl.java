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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryRepositoryTable;
import com.alepo.se.crm.inventory.model.impl.InventoryRepositoryImpl;
import com.alepo.se.crm.inventory.model.impl.InventoryRepositoryModelImpl;
import com.alepo.se.crm.inventory.service.persistence.InventoryRepositoryPersistence;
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
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.sql.Timestamp;

import java.util.Collections;
import java.util.Date;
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
 * The persistence implementation for the inventory repository service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InventoryRepositoryPersistence.class, BasePersistence.class})
public class InventoryRepositoryPersistenceImpl extends BasePersistenceImpl<InventoryRepository> implements InventoryRepositoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InventoryRepositoryUtil</code> to access the inventory repository
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InventoryRepositoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByUserInventory;
    private FinderPath _finderPathWithoutPaginationFindByUserInventory;
    private FinderPath _finderPathCountByUserInventory;


    /**
     * Returns all the inventory repositories where userIndex = &#63; and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @return the matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventory(long userIndex, int status)
    {
        return findByUserInventory(userIndex, status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * status = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param status the status
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventory(long userIndex, int status, int start, int end)
    {
        return findByUserInventory(userIndex, status, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and status = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param status the status
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventory(long userIndex, int status, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return findByUserInventory(userIndex, status, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and status = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param status the status
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventory(long userIndex, int status, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByUserInventory;
                finderArgs = new Object[]{userIndex, status};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByUserInventory;
            finderArgs = new Object[]{userIndex, status, start, end, orderByComparator};
        }
        List<InventoryRepository> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepository>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryRepository inventoryRepository : list)
                {
                    if ((userIndex != inventoryRepository.getUserIndex()) || (status != inventoryRepository.getStatus()))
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
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_USERINVENTORY_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINVENTORY_STATUS_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(status);
                list = (List<InventoryRepository>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByUserInventory_First(long userIndex, int status, OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByUserInventory_First(userIndex, status, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", status=");
        sb.append(status);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByUserInventory_First(long userIndex, int status, OrderByComparator<InventoryRepository> orderByComparator)
    {
        List<InventoryRepository> list = findByUserInventory(userIndex, status, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByUserInventory_Last(long userIndex, int status, OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByUserInventory_Last(userIndex, status, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", status=");
        sb.append(status);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and status = &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByUserInventory_Last(long userIndex, int status, OrderByComparator<InventoryRepository> orderByComparator)
    {
        int count = countByUserInventory(userIndex, status);
        if (count == 0)
        {
            return null;
        }
        List<InventoryRepository> list = findByUserInventory(userIndex, status, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and status = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param status the status
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository[] findByUserInventory_PrevAndNext(long inventoryRepositoryIndex, long userIndex, int status,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByPrimaryKey(inventoryRepositoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepository[] array = new InventoryRepositoryImpl[3];
            array[0] = getByUserInventory_PrevAndNext(session, inventoryRepository, userIndex, status, orderByComparator, true);
            array[1] = inventoryRepository;
            array[2] = getByUserInventory_PrevAndNext(session, inventoryRepository, userIndex, status, orderByComparator, false);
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


    protected InventoryRepository getByUserInventory_PrevAndNext(Session session, InventoryRepository inventoryRepository, long userIndex, int status,
            OrderByComparator<InventoryRepository> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
        sb.append(_FINDER_COLUMN_USERINVENTORY_USERINDEX_2);
        sb.append(_FINDER_COLUMN_USERINVENTORY_STATUS_2);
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
            sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(status);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryRepository))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryRepository> list = query.list();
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
     * Removes all the inventory repositories where userIndex = &#63; and status = &#63;
     * from the database.
     *
     * @param userIndex the user index
     * @param status the status
     */
    @Override
    public void removeByUserInventory(long userIndex, int status)
    {
        for (InventoryRepository inventoryRepository : findByUserInventory(userIndex, status, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryRepository);
        }
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and status =
     * &#63;.
     *
     * @param userIndex the user index
     * @param status the status
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByUserInventory(long userIndex, int status)
    {
        FinderPath finderPath = _finderPathCountByUserInventory;
        Object[] finderArgs = new Object[]{userIndex, status};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_USERINVENTORY_USERINDEX_2);
            sb.append(_FINDER_COLUMN_USERINVENTORY_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(status);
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

    private static final String _FINDER_COLUMN_USERINVENTORY_USERINDEX_2 = "inventoryRepository.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINVENTORY_STATUS_2 = "inventoryRepository.status = ?";
    private FinderPath _finderPathWithPaginationFindByAffiliateInventories;
    private FinderPath _finderPathWithoutPaginationFindByAffiliateInventories;
    private FinderPath _finderPathCountByAffiliateInventories;


    /**
     * Returns all the inventory repositories where location = &#63;.
     *
     * @param location the location
     * @return the matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByAffiliateInventories(String location)
    {
        return findByAffiliateInventories(location, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repositories where location = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param location the location
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByAffiliateInventories(String location, int start, int end)
    {
        return findByAffiliateInventories(location, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repositories where location = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param location the location
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByAffiliateInventories(String location, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return findByAffiliateInventories(location, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repositories where location = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param location the location
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByAffiliateInventories(String location, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        location = Objects.toString(location, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByAffiliateInventories;
                finderArgs = new Object[]{location};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByAffiliateInventories;
            finderArgs = new Object[]{location, start, end, orderByComparator};
        }
        List<InventoryRepository> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepository>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryRepository inventoryRepository : list)
                {
                    if (!location.equals(inventoryRepository.getLocation()))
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
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_2);
            }
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                list = (List<InventoryRepository>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByAffiliateInventories_First(String location, OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByAffiliateInventories_First(location, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("location=");
        sb.append(location);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the first inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByAffiliateInventories_First(String location, OrderByComparator<InventoryRepository> orderByComparator)
    {
        List<InventoryRepository> list = findByAffiliateInventories(location, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByAffiliateInventories_Last(String location, OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByAffiliateInventories_Last(location, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("location=");
        sb.append(location);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the last inventory repository in the ordered set where location = &#63;.
     *
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByAffiliateInventories_Last(String location, OrderByComparator<InventoryRepository> orderByComparator)
    {
        int count = countByAffiliateInventories(location);
        if (count == 0)
        {
            return null;
        }
        List<InventoryRepository> list = findByAffiliateInventories(location, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where location = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param location the location
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository[] findByAffiliateInventories_PrevAndNext(long inventoryRepositoryIndex, String location,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        location = Objects.toString(location, "");
        InventoryRepository inventoryRepository = findByPrimaryKey(inventoryRepositoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepository[] array = new InventoryRepositoryImpl[3];
            array[0] = getByAffiliateInventories_PrevAndNext(session, inventoryRepository, location, orderByComparator, true);
            array[1] = inventoryRepository;
            array[2] = getByAffiliateInventories_PrevAndNext(session, inventoryRepository, location, orderByComparator, false);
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


    protected InventoryRepository getByAffiliateInventories_PrevAndNext(Session session, InventoryRepository inventoryRepository, String location,
            OrderByComparator<InventoryRepository> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
        boolean bindLocation = false;
        if (location.isEmpty())
        {
            sb.append(_FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_3);
        }
        else
        {
            bindLocation = true;
            sb.append(_FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_2);
        }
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
            sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindLocation)
        {
            queryPos.add(location);
        }
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryRepository))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryRepository> list = query.list();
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
     * Removes all the inventory repositories where location = &#63; from the database.
     *
     * @param location the location
     */
    @Override
    public void removeByAffiliateInventories(String location)
    {
        for (InventoryRepository inventoryRepository : findByAffiliateInventories(location, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryRepository);
        }
    }


    /**
     * Returns the number of inventory repositories where location = &#63;.
     *
     * @param location the location
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByAffiliateInventories(String location)
    {
        location = Objects.toString(location, "");
        FinderPath finderPath = _finderPathCountByAffiliateInventories;
        Object[] finderArgs = new Object[]{location};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindLocation)
                {
                    queryPos.add(location);
                }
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

    private static final String _FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_2 = "inventoryRepository.location = ?";
    private static final String _FINDER_COLUMN_AFFILIATEINVENTORIES_LOCATION_3 = "(inventoryRepository.location IS NULL OR inventoryRepository.location = '')";
    private FinderPath _finderPathWithPaginationFindByUserInventoryByInventoryTypeIndex;
    private FinderPath _finderPathWithPaginationCountByUserInventoryByInventoryTypeIndex;


    /**
     * Returns all the inventory repositories where userIndex = &#63; and dateOfUse &ne;
     * &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex)
    {
        return findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            int start, int end)
    {
        return findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            int start, int end, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            int start, int end, OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByUserInventoryByInventoryTypeIndex;
        finderArgs = new Object[]{userIndex, _getTime(dateOfUse), status, inventoryTypeIndex, start, end, orderByComparator};
        List<InventoryRepository> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepository>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryRepository inventoryRepository : list)
                {
                    if ((userIndex != inventoryRepository.getUserIndex()) || Objects.equals(dateOfUse, inventoryRepository.getDateOfUse())
                            || (status != inventoryRepository.getStatus()) || (inventoryTypeIndex != inventoryRepository.getInventoryTypeIndex()))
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
                sb = new StringBundler(6 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(6);
            }
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_USERINDEX_2);
            boolean bindDateOfUse = false;
            if (dateOfUse == null)
            {
                sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_1);
            }
            else
            {
                bindDateOfUse = true;
                sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_2);
            }
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_STATUS_2);
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                if (bindDateOfUse)
                {
                    queryPos.add(new Timestamp(dateOfUse.getTime()));
                }
                queryPos.add(status);
                queryPos.add(inventoryTypeIndex);
                list = (List<InventoryRepository>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByUserInventoryByInventoryTypeIndex_First(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByUserInventoryByInventoryTypeIndex_First(userIndex, dateOfUse, status, inventoryTypeIndex,
                orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", dateOfUse!=");
        sb.append(dateOfUse);
        sb.append(", status=");
        sb.append(status);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByUserInventoryByInventoryTypeIndex_First(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        List<InventoryRepository> list = findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByUserInventoryByInventoryTypeIndex_Last(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByUserInventoryByInventoryTypeIndex_Last(userIndex, dateOfUse, status, inventoryTypeIndex,
                orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", dateOfUse!=");
        sb.append(dateOfUse);
        sb.append(", status=");
        sb.append(status);
        sb.append(", inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and dateOfUse &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByUserInventoryByInventoryTypeIndex_Last(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        int count = countByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex);
        if (count == 0)
        {
            return null;
        }
        List<InventoryRepository> list = findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and dateOfUse &ne; &#63; and
     * status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository[] findByUserInventoryByInventoryTypeIndex_PrevAndNext(long inventoryRepositoryIndex, long userIndex, Date dateOfUse,
            int status, int inventoryTypeIndex, OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByPrimaryKey(inventoryRepositoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepository[] array = new InventoryRepositoryImpl[3];
            array[0] = getByUserInventoryByInventoryTypeIndex_PrevAndNext(session, inventoryRepository, userIndex, dateOfUse, status,
                    inventoryTypeIndex, orderByComparator, true);
            array[1] = inventoryRepository;
            array[2] = getByUserInventoryByInventoryTypeIndex_PrevAndNext(session, inventoryRepository, userIndex, dateOfUse, status,
                    inventoryTypeIndex, orderByComparator, false);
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


    protected InventoryRepository getByUserInventoryByInventoryTypeIndex_PrevAndNext(Session session, InventoryRepository inventoryRepository,
            long userIndex, Date dateOfUse, int status, int inventoryTypeIndex, OrderByComparator<InventoryRepository> orderByComparator,
            boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    7 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(6);
        }
        sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
        sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_USERINDEX_2);
        boolean bindDateOfUse = false;
        if (dateOfUse == null)
        {
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_1);
        }
        else
        {
            bindDateOfUse = true;
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_2);
        }
        sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_STATUS_2);
        sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2);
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
            sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        if (bindDateOfUse)
        {
            queryPos.add(new Timestamp(dateOfUse.getTime()));
        }
        queryPos.add(status);
        queryPos.add(inventoryTypeIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryRepository))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryRepository> list = query.list();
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
     * Removes all the inventory repositories where userIndex = &#63; and dateOfUse &ne;
     * &#63; and status = &#63; and inventoryTypeIndex = &#63; from the database.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     */
    @Override
    public void removeByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex)
    {
        for (InventoryRepository inventoryRepository : findByUserInventoryByInventoryTypeIndex(userIndex, dateOfUse, status, inventoryTypeIndex,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryRepository);
        }
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and dateOfUse
     * &ne; &#63; and status = &#63; and inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param dateOfUse the date of use
     * @param status the status
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByUserInventoryByInventoryTypeIndex(long userIndex, Date dateOfUse, int status, int inventoryTypeIndex)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByUserInventoryByInventoryTypeIndex;
        Object[] finderArgs = new Object[]{userIndex, _getTime(dateOfUse), status, inventoryTypeIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_USERINDEX_2);
            boolean bindDateOfUse = false;
            if (dateOfUse == null)
            {
                sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_1);
            }
            else
            {
                bindDateOfUse = true;
                sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_2);
            }
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_STATUS_2);
            sb.append(_FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                if (bindDateOfUse)
                {
                    queryPos.add(new Timestamp(dateOfUse.getTime()));
                }
                queryPos.add(status);
                queryPos.add(inventoryTypeIndex);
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

    private static final String _FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_USERINDEX_2 = "inventoryRepository.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_1 = "inventoryRepository.dateOfUse IS NOT NULL AND ";
    private static final String _FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_DATEOFUSE_2 = "inventoryRepository.dateOfUse != ? AND ";
    private static final String _FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_STATUS_2 = "inventoryRepository.status = ? AND ";
    private static final String _FINDER_COLUMN_USERINVENTORYBYINVENTORYTYPEINDEX_INVENTORYTYPEINDEX_2 = "inventoryRepository.inventoryTypeIndex = ?";
    private FinderPath _finderPathWithPaginationFindByInventoryType;
    private FinderPath _finderPathWithoutPaginationFindByInventoryType;
    private FinderPath _finderPathCountByInventoryType;


    /**
     * Returns all the inventory repositories where inventoryTypeIndex = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByInventoryType(int inventoryTypeIndex)
    {
        return findByInventoryType(inventoryTypeIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repositories where inventoryTypeIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, int start, int end)
    {
        return findByInventoryType(inventoryTypeIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repositories where inventoryTypeIndex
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return findByInventoryType(inventoryTypeIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repositories where inventoryTypeIndex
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
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findByInventoryType(int inventoryTypeIndex, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByInventoryType;
                finderArgs = new Object[]{inventoryTypeIndex};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByInventoryType;
            finderArgs = new Object[]{inventoryTypeIndex, start, end, orderByComparator};
        }
        List<InventoryRepository> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepository>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryRepository inventoryRepository : list)
                {
                    if (inventoryTypeIndex != inventoryRepository.getInventoryTypeIndex())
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
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                list = (List<InventoryRepository>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory repository in the ordered set where inventoryTypeIndex
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByInventoryType_First(int inventoryTypeIndex, OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByInventoryType_First(inventoryTypeIndex, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the first inventory repository in the ordered set where inventoryTypeIndex
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByInventoryType_First(int inventoryTypeIndex, OrderByComparator<InventoryRepository> orderByComparator)
    {
        List<InventoryRepository> list = findByInventoryType(inventoryTypeIndex, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory repository in the ordered set where inventoryTypeIndex =
     * &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByInventoryType_Last(int inventoryTypeIndex, OrderByComparator<InventoryRepository> orderByComparator)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByInventoryType_Last(inventoryTypeIndex, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the last inventory repository in the ordered set where inventoryTypeIndex =
     * &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByInventoryType_Last(int inventoryTypeIndex, OrderByComparator<InventoryRepository> orderByComparator)
    {
        int count = countByInventoryType(inventoryTypeIndex);
        if (count == 0)
        {
            return null;
        }
        List<InventoryRepository> list = findByInventoryType(inventoryTypeIndex, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where inventoryTypeIndex = &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param inventoryTypeIndex the inventory type index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository[] findByInventoryType_PrevAndNext(long inventoryRepositoryIndex, int inventoryTypeIndex,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByPrimaryKey(inventoryRepositoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepository[] array = new InventoryRepositoryImpl[3];
            array[0] = getByInventoryType_PrevAndNext(session, inventoryRepository, inventoryTypeIndex, orderByComparator, true);
            array[1] = inventoryRepository;
            array[2] = getByInventoryType_PrevAndNext(session, inventoryRepository, inventoryTypeIndex, orderByComparator, false);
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


    protected InventoryRepository getByInventoryType_PrevAndNext(Session session, InventoryRepository inventoryRepository, int inventoryTypeIndex,
            OrderByComparator<InventoryRepository> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
        sb.append(_FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2);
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
            sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(inventoryTypeIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryRepository))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryRepository> list = query.list();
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
     * Removes all the inventory repositories where inventoryTypeIndex = &#63; from the
     * database.
     *
     * @param inventoryTypeIndex the inventory type index
     */
    @Override
    public void removeByInventoryType(int inventoryTypeIndex)
    {
        for (InventoryRepository inventoryRepository : findByInventoryType(inventoryTypeIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryRepository);
        }
    }


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByInventoryType(int inventoryTypeIndex)
    {
        FinderPath finderPath = _finderPathCountByInventoryType;
        Object[] finderArgs = new Object[]{inventoryTypeIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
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

    private static final String _FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2 = "inventoryRepository.inventoryTypeIndex = ?";
    private FinderPath _finderPathFetchByInventoryItem;
    private FinderPath _finderPathCountByInventoryItem;


    /**
     * Returns the inventory repository where inventoryItem = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryItem the inventory item
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByInventoryItem(String inventoryItem) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByInventoryItem(inventoryItem);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("inventoryItem=");
            sb.append(inventoryItem);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where inventoryItem = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryItem the inventory item
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByInventoryItem(String inventoryItem)
    {
        return fetchByInventoryItem(inventoryItem, true);
    }


    /**
     * Returns the inventory repository where inventoryItem = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param inventoryItem the inventory item
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByInventoryItem(String inventoryItem, boolean useFinderCache)
    {
        inventoryItem = Objects.toString(inventoryItem, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{inventoryItem};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByInventoryItem, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if (!Objects.equals(inventoryItem, inventoryRepository.getInventoryItem()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindInventoryItem = false;
            if (inventoryItem.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYITEM_INVENTORYITEM_3);
            }
            else
            {
                bindInventoryItem = true;
                sb.append(_FINDER_COLUMN_INVENTORYITEM_INVENTORYITEM_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindInventoryItem)
                {
                    queryPos.add(inventoryItem);
                }
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByInventoryItem, finderArgs, list);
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
                                finderArgs = new Object[]{inventoryItem};
                            }
                            _log.warn("InventoryRepositoryPersistenceImpl.fetchByInventoryItem(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where inventoryItem = &#63; from the database.
     *
     * @param inventoryItem the inventory item
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeByInventoryItem(String inventoryItem) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByInventoryItem(inventoryItem);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where inventoryItem = &#63;.
     *
     * @param inventoryItem the inventory item
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByInventoryItem(String inventoryItem)
    {
        inventoryItem = Objects.toString(inventoryItem, "");
        FinderPath finderPath = _finderPathCountByInventoryItem;
        Object[] finderArgs = new Object[]{inventoryItem};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindInventoryItem = false;
            if (inventoryItem.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYITEM_INVENTORYITEM_3);
            }
            else
            {
                bindInventoryItem = true;
                sb.append(_FINDER_COLUMN_INVENTORYITEM_INVENTORYITEM_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindInventoryItem)
                {
                    queryPos.add(inventoryItem);
                }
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

    private static final String _FINDER_COLUMN_INVENTORYITEM_INVENTORYITEM_2 = "inventoryRepository.inventoryItem = ?";
    private static final String _FINDER_COLUMN_INVENTORYITEM_INVENTORYITEM_3 = "(inventoryRepository.inventoryItem IS NULL OR inventoryRepository.inventoryItem = '')";
    private FinderPath _finderPathFetchBySubscriberAndInventory;
    private FinderPath _finderPathCountBySubscriberAndInventory;


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; or throws a <code>NoSuchInventoryRepositoryException</code> if it could not
     * be found.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySubscriberAndInventory(long userIndex, int inventoryTypeIndex) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySubscriberAndInventory(userIndex, inventoryTypeIndex);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("userIndex=");
            sb.append(userIndex);
            sb.append(", inventoryTypeIndex=");
            sb.append(inventoryTypeIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySubscriberAndInventory(long userIndex, int inventoryTypeIndex)
    {
        return fetchBySubscriberAndInventory(userIndex, inventoryTypeIndex, true);
    }


    /**
     * Returns the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySubscriberAndInventory(long userIndex, int inventoryTypeIndex, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{userIndex, inventoryTypeIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberAndInventory, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if ((userIndex != inventoryRepository.getUserIndex()) || (inventoryTypeIndex != inventoryRepository.getInventoryTypeIndex()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDINVENTORY_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDINVENTORY_INVENTORYTYPEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(inventoryTypeIndex);
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberAndInventory, finderArgs, list);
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
                                finderArgs = new Object[]{userIndex, inventoryTypeIndex};
                            }
                            _log.warn("InventoryRepositoryPersistenceImpl.fetchBySubscriberAndInventory(long, int, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where userIndex = &#63; and inventoryTypeIndex =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeBySubscriberAndInventory(long userIndex, int inventoryTypeIndex) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findBySubscriberAndInventory(userIndex, inventoryTypeIndex);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and
     * inventoryTypeIndex = &#63;.
     *
     * @param userIndex the user index
     * @param inventoryTypeIndex the inventory type index
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySubscriberAndInventory(long userIndex, int inventoryTypeIndex)
    {
        FinderPath finderPath = _finderPathCountBySubscriberAndInventory;
        Object[] finderArgs = new Object[]{userIndex, inventoryTypeIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDINVENTORY_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERANDINVENTORY_INVENTORYTYPEINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(inventoryTypeIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERANDINVENTORY_USERINDEX_2 = "inventoryRepository.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERANDINVENTORY_INVENTORYTYPEINDEX_2 = "inventoryRepository.inventoryTypeIndex = ?";
    private FinderPath _finderPathFetchByInventoryTypeAndSerialNumber;
    private FinderPath _finderPathCountByInventoryTypeAndSerialNumber;


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("inventoryTypeIndex=");
            sb.append(inventoryTypeIndex);
            sb.append(", serialNumber=");
            sb.append(serialNumber);
            sb.append(", location=");
            sb.append(location);
            sb.append(", status=");
            sb.append(status);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status)
    {
        return fetchByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status, true);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status,
            boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        location = Objects.toString(location, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{inventoryTypeIndex, serialNumber, location, status};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByInventoryTypeAndSerialNumber, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if ((inventoryTypeIndex != inventoryRepository.getInventoryTypeIndex())
                    || !Objects.equals(serialNumber, inventoryRepository.getSerialNumber())
                    || !Objects.equals(location, inventoryRepository.getLocation()) || (status != inventoryRepository.getStatus()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_INVENTORYTYPEINDEX_2);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_SERIALNUMBER_2);
            }
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_LOCATION_2);
            }
            sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                queryPos.add(status);
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByInventoryTypeAndSerialNumber, finderArgs, list);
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
                                finderArgs = new Object[]{inventoryTypeIndex, serialNumber, location, status};
                            }
                            _log.warn(
                                    "InventoryRepositoryPersistenceImpl.fetchByInventoryTypeAndSerialNumber(int, String, String, int, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where inventoryTypeIndex = &#63; and serialNumber
     * = &#63; and location = &#63; and status = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByInventoryTypeAndSerialNumber(inventoryTypeIndex, serialNumber, location, status);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * serialNumber = &#63; and location = &#63; and status = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param serialNumber the serial number
     * @param location the location
     * @param status the status
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByInventoryTypeAndSerialNumber(int inventoryTypeIndex, String serialNumber, String location, int status)
    {
        serialNumber = Objects.toString(serialNumber, "");
        location = Objects.toString(location, "");
        FinderPath finderPath = _finderPathCountByInventoryTypeAndSerialNumber;
        Object[] finderArgs = new Object[]{inventoryTypeIndex, serialNumber, location, status};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_INVENTORYTYPEINDEX_2);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_SERIALNUMBER_2);
            }
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_LOCATION_2);
            }
            sb.append(_FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                queryPos.add(status);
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

    private static final String _FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_INVENTORYTYPEINDEX_2 = "inventoryRepository.inventoryTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_SERIALNUMBER_2 = "inventoryRepository.serialNumber = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_SERIALNUMBER_3 = "(inventoryRepository.serialNumber IS NULL OR inventoryRepository.serialNumber = '') AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_LOCATION_2 = "inventoryRepository.location = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_LOCATION_3 = "(inventoryRepository.location IS NULL OR inventoryRepository.location = '') AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPEANDSERIALNUMBER_STATUS_2 = "inventoryRepository.status = ?";
    private FinderPath _finderPathFetchByRandomAvailableInventory;
    private FinderPath _finderPathCountByRandomAvailableInventory;


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findByRandomAvailableInventory(int inventoryTypeIndex, String location, int status)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByRandomAvailableInventory(inventoryTypeIndex, location, status);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("inventoryTypeIndex=");
            sb.append(inventoryTypeIndex);
            sb.append(", location=");
            sb.append(location);
            sb.append(", status=");
            sb.append(status);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByRandomAvailableInventory(int inventoryTypeIndex, String location, int status)
    {
        return fetchByRandomAvailableInventory(inventoryTypeIndex, location, status, true);
    }


    /**
     * Returns the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchByRandomAvailableInventory(int inventoryTypeIndex, String location, int status, boolean useFinderCache)
    {
        location = Objects.toString(location, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{inventoryTypeIndex, location, status};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByRandomAvailableInventory, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if ((inventoryTypeIndex != inventoryRepository.getInventoryTypeIndex()) || !Objects.equals(location, inventoryRepository.getLocation())
                    || (status != inventoryRepository.getStatus()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_INVENTORYTYPEINDEX_2);
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_LOCATION_2);
            }
            sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                queryPos.add(status);
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByRandomAvailableInventory, finderArgs, list);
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
                                finderArgs = new Object[]{inventoryTypeIndex, location, status};
                            }
                            _log.warn(
                                    "InventoryRepositoryPersistenceImpl.fetchByRandomAvailableInventory(int, String, int, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where inventoryTypeIndex = &#63; and location =
     * &#63; and status = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeByRandomAvailableInventory(int inventoryTypeIndex, String location, int status)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByRandomAvailableInventory(inventoryTypeIndex, location, status);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where inventoryTypeIndex = &#63; and
     * location = &#63; and status = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param location the location
     * @param status the status
     * @return the number of matching inventory repositories
     */
    @Override
    public int countByRandomAvailableInventory(int inventoryTypeIndex, String location, int status)
    {
        location = Objects.toString(location, "");
        FinderPath finderPath = _finderPathCountByRandomAvailableInventory;
        Object[] finderArgs = new Object[]{inventoryTypeIndex, location, status};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_INVENTORYTYPEINDEX_2);
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_LOCATION_2);
            }
            sb.append(_FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                queryPos.add(status);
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

    private static final String _FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_INVENTORYTYPEINDEX_2 = "inventoryRepository.inventoryTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_LOCATION_2 = "inventoryRepository.location = ? AND ";
    private static final String _FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_LOCATION_3 = "(inventoryRepository.location IS NULL OR inventoryRepository.location = '') AND ";
    private static final String _FINDER_COLUMN_RANDOMAVAILABLEINVENTORY_STATUS_2 = "inventoryRepository.status = ?";
    private FinderPath _finderPathFetchBySerialNumberAndLocation;
    private FinderPath _finderPathCountBySerialNumberAndLocation;


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63; or
     * throws a <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySerialNumberAndLocation(String serialNumber, String location) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySerialNumberAndLocation(serialNumber, location);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serialNumber=");
            sb.append(serialNumber);
            sb.append(", location=");
            sb.append(location);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberAndLocation(String serialNumber, String location)
    {
        return fetchBySerialNumberAndLocation(serialNumber, location, true);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberAndLocation(String serialNumber, String location, boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        location = Objects.toString(location, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serialNumber, location};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySerialNumberAndLocation, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if (!Objects.equals(serialNumber, inventoryRepository.getSerialNumber()) || !Objects.equals(location, inventoryRepository.getLocation()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_SERIALNUMBER_2);
            }
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_LOCATION_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndLocation, finderArgs, list);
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
                                finderArgs = new Object[]{serialNumber, location};
                            }
                            _log.warn("InventoryRepositoryPersistenceImpl.fetchBySerialNumberAndLocation(String, String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and location = &#63;
     * from the database.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeBySerialNumberAndLocation(String serialNumber, String location) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findBySerialNumberAndLocation(serialNumber, location);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * location = &#63;.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySerialNumberAndLocation(String serialNumber, String location)
    {
        serialNumber = Objects.toString(serialNumber, "");
        location = Objects.toString(location, "");
        FinderPath finderPath = _finderPathCountBySerialNumberAndLocation;
        Object[] finderArgs = new Object[]{serialNumber, location};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_SERIALNUMBER_2);
            }
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDLOCATION_LOCATION_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                if (bindLocation)
                {
                    queryPos.add(location);
                }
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

    private static final String _FINDER_COLUMN_SERIALNUMBERANDLOCATION_SERIALNUMBER_2 = "inventoryRepository.serialNumber = ? AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDLOCATION_SERIALNUMBER_3 = "(inventoryRepository.serialNumber IS NULL OR inventoryRepository.serialNumber = '') AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDLOCATION_LOCATION_2 = "inventoryRepository.location = ?";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDLOCATION_LOCATION_3 = "(inventoryRepository.location IS NULL OR inventoryRepository.location = '')";
    private FinderPath _finderPathFetchBySerialNumberAndStatus;
    private FinderPath _finderPathCountBySerialNumberAndStatus;


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; or
     * throws a <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySerialNumberAndStatus(String serialNumber, int status) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySerialNumberAndStatus(serialNumber, status);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serialNumber=");
            sb.append(serialNumber);
            sb.append(", status=");
            sb.append(status);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberAndStatus(String serialNumber, int status)
    {
        return fetchBySerialNumberAndStatus(serialNumber, status, true);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and status = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberAndStatus(String serialNumber, int status, boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serialNumber, status};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySerialNumberAndStatus, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if (!Objects.equals(serialNumber, inventoryRepository.getSerialNumber()) || (status != inventoryRepository.getStatus()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSTATUS_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSTATUS_SERIALNUMBER_2);
            }
            sb.append(_FINDER_COLUMN_SERIALNUMBERANDSTATUS_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                queryPos.add(status);
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndStatus, finderArgs, list);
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
                                finderArgs = new Object[]{serialNumber, status};
                            }
                            _log.warn("InventoryRepositoryPersistenceImpl.fetchBySerialNumberAndStatus(String, int, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and status = &#63; from
     * the database.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeBySerialNumberAndStatus(String serialNumber, int status) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findBySerialNumberAndStatus(serialNumber, status);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and status
     * = &#63;.
     *
     * @param serialNumber the serial number
     * @param status the status
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySerialNumberAndStatus(String serialNumber, int status)
    {
        serialNumber = Objects.toString(serialNumber, "");
        FinderPath finderPath = _finderPathCountBySerialNumberAndStatus;
        Object[] finderArgs = new Object[]{serialNumber, status};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSTATUS_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSTATUS_SERIALNUMBER_2);
            }
            sb.append(_FINDER_COLUMN_SERIALNUMBERANDSTATUS_STATUS_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                queryPos.add(status);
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

    private static final String _FINDER_COLUMN_SERIALNUMBERANDSTATUS_SERIALNUMBER_2 = "inventoryRepository.serialNumber = ? AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDSTATUS_SERIALNUMBER_3 = "(inventoryRepository.serialNumber IS NULL OR inventoryRepository.serialNumber = '') AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDSTATUS_STATUS_2 = "inventoryRepository.status = ?";
    private FinderPath _finderPathFetchBySerialNumber;
    private FinderPath _finderPathCountBySerialNumber;


    /**
     * Returns the inventory repository where serialNumber = &#63; or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param serialNumber the serial number
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySerialNumber(String serialNumber) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySerialNumber(serialNumber);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serialNumber=");
            sb.append(serialNumber);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumber(String serialNumber)
    {
        return fetchBySerialNumber(serialNumber, true);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumber(String serialNumber, boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serialNumber};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySerialNumber, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if (!Objects.equals(serialNumber, inventoryRepository.getSerialNumber()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBER_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBER_SERIALNUMBER_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySerialNumber, finderArgs, list);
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
                                finderArgs = new Object[]{serialNumber};
                            }
                            _log.warn("InventoryRepositoryPersistenceImpl.fetchBySerialNumber(String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeBySerialNumber(String serialNumber) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findBySerialNumber(serialNumber);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63;.
     *
     * @param serialNumber the serial number
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySerialNumber(String serialNumber)
    {
        serialNumber = Objects.toString(serialNumber, "");
        FinderPath finderPath = _finderPathCountBySerialNumber;
        Object[] finderArgs = new Object[]{serialNumber};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBER_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBER_SERIALNUMBER_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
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

    private static final String _FINDER_COLUMN_SERIALNUMBER_SERIALNUMBER_2 = "inventoryRepository.serialNumber = ?";
    private static final String _FINDER_COLUMN_SERIALNUMBER_SERIALNUMBER_3 = "(inventoryRepository.serialNumber IS NULL OR inventoryRepository.serialNumber = '')";
    private FinderPath _finderPathFetchBySerialNumberAndSubscriberIndex;
    private FinderPath _finderPathCountBySerialNumberAndSubscriberIndex;


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * or throws a <code>NoSuchInventoryRepositoryException</code> if it could not be
     * found.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySerialNumberAndSubscriberIndex(serialNumber, userIndex);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serialNumber=");
            sb.append(serialNumber);
            sb.append(", userIndex=");
            sb.append(userIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex)
    {
        return fetchBySerialNumberAndSubscriberIndex(serialNumber, userIndex, true);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex, boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serialNumber, userIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySerialNumberAndSubscriberIndex, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if (!Objects.equals(serialNumber, inventoryRepository.getSerialNumber()) || (userIndex != inventoryRepository.getUserIndex()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_SERIALNUMBER_2);
            }
            sb.append(_FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_USERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                queryPos.add(userIndex);
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndSubscriberIndex, finderArgs, list);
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
                                finderArgs = new Object[]{serialNumber, userIndex};
                            }
                            _log.warn(
                                    "InventoryRepositoryPersistenceImpl.fetchBySerialNumberAndSubscriberIndex(String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and userIndex = &#63;
     * from the database.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findBySerialNumberAndSubscriberIndex(serialNumber, userIndex);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * userIndex = &#63;.
     *
     * @param serialNumber the serial number
     * @param userIndex the user index
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySerialNumberAndSubscriberIndex(String serialNumber, long userIndex)
    {
        serialNumber = Objects.toString(serialNumber, "");
        FinderPath finderPath = _finderPathCountBySerialNumberAndSubscriberIndex;
        Object[] finderArgs = new Object[]{serialNumber, userIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_SERIALNUMBER_2);
            }
            sb.append(_FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_USERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_SERIALNUMBER_2 = "inventoryRepository.serialNumber = ? AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_SERIALNUMBER_3 = "(inventoryRepository.serialNumber IS NULL OR inventoryRepository.serialNumber = '') AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERANDSUBSCRIBERINDEX_USERINDEX_2 = "inventoryRepository.userIndex = ?";
    private FinderPath _finderPathFetchBySerialNumberLocationAndSubscriberIndex;
    private FinderPath _finderPathCountBySerialNumberLocationAndSubscriberIndex;


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; or throws a <code>NoSuchInventoryRepositoryException</code>
     * if it could not be found.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex);
        if (inventoryRepository == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serialNumber=");
            sb.append(serialNumber);
            sb.append(", location=");
            sb.append(location);
            sb.append(", userIndex=");
            sb.append(userIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryRepositoryException(sb.toString());
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex)
    {
        return fetchBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex, true);
    }


    /**
     * Returns the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex,
            boolean useFinderCache)
    {
        serialNumber = Objects.toString(serialNumber, "");
        location = Objects.toString(location, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serialNumber, location, userIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySerialNumberLocationAndSubscriberIndex, finderArgs);
        }
        if (result instanceof InventoryRepository)
        {
            InventoryRepository inventoryRepository = (InventoryRepository) result;
            if (!Objects.equals(serialNumber, inventoryRepository.getSerialNumber()) || !Objects.equals(location, inventoryRepository.getLocation())
                    || (userIndex != inventoryRepository.getUserIndex()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_SERIALNUMBER_2);
            }
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_LOCATION_2);
            }
            sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_USERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                queryPos.add(userIndex);
                List<InventoryRepository> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySerialNumberLocationAndSubscriberIndex, finderArgs, list);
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
                                finderArgs = new Object[]{serialNumber, location, userIndex};
                            }
                            _log.warn(
                                    "InventoryRepositoryPersistenceImpl.fetchBySerialNumberLocationAndSubscriberIndex(String, String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryRepository inventoryRepository = list.get(0);
                    result = inventoryRepository;
                    cacheResult(inventoryRepository);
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
            return (InventoryRepository) result;
        }
    }


    /**
     * Removes the inventory repository where serialNumber = &#63; and location = &#63;
     * and userIndex = &#63; from the database.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the inventory repository that was removed
     */
    @Override
    public InventoryRepository removeBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex)
            throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findBySerialNumberLocationAndSubscriberIndex(serialNumber, location, userIndex);
        return remove(inventoryRepository);
    }


    /**
     * Returns the number of inventory repositories where serialNumber = &#63; and
     * location = &#63; and userIndex = &#63;.
     *
     * @param serialNumber the serial number
     * @param location the location
     * @param userIndex the user index
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySerialNumberLocationAndSubscriberIndex(String serialNumber, String location, long userIndex)
    {
        serialNumber = Objects.toString(serialNumber, "");
        location = Objects.toString(location, "");
        FinderPath finderPath = _finderPathCountBySerialNumberLocationAndSubscriberIndex;
        Object[] finderArgs = new Object[]{serialNumber, location, userIndex};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            boolean bindSerialNumber = false;
            if (serialNumber.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_SERIALNUMBER_3);
            }
            else
            {
                bindSerialNumber = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_SERIALNUMBER_2);
            }
            boolean bindLocation = false;
            if (location.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_LOCATION_3);
            }
            else
            {
                bindLocation = true;
                sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_LOCATION_2);
            }
            sb.append(_FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_USERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSerialNumber)
                {
                    queryPos.add(serialNumber);
                }
                if (bindLocation)
                {
                    queryPos.add(location);
                }
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_SERIALNUMBER_2 = "inventoryRepository.serialNumber = ? AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_SERIALNUMBER_3 = "(inventoryRepository.serialNumber IS NULL OR inventoryRepository.serialNumber = '') AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_LOCATION_2 = "inventoryRepository.location = ? AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_LOCATION_3 = "(inventoryRepository.location IS NULL OR inventoryRepository.location = '') AND ";
    private static final String _FINDER_COLUMN_SERIALNUMBERLOCATIONANDSUBSCRIBERINDEX_USERINDEX_2 = "inventoryRepository.userIndex = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberReservedInventories;
    private FinderPath _finderPathWithPaginationCountBySubscriberReservedInventories;


    /**
     * Returns all the inventory repositories where userIndex = &#63; and reservedCapacity
     * &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @return the matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity)
    {
        return findBySubscriberReservedInventories(userIndex, reservedCapacity, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repositories where userIndex = &#63; and
     * reservedCapacity &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, int start, int end)
    {
        return findBySubscriberReservedInventories(userIndex, reservedCapacity, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        return findBySubscriberReservedInventories(userIndex, reservedCapacity, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repositories where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory repositories
     */
    @Override
    public List<InventoryRepository> findBySubscriberReservedInventories(long userIndex, int reservedCapacity, int start, int end,
            OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriberReservedInventories;
        finderArgs = new Object[]{userIndex, reservedCapacity, start, end, orderByComparator};
        List<InventoryRepository> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepository>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryRepository inventoryRepository : list)
                {
                    if ((userIndex != inventoryRepository.getUserIndex()) || (reservedCapacity > inventoryRepository.getReservedCapacity()))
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
            sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_RESERVEDCAPACITY_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(reservedCapacity);
                list = (List<InventoryRepository>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySubscriberReservedInventories_First(long userIndex, int reservedCapacity,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySubscriberReservedInventories_First(userIndex, reservedCapacity, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", reservedCapacity>=");
        sb.append(reservedCapacity);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the first inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySubscriberReservedInventories_First(long userIndex, int reservedCapacity,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        List<InventoryRepository> list = findBySubscriberReservedInventories(userIndex, reservedCapacity, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository
     * @throws NoSuchInventoryRepositoryException if a matching inventory repository could
     *             not be found
     */
    @Override
    public InventoryRepository findBySubscriberReservedInventories_Last(long userIndex, int reservedCapacity,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchBySubscriberReservedInventories_Last(userIndex, reservedCapacity, orderByComparator);
        if (inventoryRepository != null)
        {
            return inventoryRepository;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", reservedCapacity>=");
        sb.append(reservedCapacity);
        sb.append("}");
        throw new NoSuchInventoryRepositoryException(sb.toString());
    }


    /**
     * Returns the last inventory repository in the ordered set where userIndex = &#63;
     * and reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory repository, or <code>null</code> if a matching
     *         inventory repository could not be found
     */
    @Override
    public InventoryRepository fetchBySubscriberReservedInventories_Last(long userIndex, int reservedCapacity,
            OrderByComparator<InventoryRepository> orderByComparator)
    {
        int count = countBySubscriberReservedInventories(userIndex, reservedCapacity);
        if (count == 0)
        {
            return null;
        }
        List<InventoryRepository> list = findBySubscriberReservedInventories(userIndex, reservedCapacity, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory repositories before and after the current inventory
     * repository in the ordered set where userIndex = &#63; and reservedCapacity &ge;
     * &#63;.
     *
     * @param inventoryRepositoryIndex the primary key of the current inventory repository
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository[] findBySubscriberReservedInventories_PrevAndNext(long inventoryRepositoryIndex, long userIndex, int reservedCapacity,
            OrderByComparator<InventoryRepository> orderByComparator) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = findByPrimaryKey(inventoryRepositoryIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepository[] array = new InventoryRepositoryImpl[3];
            array[0] = getBySubscriberReservedInventories_PrevAndNext(session, inventoryRepository, userIndex, reservedCapacity, orderByComparator,
                    true);
            array[1] = inventoryRepository;
            array[2] = getBySubscriberReservedInventories_PrevAndNext(session, inventoryRepository, userIndex, reservedCapacity, orderByComparator,
                    false);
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


    protected InventoryRepository getBySubscriberReservedInventories_PrevAndNext(Session session, InventoryRepository inventoryRepository,
            long userIndex, int reservedCapacity, OrderByComparator<InventoryRepository> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYREPOSITORY_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_USERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_RESERVEDCAPACITY_2);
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
            sb.append(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(reservedCapacity);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryRepository))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryRepository> list = query.list();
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
     * Removes all the inventory repositories where userIndex = &#63; and reservedCapacity
     * &ge; &#63; from the database.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     */
    @Override
    public void removeBySubscriberReservedInventories(long userIndex, int reservedCapacity)
    {
        for (InventoryRepository inventoryRepository : findBySubscriberReservedInventories(userIndex, reservedCapacity, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(inventoryRepository);
        }
    }


    /**
     * Returns the number of inventory repositories where userIndex = &#63; and
     * reservedCapacity &ge; &#63;.
     *
     * @param userIndex the user index
     * @param reservedCapacity the reserved capacity
     * @return the number of matching inventory repositories
     */
    @Override
    public int countBySubscriberReservedInventories(long userIndex, int reservedCapacity)
    {
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriberReservedInventories;
        Object[] finderArgs = new Object[]{userIndex, reservedCapacity};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYREPOSITORY_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_RESERVEDCAPACITY_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(reservedCapacity);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_USERINDEX_2 = "inventoryRepository.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERRESERVEDINVENTORIES_RESERVEDCAPACITY_2 = "inventoryRepository.reservedCapacity >= ?";


    public InventoryRepositoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("inventoryRepositoryIndex", "InventoryRepositoryIndex");
        dbColumnNames.put("inventoryItem", "InventoryItem");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("dateOfUse", "DateOfUse");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("inputData1", "InputData1");
        dbColumnNames.put("inputData2", "InputData2");
        dbColumnNames.put("inputData3", "InputData3");
        dbColumnNames.put("inputData4", "InputData4");
        dbColumnNames.put("inputData5", "InputData5");
        dbColumnNames.put("inputData6", "InputData6");
        dbColumnNames.put("inputData7", "InputData7");
        dbColumnNames.put("inputData8", "InputData8");
        dbColumnNames.put("inputData9", "InputData9");
        dbColumnNames.put("inputData10", "InputData10");
        dbColumnNames.put("inputData11", "InputData11");
        dbColumnNames.put("inputData12", "InputData12");
        dbColumnNames.put("inputData13", "InputData13");
        dbColumnNames.put("inputData14", "InputData14");
        dbColumnNames.put("inputData15", "InputData15");
        dbColumnNames.put("inputData16", "InputData16");
        dbColumnNames.put("inputData17", "InputData17");
        dbColumnNames.put("inputData18", "InputData18");
        dbColumnNames.put("inputData19", "InputData19");
        dbColumnNames.put("inputData20", "InputData20");
        dbColumnNames.put("inputData21", "InputData21");
        dbColumnNames.put("inputData22", "InputData22");
        dbColumnNames.put("inputData23", "InputData23");
        dbColumnNames.put("inputData24", "InputData24");
        dbColumnNames.put("inputData25", "InputData25");
        dbColumnNames.put("inputData26", "InputData26");
        dbColumnNames.put("inputData27", "InputData27");
        dbColumnNames.put("inputData28", "InputData28");
        dbColumnNames.put("inputData29", "InputData29");
        dbColumnNames.put("inputData30", "InputData30");
        dbColumnNames.put("releaseDate", "ReleaseDate");
        dbColumnNames.put("inventoryType", "InventoryType");
        dbColumnNames.put("quarantinePeriod", "QuarantinePeriod");
        dbColumnNames.put("batchNumber", "BatchNumber");
        dbColumnNames.put("location", "Location");
        setDBColumnNames(dbColumnNames);
        setModelClass(InventoryRepository.class);
        setModelImplClass(InventoryRepositoryImpl.class);
        setModelPKClass(long.class);
        setTable(InventoryRepositoryTable.INSTANCE);
    }


    /**
     * Caches the inventory repository in the entity cache if it is enabled.
     *
     * @param inventoryRepository the inventory repository
     */
    @Override
    public void cacheResult(InventoryRepository inventoryRepository)
    {
        dummyEntityCache.putResult(InventoryRepositoryImpl.class, inventoryRepository.getPrimaryKey(), inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchByInventoryItem, new Object[]{inventoryRepository.getInventoryItem()}, inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAndInventory,
                new Object[]{inventoryRepository.getUserIndex(), inventoryRepository.getInventoryTypeIndex()}, inventoryRepository);
        dummyFinderCache.putResult(
                _finderPathFetchByInventoryTypeAndSerialNumber, new Object[]{inventoryRepository.getInventoryTypeIndex(),
                        inventoryRepository.getSerialNumber(), inventoryRepository.getLocation(), inventoryRepository.getStatus()},
                inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchByRandomAvailableInventory,
                new Object[]{inventoryRepository.getInventoryTypeIndex(), inventoryRepository.getLocation(), inventoryRepository.getStatus()},
                inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndLocation,
                new Object[]{inventoryRepository.getSerialNumber(), inventoryRepository.getLocation()}, inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndStatus,
                new Object[]{inventoryRepository.getSerialNumber(), inventoryRepository.getStatus()}, inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchBySerialNumber, new Object[]{inventoryRepository.getSerialNumber()}, inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndSubscriberIndex,
                new Object[]{inventoryRepository.getSerialNumber(), inventoryRepository.getUserIndex()}, inventoryRepository);
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberLocationAndSubscriberIndex,
                new Object[]{inventoryRepository.getSerialNumber(), inventoryRepository.getLocation(), inventoryRepository.getUserIndex()},
                inventoryRepository);
    }


    /**
     * Caches the inventory repositories in the entity cache if it is enabled.
     *
     * @param inventoryRepositories the inventory repositories
     */
    @Override
    public void cacheResult(List<InventoryRepository> inventoryRepositories)
    {
        for (InventoryRepository inventoryRepository : inventoryRepositories)
        {
            if (dummyEntityCache.getResult(InventoryRepositoryImpl.class, inventoryRepository.getPrimaryKey()) == null)
            {
                cacheResult(inventoryRepository);
            }
        }
    }


    /**
     * Clears the cache for all inventory repositories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(InventoryRepositoryImpl.class);
        dummyFinderCache.clearCache(InventoryRepositoryImpl.class);
    }


    /**
     * Clears the cache for the inventory repository.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InventoryRepository inventoryRepository)
    {
        dummyEntityCache.removeResult(InventoryRepositoryImpl.class, inventoryRepository);
    }


    @Override
    public void clearCache(List<InventoryRepository> inventoryRepositories)
    {
        for (InventoryRepository inventoryRepository : inventoryRepositories)
        {
            dummyEntityCache.removeResult(InventoryRepositoryImpl.class, inventoryRepository);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(InventoryRepositoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(InventoryRepositoryImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(InventoryRepositoryModelImpl inventoryRepositoryModelImpl)
    {
        Object[] args = new Object[]{inventoryRepositoryModelImpl.getInventoryItem()};
        dummyFinderCache.putResult(_finderPathCountByInventoryItem, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByInventoryItem, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getUserIndex(), inventoryRepositoryModelImpl.getInventoryTypeIndex()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberAndInventory, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberAndInventory, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getInventoryTypeIndex(), inventoryRepositoryModelImpl.getSerialNumber(),
                inventoryRepositoryModelImpl.getLocation(), inventoryRepositoryModelImpl.getStatus()};
        dummyFinderCache.putResult(_finderPathCountByInventoryTypeAndSerialNumber, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByInventoryTypeAndSerialNumber, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getInventoryTypeIndex(), inventoryRepositoryModelImpl.getLocation(),
                inventoryRepositoryModelImpl.getStatus()};
        dummyFinderCache.putResult(_finderPathCountByRandomAvailableInventory, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByRandomAvailableInventory, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getSerialNumber(), inventoryRepositoryModelImpl.getLocation()};
        dummyFinderCache.putResult(_finderPathCountBySerialNumberAndLocation, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndLocation, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getSerialNumber(), inventoryRepositoryModelImpl.getStatus()};
        dummyFinderCache.putResult(_finderPathCountBySerialNumberAndStatus, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndStatus, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getSerialNumber()};
        dummyFinderCache.putResult(_finderPathCountBySerialNumber, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySerialNumber, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getSerialNumber(), inventoryRepositoryModelImpl.getUserIndex()};
        dummyFinderCache.putResult(_finderPathCountBySerialNumberAndSubscriberIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberAndSubscriberIndex, args, inventoryRepositoryModelImpl);
        args = new Object[]{inventoryRepositoryModelImpl.getSerialNumber(), inventoryRepositoryModelImpl.getLocation(),
                inventoryRepositoryModelImpl.getUserIndex()};
        dummyFinderCache.putResult(_finderPathCountBySerialNumberLocationAndSubscriberIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySerialNumberLocationAndSubscriberIndex, args, inventoryRepositoryModelImpl);
    }


    /**
     * Creates a new inventory repository with the primary key. Does not add the inventory
     * repository to the database.
     *
     * @param inventoryRepositoryIndex the primary key for the new inventory repository
     * @return the new inventory repository
     */
    @Override
    public InventoryRepository create(long inventoryRepositoryIndex)
    {
        InventoryRepository inventoryRepository = new InventoryRepositoryImpl();
        inventoryRepository.setNew(true);
        inventoryRepository.setPrimaryKey(inventoryRepositoryIndex);
        return inventoryRepository;
    }


    /**
     * Removes the inventory repository with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository that was removed
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository remove(long inventoryRepositoryIndex) throws NoSuchInventoryRepositoryException
    {
        return remove((Serializable) inventoryRepositoryIndex);
    }


    /**
     * Removes the inventory repository with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the inventory repository
     * @return the inventory repository that was removed
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository remove(Serializable primaryKey) throws NoSuchInventoryRepositoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            InventoryRepository inventoryRepository = (InventoryRepository) session.get(InventoryRepositoryImpl.class, primaryKey);
            if (inventoryRepository == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInventoryRepositoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(inventoryRepository);
        }
        catch (NoSuchInventoryRepositoryException noSuchEntityException)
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
    protected InventoryRepository removeImpl(InventoryRepository inventoryRepository)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(inventoryRepository))
            {
                inventoryRepository = (InventoryRepository) session.get(InventoryRepositoryImpl.class, inventoryRepository.getPrimaryKeyObj());
            }
            if (inventoryRepository != null)
            {
                session.delete(inventoryRepository);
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
        if (inventoryRepository != null)
        {
            clearCache(inventoryRepository);
        }
        return inventoryRepository;
    }


    @Override
    public InventoryRepository updateImpl(InventoryRepository inventoryRepository)
    {
        boolean isNew = inventoryRepository.isNew();
        if (!(inventoryRepository instanceof InventoryRepositoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(inventoryRepository.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(inventoryRepository);
                throw new IllegalArgumentException("Implement ModelWrapper in inventoryRepository proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom InventoryRepository implementation " + inventoryRepository.getClass());
        }
        InventoryRepositoryModelImpl inventoryRepositoryModelImpl = (InventoryRepositoryModelImpl) inventoryRepository;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(inventoryRepository);
            }
            else
            {
                inventoryRepository = (InventoryRepository) session.merge(inventoryRepository);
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
        dummyEntityCache.putResult(InventoryRepositoryImpl.class, inventoryRepositoryModelImpl, false, true);
        cacheUniqueFindersCache(inventoryRepositoryModelImpl);
        if (isNew)
        {
            inventoryRepository.setNew(false);
        }
        inventoryRepository.resetOriginalValues();
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the inventory repository
     * @return the inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository findByPrimaryKey(Serializable primaryKey) throws NoSuchInventoryRepositoryException
    {
        InventoryRepository inventoryRepository = fetchByPrimaryKey(primaryKey);
        if (inventoryRepository == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInventoryRepositoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return inventoryRepository;
    }


    /**
     * Returns the inventory repository with the primary key or throws a
     * <code>NoSuchInventoryRepositoryException</code> if it could not be found.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository
     * @throws NoSuchInventoryRepositoryException if a inventory repository with the
     *             primary key could not be found
     */
    @Override
    public InventoryRepository findByPrimaryKey(long inventoryRepositoryIndex) throws NoSuchInventoryRepositoryException
    {
        return findByPrimaryKey((Serializable) inventoryRepositoryIndex);
    }


    /**
     * Returns the inventory repository with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param inventoryRepositoryIndex the primary key of the inventory repository
     * @return the inventory repository, or <code>null</code> if a inventory repository
     *         with the primary key could not be found
     */
    @Override
    public InventoryRepository fetchByPrimaryKey(long inventoryRepositoryIndex)
    {
        return fetchByPrimaryKey((Serializable) inventoryRepositoryIndex);
    }


    /**
     * Returns all the inventory repositories.
     *
     * @return the inventory repositories
     */
    @Override
    public List<InventoryRepository> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory repositories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @return the range of inventory repositories
     */
    @Override
    public List<InventoryRepository> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory repositories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory repositories
     */
    @Override
    public List<InventoryRepository> findAll(int start, int end, OrderByComparator<InventoryRepository> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory repositories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryRepositoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory repositories
     * @param end the upper bound of the range of inventory repositories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory repositories
     */
    @Override
    public List<InventoryRepository> findAll(int start, int end, OrderByComparator<InventoryRepository> orderByComparator, boolean useFinderCache)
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
        List<InventoryRepository> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryRepository>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INVENTORYREPOSITORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INVENTORYREPOSITORY;
                sql = sql.concat(InventoryRepositoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InventoryRepository>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the inventory repositories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InventoryRepository inventoryRepository : findAll())
        {
            remove(inventoryRepository);
        }
    }


    /**
     * Returns the number of inventory repositories.
     *
     * @return the number of inventory repositories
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
                Query query = session.createQuery(_SQL_COUNT_INVENTORYREPOSITORY);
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
        return "InventoryRepositoryIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INVENTORYREPOSITORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InventoryRepositoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the inventory repository persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new InventoryRepositoryModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByUserInventory = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUserInventory", new String[]{Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "Status"}, true);
        _finderPathWithoutPaginationFindByUserInventory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUserInventory",
                new String[]{Long.class.getName(), Integer.class.getName()}, new String[]{"UserIndex", "Status"}, true);
        _finderPathCountByUserInventory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUserInventory",
                new String[]{Long.class.getName(), Integer.class.getName()}, new String[]{"UserIndex", "Status"}, false);
        _finderPathWithPaginationFindByAffiliateInventories = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByAffiliateInventories",
                new String[]{String.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"Location"}, true);
        _finderPathWithoutPaginationFindByAffiliateInventories = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByAffiliateInventories", new String[]{String.class.getName()}, new String[]{"Location"}, true);
        _finderPathCountByAffiliateInventories = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByAffiliateInventories",
                new String[]{String.class.getName()}, new String[]{"Location"}, false);
        _finderPathWithPaginationFindByUserInventoryByInventoryTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByUserInventoryByInventoryTypeIndex",
                new String[]{Long.class.getName(), Date.class.getName(), Integer.class.getName(), Integer.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "DateOfUse", "Status", "InventoryTypeIndex"}, true);
        _finderPathWithPaginationCountByUserInventoryByInventoryTypeIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countByUserInventoryByInventoryTypeIndex",
                new String[]{Long.class.getName(), Date.class.getName(), Integer.class.getName(), Integer.class.getName()},
                new String[]{"UserIndex", "DateOfUse", "Status", "InventoryTypeIndex"}, false);
        _finderPathWithPaginationFindByInventoryType = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByInventoryType",
                new String[]{Integer.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"InventoryTypeIndex"}, true);
        _finderPathWithoutPaginationFindByInventoryType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByInventoryType",
                new String[]{Integer.class.getName()}, new String[]{"InventoryTypeIndex"}, true);
        _finderPathCountByInventoryType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByInventoryType",
                new String[]{Integer.class.getName()}, new String[]{"InventoryTypeIndex"}, false);
        _finderPathFetchByInventoryItem = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByInventoryItem", new String[]{String.class.getName()},
                new String[]{"InventoryItem"}, true);
        _finderPathCountByInventoryItem = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByInventoryItem",
                new String[]{String.class.getName()}, new String[]{"InventoryItem"}, false);
        _finderPathFetchBySubscriberAndInventory = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberAndInventory",
                new String[]{Long.class.getName(), Integer.class.getName()}, new String[]{"UserIndex", "InventoryTypeIndex"}, true);
        _finderPathCountBySubscriberAndInventory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberAndInventory",
                new String[]{Long.class.getName(), Integer.class.getName()}, new String[]{"UserIndex", "InventoryTypeIndex"}, false);
        _finderPathFetchByInventoryTypeAndSerialNumber = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByInventoryTypeAndSerialNumber",
                new String[]{Integer.class.getName(), String.class.getName(), String.class.getName(), Integer.class.getName()},
                new String[]{"InventoryTypeIndex", "serialNumber", "Location", "Status"}, true);
        _finderPathCountByInventoryTypeAndSerialNumber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByInventoryTypeAndSerialNumber",
                new String[]{Integer.class.getName(), String.class.getName(), String.class.getName(), Integer.class.getName()},
                new String[]{"InventoryTypeIndex", "serialNumber", "Location", "Status"}, false);
        _finderPathFetchByRandomAvailableInventory = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByRandomAvailableInventory",
                new String[]{Integer.class.getName(), String.class.getName(), Integer.class.getName()},
                new String[]{"InventoryTypeIndex", "Location", "Status"}, true);
        _finderPathCountByRandomAvailableInventory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByRandomAvailableInventory",
                new String[]{Integer.class.getName(), String.class.getName(), Integer.class.getName()},
                new String[]{"InventoryTypeIndex", "Location", "Status"}, false);
        _finderPathFetchBySerialNumberAndLocation = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySerialNumberAndLocation",
                new String[]{String.class.getName(), String.class.getName()}, new String[]{"serialNumber", "Location"}, true);
        _finderPathCountBySerialNumberAndLocation = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySerialNumberAndLocation",
                new String[]{String.class.getName(), String.class.getName()}, new String[]{"serialNumber", "Location"}, false);
        _finderPathFetchBySerialNumberAndStatus = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySerialNumberAndStatus",
                new String[]{String.class.getName(), Integer.class.getName()}, new String[]{"serialNumber", "Status"}, true);
        _finderPathCountBySerialNumberAndStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySerialNumberAndStatus",
                new String[]{String.class.getName(), Integer.class.getName()}, new String[]{"serialNumber", "Status"}, false);
        _finderPathFetchBySerialNumber = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySerialNumber", new String[]{String.class.getName()},
                new String[]{"serialNumber"}, true);
        _finderPathCountBySerialNumber = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySerialNumber",
                new String[]{String.class.getName()}, new String[]{"serialNumber"}, false);
        _finderPathFetchBySerialNumberAndSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySerialNumberAndSubscriberIndex",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"serialNumber", "UserIndex"}, true);
        _finderPathCountBySerialNumberAndSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySerialNumberAndSubscriberIndex", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"serialNumber", "UserIndex"}, false);
        _finderPathFetchBySerialNumberLocationAndSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchBySerialNumberLocationAndSubscriberIndex", new String[]{String.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"serialNumber", "Location", "UserIndex"}, true);
        _finderPathCountBySerialNumberLocationAndSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySerialNumberLocationAndSubscriberIndex", new String[]{String.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"serialNumber", "Location", "UserIndex"}, false);
        _finderPathWithPaginationFindBySubscriberReservedInventories = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberReservedInventories", new String[]{Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"UserIndex", "reservedCapacity"}, true);
        _finderPathWithPaginationCountBySubscriberReservedInventories = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriberReservedInventories", new String[]{Long.class.getName(), Integer.class.getName()},
                new String[]{"UserIndex", "reservedCapacity"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(InventoryRepositoryImpl.class.getName());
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


    private static Long _getTime(Date date)
    {
        if (date == null)
        {
            return null;
        }
        return date.getTime();
    }

    private static final String _SQL_SELECT_INVENTORYREPOSITORY = "SELECT inventoryRepository FROM InventoryRepository inventoryRepository";
    private static final String _SQL_SELECT_INVENTORYREPOSITORY_WHERE = "SELECT inventoryRepository FROM InventoryRepository inventoryRepository WHERE ";
    private static final String _SQL_COUNT_INVENTORYREPOSITORY = "SELECT COUNT(inventoryRepository) FROM InventoryRepository inventoryRepository";
    private static final String _SQL_COUNT_INVENTORYREPOSITORY_WHERE = "SELECT COUNT(inventoryRepository) FROM InventoryRepository inventoryRepository WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "inventoryRepository.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InventoryRepository exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InventoryRepository exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InventoryRepositoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"inventoryRepositoryIndex", "inventoryItem", "userIndex",
            "dateOfUse", "createDate", "inventoryTypeIndex", "status", "inputData1", "inputData2", "inputData3", "inputData4", "inputData5",
            "inputData6", "inputData7", "inputData8", "inputData9", "inputData10", "inputData11", "inputData12", "inputData13", "inputData14",
            "inputData15", "inputData16", "inputData17", "inputData18", "inputData19", "inputData20", "inputData21", "inputData22", "inputData23",
            "inputData24", "inputData25", "inputData26", "inputData27", "inputData28", "inputData29", "inputData30", "releaseDate", "inventoryType",
            "quarantinePeriod", "batchNumber", "location"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InventoryRepositoryModelArgumentsResolver implements ArgumentsResolver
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
            InventoryRepositoryModelImpl inventoryRepositoryModelImpl = (InventoryRepositoryModelImpl) baseModel;
            long columnBitmask = inventoryRepositoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(inventoryRepositoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= inventoryRepositoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(inventoryRepositoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InventoryRepositoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InventoryRepositoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InventoryRepositoryModelImpl inventoryRepositoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = inventoryRepositoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = inventoryRepositoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}