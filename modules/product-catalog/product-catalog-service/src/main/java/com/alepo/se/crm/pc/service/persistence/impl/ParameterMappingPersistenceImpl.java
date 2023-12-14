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

import com.alepo.se.crm.pc.exception.NoSuchParameterMappingException;
import com.alepo.se.crm.pc.model.ParameterMapping;
import com.alepo.se.crm.pc.model.ParameterMappingTable;
import com.alepo.se.crm.pc.model.impl.ParameterMappingImpl;
import com.alepo.se.crm.pc.model.impl.ParameterMappingModelImpl;
import com.alepo.se.crm.pc.service.persistence.ParameterMappingPersistence;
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
 * The persistence implementation for the parameter mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ParameterMappingPersistence.class, BasePersistence.class})
public class ParameterMappingPersistenceImpl extends BasePersistenceImpl<ParameterMapping> implements ParameterMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ParameterMappingUtil</code> to access the parameter mapping persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ParameterMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByProvisioningTargetAndServiceParameter;
    private FinderPath _finderPathWithoutPaginationFindByProvisioningTargetAndServiceParameter;
    private FinderPath _finderPathCountByProvisioningTargetAndServiceParameter;


    /**
     * Returns all the parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @return the matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
    {
        return findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null);
    }


    /**
     * Returns a range of all the parameter mappings where provisioningTargetIndex = &#63;
     * and serviceParameterIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, int start,
            int end)
    {
        return findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, int start,
            int end, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex, int start,
            int end, OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByProvisioningTargetAndServiceParameter;
                finderArgs = new Object[]{provisioningTargetIndex, serviceParameterIndex};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByProvisioningTargetAndServiceParameter;
            finderArgs = new Object[]{provisioningTargetIndex, serviceParameterIndex, start, end, orderByComparator};
        }
        List<ParameterMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ParameterMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ParameterMapping parameterMapping : list)
                {
                    if ((provisioningTargetIndex != parameterMapping.getProvisioningTargetIndex())
                            || (serviceParameterIndex != parameterMapping.getServiceParameterIndex()))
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
            sb.append(_SQL_SELECT_PARAMETERMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_PROVISIONINGTARGETINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_SERVICEPARAMETERINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ParameterMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningTargetIndex);
                queryPos.add(serviceParameterIndex);
                list = (List<ParameterMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    @Override
    public ParameterMapping findByProvisioningTargetAndServiceParameter_First(long provisioningTargetIndex, long serviceParameterIndex,
            OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByProvisioningTargetAndServiceParameter_First(provisioningTargetIndex, serviceParameterIndex,
                orderByComparator);
        if (parameterMapping != null)
        {
            return parameterMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", serviceParameterIndex=");
        sb.append(serviceParameterIndex);
        sb.append("}");
        throw new NoSuchParameterMappingException(sb.toString());
    }


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63; and serviceParameterIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    @Override
    public ParameterMapping fetchByProvisioningTargetAndServiceParameter_First(long provisioningTargetIndex, long serviceParameterIndex,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        List<ParameterMapping> list = findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and serviceParameterIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    @Override
    public ParameterMapping findByProvisioningTargetAndServiceParameter_Last(long provisioningTargetIndex, long serviceParameterIndex,
            OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByProvisioningTargetAndServiceParameter_Last(provisioningTargetIndex, serviceParameterIndex,
                orderByComparator);
        if (parameterMapping != null)
        {
            return parameterMapping;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append(", serviceParameterIndex=");
        sb.append(serviceParameterIndex);
        sb.append("}");
        throw new NoSuchParameterMappingException(sb.toString());
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63; and serviceParameterIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    @Override
    public ParameterMapping fetchByProvisioningTargetAndServiceParameter_Last(long provisioningTargetIndex, long serviceParameterIndex,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        int count = countByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex);
        if (count == 0)
        {
            return null;
        }
        List<ParameterMapping> list = findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where provisioningTargetIndex = &#63; and serviceParameterIndex =
     * &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping[] findByProvisioningTargetAndServiceParameter_PrevAndNext(long parameterMappingIndex, long provisioningTargetIndex,
            long serviceParameterIndex, OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = findByPrimaryKey(parameterMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            ParameterMapping[] array = new ParameterMappingImpl[3];
            array[0] = getByProvisioningTargetAndServiceParameter_PrevAndNext(session, parameterMapping, provisioningTargetIndex,
                    serviceParameterIndex, orderByComparator, true);
            array[1] = parameterMapping;
            array[2] = getByProvisioningTargetAndServiceParameter_PrevAndNext(session, parameterMapping, provisioningTargetIndex,
                    serviceParameterIndex, orderByComparator, false);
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


    protected ParameterMapping getByProvisioningTargetAndServiceParameter_PrevAndNext(Session session, ParameterMapping parameterMapping,
            long provisioningTargetIndex, long serviceParameterIndex, OrderByComparator<ParameterMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PARAMETERMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_PROVISIONINGTARGETINDEX_2);
        sb.append(_FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_SERVICEPARAMETERINDEX_2);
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
            sb.append(ParameterMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(provisioningTargetIndex);
        queryPos.add(serviceParameterIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(parameterMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ParameterMapping> list = query.list();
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
     * Removes all the parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63; from the database.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     */
    @Override
    public void removeByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
    {
        for (ParameterMapping parameterMapping : findByProvisioningTargetAndServiceParameter(provisioningTargetIndex, serviceParameterIndex,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(parameterMapping);
        }
    }


    /**
     * Returns the number of parameter mappings where provisioningTargetIndex = &#63; and
     * serviceParameterIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param serviceParameterIndex the service parameter index
     * @return the number of matching parameter mappings
     */
    @Override
    public int countByProvisioningTargetAndServiceParameter(long provisioningTargetIndex, long serviceParameterIndex)
    {
        FinderPath finderPath = _finderPathCountByProvisioningTargetAndServiceParameter;
        Object[] finderArgs = new Object[]{provisioningTargetIndex, serviceParameterIndex};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PARAMETERMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_PROVISIONINGTARGETINDEX_2);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_SERVICEPARAMETERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningTargetIndex);
                queryPos.add(serviceParameterIndex);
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

    private static final String _FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_PROVISIONINGTARGETINDEX_2 = "parameterMapping.provisioningTargetIndex = ? AND ";
    private static final String _FINDER_COLUMN_PROVISIONINGTARGETANDSERVICEPARAMETER_SERVICEPARAMETERINDEX_2 = "parameterMapping.serviceParameterIndex = ?";
    private FinderPath _finderPathWithPaginationFindByServiceParameter;
    private FinderPath _finderPathWithoutPaginationFindByServiceParameter;
    private FinderPath _finderPathCountByServiceParameter;


    /**
     * Returns all the parameter mappings where serviceParameterIndex = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @return the matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByServiceParameter(long serviceParameterIndex)
    {
        return findByServiceParameter(serviceParameterIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the parameter mappings where serviceParameterIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, int start, int end)
    {
        return findByServiceParameter(serviceParameterIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the parameter mappings where serviceParameterIndex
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return findByServiceParameter(serviceParameterIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the parameter mappings where serviceParameterIndex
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param serviceParameterIndex the service parameter index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByServiceParameter(long serviceParameterIndex, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceParameter;
                finderArgs = new Object[]{serviceParameterIndex};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceParameter;
            finderArgs = new Object[]{serviceParameterIndex, start, end, orderByComparator};
        }
        List<ParameterMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ParameterMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ParameterMapping parameterMapping : list)
                {
                    if (serviceParameterIndex != parameterMapping.getServiceParameterIndex())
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
            sb.append(_SQL_SELECT_PARAMETERMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEPARAMETER_SERVICEPARAMETERINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ParameterMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceParameterIndex);
                list = (List<ParameterMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first parameter mapping in the ordered set where serviceParameterIndex
     * = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    @Override
    public ParameterMapping findByServiceParameter_First(long serviceParameterIndex, OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByServiceParameter_First(serviceParameterIndex, orderByComparator);
        if (parameterMapping != null)
        {
            return parameterMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceParameterIndex=");
        sb.append(serviceParameterIndex);
        sb.append("}");
        throw new NoSuchParameterMappingException(sb.toString());
    }


    /**
     * Returns the first parameter mapping in the ordered set where serviceParameterIndex
     * = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    @Override
    public ParameterMapping fetchByServiceParameter_First(long serviceParameterIndex, OrderByComparator<ParameterMapping> orderByComparator)
    {
        List<ParameterMapping> list = findByServiceParameter(serviceParameterIndex, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last parameter mapping in the ordered set where serviceParameterIndex =
     * &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    @Override
    public ParameterMapping findByServiceParameter_Last(long serviceParameterIndex, OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByServiceParameter_Last(serviceParameterIndex, orderByComparator);
        if (parameterMapping != null)
        {
            return parameterMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceParameterIndex=");
        sb.append(serviceParameterIndex);
        sb.append("}");
        throw new NoSuchParameterMappingException(sb.toString());
    }


    /**
     * Returns the last parameter mapping in the ordered set where serviceParameterIndex =
     * &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    @Override
    public ParameterMapping fetchByServiceParameter_Last(long serviceParameterIndex, OrderByComparator<ParameterMapping> orderByComparator)
    {
        int count = countByServiceParameter(serviceParameterIndex);
        if (count == 0)
        {
            return null;
        }
        List<ParameterMapping> list = findByServiceParameter(serviceParameterIndex, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where serviceParameterIndex = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param serviceParameterIndex the service parameter index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping[] findByServiceParameter_PrevAndNext(long parameterMappingIndex, long serviceParameterIndex,
            OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = findByPrimaryKey(parameterMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            ParameterMapping[] array = new ParameterMappingImpl[3];
            array[0] = getByServiceParameter_PrevAndNext(session, parameterMapping, serviceParameterIndex, orderByComparator, true);
            array[1] = parameterMapping;
            array[2] = getByServiceParameter_PrevAndNext(session, parameterMapping, serviceParameterIndex, orderByComparator, false);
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


    protected ParameterMapping getByServiceParameter_PrevAndNext(Session session, ParameterMapping parameterMapping, long serviceParameterIndex,
            OrderByComparator<ParameterMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PARAMETERMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEPARAMETER_SERVICEPARAMETERINDEX_2);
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
            sb.append(ParameterMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceParameterIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(parameterMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ParameterMapping> list = query.list();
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
     * Removes all the parameter mappings where serviceParameterIndex = &#63; from the
     * database.
     *
     * @param serviceParameterIndex the service parameter index
     */
    @Override
    public void removeByServiceParameter(long serviceParameterIndex)
    {
        for (ParameterMapping parameterMapping : findByServiceParameter(serviceParameterIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(parameterMapping);
        }
    }


    /**
     * Returns the number of parameter mappings where serviceParameterIndex = &#63;.
     *
     * @param serviceParameterIndex the service parameter index
     * @return the number of matching parameter mappings
     */
    @Override
    public int countByServiceParameter(long serviceParameterIndex)
    {
        FinderPath finderPath = _finderPathCountByServiceParameter;
        Object[] finderArgs = new Object[]{serviceParameterIndex};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PARAMETERMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEPARAMETER_SERVICEPARAMETERINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceParameterIndex);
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

    private static final String _FINDER_COLUMN_SERVICEPARAMETER_SERVICEPARAMETERINDEX_2 = "parameterMapping.serviceParameterIndex = ?";
    private FinderPath _finderPathWithPaginationFindByProvisioningTargetIndex;
    private FinderPath _finderPathWithoutPaginationFindByProvisioningTargetIndex;
    private FinderPath _finderPathCountByProvisioningTargetIndex;


    /**
     * Returns all the parameter mappings where provisioningTargetIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @return the matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex)
    {
        return findByProvisioningTargetIndex(provisioningTargetIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the parameter mappings where provisioningTargetIndex =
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
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, int start, int end)
    {
        return findByProvisioningTargetIndex(provisioningTargetIndex, start, end, null);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator)
    {
        return findByProvisioningTargetIndex(provisioningTargetIndex, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the parameter mappings where
     * provisioningTargetIndex = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching parameter mappings
     */
    @Override
    public List<ParameterMapping> findByProvisioningTargetIndex(long provisioningTargetIndex, int start, int end,
            OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByProvisioningTargetIndex;
                finderArgs = new Object[]{provisioningTargetIndex};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByProvisioningTargetIndex;
            finderArgs = new Object[]{provisioningTargetIndex, start, end, orderByComparator};
        }
        List<ParameterMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ParameterMapping>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ParameterMapping parameterMapping : list)
                {
                    if (provisioningTargetIndex != parameterMapping.getProvisioningTargetIndex())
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
            sb.append(_SQL_SELECT_PARAMETERMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ParameterMappingModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningTargetIndex);
                list = (List<ParameterMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    @Override
    public ParameterMapping findByProvisioningTargetIndex_First(long provisioningTargetIndex, OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByProvisioningTargetIndex_First(provisioningTargetIndex, orderByComparator);
        if (parameterMapping != null)
        {
            return parameterMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append("}");
        throw new NoSuchParameterMappingException(sb.toString());
    }


    /**
     * Returns the first parameter mapping in the ordered set where
     * provisioningTargetIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    @Override
    public ParameterMapping fetchByProvisioningTargetIndex_First(long provisioningTargetIndex, OrderByComparator<ParameterMapping> orderByComparator)
    {
        List<ParameterMapping> list = findByProvisioningTargetIndex(provisioningTargetIndex, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping
     * @throws NoSuchParameterMappingException if a matching parameter mapping could not
     *             be found
     */
    @Override
    public ParameterMapping findByProvisioningTargetIndex_Last(long provisioningTargetIndex, OrderByComparator<ParameterMapping> orderByComparator)
            throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByProvisioningTargetIndex_Last(provisioningTargetIndex, orderByComparator);
        if (parameterMapping != null)
        {
            return parameterMapping;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("provisioningTargetIndex=");
        sb.append(provisioningTargetIndex);
        sb.append("}");
        throw new NoSuchParameterMappingException(sb.toString());
    }


    /**
     * Returns the last parameter mapping in the ordered set where provisioningTargetIndex
     * = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching parameter mapping, or <code>null</code> if a matching
     *         parameter mapping could not be found
     */
    @Override
    public ParameterMapping fetchByProvisioningTargetIndex_Last(long provisioningTargetIndex, OrderByComparator<ParameterMapping> orderByComparator)
    {
        int count = countByProvisioningTargetIndex(provisioningTargetIndex);
        if (count == 0)
        {
            return null;
        }
        List<ParameterMapping> list = findByProvisioningTargetIndex(provisioningTargetIndex, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the parameter mappings before and after the current parameter mapping in
     * the ordered set where provisioningTargetIndex = &#63;.
     *
     * @param parameterMappingIndex the primary key of the current parameter mapping
     * @param provisioningTargetIndex the provisioning target index
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping[] findByProvisioningTargetIndex_PrevAndNext(long parameterMappingIndex, long provisioningTargetIndex,
            OrderByComparator<ParameterMapping> orderByComparator) throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = findByPrimaryKey(parameterMappingIndex);
        Session session = null;
        try
        {
            session = openSession();
            ParameterMapping[] array = new ParameterMappingImpl[3];
            array[0] = getByProvisioningTargetIndex_PrevAndNext(session, parameterMapping, provisioningTargetIndex, orderByComparator, true);
            array[1] = parameterMapping;
            array[2] = getByProvisioningTargetIndex_PrevAndNext(session, parameterMapping, provisioningTargetIndex, orderByComparator, false);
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


    protected ParameterMapping getByProvisioningTargetIndex_PrevAndNext(Session session, ParameterMapping parameterMapping,
            long provisioningTargetIndex, OrderByComparator<ParameterMapping> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PARAMETERMAPPING_WHERE);
        sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2);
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
            sb.append(ParameterMappingModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(provisioningTargetIndex);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(parameterMapping))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ParameterMapping> list = query.list();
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
     * Removes all the parameter mappings where provisioningTargetIndex = &#63; from the
     * database.
     *
     * @param provisioningTargetIndex the provisioning target index
     */
    @Override
    public void removeByProvisioningTargetIndex(long provisioningTargetIndex)
    {
        for (ParameterMapping parameterMapping : findByProvisioningTargetIndex(provisioningTargetIndex, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(parameterMapping);
        }
    }


    /**
     * Returns the number of parameter mappings where provisioningTargetIndex = &#63;.
     *
     * @param provisioningTargetIndex the provisioning target index
     * @return the number of matching parameter mappings
     */
    @Override
    public int countByProvisioningTargetIndex(long provisioningTargetIndex)
    {
        FinderPath finderPath = _finderPathCountByProvisioningTargetIndex;
        Object[] finderArgs = new Object[]{provisioningTargetIndex};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_PARAMETERMAPPING_WHERE);
            sb.append(_FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(provisioningTargetIndex);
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

    private static final String _FINDER_COLUMN_PROVISIONINGTARGETINDEX_PROVISIONINGTARGETINDEX_2 = "parameterMapping.provisioningTargetIndex = ?";


    public ParameterMappingPersistenceImpl()
    {
        setModelClass(ParameterMapping.class);
        setModelImplClass(ParameterMappingImpl.class);
        setModelPKClass(long.class);
        setTable(ParameterMappingTable.INSTANCE);
    }


    /**
     * Caches the parameter mapping in the entity cache if it is enabled.
     *
     * @param parameterMapping the parameter mapping
     */
    @Override
    public void cacheResult(ParameterMapping parameterMapping)
    {
        entityCache.putResult(ParameterMappingImpl.class, parameterMapping.getPrimaryKey(), parameterMapping);
    }


    /**
     * Caches the parameter mappings in the entity cache if it is enabled.
     *
     * @param parameterMappings the parameter mappings
     */
    @Override
    public void cacheResult(List<ParameterMapping> parameterMappings)
    {
        for (ParameterMapping parameterMapping : parameterMappings)
        {
            if (entityCache.getResult(ParameterMappingImpl.class, parameterMapping.getPrimaryKey()) == null)
            {
                cacheResult(parameterMapping);
            }
        }
    }


    /**
     * Clears the cache for all parameter mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ParameterMappingImpl.class);
        finderCache.clearCache(ParameterMappingImpl.class);
    }


    /**
     * Clears the cache for the parameter mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ParameterMapping parameterMapping)
    {
        entityCache.removeResult(ParameterMappingImpl.class, parameterMapping);
    }


    @Override
    public void clearCache(List<ParameterMapping> parameterMappings)
    {
        for (ParameterMapping parameterMapping : parameterMappings)
        {
            entityCache.removeResult(ParameterMappingImpl.class, parameterMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ParameterMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ParameterMappingImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new parameter mapping with the primary key. Does not add the parameter
     * mapping to the database.
     *
     * @param parameterMappingIndex the primary key for the new parameter mapping
     * @return the new parameter mapping
     */
    @Override
    public ParameterMapping create(long parameterMappingIndex)
    {
        ParameterMapping parameterMapping = new ParameterMappingImpl();
        parameterMapping.setNew(true);
        parameterMapping.setPrimaryKey(parameterMappingIndex);
        return parameterMapping;
    }


    /**
     * Removes the parameter mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping that was removed
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping remove(long parameterMappingIndex) throws NoSuchParameterMappingException
    {
        return remove((Serializable) parameterMappingIndex);
    }


    /**
     * Removes the parameter mapping with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the parameter mapping
     * @return the parameter mapping that was removed
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping remove(Serializable primaryKey) throws NoSuchParameterMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            ParameterMapping parameterMapping = (ParameterMapping) session.get(ParameterMappingImpl.class, primaryKey);
            if (parameterMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchParameterMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(parameterMapping);
        }
        catch (NoSuchParameterMappingException noSuchEntityException)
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
    protected ParameterMapping removeImpl(ParameterMapping parameterMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(parameterMapping))
            {
                parameterMapping = (ParameterMapping) session.get(ParameterMappingImpl.class, parameterMapping.getPrimaryKeyObj());
            }
            if (parameterMapping != null)
            {
                session.delete(parameterMapping);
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
        if (parameterMapping != null)
        {
            clearCache(parameterMapping);
        }
        return parameterMapping;
    }


    @Override
    public ParameterMapping updateImpl(ParameterMapping parameterMapping)
    {
        boolean isNew = parameterMapping.isNew();
        if (!(parameterMapping instanceof ParameterMappingModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(parameterMapping.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(parameterMapping);
                throw new IllegalArgumentException("Implement ModelWrapper in parameterMapping proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ParameterMapping implementation " + parameterMapping.getClass());
        }
        ParameterMappingModelImpl parameterMappingModelImpl = (ParameterMappingModelImpl) parameterMapping;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(parameterMapping);
            }
            else
            {
                parameterMapping = (ParameterMapping) session.merge(parameterMapping);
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
        entityCache.putResult(ParameterMappingImpl.class, parameterMappingModelImpl, false, true);
        if (isNew)
        {
            parameterMapping.setNew(false);
        }
        parameterMapping.resetOriginalValues();
        return parameterMapping;
    }


    /**
     * Returns the parameter mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the parameter mapping
     * @return the parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchParameterMappingException
    {
        ParameterMapping parameterMapping = fetchByPrimaryKey(primaryKey);
        if (parameterMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchParameterMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return parameterMapping;
    }


    /**
     * Returns the parameter mapping with the primary key or throws a
     * <code>NoSuchParameterMappingException</code> if it could not be found.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping
     * @throws NoSuchParameterMappingException if a parameter mapping with the primary key
     *             could not be found
     */
    @Override
    public ParameterMapping findByPrimaryKey(long parameterMappingIndex) throws NoSuchParameterMappingException
    {
        return findByPrimaryKey((Serializable) parameterMappingIndex);
    }


    /**
     * Returns the parameter mapping with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param parameterMappingIndex the primary key of the parameter mapping
     * @return the parameter mapping, or <code>null</code> if a parameter mapping with the
     *         primary key could not be found
     */
    @Override
    public ParameterMapping fetchByPrimaryKey(long parameterMappingIndex)
    {
        return fetchByPrimaryKey((Serializable) parameterMappingIndex);
    }


    /**
     * Returns all the parameter mappings.
     *
     * @return the parameter mappings
     */
    @Override
    public List<ParameterMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @return the range of parameter mappings
     */
    @Override
    public List<ParameterMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of parameter mappings
     */
    @Override
    public List<ParameterMapping> findAll(int start, int end, OrderByComparator<ParameterMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the parameter mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ParameterMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of parameter mappings
     * @param end the upper bound of the range of parameter mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of parameter mappings
     */
    @Override
    public List<ParameterMapping> findAll(int start, int end, OrderByComparator<ParameterMapping> orderByComparator, boolean useFinderCache)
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
        List<ParameterMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ParameterMapping>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PARAMETERMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PARAMETERMAPPING;
                sql = sql.concat(ParameterMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ParameterMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the parameter mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ParameterMapping parameterMapping : findAll())
        {
            remove(parameterMapping);
        }
    }


    /**
     * Returns the number of parameter mappings.
     *
     * @return the number of parameter mappings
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
                Query query = session.createQuery(_SQL_COUNT_PARAMETERMAPPING);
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
        return "parameterMappingIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PARAMETERMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ParameterMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the parameter mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ParameterMappingModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByProvisioningTargetAndServiceParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByProvisioningTargetAndServiceParameter", new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"provisioningTargetIndex", "serviceParameterIndex"}, true);
        _finderPathWithoutPaginationFindByProvisioningTargetAndServiceParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByProvisioningTargetAndServiceParameter", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"provisioningTargetIndex", "serviceParameterIndex"}, true);
        _finderPathCountByProvisioningTargetAndServiceParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByProvisioningTargetAndServiceParameter", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"provisioningTargetIndex", "serviceParameterIndex"}, false);
        _finderPathWithPaginationFindByServiceParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceParameter",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceParameterIndex"}, true);
        _finderPathWithoutPaginationFindByServiceParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByServiceParameter",
                new String[]{Long.class.getName()}, new String[]{"serviceParameterIndex"}, true);
        _finderPathCountByServiceParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceParameter",
                new String[]{Long.class.getName()}, new String[]{"serviceParameterIndex"}, false);
        _finderPathWithPaginationFindByProvisioningTargetIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByProvisioningTargetIndex",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"provisioningTargetIndex"}, true);
        _finderPathWithoutPaginationFindByProvisioningTargetIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByProvisioningTargetIndex", new String[]{Long.class.getName()}, new String[]{"provisioningTargetIndex"}, true);
        _finderPathCountByProvisioningTargetIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByProvisioningTargetIndex",
                new String[]{Long.class.getName()}, new String[]{"provisioningTargetIndex"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(ParameterMappingImpl.class.getName());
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
    private static final String _SQL_SELECT_PARAMETERMAPPING = "SELECT parameterMapping FROM ParameterMapping parameterMapping";
    private static final String _SQL_SELECT_PARAMETERMAPPING_WHERE = "SELECT parameterMapping FROM ParameterMapping parameterMapping WHERE ";
    private static final String _SQL_COUNT_PARAMETERMAPPING = "SELECT COUNT(parameterMapping) FROM ParameterMapping parameterMapping";
    private static final String _SQL_COUNT_PARAMETERMAPPING_WHERE = "SELECT COUNT(parameterMapping) FROM ParameterMapping parameterMapping WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "parameterMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ParameterMapping exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ParameterMapping exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ParameterMappingPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ParameterMappingModelArgumentsResolver implements ArgumentsResolver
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
            ParameterMappingModelImpl parameterMappingModelImpl = (ParameterMappingModelImpl) baseModel;
            long columnBitmask = parameterMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(parameterMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= parameterMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(parameterMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ParameterMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ParameterMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ParameterMappingModelImpl parameterMappingModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = parameterMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = parameterMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}