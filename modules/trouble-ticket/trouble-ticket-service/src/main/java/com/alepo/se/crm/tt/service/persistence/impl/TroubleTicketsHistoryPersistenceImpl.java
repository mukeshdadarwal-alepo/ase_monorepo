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

import com.alepo.se.crm.tt.exception.NoSuchTroubleTicketsHistoryException;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;
import com.alepo.se.crm.tt.model.TroubleTicketsHistoryTable;
import com.alepo.se.crm.tt.model.impl.TroubleTicketsHistoryImpl;
import com.alepo.se.crm.tt.model.impl.TroubleTicketsHistoryModelImpl;
import com.alepo.se.crm.tt.service.persistence.TroubleTicketsHistoryPersistence;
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
 * The persistence implementation for the trouble tickets history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {TroubleTicketsHistoryPersistence.class, BasePersistence.class})
public class TroubleTicketsHistoryPersistenceImpl extends BasePersistenceImpl<TroubleTicketsHistory> implements TroubleTicketsHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>TroubleTicketsHistoryUtil</code> to access the trouble tickets history
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = TroubleTicketsHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the trouble tickets histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble tickets histories where companyId = &#63;.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @return the range of matching trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble tickets histories where companyId =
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTicketsHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble tickets histories where companyId =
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<TroubleTicketsHistory> orderByComparator,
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
        List<TroubleTicketsHistory> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketsHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (TroubleTicketsHistory troubleTicketsHistory : list)
                {
                    if (companyId != troubleTicketsHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_TROUBLETICKETSHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(TroubleTicketsHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<TroubleTicketsHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a matching trouble tickets history
     *             could not be found
     */
    @Override
    public TroubleTicketsHistory findByCompanyId_First(long companyId, OrderByComparator<TroubleTicketsHistory> orderByComparator)
            throws NoSuchTroubleTicketsHistoryException
    {
        TroubleTicketsHistory troubleTicketsHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (troubleTicketsHistory != null)
        {
            return troubleTicketsHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketsHistoryException(sb.toString());
    }


    /**
     * Returns the first trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching trouble tickets history, or <code>null</code> if a
     *         matching trouble tickets history could not be found
     */
    @Override
    public TroubleTicketsHistory fetchByCompanyId_First(long companyId, OrderByComparator<TroubleTicketsHistory> orderByComparator)
    {
        List<TroubleTicketsHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a matching trouble tickets history
     *             could not be found
     */
    @Override
    public TroubleTicketsHistory findByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketsHistory> orderByComparator)
            throws NoSuchTroubleTicketsHistoryException
    {
        TroubleTicketsHistory troubleTicketsHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (troubleTicketsHistory != null)
        {
            return troubleTicketsHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchTroubleTicketsHistoryException(sb.toString());
    }


    /**
     * Returns the last trouble tickets history in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching trouble tickets history, or <code>null</code> if a
     *         matching trouble tickets history could not be found
     */
    @Override
    public TroubleTicketsHistory fetchByCompanyId_Last(long companyId, OrderByComparator<TroubleTicketsHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<TroubleTicketsHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the trouble tickets histories before and after the current trouble tickets
     * history in the ordered set where companyId = &#63;.
     *
     * @param troubleTicketIndex the primary key of the current trouble tickets history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketsHistory[] findByCompanyId_PrevAndNext(long troubleTicketIndex, long companyId,
            OrderByComparator<TroubleTicketsHistory> orderByComparator) throws NoSuchTroubleTicketsHistoryException
    {
        TroubleTicketsHistory troubleTicketsHistory = findByPrimaryKey(troubleTicketIndex);
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketsHistory[] array = new TroubleTicketsHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, troubleTicketsHistory, companyId, orderByComparator, true);
            array[1] = troubleTicketsHistory;
            array[2] = getByCompanyId_PrevAndNext(session, troubleTicketsHistory, companyId, orderByComparator, false);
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


    protected TroubleTicketsHistory getByCompanyId_PrevAndNext(Session session, TroubleTicketsHistory troubleTicketsHistory, long companyId,
            OrderByComparator<TroubleTicketsHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_TROUBLETICKETSHISTORY_WHERE);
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
            sb.append(TroubleTicketsHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(troubleTicketsHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<TroubleTicketsHistory> list = query.list();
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
     * Removes all the trouble tickets histories where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (TroubleTicketsHistory troubleTicketsHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(troubleTicketsHistory);
        }
    }


    /**
     * Returns the number of trouble tickets histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching trouble tickets histories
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
            sb.append(_SQL_COUNT_TROUBLETICKETSHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "troubleTicketsHistory.companyId = ?";


    public TroubleTicketsHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("troubleTicketIndex", "TroubleTicketIndex");
        dbColumnNames.put("historyDate", "HistoryDate");
        dbColumnNames.put("updatedBy", "operator");
        dbColumnNames.put("problemDescription", "ProblemDescription");
        dbColumnNames.put("resoultionDescription", "ResoultionDescription");
        dbColumnNames.put("status", "Status");
        dbColumnNames.put("lastStatusUpdateTime", "LastStatusUpdateTime");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("priority", "Priority");
        dbColumnNames.put("synopsis", "Synopsis");
        dbColumnNames.put("subscriberIndex", "userIndex");
        dbColumnNames.put("masterTicketId", "MasterTicketId");
        dbColumnNames.put("lastModify", "LastModify");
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
        setModelClass(TroubleTicketsHistory.class);
        setModelImplClass(TroubleTicketsHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(TroubleTicketsHistoryTable.INSTANCE);
    }


    /**
     * Caches the trouble tickets history in the entity cache if it is enabled.
     *
     * @param troubleTicketsHistory the trouble tickets history
     */
    @Override
    public void cacheResult(TroubleTicketsHistory troubleTicketsHistory)
    {
        dummyEntityCache.putResult(TroubleTicketsHistoryImpl.class, troubleTicketsHistory.getPrimaryKey(), troubleTicketsHistory);
    }


    /**
     * Caches the trouble tickets histories in the entity cache if it is enabled.
     *
     * @param troubleTicketsHistories the trouble tickets histories
     */
    @Override
    public void cacheResult(List<TroubleTicketsHistory> troubleTicketsHistories)
    {
        for (TroubleTicketsHistory troubleTicketsHistory : troubleTicketsHistories)
        {
            if (dummyEntityCache.getResult(TroubleTicketsHistoryImpl.class, troubleTicketsHistory.getPrimaryKey()) == null)
            {
                cacheResult(troubleTicketsHistory);
            }
        }
    }


    /**
     * Clears the cache for all trouble tickets histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(TroubleTicketsHistoryImpl.class);
        dummyFinderCache.clearCache(TroubleTicketsHistoryImpl.class);
    }


    /**
     * Clears the cache for the trouble tickets history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(TroubleTicketsHistory troubleTicketsHistory)
    {
        dummyEntityCache.removeResult(TroubleTicketsHistoryImpl.class, troubleTicketsHistory);
    }


    @Override
    public void clearCache(List<TroubleTicketsHistory> troubleTicketsHistories)
    {
        for (TroubleTicketsHistory troubleTicketsHistory : troubleTicketsHistories)
        {
            dummyEntityCache.removeResult(TroubleTicketsHistoryImpl.class, troubleTicketsHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(TroubleTicketsHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(TroubleTicketsHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new trouble tickets history with the primary key. Does not add the
     * trouble tickets history to the database.
     *
     * @param troubleTicketIndex the primary key for the new trouble tickets history
     * @return the new trouble tickets history
     */
    @Override
    public TroubleTicketsHistory create(long troubleTicketIndex)
    {
        TroubleTicketsHistory troubleTicketsHistory = new TroubleTicketsHistoryImpl();
        troubleTicketsHistory.setNew(true);
        troubleTicketsHistory.setPrimaryKey(troubleTicketIndex);
        troubleTicketsHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return troubleTicketsHistory;
    }


    /**
     * Removes the trouble tickets history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history that was removed
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketsHistory remove(long troubleTicketIndex) throws NoSuchTroubleTicketsHistoryException
    {
        return remove((Serializable) troubleTicketIndex);
    }


    /**
     * Removes the trouble tickets history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the trouble tickets history
     * @return the trouble tickets history that was removed
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketsHistory remove(Serializable primaryKey) throws NoSuchTroubleTicketsHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            TroubleTicketsHistory troubleTicketsHistory = (TroubleTicketsHistory) session.get(TroubleTicketsHistoryImpl.class, primaryKey);
            if (troubleTicketsHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchTroubleTicketsHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(troubleTicketsHistory);
        }
        catch (NoSuchTroubleTicketsHistoryException noSuchEntityException)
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
    protected TroubleTicketsHistory removeImpl(TroubleTicketsHistory troubleTicketsHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(troubleTicketsHistory))
            {
                troubleTicketsHistory = (TroubleTicketsHistory) session.get(TroubleTicketsHistoryImpl.class,
                        troubleTicketsHistory.getPrimaryKeyObj());
            }
            if (troubleTicketsHistory != null)
            {
                session.delete(troubleTicketsHistory);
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
        if (troubleTicketsHistory != null)
        {
            clearCache(troubleTicketsHistory);
        }
        return troubleTicketsHistory;
    }


    @Override
    public TroubleTicketsHistory updateImpl(TroubleTicketsHistory troubleTicketsHistory)
    {
        boolean isNew = troubleTicketsHistory.isNew();
        if (!(troubleTicketsHistory instanceof TroubleTicketsHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(troubleTicketsHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(troubleTicketsHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in troubleTicketsHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom TroubleTicketsHistory implementation " + troubleTicketsHistory.getClass());
        }
        TroubleTicketsHistoryModelImpl troubleTicketsHistoryModelImpl = (TroubleTicketsHistoryModelImpl) troubleTicketsHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(troubleTicketsHistory);
            }
            else
            {
                troubleTicketsHistory = (TroubleTicketsHistory) session.merge(troubleTicketsHistory);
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
        dummyEntityCache.putResult(TroubleTicketsHistoryImpl.class, troubleTicketsHistoryModelImpl, false, true);
        if (isNew)
        {
            troubleTicketsHistory.setNew(false);
        }
        troubleTicketsHistory.resetOriginalValues();
        return troubleTicketsHistory;
    }


    /**
     * Returns the trouble tickets history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the trouble tickets history
     * @return the trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketsHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchTroubleTicketsHistoryException
    {
        TroubleTicketsHistory troubleTicketsHistory = fetchByPrimaryKey(primaryKey);
        if (troubleTicketsHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchTroubleTicketsHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return troubleTicketsHistory;
    }


    /**
     * Returns the trouble tickets history with the primary key or throws a
     * <code>NoSuchTroubleTicketsHistoryException</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history
     * @throws NoSuchTroubleTicketsHistoryException if a trouble tickets history with the
     *             primary key could not be found
     */
    @Override
    public TroubleTicketsHistory findByPrimaryKey(long troubleTicketIndex) throws NoSuchTroubleTicketsHistoryException
    {
        return findByPrimaryKey((Serializable) troubleTicketIndex);
    }


    /**
     * Returns the trouble tickets history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param troubleTicketIndex the primary key of the trouble tickets history
     * @return the trouble tickets history, or <code>null</code> if a trouble tickets
     *         history with the primary key could not be found
     */
    @Override
    public TroubleTicketsHistory fetchByPrimaryKey(long troubleTicketIndex)
    {
        return fetchByPrimaryKey((Serializable) troubleTicketIndex);
    }


    /**
     * Returns all the trouble tickets histories.
     *
     * @return the trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the trouble tickets histories.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @return the range of trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the trouble tickets histories.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findAll(int start, int end, OrderByComparator<TroubleTicketsHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the trouble tickets histories.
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
     * <code>TroubleTicketsHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of trouble tickets histories
     * @param end the upper bound of the range of trouble tickets histories (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of trouble tickets histories
     */
    @Override
    public List<TroubleTicketsHistory> findAll(int start, int end, OrderByComparator<TroubleTicketsHistory> orderByComparator, boolean useFinderCache)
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
        List<TroubleTicketsHistory> list = null;
        if (useFinderCache)
        {
            list = (List<TroubleTicketsHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_TROUBLETICKETSHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_TROUBLETICKETSHISTORY;
                sql = sql.concat(TroubleTicketsHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<TroubleTicketsHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the trouble tickets histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (TroubleTicketsHistory troubleTicketsHistory : findAll())
        {
            remove(troubleTicketsHistory);
        }
    }


    /**
     * Returns the number of trouble tickets histories.
     *
     * @return the number of trouble tickets histories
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
                Query query = session.createQuery(_SQL_COUNT_TROUBLETICKETSHISTORY);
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
        return _SQL_SELECT_TROUBLETICKETSHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return TroubleTicketsHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the trouble tickets history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new TroubleTicketsHistoryModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(TroubleTicketsHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_TROUBLETICKETSHISTORY = "SELECT troubleTicketsHistory FROM TroubleTicketsHistory troubleTicketsHistory";
    private static final String _SQL_SELECT_TROUBLETICKETSHISTORY_WHERE = "SELECT troubleTicketsHistory FROM TroubleTicketsHistory troubleTicketsHistory WHERE ";
    private static final String _SQL_COUNT_TROUBLETICKETSHISTORY = "SELECT COUNT(troubleTicketsHistory) FROM TroubleTicketsHistory troubleTicketsHistory";
    private static final String _SQL_COUNT_TROUBLETICKETSHISTORY_WHERE = "SELECT COUNT(troubleTicketsHistory) FROM TroubleTicketsHistory troubleTicketsHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "troubleTicketsHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No TroubleTicketsHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No TroubleTicketsHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(TroubleTicketsHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"troubleTicketIndex", "historyDate", "updatedBy",
            "problemDescription", "resoultionDescription", "status", "lastStatusUpdateTime", "createDate", "priority", "synopsis", "subscriberIndex",
            "masterTicketId", "lastModify", "customField1", "customField2", "customField3", "customField4", "customField5", "customField6",
            "customField7", "customField8", "customField9", "customField10", "customField11", "customField12", "customField13", "customField14",
            "customField15", "customField16", "customField17", "customField18", "customField19", "customField20"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class TroubleTicketsHistoryModelArgumentsResolver implements ArgumentsResolver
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
            TroubleTicketsHistoryModelImpl troubleTicketsHistoryModelImpl = (TroubleTicketsHistoryModelImpl) baseModel;
            long columnBitmask = troubleTicketsHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(troubleTicketsHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= troubleTicketsHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(troubleTicketsHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return TroubleTicketsHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return TroubleTicketsHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(TroubleTicketsHistoryModelImpl troubleTicketsHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = troubleTicketsHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = troubleTicketsHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}