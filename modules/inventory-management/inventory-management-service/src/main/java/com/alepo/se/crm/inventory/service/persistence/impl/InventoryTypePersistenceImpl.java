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

import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.InventoryTypeTable;
import com.alepo.se.crm.inventory.model.impl.InventoryTypeImpl;
import com.alepo.se.crm.inventory.model.impl.InventoryTypeModelImpl;
import com.alepo.se.crm.inventory.service.persistence.InventoryTypePersistence;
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
 * The persistence implementation for the inventory type service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {InventoryTypePersistence.class, BasePersistence.class})
public class InventoryTypePersistenceImpl extends BasePersistenceImpl<InventoryType> implements InventoryTypePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>InventoryTypeUtil</code> to access the inventory type persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = InventoryTypeImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByInventoryTypeName;
    private FinderPath _finderPathCountByInventoryTypeName;


    /**
     * Returns the inventory type where inventoryTypeName = &#63; and companyId = &#63; or
     * throws a <code>NoSuchInventoryTypeException</code> if it could not be found.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByInventoryTypeName(String inventoryTypeName, long companyId) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByInventoryTypeName(inventoryTypeName, companyId);
        if (inventoryType == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("inventoryTypeName=");
            sb.append(inventoryTypeName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchInventoryTypeException(sb.toString());
        }
        return inventoryType;
    }


    /**
     * Returns the inventory type where inventoryTypeName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the matching inventory type, or <code>null</code> if a matching inventory
     *         type could not be found
     */
    @Override
    public InventoryType fetchByInventoryTypeName(String inventoryTypeName, long companyId)
    {
        return fetchByInventoryTypeName(inventoryTypeName, companyId, true);
    }


    /**
     * Returns the inventory type where inventoryTypeName = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching inventory type, or <code>null</code> if a matching inventory
     *         type could not be found
     */
    @Override
    public InventoryType fetchByInventoryTypeName(String inventoryTypeName, long companyId, boolean useFinderCache)
    {
        inventoryTypeName = Objects.toString(inventoryTypeName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{inventoryTypeName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByInventoryTypeName, finderArgs);
        }
        if (result instanceof InventoryType)
        {
            InventoryType inventoryType = (InventoryType) result;
            if (!Objects.equals(inventoryTypeName, inventoryType.getInventoryTypeName()) || (companyId != inventoryType.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            boolean bindInventoryTypeName = false;
            if (inventoryTypeName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYTYPENAME_INVENTORYTYPENAME_3);
            }
            else
            {
                bindInventoryTypeName = true;
                sb.append(_FINDER_COLUMN_INVENTORYTYPENAME_INVENTORYTYPENAME_2);
            }
            sb.append(_FINDER_COLUMN_INVENTORYTYPENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindInventoryTypeName)
                {
                    queryPos.add(inventoryTypeName);
                }
                queryPos.add(companyId);
                List<InventoryType> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByInventoryTypeName, finderArgs, list);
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
                                finderArgs = new Object[]{inventoryTypeName, companyId};
                            }
                            _log.warn("InventoryTypePersistenceImpl.fetchByInventoryTypeName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    InventoryType inventoryType = list.get(0);
                    result = inventoryType;
                    cacheResult(inventoryType);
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
            return (InventoryType) result;
        }
    }


    /**
     * Removes the inventory type where inventoryTypeName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the inventory type that was removed
     */
    @Override
    public InventoryType removeByInventoryTypeName(String inventoryTypeName, long companyId) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = findByInventoryTypeName(inventoryTypeName, companyId);
        return remove(inventoryType);
    }


    /**
     * Returns the number of inventory types where inventoryTypeName = &#63; and companyId
     * = &#63;.
     *
     * @param inventoryTypeName the inventory type name
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    @Override
    public int countByInventoryTypeName(String inventoryTypeName, long companyId)
    {
        inventoryTypeName = Objects.toString(inventoryTypeName, "");
        FinderPath finderPath = _finderPathCountByInventoryTypeName;
        Object[] finderArgs = new Object[]{inventoryTypeName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
            boolean bindInventoryTypeName = false;
            if (inventoryTypeName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_INVENTORYTYPENAME_INVENTORYTYPENAME_3);
            }
            else
            {
                bindInventoryTypeName = true;
                sb.append(_FINDER_COLUMN_INVENTORYTYPENAME_INVENTORYTYPENAME_2);
            }
            sb.append(_FINDER_COLUMN_INVENTORYTYPENAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindInventoryTypeName)
                {
                    queryPos.add(inventoryTypeName);
                }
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

    private static final String _FINDER_COLUMN_INVENTORYTYPENAME_INVENTORYTYPENAME_2 = "inventoryType.inventoryTypeName = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPENAME_INVENTORYTYPENAME_3 = "(inventoryType.inventoryTypeName IS NULL OR inventoryType.inventoryTypeName = '') AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPENAME_COMPANYID_2 = "inventoryType.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCategoryAndSubcategory;
    private FinderPath _finderPathWithoutPaginationFindByCategoryAndSubcategory;
    private FinderPath _finderPathCountByCategoryAndSubcategory;


    /**
     * Returns all the inventory types where category = &#63; and subcategory = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @return the matching inventory types
     */
    @Override
    public List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId)
    {
        return findByCategoryAndSubcategory(category, subcategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types where category = &#63; and subcategory =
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId, int start, int end)
    {
        return findByCategoryAndSubcategory(category, subcategory, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return findByCategoryAndSubcategory(category, subcategory, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCategoryAndSubcategory;
                finderArgs = new Object[]{category, subcategory, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCategoryAndSubcategory;
            finderArgs = new Object[]{category, subcategory, companyId, start, end, orderByComparator};
        }
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryType inventoryType : list)
                {
                    if (!Objects.equals(category, inventoryType.getCategory()) || !Objects.equals(subcategory, inventoryType.getSubcategory())
                            || (companyId != inventoryType.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_CATEGORY_2);
            sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_SUBCATEGORY_2);
            sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(category.intValue());
                queryPos.add(subcategory.intValue());
                queryPos.add(companyId);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByCategoryAndSubcategory_First(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByCategoryAndSubcategory_First(category, subcategory, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("category=");
        sb.append(category);
        sb.append(", subcategory=");
        sb.append(subcategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByCategoryAndSubcategory_First(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        List<InventoryType> list = findByCategoryAndSubcategory(category, subcategory, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByCategoryAndSubcategory_Last(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByCategoryAndSubcategory_Last(category, subcategory, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("category=");
        sb.append(category);
        sb.append(", subcategory=");
        sb.append(subcategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * subcategory = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByCategoryAndSubcategory_Last(Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        int count = countByCategoryAndSubcategory(category, subcategory, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryType> list = findByCategoryAndSubcategory(category, subcategory, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where category = &#63; and subcategory = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType[] findByCategoryAndSubcategory_PrevAndNext(long inventoryTypeIndex, Integer category, Integer subcategory, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = findByPrimaryKey(inventoryTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryType[] array = new InventoryTypeImpl[3];
            array[0] = getByCategoryAndSubcategory_PrevAndNext(session, inventoryType, category, subcategory, companyId, orderByComparator, true);
            array[1] = inventoryType;
            array[2] = getByCategoryAndSubcategory_PrevAndNext(session, inventoryType, category, subcategory, companyId, orderByComparator, false);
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


    protected InventoryType getByCategoryAndSubcategory_PrevAndNext(Session session, InventoryType inventoryType, Integer category,
            Integer subcategory, long companyId, OrderByComparator<InventoryType> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
        sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_CATEGORY_2);
        sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_SUBCATEGORY_2);
        sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_COMPANYID_2);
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
            sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(category.intValue());
        queryPos.add(subcategory.intValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryType> list = query.list();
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
     * Removes all the inventory types where category = &#63; and subcategory = &#63; and
     * companyId = &#63; from the database.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     */
    @Override
    public void removeByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId)
    {
        for (InventoryType inventoryType : findByCategoryAndSubcategory(category, subcategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types where category = &#63; and subcategory =
     * &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param subcategory the subcategory
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    @Override
    public int countByCategoryAndSubcategory(Integer category, Integer subcategory, long companyId)
    {
        FinderPath finderPath = _finderPathCountByCategoryAndSubcategory;
        Object[] finderArgs = new Object[]{category, subcategory, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_CATEGORY_2);
            sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_SUBCATEGORY_2);
            sb.append(_FINDER_COLUMN_CATEGORYANDSUBCATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(category.intValue());
                queryPos.add(subcategory.intValue());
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

    private static final String _FINDER_COLUMN_CATEGORYANDSUBCATEGORY_CATEGORY_2 = "inventoryType.category = ? AND ";
    private static final String _FINDER_COLUMN_CATEGORYANDSUBCATEGORY_SUBCATEGORY_2 = "inventoryType.subcategory = ? AND ";
    private static final String _FINDER_COLUMN_CATEGORYANDSUBCATEGORY_COMPANYID_2 = "inventoryType.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCategory;
    private FinderPath _finderPathWithoutPaginationFindByCategory;
    private FinderPath _finderPathCountByCategory;


    /**
     * Returns all the inventory types where category = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @return the matching inventory types
     */
    @Override
    public List<InventoryType> findByCategory(Integer category, long companyId)
    {
        return findByCategory(category, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types where category = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCategory(Integer category, long companyId, int start, int end)
    {
        return findByCategory(category, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCategory(Integer category, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return findByCategory(category, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types where category = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param category the category
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCategory(Integer category, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCategory;
                finderArgs = new Object[]{category, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCategory;
            finderArgs = new Object[]{category, companyId, start, end, orderByComparator};
        }
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryType inventoryType : list)
                {
                    if (!Objects.equals(category, inventoryType.getCategory()) || (companyId != inventoryType.getCompanyId()))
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
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_CATEGORY_CATEGORY_2);
            sb.append(_FINDER_COLUMN_CATEGORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(category.intValue());
                queryPos.add(companyId);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByCategory_First(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByCategory_First(category, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("category=");
        sb.append(category);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the first inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByCategory_First(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        List<InventoryType> list = findByCategory(category, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByCategory_Last(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByCategory_Last(category, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("category=");
        sb.append(category);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the last inventory type in the ordered set where category = &#63; and
     * companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByCategory_Last(Integer category, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        int count = countByCategory(category, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryType> list = findByCategory(category, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where category = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param category the category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType[] findByCategory_PrevAndNext(long inventoryTypeIndex, Integer category, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = findByPrimaryKey(inventoryTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryType[] array = new InventoryTypeImpl[3];
            array[0] = getByCategory_PrevAndNext(session, inventoryType, category, companyId, orderByComparator, true);
            array[1] = inventoryType;
            array[2] = getByCategory_PrevAndNext(session, inventoryType, category, companyId, orderByComparator, false);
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


    protected InventoryType getByCategory_PrevAndNext(Session session, InventoryType inventoryType, Integer category, long companyId,
            OrderByComparator<InventoryType> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
        sb.append(_FINDER_COLUMN_CATEGORY_CATEGORY_2);
        sb.append(_FINDER_COLUMN_CATEGORY_COMPANYID_2);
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
            sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(category.intValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryType> list = query.list();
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
     * Removes all the inventory types where category = &#63; and companyId = &#63; from
     * the database.
     *
     * @param category the category
     * @param companyId the company ID
     */
    @Override
    public void removeByCategory(Integer category, long companyId)
    {
        for (InventoryType inventoryType : findByCategory(category, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types where category = &#63; and companyId = &#63;.
     *
     * @param category the category
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    @Override
    public int countByCategory(Integer category, long companyId)
    {
        FinderPath finderPath = _finderPathCountByCategory;
        Object[] finderArgs = new Object[]{category, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_CATEGORY_CATEGORY_2);
            sb.append(_FINDER_COLUMN_CATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(category.intValue());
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

    private static final String _FINDER_COLUMN_CATEGORY_CATEGORY_2 = "inventoryType.category = ? AND ";
    private static final String _FINDER_COLUMN_CATEGORY_COMPANYID_2 = "inventoryType.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByIsSaleable;
    private FinderPath _finderPathWithoutPaginationFindByIsSaleable;
    private FinderPath _finderPathCountByIsSaleable;


    /**
     * Returns all the inventory types where isSaleable = &#63; and companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the matching inventory types
     */
    @Override
    public List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId)
    {
        return findByIsSaleable(isSaleable, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types where isSaleable = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    @Override
    public List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId, int start, int end)
    {
        return findByIsSaleable(isSaleable, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types where isSaleable = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return findByIsSaleable(isSaleable, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types where isSaleable = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByIsSaleable(boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByIsSaleable;
                finderArgs = new Object[]{isSaleable, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByIsSaleable;
            finderArgs = new Object[]{isSaleable, companyId, start, end, orderByComparator};
        }
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryType inventoryType : list)
                {
                    if ((isSaleable != inventoryType.isIsSaleable()) || (companyId != inventoryType.getCompanyId()))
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
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_ISSALEABLE_ISSALEABLE_2);
            sb.append(_FINDER_COLUMN_ISSALEABLE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isSaleable);
                queryPos.add(companyId);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByIsSaleable_First(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByIsSaleable_First(isSaleable, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isSaleable=");
        sb.append(isSaleable);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the first inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByIsSaleable_First(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        List<InventoryType> list = findByIsSaleable(isSaleable, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByIsSaleable_Last(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByIsSaleable_Last(isSaleable, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isSaleable=");
        sb.append(isSaleable);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the last inventory type in the ordered set where isSaleable = &#63; and
     * companyId = &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByIsSaleable_Last(boolean isSaleable, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        int count = countByIsSaleable(isSaleable, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryType> list = findByIsSaleable(isSaleable, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where isSaleable = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType[] findByIsSaleable_PrevAndNext(long inventoryTypeIndex, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = findByPrimaryKey(inventoryTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryType[] array = new InventoryTypeImpl[3];
            array[0] = getByIsSaleable_PrevAndNext(session, inventoryType, isSaleable, companyId, orderByComparator, true);
            array[1] = inventoryType;
            array[2] = getByIsSaleable_PrevAndNext(session, inventoryType, isSaleable, companyId, orderByComparator, false);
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


    protected InventoryType getByIsSaleable_PrevAndNext(Session session, InventoryType inventoryType, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
        sb.append(_FINDER_COLUMN_ISSALEABLE_ISSALEABLE_2);
        sb.append(_FINDER_COLUMN_ISSALEABLE_COMPANYID_2);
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
            sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(isSaleable);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryType> list = query.list();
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
     * Removes all the inventory types where isSaleable = &#63; and companyId = &#63; from
     * the database.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     */
    @Override
    public void removeByIsSaleable(boolean isSaleable, long companyId)
    {
        for (InventoryType inventoryType : findByIsSaleable(isSaleable, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types where isSaleable = &#63; and companyId =
     * &#63;.
     *
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    @Override
    public int countByIsSaleable(boolean isSaleable, long companyId)
    {
        FinderPath finderPath = _finderPathCountByIsSaleable;
        Object[] finderArgs = new Object[]{isSaleable, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_ISSALEABLE_ISSALEABLE_2);
            sb.append(_FINDER_COLUMN_ISSALEABLE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isSaleable);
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

    private static final String _FINDER_COLUMN_ISSALEABLE_ISSALEABLE_2 = "inventoryType.isSaleable = ? AND ";
    private static final String _FINDER_COLUMN_ISSALEABLE_COMPANYID_2 = "inventoryType.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySaleableTag;
    private FinderPath _finderPathWithoutPaginationFindBySaleableTag;
    private FinderPath _finderPathCountBySaleableTag;


    /**
     * Returns all the inventory types where saleableTag = &#63; and isSaleable = &#63;
     * and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the matching inventory types
     */
    @Override
    public List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId)
    {
        return findBySaleableTag(saleableTag, isSaleable, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types where saleableTag = &#63; and isSaleable
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    @Override
    public List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId, int start, int end)
    {
        return findBySaleableTag(saleableTag, isSaleable, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return findBySaleableTag(saleableTag, isSaleable, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findBySaleableTag(String saleableTag, boolean isSaleable, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        saleableTag = Objects.toString(saleableTag, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySaleableTag;
                finderArgs = new Object[]{saleableTag, isSaleable, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySaleableTag;
            finderArgs = new Object[]{saleableTag, isSaleable, companyId, start, end, orderByComparator};
        }
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryType inventoryType : list)
                {
                    if (!saleableTag.equals(inventoryType.getSaleableTag()) || (isSaleable != inventoryType.isIsSaleable())
                            || (companyId != inventoryType.getCompanyId()))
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
                sb = new StringBundler(5 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(5);
            }
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            boolean bindSaleableTag = false;
            if (saleableTag.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SALEABLETAG_SALEABLETAG_3);
            }
            else
            {
                bindSaleableTag = true;
                sb.append(_FINDER_COLUMN_SALEABLETAG_SALEABLETAG_2);
            }
            sb.append(_FINDER_COLUMN_SALEABLETAG_ISSALEABLE_2);
            sb.append(_FINDER_COLUMN_SALEABLETAG_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSaleableTag)
                {
                    queryPos.add(saleableTag);
                }
                queryPos.add(isSaleable);
                queryPos.add(companyId);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findBySaleableTag_First(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchBySaleableTag_First(saleableTag, isSaleable, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("saleableTag=");
        sb.append(saleableTag);
        sb.append(", isSaleable=");
        sb.append(isSaleable);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the first inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchBySaleableTag_First(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        List<InventoryType> list = findBySaleableTag(saleableTag, isSaleable, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findBySaleableTag_Last(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchBySaleableTag_Last(saleableTag, isSaleable, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("saleableTag=");
        sb.append(saleableTag);
        sb.append(", isSaleable=");
        sb.append(isSaleable);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the last inventory type in the ordered set where saleableTag = &#63; and
     * isSaleable = &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchBySaleableTag_Last(String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator)
    {
        int count = countBySaleableTag(saleableTag, isSaleable, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryType> list = findBySaleableTag(saleableTag, isSaleable, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where saleableTag = &#63; and isSaleable = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType[] findBySaleableTag_PrevAndNext(long inventoryTypeIndex, String saleableTag, boolean isSaleable, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        saleableTag = Objects.toString(saleableTag, "");
        InventoryType inventoryType = findByPrimaryKey(inventoryTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryType[] array = new InventoryTypeImpl[3];
            array[0] = getBySaleableTag_PrevAndNext(session, inventoryType, saleableTag, isSaleable, companyId, orderByComparator, true);
            array[1] = inventoryType;
            array[2] = getBySaleableTag_PrevAndNext(session, inventoryType, saleableTag, isSaleable, companyId, orderByComparator, false);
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


    protected InventoryType getBySaleableTag_PrevAndNext(Session session, InventoryType inventoryType, String saleableTag, boolean isSaleable,
            long companyId, OrderByComparator<InventoryType> orderByComparator, boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    6 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(5);
        }
        sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
        boolean bindSaleableTag = false;
        if (saleableTag.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SALEABLETAG_SALEABLETAG_3);
        }
        else
        {
            bindSaleableTag = true;
            sb.append(_FINDER_COLUMN_SALEABLETAG_SALEABLETAG_2);
        }
        sb.append(_FINDER_COLUMN_SALEABLETAG_ISSALEABLE_2);
        sb.append(_FINDER_COLUMN_SALEABLETAG_COMPANYID_2);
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
            sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindSaleableTag)
        {
            queryPos.add(saleableTag);
        }
        queryPos.add(isSaleable);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryType> list = query.list();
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
     * Removes all the inventory types where saleableTag = &#63; and isSaleable = &#63;
     * and companyId = &#63; from the database.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     */
    @Override
    public void removeBySaleableTag(String saleableTag, boolean isSaleable, long companyId)
    {
        for (InventoryType inventoryType : findBySaleableTag(saleableTag, isSaleable, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types where saleableTag = &#63; and isSaleable =
     * &#63; and companyId = &#63;.
     *
     * @param saleableTag the saleable tag
     * @param isSaleable the is saleable
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    @Override
    public int countBySaleableTag(String saleableTag, boolean isSaleable, long companyId)
    {
        saleableTag = Objects.toString(saleableTag, "");
        FinderPath finderPath = _finderPathCountBySaleableTag;
        Object[] finderArgs = new Object[]{saleableTag, isSaleable, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
            boolean bindSaleableTag = false;
            if (saleableTag.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SALEABLETAG_SALEABLETAG_3);
            }
            else
            {
                bindSaleableTag = true;
                sb.append(_FINDER_COLUMN_SALEABLETAG_SALEABLETAG_2);
            }
            sb.append(_FINDER_COLUMN_SALEABLETAG_ISSALEABLE_2);
            sb.append(_FINDER_COLUMN_SALEABLETAG_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindSaleableTag)
                {
                    queryPos.add(saleableTag);
                }
                queryPos.add(isSaleable);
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

    private static final String _FINDER_COLUMN_SALEABLETAG_SALEABLETAG_2 = "inventoryType.saleableTag = ? AND ";
    private static final String _FINDER_COLUMN_SALEABLETAG_SALEABLETAG_3 = "(inventoryType.saleableTag IS NULL OR inventoryType.saleableTag = '') AND ";
    private static final String _FINDER_COLUMN_SALEABLETAG_ISSALEABLE_2 = "inventoryType.isSaleable = ? AND ";
    private static final String _FINDER_COLUMN_SALEABLETAG_COMPANYID_2 = "inventoryType.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByisAutoAccept;
    private FinderPath _finderPathWithoutPaginationFindByisAutoAccept;
    private FinderPath _finderPathCountByisAutoAccept;


    /**
     * Returns all the inventory types where isAutoAccept = &#63; and companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @return the matching inventory types
     */
    @Override
    public List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId)
    {
        return findByisAutoAccept(isAutoAccept, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types where isAutoAccept = &#63; and companyId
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    @Override
    public List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId, int start, int end)
    {
        return findByisAutoAccept(isAutoAccept, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types where isAutoAccept = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator)
    {
        return findByisAutoAccept(isAutoAccept, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types where isAutoAccept = &#63; and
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
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByisAutoAccept(boolean isAutoAccept, long companyId, int start, int end,
            OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByisAutoAccept;
                finderArgs = new Object[]{isAutoAccept, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByisAutoAccept;
            finderArgs = new Object[]{isAutoAccept, companyId, start, end, orderByComparator};
        }
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryType inventoryType : list)
                {
                    if ((isAutoAccept != inventoryType.isIsAutoAccept()) || (companyId != inventoryType.getCompanyId()))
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
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_ISAUTOACCEPT_ISAUTOACCEPT_2);
            sb.append(_FINDER_COLUMN_ISAUTOACCEPT_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isAutoAccept);
                queryPos.add(companyId);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByisAutoAccept_First(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByisAutoAccept_First(isAutoAccept, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isAutoAccept=");
        sb.append(isAutoAccept);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the first inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByisAutoAccept_First(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        List<InventoryType> list = findByisAutoAccept(isAutoAccept, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByisAutoAccept_Last(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByisAutoAccept_Last(isAutoAccept, companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isAutoAccept=");
        sb.append(isAutoAccept);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the last inventory type in the ordered set where isAutoAccept = &#63; and
     * companyId = &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByisAutoAccept_Last(boolean isAutoAccept, long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        int count = countByisAutoAccept(isAutoAccept, companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryType> list = findByisAutoAccept(isAutoAccept, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where isAutoAccept = &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType[] findByisAutoAccept_PrevAndNext(long inventoryTypeIndex, boolean isAutoAccept, long companyId,
            OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = findByPrimaryKey(inventoryTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryType[] array = new InventoryTypeImpl[3];
            array[0] = getByisAutoAccept_PrevAndNext(session, inventoryType, isAutoAccept, companyId, orderByComparator, true);
            array[1] = inventoryType;
            array[2] = getByisAutoAccept_PrevAndNext(session, inventoryType, isAutoAccept, companyId, orderByComparator, false);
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


    protected InventoryType getByisAutoAccept_PrevAndNext(Session session, InventoryType inventoryType, boolean isAutoAccept, long companyId,
            OrderByComparator<InventoryType> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
        sb.append(_FINDER_COLUMN_ISAUTOACCEPT_ISAUTOACCEPT_2);
        sb.append(_FINDER_COLUMN_ISAUTOACCEPT_COMPANYID_2);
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
            sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(isAutoAccept);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryType> list = query.list();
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
     * Removes all the inventory types where isAutoAccept = &#63; and companyId = &#63;
     * from the database.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     */
    @Override
    public void removeByisAutoAccept(boolean isAutoAccept, long companyId)
    {
        for (InventoryType inventoryType : findByisAutoAccept(isAutoAccept, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types where isAutoAccept = &#63; and companyId =
     * &#63;.
     *
     * @param isAutoAccept the is auto accept
     * @param companyId the company ID
     * @return the number of matching inventory types
     */
    @Override
    public int countByisAutoAccept(boolean isAutoAccept, long companyId)
    {
        FinderPath finderPath = _finderPathCountByisAutoAccept;
        Object[] finderArgs = new Object[]{isAutoAccept, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_ISAUTOACCEPT_ISAUTOACCEPT_2);
            sb.append(_FINDER_COLUMN_ISAUTOACCEPT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isAutoAccept);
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

    private static final String _FINDER_COLUMN_ISAUTOACCEPT_ISAUTOACCEPT_2 = "inventoryType.isAutoAccept = ? AND ";
    private static final String _FINDER_COLUMN_ISAUTOACCEPT_COMPANYID_2 = "inventoryType.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the inventory types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching inventory types
     */
    @Override
    public List<InventoryType> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCompanyId(long companyId, int start, int end, OrderByComparator<InventoryType> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching inventory types
     */
    @Override
    public List<InventoryType> findByCompanyId(long companyId, int start, int end, OrderByComparator<InventoryType> orderByComparator,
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
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (InventoryType inventoryType : list)
                {
                    if (companyId != inventoryType.getCompanyId())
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
            sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByCompanyId_First(long companyId, OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByCompanyId_First(companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the first inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByCompanyId_First(long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        List<InventoryType> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type
     * @throws NoSuchInventoryTypeException if a matching inventory type could not be
     *             found
     */
    @Override
    public InventoryType findByCompanyId_Last(long companyId, OrderByComparator<InventoryType> orderByComparator) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByCompanyId_Last(companyId, orderByComparator);
        if (inventoryType != null)
        {
            return inventoryType;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchInventoryTypeException(sb.toString());
    }


    /**
     * Returns the last inventory type in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching inventory type, or <code>null</code> if a matching
     *         inventory type could not be found
     */
    @Override
    public InventoryType fetchByCompanyId_Last(long companyId, OrderByComparator<InventoryType> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<InventoryType> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the inventory types before and after the current inventory type in the
     * ordered set where companyId = &#63;.
     *
     * @param inventoryTypeIndex the primary key of the current inventory type
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType[] findByCompanyId_PrevAndNext(long inventoryTypeIndex, long companyId, OrderByComparator<InventoryType> orderByComparator)
            throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = findByPrimaryKey(inventoryTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            InventoryType[] array = new InventoryTypeImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, inventoryType, companyId, orderByComparator, true);
            array[1] = inventoryType;
            array[2] = getByCompanyId_PrevAndNext(session, inventoryType, companyId, orderByComparator, false);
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


    protected InventoryType getByCompanyId_PrevAndNext(Session session, InventoryType inventoryType, long companyId,
            OrderByComparator<InventoryType> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_INVENTORYTYPE_WHERE);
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
            sb.append(InventoryTypeModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(inventoryType))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<InventoryType> list = query.list();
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
     * Removes all the inventory types where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (InventoryType inventoryType : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching inventory types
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
            sb.append(_SQL_COUNT_INVENTORYTYPE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "inventoryType.companyId = ?";


    public InventoryTypePersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("inventoryTypeIndex", "InventoryTypeIndex");
        dbColumnNames.put("inventoryTypeName", "InventoryTypeName");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("category", "InventoryType");
        dbColumnNames.put("subcategory", "InventorySubType");
        dbColumnNames.put("quarantinePeriod", "QuarantinePeriod");
        dbColumnNames.put("threshold", "DepletionalertThreshold");
        dbColumnNames.put("inputDataLabel1", "InputDataLabel1");
        dbColumnNames.put("inputDataLabel2", "InputDataLabel2");
        dbColumnNames.put("inputDataLabel3", "InputDataLabel3");
        dbColumnNames.put("inputDataLabel4", "InputDataLabel4");
        dbColumnNames.put("inputDataLabel5", "InputDataLabel5");
        dbColumnNames.put("inputDataLabel6", "InputDataLabel6");
        dbColumnNames.put("inputDataLabel7", "InputDataLabel7");
        dbColumnNames.put("inputDataLabel8", "InputDataLabel8");
        dbColumnNames.put("inputDataLabel9", "InputDataLabel9");
        dbColumnNames.put("inputDataLabel10", "InputDataLabel10");
        dbColumnNames.put("inputDataLabel11", "InputDataLabel11");
        dbColumnNames.put("inputDataLabel12", "InputDataLabel12");
        dbColumnNames.put("inputDataLabel13", "InputDataLabel13");
        dbColumnNames.put("inputDataLabel14", "InputDataLabel14");
        dbColumnNames.put("inputDataLabel15", "InputDataLabel15");
        dbColumnNames.put("inputDataLabel16", "InputDataLabel16");
        dbColumnNames.put("inputDataLabel17", "InputDataLabel17");
        dbColumnNames.put("inputDataLabel18", "InputDataLabel18");
        dbColumnNames.put("inputDataLabel19", "InputDataLabel19");
        dbColumnNames.put("inputDataLabel20", "InputDataLabel20");
        dbColumnNames.put("inputDataLabel21", "InputDataLabel21");
        dbColumnNames.put("inputDataLabel22", "InputDataLabel22");
        dbColumnNames.put("inputDataLabel23", "InputDataLabel23");
        dbColumnNames.put("inputDataLabel24", "InputDataLabel24");
        dbColumnNames.put("inputDataLabel25", "InputDataLabel25");
        dbColumnNames.put("inputDataLabel26", "InputDataLabel26");
        dbColumnNames.put("inputDataLabel27", "InputDataLabel27");
        dbColumnNames.put("inputDataLabel28", "InputDataLabel28");
        dbColumnNames.put("inputDataLabel29", "InputDataLabel29");
        dbColumnNames.put("inputDataLabel30", "InputDataLabel30");
        dbColumnNames.put("saleableTag", "SaleableTag");
        setDBColumnNames(dbColumnNames);
        setModelClass(InventoryType.class);
        setModelImplClass(InventoryTypeImpl.class);
        setModelPKClass(long.class);
        setTable(InventoryTypeTable.INSTANCE);
    }


    /**
     * Caches the inventory type in the entity cache if it is enabled.
     *
     * @param inventoryType the inventory type
     */
    @Override
    public void cacheResult(InventoryType inventoryType)
    {
        entityCache.putResult(InventoryTypeImpl.class, inventoryType.getPrimaryKey(), inventoryType);
        finderCache.putResult(_finderPathFetchByInventoryTypeName, new Object[]{inventoryType.getInventoryTypeName(), inventoryType.getCompanyId()},
                inventoryType);
    }


    /**
     * Caches the inventory types in the entity cache if it is enabled.
     *
     * @param inventoryTypes the inventory types
     */
    @Override
    public void cacheResult(List<InventoryType> inventoryTypes)
    {
        for (InventoryType inventoryType : inventoryTypes)
        {
            if (entityCache.getResult(InventoryTypeImpl.class, inventoryType.getPrimaryKey()) == null)
            {
                cacheResult(inventoryType);
            }
        }
    }


    /**
     * Clears the cache for all inventory types.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(InventoryTypeImpl.class);
        finderCache.clearCache(InventoryTypeImpl.class);
    }


    /**
     * Clears the cache for the inventory type.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(InventoryType inventoryType)
    {
        entityCache.removeResult(InventoryTypeImpl.class, inventoryType);
    }


    @Override
    public void clearCache(List<InventoryType> inventoryTypes)
    {
        for (InventoryType inventoryType : inventoryTypes)
        {
            entityCache.removeResult(InventoryTypeImpl.class, inventoryType);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(InventoryTypeImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(InventoryTypeImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(InventoryTypeModelImpl inventoryTypeModelImpl)
    {
        Object[] args = new Object[]{inventoryTypeModelImpl.getInventoryTypeName(), inventoryTypeModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByInventoryTypeName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByInventoryTypeName, args, inventoryTypeModelImpl);
    }


    /**
     * Creates a new inventory type with the primary key. Does not add the inventory type
     * to the database.
     *
     * @param inventoryTypeIndex the primary key for the new inventory type
     * @return the new inventory type
     */
    @Override
    public InventoryType create(long inventoryTypeIndex)
    {
        InventoryType inventoryType = new InventoryTypeImpl();
        inventoryType.setNew(true);
        inventoryType.setPrimaryKey(inventoryTypeIndex);
        inventoryType.setCompanyId(CompanyThreadLocal.getCompanyId());
        return inventoryType;
    }


    /**
     * Removes the inventory type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type that was removed
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType remove(long inventoryTypeIndex) throws NoSuchInventoryTypeException
    {
        return remove((Serializable) inventoryTypeIndex);
    }


    /**
     * Removes the inventory type with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the inventory type
     * @return the inventory type that was removed
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType remove(Serializable primaryKey) throws NoSuchInventoryTypeException
    {
        Session session = null;
        try
        {
            session = openSession();
            InventoryType inventoryType = (InventoryType) session.get(InventoryTypeImpl.class, primaryKey);
            if (inventoryType == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchInventoryTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(inventoryType);
        }
        catch (NoSuchInventoryTypeException noSuchEntityException)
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
    protected InventoryType removeImpl(InventoryType inventoryType)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(inventoryType))
            {
                inventoryType = (InventoryType) session.get(InventoryTypeImpl.class, inventoryType.getPrimaryKeyObj());
            }
            if (inventoryType != null)
            {
                session.delete(inventoryType);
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
        if (inventoryType != null)
        {
            clearCache(inventoryType);
        }
        return inventoryType;
    }


    @Override
    public InventoryType updateImpl(InventoryType inventoryType)
    {
        boolean isNew = inventoryType.isNew();
        if (!(inventoryType instanceof InventoryTypeModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(inventoryType.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(inventoryType);
                throw new IllegalArgumentException("Implement ModelWrapper in inventoryType proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom InventoryType implementation " + inventoryType.getClass());
        }
        InventoryTypeModelImpl inventoryTypeModelImpl = (InventoryTypeModelImpl) inventoryType;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(inventoryType);
            }
            else
            {
                inventoryType = (InventoryType) session.merge(inventoryType);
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
        entityCache.putResult(InventoryTypeImpl.class, inventoryTypeModelImpl, false, true);
        cacheUniqueFindersCache(inventoryTypeModelImpl);
        if (isNew)
        {
            inventoryType.setNew(false);
        }
        inventoryType.resetOriginalValues();
        return inventoryType;
    }


    /**
     * Returns the inventory type with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the inventory type
     * @return the inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType findByPrimaryKey(Serializable primaryKey) throws NoSuchInventoryTypeException
    {
        InventoryType inventoryType = fetchByPrimaryKey(primaryKey);
        if (inventoryType == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchInventoryTypeException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return inventoryType;
    }


    /**
     * Returns the inventory type with the primary key or throws a
     * <code>NoSuchInventoryTypeException</code> if it could not be found.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type
     * @throws NoSuchInventoryTypeException if a inventory type with the primary key could
     *             not be found
     */
    @Override
    public InventoryType findByPrimaryKey(long inventoryTypeIndex) throws NoSuchInventoryTypeException
    {
        return findByPrimaryKey((Serializable) inventoryTypeIndex);
    }


    /**
     * Returns the inventory type with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param inventoryTypeIndex the primary key of the inventory type
     * @return the inventory type, or <code>null</code> if a inventory type with the
     *         primary key could not be found
     */
    @Override
    public InventoryType fetchByPrimaryKey(long inventoryTypeIndex)
    {
        return fetchByPrimaryKey((Serializable) inventoryTypeIndex);
    }


    /**
     * Returns all the inventory types.
     *
     * @return the inventory types
     */
    @Override
    public List<InventoryType> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the inventory types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @return the range of inventory types
     */
    @Override
    public List<InventoryType> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the inventory types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of inventory types
     */
    @Override
    public List<InventoryType> findAll(int start, int end, OrderByComparator<InventoryType> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the inventory types.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>InventoryTypeModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of inventory types
     * @param end the upper bound of the range of inventory types (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of inventory types
     */
    @Override
    public List<InventoryType> findAll(int start, int end, OrderByComparator<InventoryType> orderByComparator, boolean useFinderCache)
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
        List<InventoryType> list = null;
        if (useFinderCache)
        {
            list = (List<InventoryType>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_INVENTORYTYPE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_INVENTORYTYPE;
                sql = sql.concat(InventoryTypeModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<InventoryType>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the inventory types from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (InventoryType inventoryType : findAll())
        {
            remove(inventoryType);
        }
    }


    /**
     * Returns the number of inventory types.
     *
     * @return the number of inventory types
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
                Query query = session.createQuery(_SQL_COUNT_INVENTORYTYPE);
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
        return "InventoryTypeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_INVENTORYTYPE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return InventoryTypeModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the inventory type persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new InventoryTypeModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByInventoryTypeName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByInventoryTypeName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"InventoryTypeName", "companyId"}, true);
        _finderPathCountByInventoryTypeName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByInventoryTypeName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"InventoryTypeName", "companyId"}, false);
        _finderPathWithPaginationFindByCategoryAndSubcategory = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCategoryAndSubcategory", new String[]{Integer.class.getName(), Integer.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"InventoryType", "InventorySubType", "companyId"}, true);
        _finderPathWithoutPaginationFindByCategoryAndSubcategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByCategoryAndSubcategory", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"InventoryType", "InventorySubType", "companyId"}, true);
        _finderPathCountByCategoryAndSubcategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCategoryAndSubcategory",
                new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"InventoryType", "InventorySubType", "companyId"}, false);
        _finderPathWithPaginationFindByCategory = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCategory", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"InventoryType", "companyId"}, true);
        _finderPathWithoutPaginationFindByCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByCategory",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"InventoryType", "companyId"}, true);
        _finderPathCountByCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCategory",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"InventoryType", "companyId"}, false);
        _finderPathWithPaginationFindByIsSaleable = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByIsSaleable", new String[]{Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"isSaleable", "companyId"}, true);
        _finderPathWithoutPaginationFindByIsSaleable = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByIsSaleable",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"isSaleable", "companyId"}, true);
        _finderPathCountByIsSaleable = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByIsSaleable",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"isSaleable", "companyId"}, false);
        _finderPathWithPaginationFindBySaleableTag = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySaleableTag", new String[]{String.class.getName(), Boolean.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"SaleableTag", "isSaleable", "companyId"}, true);
        _finderPathWithoutPaginationFindBySaleableTag = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySaleableTag",
                new String[]{String.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"SaleableTag", "isSaleable", "companyId"}, true);
        _finderPathCountBySaleableTag = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySaleableTag",
                new String[]{String.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"SaleableTag", "isSaleable", "companyId"}, false);
        _finderPathWithPaginationFindByisAutoAccept = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByisAutoAccept", new String[]{Boolean.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"isAutoAccept", "companyId"}, true);
        _finderPathWithoutPaginationFindByisAutoAccept = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByisAutoAccept",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"isAutoAccept", "companyId"}, true);
        _finderPathCountByisAutoAccept = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByisAutoAccept",
                new String[]{Boolean.class.getName(), Long.class.getName()}, new String[]{"isAutoAccept", "companyId"}, false);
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
        entityCache.removeCache(InventoryTypeImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_INVENTORYTYPE = "SELECT inventoryType FROM InventoryType inventoryType";
    private static final String _SQL_SELECT_INVENTORYTYPE_WHERE = "SELECT inventoryType FROM InventoryType inventoryType WHERE ";
    private static final String _SQL_COUNT_INVENTORYTYPE = "SELECT COUNT(inventoryType) FROM InventoryType inventoryType";
    private static final String _SQL_COUNT_INVENTORYTYPE_WHERE = "SELECT COUNT(inventoryType) FROM InventoryType inventoryType WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "inventoryType.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No InventoryType exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No InventoryType exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(InventoryTypePersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"inventoryTypeIndex", "inventoryTypeName", "description",
            "category", "subcategory", "quarantinePeriod", "threshold", "inputDataLabel1", "inputDataLabel2", "inputDataLabel3", "inputDataLabel4",
            "inputDataLabel5", "inputDataLabel6", "inputDataLabel7", "inputDataLabel8", "inputDataLabel9", "inputDataLabel10", "inputDataLabel11",
            "inputDataLabel12", "inputDataLabel13", "inputDataLabel14", "inputDataLabel15", "inputDataLabel16", "inputDataLabel17",
            "inputDataLabel18", "inputDataLabel19", "inputDataLabel20", "inputDataLabel21", "inputDataLabel22", "inputDataLabel23",
            "inputDataLabel24", "inputDataLabel25", "inputDataLabel26", "inputDataLabel27", "inputDataLabel28", "inputDataLabel29",
            "inputDataLabel30", "saleableTag"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class InventoryTypeModelArgumentsResolver implements ArgumentsResolver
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
            InventoryTypeModelImpl inventoryTypeModelImpl = (InventoryTypeModelImpl) baseModel;
            long columnBitmask = inventoryTypeModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(inventoryTypeModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= inventoryTypeModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(inventoryTypeModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return InventoryTypeImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return InventoryTypeTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(InventoryTypeModelImpl inventoryTypeModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = inventoryTypeModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = inventoryTypeModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}