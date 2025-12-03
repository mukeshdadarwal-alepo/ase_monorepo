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
package com.alepo.se.crm.subscriber.service.persistence.impl;

import com.alepo.se.crm.subscriber.exception.NoSuchServiceTransactionsBankMappingException;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMappingTable;
import com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingImpl;
import com.alepo.se.crm.subscriber.model.impl.ServiceTransactionsBankMappingModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.ServiceTransactionsBankMappingPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the service transactions bank mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServiceTransactionsBankMappingPersistence.class, BasePersistence.class})
public class ServiceTransactionsBankMappingPersistenceImpl extends BasePersistenceImpl<ServiceTransactionsBankMapping>
        implements
            ServiceTransactionsBankMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServiceTransactionsBankMappingUtil</code> to access the service transactions
     * bank mapping persistence. Modify <code>service.xml</code> and rerun ServiceBuilder
     * to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServiceTransactionsBankMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByServiceTransactionIndex;
    private FinderPath _finderPathWithoutPaginationFindByServiceTransactionIndex;
    private FinderPath _finderPathCountByServiceTransactionIndex;


    /**
     * Returns all the service transactions bank mappings where serviceTransactionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId)
    {
        return findByServiceTransactionIndex(serviceTransactionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start, int end)
    {
        return findByServiceTransactionIndex(serviceTransactionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return findByServiceTransactionIndex(serviceTransactionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByServiceTransactionIndex(Long serviceTransactionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceTransactionIndex;
                finderArgs = new Object[]{serviceTransactionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceTransactionIndex;
            finderArgs = new Object[]{serviceTransactionIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceTransactionsBankMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceTransactionsBankMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : list)
                {
                    if (!Objects.equals(serviceTransactionIndex, serviceTransactionsBankMapping.getServiceTransactionIndex())
                            || (companyId != serviceTransactionsBankMapping.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceTransactionsBankMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceTransactionIndex.longValue());
                queryPos.add(companyId);
                list = (List<ServiceTransactionsBankMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByServiceTransactionIndex_First(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator) throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByServiceTransactionIndex_First(serviceTransactionIndex, companyId,
                orderByComparator);
        if (serviceTransactionsBankMapping != null)
        {
            return serviceTransactionsBankMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceTransactionsBankMappingException(sb.toString());
    }


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByServiceTransactionIndex_First(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        List<ServiceTransactionsBankMapping> list = findByServiceTransactionIndex(serviceTransactionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByServiceTransactionIndex_Last(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator) throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByServiceTransactionIndex_Last(serviceTransactionIndex, companyId,
                orderByComparator);
        if (serviceTransactionsBankMapping != null)
        {
            return serviceTransactionsBankMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceTransactionIndex=");
        sb.append(serviceTransactionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceTransactionsBankMappingException(sb.toString());
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByServiceTransactionIndex_Last(Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        int count = countByServiceTransactionIndex(serviceTransactionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceTransactionsBankMapping> list = findByServiceTransactionIndex(serviceTransactionIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service transactions bank mappings before and after the current service
     * transactions bank mapping in the ordered set where serviceTransactionIndex = &#63;
     * and companyId = &#63;.
     *
     * @param serviceTransactionBankIndex the primary key of the current service
     *            transactions bank mapping
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping[] findByServiceTransactionIndex_PrevAndNext(long serviceTransactionBankIndex, Long serviceTransactionIndex,
            long companyId, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator) throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = findByPrimaryKey(serviceTransactionBankIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceTransactionsBankMapping[] array = new ServiceTransactionsBankMappingImpl[3];
            array[0] = getByServiceTransactionIndex_PrevAndNext(session, serviceTransactionsBankMapping, serviceTransactionIndex, companyId,
                    orderByComparator, true);
            array[1] = serviceTransactionsBankMapping;
            array[2] = getByServiceTransactionIndex_PrevAndNext(session, serviceTransactionsBankMapping, serviceTransactionIndex, companyId,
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


    protected ServiceTransactionsBankMapping getByServiceTransactionIndex_PrevAndNext(Session session,
            ServiceTransactionsBankMapping serviceTransactionsBankMapping, Long serviceTransactionIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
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
            sb.append(ServiceTransactionsBankMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceTransactionIndex.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceTransactionsBankMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceTransactionsBankMapping> list = query.list();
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
     * Removes all the service transactions bank mappings where serviceTransactionIndex =
     * &#63; and companyId = &#63; from the database.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceTransactionIndex(Long serviceTransactionIndex, long companyId)
    {
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : findByServiceTransactionIndex(serviceTransactionIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceTransactionsBankMapping);
        }
    }


    /**
     * Returns the number of service transactions bank mappings where
     * serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    @Override
    public int countByServiceTransactionIndex(Long serviceTransactionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceTransactionIndex;
        Object[] finderArgs = new Object[]{serviceTransactionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceTransactionIndex.longValue());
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

    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_SERVICETRANSACTIONINDEX_2 = "serviceTransactionsBankMapping.serviceTransactionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2 = "serviceTransactionsBankMapping.companyId = ?";
    private FinderPath _finderPathFetchByBankInstanceIndex;
    private FinderPath _finderPathCountByBankInstanceIndex;


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByBankInstanceIndex(Long bankInstanceIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByBankInstanceIndex(bankInstanceIndex, companyId);
        if (serviceTransactionsBankMapping == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("bankInstanceIndex=");
            sb.append(bankInstanceIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceTransactionsBankMappingException(sb.toString());
        }
        return serviceTransactionsBankMapping;
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByBankInstanceIndex(Long bankInstanceIndex, long companyId)
    {
        return fetchByBankInstanceIndex(bankInstanceIndex, companyId, true);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByBankInstanceIndex(Long bankInstanceIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{bankInstanceIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByBankInstanceIndex, finderArgs);
        }
        if (result instanceof ServiceTransactionsBankMapping)
        {
            ServiceTransactionsBankMapping serviceTransactionsBankMapping = (ServiceTransactionsBankMapping) result;
            if (!Objects.equals(bankInstanceIndex, serviceTransactionsBankMapping.getBankInstanceIndex())
                    || (companyId != serviceTransactionsBankMapping.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_BANKINSTANCEINDEX_BANKINSTANCEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKINSTANCEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankInstanceIndex.longValue());
                queryPos.add(companyId);
                List<ServiceTransactionsBankMapping> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByBankInstanceIndex, finderArgs, list);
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
                                finderArgs = new Object[]{bankInstanceIndex, companyId};
                            }
                            _log.warn("ServiceTransactionsBankMappingPersistenceImpl.fetchByBankInstanceIndex(Long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceTransactionsBankMapping serviceTransactionsBankMapping = list.get(0);
                    result = serviceTransactionsBankMapping;
                    cacheResult(serviceTransactionsBankMapping);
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
            return (ServiceTransactionsBankMapping) result;
        }
    }


    /**
     * Removes the service transactions bank mapping where bankInstanceIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the service transactions bank mapping that was removed
     */
    @Override
    public ServiceTransactionsBankMapping removeByBankInstanceIndex(Long bankInstanceIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = findByBankInstanceIndex(bankInstanceIndex, companyId);
        return remove(serviceTransactionsBankMapping);
    }


    /**
     * Returns the number of service transactions bank mappings where bankInstanceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the bank instance index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    @Override
    public int countByBankInstanceIndex(Long bankInstanceIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBankInstanceIndex;
        Object[] finderArgs = new Object[]{bankInstanceIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_BANKINSTANCEINDEX_BANKINSTANCEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKINSTANCEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankInstanceIndex.longValue());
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

    private static final String _FINDER_COLUMN_BANKINSTANCEINDEX_BANKINSTANCEINDEX_2 = "serviceTransactionsBankMapping.bankInstanceIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKINSTANCEINDEX_COMPANYID_2 = "serviceTransactionsBankMapping.companyId = ?";
    private FinderPath _finderPathFetchByBankAndServiceIndex;
    private FinderPath _finderPathCountByBankAndServiceIndex;


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex,
                companyId);
        if (serviceTransactionsBankMapping == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("bankInstanceIndex=");
            sb.append(bankInstanceIndex);
            sb.append(", serviceTransactionIndex=");
            sb.append(serviceTransactionIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceTransactionsBankMappingException(sb.toString());
        }
        return serviceTransactionsBankMapping;
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
    {
        return fetchByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex, companyId, true);
    }


    /**
     * Returns the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service transactions bank mapping, or <code>null</code> if a
     *         matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{bankInstanceIndex, serviceTransactionIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByBankAndServiceIndex, finderArgs);
        }
        if (result instanceof ServiceTransactionsBankMapping)
        {
            ServiceTransactionsBankMapping serviceTransactionsBankMapping = (ServiceTransactionsBankMapping) result;
            if (!Objects.equals(bankInstanceIndex, serviceTransactionsBankMapping.getBankInstanceIndex())
                    || !Objects.equals(serviceTransactionIndex, serviceTransactionsBankMapping.getServiceTransactionIndex())
                    || (companyId != serviceTransactionsBankMapping.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_BANKANDSERVICEINDEX_BANKINSTANCEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKANDSERVICEINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_BANKANDSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankInstanceIndex.longValue());
                queryPos.add(serviceTransactionIndex.longValue());
                queryPos.add(companyId);
                List<ServiceTransactionsBankMapping> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByBankAndServiceIndex, finderArgs, list);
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
                                finderArgs = new Object[]{bankInstanceIndex, serviceTransactionIndex, companyId};
                            }
                            _log.warn(
                                    "ServiceTransactionsBankMappingPersistenceImpl.fetchByBankAndServiceIndex(Long, Long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceTransactionsBankMapping serviceTransactionsBankMapping = list.get(0);
                    result = serviceTransactionsBankMapping;
                    cacheResult(serviceTransactionsBankMapping);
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
            return (ServiceTransactionsBankMapping) result;
        }
    }


    /**
     * Removes the service transactions bank mapping where bankInstanceIndex = &#63; and
     * serviceTransactionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the service transactions bank mapping that was removed
     */
    @Override
    public ServiceTransactionsBankMapping removeByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
            throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = findByBankAndServiceIndex(bankInstanceIndex, serviceTransactionIndex,
                companyId);
        return remove(serviceTransactionsBankMapping);
    }


    /**
     * Returns the number of service transactions bank mappings where bankInstanceIndex =
     * &#63; and serviceTransactionIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the bank instance index
     * @param serviceTransactionIndex the service transaction index
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
     */
    @Override
    public int countByBankAndServiceIndex(Long bankInstanceIndex, Long serviceTransactionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBankAndServiceIndex;
        Object[] finderArgs = new Object[]{bankInstanceIndex, serviceTransactionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_BANKANDSERVICEINDEX_BANKINSTANCEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKANDSERVICEINDEX_SERVICETRANSACTIONINDEX_2);
            sb.append(_FINDER_COLUMN_BANKANDSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankInstanceIndex.longValue());
                queryPos.add(serviceTransactionIndex.longValue());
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

    private static final String _FINDER_COLUMN_BANKANDSERVICEINDEX_BANKINSTANCEINDEX_2 = "serviceTransactionsBankMapping.bankInstanceIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKANDSERVICEINDEX_SERVICETRANSACTIONINDEX_2 = "serviceTransactionsBankMapping.serviceTransactionIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKANDSERVICEINDEX_COMPANYID_2 = "serviceTransactionsBankMapping.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the service transactions bank mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service transactions bank mappings where companyId =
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
     * include the default ORDER BY logic from
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings where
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean useFinderCache)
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
        List<ServiceTransactionsBankMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceTransactionsBankMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : list)
                {
                    if (companyId != serviceTransactionsBankMapping.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceTransactionsBankMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServiceTransactionsBankMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByCompanyId_First(long companyId, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByCompanyId_First(companyId, orderByComparator);
        if (serviceTransactionsBankMapping != null)
        {
            return serviceTransactionsBankMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceTransactionsBankMappingException(sb.toString());
    }


    /**
     * Returns the first service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByCompanyId_First(long companyId, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        List<ServiceTransactionsBankMapping> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a matching service
     *             transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByCompanyId_Last(long companyId, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
            throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByCompanyId_Last(companyId, orderByComparator);
        if (serviceTransactionsBankMapping != null)
        {
            return serviceTransactionsBankMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceTransactionsBankMappingException(sb.toString());
    }


    /**
     * Returns the last service transactions bank mapping in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service transactions bank mapping, or <code>null</code>
     *         if a matching service transactions bank mapping could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceTransactionsBankMapping> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service transactions bank mappings before and after the current service
     * transactions bank mapping in the ordered set where companyId = &#63;.
     *
     * @param serviceTransactionBankIndex the primary key of the current service
     *            transactions bank mapping
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping[] findByCompanyId_PrevAndNext(long serviceTransactionBankIndex, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator) throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = findByPrimaryKey(serviceTransactionBankIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceTransactionsBankMapping[] array = new ServiceTransactionsBankMappingImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, serviceTransactionsBankMapping, companyId, orderByComparator, true);
            array[1] = serviceTransactionsBankMapping;
            array[2] = getByCompanyId_PrevAndNext(session, serviceTransactionsBankMapping, companyId, orderByComparator, false);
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


    protected ServiceTransactionsBankMapping getByCompanyId_PrevAndNext(Session session,
            ServiceTransactionsBankMapping serviceTransactionsBankMapping, long companyId,
            OrderByComparator<ServiceTransactionsBankMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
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
            sb.append(ServiceTransactionsBankMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceTransactionsBankMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceTransactionsBankMapping> list = query.list();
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
     * Removes all the service transactions bank mappings where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceTransactionsBankMapping);
        }
    }


    /**
     * Returns the number of service transactions bank mappings where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service transactions bank mappings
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
            sb.append(_SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "serviceTransactionsBankMapping.companyId = ?";


    public ServiceTransactionsBankMappingPersistenceImpl()
    {
        setModelClass(ServiceTransactionsBankMapping.class);
        setModelImplClass(ServiceTransactionsBankMappingImpl.class);
        setModelPKClass(long.class);
        setTable(ServiceTransactionsBankMappingTable.INSTANCE);
    }


    /**
     * Caches the service transactions bank mapping in the entity cache if it is enabled.
     *
     * @param serviceTransactionsBankMapping the service transactions bank mapping
     */
    @Override
    public void cacheResult(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        dummyEntityCache.putResult(ServiceTransactionsBankMappingImpl.class, serviceTransactionsBankMapping.getPrimaryKey(),
                serviceTransactionsBankMapping);
        dummyFinderCache.putResult(_finderPathFetchByBankInstanceIndex,
                new Object[]{serviceTransactionsBankMapping.getBankInstanceIndex(), serviceTransactionsBankMapping.getCompanyId()},
                serviceTransactionsBankMapping);
        dummyFinderCache.putResult(
                _finderPathFetchByBankAndServiceIndex, new Object[]{serviceTransactionsBankMapping.getBankInstanceIndex(),
                        serviceTransactionsBankMapping.getServiceTransactionIndex(), serviceTransactionsBankMapping.getCompanyId()},
                serviceTransactionsBankMapping);
    }


    /**
     * Caches the service transactions bank mappings in the entity cache if it is enabled.
     *
     * @param serviceTransactionsBankMappings the service transactions bank mappings
     */
    @Override
    public void cacheResult(List<ServiceTransactionsBankMapping> serviceTransactionsBankMappings)
    {
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : serviceTransactionsBankMappings)
        {
            if (dummyEntityCache.getResult(ServiceTransactionsBankMappingImpl.class, serviceTransactionsBankMapping.getPrimaryKey()) == null)
            {
                cacheResult(serviceTransactionsBankMapping);
            }
        }
    }


    /**
     * Clears the cache for all service transactions bank mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ServiceTransactionsBankMappingImpl.class);
        dummyFinderCache.clearCache(ServiceTransactionsBankMappingImpl.class);
    }


    /**
     * Clears the cache for the service transactions bank mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        dummyEntityCache.removeResult(ServiceTransactionsBankMappingImpl.class, serviceTransactionsBankMapping);
    }


    @Override
    public void clearCache(List<ServiceTransactionsBankMapping> serviceTransactionsBankMappings)
    {
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : serviceTransactionsBankMappings)
        {
            dummyEntityCache.removeResult(ServiceTransactionsBankMappingImpl.class, serviceTransactionsBankMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ServiceTransactionsBankMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ServiceTransactionsBankMappingImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ServiceTransactionsBankMappingModelImpl serviceTransactionsBankMappingModelImpl)
    {
        Object[] args = new Object[]{serviceTransactionsBankMappingModelImpl.getBankInstanceIndex(),
                serviceTransactionsBankMappingModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByBankInstanceIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByBankInstanceIndex, args, serviceTransactionsBankMappingModelImpl);
        args = new Object[]{serviceTransactionsBankMappingModelImpl.getBankInstanceIndex(),
                serviceTransactionsBankMappingModelImpl.getServiceTransactionIndex(), serviceTransactionsBankMappingModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByBankAndServiceIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByBankAndServiceIndex, args, serviceTransactionsBankMappingModelImpl);
    }


    /**
     * Creates a new service transactions bank mapping with the primary key. Does not add
     * the service transactions bank mapping to the database.
     *
     * @param serviceTransactionBankIndex the primary key for the new service transactions
     *            bank mapping
     * @return the new service transactions bank mapping
     */
    @Override
    public ServiceTransactionsBankMapping create(long serviceTransactionBankIndex)
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = new ServiceTransactionsBankMappingImpl();
        serviceTransactionsBankMapping.setNew(true);
        serviceTransactionsBankMapping.setPrimaryKey(serviceTransactionBankIndex);
        serviceTransactionsBankMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceTransactionsBankMapping;
    }


    /**
     * Removes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping that was removed
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping remove(long serviceTransactionBankIndex) throws NoSuchServiceTransactionsBankMappingException
    {
        return remove((Serializable) serviceTransactionBankIndex);
    }


    /**
     * Removes the service transactions bank mapping with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the service transactions bank mapping
     * @return the service transactions bank mapping that was removed
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping remove(Serializable primaryKey) throws NoSuchServiceTransactionsBankMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServiceTransactionsBankMapping serviceTransactionsBankMapping = (ServiceTransactionsBankMapping) session
                    .get(ServiceTransactionsBankMappingImpl.class, primaryKey);
            if (serviceTransactionsBankMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServiceTransactionsBankMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serviceTransactionsBankMapping);
        }
        catch (NoSuchServiceTransactionsBankMappingException noSuchEntityException)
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
    protected ServiceTransactionsBankMapping removeImpl(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serviceTransactionsBankMapping))
            {
                serviceTransactionsBankMapping = (ServiceTransactionsBankMapping) session.get(ServiceTransactionsBankMappingImpl.class,
                        serviceTransactionsBankMapping.getPrimaryKeyObj());
            }
            if (serviceTransactionsBankMapping != null)
            {
                session.delete(serviceTransactionsBankMapping);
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
        if (serviceTransactionsBankMapping != null)
        {
            clearCache(serviceTransactionsBankMapping);
        }
        return serviceTransactionsBankMapping;
    }


    @Override
    public ServiceTransactionsBankMapping updateImpl(ServiceTransactionsBankMapping serviceTransactionsBankMapping)
    {
        boolean isNew = serviceTransactionsBankMapping.isNew();
        if (!(serviceTransactionsBankMapping instanceof ServiceTransactionsBankMappingModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serviceTransactionsBankMapping.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serviceTransactionsBankMapping);
                throw new IllegalArgumentException("Implement ModelWrapper in serviceTransactionsBankMapping proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ServiceTransactionsBankMapping implementation " + serviceTransactionsBankMapping.getClass());
        }
        ServiceTransactionsBankMappingModelImpl serviceTransactionsBankMappingModelImpl = (ServiceTransactionsBankMappingModelImpl) serviceTransactionsBankMapping;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serviceTransactionsBankMapping);
            }
            else
            {
                serviceTransactionsBankMapping = (ServiceTransactionsBankMapping) session.merge(serviceTransactionsBankMapping);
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
        dummyEntityCache.putResult(ServiceTransactionsBankMappingImpl.class, serviceTransactionsBankMappingModelImpl, false, true);
        cacheUniqueFindersCache(serviceTransactionsBankMappingModelImpl);
        if (isNew)
        {
            serviceTransactionsBankMapping.setNew(false);
        }
        serviceTransactionsBankMapping.resetOriginalValues();
        return serviceTransactionsBankMapping;
    }


    /**
     * Returns the service transactions bank mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the service transactions bank mapping
     * @return the service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchServiceTransactionsBankMappingException
    {
        ServiceTransactionsBankMapping serviceTransactionsBankMapping = fetchByPrimaryKey(primaryKey);
        if (serviceTransactionsBankMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServiceTransactionsBankMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serviceTransactionsBankMapping;
    }


    /**
     * Returns the service transactions bank mapping with the primary key or throws a
     * <code>NoSuchServiceTransactionsBankMappingException</code> if it could not be
     * found.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping
     * @throws NoSuchServiceTransactionsBankMappingException if a service transactions
     *             bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping findByPrimaryKey(long serviceTransactionBankIndex) throws NoSuchServiceTransactionsBankMappingException
    {
        return findByPrimaryKey((Serializable) serviceTransactionBankIndex);
    }


    /**
     * Returns the service transactions bank mapping with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param serviceTransactionBankIndex the primary key of the service transactions bank
     *            mapping
     * @return the service transactions bank mapping, or <code>null</code> if a service
     *         transactions bank mapping with the primary key could not be found
     */
    @Override
    public ServiceTransactionsBankMapping fetchByPrimaryKey(long serviceTransactionBankIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceTransactionBankIndex);
    }


    /**
     * Returns all the service transactions bank mappings.
     *
     * @return the service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @return the range of service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findAll(int start, int end, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service transactions bank mappings.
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
     * <code>ServiceTransactionsBankMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service transactions bank mappings
     * @param end the upper bound of the range of service transactions bank mappings (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service transactions bank mappings
     */
    @Override
    public List<ServiceTransactionsBankMapping> findAll(int start, int end, OrderByComparator<ServiceTransactionsBankMapping> orderByComparator,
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
        List<ServiceTransactionsBankMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceTransactionsBankMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING;
                sql = sql.concat(ServiceTransactionsBankMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServiceTransactionsBankMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the service transactions bank mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServiceTransactionsBankMapping serviceTransactionsBankMapping : findAll())
        {
            remove(serviceTransactionsBankMapping);
        }
    }


    /**
     * Returns the number of service transactions bank mappings.
     *
     * @return the number of service transactions bank mappings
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
                Query query = session.createQuery(_SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "serviceTransactionBankIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServiceTransactionsBankMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the service transactions bank mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ServiceTransactionsBankMappingModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByServiceTransactionIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceTransactionIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceTransactionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceTransactionIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"serviceTransactionIndex", "companyId"}, true);
        _finderPathCountByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceTransactionIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"serviceTransactionIndex", "companyId"}, false);
        _finderPathFetchByBankInstanceIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBankInstanceIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"bankInstanceIndex", "companyId"}, true);
        _finderPathCountByBankInstanceIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBankInstanceIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"bankInstanceIndex", "companyId"}, false);
        _finderPathFetchByBankAndServiceIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBankAndServiceIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"bankInstanceIndex", "serviceTransactionIndex", "companyId"}, true);
        _finderPathCountByBankAndServiceIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBankAndServiceIndex",
                new String[]{Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"bankInstanceIndex", "serviceTransactionIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(ServiceTransactionsBankMappingImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = subscriberPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING = "SELECT serviceTransactionsBankMapping FROM ServiceTransactionsBankMapping serviceTransactionsBankMapping";
    private static final String _SQL_SELECT_SERVICETRANSACTIONSBANKMAPPING_WHERE = "SELECT serviceTransactionsBankMapping FROM ServiceTransactionsBankMapping serviceTransactionsBankMapping WHERE ";
    private static final String _SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING = "SELECT COUNT(serviceTransactionsBankMapping) FROM ServiceTransactionsBankMapping serviceTransactionsBankMapping";
    private static final String _SQL_COUNT_SERVICETRANSACTIONSBANKMAPPING_WHERE = "SELECT COUNT(serviceTransactionsBankMapping) FROM ServiceTransactionsBankMapping serviceTransactionsBankMapping WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serviceTransactionsBankMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServiceTransactionsBankMapping exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServiceTransactionsBankMapping exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServiceTransactionsBankMappingPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServiceTransactionsBankMappingModelArgumentsResolver implements ArgumentsResolver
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
            ServiceTransactionsBankMappingModelImpl serviceTransactionsBankMappingModelImpl = (ServiceTransactionsBankMappingModelImpl) baseModel;
            long columnBitmask = serviceTransactionsBankMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serviceTransactionsBankMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serviceTransactionsBankMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serviceTransactionsBankMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServiceTransactionsBankMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServiceTransactionsBankMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServiceTransactionsBankMappingModelImpl serviceTransactionsBankMappingModelImpl, String[] columnNames,
                boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serviceTransactionsBankMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serviceTransactionsBankMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}