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
package com.alepo.se.config.management.service.persistence.impl;

import com.alepo.se.config.management.exception.NoSuchDSCNotificationException;
import com.alepo.se.config.management.model.DSCNotification;
import com.alepo.se.config.management.model.DSCNotificationTable;
import com.alepo.se.config.management.model.impl.DSCNotificationImpl;
import com.alepo.se.config.management.model.impl.DSCNotificationModelImpl;
import com.alepo.se.config.management.service.persistence.DSCNotificationPersistence;
import com.alepo.se.config.management.service.persistence.impl.constants.asePersistenceConstants;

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
 * The persistence implementation for the dsc notification service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {DSCNotificationPersistence.class, BasePersistence.class})
public class DSCNotificationPersistenceImpl extends BasePersistenceImpl<DSCNotification> implements DSCNotificationPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>DSCNotificationUtil</code> to access the dsc notification persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = DSCNotificationImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the dsc notifications where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching dsc notifications
     */
    @Override
    public List<DSCNotification> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of matching dsc notifications
     */
    @Override
    public List<DSCNotification> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching dsc notifications
     */
    @Override
    public List<DSCNotification> findByCompanyId(long companyId, int start, int end, OrderByComparator<DSCNotification> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the dsc notifications where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching dsc notifications
     */
    @Override
    public List<DSCNotification> findByCompanyId(long companyId, int start, int end, OrderByComparator<DSCNotification> orderByComparator,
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
        List<DSCNotification> list = null;
        if (useFinderCache)
        {
            list = (List<DSCNotification>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (DSCNotification dscNotification : list)
                {
                    if (companyId != dscNotification.getCompanyId())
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
            sb.append(_SQL_SELECT_DSCNOTIFICATION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(DSCNotificationModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<DSCNotification>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dsc notification
     * @throws NoSuchDSCNotificationException if a matching dsc notification could not be
     *             found
     */
    @Override
    public DSCNotification findByCompanyId_First(long companyId, OrderByComparator<DSCNotification> orderByComparator)
            throws NoSuchDSCNotificationException
    {
        DSCNotification dscNotification = fetchByCompanyId_First(companyId, orderByComparator);
        if (dscNotification != null)
        {
            return dscNotification;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDSCNotificationException(sb.toString());
    }


    /**
     * Returns the first dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching dsc notification, or <code>null</code> if a matching dsc
     *         notification could not be found
     */
    @Override
    public DSCNotification fetchByCompanyId_First(long companyId, OrderByComparator<DSCNotification> orderByComparator)
    {
        List<DSCNotification> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dsc notification
     * @throws NoSuchDSCNotificationException if a matching dsc notification could not be
     *             found
     */
    @Override
    public DSCNotification findByCompanyId_Last(long companyId, OrderByComparator<DSCNotification> orderByComparator)
            throws NoSuchDSCNotificationException
    {
        DSCNotification dscNotification = fetchByCompanyId_Last(companyId, orderByComparator);
        if (dscNotification != null)
        {
            return dscNotification;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDSCNotificationException(sb.toString());
    }


    /**
     * Returns the last dsc notification in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching dsc notification, or <code>null</code> if a matching dsc
     *         notification could not be found
     */
    @Override
    public DSCNotification fetchByCompanyId_Last(long companyId, OrderByComparator<DSCNotification> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<DSCNotification> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the dsc notifications before and after the current dsc notification in the
     * ordered set where companyId = &#63;.
     *
     * @param recId the primary key of the current dsc notification
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    @Override
    public DSCNotification[] findByCompanyId_PrevAndNext(long recId, long companyId, OrderByComparator<DSCNotification> orderByComparator)
            throws NoSuchDSCNotificationException
    {
        DSCNotification dscNotification = findByPrimaryKey(recId);
        Session session = null;
        try
        {
            session = openSession();
            DSCNotification[] array = new DSCNotificationImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, dscNotification, companyId, orderByComparator, true);
            array[1] = dscNotification;
            array[2] = getByCompanyId_PrevAndNext(session, dscNotification, companyId, orderByComparator, false);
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


    protected DSCNotification getByCompanyId_PrevAndNext(Session session, DSCNotification dscNotification, long companyId,
            OrderByComparator<DSCNotification> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_DSCNOTIFICATION_WHERE);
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
            sb.append(DSCNotificationModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(dscNotification))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<DSCNotification> list = query.list();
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
     * Removes all the dsc notifications where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (DSCNotification dscNotification : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(dscNotification);
        }
    }


    /**
     * Returns the number of dsc notifications where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching dsc notifications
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
            sb.append(_SQL_COUNT_DSCNOTIFICATION_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "dscNotification.companyId = ?";


    public DSCNotificationPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("recId", "recid");
        setDBColumnNames(dbColumnNames);
        setModelClass(DSCNotification.class);
        setModelImplClass(DSCNotificationImpl.class);
        setModelPKClass(long.class);
        setTable(DSCNotificationTable.INSTANCE);
    }


    /**
     * Caches the dsc notification in the entity cache if it is enabled.
     *
     * @param dscNotification the dsc notification
     */
    @Override
    public void cacheResult(DSCNotification dscNotification)
    {
        dummyEntityCache.putResult(DSCNotificationImpl.class, dscNotification.getPrimaryKey(), dscNotification);
    }


    /**
     * Caches the dsc notifications in the entity cache if it is enabled.
     *
     * @param dscNotifications the dsc notifications
     */
    @Override
    public void cacheResult(List<DSCNotification> dscNotifications)
    {
        for (DSCNotification dscNotification : dscNotifications)
        {
            if (dummyEntityCache.getResult(DSCNotificationImpl.class, dscNotification.getPrimaryKey()) == null)
            {
                cacheResult(dscNotification);
            }
        }
    }


    /**
     * Clears the cache for all dsc notifications.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(DSCNotificationImpl.class);
        dummyFinderCache.clearCache(DSCNotificationImpl.class);
    }


    /**
     * Clears the cache for the dsc notification.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(DSCNotification dscNotification)
    {
        dummyEntityCache.removeResult(DSCNotificationImpl.class, dscNotification);
    }


    @Override
    public void clearCache(List<DSCNotification> dscNotifications)
    {
        for (DSCNotification dscNotification : dscNotifications)
        {
            dummyEntityCache.removeResult(DSCNotificationImpl.class, dscNotification);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(DSCNotificationImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(DSCNotificationImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new dsc notification with the primary key. Does not add the dsc
     * notification to the database.
     *
     * @param recId the primary key for the new dsc notification
     * @return the new dsc notification
     */
    @Override
    public DSCNotification create(long recId)
    {
        DSCNotification dscNotification = new DSCNotificationImpl();
        dscNotification.setNew(true);
        dscNotification.setPrimaryKey(recId);
        dscNotification.setCompanyId(CompanyThreadLocal.getCompanyId());
        return dscNotification;
    }


    /**
     * Removes the dsc notification with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification that was removed
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    @Override
    public DSCNotification remove(long recId) throws NoSuchDSCNotificationException
    {
        return remove((Serializable) recId);
    }


    /**
     * Removes the dsc notification with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the dsc notification
     * @return the dsc notification that was removed
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    @Override
    public DSCNotification remove(Serializable primaryKey) throws NoSuchDSCNotificationException
    {
        Session session = null;
        try
        {
            session = openSession();
            DSCNotification dscNotification = (DSCNotification) session.get(DSCNotificationImpl.class, primaryKey);
            if (dscNotification == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchDSCNotificationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(dscNotification);
        }
        catch (NoSuchDSCNotificationException noSuchEntityException)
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
    protected DSCNotification removeImpl(DSCNotification dscNotification)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(dscNotification))
            {
                dscNotification = (DSCNotification) session.get(DSCNotificationImpl.class, dscNotification.getPrimaryKeyObj());
            }
            if (dscNotification != null)
            {
                session.delete(dscNotification);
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
        if (dscNotification != null)
        {
            clearCache(dscNotification);
        }
        return dscNotification;
    }


    @Override
    public DSCNotification updateImpl(DSCNotification dscNotification)
    {
        boolean isNew = dscNotification.isNew();
        if (!(dscNotification instanceof DSCNotificationModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(dscNotification.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(dscNotification);
                throw new IllegalArgumentException("Implement ModelWrapper in dscNotification proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom DSCNotification implementation " + dscNotification.getClass());
        }
        DSCNotificationModelImpl dscNotificationModelImpl = (DSCNotificationModelImpl) dscNotification;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(dscNotification);
            }
            else
            {
                dscNotification = (DSCNotification) session.merge(dscNotification);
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
        dummyEntityCache.putResult(DSCNotificationImpl.class, dscNotificationModelImpl, false, true);
        if (isNew)
        {
            dscNotification.setNew(false);
        }
        dscNotification.resetOriginalValues();
        return dscNotification;
    }


    /**
     * Returns the dsc notification with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the dsc notification
     * @return the dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    @Override
    public DSCNotification findByPrimaryKey(Serializable primaryKey) throws NoSuchDSCNotificationException
    {
        DSCNotification dscNotification = fetchByPrimaryKey(primaryKey);
        if (dscNotification == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchDSCNotificationException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return dscNotification;
    }


    /**
     * Returns the dsc notification with the primary key or throws a
     * <code>NoSuchDSCNotificationException</code> if it could not be found.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification
     * @throws NoSuchDSCNotificationException if a dsc notification with the primary key
     *             could not be found
     */
    @Override
    public DSCNotification findByPrimaryKey(long recId) throws NoSuchDSCNotificationException
    {
        return findByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns the dsc notification with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param recId the primary key of the dsc notification
     * @return the dsc notification, or <code>null</code> if a dsc notification with the
     *         primary key could not be found
     */
    @Override
    public DSCNotification fetchByPrimaryKey(long recId)
    {
        return fetchByPrimaryKey((Serializable) recId);
    }


    /**
     * Returns all the dsc notifications.
     *
     * @return the dsc notifications
     */
    @Override
    public List<DSCNotification> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @return the range of dsc notifications
     */
    @Override
    public List<DSCNotification> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of dsc notifications
     */
    @Override
    public List<DSCNotification> findAll(int start, int end, OrderByComparator<DSCNotification> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the dsc notifications.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DSCNotificationModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of dsc notifications
     * @param end the upper bound of the range of dsc notifications (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of dsc notifications
     */
    @Override
    public List<DSCNotification> findAll(int start, int end, OrderByComparator<DSCNotification> orderByComparator, boolean useFinderCache)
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
        List<DSCNotification> list = null;
        if (useFinderCache)
        {
            list = (List<DSCNotification>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_DSCNOTIFICATION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_DSCNOTIFICATION;
                sql = sql.concat(DSCNotificationModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<DSCNotification>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the dsc notifications from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (DSCNotification dscNotification : findAll())
        {
            remove(dscNotification);
        }
    }


    /**
     * Returns the number of dsc notifications.
     *
     * @return the number of dsc notifications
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
                Query query = session.createQuery(_SQL_COUNT_DSCNOTIFICATION);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "recid";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_DSCNOTIFICATION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return DSCNotificationModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the dsc notification persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new DSCNotificationModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(DSCNotificationImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = asePersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = asePersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_DSCNOTIFICATION = "SELECT dscNotification FROM DSCNotification dscNotification";
    private static final String _SQL_SELECT_DSCNOTIFICATION_WHERE = "SELECT dscNotification FROM DSCNotification dscNotification WHERE ";
    private static final String _SQL_COUNT_DSCNOTIFICATION = "SELECT COUNT(dscNotification) FROM DSCNotification dscNotification";
    private static final String _SQL_COUNT_DSCNOTIFICATION_WHERE = "SELECT COUNT(dscNotification) FROM DSCNotification dscNotification WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "dscNotification.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No DSCNotification exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No DSCNotification exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(DSCNotificationPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"recId"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class DSCNotificationModelArgumentsResolver implements ArgumentsResolver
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
            DSCNotificationModelImpl dscNotificationModelImpl = (DSCNotificationModelImpl) baseModel;
            long columnBitmask = dscNotificationModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(dscNotificationModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= dscNotificationModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(dscNotificationModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return DSCNotificationImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return DSCNotificationTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(DSCNotificationModelImpl dscNotificationModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = dscNotificationModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = dscNotificationModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}