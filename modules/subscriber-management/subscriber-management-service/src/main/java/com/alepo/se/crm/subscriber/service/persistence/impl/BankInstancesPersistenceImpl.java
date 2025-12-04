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

import com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.BankInstancesTable;
import com.alepo.se.crm.subscriber.model.impl.BankInstancesImpl;
import com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.BankInstancesPersistence;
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
 * The persistence implementation for the bank instances service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BankInstancesPersistence.class, BasePersistence.class})
public class BankInstancesPersistenceImpl extends BasePersistenceImpl<BankInstances> implements BankInstancesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BankInstancesUtil</code> to access the bank instances persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BankInstancesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindBySubscriberBanks;
    private FinderPath _finderPathWithoutPaginationFindBySubscriberBanks;
    private FinderPath _finderPathCountBySubscriberBanks;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId)
    {
        return findBySubscriberBanks(crmSystemId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and companyId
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end)
    {
        return findBySubscriberBanks(crmSystemId, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return findBySubscriberBanks(crmSystemId, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBanks(String crmSystemId, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriberBanks;
                finderArgs = new Object[]{crmSystemId, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriberBanks;
            finderArgs = new Object[]{crmSystemId, companyId, start, end, orderByComparator};
        }
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberBanks_First(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberBanks_First(crmSystemId, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberBanks_First(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findBySubscriberBanks(crmSystemId, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberBanks_Last(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberBanks_Last(crmSystemId, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberBanks_Last(String crmSystemId, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countBySubscriberBanks(crmSystemId, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findBySubscriberBanks(crmSystemId, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findBySubscriberBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getBySubscriberBanks_PrevAndNext(session, bankInstances, crmSystemId, companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getBySubscriberBanks_PrevAndNext(session, bankInstances, crmSystemId, companyId, orderByComparator, false);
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


    protected BankInstances getBySubscriberBanks_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId, long companyId,
            OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and companyId = &#63;
     * from the database.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberBanks(String crmSystemId, long companyId)
    {
        for (BankInstances bankInstances : findBySubscriberBanks(crmSystemId, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriberBanks(String crmSystemId, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathCountBySubscriberBanks;
        Object[] finderArgs = new Object[]{crmSystemId, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKS_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKS_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberActiveBanks;
    private FinderPath _finderPathWithPaginationCountBySubscriberActiveBanks;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId)
    {
        return findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end)
    {
        return findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriberActiveBanks;
        finderArgs = new Object[]{crmSystemId, _getTime(validityDate), companyId, start, end, orderByComparator};
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || (validityDate.getTime() > bankInstances.getValidityDate().getTime())
                            || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_2);
            }
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberActiveBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberActiveBanks_First(crmSystemId, validityDate, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberActiveBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberActiveBanks_Last(crmSystemId, validityDate, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberActiveBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countBySubscriberActiveBanks(crmSystemId, validityDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findBySubscriberActiveBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getBySubscriberActiveBanks_PrevAndNext(session, bankInstances, crmSystemId, validityDate, companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getBySubscriberActiveBanks_PrevAndNext(session, bankInstances, crmSystemId, validityDate, companyId, orderByComparator, false);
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


    protected BankInstances getBySubscriberActiveBanks_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId,
            Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_2);
        }
        boolean bindValidityDate = false;
        if (validityDate == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_1);
        }
        else
        {
            bindValidityDate = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        if (bindValidityDate)
        {
            queryPos.add(new Timestamp(validityDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId)
    {
        for (BankInstances bankInstances : findBySubscriberActiveBanks(crmSystemId, validityDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriberActiveBanks(String crmSystemId, Date validityDate, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriberActiveBanks;
        Object[] finderArgs = new Object[]{crmSystemId, _getTime(validityDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_2);
            }
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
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

    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_1 = "bankInstances.validityDate IS NULL AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_VALIDITYDATE_2 = "bankInstances.validityDate >= ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERACTIVEBANKS_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberExpiredBanks;
    private FinderPath _finderPathWithPaginationCountBySubscriberExpiredBanks;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId)
    {
        return findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end)
    {
        return findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriberExpiredBanks;
        finderArgs = new Object[]{crmSystemId, _getTime(validityDate), companyId, start, end, orderByComparator};
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || (validityDate.getTime() <= bankInstances.getValidityDate().getTime())
                            || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_2);
            }
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberExpiredBanks_First(crmSystemId, validityDate, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", validityDate<");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberExpiredBanks_First(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberExpiredBanks_Last(crmSystemId, validityDate, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", validityDate<");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberExpiredBanks_Last(String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countBySubscriberExpiredBanks(crmSystemId, validityDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &lt; &#63; and companyId =
     * &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findBySubscriberExpiredBanks_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getBySubscriberExpiredBanks_PrevAndNext(session, bankInstances, crmSystemId, validityDate, companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getBySubscriberExpiredBanks_PrevAndNext(session, bankInstances, crmSystemId, validityDate, companyId, orderByComparator,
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


    protected BankInstances getBySubscriberExpiredBanks_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId,
            Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_2);
        }
        boolean bindValidityDate = false;
        if (validityDate == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_1);
        }
        else
        {
            bindValidityDate = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        if (bindValidityDate)
        {
            queryPos.add(new Timestamp(validityDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &lt;
     * &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId)
    {
        for (BankInstances bankInstances : findBySubscriberExpiredBanks(crmSystemId, validityDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
                null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriberExpiredBanks(String crmSystemId, Date validityDate, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriberExpiredBanks;
        Object[] finderArgs = new Object[]{crmSystemId, _getTime(validityDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_2);
            }
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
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

    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_1 = "bankInstances.validityDate IS NULL AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_VALIDITYDATE_2 = "bankInstances.validityDate < ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBEREXPIREDBANKS_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathFetchBySubscriberBankOnBankTypeBase;
    private FinderPath _finderPathCountBySubscriberBankOnBankTypeBase;


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; or throws a <code>NoSuchBankInstancesException</code> if it could
     * not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId);
        if (bankInstances == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("crmSystemId=");
            sb.append(crmSystemId);
            sb.append(", bankTypeIndex=");
            sb.append(bankTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBankInstancesException(sb.toString());
        }
        return bankInstances;
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
    {
        return fetchBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId, true);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{crmSystemId, bankTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchBySubscriberBankOnBankTypeBase, finderArgs);
        }
        if (result instanceof BankInstances)
        {
            BankInstances bankInstances = (BankInstances) result;
            if (!Objects.equals(crmSystemId, bankInstances.getCrmSystemId()) || (bankTypeIndex != bankInstances.getBankTypeIndex())
                    || (companyId != bankInstances.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                queryPos.add(companyId);
                List<BankInstances> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchBySubscriberBankOnBankTypeBase, finderArgs, list);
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
                                finderArgs = new Object[]{crmSystemId, bankTypeIndex, companyId};
                            }
                            _log.warn(
                                    "BankInstancesPersistenceImpl.fetchBySubscriberBankOnBankTypeBase(String, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    BankInstances bankInstances = list.get(0);
                    result = bankInstances;
                    cacheResult(bankInstances);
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
            return (BankInstances) result;
        }
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    @Override
    public BankInstances removeBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = findBySubscriberBankOnBankTypeBase(crmSystemId, bankTypeIndex, companyId);
        return remove(bankInstances);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriberBankOnBankTypeBase(String crmSystemId, long bankTypeIndex, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathCountBySubscriberBankOnBankTypeBase;
        Object[] finderArgs = new Object[]{crmSystemId, bankTypeIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_BANKTYPEINDEX_2 = "bankInstances.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKONBANKTYPEBASE_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathFetchByBankWithTypeAndServiceTransactionIndex;
    private FinderPath _finderPathCountByBankWithTypeAndServiceTransactionIndex;


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId);
        if (bankInstances == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("crmSystemId=");
            sb.append(crmSystemId);
            sb.append(", bankTypeIndex=");
            sb.append(bankTypeIndex);
            sb.append(", associatedServices=");
            sb.append(associatedServices);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBankInstancesException(sb.toString());
        }
        return bankInstances;
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found. Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId)
    {
        return fetchByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId, true);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; or returns <code>null</code> if it
     * could not be found, optionally using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        associatedServices = Objects.toString(associatedServices, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{crmSystemId, bankTypeIndex, associatedServices, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByBankWithTypeAndServiceTransactionIndex, finderArgs);
        }
        if (result instanceof BankInstances)
        {
            BankInstances bankInstances = (BankInstances) result;
            if (!Objects.equals(crmSystemId, bankInstances.getCrmSystemId()) || (bankTypeIndex != bankInstances.getBankTypeIndex())
                    || !Objects.equals(associatedServices, bankInstances.getAssociatedServices()) || (companyId != bankInstances.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_BANKTYPEINDEX_2);
            boolean bindAssociatedServices = false;
            if (associatedServices.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3);
            }
            else
            {
                bindAssociatedServices = true;
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2);
            }
            sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                if (bindAssociatedServices)
                {
                    queryPos.add(associatedServices);
                }
                queryPos.add(companyId);
                List<BankInstances> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByBankWithTypeAndServiceTransactionIndex, finderArgs, list);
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
                                finderArgs = new Object[]{crmSystemId, bankTypeIndex, associatedServices, companyId};
                            }
                            _log.warn(
                                    "BankInstancesPersistenceImpl.fetchByBankWithTypeAndServiceTransactionIndex(String, long, String, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    BankInstances bankInstances = list.get(0);
                    result = bankInstances;
                    cacheResult(bankInstances);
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
            return (BankInstances) result;
        }
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * associatedServices = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    @Override
    public BankInstances removeByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices,
            long companyId) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = findByBankWithTypeAndServiceTransactionIndex(crmSystemId, bankTypeIndex, associatedServices, companyId);
        return remove(bankInstances);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and associatedServices = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param associatedServices the associated services
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countByBankWithTypeAndServiceTransactionIndex(String crmSystemId, long bankTypeIndex, String associatedServices, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        associatedServices = Objects.toString(associatedServices, "");
        FinderPath finderPath = _finderPathCountByBankWithTypeAndServiceTransactionIndex;
        Object[] finderArgs = new Object[]{crmSystemId, bankTypeIndex, associatedServices, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_BANKTYPEINDEX_2);
            boolean bindAssociatedServices = false;
            if (associatedServices.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3);
            }
            else
            {
                bindAssociatedServices = true;
                sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2);
            }
            sb.append(_FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                if (bindAssociatedServices)
                {
                    queryPos.add(associatedServices);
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

    private static final String _FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_BANKTYPEINDEX_2 = "bankInstances.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2 = "bankInstances.associatedServices = ? AND ";
    private static final String _FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3 = "(bankInstances.associatedServices IS NULL OR bankInstances.associatedServices = '') AND ";
    private static final String _FINDER_COLUMN_BANKWITHTYPEANDSERVICETRANSACTIONINDEX_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByServiceTransactionIndex;
    private FinderPath _finderPathWithoutPaginationFindByServiceTransactionIndex;
    private FinderPath _finderPathCountByServiceTransactionIndex;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and associatedServices =
     * &#63; and subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId)
    {
        return findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, int start, int end)
    {
        return findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, start, end, orderByComparator,
                true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        associatedServices = Objects.toString(associatedServices, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByServiceTransactionIndex;
                finderArgs = new Object[]{crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByServiceTransactionIndex;
            finderArgs = new Object[]{crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, start, end, orderByComparator};
        }
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || !associatedServices.equals(bankInstances.getAssociatedServices())
                            || (subscriptionIdentifierIndex != bankInstances.getSubscriptionIdentifierIndex())
                            || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_2);
            }
            boolean bindAssociatedServices = false;
            if (associatedServices.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3);
            }
            else
            {
                bindAssociatedServices = true;
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2);
            }
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindAssociatedServices)
                {
                    queryPos.add(associatedServices);
                }
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByServiceTransactionIndex_First(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", associatedServices=");
        sb.append(associatedServices);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByServiceTransactionIndex_First(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByServiceTransactionIndex_Last(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", associatedServices=");
        sb.append(associatedServices);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByServiceTransactionIndex_Last(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId, count - 1,
                count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and associatedServices = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findByServiceTransactionIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId, String associatedServices,
            long subscriptionIdentifierIndex, long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        associatedServices = Objects.toString(associatedServices, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getByServiceTransactionIndex_PrevAndNext(session, bankInstances, crmSystemId, associatedServices, subscriptionIdentifierIndex,
                    companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getByServiceTransactionIndex_PrevAndNext(session, bankInstances, crmSystemId, associatedServices, subscriptionIdentifierIndex,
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


    protected BankInstances getByServiceTransactionIndex_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId,
            String associatedServices, long subscriptionIdentifierIndex, long companyId, OrderByComparator<BankInstances> orderByComparator,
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_2);
        }
        boolean bindAssociatedServices = false;
        if (associatedServices.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3);
        }
        else
        {
            bindAssociatedServices = true;
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2);
        }
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
        sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        if (bindAssociatedServices)
        {
            queryPos.add(associatedServices);
        }
        queryPos.add(subscriptionIdentifierIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and associatedServices =
     * &#63; and subscriptionIdentifierIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     */
    @Override
    public void removeByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex, long companyId)
    {
        for (BankInstances bankInstances : findByServiceTransactionIndex(crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * associatedServices = &#63; and subscriptionIdentifierIndex = &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param associatedServices the associated services
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countByServiceTransactionIndex(String crmSystemId, String associatedServices, long subscriptionIdentifierIndex, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        associatedServices = Objects.toString(associatedServices, "");
        FinderPath finderPath = _finderPathCountByServiceTransactionIndex;
        Object[] finderArgs = new Object[]{crmSystemId, associatedServices, subscriptionIdentifierIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_2);
            }
            boolean bindAssociatedServices = false;
            if (associatedServices.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3);
            }
            else
            {
                bindAssociatedServices = true;
                sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2);
            }
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindAssociatedServices)
                {
                    queryPos.add(associatedServices);
                }
                queryPos.add(subscriptionIdentifierIndex);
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

    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_2 = "bankInstances.associatedServices = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_ASSOCIATEDSERVICES_3 = "(bankInstances.associatedServices IS NULL OR bankInstances.associatedServices = '') AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2 = "bankInstances.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_SERVICETRANSACTIONINDEX_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriberBankofNagetiveBalance;
    private FinderPath _finderPathWithPaginationCountBySubscriberBankofNagetiveBalance;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId)
    {
        return findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and balance
     * &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end)
    {
        return findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriberBankofNagetiveBalance;
        finderArgs = new Object[]{crmSystemId, balance, companyId, start, end, orderByComparator};
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || (balance <= bankInstances.getBalance())
                            || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_BALANCE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(balance.doubleValue());
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberBankofNagetiveBalance_First(crmSystemId, balance, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", balance<");
        sb.append(balance);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberBankofNagetiveBalance_First(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriberBankofNagetiveBalance_Last(crmSystemId, balance, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", balance<");
        sb.append(balance);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * balance &lt; &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriberBankofNagetiveBalance_Last(String crmSystemId, Double balance, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and balance &lt; &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findBySubscriberBankofNagetiveBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Double balance,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getBySubscriberBankofNagetiveBalance_PrevAndNext(session, bankInstances, crmSystemId, balance, companyId, orderByComparator,
                    true);
            array[1] = bankInstances;
            array[2] = getBySubscriberBankofNagetiveBalance_PrevAndNext(session, bankInstances, crmSystemId, balance, companyId, orderByComparator,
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


    protected BankInstances getBySubscriberBankofNagetiveBalance_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId,
            Double balance, long companyId, OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_BALANCE_2);
        sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        queryPos.add(balance.doubleValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and balance &lt; &#63;
     * and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId)
    {
        for (BankInstances bankInstances : findBySubscriberBankofNagetiveBalance(crmSystemId, balance, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and balance &lt;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param balance the balance
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriberBankofNagetiveBalance(String crmSystemId, Double balance, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriberBankofNagetiveBalance;
        Object[] finderArgs = new Object[]{crmSystemId, balance, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_BALANCE_2);
            sb.append(_FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(balance.doubleValue());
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

    private static final String _FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_BALANCE_2 = "bankInstances.balance < ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIBERBANKOFNAGETIVEBALANCE_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByWalletBalance;
    private FinderPath _finderPathWithPaginationCountByWalletBalance;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId)
    {
        return findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start, int end)
    {
        return findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByWalletBalance;
        finderArgs = new Object[]{crmSystemId, _getTime(validityDate), bankTypeIndex, companyId, start, end, orderByComparator};
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || (validityDate.getTime() > bankInstances.getValidityDate().getTime())
                            || (bankTypeIndex != bankInstances.getBankTypeIndex()) || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_2);
            }
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_WALLETBALANCE_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_WALLETBALANCE_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
                }
                queryPos.add(bankTypeIndex);
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByWalletBalance_First(crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByWalletBalance_First(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByWalletBalance_Last(crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * validityDate &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByWalletBalance_Last(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and validityDate &ge; &#63; and bankTypeIndex
     * = &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findByWalletBalance_PrevAndNext(long bankInstanceIndex, String crmSystemId, Date validityDate, long bankTypeIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getByWalletBalance_PrevAndNext(session, bankInstances, crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator,
                    true);
            array[1] = bankInstances;
            array[2] = getByWalletBalance_PrevAndNext(session, bankInstances, crmSystemId, validityDate, bankTypeIndex, companyId, orderByComparator,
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


    protected BankInstances getByWalletBalance_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId, Date validityDate,
            long bankTypeIndex, long companyId, OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_2);
        }
        boolean bindValidityDate = false;
        if (validityDate == null)
        {
            sb.append(_FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_1);
        }
        else
        {
            bindValidityDate = true;
            sb.append(_FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_2);
        }
        sb.append(_FINDER_COLUMN_WALLETBALANCE_BANKTYPEINDEX_2);
        sb.append(_FINDER_COLUMN_WALLETBALANCE_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        if (bindValidityDate)
        {
            queryPos.add(new Timestamp(validityDate.getTime()));
        }
        queryPos.add(bankTypeIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and validityDate &ge;
     * &#63; and bankTypeIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     */
    @Override
    public void removeByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId)
    {
        for (BankInstances bankInstances : findByWalletBalance(crmSystemId, validityDate, bankTypeIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and validityDate
     * &ge; &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param validityDate the validity date
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countByWalletBalance(String crmSystemId, Date validityDate, long bankTypeIndex, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathWithPaginationCountByWalletBalance;
        Object[] finderArgs = new Object[]{crmSystemId, _getTime(validityDate), bankTypeIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_2);
            }
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_WALLETBALANCE_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_WALLETBALANCE_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
                }
                queryPos.add(bankTypeIndex);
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

    private static final String _FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_WALLETBALANCE_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_1 = "bankInstances.validityDate IS NULL AND ";
    private static final String _FINDER_COLUMN_WALLETBALANCE_VALIDITYDATE_2 = "bankInstances.validityDate >= ? AND ";
    private static final String _FINDER_COLUMN_WALLETBALANCE_BANKTYPEINDEX_2 = "bankInstances.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_WALLETBALANCE_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionIdentifierIndex;
    private FinderPath _finderPathWithoutPaginationFindBySubscriptionIdentifierIndex;
    private FinderPath _finderPathCountBySubscriptionIdentifierIndex;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId)
    {
        return findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId, int start,
            int end)
    {
        return findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId, int start,
            int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId, int start,
            int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindBySubscriptionIdentifierIndex;
                finderArgs = new Object[]{crmSystemId, subscriptionIdentifierIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindBySubscriptionIdentifierIndex;
            finderArgs = new Object[]{crmSystemId, subscriptionIdentifierIndex, companyId, start, end, orderByComparator};
        }
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId())
                            || (subscriptionIdentifierIndex != bankInstances.getSubscriptionIdentifierIndex())
                            || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriptionIdentifierIndex_First(crmSystemId, subscriptionIdentifierIndex, companyId,
                orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriptionIdentifierIndex_First(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriptionIdentifierIndex_Last(crmSystemId, subscriptionIdentifierIndex, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(8);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriptionIdentifierIndex_Last(String crmSystemId, long subscriptionIdentifierIndex, long companyId,
            OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and subscriptionIdentifierIndex = &#63; and
     * companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findBySubscriptionIdentifierIndex_PrevAndNext(long bankInstanceIndex, String crmSystemId, long subscriptionIdentifierIndex,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getBySubscriptionIdentifierIndex_PrevAndNext(session, bankInstances, crmSystemId, subscriptionIdentifierIndex, companyId,
                    orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getBySubscriptionIdentifierIndex_PrevAndNext(session, bankInstances, crmSystemId, subscriptionIdentifierIndex, companyId,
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


    protected BankInstances getBySubscriptionIdentifierIndex_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId,
            long subscriptionIdentifierIndex, long companyId, OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        queryPos.add(subscriptionIdentifierIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId)
    {
        for (BankInstances bankInstances : findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathCountBySubscriptionIdentifierIndex;
        Object[] finderArgs = new Object[]{crmSystemId, subscriptionIdentifierIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(subscriptionIdentifierIndex);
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2 = "bankInstances.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndValidity;
    private FinderPath _finderPathWithPaginationCountBySubscriptionIdentifierIndexAndValidity;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId)
    {
        return findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, int start, int end)
    {
        return findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, start, end,
                orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndValidity;
        finderArgs = new Object[]{crmSystemId, subscriptionIdentifierIndex, _getTime(validityDate), companyId, start, end, orderByComparator};
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId())
                            || (subscriptionIdentifierIndex != bankInstances.getSubscriptionIdentifierIndex())
                            || (validityDate.getTime() > bankInstances.getValidityDate().getTime()) || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2);
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(subscriptionIdentifierIndex);
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriptionIdentifierIndexAndValidity_First(crmSystemId, subscriptionIdentifierIndex, validityDate,
                companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId, 0,
                1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchBySubscriptionIdentifierIndexAndValidity_Last(crmSystemId, subscriptionIdentifierIndex, validityDate,
                companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(10);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchBySubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate, companyId,
                count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and subscriptionIdentifierIndex = &#63; and
     * validityDate &ge; &#63; and companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findBySubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getBySubscriptionIdentifierIndexAndValidity_PrevAndNext(session, bankInstances, crmSystemId, subscriptionIdentifierIndex,
                    validityDate, companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getBySubscriptionIdentifierIndexAndValidity_PrevAndNext(session, bankInstances, crmSystemId, subscriptionIdentifierIndex,
                    validityDate, companyId, orderByComparator, false);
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


    protected BankInstances getBySubscriptionIdentifierIndexAndValidity_PrevAndNext(Session session, BankInstances bankInstances, String crmSystemId,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2);
        boolean bindValidityDate = false;
        if (validityDate == null)
        {
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1);
        }
        else
        {
            bindValidityDate = true;
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2);
        }
        sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        queryPos.add(subscriptionIdentifierIndex);
        if (bindValidityDate)
        {
            queryPos.add(new Timestamp(validityDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    @Override
    public void removeBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate,
            long companyId)
    {
        for (BankInstances bankInstances : findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, validityDate,
                companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countBySubscriptionIdentifierIndexAndValidity(String crmSystemId, long subscriptionIdentifierIndex, Date validityDate, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathWithPaginationCountBySubscriptionIdentifierIndexAndValidity;
        Object[] finderArgs = new Object[]{crmSystemId, subscriptionIdentifierIndex, _getTime(validityDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2);
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(subscriptionIdentifierIndex);
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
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

    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2 = "bankInstances.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1 = "bankInstances.validityDate IS NULL AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2 = "bankInstances.validityDate >= ? AND ";
    private static final String _FINDER_COLUMN_SUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathFetchByBankTypeIndexAndSubscriptionIdentifierIndex;
    private FinderPath _finderPathCountByBankTypeIndexAndSubscriptionIdentifierIndex;


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                companyId);
        if (bankInstances == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("crmSystemId=");
            sb.append(crmSystemId);
            sb.append(", bankTypeIndex=");
            sb.append(bankTypeIndex);
            sb.append(", subscriptionIdentifierIndex=");
            sb.append(subscriptionIdentifierIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBankInstancesException(sb.toString());
        }
        return bankInstances;
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId)
    {
        return fetchByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, companyId, true);
    }


    /**
     * Returns the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByBankTypeIndexAndSubscriptionIdentifierIndex, finderArgs);
        }
        if (result instanceof BankInstances)
        {
            BankInstances bankInstances = (BankInstances) result;
            if (!Objects.equals(crmSystemId, bankInstances.getCrmSystemId()) || (bankTypeIndex != bankInstances.getBankTypeIndex())
                    || (subscriptionIdentifierIndex != bankInstances.getSubscriptionIdentifierIndex()) || (companyId != bankInstances.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                queryPos.add(subscriptionIdentifierIndex);
                queryPos.add(companyId);
                List<BankInstances> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByBankTypeIndexAndSubscriptionIdentifierIndex, finderArgs, list);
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
                                finderArgs = new Object[]{crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, companyId};
                            }
                            _log.warn(
                                    "BankInstancesPersistenceImpl.fetchByBankTypeIndexAndSubscriptionIdentifierIndex(String, long, long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    BankInstances bankInstances = list.get(0);
                    result = bankInstances;
                    cacheResult(bankInstances);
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
            return (BankInstances) result;
        }
    }


    /**
     * Removes the bank instances where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the bank instances that was removed
     */
    @Override
    public BankInstances removeByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = findByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                companyId);
        return remove(bankInstances);
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and subscriptionIdentifierIndex = &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathCountByBankTypeIndexAndSubscriptionIdentifierIndex;
        Object[] finderArgs = new Object[]{crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2);
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                queryPos.add(subscriptionIdentifierIndex);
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

    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_BANKTYPEINDEX_2 = "bankInstances.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_SUBSCRIPTIONIDENTIFIERINDEX_2 = "bankInstances.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEX_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity;
    private FinderPath _finderPathWithPaginationCountByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity;


    /**
     * Returns all the bank instanceses where crmSystemId = &#63; and bankTypeIndex =
     * &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId)
    {
        return findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, validityDate,
                companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end)
    {
        return findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, validityDate,
                companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator)
    {
        return findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, validityDate,
                companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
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
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, int start, int end,
            OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        finderPath = _finderPathWithPaginationFindByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity;
        finderArgs = new Object[]{crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, _getTime(validityDate), companyId, start, end,
                orderByComparator};
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (!crmSystemId.equals(bankInstances.getCrmSystemId()) || (bankTypeIndex != bankInstances.getBankTypeIndex())
                            || (subscriptionIdentifierIndex != bankInstances.getSubscriptionIdentifierIndex())
                            || (validityDate.getTime() > bankInstances.getValidityDate().getTime()) || (companyId != bankInstances.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2);
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                queryPos.add(subscriptionIdentifierIndex);
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
                }
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_First(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(12);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("crmSystemId=");
        sb.append(crmSystemId);
        sb.append(", bankTypeIndex=");
        sb.append(bankTypeIndex);
        sb.append(", subscriptionIdentifierIndex=");
        sb.append(subscriptionIdentifierIndex);
        sb.append(", validityDate>=");
        sb.append(validityDate);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where crmSystemId = &#63; and
     * bankTypeIndex = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge;
     * &#63; and companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_Last(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                validityDate, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where crmSystemId = &#63; and bankTypeIndex = &#63; and
     * subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and companyId =
     * &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(long bankInstanceIndex, String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(session, bankInstances, crmSystemId, bankTypeIndex,
                    subscriptionIdentifierIndex, validityDate, companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(session, bankInstances, crmSystemId, bankTypeIndex,
                    subscriptionIdentifierIndex, validityDate, companyId, orderByComparator, false);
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


    protected BankInstances getByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity_PrevAndNext(Session session, BankInstances bankInstances,
            String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex, Date validityDate, long companyId,
            OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
        boolean bindCrmSystemId = false;
        if (crmSystemId.isEmpty())
        {
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3);
        }
        else
        {
            bindCrmSystemId = true;
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2);
        }
        sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_BANKTYPEINDEX_2);
        sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2);
        boolean bindValidityDate = false;
        if (validityDate == null)
        {
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1);
        }
        else
        {
            bindValidityDate = true;
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2);
        }
        sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindCrmSystemId)
        {
            queryPos.add(crmSystemId);
        }
        queryPos.add(bankTypeIndex);
        queryPos.add(subscriptionIdentifierIndex);
        if (bindValidityDate)
        {
            queryPos.add(new Timestamp(validityDate.getTime()));
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where crmSystemId = &#63; and bankTypeIndex =
     * &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and
     * companyId = &#63; from the database.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     */
    @Override
    public void removeByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex, Date validityDate, long companyId)
    {
        for (BankInstances bankInstances : findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex, validityDate, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where crmSystemId = &#63; and bankTypeIndex
     * = &#63; and subscriptionIdentifierIndex = &#63; and validityDate &ge; &#63; and
     * companyId = &#63;.
     *
     * @param crmSystemId the crm system ID
     * @param bankTypeIndex the bank type index
     * @param subscriptionIdentifierIndex the subscription identifier index
     * @param validityDate the validity date
     * @param companyId the company ID
     * @return the number of matching bank instanceses
     */
    @Override
    public int countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(String crmSystemId, long bankTypeIndex, long subscriptionIdentifierIndex,
            Date validityDate, long companyId)
    {
        crmSystemId = Objects.toString(crmSystemId, "");
        FinderPath finderPath = _finderPathWithPaginationCountByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity;
        Object[] finderArgs = new Object[]{crmSystemId, bankTypeIndex, subscriptionIdentifierIndex, _getTime(validityDate), companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
            boolean bindCrmSystemId = false;
            if (crmSystemId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3);
            }
            else
            {
                bindCrmSystemId = true;
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2);
            }
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2);
            boolean bindValidityDate = false;
            if (validityDate == null)
            {
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1);
            }
            else
            {
                bindValidityDate = true;
                sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2);
            }
            sb.append(_FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCrmSystemId)
                {
                    queryPos.add(crmSystemId);
                }
                queryPos.add(bankTypeIndex);
                queryPos.add(subscriptionIdentifierIndex);
                if (bindValidityDate)
                {
                    queryPos.add(new Timestamp(validityDate.getTime()));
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

    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_2 = "bankInstances.crmSystemId = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_CRMSYSTEMID_3 = "(bankInstances.crmSystemId IS NULL OR bankInstances.crmSystemId = '') AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_BANKTYPEINDEX_2 = "bankInstances.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_SUBSCRIPTIONIDENTIFIERINDEX_2 = "bankInstances.subscriptionIdentifierIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_1 = "bankInstances.validityDate IS NULL AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_VALIDITYDATE_2 = "bankInstances.validityDate >= ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPEINDEXANDSUBSCRIPTIONIDENTIFIERINDEXANDVALIDITY_COMPANYID_2 = "bankInstances.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the bank instanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank instanceses
     */
    @Override
    public List<BankInstances> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByCompanyId(long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank instanceses
     */
    @Override
    public List<BankInstances> findByCompanyId(long companyId, int start, int end, OrderByComparator<BankInstances> orderByComparator,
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
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankInstances bankInstances : list)
                {
                    if (companyId != bankInstances.getCompanyId())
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
            sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByCompanyId_First(long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByCompanyId_First(companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the first bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByCompanyId_First(long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        List<BankInstances> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances
     * @throws NoSuchBankInstancesException if a matching bank instances could not be
     *             found
     */
    @Override
    public BankInstances findByCompanyId_Last(long companyId, OrderByComparator<BankInstances> orderByComparator) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByCompanyId_Last(companyId, orderByComparator);
        if (bankInstances != null)
        {
            return bankInstances;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankInstancesException(sb.toString());
    }


    /**
     * Returns the last bank instances in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank instances, or <code>null</code> if a matching bank
     *         instances could not be found
     */
    @Override
    public BankInstances fetchByCompanyId_Last(long companyId, OrderByComparator<BankInstances> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankInstances> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank instanceses before and after the current bank instances in the
     * ordered set where companyId = &#63;.
     *
     * @param bankInstanceIndex the primary key of the current bank instances
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances[] findByCompanyId_PrevAndNext(long bankInstanceIndex, long companyId, OrderByComparator<BankInstances> orderByComparator)
            throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = findByPrimaryKey(bankInstanceIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankInstances[] array = new BankInstancesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, bankInstances, companyId, orderByComparator, true);
            array[1] = bankInstances;
            array[2] = getByCompanyId_PrevAndNext(session, bankInstances, companyId, orderByComparator, false);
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


    protected BankInstances getByCompanyId_PrevAndNext(Session session, BankInstances bankInstances, long companyId,
            OrderByComparator<BankInstances> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKINSTANCES_WHERE);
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
            sb.append(BankInstancesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankInstances))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankInstances> list = query.list();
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
     * Removes all the bank instanceses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BankInstances bankInstances : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank instanceses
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
            sb.append(_SQL_COUNT_BANKINSTANCES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "bankInstances.companyId = ?";


    public BankInstancesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("bankTypeIndex", "BankTypeIndex");
        dbColumnNames.put("associatedServices", "AssociatedServices");
        dbColumnNames.put("creditLimit", "CreditLimit");
        dbColumnNames.put("validityDays", "validityTime");
        dbColumnNames.put("originalBal", "originalBalance");
        dbColumnNames.put("pcOfferName", "OfferName");
        setDBColumnNames(dbColumnNames);
        setModelClass(BankInstances.class);
        setModelImplClass(BankInstancesImpl.class);
        setModelPKClass(long.class);
        setTable(BankInstancesTable.INSTANCE);
    }


    /**
     * Caches the bank instances in the entity cache if it is enabled.
     *
     * @param bankInstances the bank instances
     */
    @Override
    public void cacheResult(BankInstances bankInstances)
    {
        dummyEntityCache.putResult(BankInstancesImpl.class, bankInstances.getPrimaryKey(), bankInstances);
        dummyFinderCache.putResult(_finderPathFetchBySubscriberBankOnBankTypeBase,
                new Object[]{bankInstances.getCrmSystemId(), bankInstances.getBankTypeIndex(), bankInstances.getCompanyId()}, bankInstances);
        dummyFinderCache
                .putResult(
                        _finderPathFetchByBankWithTypeAndServiceTransactionIndex, new Object[]{bankInstances.getCrmSystemId(),
                                bankInstances.getBankTypeIndex(), bankInstances.getAssociatedServices(), bankInstances.getCompanyId()},
                        bankInstances);
        dummyFinderCache.putResult(
                _finderPathFetchByBankTypeIndexAndSubscriptionIdentifierIndex, new Object[]{bankInstances.getCrmSystemId(),
                        bankInstances.getBankTypeIndex(), bankInstances.getSubscriptionIdentifierIndex(), bankInstances.getCompanyId()},
                bankInstances);
    }


    /**
     * Caches the bank instanceses in the entity cache if it is enabled.
     *
     * @param bankInstanceses the bank instanceses
     */
    @Override
    public void cacheResult(List<BankInstances> bankInstanceses)
    {
        for (BankInstances bankInstances : bankInstanceses)
        {
            if (dummyEntityCache.getResult(BankInstancesImpl.class, bankInstances.getPrimaryKey()) == null)
            {
                cacheResult(bankInstances);
            }
        }
    }


    /**
     * Clears the cache for all bank instanceses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BankInstancesImpl.class);
        dummyFinderCache.clearCache(BankInstancesImpl.class);
    }


    /**
     * Clears the cache for the bank instances.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BankInstances bankInstances)
    {
        dummyEntityCache.removeResult(BankInstancesImpl.class, bankInstances);
    }


    @Override
    public void clearCache(List<BankInstances> bankInstanceses)
    {
        for (BankInstances bankInstances : bankInstanceses)
        {
            dummyEntityCache.removeResult(BankInstancesImpl.class, bankInstances);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BankInstancesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BankInstancesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(BankInstancesModelImpl bankInstancesModelImpl)
    {
        Object[] args = new Object[]{bankInstancesModelImpl.getCrmSystemId(), bankInstancesModelImpl.getBankTypeIndex(),
                bankInstancesModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountBySubscriberBankOnBankTypeBase, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchBySubscriberBankOnBankTypeBase, args, bankInstancesModelImpl);
        args = new Object[]{bankInstancesModelImpl.getCrmSystemId(), bankInstancesModelImpl.getBankTypeIndex(),
                bankInstancesModelImpl.getAssociatedServices(), bankInstancesModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByBankWithTypeAndServiceTransactionIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByBankWithTypeAndServiceTransactionIndex, args, bankInstancesModelImpl);
        args = new Object[]{bankInstancesModelImpl.getCrmSystemId(), bankInstancesModelImpl.getBankTypeIndex(),
                bankInstancesModelImpl.getSubscriptionIdentifierIndex(), bankInstancesModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByBankTypeIndexAndSubscriptionIdentifierIndex, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByBankTypeIndexAndSubscriptionIdentifierIndex, args, bankInstancesModelImpl);
    }


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    @Override
    public BankInstances create(long bankInstanceIndex)
    {
        BankInstances bankInstances = new BankInstancesImpl();
        bankInstances.setNew(true);
        bankInstances.setPrimaryKey(bankInstanceIndex);
        bankInstances.setCompanyId(CompanyThreadLocal.getCompanyId());
        return bankInstances;
    }


    /**
     * Removes the bank instances with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances that was removed
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances remove(long bankInstanceIndex) throws NoSuchBankInstancesException
    {
        return remove((Serializable) bankInstanceIndex);
    }


    /**
     * Removes the bank instances with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the bank instances
     * @return the bank instances that was removed
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances remove(Serializable primaryKey) throws NoSuchBankInstancesException
    {
        Session session = null;
        try
        {
            session = openSession();
            BankInstances bankInstances = (BankInstances) session.get(BankInstancesImpl.class, primaryKey);
            if (bankInstances == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBankInstancesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(bankInstances);
        }
        catch (NoSuchBankInstancesException noSuchEntityException)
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
    protected BankInstances removeImpl(BankInstances bankInstances)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(bankInstances))
            {
                bankInstances = (BankInstances) session.get(BankInstancesImpl.class, bankInstances.getPrimaryKeyObj());
            }
            if (bankInstances != null)
            {
                session.delete(bankInstances);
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
        if (bankInstances != null)
        {
            clearCache(bankInstances);
        }
        return bankInstances;
    }


    @Override
    public BankInstances updateImpl(BankInstances bankInstances)
    {
        boolean isNew = bankInstances.isNew();
        if (!(bankInstances instanceof BankInstancesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(bankInstances.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(bankInstances);
                throw new IllegalArgumentException("Implement ModelWrapper in bankInstances proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BankInstances implementation " + bankInstances.getClass());
        }
        BankInstancesModelImpl bankInstancesModelImpl = (BankInstancesModelImpl) bankInstances;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(bankInstances);
            }
            else
            {
                bankInstances = (BankInstances) session.merge(bankInstances);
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
        dummyEntityCache.putResult(BankInstancesImpl.class, bankInstancesModelImpl, false, true);
        cacheUniqueFindersCache(bankInstancesModelImpl);
        if (isNew)
        {
            bankInstances.setNew(false);
        }
        bankInstances.resetOriginalValues();
        return bankInstances;
    }


    /**
     * Returns the bank instances with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bank instances
     * @return the bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances findByPrimaryKey(Serializable primaryKey) throws NoSuchBankInstancesException
    {
        BankInstances bankInstances = fetchByPrimaryKey(primaryKey);
        if (bankInstances == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBankInstancesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return bankInstances;
    }


    /**
     * Returns the bank instances with the primary key or throws a
     * <code>NoSuchBankInstancesException</code> if it could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws NoSuchBankInstancesException if a bank instances with the primary key could
     *             not be found
     */
    @Override
    public BankInstances findByPrimaryKey(long bankInstanceIndex) throws NoSuchBankInstancesException
    {
        return findByPrimaryKey((Serializable) bankInstanceIndex);
    }


    /**
     * Returns the bank instances with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances, or <code>null</code> if a bank instances with the
     *         primary key could not be found
     */
    @Override
    public BankInstances fetchByPrimaryKey(long bankInstanceIndex)
    {
        return fetchByPrimaryKey((Serializable) bankInstanceIndex);
    }


    /**
     * Returns all the bank instanceses.
     *
     * @return the bank instanceses
     */
    @Override
    public List<BankInstances> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of bank instanceses
     */
    @Override
    public List<BankInstances> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank instanceses
     */
    @Override
    public List<BankInstances> findAll(int start, int end, OrderByComparator<BankInstances> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank instanceses
     */
    @Override
    public List<BankInstances> findAll(int start, int end, OrderByComparator<BankInstances> orderByComparator, boolean useFinderCache)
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
        List<BankInstances> list = null;
        if (useFinderCache)
        {
            list = (List<BankInstances>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BANKINSTANCES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BANKINSTANCES;
                sql = sql.concat(BankInstancesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BankInstances>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the bank instanceses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BankInstances bankInstances : findAll())
        {
            remove(bankInstances);
        }
    }


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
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
                Query query = session.createQuery(_SQL_COUNT_BANKINSTANCES);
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
        return "bankInstanceIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BANKINSTANCES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BankInstancesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bank instances persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BankInstancesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindBySubscriberBanks = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberBanks", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriberBanks = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findBySubscriberBanks",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"crmSystemId", "companyId"}, true);
        _finderPathCountBySubscriberBanks = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBySubscriberBanks",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"crmSystemId", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberActiveBanks = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberActiveBanks", new String[]{String.class.getName(), Date.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "validityDate", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriberActiveBanks = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countBySubscriberActiveBanks",
                new String[]{String.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "validityDate", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberExpiredBanks = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findBySubscriberExpiredBanks", new String[]{String.class.getName(), Date.class.getName(),
                        Long.class.getName(), Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "validityDate", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriberExpiredBanks = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriberExpiredBanks", new String[]{String.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "validityDate", "companyId"}, false);
        _finderPathFetchBySubscriberBankOnBankTypeBase = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBySubscriberBankOnBankTypeBase",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "companyId"}, true);
        _finderPathCountBySubscriberBankOnBankTypeBase = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriberBankOnBankTypeBase", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "companyId"}, false);
        _finderPathFetchByBankWithTypeAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchByBankWithTypeAndServiceTransactionIndex",
                new String[]{String.class.getName(), Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "AssociatedServices", "companyId"}, true);
        _finderPathCountByBankWithTypeAndServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByBankWithTypeAndServiceTransactionIndex",
                new String[]{String.class.getName(), Long.class.getName(), String.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "AssociatedServices", "companyId"}, false);
        _finderPathWithPaginationFindByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByServiceTransactionIndex",
                new String[]{String.class.getName(), String.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "AssociatedServices", "subscriptionIdentifierIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByServiceTransactionIndex",
                new String[]{String.class.getName(), String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "AssociatedServices", "subscriptionIdentifierIndex", "companyId"}, true);
        _finderPathCountByServiceTransactionIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByServiceTransactionIndex",
                new String[]{String.class.getName(), String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "AssociatedServices", "subscriptionIdentifierIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriberBankofNagetiveBalance = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriberBankofNagetiveBalance", new String[]{String.class.getName(), Double.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "balance", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriberBankofNagetiveBalance = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriberBankofNagetiveBalance", new String[]{String.class.getName(), Double.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "balance", "companyId"}, false);
        _finderPathWithPaginationFindByWalletBalance = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByWalletBalance",
                new String[]{String.class.getName(), Date.class.getName(), Long.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "validityDate", "BankTypeIndex", "companyId"}, true);
        _finderPathWithPaginationCountByWalletBalance = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByWalletBalance",
                new String[]{String.class.getName(), Date.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "validityDate", "BankTypeIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriptionIdentifierIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "subscriptionIdentifierIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindBySubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findBySubscriptionIdentifierIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "subscriptionIdentifierIndex", "companyId"}, true);
        _finderPathCountBySubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBySubscriptionIdentifierIndex", new String[]{String.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "subscriptionIdentifierIndex", "companyId"}, false);
        _finderPathWithPaginationFindBySubscriptionIdentifierIndexAndValidity = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findBySubscriptionIdentifierIndexAndValidity",
                new String[]{String.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName(), Integer.class.getName(),
                        Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "subscriptionIdentifierIndex", "validityDate", "companyId"}, true);
        _finderPathWithPaginationCountBySubscriptionIdentifierIndexAndValidity = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "countBySubscriptionIdentifierIndexAndValidity",
                new String[]{String.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "subscriptionIdentifierIndex", "validityDate", "companyId"}, false);
        _finderPathFetchByBankTypeIndexAndSubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_ENTITY,
                "fetchByBankTypeIndexAndSubscriptionIdentifierIndex",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "subscriptionIdentifierIndex", "companyId"}, true);
        _finderPathCountByBankTypeIndexAndSubscriptionIdentifierIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByBankTypeIndexAndSubscriptionIdentifierIndex",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "subscriptionIdentifierIndex", "companyId"}, false);
        _finderPathWithPaginationFindByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "subscriptionIdentifierIndex", "validityDate", "companyId"}, true);
        _finderPathWithPaginationCountByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "countByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity",
                new String[]{String.class.getName(), Long.class.getName(), Long.class.getName(), Date.class.getName(), Long.class.getName()},
                new String[]{"crmSystemId", "BankTypeIndex", "subscriptionIdentifierIndex", "validityDate", "companyId"}, false);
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
        dummyEntityCache.removeCache(BankInstancesImpl.class.getName());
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

    private static final String _SQL_SELECT_BANKINSTANCES = "SELECT bankInstances FROM BankInstances bankInstances";
    private static final String _SQL_SELECT_BANKINSTANCES_WHERE = "SELECT bankInstances FROM BankInstances bankInstances WHERE ";
    private static final String _SQL_COUNT_BANKINSTANCES = "SELECT COUNT(bankInstances) FROM BankInstances bankInstances";
    private static final String _SQL_COUNT_BANKINSTANCES_WHERE = "SELECT COUNT(bankInstances) FROM BankInstances bankInstances WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "bankInstances.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BankInstances exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BankInstances exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BankInstancesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"bankTypeIndex", "associatedServices", "creditLimit", "validityDays", "originalBal", "pcOfferName"});

    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BankInstancesModelArgumentsResolver implements ArgumentsResolver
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
            BankInstancesModelImpl bankInstancesModelImpl = (BankInstancesModelImpl) baseModel;
            long columnBitmask = bankInstancesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(bankInstancesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= bankInstancesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(bankInstancesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BankInstancesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BankInstancesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BankInstancesModelImpl bankInstancesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = bankInstancesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = bankInstancesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}