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
package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.exception.NoSuchPipelineOperationsException;
import com.alepo.se.administrator.model.PipelineOperations;
import com.alepo.se.administrator.model.PipelineOperationsTable;
import com.alepo.se.administrator.model.impl.PipelineOperationsImpl;
import com.alepo.se.administrator.model.impl.PipelineOperationsModelImpl;
import com.alepo.se.administrator.service.persistence.PipelineOperationsPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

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
 * The persistence implementation for the pipeline operations service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PipelineOperationsPersistence.class, BasePersistence.class})
public class PipelineOperationsPersistenceImpl extends BasePersistenceImpl<PipelineOperations> implements PipelineOperationsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PipelineOperationsUtil</code> to access the pipeline operations persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PipelineOperationsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByOperationName;
    private FinderPath _finderPathCountByOperationName;


    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or throws a <code>NoSuchPipelineOperationsException</code> if it could not be
     * found.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the matching pipeline operations
     * @throws NoSuchPipelineOperationsException if a matching pipeline operations could
     *             not be found
     */
    @Override
    public PipelineOperations findByOperationName(String operationName, long companyId) throws NoSuchPipelineOperationsException
    {
        PipelineOperations pipelineOperations = fetchByOperationName(operationName, companyId);
        if (pipelineOperations == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("operationName=");
            sb.append(operationName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchPipelineOperationsException(sb.toString());
        }
        return pipelineOperations;
    }


    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    @Override
    public PipelineOperations fetchByOperationName(String operationName, long companyId)
    {
        return fetchByOperationName(operationName, companyId, true);
    }


    /**
     * Returns the pipeline operations where operationName = &#63; and companyId = &#63;
     * or returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    @Override
    public PipelineOperations fetchByOperationName(String operationName, long companyId, boolean useFinderCache)
    {
        operationName = Objects.toString(operationName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{operationName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByOperationName, finderArgs);
        }
        if (result instanceof PipelineOperations)
        {
            PipelineOperations pipelineOperations = (PipelineOperations) result;
            if (!Objects.equals(operationName, pipelineOperations.getOperationName()) || (companyId != pipelineOperations.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_PIPELINEOPERATIONS_WHERE);
            boolean bindOperationName = false;
            if (operationName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_OPERATIONNAME_OPERATIONNAME_3);
            }
            else
            {
                bindOperationName = true;
                sb.append(_FINDER_COLUMN_OPERATIONNAME_OPERATIONNAME_2);
            }
            sb.append(_FINDER_COLUMN_OPERATIONNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindOperationName)
                {
                    queryPos.add(operationName);
                }
                queryPos.add(companyId);
                List<PipelineOperations> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByOperationName, finderArgs, list);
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
                                finderArgs = new Object[]{operationName, companyId};
                            }
                            _log.warn("PipelineOperationsPersistenceImpl.fetchByOperationName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    PipelineOperations pipelineOperations = list.get(0);
                    result = pipelineOperations;
                    cacheResult(pipelineOperations);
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
            return (PipelineOperations) result;
        }
    }


    /**
     * Removes the pipeline operations where operationName = &#63; and companyId = &#63;
     * from the database.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the pipeline operations that was removed
     */
    @Override
    public PipelineOperations removeByOperationName(String operationName, long companyId) throws NoSuchPipelineOperationsException
    {
        PipelineOperations pipelineOperations = findByOperationName(operationName, companyId);
        return remove(pipelineOperations);
    }


    /**
     * Returns the number of pipeline operationses where operationName = &#63; and
     * companyId = &#63;.
     *
     * @param operationName the operation name
     * @param companyId the company ID
     * @return the number of matching pipeline operationses
     */
    @Override
    public int countByOperationName(String operationName, long companyId)
    {
        operationName = Objects.toString(operationName, "");
        FinderPath finderPath = _finderPathCountByOperationName;
        Object[] finderArgs = new Object[]{operationName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PIPELINEOPERATIONS_WHERE);
            boolean bindOperationName = false;
            if (operationName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_OPERATIONNAME_OPERATIONNAME_3);
            }
            else
            {
                bindOperationName = true;
                sb.append(_FINDER_COLUMN_OPERATIONNAME_OPERATIONNAME_2);
            }
            sb.append(_FINDER_COLUMN_OPERATIONNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindOperationName)
                {
                    queryPos.add(operationName);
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

    private static final String _FINDER_COLUMN_OPERATIONNAME_OPERATIONNAME_2 = "pipelineOperations.operationName = ? AND ";
    private static final String _FINDER_COLUMN_OPERATIONNAME_OPERATIONNAME_3 = "(pipelineOperations.operationName IS NULL OR pipelineOperations.operationName = '') AND ";
    private static final String _FINDER_COLUMN_OPERATIONNAME_COMPANYID_2 = "pipelineOperations.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the pipeline operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching pipeline operationses
     */
    @Override
    public List<PipelineOperations> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the pipeline operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @return the range of matching pipeline operationses
     */
    @Override
    public List<PipelineOperations> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the pipeline operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching pipeline operationses
     */
    @Override
    public List<PipelineOperations> findByCompanyId(long companyId, int start, int end, OrderByComparator<PipelineOperations> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the pipeline operationses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching pipeline operationses
     */
    @Override
    public List<PipelineOperations> findByCompanyId(long companyId, int start, int end, OrderByComparator<PipelineOperations> orderByComparator,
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
        List<PipelineOperations> list = null;
        if (useFinderCache)
        {
            list = (List<PipelineOperations>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PipelineOperations pipelineOperations : list)
                {
                    if (companyId != pipelineOperations.getCompanyId())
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
            sb.append(_SQL_SELECT_PIPELINEOPERATIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PipelineOperationsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PipelineOperations>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline operations
     * @throws NoSuchPipelineOperationsException if a matching pipeline operations could
     *             not be found
     */
    @Override
    public PipelineOperations findByCompanyId_First(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
            throws NoSuchPipelineOperationsException
    {
        PipelineOperations pipelineOperations = fetchByCompanyId_First(companyId, orderByComparator);
        if (pipelineOperations != null)
        {
            return pipelineOperations;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPipelineOperationsException(sb.toString());
    }


    /**
     * Returns the first pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    @Override
    public PipelineOperations fetchByCompanyId_First(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
    {
        List<PipelineOperations> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline operations
     * @throws NoSuchPipelineOperationsException if a matching pipeline operations could
     *             not be found
     */
    @Override
    public PipelineOperations findByCompanyId_Last(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
            throws NoSuchPipelineOperationsException
    {
        PipelineOperations pipelineOperations = fetchByCompanyId_Last(companyId, orderByComparator);
        if (pipelineOperations != null)
        {
            return pipelineOperations;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPipelineOperationsException(sb.toString());
    }


    /**
     * Returns the last pipeline operations in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching pipeline operations, or <code>null</code> if a matching
     *         pipeline operations could not be found
     */
    @Override
    public PipelineOperations fetchByCompanyId_Last(long companyId, OrderByComparator<PipelineOperations> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PipelineOperations> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the pipeline operationses before and after the current pipeline operations
     * in the ordered set where companyId = &#63;.
     *
     * @param operationIndex the primary key of the current pipeline operations
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next pipeline operations
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    @Override
    public PipelineOperations[] findByCompanyId_PrevAndNext(long operationIndex, long companyId,
            OrderByComparator<PipelineOperations> orderByComparator) throws NoSuchPipelineOperationsException
    {
        PipelineOperations pipelineOperations = findByPrimaryKey(operationIndex);
        Session session = null;
        try
        {
            session = openSession();
            PipelineOperations[] array = new PipelineOperationsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, pipelineOperations, companyId, orderByComparator, true);
            array[1] = pipelineOperations;
            array[2] = getByCompanyId_PrevAndNext(session, pipelineOperations, companyId, orderByComparator, false);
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


    protected PipelineOperations getByCompanyId_PrevAndNext(Session session, PipelineOperations pipelineOperations, long companyId,
            OrderByComparator<PipelineOperations> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PIPELINEOPERATIONS_WHERE);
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
            sb.append(PipelineOperationsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(pipelineOperations))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PipelineOperations> list = query.list();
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
     * Removes all the pipeline operationses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PipelineOperations pipelineOperations : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(pipelineOperations);
        }
    }


    /**
     * Returns the number of pipeline operationses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching pipeline operationses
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
            sb.append(_SQL_COUNT_PIPELINEOPERATIONS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "pipelineOperations.companyId = ?";


    public PipelineOperationsPersistenceImpl()
    {
        setModelClass(PipelineOperations.class);
        setModelImplClass(PipelineOperationsImpl.class);
        setModelPKClass(long.class);
        setTable(PipelineOperationsTable.INSTANCE);
    }


    /**
     * Caches the pipeline operations in the entity cache if it is enabled.
     *
     * @param pipelineOperations the pipeline operations
     */
    @Override
    public void cacheResult(PipelineOperations pipelineOperations)
    {
        entityCache.putResult(PipelineOperationsImpl.class, pipelineOperations.getPrimaryKey(), pipelineOperations);
        finderCache.putResult(_finderPathFetchByOperationName, new Object[]{pipelineOperations.getOperationName(), pipelineOperations.getCompanyId()},
                pipelineOperations);
    }


    /**
     * Caches the pipeline operationses in the entity cache if it is enabled.
     *
     * @param pipelineOperationses the pipeline operationses
     */
    @Override
    public void cacheResult(List<PipelineOperations> pipelineOperationses)
    {
        for (PipelineOperations pipelineOperations : pipelineOperationses)
        {
            if (entityCache.getResult(PipelineOperationsImpl.class, pipelineOperations.getPrimaryKey()) == null)
            {
                cacheResult(pipelineOperations);
            }
        }
    }


    /**
     * Clears the cache for all pipeline operationses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PipelineOperationsImpl.class);
        finderCache.clearCache(PipelineOperationsImpl.class);
    }


    /**
     * Clears the cache for the pipeline operations.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PipelineOperations pipelineOperations)
    {
        entityCache.removeResult(PipelineOperationsImpl.class, pipelineOperations);
    }


    @Override
    public void clearCache(List<PipelineOperations> pipelineOperationses)
    {
        for (PipelineOperations pipelineOperations : pipelineOperationses)
        {
            entityCache.removeResult(PipelineOperationsImpl.class, pipelineOperations);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PipelineOperationsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PipelineOperationsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(PipelineOperationsModelImpl pipelineOperationsModelImpl)
    {
        Object[] args = new Object[]{pipelineOperationsModelImpl.getOperationName(), pipelineOperationsModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByOperationName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByOperationName, args, pipelineOperationsModelImpl);
    }


    /**
     * Creates a new pipeline operations with the primary key. Does not add the pipeline
     * operations to the database.
     *
     * @param operationIndex the primary key for the new pipeline operations
     * @return the new pipeline operations
     */
    @Override
    public PipelineOperations create(long operationIndex)
    {
        PipelineOperations pipelineOperations = new PipelineOperationsImpl();
        pipelineOperations.setNew(true);
        pipelineOperations.setPrimaryKey(operationIndex);
        pipelineOperations.setCompanyId(CompanyThreadLocal.getCompanyId());
        return pipelineOperations;
    }


    /**
     * Removes the pipeline operations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations that was removed
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    @Override
    public PipelineOperations remove(long operationIndex) throws NoSuchPipelineOperationsException
    {
        return remove((Serializable) operationIndex);
    }


    /**
     * Removes the pipeline operations with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the pipeline operations
     * @return the pipeline operations that was removed
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    @Override
    public PipelineOperations remove(Serializable primaryKey) throws NoSuchPipelineOperationsException
    {
        Session session = null;
        try
        {
            session = openSession();
            PipelineOperations pipelineOperations = (PipelineOperations) session.get(PipelineOperationsImpl.class, primaryKey);
            if (pipelineOperations == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPipelineOperationsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(pipelineOperations);
        }
        catch (NoSuchPipelineOperationsException noSuchEntityException)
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
    protected PipelineOperations removeImpl(PipelineOperations pipelineOperations)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(pipelineOperations))
            {
                pipelineOperations = (PipelineOperations) session.get(PipelineOperationsImpl.class, pipelineOperations.getPrimaryKeyObj());
            }
            if (pipelineOperations != null)
            {
                session.delete(pipelineOperations);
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
        if (pipelineOperations != null)
        {
            clearCache(pipelineOperations);
        }
        return pipelineOperations;
    }


    @Override
    public PipelineOperations updateImpl(PipelineOperations pipelineOperations)
    {
        boolean isNew = pipelineOperations.isNew();
        if (!(pipelineOperations instanceof PipelineOperationsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(pipelineOperations.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(pipelineOperations);
                throw new IllegalArgumentException("Implement ModelWrapper in pipelineOperations proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PipelineOperations implementation " + pipelineOperations.getClass());
        }
        PipelineOperationsModelImpl pipelineOperationsModelImpl = (PipelineOperationsModelImpl) pipelineOperations;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(pipelineOperations);
            }
            else
            {
                pipelineOperations = (PipelineOperations) session.merge(pipelineOperations);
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
        entityCache.putResult(PipelineOperationsImpl.class, pipelineOperationsModelImpl, false, true);
        cacheUniqueFindersCache(pipelineOperationsModelImpl);
        if (isNew)
        {
            pipelineOperations.setNew(false);
        }
        pipelineOperations.resetOriginalValues();
        return pipelineOperations;
    }


    /**
     * Returns the pipeline operations with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    @Override
    public PipelineOperations findByPrimaryKey(Serializable primaryKey) throws NoSuchPipelineOperationsException
    {
        PipelineOperations pipelineOperations = fetchByPrimaryKey(primaryKey);
        if (pipelineOperations == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPipelineOperationsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return pipelineOperations;
    }


    /**
     * Returns the pipeline operations with the primary key or throws a
     * <code>NoSuchPipelineOperationsException</code> if it could not be found.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations
     * @throws NoSuchPipelineOperationsException if a pipeline operations with the primary
     *             key could not be found
     */
    @Override
    public PipelineOperations findByPrimaryKey(long operationIndex) throws NoSuchPipelineOperationsException
    {
        return findByPrimaryKey((Serializable) operationIndex);
    }


    /**
     * Returns the pipeline operations with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param operationIndex the primary key of the pipeline operations
     * @return the pipeline operations, or <code>null</code> if a pipeline operations with
     *         the primary key could not be found
     */
    @Override
    public PipelineOperations fetchByPrimaryKey(long operationIndex)
    {
        return fetchByPrimaryKey((Serializable) operationIndex);
    }


    /**
     * Returns all the pipeline operationses.
     *
     * @return the pipeline operationses
     */
    @Override
    public List<PipelineOperations> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the pipeline operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @return the range of pipeline operationses
     */
    @Override
    public List<PipelineOperations> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the pipeline operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of pipeline operationses
     */
    @Override
    public List<PipelineOperations> findAll(int start, int end, OrderByComparator<PipelineOperations> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the pipeline operationses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PipelineOperationsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of pipeline operationses
     * @param end the upper bound of the range of pipeline operationses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of pipeline operationses
     */
    @Override
    public List<PipelineOperations> findAll(int start, int end, OrderByComparator<PipelineOperations> orderByComparator, boolean useFinderCache)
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
        List<PipelineOperations> list = null;
        if (useFinderCache)
        {
            list = (List<PipelineOperations>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PIPELINEOPERATIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PIPELINEOPERATIONS;
                sql = sql.concat(PipelineOperationsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PipelineOperations>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the pipeline operationses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PipelineOperations pipelineOperations : findAll())
        {
            remove(pipelineOperations);
        }
    }


    /**
     * Returns the number of pipeline operationses.
     *
     * @return the number of pipeline operationses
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
                Query query = session.createQuery(_SQL_COUNT_PIPELINEOPERATIONS);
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
        return "operationIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PIPELINEOPERATIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PipelineOperationsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the pipeline operations persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new PipelineOperationsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByOperationName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByOperationName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"operationName", "companyId"}, true);
        _finderPathCountByOperationName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByOperationName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"operationName", "companyId"}, false);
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
        entityCache.removeCache(PipelineOperationsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = administratorPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_PIPELINEOPERATIONS = "SELECT pipelineOperations FROM PipelineOperations pipelineOperations";
    private static final String _SQL_SELECT_PIPELINEOPERATIONS_WHERE = "SELECT pipelineOperations FROM PipelineOperations pipelineOperations WHERE ";
    private static final String _SQL_COUNT_PIPELINEOPERATIONS = "SELECT COUNT(pipelineOperations) FROM PipelineOperations pipelineOperations";
    private static final String _SQL_COUNT_PIPELINEOPERATIONS_WHERE = "SELECT COUNT(pipelineOperations) FROM PipelineOperations pipelineOperations WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "pipelineOperations.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PipelineOperations exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PipelineOperations exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PipelineOperationsPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PipelineOperationsModelArgumentsResolver implements ArgumentsResolver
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
            PipelineOperationsModelImpl pipelineOperationsModelImpl = (PipelineOperationsModelImpl) baseModel;
            long columnBitmask = pipelineOperationsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(pipelineOperationsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= pipelineOperationsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(pipelineOperationsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PipelineOperationsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PipelineOperationsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PipelineOperationsModelImpl pipelineOperationsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = pipelineOperationsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = pipelineOperationsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}