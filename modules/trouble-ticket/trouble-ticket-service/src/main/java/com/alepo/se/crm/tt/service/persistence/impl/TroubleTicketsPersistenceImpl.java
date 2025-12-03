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
package com.alepo.se.crm.tt.service.persistence.impl;

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsException;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.TroubleTicketsTable;
import com.alepo.se.crm.tt.model.impl.TroubleTicketsImpl;
import com.alepo.se.crm.tt.model.impl.TroubleTicketsModelImpl;
import com.alepo.se.crm.tt.service.persistence.TroubleTicketsPersistence;
import com.alepo.se.crm.tt.service.persistence.impl.constants.troubleticketsPersistenceConstants;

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
 * The persistence implementation for the trouble tickets service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TroubleTicketsPersistence.class, BasePersistence.class})
public class TroubleTicketsPersistenceImpl extends BasePersistenceImpl<TroubleTickets> implements TroubleTicketsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TroubleTicketsUtil</code> to access the trouble tickets persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TroubleTicketsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the trouble ticketses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble ticketses
     */
    @Override
    public List<TroubleTickets> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of matching trouble ticketses
     */
    @Override
    public List<TroubleTickets> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble ticketses
     */
    @Override
    public List<TroubleTickets> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTickets> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticketses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble ticketses
     */
    @Override
    public List<TroubleTickets> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTickets> orderByComparator,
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
        List<TroubleTickets> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTickets>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TroubleTickets troubleTickets : list)
                {
                    if (companyId != troubleTickets.getCompanyId())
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
            sb.append(_SQL_SELECT_TROUBLETICKETS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TroubleTicketsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TroubleTickets>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets
     * @throws NoSuchTroubleTicketsException if a matching trouble tickets could not be
     *             found
     */
    @Override
    public TroubleTickets findByCompanyId_First(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
            throws NoSuchTroubleTicketsException
    {
        TroubleTickets troubleTickets = fetchByCompanyId_First(companyId, orderByComparator);
        if (troubleTickets != null)
        {
            return troubleTickets;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketsException(sb.toString());
    }


    /**
     * Returns the first trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets, or <code>null</code> if a matching
     *         trouble tickets could not be found
     */
    @Override
    public TroubleTickets fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
    {
        List<TroubleTickets> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets
     * @throws NoSuchTroubleTicketsException if a matching trouble tickets could not be
     *             found
     */
    @Override
    public TroubleTickets findByCompanyId_Last(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
            throws NoSuchTroubleTicketsException
    {
        TroubleTickets troubleTickets = fetchByCompanyId_Last(companyId, orderByComparator);
        if (troubleTickets != null)
        {
            return troubleTickets;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketsException(sb.toString());
    }


    /**
     * Returns the last trouble tickets in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets, or <code>null</code> if a matching
     *         trouble tickets could not be found
     */
    @Override
    public TroubleTickets fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTickets> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TroubleTickets> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trouble ticketses before and after the current trouble tickets in the
     * ordered set where companyId = &#63;.
     *
     * @param troubleTicketIndex the primary key of the current trouble tickets
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    @Override
    public TroubleTickets[] findByCompanyId_PrevAndNext(long troubleTicketIndex, long companyId, OrderByComparator<TroubleTickets> orderByComparator)
            throws NoSuchTroubleTicketsException
    {
        TroubleTickets troubleTickets = findByPrimaryKey(troubleTicketIndex);
        Session session = null;
        try
        {
            session = openSession();
            TroubleTickets[] array = new TroubleTicketsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, troubleTickets, companyId, orderByComparator, true);
            array[1] = troubleTickets;
            array[2] = getByCompanyId_PrevAndNext(session, troubleTickets, companyId, orderByComparator, false);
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


    protected TroubleTickets getByCompanyId_PrevAndNext(Session session, TroubleTickets troubleTickets, long companyId,
            OrderByComparator<TroubleTickets> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TROUBLETICKETS_WHERE);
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
            sb.append(TroubleTicketsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(troubleTickets))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TroubleTickets> list = query.list();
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
     * Removes all the trouble ticketses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TroubleTickets troubleTickets : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(troubleTickets);
        }
    }


    /**
     * Returns the number of trouble ticketses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble ticketses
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
            sb.append(_SQL_COUNT_TROUBLETICKETS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "troubleTickets.companyId = ?";


    public TroubleTicketsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("troubleTicketIndex", "TroubleTicketIndex");
        dbColumnNames.put("problemDescription", "ProblemDescription");
        dbColumnNames.put("resoultionDescription", "ResoultionDescription");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("lastStatusUpdateTime", "LastStatusUpdateTime");
        dbColumnNames.put("lastModify", "LastModify");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("priority", "Priority");
        dbColumnNames.put("synopsis", "Synopsis");
        dbColumnNames.put("subscriberIndex", "userIndex");
        dbColumnNames.put("masterTicketId", "MasterTicketId");
        dbColumnNames.put("isMbr", "IsMbr");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customField6", "CustomField6");
        dbColumnNames.put("customField7", "CustomField7");
        dbColumnNames.put("customField8", "CustomField8");
        dbColumnNames.put("customField9", "CustomField9");
        dbColumnNames.put("customField10", "CustomField10");
        dbColumnNames.put("customField11", "CustomField11");
        dbColumnNames.put("customField12", "CustomField12");
        dbColumnNames.put("customField13", "CustomField13");
        dbColumnNames.put("customField14", "CustomField14");
        dbColumnNames.put("customField15", "CustomField15");
        dbColumnNames.put("customField16", "CustomField16");
        dbColumnNames.put("customField17", "CustomField17");
        dbColumnNames.put("customField18", "CustomField18");
        dbColumnNames.put("customField19", "CustomField19");
        dbColumnNames.put("customField20", "CustomField20");
        setDBColumnNames(dbColumnNames);
        setModelClass(TroubleTickets.class);
        setModelImplClass(TroubleTicketsImpl.class);
        setModelPKClass(long.class);
        setTable(TroubleTicketsTable.INSTANCE);
    }


    /**
     * Caches the trouble tickets in the entity cache if it is enabled.
     *
     * @param troubleTickets the trouble tickets
     */
    @Override
    public void cacheResult(TroubleTickets troubleTickets)
    {
        dummyEntityCache.putResult(TroubleTicketsImpl.class, troubleTickets.getPrimaryKey(), troubleTickets);
    }


    /**
     * Caches the trouble ticketses in the entity cache if it is enabled.
     *
     * @param troubleTicketses the trouble ticketses
     */
    @Override
    public void cacheResult(List<TroubleTickets> troubleTicketses)
    {
        for (TroubleTickets troubleTickets : troubleTicketses)
        {
            if (dummyEntityCache.getResult(TroubleTicketsImpl.class, troubleTickets.getPrimaryKey()) == null)
            {
                cacheResult(troubleTickets);
            }
        }
    }


    /**
     * Clears the cache for all trouble ticketses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TroubleTicketsImpl.class);
        dummyFinderCache.clearCache(TroubleTicketsImpl.class);
    }


    /**
     * Clears the cache for the trouble tickets.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TroubleTickets troubleTickets)
    {
        dummyEntityCache.removeResult(TroubleTicketsImpl.class, troubleTickets);
    }


    @Override
    public void clearCache(List<TroubleTickets> troubleTicketses)
    {
        for (TroubleTickets troubleTickets : troubleTicketses)
        {
            dummyEntityCache.removeResult(TroubleTicketsImpl.class, troubleTickets);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TroubleTicketsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TroubleTicketsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new trouble tickets with the primary key. Does not add the trouble
     * tickets to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets
     * @return the new trouble tickets
     */
    @Override
    public TroubleTickets create(long troubleTicketIndex)
    {
        TroubleTickets troubleTickets = new TroubleTicketsImpl();
        troubleTickets.setNew(true);
        troubleTickets.setPrimaryKey(troubleTicketIndex);
        troubleTickets.setCompanyId(CompanyThreadLocal.getCompanyId());
        return troubleTickets;
    }


    /**
     * Removes the trouble tickets with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets that was removed
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    @Override
    public TroubleTickets remove(long troubleTicketIndex) throws NoSuchTroubleTicketsException
    {
        return remove((Serializable) troubleTicketIndex);
    }


    /**
     * Removes the trouble tickets with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the trouble tickets
     * @return the trouble tickets that was removed
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    @Override
    public TroubleTickets remove(Serializable primaryKey) throws NoSuchTroubleTicketsException
    {
        Session session = null;
        try
        {
            session = openSession();
            TroubleTickets troubleTickets = (TroubleTickets) session.get(TroubleTicketsImpl.class, primaryKey);
            if (troubleTickets == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTroubleTicketsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(troubleTickets);
        }
        catch (NoSuchTroubleTicketsException noSuchEntityException)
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
    protected TroubleTickets removeImpl(TroubleTickets troubleTickets)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(troubleTickets))
            {
                troubleTickets = (TroubleTickets) session.get(TroubleTicketsImpl.class, troubleTickets.getPrimaryKeyObj());
            }
            if (troubleTickets != null)
            {
                session.delete(troubleTickets);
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
        if (troubleTickets != null)
        {
            clearCache(troubleTickets);
        }
        return troubleTickets;
    }


    @Override
    public TroubleTickets updateImpl(TroubleTickets troubleTickets)
    {
        boolean isNew = troubleTickets.isNew();
        if (!(troubleTickets instanceof TroubleTicketsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(troubleTickets.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(troubleTickets);
                throw new IllegalArgumentException("Implement ModelWrapper in troubleTickets proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom TroubleTickets implementation " + troubleTickets.getClass());
        }
        TroubleTicketsModelImpl troubleTicketsModelImpl = (TroubleTicketsModelImpl) troubleTickets;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(troubleTickets);
            }
            else
            {
                troubleTickets = (TroubleTickets) session.merge(troubleTickets);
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
        dummyEntityCache.putResult(TroubleTicketsImpl.class, troubleTicketsModelImpl, false, true);
        if (isNew)
        {
            troubleTickets.setNew(false);
        }
        troubleTickets.resetOriginalValues();
        return troubleTickets;
    }


    /**
     * Returns the trouble tickets with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the trouble tickets
     * @return the trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    @Override
    public TroubleTickets findByPrimaryKey(Serializable primaryKey) throws NoSuchTroubleTicketsException
    {
        TroubleTickets troubleTickets = fetchByPrimaryKey(primaryKey);
        if (troubleTickets == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTroubleTicketsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return troubleTickets;
    }


    /**
     * Returns the trouble tickets with the primary key or throws a
     * <code>NoSuchTroubleTicketsException</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets
     * @throws NoSuchTroubleTicketsException if a trouble tickets with the primary key
     *             could not be found
     */
    @Override
    public TroubleTickets findByPrimaryKey(long troubleTicketIndex) throws NoSuchTroubleTicketsException
    {
        return findByPrimaryKey((Serializable) troubleTicketIndex);
    }


    /**
     * Returns the trouble tickets with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets
     * @return the trouble tickets, or <code>null</code> if a trouble tickets with the
     *         primary key could not be found
     */
    @Override
    public TroubleTickets fetchByPrimaryKey(long troubleTicketIndex)
    {
        return fetchByPrimaryKey((Serializable) troubleTicketIndex);
    }


    /**
     * Returns all the trouble ticketses.
     *
     * @return the trouble ticketses
     */
    @Override
    public List<TroubleTickets> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @return the range of trouble ticketses
     */
    @Override
    public List<TroubleTickets> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble ticketses
     */
    @Override
    public List<TroubleTickets> findAll(int start, int end, OrderByComparator<TroubleTickets> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble ticketses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>TroubleTicketsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble ticketses
     * @param end the upper bound of the range of trouble ticketses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble ticketses
     */
    @Override
    public List<TroubleTickets> findAll(int start, int end, OrderByComparator<TroubleTickets> orderByComparator, boolean useFinderCache)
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
        List<TroubleTickets> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTickets>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TROUBLETICKETS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TROUBLETICKETS;
                sql = sql.concat(TroubleTicketsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TroubleTickets>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the trouble ticketses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TroubleTickets troubleTickets : findAll())
        {
            remove(troubleTickets);
        }
    }


    /**
     * Returns the number of trouble ticketses.
     *
     * @return the number of trouble ticketses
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
                Query query = session.createQuery(_SQL_COUNT_TROUBLETICKETS);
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
        return "TroubleTicketIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_TROUBLETICKETS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TroubleTicketsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the trouble tickets persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new TroubleTicketsModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(TroubleTicketsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = troubleticketsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_TROUBLETICKETS = "SELECT troubleTickets FROM TroubleTickets troubleTickets";
    private static final String _SQL_SELECT_TROUBLETICKETS_WHERE = "SELECT troubleTickets FROM TroubleTickets troubleTickets WHERE ";
    private static final String _SQL_COUNT_TROUBLETICKETS = "SELECT COUNT(troubleTickets) FROM TroubleTickets troubleTickets";
    private static final String _SQL_COUNT_TROUBLETICKETS_WHERE = "SELECT COUNT(troubleTickets) FROM TroubleTickets troubleTickets WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "troubleTickets.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TroubleTickets exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TroubleTickets exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TroubleTicketsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"troubleTicketIndex", "problemDescription",
            "resoultionDescription", "status", "lastStatusUpdateTime", "lastModify", "createDate", "priority", "synopsis", "subscriberIndex",
            "masterTicketId", "isMbr", "customField1", "customField2", "customField3", "customField4", "customField5", "customField6", "customField7",
            "customField8", "customField9", "customField10", "customField11", "customField12", "customField13", "customField14", "customField15",
            "customField16", "customField17", "customField18", "customField19", "customField20"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TroubleTicketsModelArgumentsResolver implements ArgumentsResolver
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
            TroubleTicketsModelImpl troubleTicketsModelImpl = (TroubleTicketsModelImpl) baseModel;
            long columnBitmask = troubleTicketsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(troubleTicketsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= troubleTicketsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(troubleTicketsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TroubleTicketsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TroubleTicketsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TroubleTicketsModelImpl troubleTicketsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = troubleTicketsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = troubleTicketsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}