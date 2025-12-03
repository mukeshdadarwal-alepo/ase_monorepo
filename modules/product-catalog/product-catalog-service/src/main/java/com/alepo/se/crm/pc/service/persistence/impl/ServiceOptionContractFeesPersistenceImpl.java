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

import com.alepo.se.crm.pc.exception.NoSuchServiceOptionContractFeesException;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptionContractFeesTable;
import com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesImpl;
import com.alepo.se.crm.pc.model.impl.ServiceOptionContractFeesModelImpl;
import com.alepo.se.crm.pc.service.persistence.ServiceOptionContractFeesPersistence;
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
 * The persistence implementation for the service option contract fees service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServiceOptionContractFeesPersistence.class, BasePersistence.class})
public class ServiceOptionContractFeesPersistenceImpl extends BasePersistenceImpl<ServiceOptionContractFees>
        implements
            ServiceOptionContractFeesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServiceOptionContractFeesUtil</code> to access the service option contract
     * fees persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServiceOptionContractFeesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByServiceOption;
    private FinderPath _finderPathWithoutPaginationFindByServiceOption;
    private FinderPath _finderPathCountByServiceOption;


    /**
     * Returns all the service option contract feeses where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId)
    {
        return findByServiceOption(serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service option contract feeses where serviceOptionIndex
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end)
    {
        return findByServiceOption(serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return findByServiceOption(serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByServiceOption(long serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache)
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
        List<ServiceOptionContractFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionContractFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptionContractFees serviceOptionContractFees : list)
                {
                    if ((serviceOptionIndex != serviceOptionContractFees.getServiceOptionIndex())
                            || (companyId != serviceOptionContractFees.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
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
                list = (List<ServiceOptionContractFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees findByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByServiceOption_First(serviceOptionIndex, companyId, orderByComparator);
        if (serviceOptionContractFees != null)
        {
            return serviceOptionContractFees;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionContractFeesException(sb.toString());
    }


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByServiceOption_First(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        List<ServiceOptionContractFees> list = findByServiceOption(serviceOptionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees findByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByServiceOption_Last(serviceOptionIndex, companyId, orderByComparator);
        if (serviceOptionContractFees != null)
        {
            return serviceOptionContractFees;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionContractFeesException(sb.toString());
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByServiceOption_Last(long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        int count = countByServiceOption(serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptionContractFees> list = findByServiceOption(serviceOptionIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees[] findByServiceOption_PrevAndNext(long serviceOptionContractFeeIndex, long serviceOptionIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = findByPrimaryKey(serviceOptionContractFeeIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionContractFees[] array = new ServiceOptionContractFeesImpl[3];
            array[0] = getByServiceOption_PrevAndNext(session, serviceOptionContractFees, serviceOptionIndex, companyId, orderByComparator, true);
            array[1] = serviceOptionContractFees;
            array[2] = getByServiceOption_PrevAndNext(session, serviceOptionContractFees, serviceOptionIndex, companyId, orderByComparator, false);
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


    protected ServiceOptionContractFees getByServiceOption_PrevAndNext(Session session, ServiceOptionContractFees serviceOptionContractFees,
            long serviceOptionIndex, long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE);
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
            sb.append(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptionContractFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptionContractFees> list = query.list();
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
     * Removes all the service option contract feeses where serviceOptionIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceOption(long serviceOptionIndex, long companyId)
    {
        for (ServiceOptionContractFees serviceOptionContractFees : findByServiceOption(serviceOptionIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(serviceOptionContractFees);
        }
    }


    /**
     * Returns the number of service option contract feeses where serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    @Override
    public int countByServiceOption(long serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceOption;
        Object[] finderArgs = new Object[]{serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICEOPTIONCONTRACTFEES_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEOPTION_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_SERVICEOPTION_SERVICEOPTIONINDEX_2 = "serviceOptionContractFees.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEOPTION_COMPANYID_2 = "serviceOptionContractFees.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByContractSpecificFee;
    private FinderPath _finderPathWithoutPaginationFindByContractSpecificFee;
    private FinderPath _finderPathCountByContractSpecificFee;


    /**
     * Returns all the service option contract feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId)
    {
        return findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service option contract feeses where serviceOptionIndex
     * = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            int start, int end)
    {
        return findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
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
     * include the default ORDER BY logic from
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByContractSpecificFee;
                finderArgs = new Object[]{serviceOptionIndex, feeTypeIndex, contractIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByContractSpecificFee;
            finderArgs = new Object[]{serviceOptionIndex, feeTypeIndex, contractIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceOptionContractFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionContractFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptionContractFees serviceOptionContractFees : list)
                {
                    if ((serviceOptionIndex != serviceOptionContractFees.getServiceOptionIndex())
                            || (feeTypeIndex != serviceOptionContractFees.getFeeTypeIndex())
                            || (contractIndex != serviceOptionContractFees.getContractIndex())
                            || (companyId != serviceOptionContractFees.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_FEETYPEINDEX_2);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_CONTRACTINDEX_2);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
                queryPos.add(feeTypeIndex);
                queryPos.add(contractIndex);
                queryPos.add(companyId);
                list = (List<ServiceOptionContractFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees findByContractSpecificFee_First(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByContractSpecificFee_First(serviceOptionIndex, feeTypeIndex, contractIndex,
                companyId, orderByComparator);
        if (serviceOptionContractFees != null)
        {
            return serviceOptionContractFees;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", feeTypeIndex=");
        sb.append(feeTypeIndex);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionContractFeesException(sb.toString());
    }


    /**
     * Returns the first service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByContractSpecificFee_First(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        List<ServiceOptionContractFees> list = findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees findByContractSpecificFee_Last(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByContractSpecificFee_Last(serviceOptionIndex, feeTypeIndex, contractIndex,
                companyId, orderByComparator);
        if (serviceOptionContractFees != null)
        {
            return serviceOptionContractFees;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", feeTypeIndex=");
        sb.append(feeTypeIndex);
        sb.append(", contractIndex=");
        sb.append(contractIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionContractFeesException(sb.toString());
    }


    /**
     * Returns the last service option contract fees in the ordered set where
     * serviceOptionIndex = &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByContractSpecificFee_Last(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        int count = countByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptionContractFees> list = findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees[] findByContractSpecificFee_PrevAndNext(long serviceOptionContractFeeIndex, long serviceOptionIndex,
            long feeTypeIndex, long contractIndex, long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = findByPrimaryKey(serviceOptionContractFeeIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionContractFees[] array = new ServiceOptionContractFeesImpl[3];
            array[0] = getByContractSpecificFee_PrevAndNext(session, serviceOptionContractFees, serviceOptionIndex, feeTypeIndex, contractIndex,
                    companyId, orderByComparator, true);
            array[1] = serviceOptionContractFees;
            array[2] = getByContractSpecificFee_PrevAndNext(session, serviceOptionContractFees, serviceOptionIndex, feeTypeIndex, contractIndex,
                    companyId, orderByComparator, false);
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


    protected ServiceOptionContractFees getByContractSpecificFee_PrevAndNext(Session session, ServiceOptionContractFees serviceOptionContractFees,
            long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE);
        sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_FEETYPEINDEX_2);
        sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_CONTRACTINDEX_2);
        sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_COMPANYID_2);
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
            sb.append(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceOptionIndex);
        queryPos.add(feeTypeIndex);
        queryPos.add(contractIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptionContractFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptionContractFees> list = query.list();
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
     * Removes all the service option contract feeses where serviceOptionIndex = &#63; and
     * feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     */
    @Override
    public void removeByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId)
    {
        for (ServiceOptionContractFees serviceOptionContractFees : findByContractSpecificFee(serviceOptionIndex, feeTypeIndex, contractIndex,
                companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceOptionContractFees);
        }
    }


    /**
     * Returns the number of service option contract feeses where serviceOptionIndex =
     * &#63; and feeTypeIndex = &#63; and contractIndex = &#63; and companyId = &#63;.
     *
     * @param serviceOptionIndex the service option index
     * @param feeTypeIndex the fee type index
     * @param contractIndex the contract index
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
     */
    @Override
    public int countByContractSpecificFee(long serviceOptionIndex, long feeTypeIndex, long contractIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByContractSpecificFee;
        Object[] finderArgs = new Object[]{serviceOptionIndex, feeTypeIndex, contractIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICEOPTIONCONTRACTFEES_WHERE);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_FEETYPEINDEX_2);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_CONTRACTINDEX_2);
            sb.append(_FINDER_COLUMN_CONTRACTSPECIFICFEE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceOptionIndex);
                queryPos.add(feeTypeIndex);
                queryPos.add(contractIndex);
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

    private static final String _FINDER_COLUMN_CONTRACTSPECIFICFEE_SERVICEOPTIONINDEX_2 = "serviceOptionContractFees.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_CONTRACTSPECIFICFEE_FEETYPEINDEX_2 = "serviceOptionContractFees.feeTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_CONTRACTSPECIFICFEE_CONTRACTINDEX_2 = "serviceOptionContractFees.contractIndex = ? AND ";
    private static final String _FINDER_COLUMN_CONTRACTSPECIFICFEE_COMPANYID_2 = "serviceOptionContractFees.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the service option contract feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service option contract feeses where companyId = &#63;.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where companyId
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service option contract feeses where companyId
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean useFinderCache)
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
        List<ServiceOptionContractFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionContractFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceOptionContractFees serviceOptionContractFees : list)
                {
                    if (companyId != serviceOptionContractFees.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServiceOptionContractFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees findByCompanyId_First(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByCompanyId_First(companyId, orderByComparator);
        if (serviceOptionContractFees != null)
        {
            return serviceOptionContractFees;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionContractFeesException(sb.toString());
    }


    /**
     * Returns the first service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByCompanyId_First(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        List<ServiceOptionContractFees> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a matching service option
     *             contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees findByCompanyId_Last(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
            throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByCompanyId_Last(companyId, orderByComparator);
        if (serviceOptionContractFees != null)
        {
            return serviceOptionContractFees;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceOptionContractFeesException(sb.toString());
    }


    /**
     * Returns the last service option contract fees in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service option contract fees, or <code>null</code> if a
     *         matching service option contract fees could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceOptionContractFees> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service option contract feeses before and after the current service
     * option contract fees in the ordered set where companyId = &#63;.
     *
     * @param serviceOptionContractFeeIndex the primary key of the current service option
     *            contract fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees[] findByCompanyId_PrevAndNext(long serviceOptionContractFeeIndex, long companyId,
            OrderByComparator<ServiceOptionContractFees> orderByComparator) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = findByPrimaryKey(serviceOptionContractFeeIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionContractFees[] array = new ServiceOptionContractFeesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, serviceOptionContractFees, companyId, orderByComparator, true);
            array[1] = serviceOptionContractFees;
            array[2] = getByCompanyId_PrevAndNext(session, serviceOptionContractFees, companyId, orderByComparator, false);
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


    protected ServiceOptionContractFees getByCompanyId_PrevAndNext(Session session, ServiceOptionContractFees serviceOptionContractFees,
            long companyId, OrderByComparator<ServiceOptionContractFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE);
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
            sb.append(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceOptionContractFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceOptionContractFees> list = query.list();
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
     * Removes all the service option contract feeses where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServiceOptionContractFees serviceOptionContractFees : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceOptionContractFees);
        }
    }


    /**
     * Returns the number of service option contract feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service option contract feeses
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
            sb.append(_SQL_COUNT_SERVICEOPTIONCONTRACTFEES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "serviceOptionContractFees.companyId = ?";


    public ServiceOptionContractFeesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceOptionContractFeeIndex", "ServiceOptionContractFeeIndex");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("contractIndex", "ContractIndex");
        dbColumnNames.put("feeTypeIndex", "FeeTypeIndex");
        dbColumnNames.put("feeAmount", "FeeAmount");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServiceOptionContractFees.class);
        setModelImplClass(ServiceOptionContractFeesImpl.class);
        setModelPKClass(long.class);
        setTable(ServiceOptionContractFeesTable.INSTANCE);
    }


    /**
     * Caches the service option contract fees in the entity cache if it is enabled.
     *
     * @param serviceOptionContractFees the service option contract fees
     */
    @Override
    public void cacheResult(ServiceOptionContractFees serviceOptionContractFees)
    {
        entityCache.putResult(ServiceOptionContractFeesImpl.class, serviceOptionContractFees.getPrimaryKey(), serviceOptionContractFees);
    }


    /**
     * Caches the service option contract feeses in the entity cache if it is enabled.
     *
     * @param serviceOptionContractFeeses the service option contract feeses
     */
    @Override
    public void cacheResult(List<ServiceOptionContractFees> serviceOptionContractFeeses)
    {
        for (ServiceOptionContractFees serviceOptionContractFees : serviceOptionContractFeeses)
        {
            if (entityCache.getResult(ServiceOptionContractFeesImpl.class, serviceOptionContractFees.getPrimaryKey()) == null)
            {
                cacheResult(serviceOptionContractFees);
            }
        }
    }


    /**
     * Clears the cache for all service option contract feeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServiceOptionContractFeesImpl.class);
        finderCache.clearCache(ServiceOptionContractFeesImpl.class);
    }


    /**
     * Clears the cache for the service option contract fees.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServiceOptionContractFees serviceOptionContractFees)
    {
        entityCache.removeResult(ServiceOptionContractFeesImpl.class, serviceOptionContractFees);
    }


    @Override
    public void clearCache(List<ServiceOptionContractFees> serviceOptionContractFeeses)
    {
        for (ServiceOptionContractFees serviceOptionContractFees : serviceOptionContractFeeses)
        {
            entityCache.removeResult(ServiceOptionContractFeesImpl.class, serviceOptionContractFees);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServiceOptionContractFeesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServiceOptionContractFeesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new service option contract fees with the primary key. Does not add the
     * service option contract fees to the database.
     *
     * @param serviceOptionContractFeeIndex the primary key for the new service option
     *            contract fees
     * @return the new service option contract fees
     */
    @Override
    public ServiceOptionContractFees create(long serviceOptionContractFeeIndex)
    {
        ServiceOptionContractFees serviceOptionContractFees = new ServiceOptionContractFeesImpl();
        serviceOptionContractFees.setNew(true);
        serviceOptionContractFees.setPrimaryKey(serviceOptionContractFeeIndex);
        serviceOptionContractFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceOptionContractFees;
    }


    /**
     * Removes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees that was removed
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees remove(long serviceOptionContractFeeIndex) throws NoSuchServiceOptionContractFeesException
    {
        return remove((Serializable) serviceOptionContractFeeIndex);
    }


    /**
     * Removes the service option contract fees with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the service option contract fees
     * @return the service option contract fees that was removed
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees remove(Serializable primaryKey) throws NoSuchServiceOptionContractFeesException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServiceOptionContractFees serviceOptionContractFees = (ServiceOptionContractFees) session.get(ServiceOptionContractFeesImpl.class,
                    primaryKey);
            if (serviceOptionContractFees == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServiceOptionContractFeesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serviceOptionContractFees);
        }
        catch (NoSuchServiceOptionContractFeesException noSuchEntityException)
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
    protected ServiceOptionContractFees removeImpl(ServiceOptionContractFees serviceOptionContractFees)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serviceOptionContractFees))
            {
                serviceOptionContractFees = (ServiceOptionContractFees) session.get(ServiceOptionContractFeesImpl.class,
                        serviceOptionContractFees.getPrimaryKeyObj());
            }
            if (serviceOptionContractFees != null)
            {
                session.delete(serviceOptionContractFees);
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
        if (serviceOptionContractFees != null)
        {
            clearCache(serviceOptionContractFees);
        }
        return serviceOptionContractFees;
    }


    @Override
    public ServiceOptionContractFees updateImpl(ServiceOptionContractFees serviceOptionContractFees)
    {
        boolean isNew = serviceOptionContractFees.isNew();
        if (!(serviceOptionContractFees instanceof ServiceOptionContractFeesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serviceOptionContractFees.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serviceOptionContractFees);
                throw new IllegalArgumentException("Implement ModelWrapper in serviceOptionContractFees proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ServiceOptionContractFees implementation " + serviceOptionContractFees.getClass());
        }
        ServiceOptionContractFeesModelImpl serviceOptionContractFeesModelImpl = (ServiceOptionContractFeesModelImpl) serviceOptionContractFees;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serviceOptionContractFees);
            }
            else
            {
                serviceOptionContractFees = (ServiceOptionContractFees) session.merge(serviceOptionContractFees);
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
        entityCache.putResult(ServiceOptionContractFeesImpl.class, serviceOptionContractFeesModelImpl, false, true);
        if (isNew)
        {
            serviceOptionContractFees.setNew(false);
        }
        serviceOptionContractFees.resetOriginalValues();
        return serviceOptionContractFees;
    }


    /**
     * Returns the service option contract fees with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the service option contract fees
     * @return the service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees findByPrimaryKey(Serializable primaryKey) throws NoSuchServiceOptionContractFeesException
    {
        ServiceOptionContractFees serviceOptionContractFees = fetchByPrimaryKey(primaryKey);
        if (serviceOptionContractFees == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServiceOptionContractFeesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serviceOptionContractFees;
    }


    /**
     * Returns the service option contract fees with the primary key or throws a
     * <code>NoSuchServiceOptionContractFeesException</code> if it could not be found.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees
     * @throws NoSuchServiceOptionContractFeesException if a service option contract fees
     *             with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees findByPrimaryKey(long serviceOptionContractFeeIndex) throws NoSuchServiceOptionContractFeesException
    {
        return findByPrimaryKey((Serializable) serviceOptionContractFeeIndex);
    }


    /**
     * Returns the service option contract fees with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceOptionContractFeeIndex the primary key of the service option contract
     *            fees
     * @return the service option contract fees, or <code>null</code> if a service option
     *         contract fees with the primary key could not be found
     */
    @Override
    public ServiceOptionContractFees fetchByPrimaryKey(long serviceOptionContractFeeIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceOptionContractFeeIndex);
    }


    /**
     * Returns all the service option contract feeses.
     *
     * @return the service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service option contract feeses.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @return the range of service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the service option contract feeses.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findAll(int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service option contract feeses.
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
     * <code>ServiceOptionContractFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service option contract feeses
     * @param end the upper bound of the range of service option contract feeses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service option contract feeses
     */
    @Override
    public List<ServiceOptionContractFees> findAll(int start, int end, OrderByComparator<ServiceOptionContractFees> orderByComparator,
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
        List<ServiceOptionContractFees> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceOptionContractFees>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICEOPTIONCONTRACTFEES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICEOPTIONCONTRACTFEES;
                sql = sql.concat(ServiceOptionContractFeesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServiceOptionContractFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the service option contract feeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServiceOptionContractFees serviceOptionContractFees : findAll())
        {
            remove(serviceOptionContractFees);
        }
    }


    /**
     * Returns the number of service option contract feeses.
     *
     * @return the number of service option contract feeses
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
                Query query = session.createQuery(_SQL_COUNT_SERVICEOPTIONCONTRACTFEES);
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
        return "ServiceOptionContractFeeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICEOPTIONCONTRACTFEES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServiceOptionContractFeesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the service option contract fees persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ServiceOptionContractFeesModelArgumentsResolver(), new HashMapDictionary<>());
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
        _finderPathWithPaginationFindByContractSpecificFee = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByContractSpecificFee",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeTypeIndex", "ContractIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByContractSpecificFee = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByContractSpecificFee",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeTypeIndex", "ContractIndex", "companyId"}, true);
        _finderPathCountByContractSpecificFee = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByContractSpecificFee",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"ServiceOptionIndex", "FeeTypeIndex", "ContractIndex", "companyId"}, false);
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
        entityCache.removeCache(ServiceOptionContractFeesImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVICEOPTIONCONTRACTFEES = "SELECT serviceOptionContractFees FROM ServiceOptionContractFees serviceOptionContractFees";
    private static final String _SQL_SELECT_SERVICEOPTIONCONTRACTFEES_WHERE = "SELECT serviceOptionContractFees FROM ServiceOptionContractFees serviceOptionContractFees WHERE ";
    private static final String _SQL_COUNT_SERVICEOPTIONCONTRACTFEES = "SELECT COUNT(serviceOptionContractFees) FROM ServiceOptionContractFees serviceOptionContractFees";
    private static final String _SQL_COUNT_SERVICEOPTIONCONTRACTFEES_WHERE = "SELECT COUNT(serviceOptionContractFees) FROM ServiceOptionContractFees serviceOptionContractFees WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serviceOptionContractFees.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServiceOptionContractFees exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServiceOptionContractFees exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServiceOptionContractFeesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"serviceOptionContractFeeIndex", "serviceOptionIndex", "contractIndex", "feeTypeIndex", "feeAmount"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServiceOptionContractFeesModelArgumentsResolver implements ArgumentsResolver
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
            ServiceOptionContractFeesModelImpl serviceOptionContractFeesModelImpl = (ServiceOptionContractFeesModelImpl) baseModel;
            long columnBitmask = serviceOptionContractFeesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serviceOptionContractFeesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serviceOptionContractFeesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serviceOptionContractFeesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServiceOptionContractFeesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServiceOptionContractFeesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServiceOptionContractFeesModelImpl serviceOptionContractFeesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serviceOptionContractFeesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serviceOptionContractFeesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}