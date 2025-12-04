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

import com.alepo.se.crm.pc.exception.NoSuchServiceParametersException;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.ServiceParametersTable;
import com.alepo.se.crm.pc.model.impl.ServiceParametersImpl;
import com.alepo.se.crm.pc.model.impl.ServiceParametersModelImpl;
import com.alepo.se.crm.pc.service.persistence.ServiceParametersPersistence;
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
 * The persistence implementation for the service parameters service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServiceParametersPersistence.class, BasePersistence.class})
public class ServiceParametersPersistenceImpl extends BasePersistenceImpl<ServiceParameters> implements ServiceParametersPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServiceParametersUtil</code> to access the service parameters persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServiceParametersImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByOverridenAllParameter;
    private FinderPath _finderPathWithoutPaginationFindByOverridenAllParameter;
    private FinderPath _finderPathCountByOverridenAllParameter;


    /**
     * Returns all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service parameterses where serviceIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end)
    {
        return findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByOverridenAllParameter;
                finderArgs = new Object[]{serviceIndex, serviceOptionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByOverridenAllParameter;
            finderArgs = new Object[]{serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceParameters serviceParameters : list)
                {
                    if ((serviceIndex != serviceParameters.getServiceIndex()) || (serviceOptionIndex != serviceParameters.getServiceOptionIndex())
                            || (companyId != serviceParameters.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(companyId);
                list = (List<ServiceParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByOverridenAllParameter_First(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByOverridenAllParameter_First(serviceIndex, serviceOptionIndex, companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByOverridenAllParameter_First(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        List<ServiceParameters> list = findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByOverridenAllParameter_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByOverridenAllParameter_Last(serviceIndex, serviceOptionIndex, companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByOverridenAllParameter_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        int count = countByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceParameters> list = findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIndex = &#63; and serviceOptionIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters[] findByOverridenAllParameter_PrevAndNext(long serviceParameterIndex, int serviceIndex, int serviceOptionIndex,
            long companyId, OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByPrimaryKey(serviceParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceParameters[] array = new ServiceParametersImpl[3];
            array[0] = getByOverridenAllParameter_PrevAndNext(session, serviceParameters, serviceIndex, serviceOptionIndex, companyId,
                    orderByComparator, true);
            array[1] = serviceParameters;
            array[2] = getByOverridenAllParameter_PrevAndNext(session, serviceParameters, serviceIndex, serviceOptionIndex, companyId,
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


    protected ServiceParameters getByOverridenAllParameter_PrevAndNext(Session session, ServiceParameters serviceParameters, int serviceIndex,
            int serviceOptionIndex, long companyId, OrderByComparator<ServiceParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
        sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEINDEX_2);
        sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_COMPANYID_2);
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
            sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceIndex);
        queryPos.add(serviceOptionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceParameters> list = query.list();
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
     * Removes all the service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        for (ServiceParameters serviceParameters : findByOverridenAllParameter(serviceIndex, serviceOptionIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(serviceParameters);
        }
    }


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    @Override
    public int countByOverridenAllParameter(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByOverridenAllParameter;
        Object[] finderArgs = new Object[]{serviceIndex, serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENALLPARAMETER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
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

    private static final String _FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEINDEX_2 = "serviceParameters.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_OVERRIDENALLPARAMETER_SERVICEOPTIONINDEX_2 = "serviceParameters.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_OVERRIDENALLPARAMETER_COMPANYID_2 = "serviceParameters.companyId = ?";
    private FinderPath _finderPathFetchByOverridenParameterName;
    private FinderPath _finderPathCountByOverridenParameterName;


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId);
        if (serviceParameters == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("parameterName=");
            sb.append(parameterName);
            sb.append(", serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", serviceOptionIndex=");
            sb.append(serviceOptionIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceParametersException(sb.toString());
        }
        return serviceParameters;
    }


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found. Uses the finder cache.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    @Override
    public ServiceParameters fetchByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return fetchByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId, true);
    }


    /**
     * Returns the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; or returns <code>null</code>
     * if it could not be found, optionally using the finder cache.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    @Override
    public ServiceParameters fetchByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId,
            boolean useFinderCache)
    {
        parameterName = Objects.toString(parameterName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{parameterName, serviceIndex, serviceOptionIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByOverridenParameterName, finderArgs);
        }
        if (result instanceof ServiceParameters)
        {
            ServiceParameters serviceParameters = (ServiceParameters) result;
            if (!Objects.equals(parameterName, serviceParameters.getParameterName()) || (serviceIndex != serviceParameters.getServiceIndex())
                    || (serviceOptionIndex != serviceParameters.getServiceOptionIndex()) || (companyId != serviceParameters.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            boolean bindParameterName = false;
            if (parameterName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_PARAMETERNAME_3);
            }
            else
            {
                bindParameterName = true;
                sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_PARAMETERNAME_2);
            }
            sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindParameterName)
                {
                    queryPos.add(parameterName);
                }
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(companyId);
                List<ServiceParameters> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByOverridenParameterName, finderArgs, list);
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
                                finderArgs = new Object[]{parameterName, serviceIndex, serviceOptionIndex, companyId};
                            }
                            _log.warn(
                                    "ServiceParametersPersistenceImpl.fetchByOverridenParameterName(String, int, int, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceParameters serviceParameters = list.get(0);
                    result = serviceParameters;
                    cacheResult(serviceParameters);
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
            return (ServiceParameters) result;
        }
    }


    /**
     * Removes the service parameters where parameterName = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the service parameters that was removed
     */
    @Override
    public ServiceParameters removeByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByOverridenParameterName(parameterName, serviceIndex, serviceOptionIndex, companyId);
        return remove(serviceParameters);
    }


    /**
     * Returns the number of service parameterses where parameterName = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param parameterName the parameter name
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    @Override
    public int countByOverridenParameterName(String parameterName, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        parameterName = Objects.toString(parameterName, "");
        FinderPath finderPath = _finderPathCountByOverridenParameterName;
        Object[] finderArgs = new Object[]{parameterName, serviceIndex, serviceOptionIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
            boolean bindParameterName = false;
            if (parameterName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_PARAMETERNAME_3);
            }
            else
            {
                bindParameterName = true;
                sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_PARAMETERNAME_2);
            }
            sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_OVERRIDENPARAMETERNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindParameterName)
                {
                    queryPos.add(parameterName);
                }
                queryPos.add(serviceIndex);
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

    private static final String _FINDER_COLUMN_OVERRIDENPARAMETERNAME_PARAMETERNAME_2 = "serviceParameters.parameterName = ? AND ";
    private static final String _FINDER_COLUMN_OVERRIDENPARAMETERNAME_PARAMETERNAME_3 = "(serviceParameters.parameterName IS NULL OR serviceParameters.parameterName = '') AND ";
    private static final String _FINDER_COLUMN_OVERRIDENPARAMETERNAME_SERVICEINDEX_2 = "serviceParameters.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_OVERRIDENPARAMETERNAME_SERVICEOPTIONINDEX_2 = "serviceParameters.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_OVERRIDENPARAMETERNAME_COMPANYID_2 = "serviceParameters.companyId = ?";
    private FinderPath _finderPathFetchByServiceAndOptionIndex;
    private FinderPath _finderPathCountByServiceAndOptionIndex;


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId);
        if (serviceParameters == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", serviceOptionIndex=");
            sb.append(serviceOptionIndex);
            sb.append(", serviceTransactionColumn=");
            sb.append(serviceTransactionColumn);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServiceParametersException(sb.toString());
        }
        return serviceParameters;
    }


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    @Override
    public ServiceParameters fetchByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
    {
        return fetchByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId, true);
    }


    /**
     * Returns the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching service parameters, or <code>null</code> if a matching service
     *         parameters could not be found
     */
    @Override
    public ServiceParameters fetchByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId,
            boolean useFinderCache)
    {
        serviceTransactionColumn = Objects.toString(serviceTransactionColumn, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByServiceAndOptionIndex, finderArgs);
        }
        if (result instanceof ServiceParameters)
        {
            ServiceParameters serviceParameters = (ServiceParameters) result;
            if ((serviceIndex != serviceParameters.getServiceIndex()) || (serviceOptionIndex != serviceParameters.getServiceOptionIndex())
                    || !Objects.equals(serviceTransactionColumn, serviceParameters.getServiceTransactionColumn())
                    || (companyId != serviceParameters.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICEOPTIONINDEX_2);
            boolean bindServiceTransactionColumn = false;
            if (serviceTransactionColumn.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICETRANSACTIONCOLUMN_3);
            }
            else
            {
                bindServiceTransactionColumn = true;
                sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICETRANSACTIONCOLUMN_2);
            }
            sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                if (bindServiceTransactionColumn)
                {
                    queryPos.add(serviceTransactionColumn);
                }
                queryPos.add(companyId);
                List<ServiceParameters> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByServiceAndOptionIndex, finderArgs, list);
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
                                finderArgs = new Object[]{serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId};
                            }
                            _log.warn(
                                    "ServiceParametersPersistenceImpl.fetchByServiceAndOptionIndex(int, int, String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServiceParameters serviceParameters = list.get(0);
                    result = serviceParameters;
                    cacheResult(serviceParameters);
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
            return (ServiceParameters) result;
        }
    }


    /**
     * Removes the service parameters where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and serviceTransactionColumn = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the service parameters that was removed
     */
    @Override
    public ServiceParameters removeByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByServiceAndOptionIndex(serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId);
        return remove(serviceParameters);
    }


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and serviceTransactionColumn = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param serviceTransactionColumn the service transaction column
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    @Override
    public int countByServiceAndOptionIndex(int serviceIndex, int serviceOptionIndex, String serviceTransactionColumn, long companyId)
    {
        serviceTransactionColumn = Objects.toString(serviceTransactionColumn, "");
        FinderPath finderPath = _finderPathCountByServiceAndOptionIndex;
        Object[] finderArgs = new Object[]{serviceIndex, serviceOptionIndex, serviceTransactionColumn, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICEOPTIONINDEX_2);
            boolean bindServiceTransactionColumn = false;
            if (serviceTransactionColumn.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICETRANSACTIONCOLUMN_3);
            }
            else
            {
                bindServiceTransactionColumn = true;
                sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICETRANSACTIONCOLUMN_2);
            }
            sb.append(_FINDER_COLUMN_SERVICEANDOPTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                if (bindServiceTransactionColumn)
                {
                    queryPos.add(serviceTransactionColumn);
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

    private static final String _FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICEINDEX_2 = "serviceParameters.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICEOPTIONINDEX_2 = "serviceParameters.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICETRANSACTIONCOLUMN_2 = "serviceParameters.serviceTransactionColumn = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDOPTIONINDEX_SERVICETRANSACTIONCOLUMN_3 = "(serviceParameters.serviceTransactionColumn IS NULL OR serviceParameters.serviceTransactionColumn = '') AND ";
    private static final String _FINDER_COLUMN_SERVICEANDOPTIONINDEX_COMPANYID_2 = "serviceParameters.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByInventoryType;
    private FinderPath _finderPathWithoutPaginationFindByInventoryType;
    private FinderPath _finderPathCountByInventoryType;


    /**
     * Returns all the service parameterses where inventoryTypeIndex = &#63; and companyId
     * = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId)
    {
        return findByInventoryType(inventoryTypeIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service parameterses where inventoryTypeIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end)
    {
        return findByInventoryType(inventoryTypeIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service parameterses where inventoryTypeIndex =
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return findByInventoryType(inventoryTypeIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service parameterses where inventoryTypeIndex =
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByInventoryType(int inventoryTypeIndex, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByInventoryType;
                finderArgs = new Object[]{inventoryTypeIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByInventoryType;
            finderArgs = new Object[]{inventoryTypeIndex, companyId, start, end, orderByComparator};
        }
        List<ServiceParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceParameters serviceParameters : list)
                {
                    if ((inventoryTypeIndex != serviceParameters.getInventoryTypeIndex()) || (companyId != serviceParameters.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYTYPE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
                queryPos.add(companyId);
                list = (List<ServiceParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByInventoryType_First(int inventoryTypeIndex, long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByInventoryType_First(inventoryTypeIndex, companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the first service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByInventoryType_First(int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        List<ServiceParameters> list = findByInventoryType(inventoryTypeIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByInventoryType_Last(int inventoryTypeIndex, long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByInventoryType_Last(inventoryTypeIndex, companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("inventoryTypeIndex=");
        sb.append(inventoryTypeIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the last service parameters in the ordered set where inventoryTypeIndex =
     * &#63; and companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByInventoryType_Last(int inventoryTypeIndex, long companyId, OrderByComparator<ServiceParameters> orderByComparator)
    {
        int count = countByInventoryType(inventoryTypeIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceParameters> list = findByInventoryType(inventoryTypeIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where inventoryTypeIndex = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters[] findByInventoryType_PrevAndNext(long serviceParameterIndex, int inventoryTypeIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByPrimaryKey(serviceParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceParameters[] array = new ServiceParametersImpl[3];
            array[0] = getByInventoryType_PrevAndNext(session, serviceParameters, inventoryTypeIndex, companyId, orderByComparator, true);
            array[1] = serviceParameters;
            array[2] = getByInventoryType_PrevAndNext(session, serviceParameters, inventoryTypeIndex, companyId, orderByComparator, false);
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


    protected ServiceParameters getByInventoryType_PrevAndNext(Session session, ServiceParameters serviceParameters, int inventoryTypeIndex,
            long companyId, OrderByComparator<ServiceParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
        sb.append(_FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2);
        sb.append(_FINDER_COLUMN_INVENTORYTYPE_COMPANYID_2);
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
            sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(inventoryTypeIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceParameters> list = query.list();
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
     * Removes all the service parameterses where inventoryTypeIndex = &#63; and companyId
     * = &#63; from the database.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     */
    @Override
    public void removeByInventoryType(int inventoryTypeIndex, long companyId)
    {
        for (ServiceParameters serviceParameters : findByInventoryType(inventoryTypeIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceParameters);
        }
    }


    /**
     * Returns the number of service parameterses where inventoryTypeIndex = &#63; and
     * companyId = &#63;.
     *
     * @param inventoryTypeIndex the inventory type index
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    @Override
    public int countByInventoryType(int inventoryTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByInventoryType;
        Object[] finderArgs = new Object[]{inventoryTypeIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_INVENTORYTYPE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(inventoryTypeIndex);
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

    private static final String _FINDER_COLUMN_INVENTORYTYPE_INVENTORYTYPEINDEX_2 = "serviceParameters.inventoryTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_INVENTORYTYPE_COMPANYID_2 = "serviceParameters.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionIdentifierParameter;
    private FinderPath _finderPathWithoutPaginationFindBySubscriptionIdentifierParameter;
    private FinderPath _finderPathCountBySubscriptionIdentifierParameter;


    /**
     * Returns all the service parameterses where serviceIdentifier = &#63; and companyId
     * = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    @Override
    public List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId)
    {
        return findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service parameterses where serviceIdentifier = &#63; and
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end)
    {
        return findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIdentifier =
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        return findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIdentifier =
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
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId, int start, int end,
            OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriptionIdentifierParameter;
                finderArgs = new Object[]{serviceIdentifier, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriptionIdentifierParameter;
            finderArgs = new Object[]{serviceIdentifier, companyId, start, end, orderByComparator};
        }
        List<ServiceParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceParameters serviceParameters : list)
                {
                    if ((serviceIdentifier != serviceParameters.isServiceIdentifier()) || (companyId != serviceParameters.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIdentifier);
                queryPos.add(companyId);
                list = (List<ServiceParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findBySubscriptionIdentifierParameter_First(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchBySubscriptionIdentifierParameter_First(serviceIdentifier, companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchBySubscriptionIdentifierParameter_First(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        List<ServiceParameters> list = findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findBySubscriptionIdentifierParameter_Last(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchBySubscriptionIdentifierParameter_Last(serviceIdentifier, companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchBySubscriptionIdentifierParameter_Last(boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        int count = countBySubscriptionIdentifierParameter(serviceIdentifier, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceParameters> list = findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters[] findBySubscriptionIdentifierParameter_PrevAndNext(long serviceParameterIndex, boolean serviceIdentifier,
            long companyId, OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByPrimaryKey(serviceParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceParameters[] array = new ServiceParametersImpl[3];
            array[0] = getBySubscriptionIdentifierParameter_PrevAndNext(session, serviceParameters, serviceIdentifier, companyId, orderByComparator,
                    true);
            array[1] = serviceParameters;
            array[2] = getBySubscriptionIdentifierParameter_PrevAndNext(session, serviceParameters, serviceIdentifier, companyId, orderByComparator,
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


    protected ServiceParameters getBySubscriptionIdentifierParameter_PrevAndNext(Session session, ServiceParameters serviceParameters,
            boolean serviceIdentifier, long companyId, OrderByComparator<ServiceParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2);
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
            sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceIdentifier);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceParameters> list = query.list();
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
     * Removes all the service parameterses where serviceIdentifier = &#63; and companyId
     * = &#63; from the database.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId)
    {
        for (ServiceParameters serviceParameters : findBySubscriptionIdentifierParameter(serviceIdentifier, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(serviceParameters);
        }
    }


    /**
     * Returns the number of service parameterses where serviceIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    @Override
    public int countBySubscriptionIdentifierParameter(boolean serviceIdentifier, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriptionIdentifierParameter;
        Object[] finderArgs = new Object[]{serviceIdentifier, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIdentifier);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2 = "serviceParameters.serviceIdentifier = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2 = "serviceParameters.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceAndSubscriptionIdentifierParameter;
    private FinderPath _finderPathWithoutPaginationFindByServiceAndSubscriptionIdentifierParameter;
    private FinderPath _finderPathCountByServiceAndSubscriptionIdentifierParameter;


    /**
     * Returns all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId)
    {
        return findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null);
    }


    /**
     * Returns a range of all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId,
            int start, int end)
    {
        return findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId,
            int start, int end, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service parameterses where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId,
            int start, int end, OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceAndSubscriptionIdentifierParameter;
                finderArgs = new Object[]{serviceIndex, serviceIdentifier, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceAndSubscriptionIdentifierParameter;
            finderArgs = new Object[]{serviceIndex, serviceIdentifier, companyId, start, end, orderByComparator};
        }
        List<ServiceParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceParameters serviceParameters : list)
                {
                    if ((serviceIndex != serviceParameters.getServiceIndex()) || (serviceIdentifier != serviceParameters.isServiceIdentifier())
                            || (companyId != serviceParameters.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                queryPos.add(serviceIdentifier);
                queryPos.add(companyId);
                list = (List<ServiceParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByServiceAndSubscriptionIdentifierParameter_First(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByServiceAndSubscriptionIdentifierParameter_First(serviceIndex, serviceIdentifier, companyId,
                orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the first service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByServiceAndSubscriptionIdentifierParameter_First(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        List<ServiceParameters> list = findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByServiceAndSubscriptionIdentifierParameter_Last(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByServiceAndSubscriptionIdentifierParameter_Last(serviceIndex, serviceIdentifier, companyId,
                orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceIdentifier=");
        sb.append(serviceIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the last service parameters in the ordered set where serviceIndex = &#63;
     * and serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByServiceAndSubscriptionIdentifierParameter_Last(int serviceIndex, boolean serviceIdentifier, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator)
    {
        int count = countByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceParameters> list = findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where serviceIndex = &#63; and serviceIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters[] findByServiceAndSubscriptionIdentifierParameter_PrevAndNext(long serviceParameterIndex, int serviceIndex,
            boolean serviceIdentifier, long companyId, OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByPrimaryKey(serviceParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceParameters[] array = new ServiceParametersImpl[3];
            array[0] = getByServiceAndSubscriptionIdentifierParameter_PrevAndNext(session, serviceParameters, serviceIndex, serviceIdentifier,
                    companyId, orderByComparator, true);
            array[1] = serviceParameters;
            array[2] = getByServiceAndSubscriptionIdentifierParameter_PrevAndNext(session, serviceParameters, serviceIndex, serviceIdentifier,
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


    protected ServiceParameters getByServiceAndSubscriptionIdentifierParameter_PrevAndNext(Session session, ServiceParameters serviceParameters,
            int serviceIndex, boolean serviceIdentifier, long companyId, OrderByComparator<ServiceParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2);
        sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2);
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
            sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceIndex);
        queryPos.add(serviceIdentifier);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceParameters> list = query.list();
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
     * Removes all the service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId)
    {
        for (ServiceParameters serviceParameters : findByServiceAndSubscriptionIdentifierParameter(serviceIndex, serviceIdentifier, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceParameters);
        }
    }


    /**
     * Returns the number of service parameterses where serviceIndex = &#63; and
     * serviceIdentifier = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceIdentifier the service identifier
     * @param companyId the company ID
     * @return the number of matching service parameterses
     */
    @Override
    public int countByServiceAndSubscriptionIdentifierParameter(int serviceIndex, boolean serviceIdentifier, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceAndSubscriptionIdentifierParameter;
        Object[] finderArgs = new Object[]{serviceIndex, serviceIdentifier, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                queryPos.add(serviceIdentifier);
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

    private static final String _FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEINDEX_2 = "serviceParameters.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_SERVICEIDENTIFIER_2 = "serviceParameters.serviceIdentifier = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDSUBSCRIPTIONIDENTIFIERPARAMETER_COMPANYID_2 = "serviceParameters.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the service parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service parameterses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching service parameterses
     */
    @Override
    public List<ServiceParameters> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServiceParameters> orderByComparator,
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
        List<ServiceParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceParameters>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServiceParameters serviceParameters : list)
                {
                    if (companyId != serviceParameters.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServiceParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByCompanyId_First(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByCompanyId_First(companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the first service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByCompanyId_First(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
    {
        List<ServiceParameters> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters
     * @throws NoSuchServiceParametersException if a matching service parameters could not
     *             be found
     */
    @Override
    public ServiceParameters findByCompanyId_Last(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
            throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByCompanyId_Last(companyId, orderByComparator);
        if (serviceParameters != null)
        {
            return serviceParameters;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServiceParametersException(sb.toString());
    }


    /**
     * Returns the last service parameters in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching service parameters, or <code>null</code> if a matching
     *         service parameters could not be found
     */
    @Override
    public ServiceParameters fetchByCompanyId_Last(long companyId, OrderByComparator<ServiceParameters> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServiceParameters> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the service parameterses before and after the current service parameters in
     * the ordered set where companyId = &#63;.
     *
     * @param serviceParameterIndex the primary key of the current service parameters
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters[] findByCompanyId_PrevAndNext(long serviceParameterIndex, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = findByPrimaryKey(serviceParameterIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServiceParameters[] array = new ServiceParametersImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, serviceParameters, companyId, orderByComparator, true);
            array[1] = serviceParameters;
            array[2] = getByCompanyId_PrevAndNext(session, serviceParameters, companyId, orderByComparator, false);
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


    protected ServiceParameters getByCompanyId_PrevAndNext(Session session, ServiceParameters serviceParameters, long companyId,
            OrderByComparator<ServiceParameters> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICEPARAMETERS_WHERE);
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
            sb.append(ServiceParametersModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(serviceParameters))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServiceParameters> list = query.list();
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
     * Removes all the service parameterses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServiceParameters serviceParameters : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(serviceParameters);
        }
    }


    /**
     * Returns the number of service parameterses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching service parameterses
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
            sb.append(_SQL_COUNT_SERVICEPARAMETERS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "serviceParameters.companyId = ?";


    public ServiceParametersPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("value", "defaultValue");
        dbColumnNames.put("serviceIdentifier", "isServiceIdentifier");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServiceParameters.class);
        setModelImplClass(ServiceParametersImpl.class);
        setModelPKClass(long.class);
        setTable(ServiceParametersTable.INSTANCE);
    }


    /**
     * Caches the service parameters in the entity cache if it is enabled.
     *
     * @param serviceParameters the service parameters
     */
    @Override
    public void cacheResult(ServiceParameters serviceParameters)
    {
        entityCache.putResult(ServiceParametersImpl.class, serviceParameters.getPrimaryKey(), serviceParameters);
        finderCache
                .putResult(
                        _finderPathFetchByOverridenParameterName, new Object[]{serviceParameters.getParameterName(),
                                serviceParameters.getServiceIndex(), serviceParameters.getServiceOptionIndex(), serviceParameters.getCompanyId()},
                        serviceParameters);
        finderCache.putResult(_finderPathFetchByServiceAndOptionIndex, new Object[]{serviceParameters.getServiceIndex(),
                serviceParameters.getServiceOptionIndex(), serviceParameters.getServiceTransactionColumn(), serviceParameters.getCompanyId()},
                serviceParameters);
    }


    /**
     * Caches the service parameterses in the entity cache if it is enabled.
     *
     * @param serviceParameterses the service parameterses
     */
    @Override
    public void cacheResult(List<ServiceParameters> serviceParameterses)
    {
        for (ServiceParameters serviceParameters : serviceParameterses)
        {
            if (entityCache.getResult(ServiceParametersImpl.class, serviceParameters.getPrimaryKey()) == null)
            {
                cacheResult(serviceParameters);
            }
        }
    }


    /**
     * Clears the cache for all service parameterses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ServiceParametersImpl.class);
        finderCache.clearCache(ServiceParametersImpl.class);
    }


    /**
     * Clears the cache for the service parameters.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServiceParameters serviceParameters)
    {
        entityCache.removeResult(ServiceParametersImpl.class, serviceParameters);
    }


    @Override
    public void clearCache(List<ServiceParameters> serviceParameterses)
    {
        for (ServiceParameters serviceParameters : serviceParameterses)
        {
            entityCache.removeResult(ServiceParametersImpl.class, serviceParameters);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ServiceParametersImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ServiceParametersImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ServiceParametersModelImpl serviceParametersModelImpl)
    {
        Object[] args = new Object[]{serviceParametersModelImpl.getParameterName(), serviceParametersModelImpl.getServiceIndex(),
                serviceParametersModelImpl.getServiceOptionIndex(), serviceParametersModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByOverridenParameterName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByOverridenParameterName, args, serviceParametersModelImpl);
        args = new Object[]{serviceParametersModelImpl.getServiceIndex(), serviceParametersModelImpl.getServiceOptionIndex(),
                serviceParametersModelImpl.getServiceTransactionColumn(), serviceParametersModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByServiceAndOptionIndex, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByServiceAndOptionIndex, args, serviceParametersModelImpl);
    }


    /**
     * Creates a new service parameters with the primary key. Does not add the service
     * parameters to the database.
     *
     * @param serviceParameterIndex the primary key for the new service parameters
     * @return the new service parameters
     */
    @Override
    public ServiceParameters create(long serviceParameterIndex)
    {
        ServiceParameters serviceParameters = new ServiceParametersImpl();
        serviceParameters.setNew(true);
        serviceParameters.setPrimaryKey(serviceParameterIndex);
        serviceParameters.setCompanyId(CompanyThreadLocal.getCompanyId());
        return serviceParameters;
    }


    /**
     * Removes the service parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters that was removed
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters remove(long serviceParameterIndex) throws NoSuchServiceParametersException
    {
        return remove((Serializable) serviceParameterIndex);
    }


    /**
     * Removes the service parameters with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the service parameters
     * @return the service parameters that was removed
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters remove(Serializable primaryKey) throws NoSuchServiceParametersException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServiceParameters serviceParameters = (ServiceParameters) session.get(ServiceParametersImpl.class, primaryKey);
            if (serviceParameters == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServiceParametersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(serviceParameters);
        }
        catch (NoSuchServiceParametersException noSuchEntityException)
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
    protected ServiceParameters removeImpl(ServiceParameters serviceParameters)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(serviceParameters))
            {
                serviceParameters = (ServiceParameters) session.get(ServiceParametersImpl.class, serviceParameters.getPrimaryKeyObj());
            }
            if (serviceParameters != null)
            {
                session.delete(serviceParameters);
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
        if (serviceParameters != null)
        {
            clearCache(serviceParameters);
        }
        return serviceParameters;
    }


    @Override
    public ServiceParameters updateImpl(ServiceParameters serviceParameters)
    {
        boolean isNew = serviceParameters.isNew();
        if (!(serviceParameters instanceof ServiceParametersModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(serviceParameters.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(serviceParameters);
                throw new IllegalArgumentException("Implement ModelWrapper in serviceParameters proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ServiceParameters implementation " + serviceParameters.getClass());
        }
        ServiceParametersModelImpl serviceParametersModelImpl = (ServiceParametersModelImpl) serviceParameters;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(serviceParameters);
            }
            else
            {
                serviceParameters = (ServiceParameters) session.merge(serviceParameters);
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
        entityCache.putResult(ServiceParametersImpl.class, serviceParametersModelImpl, false, true);
        cacheUniqueFindersCache(serviceParametersModelImpl);
        if (isNew)
        {
            serviceParameters.setNew(false);
        }
        serviceParameters.resetOriginalValues();
        return serviceParameters;
    }


    /**
     * Returns the service parameters with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the service parameters
     * @return the service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters findByPrimaryKey(Serializable primaryKey) throws NoSuchServiceParametersException
    {
        ServiceParameters serviceParameters = fetchByPrimaryKey(primaryKey);
        if (serviceParameters == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServiceParametersException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return serviceParameters;
    }


    /**
     * Returns the service parameters with the primary key or throws a
     * <code>NoSuchServiceParametersException</code> if it could not be found.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters
     * @throws NoSuchServiceParametersException if a service parameters with the primary
     *             key could not be found
     */
    @Override
    public ServiceParameters findByPrimaryKey(long serviceParameterIndex) throws NoSuchServiceParametersException
    {
        return findByPrimaryKey((Serializable) serviceParameterIndex);
    }


    /**
     * Returns the service parameters with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param serviceParameterIndex the primary key of the service parameters
     * @return the service parameters, or <code>null</code> if a service parameters with
     *         the primary key could not be found
     */
    @Override
    public ServiceParameters fetchByPrimaryKey(long serviceParameterIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceParameterIndex);
    }


    /**
     * Returns all the service parameterses.
     *
     * @return the service parameterses
     */
    @Override
    public List<ServiceParameters> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @return the range of service parameterses
     */
    @Override
    public List<ServiceParameters> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of service parameterses
     */
    @Override
    public List<ServiceParameters> findAll(int start, int end, OrderByComparator<ServiceParameters> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the service parameterses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServiceParametersModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of service parameterses
     * @param end the upper bound of the range of service parameterses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of service parameterses
     */
    @Override
    public List<ServiceParameters> findAll(int start, int end, OrderByComparator<ServiceParameters> orderByComparator, boolean useFinderCache)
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
        List<ServiceParameters> list = null;
        if (useFinderCache)
        {
            list = (List<ServiceParameters>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICEPARAMETERS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICEPARAMETERS;
                sql = sql.concat(ServiceParametersModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServiceParameters>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the service parameterses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServiceParameters serviceParameters : findAll())
        {
            remove(serviceParameters);
        }
    }


    /**
     * Returns the number of service parameterses.
     *
     * @return the number of service parameterses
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
                Query query = session.createQuery(_SQL_COUNT_SERVICEPARAMETERS);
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
        return "serviceParameterIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICEPARAMETERS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServiceParametersModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the service parameters persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ServiceParametersModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByOverridenAllParameter = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByOverridenAllParameter", new String[]{Integer.class.getName(), Integer.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceIndex", "serviceOptionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByOverridenAllParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByOverridenAllParameter", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"serviceIndex", "serviceOptionIndex", "companyId"}, true);
        _finderPathCountByOverridenAllParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByOverridenAllParameter",
                new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"serviceIndex", "serviceOptionIndex", "companyId"}, false);
        _finderPathFetchByOverridenParameterName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByOverridenParameterName",
                new String[]{String.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"parameterName", "serviceIndex", "serviceOptionIndex", "companyId"}, true);
        _finderPathCountByOverridenParameterName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByOverridenParameterName",
                new String[]{String.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"parameterName", "serviceIndex", "serviceOptionIndex", "companyId"}, false);
        _finderPathFetchByServiceAndOptionIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByServiceAndOptionIndex",
                new String[]{Integer.class.getName(), Integer.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"serviceIndex", "serviceOptionIndex", "serviceTransactionColumn", "companyId"}, true);
        _finderPathCountByServiceAndOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceAndOptionIndex",
                new String[]{Integer.class.getName(), Integer.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"serviceIndex", "serviceOptionIndex", "serviceTransactionColumn", "companyId"}, false);
        _finderPathWithPaginationFindByInventoryType = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByInventoryType", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"inventoryTypeIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByInventoryType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByInventoryType",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"inventoryTypeIndex", "companyId"}, true);
        _finderPathCountByInventoryType = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByInventoryType",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"inventoryTypeIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionIdentifierParameter = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriptionIdentifierParameter", new String[]{Boolean.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"isServiceIdentifier", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriptionIdentifierParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriptionIdentifierParameter", new String[]{Boolean.class.getName(), Long.class.getName()},
                new String[]{"isServiceIdentifier", "companyId"}, true);
        _finderPathCountBySubscriptionIdentifierParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriptionIdentifierParameter", new String[]{Boolean.class.getName(), Long.class.getName()},
                new String[]{"isServiceIdentifier", "companyId"}, false);
        _finderPathWithPaginationFindByServiceAndSubscriptionIdentifierParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceAndSubscriptionIdentifierParameter", new String[]{Integer.class.getName(), Boolean.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"serviceIndex", "isServiceIdentifier", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceAndSubscriptionIdentifierParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceAndSubscriptionIdentifierParameter",
                new String[]{Integer.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"serviceIndex", "isServiceIdentifier", "companyId"}, true);
        _finderPathCountByServiceAndSubscriptionIdentifierParameter = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByServiceAndSubscriptionIdentifierParameter",
                new String[]{Integer.class.getName(), Boolean.class.getName(), Long.class.getName()},
                new String[]{"serviceIndex", "isServiceIdentifier", "companyId"}, false);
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
        entityCache.removeCache(ServiceParametersImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVICEPARAMETERS = "SELECT serviceParameters FROM ServiceParameters serviceParameters";
    private static final String _SQL_SELECT_SERVICEPARAMETERS_WHERE = "SELECT serviceParameters FROM ServiceParameters serviceParameters WHERE ";
    private static final String _SQL_COUNT_SERVICEPARAMETERS = "SELECT COUNT(serviceParameters) FROM ServiceParameters serviceParameters";
    private static final String _SQL_COUNT_SERVICEPARAMETERS_WHERE = "SELECT COUNT(serviceParameters) FROM ServiceParameters serviceParameters WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "serviceParameters.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServiceParameters exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServiceParameters exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServiceParametersPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"value", "serviceIdentifier"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServiceParametersModelArgumentsResolver implements ArgumentsResolver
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
            ServiceParametersModelImpl serviceParametersModelImpl = (ServiceParametersModelImpl) baseModel;
            long columnBitmask = serviceParametersModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(serviceParametersModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= serviceParametersModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(serviceParametersModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServiceParametersImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServiceParametersTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServiceParametersModelImpl serviceParametersModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = serviceParametersModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = serviceParametersModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}