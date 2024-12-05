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

import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.ServicesTransactionsTable;
import com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsImpl;
import com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.ServicesTransactionsPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.sql.Timestamp;

import java.util.Collections;
import java.util.Date;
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
 * The persistence implementation for the services transactions service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ServicesTransactionsPersistence.class, BasePersistence.class})
public class ServicesTransactionsPersistenceImpl extends BasePersistenceImpl<ServicesTransactions> implements ServicesTransactionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ServicesTransactionsUtil</code> to access the services transactions
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ServicesTransactionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByFixedDateServiceTransaction;
    private FinderPath _finderPathCountByFixedDateServiceTransaction;


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; or throws a
     * <code>NoSuchServicesTransactionsException</code> if it could not be found.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state,
            Date endDate, long companyId) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state,
                endDate, companyId);
        if (servicesTransactions == null)
        {
            StringBundler sb = new StringBundler(16);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("userIndex=");
            sb.append(userIndex);
            sb.append(", planIndex=");
            sb.append(planIndex);
            sb.append(", serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", serviceOptionIndex=");
            sb.append(serviceOptionIndex);
            sb.append(", state=");
            sb.append(state);
            sb.append(", endDate=");
            sb.append(endDate);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServicesTransactionsException(sb.toString());
        }
        return servicesTransactions;
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found.
     * Uses the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, long companyId)
    {
        return fetchByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, endDate, companyId, true);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{userIndex, planIndex, serviceIndex, serviceOptionIndex, state, _getTime(endDate), companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByFixedDateServiceTransaction, finderArgs);
        }
        if (result instanceof ServicesTransactions)
        {
            ServicesTransactions servicesTransactions = (ServicesTransactions) result;
            if ((userIndex != servicesTransactions.getUserIndex()) || (planIndex != servicesTransactions.getPlanIndex())
                    || (serviceIndex != servicesTransactions.getServiceIndex())
                    || (serviceOptionIndex != servicesTransactions.getServiceOptionIndex()) || (state != servicesTransactions.getState())
                    || !Objects.equals(endDate, servicesTransactions.getEndDate()) || (companyId != servicesTransactions.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(9);
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_USERINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_STATE_2);
            boolean bindEndDate = false;
            if (endDate == null)
            {
                sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_ENDDATE_1);
            }
            else
            {
                bindEndDate = true;
                sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_ENDDATE_2);
            }
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(state);
                if (bindEndDate)
                {
                    queryPos.add(new Timestamp(endDate.getTime()));
                }
                queryPos.add(companyId);
                List<ServicesTransactions> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByFixedDateServiceTransaction, finderArgs, list);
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
                                finderArgs = new Object[]{userIndex, planIndex, serviceIndex, serviceOptionIndex, state, _getTime(endDate),
                                        companyId};
                            }
                            _log.warn(
                                    "ServicesTransactionsPersistenceImpl.fetchByFixedDateServiceTransaction(long, long, int, int, int, Date, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServicesTransactions servicesTransactions = list.get(0);
                    result = servicesTransactions;
                    cacheResult(servicesTransactions);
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
            return (ServicesTransactions) result;
        }
    }


    /**
     * Removes the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and endDate =
     * &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the services transactions that was removed
     */
    @Override
    public ServicesTransactions removeByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, Date endDate, long companyId) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByFixedDateServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state,
                endDate, companyId);
        return remove(servicesTransactions);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63;
     * and endDate = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByFixedDateServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state, Date endDate,
            long companyId)
    {
        FinderPath finderPath = _finderPathCountByFixedDateServiceTransaction;
        Object[] finderArgs = new Object[]{userIndex, planIndex, serviceIndex, serviceOptionIndex, state, _getTime(endDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_USERINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_STATE_2);
            boolean bindEndDate = false;
            if (endDate == null)
            {
                sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_ENDDATE_1);
            }
            else
            {
                bindEndDate = true;
                sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_ENDDATE_2);
            }
            sb.append(_FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(state);
                if (bindEndDate)
                {
                    queryPos.add(new Timestamp(endDate.getTime()));
                }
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

    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_SERVICEOPTIONINDEX_2 = "servicesTransactions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_STATE_2 = "servicesTransactions.state = ? AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_ENDDATE_1 = "servicesTransactions.endDate IS NULL AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_ENDDATE_2 = "servicesTransactions.endDate = ? AND ";
    private static final String _FINDER_COLUMN_FIXEDDATESERVICETRANSACTION_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathFetchByAutrenewdServiceTransaction;
    private FinderPath _finderPathCountByAutrenewdServiceTransaction;


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; or throws a <code>NoSuchServicesTransactionsException</code> if it could
     * not be found.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state,
            long companyId) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state,
                companyId);
        if (servicesTransactions == null)
        {
            StringBundler sb = new StringBundler(14);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("userIndex=");
            sb.append(userIndex);
            sb.append(", planIndex=");
            sb.append(planIndex);
            sb.append(", serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", serviceOptionIndex=");
            sb.append(serviceOptionIndex);
            sb.append(", state=");
            sb.append(state);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServicesTransactionsException(sb.toString());
        }
        return servicesTransactions;
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, long companyId)
    {
        return fetchByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state, companyId, true);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{userIndex, planIndex, serviceIndex, serviceOptionIndex, state, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByAutrenewdServiceTransaction, finderArgs);
        }
        if (result instanceof ServicesTransactions)
        {
            ServicesTransactions servicesTransactions = (ServicesTransactions) result;
            if ((userIndex != servicesTransactions.getUserIndex()) || (planIndex != servicesTransactions.getPlanIndex())
                    || (serviceIndex != servicesTransactions.getServiceIndex())
                    || (serviceOptionIndex != servicesTransactions.getServiceOptionIndex()) || (state != servicesTransactions.getState())
                    || (companyId != servicesTransactions.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_USERINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_STATE_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                List<ServicesTransactions> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByAutrenewdServiceTransaction, finderArgs, list);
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
                                finderArgs = new Object[]{userIndex, planIndex, serviceIndex, serviceOptionIndex, state, companyId};
                            }
                            _log.warn(
                                    "ServicesTransactionsPersistenceImpl.fetchByAutrenewdServiceTransaction(long, long, int, int, int, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServicesTransactions servicesTransactions = list.get(0);
                    result = servicesTransactions;
                    cacheResult(servicesTransactions);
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
            return (ServicesTransactions) result;
        }
    }


    /**
     * Removes the services transactions where userIndex = &#63; and planIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63; and companyId
     * = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the services transactions that was removed
     */
    @Override
    public ServicesTransactions removeByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex,
            int state, long companyId) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByAutrenewdServiceTransaction(userIndex, planIndex, serviceIndex, serviceOptionIndex, state,
                companyId);
        return remove(servicesTransactions);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and serviceIndex = &#63; and serviceOptionIndex = &#63; and state = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByAutrenewdServiceTransaction(long userIndex, long planIndex, int serviceIndex, int serviceOptionIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathCountByAutrenewdServiceTransaction;
        Object[] finderArgs = new Object[]{userIndex, planIndex, serviceIndex, serviceOptionIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(7);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_USERINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_STATE_2);
            sb.append(_FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_SERVICEOPTIONINDEX_2 = "servicesTransactions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_STATE_2 = "servicesTransactions.state = ? AND ";
    private static final String _FINDER_COLUMN_AUTRENEWDSERVICETRANSACTION_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByActiveServicesTransactions;
    private FinderPath _finderPathWithPaginationCountByActiveServicesTransactions;


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId)
    {
        return findByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId,
            int start, int end)
    {
        return findByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByActiveServicesTransactions;
        finderArgs = new Object[]{userIndex, planIndex, state, _getTime(endDate), companyId, start, end, orderByComparator};
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (planIndex != servicesTransactions.getPlanIndex())
                            || (state != servicesTransactions.getState()) || (endDate.getTime() > servicesTransactions.getEndDate().getTime())
                            || (companyId != servicesTransactions.getCompanyId()))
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
                sb = new StringBundler(7 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(7);
            }
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_STATE_2);
            boolean bindEndDate = false;
            if (endDate == null)
            {
                sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_1);
            }
            else
            {
                bindEndDate = true;
                sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_2);
            }
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
                if (bindEndDate)
                {
                    queryPos.add(new Timestamp(endDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByActiveServicesTransactions_First(long userIndex, long planIndex, int state, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByActiveServicesTransactions_First(userIndex, planIndex, state, endDate, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state=");
        sb.append(state);
        sb.append(", endDate>=");
        sb.append(endDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByActiveServicesTransactions_First(long userIndex, long planIndex, int state, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByActiveServicesTransactions_Last(long userIndex, long planIndex, int state, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByActiveServicesTransactions_Last(userIndex, planIndex, state, endDate, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state=");
        sb.append(state);
        sb.append(", endDate>=");
        sb.append(endDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and endDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByActiveServicesTransactions_Last(long userIndex, long planIndex, int state, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByActiveServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            int state, Date endDate, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByActiveServicesTransactions_PrevAndNext(session, servicesTransactions, userIndex, planIndex, state, endDate, companyId,
                    orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByActiveServicesTransactions_PrevAndNext(session, servicesTransactions, userIndex, planIndex, state, endDate, companyId,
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


    protected ServicesTransactions getByActiveServicesTransactions_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long userIndex, long planIndex, int state, Date endDate, long companyId, OrderByComparator<ServicesTransactions> orderByComparator,
            boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    8 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(7);
        }
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_USERINDEX_2);
        sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_STATE_2);
        boolean bindEndDate = false;
        if (endDate == null)
        {
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_1);
        }
        else
        {
            bindEndDate = true;
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_2);
        }
        sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(planIndex);
        queryPos.add(state);
        if (bindEndDate)
        {
            queryPos.add(new Timestamp(endDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     */
    @Override
    public void removeByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByActiveServicesTransactions(userIndex, planIndex, state, endDate, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state = &#63; and endDate &ge; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param endDate the end date
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByActiveServicesTransactions(long userIndex, long planIndex, int state, Date endDate, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByActiveServicesTransactions;
        Object[] finderArgs = new Object[]{userIndex, planIndex, state, _getTime(endDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_STATE_2);
            boolean bindEndDate = false;
            if (endDate == null)
            {
                sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_1);
            }
            else
            {
                bindEndDate = true;
                sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_2);
            }
            sb.append(_FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
                if (bindEndDate)
                {
                    queryPos.add(new Timestamp(endDate.getTime()));
                }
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

    private static final String _FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_STATE_2 = "servicesTransactions.state = ? AND ";
    private static final String _FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_1 = "servicesTransactions.endDate IS NULL AND ";
    private static final String _FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_ENDDATE_2 = "servicesTransactions.endDate >= ? AND ";
    private static final String _FINDER_COLUMN_ACTIVESERVICESTRANSACTIONS_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByExpierServicesTransactions;
    private FinderPath _finderPathWithPaginationCountByExpierServicesTransactions;


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId)
    {
        return findByExpierServicesTransactions(userIndex, planIndex, endDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId, int start,
            int end)
    {
        return findByExpierServicesTransactions(userIndex, planIndex, endDate, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByExpierServicesTransactions(userIndex, planIndex, endDate, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByExpierServicesTransactions;
        finderArgs = new Object[]{userIndex, planIndex, _getTime(endDate), companyId, start, end, orderByComparator};
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (planIndex != servicesTransactions.getPlanIndex())
                            || (endDate.getTime() <= servicesTransactions.getEndDate().getTime())
                            || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_PLANINDEX_2);
            boolean bindEndDate = false;
            if (endDate == null)
            {
                sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_1);
            }
            else
            {
                bindEndDate = true;
                sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_2);
            }
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                if (bindEndDate)
                {
                    queryPos.add(new Timestamp(endDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByExpierServicesTransactions_First(long userIndex, long planIndex, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByExpierServicesTransactions_First(userIndex, planIndex, endDate, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", endDate<");
        sb.append(endDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByExpierServicesTransactions_First(long userIndex, long planIndex, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByExpierServicesTransactions(userIndex, planIndex, endDate, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByExpierServicesTransactions_Last(long userIndex, long planIndex, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByExpierServicesTransactions_Last(userIndex, planIndex, endDate, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", endDate<");
        sb.append(endDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByExpierServicesTransactions_Last(long userIndex, long planIndex, Date endDate, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByExpierServicesTransactions(userIndex, planIndex, endDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByExpierServicesTransactions(userIndex, planIndex, endDate, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * endDate &lt; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByExpierServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            Date endDate, long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByExpierServicesTransactions_PrevAndNext(session, servicesTransactions, userIndex, planIndex, endDate, companyId,
                    orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByExpierServicesTransactions_PrevAndNext(session, servicesTransactions, userIndex, planIndex, endDate, companyId,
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


    protected ServicesTransactions getByExpierServicesTransactions_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long userIndex, long planIndex, Date endDate, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_USERINDEX_2);
        sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_PLANINDEX_2);
        boolean bindEndDate = false;
        if (endDate == null)
        {
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_1);
        }
        else
        {
            bindEndDate = true;
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_2);
        }
        sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(planIndex);
        if (bindEndDate)
        {
            queryPos.add(new Timestamp(endDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and endDate &lt; &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     */
    @Override
    public void removeByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByExpierServicesTransactions(userIndex, planIndex, endDate, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and endDate &lt; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param endDate the end date
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByExpierServicesTransactions(long userIndex, long planIndex, Date endDate, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByExpierServicesTransactions;
        Object[] finderArgs = new Object[]{userIndex, planIndex, _getTime(endDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_PLANINDEX_2);
            boolean bindEndDate = false;
            if (endDate == null)
            {
                sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_1);
            }
            else
            {
                bindEndDate = true;
                sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_2);
            }
            sb.append(_FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                if (bindEndDate)
                {
                    queryPos.add(new Timestamp(endDate.getTime()));
                }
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

    private static final String _FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_1 = "servicesTransactions.endDate IS NULL AND ";
    private static final String _FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_ENDDATE_2 = "servicesTransactions.endDate < ? AND ";
    private static final String _FINDER_COLUMN_EXPIERSERVICESTRANSACTIONS_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServicesTransactions;
    private FinderPath _finderPathWithoutPaginationFindByServicesTransactions;
    private FinderPath _finderPathCountByServicesTransactions;


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId)
    {
        return findByServicesTransactions(userIndex, planIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId, int start, int end)
    {
        return findByServicesTransactions(userIndex, planIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByServicesTransactions(userIndex, planIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactions(long userIndex, long planIndex, int state, long companyId, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServicesTransactions;
                finderArgs = new Object[]{userIndex, planIndex, state, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServicesTransactions;
            finderArgs = new Object[]{userIndex, planIndex, state, companyId, start, end, orderByComparator};
        }
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (planIndex != servicesTransactions.getPlanIndex())
                            || (state != servicesTransactions.getState()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_STATE_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServicesTransactions_First(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServicesTransactions_First(userIndex, planIndex, state, companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServicesTransactions_First(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByServicesTransactions(userIndex, planIndex, state, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServicesTransactions_Last(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServicesTransactions_Last(userIndex, planIndex, state, companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServicesTransactions_Last(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByServicesTransactions(userIndex, planIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByServicesTransactions(userIndex, planIndex, state, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByServicesTransactions_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex, int state,
            long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByServicesTransactions_PrevAndNext(session, servicesTransactions, userIndex, planIndex, state, companyId, orderByComparator,
                    true);
            array[1] = servicesTransactions;
            array[2] = getByServicesTransactions_PrevAndNext(session, servicesTransactions, userIndex, planIndex, state, companyId, orderByComparator,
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


    protected ServicesTransactions getByServicesTransactions_PrevAndNext(Session session, ServicesTransactions servicesTransactions, long userIndex,
            long planIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_USERINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_STATE_2);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(planIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeByServicesTransactions(long userIndex, long planIndex, int state, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByServicesTransactions(userIndex, planIndex, state, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByServicesTransactions(long userIndex, long planIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServicesTransactions;
        Object[] finderArgs = new Object[]{userIndex, planIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_STATE_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONS_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONS_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONS_STATE_2 = "servicesTransactions.state = ? AND ";
    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONS_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServicesTransactionsStateNotEqual;
    private FinderPath _finderPathWithPaginationCountByServicesTransactionsStateNotEqual;


    /**
     * Returns all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId)
    {
        return findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId, int start,
            int end)
    {
        return findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByServicesTransactionsStateNotEqual;
        finderArgs = new Object[]{userIndex, planIndex, state, companyId, start, end, orderByComparator};
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (planIndex != servicesTransactions.getPlanIndex())
                            || (state == servicesTransactions.getState()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_STATE_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServicesTransactionsStateNotEqual_First(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServicesTransactionsStateNotEqual_First(userIndex, planIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServicesTransactionsStateNotEqual_First(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServicesTransactionsStateNotEqual_Last(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServicesTransactionsStateNotEqual_Last(userIndex, planIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServicesTransactionsStateNotEqual_Last(long userIndex, long planIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and planIndex = &#63; and
     * state &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByServicesTransactionsStateNotEqual_PrevAndNext(long serviceTransactionIndex, long userIndex, long planIndex,
            int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByServicesTransactionsStateNotEqual_PrevAndNext(session, servicesTransactions, userIndex, planIndex, state, companyId,
                    orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByServicesTransactionsStateNotEqual_PrevAndNext(session, servicesTransactions, userIndex, planIndex, state, companyId,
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


    protected ServicesTransactions getByServicesTransactionsStateNotEqual_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long userIndex, long planIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_USERINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_STATE_2);
        sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(planIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and planIndex =
     * &#63; and state &ne; &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByServicesTransactionsStateNotEqual(userIndex, planIndex, state, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and planIndex
     * = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByServicesTransactionsStateNotEqual(long userIndex, long planIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByServicesTransactionsStateNotEqual;
        Object[] finderArgs = new Object[]{userIndex, planIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_STATE_2);
            sb.append(_FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_STATE_2 = "servicesTransactions.state != ? AND ";
    private static final String _FINDER_COLUMN_SERVICESTRANSACTIONSSTATENOTEQUAL_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceIndexAndUserIndexAndState;
    private FinderPath _finderPathWithPaginationCountByServiceIndexAndUserIndexAndState;


    /**
     * Returns all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId)
    {
        return findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, int start, int end)
    {
        return findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByServiceIndexAndUserIndexAndState;
        finderArgs = new Object[]{userIndex, serviceIndex, planIndex, state, companyId, start, end, orderByComparator};
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (serviceIndex != servicesTransactions.getServiceIndex())
                            || (planIndex != servicesTransactions.getPlanIndex()) || (state == servicesTransactions.getState())
                            || (companyId != servicesTransactions.getCompanyId()))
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
                sb = new StringBundler(7 + (orderByComparator.getOrderByFields().length * 2));
            }
            else
            {
                sb = new StringBundler(7);
            }
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_STATE_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceIndexAndUserIndexAndState_First(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceIndexAndUserIndexAndState_First(userIndex, serviceIndex, planIndex, state,
                companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceIndexAndUserIndexAndState_First(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceIndexAndUserIndexAndState_Last(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceIndexAndUserIndexAndState_Last(userIndex, serviceIndex, planIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", planIndex=");
        sb.append(planIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceIndexAndUserIndexAndState_Last(long userIndex, int serviceIndex, long planIndex, int state,
            long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId, count - 1,
                count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceIndex = &#63;
     * and planIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByServiceIndexAndUserIndexAndState_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceIndex,
            long planIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByServiceIndexAndUserIndexAndState_PrevAndNext(session, servicesTransactions, userIndex, serviceIndex, planIndex, state,
                    companyId, orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByServiceIndexAndUserIndexAndState_PrevAndNext(session, servicesTransactions, userIndex, serviceIndex, planIndex, state,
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


    protected ServicesTransactions getByServiceIndexAndUserIndexAndState_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long userIndex, int serviceIndex, long planIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator,
            boolean previous)
    {
        StringBundler sb = null;
        if (orderByComparator != null)
        {
            sb = new StringBundler(
                    8 + (orderByComparator.getOrderByConditionFields().length * 3) + (orderByComparator.getOrderByFields().length * 3));
        }
        else
        {
            sb = new StringBundler(7);
        }
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_USERINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_SERVICEINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_PLANINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_STATE_2);
        sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(serviceIndex);
        queryPos.add(planIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and planIndex = &#63; and state &ne; &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByServiceIndexAndUserIndexAndState(userIndex, serviceIndex, planIndex, state, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and planIndex = &#63; and state &ne; &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param planIndex the plan index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByServiceIndexAndUserIndexAndState(long userIndex, int serviceIndex, long planIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByServiceIndexAndUserIndexAndState;
        Object[] finderArgs = new Object[]{userIndex, serviceIndex, planIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_PLANINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_STATE_2);
            sb.append(_FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceIndex);
                queryPos.add(planIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_PLANINDEX_2 = "servicesTransactions.planIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_STATE_2 = "servicesTransactions.state != ? AND ";
    private static final String _FINDER_COLUMN_SERVICEINDEXANDUSERINDEXANDSTATE_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceAndServiceOption;
    private FinderPath _finderPathWithoutPaginationFindByServiceAndServiceOption;
    private FinderPath _finderPathCountByServiceAndServiceOption;


    /**
     * Returns all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            int start, int end)
    {
        return findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceAndServiceOption;
                finderArgs = new Object[]{userIndex, serviceIndex, serviceOptionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceAndServiceOption;
            finderArgs = new Object[]{userIndex, serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator};
        }
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (serviceIndex != servicesTransactions.getServiceIndex())
                            || (serviceOptionIndex != servicesTransactions.getServiceOptionIndex())
                            || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceAndServiceOption_First(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceAndServiceOption_First(userIndex, serviceIndex, serviceOptionIndex, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceAndServiceOption_First(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceAndServiceOption_Last(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceAndServiceOption_Last(userIndex, serviceIndex, serviceOptionIndex, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceAndServiceOption_Last(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceIndex = &#63;
     * and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByServiceAndServiceOption_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceIndex,
            int serviceOptionIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByServiceAndServiceOption_PrevAndNext(session, servicesTransactions, userIndex, serviceIndex, serviceOptionIndex, companyId,
                    orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByServiceAndServiceOption_PrevAndNext(session, servicesTransactions, userIndex, serviceIndex, serviceOptionIndex, companyId,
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


    protected ServicesTransactions getByServiceAndServiceOption_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long userIndex, int serviceIndex, int serviceOptionIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator,
            boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_USERINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(serviceIndex);
        queryPos.add(serviceOptionIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByServiceAndServiceOption(userIndex, serviceIndex, serviceOptionIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByServiceAndServiceOption(long userIndex, int serviceIndex, int serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceAndServiceOption;
        Object[] finderArgs = new Object[]{userIndex, serviceIndex, serviceOptionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICEANDSERVICEOPTION_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceIndex);
                queryPos.add(serviceOptionIndex);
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

    private static final String _FINDER_COLUMN_SERVICEANDSERVICEOPTION_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDSERVICEOPTION_SERVICEOPTIONINDEX_2 = "servicesTransactions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICEANDSERVICEOPTION_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceTransactionFromServiceIndex;
    private FinderPath _finderPathWithoutPaginationFindByServiceTransactionFromServiceIndex;
    private FinderPath _finderPathCountByServiceTransactionFromServiceIndex;


    /**
     * Returns all the services transactionses where serviceIndex = &#63; and companyId =
     * &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId)
    {
        return findByServiceTransactionFromServiceIndex(serviceIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where serviceIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId, int start, int end)
    {
        return findByServiceTransactionFromServiceIndex(serviceIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByServiceTransactionFromServiceIndex(serviceIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceIndex(int serviceIndex, long companyId, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceTransactionFromServiceIndex;
                finderArgs = new Object[]{serviceIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceTransactionFromServiceIndex;
            finderArgs = new Object[]{serviceIndex, companyId, start, end, orderByComparator};
        }
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((serviceIndex != servicesTransactions.getServiceIndex()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceTransactionFromServiceIndex_First(int serviceIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceTransactionFromServiceIndex_First(serviceIndex, companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceTransactionFromServiceIndex_First(int serviceIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByServiceTransactionFromServiceIndex(serviceIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceTransactionFromServiceIndex_Last(int serviceIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceTransactionFromServiceIndex_Last(serviceIndex, companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("serviceIndex=");
        sb.append(serviceIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceTransactionFromServiceIndex_Last(int serviceIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByServiceTransactionFromServiceIndex(serviceIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByServiceTransactionFromServiceIndex(serviceIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where serviceIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByServiceTransactionFromServiceIndex_PrevAndNext(long serviceTransactionIndex, int serviceIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByServiceTransactionFromServiceIndex_PrevAndNext(session, servicesTransactions, serviceIndex, companyId, orderByComparator,
                    true);
            array[1] = servicesTransactions;
            array[2] = getByServiceTransactionFromServiceIndex_PrevAndNext(session, servicesTransactions, serviceIndex, companyId, orderByComparator,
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


    protected ServicesTransactions getByServiceTransactionFromServiceIndex_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            int serviceIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_SERVICEINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(serviceIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where serviceIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceTransactionFromServiceIndex(int serviceIndex, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByServiceTransactionFromServiceIndex(serviceIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where serviceIndex = &#63; and
     * companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByServiceTransactionFromServiceIndex(int serviceIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceTransactionFromServiceIndex;
        Object[] finderArgs = new Object[]{serviceIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(serviceIndex);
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

    private static final String _FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEINDEX_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceTransactionFromServiceOptionIndex;
    private FinderPath _finderPathWithoutPaginationFindByServiceTransactionFromServiceOptionIndex;
    private FinderPath _finderPathCountByServiceTransactionFromServiceOptionIndex;


    /**
     * Returns all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        return findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null);
    }


    /**
     * Returns a range of all the services transactionses where serviceIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId,
            int start, int end)
    {
        return findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceTransactionFromServiceOptionIndex;
                finderArgs = new Object[]{serviceIndex, serviceOptionIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceTransactionFromServiceOptionIndex;
            finderArgs = new Object[]{serviceIndex, serviceOptionIndex, companyId, start, end, orderByComparator};
        }
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((serviceIndex != servicesTransactions.getServiceIndex())
                            || (serviceOptionIndex != servicesTransactions.getServiceOptionIndex())
                            || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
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
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceTransactionFromServiceOptionIndex_First(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceTransactionFromServiceOptionIndex_First(serviceIndex, serviceOptionIndex, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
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
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceTransactionFromServiceOptionIndex_First(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByServiceTransactionFromServiceOptionIndex_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByServiceTransactionFromServiceOptionIndex_Last(serviceIndex, serviceOptionIndex, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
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
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where serviceIndex =
     * &#63; and serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByServiceTransactionFromServiceOptionIndex_Last(int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId, count - 1,
                count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where serviceIndex = &#63; and serviceOptionIndex =
     * &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByServiceTransactionFromServiceOptionIndex_PrevAndNext(long serviceTransactionIndex, int serviceIndex,
            int serviceOptionIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByServiceTransactionFromServiceOptionIndex_PrevAndNext(session, servicesTransactions, serviceIndex, serviceOptionIndex,
                    companyId, orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByServiceTransactionFromServiceOptionIndex_PrevAndNext(session, servicesTransactions, serviceIndex, serviceOptionIndex,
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


    protected ServicesTransactions getByServiceTransactionFromServiceOptionIndex_PrevAndNext(Session session,
            ServicesTransactions servicesTransactions, int serviceIndex, int serviceOptionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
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
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63; from the database.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByServiceTransactionFromServiceOptionIndex(serviceIndex, serviceOptionIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where serviceIndex = &#63; and
     * serviceOptionIndex = &#63; and companyId = &#63;.
     *
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByServiceTransactionFromServiceOptionIndex(int serviceIndex, int serviceOptionIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByServiceTransactionFromServiceOptionIndex;
        Object[] finderArgs = new Object[]{serviceIndex, serviceOptionIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_COMPANYID_2);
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

    private static final String _FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2 = "servicesTransactions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONFROMSERVICEOPTIONINDEX_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByByServiceOptionIndex;
    private FinderPath _finderPathWithPaginationCountByByServiceOptionIndex;


    /**
     * Returns all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId)
    {
        return findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId, int start,
            int end)
    {
        return findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByByServiceOptionIndex;
        finderArgs = new Object[]{userIndex, serviceOptionIndex, state, companyId, start, end, orderByComparator};
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (serviceOptionIndex != servicesTransactions.getServiceOptionIndex())
                            || (state == servicesTransactions.getState()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_STATE_2);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByByServiceOptionIndex_First(long userIndex, int serviceOptionIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByByServiceOptionIndex_First(userIndex, serviceOptionIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByByServiceOptionIndex_First(long userIndex, int serviceOptionIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByByServiceOptionIndex_Last(long userIndex, int serviceOptionIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByByServiceOptionIndex_Last(userIndex, serviceOptionIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", serviceOptionIndex=");
        sb.append(serviceOptionIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByByServiceOptionIndex_Last(long userIndex, int serviceOptionIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and serviceOptionIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByByServiceOptionIndex_PrevAndNext(long serviceTransactionIndex, long userIndex, int serviceOptionIndex,
            int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByByServiceOptionIndex_PrevAndNext(session, servicesTransactions, userIndex, serviceOptionIndex, state, companyId,
                    orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByByServiceOptionIndex_PrevAndNext(session, servicesTransactions, userIndex, serviceOptionIndex, state, companyId,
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


    protected ServicesTransactions getByByServiceOptionIndex_PrevAndNext(Session session, ServicesTransactions servicesTransactions, long userIndex,
            int serviceOptionIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
        sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_STATE_2);
        sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(serviceOptionIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63; from the
     * database.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByByServiceOptionIndex(userIndex, serviceOptionIndex, state, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceOptionIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceOptionIndex the service option index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countByByServiceOptionIndex(long userIndex, int serviceOptionIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountByByServiceOptionIndex;
        Object[] finderArgs = new Object[]{userIndex, serviceOptionIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_STATE_2);
            sb.append(_FINDER_COLUMN_BYSERVICEOPTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceOptionIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_BYSERVICEOPTIONINDEX_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_BYSERVICEOPTIONINDEX_SERVICEOPTIONINDEX_2 = "servicesTransactions.serviceOptionIndex = ? AND ";
    private static final String _FINDER_COLUMN_BYSERVICEOPTIONINDEX_STATE_2 = "servicesTransactions.state != ? AND ";
    private static final String _FINDER_COLUMN_BYSERVICEOPTIONINDEX_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathFetchBySubscriberIndexAndServiceIndex;
    private FinderPath _finderPathCountBySubscriberIndexAndServiceIndex;


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; or throws a <code>NoSuchServicesTransactionsException</code>
     * if it could not be found.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriberIndexAndServiceIndex(userIndex, serviceIndex, companyId);
        if (servicesTransactions == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("userIndex=");
            sb.append(userIndex);
            sb.append(", serviceIndex=");
            sb.append(serviceIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchServicesTransactionsException(sb.toString());
        }
        return servicesTransactions;
    }


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found. Uses
     * the finder cache.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId)
    {
        return fetchBySubscriberIndexAndServiceIndex(userIndex, serviceIndex, companyId, true);
    }


    /**
     * Returns the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; or returns <code>null</code> if it could not be found,
     * optionally using the finder cache.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{userIndex, serviceIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberIndexAndServiceIndex, finderArgs);
        }
        if (result instanceof ServicesTransactions)
        {
            ServicesTransactions servicesTransactions = (ServicesTransactions) result;
            if ((userIndex != servicesTransactions.getUserIndex()) || (serviceIndex != servicesTransactions.getServiceIndex())
                    || (companyId != servicesTransactions.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceIndex);
                queryPos.add(companyId);
                List<ServicesTransactions> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndexAndServiceIndex, finderArgs, list);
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
                                finderArgs = new Object[]{userIndex, serviceIndex, companyId};
                            }
                            _log.warn(
                                    "ServicesTransactionsPersistenceImpl.fetchBySubscriberIndexAndServiceIndex(long, int, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    ServicesTransactions servicesTransactions = list.get(0);
                    result = servicesTransactions;
                    cacheResult(servicesTransactions);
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
            return (ServicesTransactions) result;
        }
    }


    /**
     * Removes the services transactions where userIndex = &#63; and serviceIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the services transactions that was removed
     */
    @Override
    public ServicesTransactions removeBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findBySubscriberIndexAndServiceIndex(userIndex, serviceIndex, companyId);
        return remove(servicesTransactions);
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and
     * serviceIndex = &#63; and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param serviceIndex the service index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countBySubscriberIndexAndServiceIndex(long userIndex, int serviceIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndexAndServiceIndex;
        Object[] finderArgs = new Object[]{userIndex, serviceIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_SERVICEINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(serviceIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_SERVICEINDEX_2 = "servicesTransactions.serviceIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEXANDSERVICEINDEX_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberIndex;
    private FinderPath _finderPathCountBySubscriberIndex;


    /**
     * Returns all the services transactionses where userIndex = &#63; and companyId =
     * &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId)
    {
        return findBySubscriberIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where userIndex = &#63; and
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId, int start, int end)
    {
        return findBySubscriberIndex(userIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findBySubscriberIndex(userIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where userIndex = &#63;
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriberIndex(long userIndex, long companyId, int start, int end,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberIndex;
                finderArgs = new Object[]{userIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberIndex;
            finderArgs = new Object[]{userIndex, companyId, start, end, orderByComparator};
        }
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((userIndex != servicesTransactions.getUserIndex()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriberIndex_First(long userIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriberIndex_First(userIndex, companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriberIndex_First(long userIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findBySubscriberIndex(userIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriberIndex_Last(long userIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriberIndex_Last(userIndex, companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("userIndex=");
        sb.append(userIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where userIndex = &#63;
     * and companyId = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriberIndex_Last(long userIndex, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countBySubscriberIndex(userIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findBySubscriberIndex(userIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where userIndex = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param userIndex the user index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findBySubscriberIndex_PrevAndNext(long serviceTransactionIndex, long userIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getBySubscriberIndex_PrevAndNext(session, servicesTransactions, userIndex, companyId, orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getBySubscriberIndex_PrevAndNext(session, servicesTransactions, userIndex, companyId, orderByComparator, false);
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


    protected ServicesTransactions getBySubscriberIndex_PrevAndNext(Session session, ServicesTransactions servicesTransactions, long userIndex,
            long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_USERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(userIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where userIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberIndex(long userIndex, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findBySubscriberIndex(userIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where userIndex = &#63; and companyId
     * = &#63;.
     *
     * @param userIndex the user index
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countBySubscriberIndex(long userIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriberIndex;
        Object[] finderArgs = new Object[]{userIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_USERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(userIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_USERINDEX_2 = "servicesTransactions.userIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERINDEX_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionIdentifierIndex;
    private FinderPath _finderPathWithPaginationCountBySubscriptionIdentifierIndex;


    /**
     * Returns all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId)
    {
        return findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId, int start,
            int end)
    {
        return findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId, int start,
            int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriptionIdentifierIndex;
        finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId, start, end, orderByComparator};
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((subscriptionIdentifierIndex != servicesTransactions.getSubscriptionIdentifierIndex())
                            || (state == servicesTransactions.getState()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_STATE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriptionIdentifierIndex_First(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriptionIdentifierIndex_First(subscriptionIdentifierIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriptionIdentifierIndex_First(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriptionIdentifierIndex_Last(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriptionIdentifierIndex_Last(subscriptionIdentifierIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", state!=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriptionIdentifierIndex_Last(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where subscriptionIdentifierIndex = &#63; and state
     * &ne; &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findBySubscriptionIdentifierIndex_PrevAndNext(long serviceTransactionIndex, long subscriptionIdentifierIndex,
            int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getBySubscriptionIdentifierIndex_PrevAndNext(session, servicesTransactions, subscriptionIdentifierIndex, state, companyId,
                    orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getBySubscriptionIdentifierIndex_PrevAndNext(session, servicesTransactions, subscriptionIdentifierIndex, state, companyId,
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


    protected ServicesTransactions getBySubscriptionIdentifierIndex_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long subscriptionIdentifierIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_STATE_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriptionIdentifierIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state &ne; &#63; and companyId = &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, state, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where subscriptionIdentifierIndex =
     * &#63; and state &ne; &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriptionIdentifierIndex;
        Object[] finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_STATE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2 = "servicesTransactions.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_STATE_2 = "servicesTransactions.state != ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndState;
    private FinderPath _finderPathWithoutPaginationFindBySubscriptionIdentifierIndexAndState;
    private FinderPath _finderPathCountBySubscriptionIdentifierIndexAndState;


    /**
     * Returns all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        return findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end)
    {
        return findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId,
            int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriptionIdentifierIndexAndState;
                finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndState;
            finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId, start, end, orderByComparator};
        }
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if ((subscriptionIdentifierIndex != servicesTransactions.getSubscriptionIdentifierIndex())
                            || (state != servicesTransactions.getState()) || (companyId != servicesTransactions.getCompanyId()))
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(state);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriptionIdentifierIndexAndState_First(subscriptionIdentifierIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", state=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriptionIdentifierIndexAndState_First(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchBySubscriptionIdentifierIndexAndState_Last(subscriptionIdentifierIndex, state, companyId,
                orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", state=");
        sb.append(state);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where
     * subscriptionIdentifierIndex = &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchBySubscriptionIdentifierIndexAndState_Last(long subscriptionIdentifierIndex, int state, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where subscriptionIdentifierIndex = &#63; and state
     * = &#63; and companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findBySubscriptionIdentifierIndexAndState_PrevAndNext(long serviceTransactionIndex,
            long subscriptionIdentifierIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getBySubscriptionIdentifierIndexAndState_PrevAndNext(session, servicesTransactions, subscriptionIdentifierIndex, state,
                    companyId, orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getBySubscriptionIdentifierIndexAndState_PrevAndNext(session, servicesTransactions, subscriptionIdentifierIndex, state,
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


    protected ServicesTransactions getBySubscriptionIdentifierIndexAndState_PrevAndNext(Session session, ServicesTransactions servicesTransactions,
            long subscriptionIdentifierIndex, int state, long companyId, OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2);
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(subscriptionIdentifierIndex);
        queryPos.add(state);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where subscriptionIdentifierIndex = &#63;
     * and state = &#63; and companyId = &#63; from the database.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        for (ServicesTransactions servicesTransactions : findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where subscriptionIdentifierIndex =
     * &#63; and state = &#63; and companyId = &#63;.
     *
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param state the state
     * @param companyId the company ID
     * @return the number of matching services transactionses
     */
    @Override
    public int countBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state, long companyId)
    {
        FinderPath finderPath = _finderPathCountBySubscriptionIdentifierIndexAndState;
        Object[] finderArgs = new Object[]{subscriptionIdentifierIndex, state, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(state);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_SUBSCRIPTIONIDENTIFIERINDEX_2 = "servicesTransactions.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_STATE_2 = "servicesTransactions.state = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDSTATE_COMPANYID_2 = "servicesTransactions.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the services transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses where companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses where companyId =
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
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching services transactionses
     */
    @Override
    public List<ServicesTransactions> findByCompanyId(long companyId, int start, int end, OrderByComparator<ServicesTransactions> orderByComparator,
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
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ServicesTransactions servicesTransactions : list)
                {
                    if (companyId != servicesTransactions.getCompanyId())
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
            sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByCompanyId_First(long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByCompanyId_First(companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the first services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching services transactions, or <code>null</code> if a
     *         matching services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByCompanyId_First(long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        List<ServicesTransactions> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions
     * @throws NoSuchServicesTransactionsException if a matching services transactions
     *             could not be found
     */
    @Override
    public ServicesTransactions findByCompanyId_Last(long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
            throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByCompanyId_Last(companyId, orderByComparator);
        if (servicesTransactions != null)
        {
            return servicesTransactions;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchServicesTransactionsException(sb.toString());
    }


    /**
     * Returns the last services transactions in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching services transactions, or <code>null</code> if a matching
     *         services transactions could not be found
     */
    @Override
    public ServicesTransactions fetchByCompanyId_Last(long companyId, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ServicesTransactions> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the services transactionses before and after the current services
     * transactions in the ordered set where companyId = &#63;.
     *
     * @param serviceTransactionIndex the primary key of the current services transactions
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions[] findByCompanyId_PrevAndNext(long serviceTransactionIndex, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = findByPrimaryKey(serviceTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions[] array = new ServicesTransactionsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, servicesTransactions, companyId, orderByComparator, true);
            array[1] = servicesTransactions;
            array[2] = getByCompanyId_PrevAndNext(session, servicesTransactions, companyId, orderByComparator, false);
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


    protected ServicesTransactions getByCompanyId_PrevAndNext(Session session, ServicesTransactions servicesTransactions, long companyId,
            OrderByComparator<ServicesTransactions> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SERVICESTRANSACTIONS_WHERE);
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
            sb.append(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(servicesTransactions))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ServicesTransactions> list = query.list();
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
     * Removes all the services transactionses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ServicesTransactions servicesTransactions : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching services transactionses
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
            sb.append(_SQL_COUNT_SERVICESTRANSACTIONS_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "servicesTransactions.companyId = ?";


    public ServicesTransactionsPersistenceImpl()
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
        dbColumnNames.put("serviceBillState", "ServiceBillState");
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
        dbColumnNames.put("item", "Item");
        dbColumnNames.put("billingActionCode", "billingActionPerformed");
        setDBColumnNames(dbColumnNames);
        setModelClass(ServicesTransactions.class);
        setModelImplClass(ServicesTransactionsImpl.class);
        setModelPKClass(long.class);
        setTable(ServicesTransactionsTable.INSTANCE);
    }


    /**
     * Caches the services transactions in the entity cache if it is enabled.
     *
     * @param servicesTransactions the services transactions
     */
    @Override
    public void cacheResult(ServicesTransactions servicesTransactions)
    {
        dummyEntityCache.putResult(ServicesTransactionsImpl.class, servicesTransactions.getPrimaryKey(), servicesTransactions);
        dummyFinderCache.putResult(_finderPathFetchByFixedDateServiceTransaction,
                new Object[]{servicesTransactions.getUserIndex(), servicesTransactions.getPlanIndex(), servicesTransactions.getServiceIndex(),
                        servicesTransactions.getServiceOptionIndex(), servicesTransactions.getState(), servicesTransactions.getEndDate(),
                        servicesTransactions.getCompanyId()},
                servicesTransactions);
        dummyFinderCache.putResult(_finderPathFetchByAutrenewdServiceTransaction,
                new Object[]{servicesTransactions.getUserIndex(), servicesTransactions.getPlanIndex(), servicesTransactions.getServiceIndex(),
                        servicesTransactions.getServiceOptionIndex(), servicesTransactions.getState(), servicesTransactions.getCompanyId()},
                servicesTransactions);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndexAndServiceIndex,
                new Object[]{servicesTransactions.getUserIndex(), servicesTransactions.getServiceIndex(), servicesTransactions.getCompanyId()},
                servicesTransactions);
    }


    /**
     * Caches the services transactionses in the entity cache if it is enabled.
     *
     * @param servicesTransactionses the services transactionses
     */
    @Override
    public void cacheResult(List<ServicesTransactions> servicesTransactionses)
    {
        for (ServicesTransactions servicesTransactions : servicesTransactionses)
        {
            if (dummyEntityCache.getResult(ServicesTransactionsImpl.class, servicesTransactions.getPrimaryKey()) == null)
            {
                cacheResult(servicesTransactions);
            }
        }
    }


    /**
     * Clears the cache for all services transactionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ServicesTransactionsImpl.class);
        dummyFinderCache.clearCache(ServicesTransactionsImpl.class);
    }


    /**
     * Clears the cache for the services transactions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ServicesTransactions servicesTransactions)
    {
        dummyEntityCache.removeResult(ServicesTransactionsImpl.class, servicesTransactions);
    }


    @Override
    public void clearCache(List<ServicesTransactions> servicesTransactionses)
    {
        for (ServicesTransactions servicesTransactions : servicesTransactionses)
        {
            dummyEntityCache.removeResult(ServicesTransactionsImpl.class, servicesTransactions);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ServicesTransactionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ServicesTransactionsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ServicesTransactionsModelImpl servicesTransactionsModelImpl)
    {
        Object[] args = new Object[]{servicesTransactionsModelImpl.getUserIndex(), servicesTransactionsModelImpl.getPlanIndex(),
                servicesTransactionsModelImpl.getServiceIndex(), servicesTransactionsModelImpl.getServiceOptionIndex(),
                servicesTransactionsModelImpl.getState(), _getTime(servicesTransactionsModelImpl.getEndDate()),
                servicesTransactionsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByFixedDateServiceTransaction, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByFixedDateServiceTransaction, args, servicesTransactionsModelImpl);
        args = new Object[]{servicesTransactionsModelImpl.getUserIndex(), servicesTransactionsModelImpl.getPlanIndex(),
                servicesTransactionsModelImpl.getServiceIndex(), servicesTransactionsModelImpl.getServiceOptionIndex(),
                servicesTransactionsModelImpl.getState(), servicesTransactionsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByAutrenewdServiceTransaction, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByAutrenewdServiceTransaction, args, servicesTransactionsModelImpl);
        args = new Object[]{servicesTransactionsModelImpl.getUserIndex(), servicesTransactionsModelImpl.getServiceIndex(),
                servicesTransactionsModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberIndexAndServiceIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberIndexAndServiceIndex, args, servicesTransactionsModelImpl);
    }


    /**
     * Creates a new services transactions with the primary key. Does not add the services
     * transactions to the database.
     *
     * @param serviceTransactionIndex the primary key for the new services transactions
     * @return the new services transactions
     */
    @Override
    public ServicesTransactions create(long serviceTransactionIndex)
    {
        ServicesTransactions servicesTransactions = new ServicesTransactionsImpl();
        servicesTransactions.setNew(true);
        servicesTransactions.setPrimaryKey(serviceTransactionIndex);
        servicesTransactions.setCompanyId(CompanyThreadLocal.getCompanyId());
        return servicesTransactions;
    }


    /**
     * Removes the services transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions that was removed
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions remove(long serviceTransactionIndex) throws NoSuchServicesTransactionsException
    {
        return remove((Serializable) serviceTransactionIndex);
    }


    /**
     * Removes the services transactions with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the services transactions
     * @return the services transactions that was removed
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions remove(Serializable primaryKey) throws NoSuchServicesTransactionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            ServicesTransactions servicesTransactions = (ServicesTransactions) session.get(ServicesTransactionsImpl.class, primaryKey);
            if (servicesTransactions == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchServicesTransactionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(servicesTransactions);
        }
        catch (NoSuchServicesTransactionsException noSuchEntityException)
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
    protected ServicesTransactions removeImpl(ServicesTransactions servicesTransactions)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(servicesTransactions))
            {
                servicesTransactions = (ServicesTransactions) session.get(ServicesTransactionsImpl.class, servicesTransactions.getPrimaryKeyObj());
            }
            if (servicesTransactions != null)
            {
                session.delete(servicesTransactions);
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
        if (servicesTransactions != null)
        {
            clearCache(servicesTransactions);
        }
        return servicesTransactions;
    }


    @Override
    public ServicesTransactions updateImpl(ServicesTransactions servicesTransactions)
    {
        boolean isNew = servicesTransactions.isNew();
        if (!(servicesTransactions instanceof ServicesTransactionsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(servicesTransactions.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(servicesTransactions);
                throw new IllegalArgumentException("Implement ModelWrapper in servicesTransactions proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ServicesTransactions implementation " + servicesTransactions.getClass());
        }
        ServicesTransactionsModelImpl servicesTransactionsModelImpl = (ServicesTransactionsModelImpl) servicesTransactions;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(servicesTransactions);
            }
            else
            {
                servicesTransactions = (ServicesTransactions) session.merge(servicesTransactions);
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
        dummyEntityCache.putResult(ServicesTransactionsImpl.class, servicesTransactionsModelImpl, false, true);
        cacheUniqueFindersCache(servicesTransactionsModelImpl);
        if (isNew)
        {
            servicesTransactions.setNew(false);
        }
        servicesTransactions.resetOriginalValues();
        return servicesTransactions;
    }


    /**
     * Returns the services transactions with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the services transactions
     * @return the services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions findByPrimaryKey(Serializable primaryKey) throws NoSuchServicesTransactionsException
    {
        ServicesTransactions servicesTransactions = fetchByPrimaryKey(primaryKey);
        if (servicesTransactions == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchServicesTransactionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return servicesTransactions;
    }


    /**
     * Returns the services transactions with the primary key or throws a
     * <code>NoSuchServicesTransactionsException</code> if it could not be found.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions
     * @throws NoSuchServicesTransactionsException if a services transactions with the
     *             primary key could not be found
     */
    @Override
    public ServicesTransactions findByPrimaryKey(long serviceTransactionIndex) throws NoSuchServicesTransactionsException
    {
        return findByPrimaryKey((Serializable) serviceTransactionIndex);
    }


    /**
     * Returns the services transactions with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param serviceTransactionIndex the primary key of the services transactions
     * @return the services transactions, or <code>null</code> if a services transactions
     *         with the primary key could not be found
     */
    @Override
    public ServicesTransactions fetchByPrimaryKey(long serviceTransactionIndex)
    {
        return fetchByPrimaryKey((Serializable) serviceTransactionIndex);
    }


    /**
     * Returns all the services transactionses.
     *
     * @return the services transactionses
     */
    @Override
    public List<ServicesTransactions> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the services transactionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @return the range of services transactionses
     */
    @Override
    public List<ServicesTransactions> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the services transactionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of services transactionses
     */
    @Override
    public List<ServicesTransactions> findAll(int start, int end, OrderByComparator<ServicesTransactions> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the services transactionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ServicesTransactionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of services transactionses
     * @param end the upper bound of the range of services transactionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of services transactionses
     */
    @Override
    public List<ServicesTransactions> findAll(int start, int end, OrderByComparator<ServicesTransactions> orderByComparator, boolean useFinderCache)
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
        List<ServicesTransactions> list = null;
        if (useFinderCache)
        {
            list = (List<ServicesTransactions>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SERVICESTRANSACTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SERVICESTRANSACTIONS;
                sql = sql.concat(ServicesTransactionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ServicesTransactions>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the services transactionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ServicesTransactions servicesTransactions : findAll())
        {
            remove(servicesTransactions);
        }
    }


    /**
     * Returns the number of services transactionses.
     *
     * @return the number of services transactionses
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
                Query query = session.createQuery(_SQL_COUNT_SERVICESTRANSACTIONS);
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
        return "ServiceTransactionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SERVICESTRANSACTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ServicesTransactionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the services transactions persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ServicesTransactionsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByFixedDateServiceTransaction = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByFixedDateServiceTransaction",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Integer.class.getName(),
                        Date.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "ServiceIndex", "ServiceOptionIndex", "State", "EndDate", "companyId"}, true);
        _finderPathCountByFixedDateServiceTransaction = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByFixedDateServiceTransaction",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Integer.class.getName(),
                        Date.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "ServiceIndex", "ServiceOptionIndex", "State", "EndDate", "companyId"}, false);
        _finderPathFetchByAutrenewdServiceTransaction = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByAutrenewdServiceTransaction",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Integer.class.getName(),
                        Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "ServiceIndex", "ServiceOptionIndex", "State", "companyId"}, true);
        _finderPathCountByAutrenewdServiceTransaction = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByAutrenewdServiceTransaction",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Integer.class.getName(),
                        Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "ServiceIndex", "ServiceOptionIndex", "State", "companyId"}, false);
        _finderPathWithPaginationFindByActiveServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByActiveServicesTransactions",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Date.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "EndDate", "companyId"}, true);
        _finderPathWithPaginationCountByActiveServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countByActiveServicesTransactions",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "EndDate", "companyId"}, false);
        _finderPathWithPaginationFindByExpierServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByExpierServicesTransactions",
                new String[]{Long.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "PlanIndex", "EndDate", "companyId"}, true);
        _finderPathWithPaginationCountByExpierServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countByExpierServicesTransactions",
                new String[]{Long.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "EndDate", "companyId"}, false);
        _finderPathWithPaginationFindByServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServicesTransactions",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "companyId"}, true);
        _finderPathWithoutPaginationFindByServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServicesTransactions", new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "companyId"}, true);
        _finderPathCountByServicesTransactions = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServicesTransactions",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "companyId"}, false);
        _finderPathWithPaginationFindByServicesTransactionsStateNotEqual = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServicesTransactionsStateNotEqual",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "companyId"}, true);
        _finderPathWithPaginationCountByServicesTransactionsStateNotEqual = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countByServicesTransactionsStateNotEqual",
                new String[]{Long.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "PlanIndex", "State", "companyId"}, false);
        _finderPathWithPaginationFindByServiceIndexAndUserIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceIndexAndUserIndexAndState",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "PlanIndex", "State", "companyId"}, true);
        _finderPathWithPaginationCountByServiceIndexAndUserIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countByServiceIndexAndUserIndexAndState",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "PlanIndex", "State", "companyId"}, false);
        _finderPathWithPaginationFindByServiceAndServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceAndServiceOption",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "ServiceOptionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceAndServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceAndServiceOption",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "ServiceOptionIndex", "companyId"}, true);
        _finderPathCountByServiceAndServiceOption = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceAndServiceOption",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "ServiceOptionIndex", "companyId"}, false);
        _finderPathWithPaginationFindByServiceTransactionFromServiceIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByServiceTransactionFromServiceIndex", new String[]{Integer.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ServiceIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceTransactionFromServiceIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceTransactionFromServiceIndex", new String[]{Integer.class.getName(), Long.class.getName()},
                new String[]{"ServiceIndex", "companyId"}, true);
        _finderPathCountByServiceTransactionFromServiceIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByServiceTransactionFromServiceIndex", new String[]{Integer.class.getName(), Long.class.getName()},
                new String[]{"ServiceIndex", "companyId"}, false);
        _finderPathWithPaginationFindByServiceTransactionFromServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceTransactionFromServiceOptionIndex", new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"ServiceIndex", "ServiceOptionIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceTransactionFromServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceTransactionFromServiceOptionIndex",
                new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"ServiceIndex", "ServiceOptionIndex", "companyId"}, true);
        _finderPathCountByServiceTransactionFromServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByServiceTransactionFromServiceOptionIndex",
                new String[]{Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"ServiceIndex", "ServiceOptionIndex", "companyId"}, false);
        _finderPathWithPaginationFindByByServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByByServiceOptionIndex",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "ServiceOptionIndex", "State", "companyId"}, true);
        _finderPathWithPaginationCountByByServiceOptionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByByServiceOptionIndex",
                new String[]{Long.class.getName(), Integer.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceOptionIndex", "State", "companyId"}, false);
        _finderPathFetchBySubscriberIndexAndServiceIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberIndexAndServiceIndex",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "companyId"}, true);
        _finderPathCountBySubscriberIndexAndServiceIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberIndexAndServiceIndex", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"userIndex", "ServiceIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"userIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"userIndex", "companyId"}, true);
        _finderPathCountBySubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"userIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriptionIdentifierIndex", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriptionIdentifierIndex", "State", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriptionIdentifierIndex", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"subscriptionIdentifierIndex", "State", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriptionIdentifierIndexAndState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"subscriptionIdentifierIndex", "State", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriptionIdentifierIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriptionIdentifierIndexAndState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"subscriptionIdentifierIndex", "State", "companyId"}, true);
        _finderPathCountBySubscriptionIdentifierIndexAndState = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriptionIdentifierIndexAndState", new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"subscriptionIdentifierIndex", "State", "companyId"}, false);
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
        dummyEntityCache.removeCache(ServicesTransactionsImpl.class.getName());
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


    private static Long _getTime(Date date)
    {
        if (date == null)
        {
            return null;
        }
        return date.getTime();
    }

    private static final String _SQL_SELECT_SERVICESTRANSACTIONS = "SELECT servicesTransactions FROM ServicesTransactions servicesTransactions";
    private static final String _SQL_SELECT_SERVICESTRANSACTIONS_WHERE = "SELECT servicesTransactions FROM ServicesTransactions servicesTransactions WHERE ";
    private static final String _SQL_COUNT_SERVICESTRANSACTIONS = "SELECT COUNT(servicesTransactions) FROM ServicesTransactions servicesTransactions";
    private static final String _SQL_COUNT_SERVICESTRANSACTIONS_WHERE = "SELECT COUNT(servicesTransactions) FROM ServicesTransactions servicesTransactions WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "servicesTransactions.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ServicesTransactions exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ServicesTransactions exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ServicesTransactionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceTransactionIndex", "serviceIndex",
            "servicePurchaseDate", "serviceActivationDate", "startDate", "endDate", "inputData1", "inputData2", "inputData3", "inputData4",
            "inputData5", "inputData6", "inputData7", "inputData8", "inputData9", "inputData10", "provisioningStatus", "state", "serviceBillState",
            "serviceCycleCount", "alertsCount", "serviceOptionIndex", "inputData12", "inputData13", "inputData14", "inputData15", "inputData16",
            "inputData17", "inputData18", "inputData19", "inputData20", "inputData21", "inputData22", "inputData23", "inputData24", "inputData25",
            "inputData26", "inputData27", "inputData28", "inputData29", "inputData30", "planIndex", "serviceTokens", "ratingTokens", "priorityTokens",
            "suspendDate", "deposit", "depositWaiverAmount", "setupFeeWaiverAmount", "item", "billingActionCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ServicesTransactionsModelArgumentsResolver implements ArgumentsResolver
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
            ServicesTransactionsModelImpl servicesTransactionsModelImpl = (ServicesTransactionsModelImpl) baseModel;
            long columnBitmask = servicesTransactionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(servicesTransactionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= servicesTransactionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(servicesTransactionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ServicesTransactionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ServicesTransactionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ServicesTransactionsModelImpl servicesTransactionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = servicesTransactionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = servicesTransactionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}