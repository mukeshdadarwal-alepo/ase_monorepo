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

import com.alepo.se.crm.pc.exception.NoSuchServiceAllowanceException;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceAllowanceTable;
import com.alepo.se.crm.pc.model.impl.ServiceAllowanceImpl;
import com.alepo.se.crm.pc.model.impl.ServiceAllowanceModelImpl;
import com.alepo.se.crm.pc.service.persistence.ServiceAllowancePersistence;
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
 * The persistence implementation for the service allowance service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServiceAllowancePersistence.class, BasePersistence.class})
public class ServiceAllowancePersistenceImpl extends BasePersistenceImpl<ServiceAllowance> implements ServiceAllowancePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServiceAllowanceUtil</code> to access the service allowance persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServiceAllowanceImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByServiceOptionIndex;
    private FinderPath _finderPathWithoutPaginationFindByServiceOptionIndex;
    private FinderPath _finderPathCountByServiceOptionIndex;


    /**
     * Returns all the service allowances where serviceOptionIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        return findByServiceOptionIndex(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service allowances where serviceOptionIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end)
    {
        return findByServiceOptionIndex(serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return findByServiceOptionIndex(serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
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
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionIndex(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceOptionIndex;
                finderArgs = new Object[]{serviceOptionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceOptionIndex;
            finderArgs = new Object[]{serviceOptionIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceAllowance> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceAllowance>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceAllowance serviceAllowance : list)
                {
                    if ((serviceOptionIndex != serviceAllowance.getServiceOptionIndex()) || (companyId != serviceAllowance.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEALLOWANCE_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
                queryPos.add(companyId);
                list = (List<ServiceAllowance>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    @Override
    public ServiceAllowance findByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByServiceOptionIndex_First(serviceOptionIndex, companyId, orderByComparator);
        if (serviceAllowance != null)
        {
            return serviceAllowance;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceAllowanceException(sb.toString());
    }


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    @Override
    public ServiceAllowance fetchByServiceOptionIndex_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        List<ServiceAllowance> list = findByServiceOptionIndex(serviceOptionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    @Override
    public ServiceAllowance findByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByServiceOptionIndex_Last(serviceOptionIndex, companyId, orderByComparator);
        if (serviceAllowance != null)
        {
            return serviceAllowance;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceAllowanceException(sb.toString());
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    @Override
    public ServiceAllowance fetchByServiceOptionIndex_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        int count = countByServiceOptionIndex(serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceAllowance> list = findByServiceOptionIndex(serviceOptionIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance[] findByServiceOptionIndex_PrevAndNext(long ServiceAllowanceIndex, long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = findByPrimaryKey(ServiceAllowanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceAllowance[] array = new ServiceAllowanceImpl[3];
            array[0] = getByServiceOptionIndex_PrevAndNext(session, serviceAllowance, serviceOptionIndex, companyId, orderByComparator, true);
            array[1] = serviceAllowance;
            array[2] = getByServiceOptionIndex_PrevAndNext(session, serviceAllowance, serviceOptionIndex, companyId, orderByComparator, false);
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


    protected ServiceAllowance getByServiceOptionIndex_PrevAndNext(Session session, ServiceAllowance serviceAllowance, long serviceOptionIndex,
            long companyId, OrderByComparator<ServiceAllowance> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEALLOWANCE_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONINDEX_COMPANYID_2);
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
            sb.append(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceOptionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceAllowance))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceAllowance> list = query.list();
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
     * Removes all the service allowances where serviceOptionIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        for (ServiceAllowance serviceAllowance : findByServiceOptionIndex(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceAllowance);
        }
    }


    /**
     * Returns the number of service allowances where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    @Override
    public int countByServiceOptionIndex(long serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOptionIndex;
        Object[] finderArgs = new Object[]{serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICEALLOWANCE_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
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

    private static final String _FINDER_COLUMN_SERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2 = "serviceAllowance.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONINDEX_COMPANYID_2 = "serviceAllowance.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceOptionAndBankType;
    private FinderPath _finderPathWithoutPaginationFindByServiceOptionAndBankType;
    private FinderPath _finderPathCountByServiceOptionAndBankType;


    /**
     * Returns all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId)
    {
        return findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start, int end)
    {
        return findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service allowances where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId, int start, int end,
            OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceOptionAndBankType;
                finderArgs = new Object[]{serviceOptionIndex, bankTypeIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceOptionAndBankType;
            finderArgs = new Object[]{serviceOptionIndex, bankTypeIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceAllowance> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceAllowance>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceAllowance serviceAllowance : list)
                {
                    if ((serviceOptionIndex != serviceAllowance.getServiceOptionIndex()) || (bankTypeIndex != serviceAllowance.getBankTypeIndex())
                            || (companyId != serviceAllowance.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEALLOWANCE_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
                queryPos.add(bankTypeIndex);
                queryPos.add(companyId);
                list = (List<ServiceAllowance>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    @Override
    public ServiceAllowance findByServiceOptionAndBankType_First(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByServiceOptionAndBankType_First(serviceOptionIndex, bankTypeIndex, companyId, orderByComparator);
        if (serviceAllowance != null)
        {
            return serviceAllowance;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceAllowanceException(sb.toString());
    }


    /**
     * Returns the first service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    @Override
    public ServiceAllowance fetchByServiceOptionAndBankType_First(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        List<ServiceAllowance> list = findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    @Override
    public ServiceAllowance findByServiceOptionAndBankType_Last(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByServiceOptionAndBankType_Last(serviceOptionIndex, bankTypeIndex, companyId, orderByComparator);
        if (serviceAllowance != null)
        {
            return serviceAllowance;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceAllowanceException(sb.toString());
    }


    /**
     * Returns the last service allowance in the ordered set where serviceOptionIndex =
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    @Override
    public ServiceAllowance fetchByServiceOptionAndBankType_Last(long serviceOptionIndex, long bankTypeIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator)
    {
        int count = countByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceAllowance> list = findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where serviceOptionIndex = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance[] findByServiceOptionAndBankType_PrevAndNext(long ServiceAllowanceIndex, long serviceOptionIndex, long bankTypeIndex,
            long companyId, OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = findByPrimaryKey(ServiceAllowanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceAllowance[] array = new ServiceAllowanceImpl[3];
            array[0] = getByServiceOptionAndBankType_PrevAndNext(session, serviceAllowance, serviceOptionIndex, bankTypeIndex, companyId,
                    orderByComparator, true);
            array[1] = serviceAllowance;
            array[2] = getByServiceOptionAndBankType_PrevAndNext(session, serviceAllowance, serviceOptionIndex, bankTypeIndex, companyId,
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


    protected ServiceAllowance getByServiceOptionAndBankType_PrevAndNext(Session session, ServiceAllowance serviceAllowance, long serviceOptionIndex,
            long bankTypeIndex, long companyId, OrderByComparator<ServiceAllowance> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEALLOWANCE_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_BANKTYPEINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_COMPANYID_2);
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
            sb.append(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceOptionIndex);
        queryPos.add(bankTypeIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceAllowance))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceAllowance> list = query.list();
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
     * Removes all the service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId)
    {
        for (ServiceAllowance serviceAllowance : findByServiceOptionAndBankType(serviceOptionIndex, bankTypeIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(serviceAllowance);
        }
    }


    /**
     * Returns the number of service allowances where serviceOptionIndex = &#63; and
     * bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching service allowances
     */
    @Override
    public int countByServiceOptionAndBankType(long serviceOptionIndex, long bankTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOptionAndBankType;
        Object[] finderArgs = new Object[]{serviceOptionIndex, bankTypeIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICEALLOWANCE_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
                queryPos.add(bankTypeIndex);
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

    private static final String _FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_SERVICEOPTIONINDEX_2 = "serviceAllowance.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_BANKTYPEINDEX_2 = "serviceAllowance.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTIONANDBANKTYPE_COMPANYID_2 = "serviceAllowance.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the service allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service allowances where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service allowances
     */
    @Override
    public List<ServiceAllowance> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceAllowance> orderByComparator,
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
        List<ServiceAllowance> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceAllowance>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceAllowance serviceAllowance : list)
                {
                    if (companyId != serviceAllowance.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICEALLOWANCE_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServiceAllowance>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    @Override
    public ServiceAllowance findByCompanyId_First(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
            throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByCompanyId_First(companyId, orderByComparator);
        if (serviceAllowance != null)
        {
            return serviceAllowance;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceAllowanceException(sb.toString());
    }


    /**
     * Returns the first service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    @Override
    public ServiceAllowance fetchByCompanyId_First(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        List<ServiceAllowance> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance
     * @throws NoSuchServiceAllowanceException if a matching service allowance could not
     *             be found
     */
    @Override
    public ServiceAllowance findByCompanyId_Last(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
            throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByCompanyId_Last(companyId, orderByComparator);
        if (serviceAllowance != null)
        {
            return serviceAllowance;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceAllowanceException(sb.toString());
    }


    /**
     * Returns the last service allowance in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service allowance, or <code>null</code> if a matching
     *         service allowance could not be found
     */
    @Override
    public ServiceAllowance fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceAllowance> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service allowances before and after the current service allowance in
     * the ordered set where companyId = &#63;.
     *
     * @param ServiceAllowanceIndex the primary key of the current service allowance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance[] findByCompanyId_PrevAndNext(long ServiceAllowanceIndex, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = findByPrimaryKey(ServiceAllowanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceAllowance[] array = new ServiceAllowanceImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, serviceAllowance, companyId, orderByComparator, true);
            array[1] = serviceAllowance;
            array[2] = getByCompanyId_PrevAndNext(session, serviceAllowance, companyId, orderByComparator, false);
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


    protected ServiceAllowance getByCompanyId_PrevAndNext(Session session, ServiceAllowance serviceAllowance, long companyId,
            OrderByComparator<ServiceAllowance> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEALLOWANCE_WHERE);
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
            sb.append(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceAllowance))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceAllowance> list = query.list();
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
     * Removes all the service allowances where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServiceAllowance serviceAllowance : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceAllowance);
        }
    }


    /**
     * Returns the number of service allowances where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service allowances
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
            sb.append(_SQL_COUNT_SERVICEALLOWANCE_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "serviceAllowance.companyId = ?";


    public ServiceAllowancePersistenceImpl()
    {
        setModelClass(ServiceAllowance.class);
        setModelImplClass(ServiceAllowanceImpl.class);
        setModelPKClass(long.class);
        setTable(ServiceAllowanceTable.INSTANCE);
    }


    /**
     * Caches the service allowance in the entity cache if it is enabled.
     *
     * @param serviceAllowance the service allowance
     */
    @Override
    public void cacheResult(ServiceAllowance serviceAllowance)
    {
        entityCache.putResult(ServiceAllowanceImpl.class, serviceAllowance.getPrimaryKey(), serviceAllowance);
    }


    /**
     * Caches the service allowances in the entity cache if it is enabled.
     *
     * @param serviceAllowances the service allowances
     */
    @Override
    public void cacheResult(List<ServiceAllowance> serviceAllowances)
    {
        for (ServiceAllowance serviceAllowance : serviceAllowances)
        {
            if (entityCache.getResult(ServiceAllowanceImpl.class, serviceAllowance.getPrimaryKey()) == null)
            {
                cacheResult(serviceAllowance);
            }
        }
    }


    /**
     * Clears the cache for all service allowances.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServiceAllowanceImpl.class);
        finderCache.clearCache(ServiceAllowanceImpl.class);
    }


    /**
     * Clears the cache for the service allowance.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServiceAllowance serviceAllowance)
    {
        entityCache.removeResult(ServiceAllowanceImpl.class, serviceAllowance);
    }


    @Override
    public void clearCache(List<ServiceAllowance> serviceAllowances)
    {
        for (ServiceAllowance serviceAllowance : serviceAllowances)
        {
            entityCache.removeResult(ServiceAllowanceImpl.class, serviceAllowance);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServiceAllowanceImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServiceAllowanceImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new service allowance with the primary key. Does not add the service
     * allowance to the database.
     *
     * @param ServiceAllowanceIndex the primary key for the new service allowance
     * @return the new service allowance
     */
    @Override
    public ServiceAllowance create(long ServiceAllowanceIndex)
    {
        ServiceAllowance serviceAllowance = new ServiceAllowanceImpl();
        serviceAllowance.setNew(true);
        serviceAllowance.setPrimaryKey(ServiceAllowanceIndex);
        serviceAllowance.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceAllowance;
    }


    /**
     * Removes the service allowance with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance that was removed
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance remove(long ServiceAllowanceIndex) throws NoSuchServiceAllowanceException
    {
        return remove((Serializable) ServiceAllowanceIndex);
    }


    /**
     * Removes the service allowance with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the service allowance
     * @return the service allowance that was removed
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance remove(Serializable primaryKey) throws NoSuchServiceAllowanceException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServiceAllowance serviceAllowance = (ServiceAllowance) session.get(ServiceAllowanceImpl.class, primaryKey);
            if (serviceAllowance == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServiceAllowanceException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serviceAllowance);
        }
        catch (NoSuchServiceAllowanceException noSuchEntityException)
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
    protected ServiceAllowance removeImpl(ServiceAllowance serviceAllowance)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serviceAllowance))
            {
                serviceAllowance = (ServiceAllowance) session.get(ServiceAllowanceImpl.class, serviceAllowance.getPrimaryKeyObj());
            }
            if (serviceAllowance != null)
            {
                session.delete(serviceAllowance);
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
        if (serviceAllowance != null)
        {
            clearCache(serviceAllowance);
        }
        return serviceAllowance;
    }


    @Override
    public ServiceAllowance updateImpl(ServiceAllowance serviceAllowance)
    {
        boolean isNew = serviceAllowance.isNew();
        if (!(serviceAllowance instanceof ServiceAllowanceModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serviceAllowance.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serviceAllowance);
                throw new IllegalArgumentException("Implement ModelWrapper in serviceAllowance proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ServiceAllowance implementation " + serviceAllowance.getClass());
        }
        ServiceAllowanceModelImpl serviceAllowanceModelImpl = (ServiceAllowanceModelImpl) serviceAllowance;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serviceAllowance);
            }
            else
            {
                serviceAllowance = (ServiceAllowance) session.merge(serviceAllowance);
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
        entityCache.putResult(ServiceAllowanceImpl.class, serviceAllowanceModelImpl, false, true);
        if (isNew)
        {
            serviceAllowance.setNew(false);
        }
        serviceAllowance.resetOriginalValues();
        return serviceAllowance;
    }


    /**
     * Returns the service allowance with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the service allowance
     * @return the service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance findByPrimaryKey(Serializable primaryKey) throws NoSuchServiceAllowanceException
    {
        ServiceAllowance serviceAllowance = fetchByPrimaryKey(primaryKey);
        if (serviceAllowance == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServiceAllowanceException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serviceAllowance;
    }


    /**
     * Returns the service allowance with the primary key or throws a
     * <code>NoSuchServiceAllowanceException</code> if it could not be found.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance
     * @throws NoSuchServiceAllowanceException if a service allowance with the primary key
     *             could not be found
     */
    @Override
    public ServiceAllowance findByPrimaryKey(long ServiceAllowanceIndex) throws NoSuchServiceAllowanceException
    {
        return findByPrimaryKey((Serializable) ServiceAllowanceIndex);
    }


    /**
     * Returns the service allowance with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param ServiceAllowanceIndex the primary key of the service allowance
     * @return the service allowance, or <code>null</code> if a service allowance with the
     *         primary key could not be found
     */
    @Override
    public ServiceAllowance fetchByPrimaryKey(long ServiceAllowanceIndex)
    {
        return fetchByPrimaryKey((Serializable) ServiceAllowanceIndex);
    }


    /**
     * Returns all the service allowances.
     *
     * @return the service allowances
     */
    @Override
    public List<ServiceAllowance> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @return the range of service allowances
     */
    @Override
    public List<ServiceAllowance> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service allowances
     */
    @Override
    public List<ServiceAllowance> findAll(int start, int end, OrderByComparator<ServiceAllowance> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service allowances.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceAllowanceModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service allowances
     * @param end the upper bound of the range of service allowances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service allowances
     */
    @Override
    public List<ServiceAllowance> findAll(int start, int end, OrderByComparator<ServiceAllowance> orderByComparator, boolean useFinderCache)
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
        List<ServiceAllowance> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceAllowance>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICEALLOWANCE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICEALLOWANCE;
                sql = sql.concat(ServiceAllowanceModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServiceAllowance>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the service allowances from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServiceAllowance serviceAllowance : findAll())
        {
            remove(serviceAllowance);
        }
    }


    /**
     * Returns the number of service allowances.
     *
     * @return the number of service allowances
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
                Query query = session.createQuery(_SQL_COUNT_SERVICEALLOWANCE);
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
        return "ServiceAllowanceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICEALLOWANCE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServiceAllowanceModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the service allowance persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ServiceAllowanceModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByServiceOptionIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceOptionIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceOptionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByServiceOptionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"serviceOptionIndex", "companyId"}, true);
        _finderPathCountByServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOptionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"serviceOptionIndex", "companyId"}, false);
        _finderPathWithPaginationFindByServiceOptionAndBankType = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceOptionAndBankType", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceOptionIndex", "bankTypeIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceOptionAndBankType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceOptionAndBankType", new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"serviceOptionIndex", "bankTypeIndex", "companyId"}, true);
        _finderPathCountByServiceOptionAndBankType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceOptionAndBankType",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"serviceOptionIndex", "bankTypeIndex", "companyId"}, false);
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
        entityCache.removeCache(ServiceAllowanceImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVICEALLOWANCE = "SELECT serviceAllowance FROM ServiceAllowance serviceAllowance";
    private static final String _SQL_SELECT_SERVICEALLOWANCE_WHERE = "SELECT serviceAllowance FROM ServiceAllowance serviceAllowance WHERE ";
    private static final String _SQL_COUNT_SERVICEALLOWANCE = "SELECT COUNT(serviceAllowance) FROM ServiceAllowance serviceAllowance";
    private static final String _SQL_COUNT_SERVICEALLOWANCE_WHERE = "SELECT COUNT(serviceAllowance) FROM ServiceAllowance serviceAllowance WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serviceAllowance.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServiceAllowance exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServiceAllowance exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServiceAllowancePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServiceAllowanceModelArgumentsResolver implements ArgumentsResolver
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
            ServiceAllowanceModelImpl serviceAllowanceModelImpl = (ServiceAllowanceModelImpl) baseModel;
            long columnBitmask = serviceAllowanceModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serviceAllowanceModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serviceAllowanceModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serviceAllowanceModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServiceAllowanceImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServiceAllowanceTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServiceAllowanceModelImpl serviceAllowanceModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serviceAllowanceModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serviceAllowanceModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}