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

import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsUpdateHistoryException;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistory;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsUpdateHistoryTable;
import com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsUpdateHistoryImpl;
import com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsUpdateHistoryModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.ServicesTransactionsUpdateHistoryPersistence;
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
 * The persistence implementation for the services transactions update history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServicesTransactionsUpdateHistoryPersistence.class, BasePersistence.class})
public class ServicesTransactionsUpdateHistoryPersistenceImpl extends BasePersistenceImpl<ServicesTransactionsUpdateHistory>
        implements
            ServicesTransactionsUpdateHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServicesTransactionsUpdateHistoryUtil</code> to access the services
     * transactions update history persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServicesTransactionsUpdateHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the services transactions update histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactions update histories where companyId =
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
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @return the range of matching services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactions update histories where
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
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactions update histories where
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
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator, boolean useFinderCache)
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
        List<ServicesTransactionsUpdateHistory> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactionsUpdateHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory : list)
                {
                    if (companyId != servicesTransactionsUpdateHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsUpdateHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServicesTransactionsUpdateHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a matching services
     *             transactions update history could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory findByCompanyId_First(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (servicesTransactionsUpdateHistory != null)
        {
            return servicesTransactionsUpdateHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsUpdateHistoryException(sb.toString());
    }


    /**
     * Returns the first services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions update history, or
     *         <code>null</code> if a matching services transactions update history could
     *         not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory fetchByCompanyId_First(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        List<ServicesTransactionsUpdateHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a matching services
     *             transactions update history could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory findByCompanyId_Last(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (servicesTransactionsUpdateHistory != null)
        {
            return servicesTransactionsUpdateHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsUpdateHistoryException(sb.toString());
    }


    /**
     * Returns the last services transactions update history in the ordered set where
     * companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions update history, or
     *         <code>null</code> if a matching services transactions update history could
     *         not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory fetchByCompanyId_Last(long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactionsUpdateHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactions update histories before and after the current
     * services transactions update history in the ordered set where companyId = &#63;.
     *
     * @param historyIndex the primary key of the current services transactions update
     *            history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory[] findByCompanyId_PrevAndNext(long historyIndex, long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory = findByPrimaryKey(historyIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactionsUpdateHistory[] array = new ServicesTransactionsUpdateHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, servicesTransactionsUpdateHistory, companyId, orderByComparator, true);
            array[1] = servicesTransactionsUpdateHistory;
            array[2] = getByCompanyId_PrevAndNext(session, servicesTransactionsUpdateHistory, companyId, orderByComparator, false);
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


    protected ServicesTransactionsUpdateHistory getByCompanyId_PrevAndNext(Session session,
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory, long companyId,
            OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY_WHERE);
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
            sb.append(ServicesTransactionsUpdateHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactionsUpdateHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactionsUpdateHistory> list = query.list();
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
     * Removes all the services transactions update histories where companyId = &#63; from
     * the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(servicesTransactionsUpdateHistory);
        }
    }


    /**
     * Returns the number of services transactions update histories where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching services transactions update histories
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
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONSUPDATEHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "servicesTransactionsUpdateHistory.companyId = ?";


    public ServicesTransactionsUpdateHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceTransactionIndex", "ServiceTransactionIndex");
        dbColumnNames.put("serviceIndex", "ServiceIndex");
        dbColumnNames.put("servicePurchaseDate", "ServicePurchaseDate");
        dbColumnNames.put("serviceActivationDate", "ServiceActivationDate");
        dbColumnNames.put("startDate", "StartDate");
        dbColumnNames.put("endDate", "EndDate");
        dbColumnNames.put("inputData1", "InputData1");
        dbColumnNames.put("inputData2", "InputData2");
        dbColumnNames.put("inputData3", "InputData3");
        dbColumnNames.put("inputData4", "InputData4");
        dbColumnNames.put("inputData5", "InputData5");
        dbColumnNames.put("inputData6", "InputData6");
        dbColumnNames.put("inputData7", "InputData7");
        dbColumnNames.put("inputData8", "InputData8");
        dbColumnNames.put("inputData9", "InputData9");
        dbColumnNames.put("inputData10", "InputData10");
        dbColumnNames.put("provisioningStatus", "ProvisioningStatus");
        dbColumnNames.put("state", "State");
        dbColumnNames.put("serviceCycleCount", "ServiceCycleCount");
        dbColumnNames.put("alertsCount", "AlertsCount");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("inputData12", "InputData12");
        dbColumnNames.put("inputData13", "InputData13");
        dbColumnNames.put("inputData14", "InputData14");
        dbColumnNames.put("inputData15", "InputData15");
        dbColumnNames.put("inputData16", "InputData16");
        dbColumnNames.put("inputData17", "InputData17");
        dbColumnNames.put("inputData18", "InputData18");
        dbColumnNames.put("inputData19", "InputData19");
        dbColumnNames.put("inputData20", "InputData20");
        dbColumnNames.put("inputData21", "InputData21");
        dbColumnNames.put("inputData22", "InputData22");
        dbColumnNames.put("inputData23", "InputData23");
        dbColumnNames.put("inputData24", "InputData24");
        dbColumnNames.put("inputData25", "InputData25");
        dbColumnNames.put("inputData26", "InputData26");
        dbColumnNames.put("inputData27", "InputData27");
        dbColumnNames.put("inputData28", "InputData28");
        dbColumnNames.put("inputData29", "InputData29");
        dbColumnNames.put("inputData30", "InputData30");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("serviceTokens", "ServiceTokens");
        dbColumnNames.put("ratingTokens", "RatingTokens");
        dbColumnNames.put("priorityTokens", "PriorityTokens");
        dbColumnNames.put("suspendDate", "SuspendDate");
        dbColumnNames.put("deposit", "Deposit");
        dbColumnNames.put("depositWaiverAmount", "DepositWaiverAmount");
        dbColumnNames.put("setupFeeWaiverAmount", "SetupFeeWaiverAmount");
        dbColumnNames.put("billingActionCode", "billingActionPerformed");
        dbColumnNames.put("taxExemptionCode", "TaxExemptionCode");
        dbColumnNames.put("taxSitusRule", "TaxSitusRule");
        dbColumnNames.put("regulatoryCode", "RegulatoryCode");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServicesTransactionsUpdateHistory.class);
        setModelImplClass(ServicesTransactionsUpdateHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(ServicesTransactionsUpdateHistoryTable.INSTANCE);
    }


    /**
     * Caches the services transactions update history in the entity cache if it is
     * enabled.
     *
     * @param servicesTransactionsUpdateHistory the services transactions update history
     */
    @Override
    public void cacheResult(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        dummyEntityCache.putResult(ServicesTransactionsUpdateHistoryImpl.class, servicesTransactionsUpdateHistory.getPrimaryKey(),
                servicesTransactionsUpdateHistory);
    }


    /**
     * Caches the services transactions update histories in the entity cache if it is
     * enabled.
     *
     * @param servicesTransactionsUpdateHistories the services transactions update
     *            histories
     */
    @Override
    public void cacheResult(List<ServicesTransactionsUpdateHistory> servicesTransactionsUpdateHistories)
    {
        for (ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory : servicesTransactionsUpdateHistories)
        {
            if (dummyEntityCache.getResult(ServicesTransactionsUpdateHistoryImpl.class, servicesTransactionsUpdateHistory.getPrimaryKey()) == null)
            {
                cacheResult(servicesTransactionsUpdateHistory);
            }
        }
    }


    /**
     * Clears the cache for all services transactions update histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ServicesTransactionsUpdateHistoryImpl.class);
        dummyFinderCache.clearCache(ServicesTransactionsUpdateHistoryImpl.class);
    }


    /**
     * Clears the cache for the services transactions update history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        dummyEntityCache.removeResult(ServicesTransactionsUpdateHistoryImpl.class, servicesTransactionsUpdateHistory);
    }


    @Override
    public void clearCache(List<ServicesTransactionsUpdateHistory> servicesTransactionsUpdateHistories)
    {
        for (ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory : servicesTransactionsUpdateHistories)
        {
            dummyEntityCache.removeResult(ServicesTransactionsUpdateHistoryImpl.class, servicesTransactionsUpdateHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ServicesTransactionsUpdateHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ServicesTransactionsUpdateHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new services transactions update history with the primary key. Does not
     * add the services transactions update history to the database.
     *
     * @param historyIndex the primary key for the new services transactions update
     *            history
     * @return the new services transactions update history
     */
    @Override
    public ServicesTransactionsUpdateHistory create(long historyIndex)
    {
        ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory = new ServicesTransactionsUpdateHistoryImpl();
        servicesTransactionsUpdateHistory.setNew(true);
        servicesTransactionsUpdateHistory.setPrimaryKey(historyIndex);
        servicesTransactionsUpdateHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return servicesTransactionsUpdateHistory;
    }


    /**
     * Removes the services transactions update history with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history that was removed
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory remove(long historyIndex) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        return remove((Serializable) historyIndex);
    }


    /**
     * Removes the services transactions update history with the primary key from the
     * database. Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the services transactions update history
     * @return the services transactions update history that was removed
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory remove(Serializable primaryKey) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory = (ServicesTransactionsUpdateHistory) session
                    .get(ServicesTransactionsUpdateHistoryImpl.class, primaryKey);
            if (servicesTransactionsUpdateHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServicesTransactionsUpdateHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(servicesTransactionsUpdateHistory);
        }
        catch (NoSuchServicesTransactionsUpdateHistoryException noSuchEntityException)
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
    protected ServicesTransactionsUpdateHistory removeImpl(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(servicesTransactionsUpdateHistory))
            {
                servicesTransactionsUpdateHistory = (ServicesTransactionsUpdateHistory) session.get(ServicesTransactionsUpdateHistoryImpl.class,
                        servicesTransactionsUpdateHistory.getPrimaryKeyObj());
            }
            if (servicesTransactionsUpdateHistory != null)
            {
                session.delete(servicesTransactionsUpdateHistory);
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
        if (servicesTransactionsUpdateHistory != null)
        {
            clearCache(servicesTransactionsUpdateHistory);
        }
        return servicesTransactionsUpdateHistory;
    }


    @Override
    public ServicesTransactionsUpdateHistory updateImpl(ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory)
    {
        boolean isNew = servicesTransactionsUpdateHistory.isNew();
        if (!(servicesTransactionsUpdateHistory instanceof ServicesTransactionsUpdateHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(servicesTransactionsUpdateHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(servicesTransactionsUpdateHistory);
                throw new IllegalArgumentException(
                        "Implement ModelWrapper in servicesTransactionsUpdateHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ServicesTransactionsUpdateHistory implementation "
                    + servicesTransactionsUpdateHistory.getClass());
        }
        ServicesTransactionsUpdateHistoryModelImpl servicesTransactionsUpdateHistoryModelImpl = (ServicesTransactionsUpdateHistoryModelImpl) servicesTransactionsUpdateHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(servicesTransactionsUpdateHistory);
            }
            else
            {
                servicesTransactionsUpdateHistory = (ServicesTransactionsUpdateHistory) session.merge(servicesTransactionsUpdateHistory);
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
        dummyEntityCache.putResult(ServicesTransactionsUpdateHistoryImpl.class, servicesTransactionsUpdateHistoryModelImpl, false, true);
        if (isNew)
        {
            servicesTransactionsUpdateHistory.setNew(false);
        }
        servicesTransactionsUpdateHistory.resetOriginalValues();
        return servicesTransactionsUpdateHistory;
    }


    /**
     * Returns the services transactions update history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory = fetchByPrimaryKey(primaryKey);
        if (servicesTransactionsUpdateHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServicesTransactionsUpdateHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return servicesTransactionsUpdateHistory;
    }


    /**
     * Returns the services transactions update history with the primary key or throws a
     * <code>NoSuchServicesTransactionsUpdateHistoryException</code> if it could not be
     * found.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history
     * @throws NoSuchServicesTransactionsUpdateHistoryException if a services transactions
     *             update history with the primary key could not be found
     */
    @Override
    public ServicesTransactionsUpdateHistory findByPrimaryKey(long historyIndex) throws NoSuchServicesTransactionsUpdateHistoryException
    {
        return findByPrimaryKey((Serializable) historyIndex);
    }


    /**
     * Returns the services transactions update history with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param historyIndex the primary key of the services transactions update history
     * @return the services transactions update history, or <code>null</code> if a
     *         services transactions update history with the primary key could not be
     *         found
     */
    @Override
    public ServicesTransactionsUpdateHistory fetchByPrimaryKey(long historyIndex)
    {
        return fetchByPrimaryKey((Serializable) historyIndex);
    }


    /**
     * Returns all the services transactions update histories.
     *
     * @return the services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactions update histories.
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
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @return the range of services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactions update histories.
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
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findAll(int start, int end, OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactions update histories.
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
     * <code>ServicesTransactionsUpdateHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactions update histories
     * @param end the upper bound of the range of services transactions update histories
     *            (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of services transactions update histories
     */
    @Override
    public List<ServicesTransactionsUpdateHistory> findAll(int start, int end, OrderByComparator<ServicesTransactionsUpdateHistory> orderByComparator,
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
        List<ServicesTransactionsUpdateHistory> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactionsUpdateHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY;
                sql = sql.concat(ServicesTransactionsUpdateHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServicesTransactionsUpdateHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the services transactions update histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory : findAll())
        {
            remove(servicesTransactionsUpdateHistory);
        }
    }


    /**
     * Returns the number of services transactions update histories.
     *
     * @return the number of services transactions update histories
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
                Query query = session.createQuery(_SQL_COUNT_SERVICESTRANSACTIONSUPDATEHISTORY);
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
        return "historyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServicesTransactionsUpdateHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the services transactions update history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ServicesTransactionsUpdateHistoryModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(ServicesTransactionsUpdateHistoryImpl.class.getName());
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
    private static final String _SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY = "SELECT servicesTransactionsUpdateHistory FROM ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory";
    private static final String _SQL_SELECT_SERVICESTRANSACTIONSUPDATEHISTORY_WHERE = "SELECT servicesTransactionsUpdateHistory FROM ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory WHERE ";
    private static final String _SQL_COUNT_SERVICESTRANSACTIONSUPDATEHISTORY = "SELECT COUNT(servicesTransactionsUpdateHistory) FROM ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory";
    private static final String _SQL_COUNT_SERVICESTRANSACTIONSUPDATEHISTORY_WHERE = "SELECT COUNT(servicesTransactionsUpdateHistory) FROM ServicesTransactionsUpdateHistory servicesTransactionsUpdateHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "servicesTransactionsUpdateHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServicesTransactionsUpdateHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServicesTransactionsUpdateHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServicesTransactionsUpdateHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceTransactionIndex", "serviceIndex",
            "servicePurchaseDate", "serviceActivationDate", "startDate", "endDate", "inputData1", "inputData2", "inputData3", "inputData4",
            "inputData5", "inputData6", "inputData7", "inputData8", "inputData9", "inputData10", "provisioningStatus", "state", "serviceCycleCount",
            "alertsCount", "serviceOptionIndex", "inputData12", "inputData13", "inputData14", "inputData15", "inputData16", "inputData17",
            "inputData18", "inputData19", "inputData20", "inputData21", "inputData22", "inputData23", "inputData24", "inputData25", "inputData26",
            "inputData27", "inputData28", "inputData29", "inputData30", "planIndex", "serviceTokens", "ratingTokens", "priorityTokens", "suspendDate",
            "deposit", "depositWaiverAmount", "setupFeeWaiverAmount", "billingActionCode", "taxExemptionCode", "taxSitusRule", "regulatoryCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServicesTransactionsUpdateHistoryModelArgumentsResolver implements ArgumentsResolver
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
            ServicesTransactionsUpdateHistoryModelImpl servicesTransactionsUpdateHistoryModelImpl = (ServicesTransactionsUpdateHistoryModelImpl) baseModel;
            long columnBitmask = servicesTransactionsUpdateHistoryModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(servicesTransactionsUpdateHistoryModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= servicesTransactionsUpdateHistoryModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(servicesTransactionsUpdateHistoryModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServicesTransactionsUpdateHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServicesTransactionsUpdateHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServicesTransactionsUpdateHistoryModelImpl servicesTransactionsUpdateHistoryModelImpl, String[] columnNames,
                boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = servicesTransactionsUpdateHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = servicesTransactionsUpdateHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}