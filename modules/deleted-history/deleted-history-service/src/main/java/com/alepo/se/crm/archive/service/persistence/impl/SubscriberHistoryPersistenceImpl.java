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
package com.alepo.se.crm.archive.service.persistence.impl;

import com.alepo.se.crm.archive.exception.NoSuchSubscriberHistoryException;
import com.alepo.se.crm.archive.model.SubscriberHistory;
import com.alepo.se.crm.archive.model.SubscriberHistoryTable;
import com.alepo.se.crm.archive.model.impl.SubscriberHistoryImpl;
import com.alepo.se.crm.archive.model.impl.SubscriberHistoryModelImpl;
import com.alepo.se.crm.archive.service.persistence.SubscriberHistoryPersistence;
import com.alepo.se.crm.archive.service.persistence.impl.constants.deletedhistoryPersistenceConstants;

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

import java.util.Arrays;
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
 * The persistence implementation for the subscriber history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {SubscriberHistoryPersistence.class, BasePersistence.class})
public class SubscriberHistoryPersistenceImpl extends BasePersistenceImpl<SubscriberHistory> implements SubscriberHistoryPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>SubscriberHistoryUtil</code> to access the subscriber history persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = SubscriberHistoryImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the subscriber histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching subscriber histories
     */
    @Override
    public List<SubscriberHistory> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @return the range of matching subscriber histories
     */
    @Override
    public List<SubscriberHistory> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching subscriber histories
     */
    @Override
    public List<SubscriberHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber histories where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching subscriber histories
     */
    @Override
    public List<SubscriberHistory> findByCompanyId(long companyId, int start, int end, OrderByComparator<SubscriberHistory> orderByComparator,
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
        List<SubscriberHistory> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (SubscriberHistory subscriberHistory : list)
                {
                    if (companyId != subscriberHistory.getCompanyId())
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
            sb.append(_SQL_SELECT_SUBSCRIBERHISTORY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(SubscriberHistoryModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<SubscriberHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber history
     * @throws NoSuchSubscriberHistoryException if a matching subscriber history could not
     *             be found
     */
    @Override
    public SubscriberHistory findByCompanyId_First(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
            throws NoSuchSubscriberHistoryException
    {
        SubscriberHistory subscriberHistory = fetchByCompanyId_First(companyId, orderByComparator);
        if (subscriberHistory != null)
        {
            return subscriberHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberHistoryException(sb.toString());
    }


    /**
     * Returns the first subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching subscriber history, or <code>null</code> if a matching
     *         subscriber history could not be found
     */
    @Override
    public SubscriberHistory fetchByCompanyId_First(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        List<SubscriberHistory> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber history
     * @throws NoSuchSubscriberHistoryException if a matching subscriber history could not
     *             be found
     */
    @Override
    public SubscriberHistory findByCompanyId_Last(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
            throws NoSuchSubscriberHistoryException
    {
        SubscriberHistory subscriberHistory = fetchByCompanyId_Last(companyId, orderByComparator);
        if (subscriberHistory != null)
        {
            return subscriberHistory;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchSubscriberHistoryException(sb.toString());
    }


    /**
     * Returns the last subscriber history in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching subscriber history, or <code>null</code> if a matching
     *         subscriber history could not be found
     */
    @Override
    public SubscriberHistory fetchByCompanyId_Last(long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<SubscriberHistory> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the subscriber histories before and after the current subscriber history in
     * the ordered set where companyId = &#63;.
     *
     * @param userIndex the primary key of the current subscriber history
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    @Override
    public SubscriberHistory[] findByCompanyId_PrevAndNext(long userIndex, long companyId, OrderByComparator<SubscriberHistory> orderByComparator)
            throws NoSuchSubscriberHistoryException
    {
        SubscriberHistory subscriberHistory = findByPrimaryKey(userIndex);
        Session session = null;
        try
        {
            session = openSession();
            SubscriberHistory[] array = new SubscriberHistoryImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, subscriberHistory, companyId, orderByComparator, true);
            array[1] = subscriberHistory;
            array[2] = getByCompanyId_PrevAndNext(session, subscriberHistory, companyId, orderByComparator, false);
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


    protected SubscriberHistory getByCompanyId_PrevAndNext(Session session, SubscriberHistory subscriberHistory, long companyId,
            OrderByComparator<SubscriberHistory> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_SUBSCRIBERHISTORY_WHERE);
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
            sb.append(SubscriberHistoryModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(subscriberHistory))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<SubscriberHistory> list = query.list();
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
     * Removes all the subscriber histories where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (SubscriberHistory subscriberHistory : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(subscriberHistory);
        }
    }


    /**
     * Returns the number of subscriber histories where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching subscriber histories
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
            sb.append(_SQL_COUNT_SUBSCRIBERHISTORY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "subscriberHistory.companyId = ?";


    public SubscriberHistoryPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("historyDate", "HistoryDate");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("userId", "UserId");
        dbColumnNames.put("password", "Password");
        dbColumnNames.put("startDate", "StartDate");
        dbColumnNames.put("expiryDate", "ExpiryDate");
        dbColumnNames.put("suspendDate", "SuspendDate");
        dbColumnNames.put("userActive", "UserActive");
        dbColumnNames.put("referralDiscountProcessed", "ReferralDiscountProcessed");
        dbColumnNames.put("billingPolicyIndex", "BillingPolicyIndex");
        dbColumnNames.put("userPaymentBalance", "UserPaymentBalance");
        dbColumnNames.put("lockout", "Lockout");
        dbColumnNames.put("lockoutTime", "LockoutTime");
        dbColumnNames.put("lockoutCount", "LockoutCount");
        dbColumnNames.put("gracePeriodExpiration", "GracePeriodExpiration");
        dbColumnNames.put("gracePeriodDays", "GracePeriodDays");
        dbColumnNames.put("referralCount", "ReferralCount");
        dbColumnNames.put("referredByUserIndex", "ReferredByUserIndex");
        dbColumnNames.put("billingCycle", "BillingCycle");
        dbColumnNames.put("planIndex", "PlanIndex");
        dbColumnNames.put("depositPaid", "DepositPaid");
        dbColumnNames.put("oldPlanIndex", "OldPlanIndex");
        dbColumnNames.put("passwordEncryptionMethod", "PasswordEncryptionMethod");
        dbColumnNames.put("usertokens", "Usertokens");
        dbColumnNames.put("suspensionEndDate", "SuspensionEndDate");
        dbColumnNames.put("hotLineStatus", "HotLineStatus");
        dbColumnNames.put("barringStatus", "BarringStatus");
        dbColumnNames.put("balanceTriggerThresholdsDn", "BalanceTriggerThresholdsDn");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        dbColumnNames.put("lastModify", "LastModify");
        dbColumnNames.put("lastLoginTime", "LastLoginTime");
        dbColumnNames.put("firstLogon", "FirstLogon");
        dbColumnNames.put("customField6", "CustomField6");
        dbColumnNames.put("customField7", "CustomField7");
        dbColumnNames.put("customField8", "CustomField8");
        dbColumnNames.put("customField9", "CustomField9");
        dbColumnNames.put("customField10", "CustomField10");
        dbColumnNames.put("customDate1", "CustomDate1");
        dbColumnNames.put("customDate2", "CustomDate2");
        dbColumnNames.put("ratingTokens", "RatingTokens");
        dbColumnNames.put("discountPolicyIndex", "DiscountPolicyIndex");
        dbColumnNames.put("accountStatus", "AccountStatus");
        dbColumnNames.put("accountStatusDate", "AccountStatusDate");
        dbColumnNames.put("firstActivationDate", "FirstActivationDate");
        dbColumnNames.put("location", "Location");
        dbColumnNames.put("prorateCoefficient", "ProrateCoefficient");
        dbColumnNames.put("paymentType", "PaymentType");
        dbColumnNames.put("maxDebt", "MaxDebt");
        dbColumnNames.put("lockOutReason", "LockOutReason");
        dbColumnNames.put("contractIndex", "ContractIndex");
        dbColumnNames.put("purchaseContractDate", "PurchaseContractDate");
        dbColumnNames.put("dunningActionStatus", "DunningActionStatus");
        dbColumnNames.put("pushNotificationToken", "PushNotificationToken");
        dbColumnNames.put("mauticId", "MauticId");
        dbColumnNames.put("referralBonusNotification", "ReferralBonusNotification");
        dbColumnNames.put("frequencyPeriod", "FrequencyPeriod");
        dbColumnNames.put("frequency", "Frequency");
        dbColumnNames.put("nextUpcomingTopupDate", "NextUpcomingTopupDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(SubscriberHistory.class);
        setModelImplClass(SubscriberHistoryImpl.class);
        setModelPKClass(long.class);
        setTable(SubscriberHistoryTable.INSTANCE);
    }


    /**
     * Caches the subscriber history in the entity cache if it is enabled.
     *
     * @param subscriberHistory the subscriber history
     */
    @Override
    public void cacheResult(SubscriberHistory subscriberHistory)
    {
        dummyEntityCache.putResult(SubscriberHistoryImpl.class, subscriberHistory.getPrimaryKey(), subscriberHistory);
    }


    /**
     * Caches the subscriber histories in the entity cache if it is enabled.
     *
     * @param subscriberHistories the subscriber histories
     */
    @Override
    public void cacheResult(List<SubscriberHistory> subscriberHistories)
    {
        for (SubscriberHistory subscriberHistory : subscriberHistories)
        {
            if (dummyEntityCache.getResult(SubscriberHistoryImpl.class, subscriberHistory.getPrimaryKey()) == null)
            {
                cacheResult(subscriberHistory);
            }
        }
    }


    /**
     * Clears the cache for all subscriber histories.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(SubscriberHistoryImpl.class);
        dummyFinderCache.clearCache(SubscriberHistoryImpl.class);
    }


    /**
     * Clears the cache for the subscriber history.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(SubscriberHistory subscriberHistory)
    {
        dummyEntityCache.removeResult(SubscriberHistoryImpl.class, subscriberHistory);
    }


    @Override
    public void clearCache(List<SubscriberHistory> subscriberHistories)
    {
        for (SubscriberHistory subscriberHistory : subscriberHistories)
        {
            dummyEntityCache.removeResult(SubscriberHistoryImpl.class, subscriberHistory);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(SubscriberHistoryImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(SubscriberHistoryImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new subscriber history with the primary key. Does not add the subscriber
     * history to the database.
     *
     * @param userIndex the primary key for the new subscriber history
     * @return the new subscriber history
     */
    @Override
    public SubscriberHistory create(long userIndex)
    {
        SubscriberHistory subscriberHistory = new SubscriberHistoryImpl();
        subscriberHistory.setNew(true);
        subscriberHistory.setPrimaryKey(userIndex);
        subscriberHistory.setCompanyId(CompanyThreadLocal.getCompanyId());
        return subscriberHistory;
    }


    /**
     * Removes the subscriber history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history that was removed
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    @Override
    public SubscriberHistory remove(long userIndex) throws NoSuchSubscriberHistoryException
    {
        return remove((Serializable) userIndex);
    }


    /**
     * Removes the subscriber history with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the subscriber history
     * @return the subscriber history that was removed
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    @Override
    public SubscriberHistory remove(Serializable primaryKey) throws NoSuchSubscriberHistoryException
    {
        Session session = null;
        try
        {
            session = openSession();
            SubscriberHistory subscriberHistory = (SubscriberHistory) session.get(SubscriberHistoryImpl.class, primaryKey);
            if (subscriberHistory == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchSubscriberHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(subscriberHistory);
        }
        catch (NoSuchSubscriberHistoryException noSuchEntityException)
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
    protected SubscriberHistory removeImpl(SubscriberHistory subscriberHistory)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(subscriberHistory))
            {
                subscriberHistory = (SubscriberHistory) session.get(SubscriberHistoryImpl.class, subscriberHistory.getPrimaryKeyObj());
            }
            if (subscriberHistory != null)
            {
                session.delete(subscriberHistory);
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
        if (subscriberHistory != null)
        {
            clearCache(subscriberHistory);
        }
        return subscriberHistory;
    }


    @Override
    public SubscriberHistory updateImpl(SubscriberHistory subscriberHistory)
    {
        boolean isNew = subscriberHistory.isNew();
        if (!(subscriberHistory instanceof SubscriberHistoryModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(subscriberHistory.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(subscriberHistory);
                throw new IllegalArgumentException("Implement ModelWrapper in subscriberHistory proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom SubscriberHistory implementation " + subscriberHistory.getClass());
        }
        SubscriberHistoryModelImpl subscriberHistoryModelImpl = (SubscriberHistoryModelImpl) subscriberHistory;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(subscriberHistory);
            }
            else
            {
                subscriberHistory = (SubscriberHistory) session.merge(subscriberHistory);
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
        dummyEntityCache.putResult(SubscriberHistoryImpl.class, subscriberHistoryModelImpl, false, true);
        if (isNew)
        {
            subscriberHistory.setNew(false);
        }
        subscriberHistory.resetOriginalValues();
        return subscriberHistory;
    }


    /**
     * Returns the subscriber history with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the subscriber history
     * @return the subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    @Override
    public SubscriberHistory findByPrimaryKey(Serializable primaryKey) throws NoSuchSubscriberHistoryException
    {
        SubscriberHistory subscriberHistory = fetchByPrimaryKey(primaryKey);
        if (subscriberHistory == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchSubscriberHistoryException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return subscriberHistory;
    }


    /**
     * Returns the subscriber history with the primary key or throws a
     * <code>NoSuchSubscriberHistoryException</code> if it could not be found.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history
     * @throws NoSuchSubscriberHistoryException if a subscriber history with the primary
     *             key could not be found
     */
    @Override
    public SubscriberHistory findByPrimaryKey(long userIndex) throws NoSuchSubscriberHistoryException
    {
        return findByPrimaryKey((Serializable) userIndex);
    }


    /**
     * Returns the subscriber history with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param userIndex the primary key of the subscriber history
     * @return the subscriber history, or <code>null</code> if a subscriber history with
     *         the primary key could not be found
     */
    @Override
    public SubscriberHistory fetchByPrimaryKey(long userIndex)
    {
        return fetchByPrimaryKey((Serializable) userIndex);
    }


    /**
     * Returns all the subscriber histories.
     *
     * @return the subscriber histories
     */
    @Override
    public List<SubscriberHistory> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @return the range of subscriber histories
     */
    @Override
    public List<SubscriberHistory> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of subscriber histories
     */
    @Override
    public List<SubscriberHistory> findAll(int start, int end, OrderByComparator<SubscriberHistory> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the subscriber histories.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>SubscriberHistoryModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of subscriber histories
     * @param end the upper bound of the range of subscriber histories (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of subscriber histories
     */
    @Override
    public List<SubscriberHistory> findAll(int start, int end, OrderByComparator<SubscriberHistory> orderByComparator, boolean useFinderCache)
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
        List<SubscriberHistory> list = null;
        if (useFinderCache)
        {
            list = (List<SubscriberHistory>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_SUBSCRIBERHISTORY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_SUBSCRIBERHISTORY;
                sql = sql.concat(SubscriberHistoryModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<SubscriberHistory>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the subscriber histories from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (SubscriberHistory subscriberHistory : findAll())
        {
            remove(subscriberHistory);
        }
    }


    /**
     * Returns the number of subscriber histories.
     *
     * @return the number of subscriber histories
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
                Query query = session.createQuery(_SQL_COUNT_SUBSCRIBERHISTORY);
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
        return "UserIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_SUBSCRIBERHISTORY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return SubscriberHistoryModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the subscriber history persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new SubscriberHistoryModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(SubscriberHistoryImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_SUBSCRIBERHISTORY = "SELECT subscriberHistory FROM SubscriberHistory subscriberHistory";
    private static final String _SQL_SELECT_SUBSCRIBERHISTORY_WHERE = "SELECT subscriberHistory FROM SubscriberHistory subscriberHistory WHERE ";
    private static final String _SQL_COUNT_SUBSCRIBERHISTORY = "SELECT COUNT(subscriberHistory) FROM SubscriberHistory subscriberHistory";
    private static final String _SQL_COUNT_SUBSCRIBERHISTORY_WHERE = "SELECT COUNT(subscriberHistory) FROM SubscriberHistory subscriberHistory WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "subscriberHistory.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No SubscriberHistory exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No SubscriberHistory exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(SubscriberHistoryPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"historyDate", "userIndex", "userId", "password", "startDate",
            "expiryDate", "suspendDate", "userActive", "referralDiscountProcessed", "billingPolicyIndex", "userPaymentBalance", "lockout",
            "lockoutTime", "lockoutCount", "gracePeriodExpiration", "gracePeriodDays", "referralCount", "referredByUserIndex", "billingCycle",
            "planIndex", "depositPaid", "oldPlanIndex", "passwordEncryptionMethod", "usertokens", "suspensionEndDate", "hotLineStatus",
            "barringStatus", "balanceTriggerThresholdsDn", "customField1", "customField2", "customField3", "customField4", "customField5",
            "customNumField1", "customNumField2", "customNumField3", "customNumField4", "customNumField5", "lastModify", "lastLoginTime",
            "firstLogon", "customField6", "customField7", "customField8", "customField9", "customField10", "customDate1", "customDate2",
            "ratingTokens", "discountPolicyIndex", "accountStatus", "accountStatusDate", "firstActivationDate", "location", "prorateCoefficient",
            "paymentType", "maxDebt", "lockOutReason", "contractIndex", "purchaseContractDate", "dunningActionStatus", "pushNotificationToken",
            "mauticId", "referralBonusNotification", "frequencyPeriod", "frequency", "nextUpcomingTopupDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class SubscriberHistoryModelArgumentsResolver implements ArgumentsResolver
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
            SubscriberHistoryModelImpl subscriberHistoryModelImpl = (SubscriberHistoryModelImpl) baseModel;
            Object[] values = _getValue(subscriberHistoryModelImpl, columnNames, original);
            if (!checkColumn || !Arrays.equals(values, _getValue(subscriberHistoryModelImpl, columnNames, !original)))
            {
                return values;
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return SubscriberHistoryImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return SubscriberHistoryTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(SubscriberHistoryModelImpl subscriberHistoryModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = subscriberHistoryModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = subscriberHistoryModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}