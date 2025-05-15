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

import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsFeesException;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceOptionsFeesTable;
import com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesImpl;
import com.alepo.se.crm.pc.model.impl.ServiceOptionsFeesModelImpl;
import com.alepo.se.crm.pc.service.persistence.ServiceOptionsFeesPersistence;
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
 * The persistence implementation for the service options fees service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServiceOptionsFeesPersistence.class, BasePersistence.class})
public class ServiceOptionsFeesPersistenceImpl extends BasePersistenceImpl<ServiceOptionsFees> implements ServiceOptionsFeesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServiceOptionsFeesUtil</code> to access the service options fees persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServiceOptionsFeesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByServiceOption;
    private FinderPath _finderPathWithoutPaginationFindByServiceOption;
    private FinderPath _finderPathCountByServiceOption;


    /**
     * Returns all the service options feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId)
    {
        return findByServiceOption(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service options feeses where serviceOptionIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId, int start, int end)
    {
        return findByServiceOption(serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOption(Long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceOption;
                finderArgs = new Object[]{serviceOptionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceOption;
            finderArgs = new Object[]{serviceOptionIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceOptionsFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionsFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptionsFees serviceOptionsFees : list)
                {
                    if (!Objects.equals(serviceOptionIndex, serviceOptionsFees.getServiceOptionIndex())
                            || (companyId != serviceOptionsFees.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(companyId);
                list = (List<ServiceOptionsFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByServiceOption_First(Long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
        if (serviceOptionsFees != null)
        {
            return serviceOptionsFees;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionsFeesException(sb.toString());
    }


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByServiceOption_First(Long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        List<ServiceOptionsFees> list = findByServiceOption(serviceOptionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByServiceOption_Last(Long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
        if (serviceOptionsFees != null)
        {
            return serviceOptionsFees;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionsFeesException(sb.toString());
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByServiceOption_Last(Long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        int count = countByServiceOption(serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptionsFees> list = findByServiceOption(serviceOptionIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees[] findByServiceOption_PrevAndNext(long serviceOptionFeeIndex, Long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = findByPrimaryKey(serviceOptionFeeIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionsFees[] array = new ServiceOptionsFeesImpl[3];
            array[0] = getByServiceOption_PrevAndNext(session, serviceOptionsFees, serviceOptionIndex, companyId, orderByComparator, true);
            array[1] = serviceOptionsFees;
            array[2] = getByServiceOption_PrevAndNext(session, serviceOptionsFees, serviceOptionIndex, companyId, orderByComparator, false);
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


    protected ServiceOptionsFees getByServiceOption_PrevAndNext(Session session, ServiceOptionsFees serviceOptionsFees, Long serviceOptionIndex,
            long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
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
            sb.append(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceOptionIndex.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptionsFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptionsFees> list = query.list();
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
     * Removes all the service options feeses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceOption(Long serviceOptionIndex, long companyId)
    {
        for (ServiceOptionsFees serviceOptionsFees : findByServiceOption(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceOptionsFees);
        }
    }


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    @Override
    public int countByServiceOption(Long serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOption;
        Object[] finderArgs = new Object[]{serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex.longValue());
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

    private static final String _FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2 = "serviceOptionsFees.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTION_COMPANYID_2 = "serviceOptionsFees.companyId = ?";
    private FinderPath _finderPathFetchByServiceOptionAndFeeType;
    private FinderPath _finderPathCountByServiceOptionAndFeeType;


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceOptionsFeesException</code> if it could not be found.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId)
            throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex, companyId);
        if (serviceOptionsFees == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serviceOptionIndex=");
            sb.append(serviceOptionIndex);
            sb.append(", feeTypeIndex=");
            sb.append(feeTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceOptionsFeesException(sb.toString());
        }
        return serviceOptionsFees;
    }


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found. Uses the finder cache.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId)
    {
        return fetchByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex, companyId, true);
    }


    /**
     * Returns the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; or returns <code>null</code> if it could not be
     * found, optionally using the finder cache.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serviceOptionIndex, feeTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByServiceOptionAndFeeType, finderArgs);
        }
        if (result instanceof ServiceOptionsFees)
        {
            ServiceOptionsFees serviceOptionsFees = (ServiceOptionsFees) result;
            if (!Objects.equals(serviceOptionIndex, serviceOptionsFees.getServiceOptionIndex())
                    || (feeTypeIndex != serviceOptionsFees.getFeeTypeIndex()) || (companyId != serviceOptionsFees.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_FEETYPEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(feeTypeIndex);
                queryPos.add(companyId);
                List<ServiceOptionsFees> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByServiceOptionAndFeeType, finderArgs, list);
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
                                finderArgs = new Object[]{serviceOptionIndex, feeTypeIndex, companyId};
                            }
                            _log.warn("ServiceOptionsFeesPersistenceImpl.fetchByServiceOptionAndFeeType(Long, long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceOptionsFees serviceOptionsFees = list.get(0);
                    result = serviceOptionsFees;
                    cacheResult(serviceOptionsFees);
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
            return (ServiceOptionsFees) result;
        }
    }


    /**
     * Removes the service options fees where serviceOptionIndex = &#63; and feeTypeIndex
     * = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the service options fees that was removed
     */
    @Override
    public ServiceOptionsFees removeByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId)
            throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = findByServiceOptionAndFeeType(serviceOptionIndex, feeTypeIndex, companyId);
        return remove(serviceOptionsFees);
    }


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    @Override
    public int countByServiceOptionAndFeeType(Long serviceOptionIndex, long feeTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOptionAndFeeType;
        Object[] finderArgs = new Object[]{serviceOptionIndex, feeTypeIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_FEETYPEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(feeTypeIndex);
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

    private static final String _FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_SERVICEOPTIONINDEX_2 = "serviceOptionsFees.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_FEETYPEINDEX_2 = "serviceOptionsFees.feeTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONANDFEETYPE_COMPANYID_2 = "serviceOptionsFees.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceOptionAndFeeCategory;
    private FinderPath _finderPathWithoutPaginationFindByServiceOptionAndFeeCategory;
    private FinderPath _finderPathCountByServiceOptionAndFeeCategory;


    /**
     * Returns all the service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @return the matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId)
    {
        return findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service options feeses where serviceOptionIndex = &#63;
     * and feeCategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId, int start, int end)
    {
        return findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service options feeses where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId, int start, int end,
            OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceOptionAndFeeCategory;
                finderArgs = new Object[]{serviceOptionIndex, feeCategory, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceOptionAndFeeCategory;
            finderArgs = new Object[]{serviceOptionIndex, feeCategory, companyId, start, end, orderByComparator};
        }
        List<ServiceOptionsFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionsFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptionsFees serviceOptionsFees : list)
                {
                    if (!Objects.equals(serviceOptionIndex, serviceOptionsFees.getServiceOptionIndex())
                            || (feeCategory != serviceOptionsFees.getFeeCategory()) || (companyId != serviceOptionsFees.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_FEECATEGORY_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(feeCategory);
                queryPos.add(companyId);
                list = (List<ServiceOptionsFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByServiceOptionAndFeeCategory_First(Long serviceOptionIndex, int feeCategory, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByServiceOptionAndFeeCategory_First(serviceOptionIndex, feeCategory, companyId,
                orderByComparator);
        if (serviceOptionsFees != null)
        {
            return serviceOptionsFees;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", feeCategory=");
        sb.append(feeCategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionsFeesException(sb.toString());
    }


    /**
     * Returns the first service options fees in the ordered set where serviceOptionIndex
     * = &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByServiceOptionAndFeeCategory_First(Long serviceOptionIndex, int feeCategory, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        List<ServiceOptionsFees> list = findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByServiceOptionAndFeeCategory_Last(Long serviceOptionIndex, int feeCategory, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByServiceOptionAndFeeCategory_Last(serviceOptionIndex, feeCategory, companyId,
                orderByComparator);
        if (serviceOptionsFees != null)
        {
            return serviceOptionsFees;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", feeCategory=");
        sb.append(feeCategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionsFeesException(sb.toString());
    }


    /**
     * Returns the last service options fees in the ordered set where serviceOptionIndex =
     * &#63; and feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByServiceOptionAndFeeCategory_Last(Long serviceOptionIndex, int feeCategory, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        int count = countByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptionsFees> list = findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where serviceOptionIndex = &#63; and feeCategory = &#63;
     * and companyId = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees[] findByServiceOptionAndFeeCategory_PrevAndNext(long serviceOptionFeeIndex, Long serviceOptionIndex, int feeCategory,
            long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = findByPrimaryKey(serviceOptionFeeIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionsFees[] array = new ServiceOptionsFeesImpl[3];
            array[0] = getByServiceOptionAndFeeCategory_PrevAndNext(session, serviceOptionsFees, serviceOptionIndex, feeCategory, companyId,
                    orderByComparator, true);
            array[1] = serviceOptionsFees;
            array[2] = getByServiceOptionAndFeeCategory_PrevAndNext(session, serviceOptionsFees, serviceOptionIndex, feeCategory, companyId,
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


    protected ServiceOptionsFees getByServiceOptionAndFeeCategory_PrevAndNext(Session session, ServiceOptionsFees serviceOptionsFees,
            Long serviceOptionIndex, int feeCategory, long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_FEECATEGORY_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_COMPANYID_2);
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
            sb.append(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceOptionIndex.longValue());
        queryPos.add(feeCategory);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptionsFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptionsFees> list = query.list();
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
     * Removes all the service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId)
    {
        for (ServiceOptionsFees serviceOptionsFees : findByServiceOptionAndFeeCategory(serviceOptionIndex, feeCategory, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(serviceOptionsFees);
        }
    }


    /**
     * Returns the number of service options feeses where serviceOptionIndex = &#63; and
     * feeCategory = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeCategory the fee category
     * @param companyId the company ID
     * @return the number of matching service options feeses
     */
    @Override
    public int countByServiceOptionAndFeeCategory(Long serviceOptionIndex, int feeCategory, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOptionAndFeeCategory;
        Object[] finderArgs = new Object[]{serviceOptionIndex, feeCategory, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_FEECATEGORY_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex.longValue());
                queryPos.add(feeCategory);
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

    private static final String _FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_SERVICEOPTIONINDEX_2 = "serviceOptionsFees.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_FEECATEGORY_2 = "serviceOptionsFees.feeCategory = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONANDFEECATEGORY_COMPANYID_2 = "serviceOptionsFees.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the service options feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service options feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service options feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service options feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceOptionsFees> orderByComparator,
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
        List<ServiceOptionsFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionsFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptionsFees serviceOptionsFees : list)
                {
                    if (companyId != serviceOptionsFees.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServiceOptionsFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByCompanyId_First(long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator)
            throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByCompanyId_First(companyId, orderByComparator);
        if (serviceOptionsFees != null)
        {
            return serviceOptionsFees;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionsFeesException(sb.toString());
    }


    /**
     * Returns the first service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByCompanyId_First(long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        List<ServiceOptionsFees> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees
     * @throws NoSuchServiceOptionsFeesException if a matching service options fees could
     *             not be found
     */
    @Override
    public ServiceOptionsFees findByCompanyId_Last(long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator)
            throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByCompanyId_Last(companyId, orderByComparator);
        if (serviceOptionsFees != null)
        {
            return serviceOptionsFees;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionsFeesException(sb.toString());
    }


    /**
     * Returns the last service options fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service options fees, or <code>null</code> if a matching
     *         service options fees could not be found
     */
    @Override
    public ServiceOptionsFees fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptionsFees> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service options feeses before and after the current service options
     * fees in the ordered set where companyId = &#63;.
     *
     * @param serviceOptionFeeIndex the primary key of the current service options fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees[] findByCompanyId_PrevAndNext(long serviceOptionFeeIndex, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = findByPrimaryKey(serviceOptionFeeIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionsFees[] array = new ServiceOptionsFeesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, serviceOptionsFees, companyId, orderByComparator, true);
            array[1] = serviceOptionsFees;
            array[2] = getByCompanyId_PrevAndNext(session, serviceOptionsFees, companyId, orderByComparator, false);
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


    protected ServiceOptionsFees getByCompanyId_PrevAndNext(Session session, ServiceOptionsFees serviceOptionsFees, long companyId,
            OrderByComparator<ServiceOptionsFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONSFEES_WHERE);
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
            sb.append(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptionsFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptionsFees> list = query.list();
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
     * Removes all the service options feeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServiceOptionsFees serviceOptionsFees : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceOptionsFees);
        }
    }


    /**
     * Returns the number of service options feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service options feeses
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
            sb.append(_SQL_COUNT_SERVICEOPTIONSFEES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "serviceOptionsFees.companyId = ?";


    public ServiceOptionsFeesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceOptionFeeIndex", "ServiceOptionFeeIndex");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("feeTypeIndex", "FeeTypeIndex");
        dbColumnNames.put("feeType", "FeeType");
        dbColumnNames.put("feeAmount", "FeeAmount");
        dbColumnNames.put("referenceColumn", "ReferenceColumn");
        dbColumnNames.put("feeMultiplier", "FeeMultiplier");
        dbColumnNames.put("feeCategory", "FeeCategory");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServiceOptionsFees.class);
        setModelImplClass(ServiceOptionsFeesImpl.class);
        setModelPKClass(long.class);
        setTable(ServiceOptionsFeesTable.INSTANCE);
    }


    /**
     * Caches the service options fees in the entity cache if it is enabled.
     *
     * @param serviceOptionsFees the service options fees
     */
    @Override
    public void cacheResult(ServiceOptionsFees serviceOptionsFees)
    {
        entityCache.putResult(ServiceOptionsFeesImpl.class, serviceOptionsFees.getPrimaryKey(), serviceOptionsFees);
        finderCache.putResult(_finderPathFetchByServiceOptionAndFeeType,
                new Object[]{serviceOptionsFees.getServiceOptionIndex(), serviceOptionsFees.getFeeTypeIndex(), serviceOptionsFees.getCompanyId()},
                serviceOptionsFees);
    }


    /**
     * Caches the service options feeses in the entity cache if it is enabled.
     *
     * @param serviceOptionsFeeses the service options feeses
     */
    @Override
    public void cacheResult(List<ServiceOptionsFees> serviceOptionsFeeses)
    {
        for (ServiceOptionsFees serviceOptionsFees : serviceOptionsFeeses)
        {
            if (entityCache.getResult(ServiceOptionsFeesImpl.class, serviceOptionsFees.getPrimaryKey()) == null)
            {
                cacheResult(serviceOptionsFees);
            }
        }
    }


    /**
     * Clears the cache for all service options feeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServiceOptionsFeesImpl.class);
        finderCache.clearCache(ServiceOptionsFeesImpl.class);
    }


    /**
     * Clears the cache for the service options fees.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServiceOptionsFees serviceOptionsFees)
    {
        entityCache.removeResult(ServiceOptionsFeesImpl.class, serviceOptionsFees);
    }


    @Override
    public void clearCache(List<ServiceOptionsFees> serviceOptionsFeeses)
    {
        for (ServiceOptionsFees serviceOptionsFees : serviceOptionsFeeses)
        {
            entityCache.removeResult(ServiceOptionsFeesImpl.class, serviceOptionsFees);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServiceOptionsFeesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServiceOptionsFeesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ServiceOptionsFeesModelImpl serviceOptionsFeesModelImpl)
    {
        Object[] args = new Object[]{serviceOptionsFeesModelImpl.getServiceOptionIndex(), serviceOptionsFeesModelImpl.getFeeTypeIndex(),
                serviceOptionsFeesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByServiceOptionAndFeeType, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByServiceOptionAndFeeType, args, serviceOptionsFeesModelImpl);
    }


    /**
     * Creates a new service options fees with the primary key. Does not add the service
     * options fees to the database.
     *
     * @param serviceOptionFeeIndex the primary key for the new service options fees
     * @return the new service options fees
     */
    @Override
    public ServiceOptionsFees create(long serviceOptionFeeIndex)
    {
        ServiceOptionsFees serviceOptionsFees = new ServiceOptionsFeesImpl();
        serviceOptionsFees.setNew(true);
        serviceOptionsFees.setPrimaryKey(serviceOptionFeeIndex);
        serviceOptionsFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceOptionsFees;
    }


    /**
     * Removes the service options fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees that was removed
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees remove(long serviceOptionFeeIndex) throws NoSuchServiceOptionsFeesException
    {
        return remove((Serializable) serviceOptionFeeIndex);
    }


    /**
     * Removes the service options fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the service options fees
     * @return the service options fees that was removed
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees remove(Serializable primaryKey) throws NoSuchServiceOptionsFeesException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionsFees serviceOptionsFees = (ServiceOptionsFees) session.get(ServiceOptionsFeesImpl.class, primaryKey);
            if (serviceOptionsFees == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServiceOptionsFeesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serviceOptionsFees);
        }
        catch (NoSuchServiceOptionsFeesException noSuchEntityException)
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
    protected ServiceOptionsFees removeImpl(ServiceOptionsFees serviceOptionsFees)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serviceOptionsFees))
            {
                serviceOptionsFees = (ServiceOptionsFees) session.get(ServiceOptionsFeesImpl.class, serviceOptionsFees.getPrimaryKeyObj());
            }
            if (serviceOptionsFees != null)
            {
                session.delete(serviceOptionsFees);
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
        if (serviceOptionsFees != null)
        {
            clearCache(serviceOptionsFees);
        }
        return serviceOptionsFees;
    }


    @Override
    public ServiceOptionsFees updateImpl(ServiceOptionsFees serviceOptionsFees)
    {
        boolean isNew = serviceOptionsFees.isNew();
        if (!(serviceOptionsFees instanceof ServiceOptionsFeesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serviceOptionsFees.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serviceOptionsFees);
                throw new IllegalArgumentException("Implement ModelWrapper in serviceOptionsFees proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ServiceOptionsFees implementation " + serviceOptionsFees.getClass());
        }
        ServiceOptionsFeesModelImpl serviceOptionsFeesModelImpl = (ServiceOptionsFeesModelImpl) serviceOptionsFees;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serviceOptionsFees);
            }
            else
            {
                serviceOptionsFees = (ServiceOptionsFees) session.merge(serviceOptionsFees);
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
        entityCache.putResult(ServiceOptionsFeesImpl.class, serviceOptionsFeesModelImpl, false, true);
        cacheUniqueFindersCache(serviceOptionsFeesModelImpl);
        if (isNew)
        {
            serviceOptionsFees.setNew(false);
        }
        serviceOptionsFees.resetOriginalValues();
        return serviceOptionsFees;
    }


    /**
     * Returns the service options fees with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the service options fees
     * @return the service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees findByPrimaryKey(Serializable primaryKey) throws NoSuchServiceOptionsFeesException
    {
        ServiceOptionsFees serviceOptionsFees = fetchByPrimaryKey(primaryKey);
        if (serviceOptionsFees == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServiceOptionsFeesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serviceOptionsFees;
    }


    /**
     * Returns the service options fees with the primary key or throws a
     * <code>NoSuchServiceOptionsFeesException</code> if it could not be found.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees
     * @throws NoSuchServiceOptionsFeesException if a service options fees with the
     *             primary key could not be found
     */
    @Override
    public ServiceOptionsFees findByPrimaryKey(long serviceOptionFeeIndex) throws NoSuchServiceOptionsFeesException
    {
        return findByPrimaryKey((Serializable) serviceOptionFeeIndex);
    }


    /**
     * Returns the service options fees with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param serviceOptionFeeIndex the primary key of the service options fees
     * @return the service options fees, or <code>null</code> if a service options fees
     *         with the primary key could not be found
     */
    @Override
    public ServiceOptionsFees fetchByPrimaryKey(long serviceOptionFeeIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceOptionFeeIndex);
    }


    /**
     * Returns all the service options feeses.
     *
     * @return the service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @return the range of service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findAll(int start, int end, OrderByComparator<ServiceOptionsFees> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service options feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceOptionsFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service options feeses
     * @param end the upper bound of the range of service options feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service options feeses
     */
    @Override
    public List<ServiceOptionsFees> findAll(int start, int end, OrderByComparator<ServiceOptionsFees> orderByComparator, boolean useFinderCache)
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
        List<ServiceOptionsFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionsFees>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICEOPTIONSFEES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICEOPTIONSFEES;
                sql = sql.concat(ServiceOptionsFeesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServiceOptionsFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the service options feeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServiceOptionsFees serviceOptionsFees : findAll())
        {
            remove(serviceOptionsFees);
        }
    }


    /**
     * Returns the number of service options feeses.
     *
     * @return the number of service options feeses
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
                Query query = session.createQuery(_SQL_COUNT_SERVICEOPTIONSFEES);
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
        return "ServiceOptionFeeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICEOPTIONSFEES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServiceOptionsFeesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the service options fees persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ServiceOptionsFeesModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByServiceOption = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceOption", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ServiceOptionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByServiceOption",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ServiceOptionIndex", "companyId"}, true);
        _finderPathCountByServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOption",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"ServiceOptionIndex", "companyId"}, false);
        _finderPathFetchByServiceOptionAndFeeType = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByServiceOptionAndFeeType",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeTypeIndex", "companyId"}, true);
        _finderPathCountByServiceOptionAndFeeType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOptionAndFeeType",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeTypeIndex", "companyId"}, false);
        _finderPathWithPaginationFindByServiceOptionAndFeeCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceOptionAndFeeCategory", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeCategory", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceOptionAndFeeCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceOptionAndFeeCategory", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeCategory", "companyId"}, true);
        _finderPathCountByServiceOptionAndFeeCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByServiceOptionAndFeeCategory", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeCategory", "companyId"}, false);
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
        entityCache.removeCache(ServiceOptionsFeesImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVICEOPTIONSFEES = "SELECT serviceOptionsFees FROM ServiceOptionsFees serviceOptionsFees";
    private static final String _SQL_SELECT_SERVICEOPTIONSFEES_WHERE = "SELECT serviceOptionsFees FROM ServiceOptionsFees serviceOptionsFees WHERE ";
    private static final String _SQL_COUNT_SERVICEOPTIONSFEES = "SELECT COUNT(serviceOptionsFees) FROM ServiceOptionsFees serviceOptionsFees";
    private static final String _SQL_COUNT_SERVICEOPTIONSFEES_WHERE = "SELECT COUNT(serviceOptionsFees) FROM ServiceOptionsFees serviceOptionsFees WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serviceOptionsFees.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServiceOptionsFees exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServiceOptionsFees exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServiceOptionsFeesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceOptionFeeIndex", "serviceOptionIndex", "feeTypeIndex",
            "feeType", "feeAmount", "referenceColumn", "feeMultiplier", "feeCategory"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServiceOptionsFeesModelArgumentsResolver implements ArgumentsResolver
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
            ServiceOptionsFeesModelImpl serviceOptionsFeesModelImpl = (ServiceOptionsFeesModelImpl) baseModel;
            long columnBitmask = serviceOptionsFeesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serviceOptionsFeesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serviceOptionsFeesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serviceOptionsFeesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServiceOptionsFeesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServiceOptionsFeesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServiceOptionsFeesModelImpl serviceOptionsFeesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serviceOptionsFeesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serviceOptionsFeesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}