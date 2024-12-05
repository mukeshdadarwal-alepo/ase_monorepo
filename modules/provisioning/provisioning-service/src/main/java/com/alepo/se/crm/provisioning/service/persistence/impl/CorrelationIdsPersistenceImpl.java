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
package com.alepo.se.crm.provisioning.service.persistence.impl;

import com.alepo.se.crm.provisioning.exception.NoSuchCorrelationIdsException;
import com.alepo.se.crm.provisioning.model.CorrelationIds;
import com.alepo.se.crm.provisioning.model.CorrelationIdsTable;
import com.alepo.se.crm.provisioning.model.impl.CorrelationIdsImpl;
import com.alepo.se.crm.provisioning.model.impl.CorrelationIdsModelImpl;
import com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPK;
import com.alepo.se.crm.provisioning.service.persistence.CorrelationIdsPersistence;
import com.alepo.se.crm.provisioning.service.persistence.impl.constants.provisioningPersistenceConstants;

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
 * The persistence implementation for the correlation IDs service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CorrelationIdsPersistence.class, BasePersistence.class})
public class CorrelationIdsPersistenceImpl extends BasePersistenceImpl<CorrelationIds> implements CorrelationIdsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CorrelationIdsUtil</code> to access the correlation IDs persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CorrelationIdsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the correlation IDses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching correlation IDses
     */
    @Override
    public List<CorrelationIds> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of matching correlation IDses
     */
    @Override
    public List<CorrelationIds> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching correlation IDses
     */
    @Override
    public List<CorrelationIds> findByCompanyId(long companyId, int start, int end, OrderByComparator<CorrelationIds> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the correlation IDses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching correlation IDses
     */
    @Override
    public List<CorrelationIds> findByCompanyId(long companyId, int start, int end, OrderByComparator<CorrelationIds> orderByComparator,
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
        List<CorrelationIds> list = null;
        if (useFinderCache)
        {
            list = (List<CorrelationIds>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CorrelationIds correlationIds : list)
                {
                    if (companyId != correlationIds.getCompanyId())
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
            sb.append(_SQL_SELECT_CORRELATIONIDS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CorrelationIdsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CorrelationIds>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching correlation IDs
     * @throws NoSuchCorrelationIdsException if a matching correlation IDs could not be
     *             found
     */
    @Override
    public CorrelationIds findByCompanyId_First(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
            throws NoSuchCorrelationIdsException
    {
        CorrelationIds correlationIds = fetchByCompanyId_First(companyId, orderByComparator);
        if (correlationIds != null)
        {
            return correlationIds;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCorrelationIdsException(sb.toString());
    }


    /**
     * Returns the first correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching correlation IDs, or <code>null</code> if a matching
     *         correlation IDs could not be found
     */
    @Override
    public CorrelationIds fetchByCompanyId_First(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
    {
        List<CorrelationIds> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching correlation IDs
     * @throws NoSuchCorrelationIdsException if a matching correlation IDs could not be
     *             found
     */
    @Override
    public CorrelationIds findByCompanyId_Last(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
            throws NoSuchCorrelationIdsException
    {
        CorrelationIds correlationIds = fetchByCompanyId_Last(companyId, orderByComparator);
        if (correlationIds != null)
        {
            return correlationIds;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCorrelationIdsException(sb.toString());
    }


    /**
     * Returns the last correlation IDs in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching correlation IDs, or <code>null</code> if a matching
     *         correlation IDs could not be found
     */
    @Override
    public CorrelationIds fetchByCompanyId_Last(long companyId, OrderByComparator<CorrelationIds> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CorrelationIds> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the correlation IDses before and after the current correlation IDs in the
     * ordered set where companyId = &#63;.
     *
     * @param correlationIdsPK the primary key of the current correlation IDs
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    @Override
    public CorrelationIds[] findByCompanyId_PrevAndNext(CorrelationIdsPK correlationIdsPK, long companyId,
            OrderByComparator<CorrelationIds> orderByComparator) throws NoSuchCorrelationIdsException
    {
        CorrelationIds correlationIds = findByPrimaryKey(correlationIdsPK);
        Session session = null;
        try
        {
            session = openSession();
            CorrelationIds[] array = new CorrelationIdsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, correlationIds, companyId, orderByComparator, true);
            array[1] = correlationIds;
            array[2] = getByCompanyId_PrevAndNext(session, correlationIds, companyId, orderByComparator, false);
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


    protected CorrelationIds getByCompanyId_PrevAndNext(Session session, CorrelationIds correlationIds, long companyId,
            OrderByComparator<CorrelationIds> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CORRELATIONIDS_WHERE);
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
            sb.append(CorrelationIdsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(correlationIds))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CorrelationIds> list = query.list();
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
     * Removes all the correlation IDses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CorrelationIds correlationIds : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(correlationIds);
        }
    }


    /**
     * Returns the number of correlation IDses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching correlation IDses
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
            sb.append(_SQL_COUNT_CORRELATIONIDS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "correlationIds.companyId = ?";


    public CorrelationIdsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceTransactionIndex", "servicetransactionindex");
        dbColumnNames.put("externalSystemName", "externalsystemname");
        dbColumnNames.put("externalSystemId", "externalsystemid");
        setDBColumnNames(dbColumnNames);
        setModelClass(CorrelationIds.class);
        setModelImplClass(CorrelationIdsImpl.class);
        setModelPKClass(CorrelationIdsPK.class);
        setTable(CorrelationIdsTable.INSTANCE);
    }


    /**
     * Caches the correlation IDs in the entity cache if it is enabled.
     *
     * @param correlationIds the correlation IDs
     */
    @Override
    public void cacheResult(CorrelationIds correlationIds)
    {
        dummyEntityCache.putResult(CorrelationIdsImpl.class, correlationIds.getPrimaryKey(), correlationIds);
    }


    /**
     * Caches the correlation IDses in the entity cache if it is enabled.
     *
     * @param correlationIdses the correlation IDses
     */
    @Override
    public void cacheResult(List<CorrelationIds> correlationIdses)
    {
        for (CorrelationIds correlationIds : correlationIdses)
        {
            if (dummyEntityCache.getResult(CorrelationIdsImpl.class, correlationIds.getPrimaryKey()) == null)
            {
                cacheResult(correlationIds);
            }
        }
    }


    /**
     * Clears the cache for all correlation IDses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(CorrelationIdsImpl.class);
        dummyFinderCache.clearCache(CorrelationIdsImpl.class);
    }


    /**
     * Clears the cache for the correlation IDs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CorrelationIds correlationIds)
    {
        dummyEntityCache.removeResult(CorrelationIdsImpl.class, correlationIds);
    }


    @Override
    public void clearCache(List<CorrelationIds> correlationIdses)
    {
        for (CorrelationIds correlationIds : correlationIdses)
        {
            dummyEntityCache.removeResult(CorrelationIdsImpl.class, correlationIds);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(CorrelationIdsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(CorrelationIdsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new correlation IDs with the primary key. Does not add the correlation
     * IDs to the database.
     *
     * @param correlationIdsPK the primary key for the new correlation IDs
     * @return the new correlation IDs
     */
    @Override
    public CorrelationIds create(CorrelationIdsPK correlationIdsPK)
    {
        CorrelationIds correlationIds = new CorrelationIdsImpl();
        correlationIds.setNew(true);
        correlationIds.setPrimaryKey(correlationIdsPK);
        correlationIds.setCompanyId(CompanyThreadLocal.getCompanyId());
        return correlationIds;
    }


    /**
     * Removes the correlation IDs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs that was removed
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    @Override
    public CorrelationIds remove(CorrelationIdsPK correlationIdsPK) throws NoSuchCorrelationIdsException
    {
        return remove((Serializable) correlationIdsPK);
    }


    /**
     * Removes the correlation IDs with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the correlation IDs
     * @return the correlation IDs that was removed
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    @Override
    public CorrelationIds remove(Serializable primaryKey) throws NoSuchCorrelationIdsException
    {
        Session session = null;
        try
        {
            session = openSession();
            CorrelationIds correlationIds = (CorrelationIds) session.get(CorrelationIdsImpl.class, primaryKey);
            if (correlationIds == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCorrelationIdsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(correlationIds);
        }
        catch (NoSuchCorrelationIdsException noSuchEntityException)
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
    protected CorrelationIds removeImpl(CorrelationIds correlationIds)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(correlationIds))
            {
                correlationIds = (CorrelationIds) session.get(CorrelationIdsImpl.class, correlationIds.getPrimaryKeyObj());
            }
            if (correlationIds != null)
            {
                session.delete(correlationIds);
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
        if (correlationIds != null)
        {
            clearCache(correlationIds);
        }
        return correlationIds;
    }


    @Override
    public CorrelationIds updateImpl(CorrelationIds correlationIds)
    {
        boolean isNew = correlationIds.isNew();
        if (!(correlationIds instanceof CorrelationIdsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(correlationIds.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(correlationIds);
                throw new IllegalArgumentException("Implement ModelWrapper in correlationIds proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom CorrelationIds implementation " + correlationIds.getClass());
        }
        CorrelationIdsModelImpl correlationIdsModelImpl = (CorrelationIdsModelImpl) correlationIds;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(correlationIds);
            }
            else
            {
                correlationIds = (CorrelationIds) session.merge(correlationIds);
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
        dummyEntityCache.putResult(CorrelationIdsImpl.class, correlationIdsModelImpl, false, true);
        if (isNew)
        {
            correlationIds.setNew(false);
        }
        correlationIds.resetOriginalValues();
        return correlationIds;
    }


    /**
     * Returns the correlation IDs with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the correlation IDs
     * @return the correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    @Override
    public CorrelationIds findByPrimaryKey(Serializable primaryKey) throws NoSuchCorrelationIdsException
    {
        CorrelationIds correlationIds = fetchByPrimaryKey(primaryKey);
        if (correlationIds == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCorrelationIdsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return correlationIds;
    }


    /**
     * Returns the correlation IDs with the primary key or throws a
     * <code>NoSuchCorrelationIdsException</code> if it could not be found.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs
     * @throws NoSuchCorrelationIdsException if a correlation IDs with the primary key
     *             could not be found
     */
    @Override
    public CorrelationIds findByPrimaryKey(CorrelationIdsPK correlationIdsPK) throws NoSuchCorrelationIdsException
    {
        return findByPrimaryKey((Serializable) correlationIdsPK);
    }


    /**
     * Returns the correlation IDs with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param correlationIdsPK the primary key of the correlation IDs
     * @return the correlation IDs, or <code>null</code> if a correlation IDs with the
     *         primary key could not be found
     */
    @Override
    public CorrelationIds fetchByPrimaryKey(CorrelationIdsPK correlationIdsPK)
    {
        return fetchByPrimaryKey((Serializable) correlationIdsPK);
    }


    /**
     * Returns all the correlation IDses.
     *
     * @return the correlation IDses
     */
    @Override
    public List<CorrelationIds> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @return the range of correlation IDses
     */
    @Override
    public List<CorrelationIds> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of correlation IDses
     */
    @Override
    public List<CorrelationIds> findAll(int start, int end, OrderByComparator<CorrelationIds> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the correlation IDses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CorrelationIdsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of correlation IDses
     * @param end the upper bound of the range of correlation IDses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of correlation IDses
     */
    @Override
    public List<CorrelationIds> findAll(int start, int end, OrderByComparator<CorrelationIds> orderByComparator, boolean useFinderCache)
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
        List<CorrelationIds> list = null;
        if (useFinderCache)
        {
            list = (List<CorrelationIds>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CORRELATIONIDS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CORRELATIONIDS;
                sql = sql.concat(CorrelationIdsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CorrelationIds>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the correlation IDses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CorrelationIds correlationIds : findAll())
        {
            remove(correlationIds);
        }
    }


    /**
     * Returns the number of correlation IDses.
     *
     * @return the number of correlation IDses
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
                Query query = session.createQuery(_SQL_COUNT_CORRELATIONIDS);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "correlationIdsPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CORRELATIONIDS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CorrelationIdsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the correlation IDs persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new CorrelationIdsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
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
        dummyEntityCache.removeCache(CorrelationIdsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = provisioningPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_CORRELATIONIDS = "SELECT correlationIds FROM CorrelationIds correlationIds";
    private static final String _SQL_SELECT_CORRELATIONIDS_WHERE = "SELECT correlationIds FROM CorrelationIds correlationIds WHERE ";
    private static final String _SQL_COUNT_CORRELATIONIDS = "SELECT COUNT(correlationIds) FROM CorrelationIds correlationIds";
    private static final String _SQL_COUNT_CORRELATIONIDS_WHERE = "SELECT COUNT(correlationIds) FROM CorrelationIds correlationIds WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "correlationIds.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CorrelationIds exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CorrelationIds exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CorrelationIdsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"serviceTransactionIndex", "externalSystemName", "externalSystemId"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"serviceTransactionIndex", "externalSystemName"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CorrelationIdsModelArgumentsResolver implements ArgumentsResolver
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
            CorrelationIdsModelImpl correlationIdsModelImpl = (CorrelationIdsModelImpl) baseModel;
            long columnBitmask = correlationIdsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(correlationIdsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= correlationIdsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(correlationIdsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CorrelationIdsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CorrelationIdsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CorrelationIdsModelImpl correlationIdsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = correlationIdsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = correlationIdsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}