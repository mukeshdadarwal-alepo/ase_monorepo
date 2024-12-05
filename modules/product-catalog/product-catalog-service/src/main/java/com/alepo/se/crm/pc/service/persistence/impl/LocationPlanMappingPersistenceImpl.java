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

import com.alepo.se.crm.pc.exception.NoSuchLocationPlanMappingException;
import com.alepo.se.crm.pc.model.LocationPlanMapping;
import com.alepo.se.crm.pc.model.LocationPlanMappingTable;
import com.alepo.se.crm.pc.model.impl.LocationPlanMappingImpl;
import com.alepo.se.crm.pc.model.impl.LocationPlanMappingModelImpl;
import com.alepo.se.crm.pc.service.persistence.LocationPlanMappingPersistence;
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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the location plan mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {LocationPlanMappingPersistence.class, BasePersistence.class})
public class LocationPlanMappingPersistenceImpl extends BasePersistenceImpl<LocationPlanMapping> implements LocationPlanMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>LocationPlanMappingUtil</code> to access the location plan mapping
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = LocationPlanMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByPlanLocations;
    private FinderPath _finderPathWithoutPaginationFindByPlanLocations;
    private FinderPath _finderPathCountByPlanLocations;


    /**
     * Returns all the location plan mappings where planIndex = &#63; and companyId =
     * &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId)
    {
        return findByPlanLocations(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the location plan mappings where planIndex = &#63; and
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
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end)
    {
        return findByPlanLocations(planIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the location plan mappings where planIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return findByPlanLocations(planIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the location plan mappings where planIndex = &#63;
     * and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByPlanLocations(long planIndex, long companyId, int start, int end,
            OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByPlanLocations;
                finderArgs = new Object[]{planIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByPlanLocations;
            finderArgs = new Object[]{planIndex, companyId, start, end, orderByComparator};
        }
        List<LocationPlanMapping> list = null;
        if (useFinderCache)
        {
            list = (List<LocationPlanMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (LocationPlanMapping locationPlanMapping : list)
                {
                    if ((planIndex != locationPlanMapping.getPlanIndex()) || (companyId != locationPlanMapping.getCompanyId()))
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
            sb.append(_SQL_SELECT_LOCATIONPLANMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PLANLOCATIONS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANLOCATIONS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(LocationPlanMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
                queryPos.add(companyId);
                list = (List<LocationPlanMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    @Override
    public LocationPlanMapping findByPlanLocations_First(long planIndex, long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
            throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = fetchByPlanLocations_First(planIndex, companyId, orderByComparator);
        if (locationPlanMapping != null)
        {
            return locationPlanMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLocationPlanMappingException(sb.toString());
    }


    /**
     * Returns the first location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping, or <code>null</code> if a
     *         matching location plan mapping could not be found
     */
    @Override
    public LocationPlanMapping fetchByPlanLocations_First(long planIndex, long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        List<LocationPlanMapping> list = findByPlanLocations(planIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    @Override
    public LocationPlanMapping findByPlanLocations_Last(long planIndex, long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
            throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = fetchByPlanLocations_Last(planIndex, companyId, orderByComparator);
        if (locationPlanMapping != null)
        {
            return locationPlanMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("planIndex=");
        sb.append(planIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLocationPlanMappingException(sb.toString());
    }


    /**
     * Returns the last location plan mapping in the ordered set where planIndex = &#63;
     * and companyId = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping, or <code>null</code> if a matching
     *         location plan mapping could not be found
     */
    @Override
    public LocationPlanMapping fetchByPlanLocations_Last(long planIndex, long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        int count = countByPlanLocations(planIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<LocationPlanMapping> list = findByPlanLocations(planIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the location plan mappings before and after the current location plan
     * mapping in the ordered set where planIndex = &#63; and companyId = &#63;.
     *
     * @param locationPlanMappingIndex the primary key of the current location plan
     *            mapping
     * @param planIndex the plan index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    @Override
    public LocationPlanMapping[] findByPlanLocations_PrevAndNext(long locationPlanMappingIndex, long planIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = findByPrimaryKey(locationPlanMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            LocationPlanMapping[] array = new LocationPlanMappingImpl[3];
            array[0] = getByPlanLocations_PrevAndNext(session, locationPlanMapping, planIndex, companyId, orderByComparator, true);
            array[1] = locationPlanMapping;
            array[2] = getByPlanLocations_PrevAndNext(session, locationPlanMapping, planIndex, companyId, orderByComparator, false);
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


    protected LocationPlanMapping getByPlanLocations_PrevAndNext(Session session, LocationPlanMapping locationPlanMapping, long planIndex,
            long companyId, OrderByComparator<LocationPlanMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_LOCATIONPLANMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_PLANLOCATIONS_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_PLANLOCATIONS_COMPANYID_2);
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
            sb.append(LocationPlanMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(planIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(locationPlanMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<LocationPlanMapping> list = query.list();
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
     * Removes all the location plan mappings where planIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     */
    @Override
    public void removeByPlanLocations(long planIndex, long companyId)
    {
        for (LocationPlanMapping locationPlanMapping : findByPlanLocations(planIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(locationPlanMapping);
        }
    }


    /**
     * Returns the number of location plan mappings where planIndex = &#63; and companyId
     * = &#63;.
     *
     * @param planIndex the plan index
     * @param companyId the company ID
     * @return the number of matching location plan mappings
     */
    @Override
    public int countByPlanLocations(long planIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPlanLocations;
        Object[] finderArgs = new Object[]{planIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_LOCATIONPLANMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PLANLOCATIONS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_PLANLOCATIONS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(planIndex);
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

    private static final String _FINDER_COLUMN_PLANLOCATIONS_PLANINDEX_2 = "locationPlanMapping.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_PLANLOCATIONS_COMPANYID_2 = "locationPlanMapping.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the location plan mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the location plan mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the location plan mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the location plan mappings where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findByCompanyId(long companyId, int start, int end, OrderByComparator<LocationPlanMapping> orderByComparator,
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
        List<LocationPlanMapping> list = null;
        if (useFinderCache)
        {
            list = (List<LocationPlanMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (LocationPlanMapping locationPlanMapping : list)
                {
                    if (companyId != locationPlanMapping.getCompanyId())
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
            sb.append(_SQL_SELECT_LOCATIONPLANMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(LocationPlanMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<LocationPlanMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    @Override
    public LocationPlanMapping findByCompanyId_First(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
            throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = fetchByCompanyId_First(companyId, orderByComparator);
        if (locationPlanMapping != null)
        {
            return locationPlanMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLocationPlanMappingException(sb.toString());
    }


    /**
     * Returns the first location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching location plan mapping, or <code>null</code> if a
     *         matching location plan mapping could not be found
     */
    @Override
    public LocationPlanMapping fetchByCompanyId_First(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        List<LocationPlanMapping> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping
     * @throws NoSuchLocationPlanMappingException if a matching location plan mapping
     *             could not be found
     */
    @Override
    public LocationPlanMapping findByCompanyId_Last(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
            throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = fetchByCompanyId_Last(companyId, orderByComparator);
        if (locationPlanMapping != null)
        {
            return locationPlanMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchLocationPlanMappingException(sb.toString());
    }


    /**
     * Returns the last location plan mapping in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching location plan mapping, or <code>null</code> if a matching
     *         location plan mapping could not be found
     */
    @Override
    public LocationPlanMapping fetchByCompanyId_Last(long companyId, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<LocationPlanMapping> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the location plan mappings before and after the current location plan
     * mapping in the ordered set where companyId = &#63;.
     *
     * @param locationPlanMappingIndex the primary key of the current location plan
     *            mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    @Override
    public LocationPlanMapping[] findByCompanyId_PrevAndNext(long locationPlanMappingIndex, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator) throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = findByPrimaryKey(locationPlanMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            LocationPlanMapping[] array = new LocationPlanMappingImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, locationPlanMapping, companyId, orderByComparator, true);
            array[1] = locationPlanMapping;
            array[2] = getByCompanyId_PrevAndNext(session, locationPlanMapping, companyId, orderByComparator, false);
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


    protected LocationPlanMapping getByCompanyId_PrevAndNext(Session session, LocationPlanMapping locationPlanMapping, long companyId,
            OrderByComparator<LocationPlanMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_LOCATIONPLANMAPPING_WHERE);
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
            sb.append(LocationPlanMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(locationPlanMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<LocationPlanMapping> list = query.list();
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
     * Removes all the location plan mappings where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (LocationPlanMapping locationPlanMapping : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(locationPlanMapping);
        }
    }


    /**
     * Returns the number of location plan mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching location plan mappings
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
            sb.append(_SQL_COUNT_LOCATIONPLANMAPPING_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "locationPlanMapping.companyId = ?";


    public LocationPlanMappingPersistenceImpl()
    {
        setModelClass(LocationPlanMapping.class);
        setModelImplClass(LocationPlanMappingImpl.class);
        setModelPKClass(long.class);
        setTable(LocationPlanMappingTable.INSTANCE);
    }


    /**
     * Caches the location plan mapping in the entity cache if it is enabled.
     *
     * @param locationPlanMapping the location plan mapping
     */
    @Override
    public void cacheResult(LocationPlanMapping locationPlanMapping)
    {
        entityCache.putResult(LocationPlanMappingImpl.class, locationPlanMapping.getPrimaryKey(), locationPlanMapping);
    }


    /**
     * Caches the location plan mappings in the entity cache if it is enabled.
     *
     * @param locationPlanMappings the location plan mappings
     */
    @Override
    public void cacheResult(List<LocationPlanMapping> locationPlanMappings)
    {
        for (LocationPlanMapping locationPlanMapping : locationPlanMappings)
        {
            if (entityCache.getResult(LocationPlanMappingImpl.class, locationPlanMapping.getPrimaryKey()) == null)
            {
                cacheResult(locationPlanMapping);
            }
        }
    }


    /**
     * Clears the cache for all location plan mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(LocationPlanMappingImpl.class);
        finderCache.clearCache(LocationPlanMappingImpl.class);
    }


    /**
     * Clears the cache for the location plan mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(LocationPlanMapping locationPlanMapping)
    {
        entityCache.removeResult(LocationPlanMappingImpl.class, locationPlanMapping);
    }


    @Override
    public void clearCache(List<LocationPlanMapping> locationPlanMappings)
    {
        for (LocationPlanMapping locationPlanMapping : locationPlanMappings)
        {
            entityCache.removeResult(LocationPlanMappingImpl.class, locationPlanMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(LocationPlanMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(LocationPlanMappingImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new location plan mapping with the primary key. Does not add the location
     * plan mapping to the database.
     *
     * @param locationPlanMappingIndex the primary key for the new location plan mapping
     * @return the new location plan mapping
     */
    @Override
    public LocationPlanMapping create(long locationPlanMappingIndex)
    {
        LocationPlanMapping locationPlanMapping = new LocationPlanMappingImpl();
        locationPlanMapping.setNew(true);
        locationPlanMapping.setPrimaryKey(locationPlanMappingIndex);
        locationPlanMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return locationPlanMapping;
    }


    /**
     * Removes the location plan mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping that was removed
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    @Override
    public LocationPlanMapping remove(long locationPlanMappingIndex) throws NoSuchLocationPlanMappingException
    {
        return remove((Serializable) locationPlanMappingIndex);
    }


    /**
     * Removes the location plan mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the location plan mapping
     * @return the location plan mapping that was removed
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    @Override
    public LocationPlanMapping remove(Serializable primaryKey) throws NoSuchLocationPlanMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            LocationPlanMapping locationPlanMapping = (LocationPlanMapping) session.get(LocationPlanMappingImpl.class, primaryKey);
            if (locationPlanMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchLocationPlanMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(locationPlanMapping);
        }
        catch (NoSuchLocationPlanMappingException noSuchEntityException)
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
    protected LocationPlanMapping removeImpl(LocationPlanMapping locationPlanMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(locationPlanMapping))
            {
                locationPlanMapping = (LocationPlanMapping) session.get(LocationPlanMappingImpl.class, locationPlanMapping.getPrimaryKeyObj());
            }
            if (locationPlanMapping != null)
            {
                session.delete(locationPlanMapping);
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
        if (locationPlanMapping != null)
        {
            clearCache(locationPlanMapping);
        }
        return locationPlanMapping;
    }


    @Override
    public LocationPlanMapping updateImpl(LocationPlanMapping locationPlanMapping)
    {
        boolean isNew = locationPlanMapping.isNew();
        if (!(locationPlanMapping instanceof LocationPlanMappingModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(locationPlanMapping.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(locationPlanMapping);
                throw new IllegalArgumentException("Implement ModelWrapper in locationPlanMapping proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom LocationPlanMapping implementation " + locationPlanMapping.getClass());
        }
        LocationPlanMappingModelImpl locationPlanMappingModelImpl = (LocationPlanMappingModelImpl) locationPlanMapping;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(locationPlanMapping);
            }
            else
            {
                locationPlanMapping = (LocationPlanMapping) session.merge(locationPlanMapping);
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
        entityCache.putResult(LocationPlanMappingImpl.class, locationPlanMappingModelImpl, false, true);
        if (isNew)
        {
            locationPlanMapping.setNew(false);
        }
        locationPlanMapping.resetOriginalValues();
        return locationPlanMapping;
    }


    /**
     * Returns the location plan mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    @Override
    public LocationPlanMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchLocationPlanMappingException
    {
        LocationPlanMapping locationPlanMapping = fetchByPrimaryKey(primaryKey);
        if (locationPlanMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchLocationPlanMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return locationPlanMapping;
    }


    /**
     * Returns the location plan mapping with the primary key or throws a
     * <code>NoSuchLocationPlanMappingException</code> if it could not be found.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping
     * @throws NoSuchLocationPlanMappingException if a location plan mapping with the
     *             primary key could not be found
     */
    @Override
    public LocationPlanMapping findByPrimaryKey(long locationPlanMappingIndex) throws NoSuchLocationPlanMappingException
    {
        return findByPrimaryKey((Serializable) locationPlanMappingIndex);
    }


    /**
     * Returns the location plan mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param locationPlanMappingIndex the primary key of the location plan mapping
     * @return the location plan mapping, or <code>null</code> if a location plan mapping
     *         with the primary key could not be found
     */
    @Override
    public LocationPlanMapping fetchByPrimaryKey(long locationPlanMappingIndex)
    {
        return fetchByPrimaryKey((Serializable) locationPlanMappingIndex);
    }


    /**
     * Returns all the location plan mappings.
     *
     * @return the location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @return the range of location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findAll(int start, int end, OrderByComparator<LocationPlanMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the location plan mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>LocationPlanMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of location plan mappings
     * @param end the upper bound of the range of location plan mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of location plan mappings
     */
    @Override
    public List<LocationPlanMapping> findAll(int start, int end, OrderByComparator<LocationPlanMapping> orderByComparator, boolean useFinderCache)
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
        List<LocationPlanMapping> list = null;
        if (useFinderCache)
        {
            list = (List<LocationPlanMapping>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_LOCATIONPLANMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_LOCATIONPLANMAPPING;
                sql = sql.concat(LocationPlanMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<LocationPlanMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the location plan mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (LocationPlanMapping locationPlanMapping : findAll())
        {
            remove(locationPlanMapping);
        }
    }


    /**
     * Returns the number of location plan mappings.
     *
     * @return the number of location plan mappings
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
                Query query = session.createQuery(_SQL_COUNT_LOCATIONPLANMAPPING);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "locationPlanMappingIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_LOCATIONPLANMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return LocationPlanMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the location plan mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new LocationPlanMappingModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByPlanLocations = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByPlanLocations", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"planIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByPlanLocations = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByPlanLocations",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"planIndex", "companyId"}, true);
        _finderPathCountByPlanLocations = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPlanLocations",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"planIndex", "companyId"}, false);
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
        entityCache.removeCache(LocationPlanMappingImpl.class.getName());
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
    private static final String _SQL_SELECT_LOCATIONPLANMAPPING = "SELECT locationPlanMapping FROM LocationPlanMapping locationPlanMapping";
    private static final String _SQL_SELECT_LOCATIONPLANMAPPING_WHERE = "SELECT locationPlanMapping FROM LocationPlanMapping locationPlanMapping WHERE ";
    private static final String _SQL_COUNT_LOCATIONPLANMAPPING = "SELECT COUNT(locationPlanMapping) FROM LocationPlanMapping locationPlanMapping";
    private static final String _SQL_COUNT_LOCATIONPLANMAPPING_WHERE = "SELECT COUNT(locationPlanMapping) FROM LocationPlanMapping locationPlanMapping WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "locationPlanMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No LocationPlanMapping exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No LocationPlanMapping exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(LocationPlanMappingPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class LocationPlanMappingModelArgumentsResolver implements ArgumentsResolver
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
            LocationPlanMappingModelImpl locationPlanMappingModelImpl = (LocationPlanMappingModelImpl) baseModel;
            long columnBitmask = locationPlanMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(locationPlanMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= locationPlanMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(locationPlanMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return LocationPlanMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return LocationPlanMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(LocationPlanMappingModelImpl locationPlanMappingModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = locationPlanMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = locationPlanMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}