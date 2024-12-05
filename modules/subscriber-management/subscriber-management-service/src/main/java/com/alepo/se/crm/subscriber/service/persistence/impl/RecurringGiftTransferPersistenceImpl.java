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

import com.alepo.se.crm.subscriber.exception.NoSuchRecurringGiftTransferException;
import com.alepo.se.crm.subscriber.model.RecurringGiftTransfer;
import com.alepo.se.crm.subscriber.model.RecurringGiftTransferTable;
import com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferImpl;
import com.alepo.se.crm.subscriber.model.impl.RecurringGiftTransferModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.RecurringGiftTransferPersistence;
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
 * The persistence implementation for the recurring gift transfer service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {RecurringGiftTransferPersistence.class, BasePersistence.class})
public class RecurringGiftTransferPersistenceImpl extends BasePersistenceImpl<RecurringGiftTransfer> implements RecurringGiftTransferPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>RecurringGiftTransferUtil</code> to access the recurring gift transfer
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = RecurringGiftTransferImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByRecurringGiftTransferByGifterSubscriptionIdentifier;
    private FinderPath _finderPathWithoutPaginationFindByRecurringGiftTransferByGifterSubscriptionIdentifier;
    private FinderPath _finderPathCountByRecurringGiftTransferByGifterSubscriptionIdentifier;


    /**
     * Returns all the recurring gift transfers where gifterSubscriptionIdentifier = &#63;
     * and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId)
    {
        return findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the recurring gift transfers where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId,
            int start, int end)
    {
        return findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, start, end, orderByComparator,
                true);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        gifterSubscriptionIdentifier = Objects.toString(gifterSubscriptionIdentifier, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRecurringGiftTransferByGifterSubscriptionIdentifier;
                finderArgs = new Object[]{gifterSubscriptionIdentifier, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRecurringGiftTransferByGifterSubscriptionIdentifier;
            finderArgs = new Object[]{gifterSubscriptionIdentifier, companyId, start, end, orderByComparator};
        }
        List<RecurringGiftTransfer> list = null;
        if (useFinderCache)
        {
            list = (List<RecurringGiftTransfer>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RecurringGiftTransfer recurringGiftTransfer : list)
                {
                    if (!gifterSubscriptionIdentifier.equals(recurringGiftTransfer.getGifterSubscriptionIdentifier())
                            || (companyId != recurringGiftTransfer.getCompanyId()))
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
            sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
            boolean bindGifterSubscriptionIdentifier = false;
            if (gifterSubscriptionIdentifier.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_3);
            }
            else
            {
                bindGifterSubscriptionIdentifier = true;
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_2);
            }
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindGifterSubscriptionIdentifier)
                {
                    queryPos.add(gifterSubscriptionIdentifier);
                }
                queryPos.add(companyId);
                list = (List<RecurringGiftTransfer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriptionIdentifier_First(String gifterSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_First(gifterSubscriptionIdentifier,
                companyId, orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifterSubscriptionIdentifier=");
        sb.append(gifterSubscriptionIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_First(String gifterSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(String gifterSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(gifterSubscriptionIdentifier,
                companyId, orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifterSubscriptionIdentifier=");
        sb.append(gifterSubscriptionIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriptionIdentifier_Last(String gifterSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        int count = countByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId);
        if (count == 0)
        {
            return null;
        }
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier, companyId,
                count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifterSubscriptionIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(long recurringGiftTransferIndex,
            String gifterSubscriptionIdentifier, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException
    {
        gifterSubscriptionIdentifier = Objects.toString(gifterSubscriptionIdentifier, "");
        RecurringGiftTransfer recurringGiftTransfer = findByPrimaryKey(recurringGiftTransferIndex);
        Session session = null;
        try
        {
            session = openSession();
            RecurringGiftTransfer[] array = new RecurringGiftTransferImpl[3];
            array[0] = getByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(session, recurringGiftTransfer,
                    gifterSubscriptionIdentifier, companyId, orderByComparator, true);
            array[1] = recurringGiftTransfer;
            array[2] = getByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(session, recurringGiftTransfer,
                    gifterSubscriptionIdentifier, companyId, orderByComparator, false);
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


    protected RecurringGiftTransfer getByRecurringGiftTransferByGifterSubscriptionIdentifier_PrevAndNext(Session session,
            RecurringGiftTransfer recurringGiftTransfer, String gifterSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
        boolean bindGifterSubscriptionIdentifier = false;
        if (gifterSubscriptionIdentifier.isEmpty())
        {
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_3);
        }
        else
        {
            bindGifterSubscriptionIdentifier = true;
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_2);
        }
        sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_COMPANYID_2);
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
            sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindGifterSubscriptionIdentifier)
        {
            queryPos.add(gifterSubscriptionIdentifier);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(recurringGiftTransfer))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RecurringGiftTransfer> list = query.list();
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
     * Removes all the recurring gift transfers where gifterSubscriptionIdentifier = &#63;
     * and companyId = &#63; from the database.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     */
    @Override
    public void removeByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : findByRecurringGiftTransferByGifterSubscriptionIdentifier(gifterSubscriptionIdentifier,
                companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(recurringGiftTransfer);
        }
    }


    /**
     * Returns the number of recurring gift transfers where gifterSubscriptionIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param gifterSubscriptionIdentifier the gifter subscription identifier
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    @Override
    public int countByRecurringGiftTransferByGifterSubscriptionIdentifier(String gifterSubscriptionIdentifier, long companyId)
    {
        gifterSubscriptionIdentifier = Objects.toString(gifterSubscriptionIdentifier, "");
        FinderPath finderPath = _finderPathCountByRecurringGiftTransferByGifterSubscriptionIdentifier;
        Object[] finderArgs = new Object[]{gifterSubscriptionIdentifier, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_RECURRINGGIFTTRANSFER_WHERE);
            boolean bindGifterSubscriptionIdentifier = false;
            if (gifterSubscriptionIdentifier.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_3);
            }
            else
            {
                bindGifterSubscriptionIdentifier = true;
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_2);
            }
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindGifterSubscriptionIdentifier)
                {
                    queryPos.add(gifterSubscriptionIdentifier);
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

    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_2 = "recurringGiftTransfer.gifterSubscriptionIdentifier = ? AND ";
    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_GIFTERSUBSCRIPTIONIDENTIFIER_3 = "(recurringGiftTransfer.gifterSubscriptionIdentifier IS NULL OR recurringGiftTransfer.gifterSubscriptionIdentifier = '') AND ";
    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIPTIONIDENTIFIER_COMPANYID_2 = "recurringGiftTransfer.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRecurringGiftTransferByGifteeSubscriptionIdentifier;
    private FinderPath _finderPathWithoutPaginationFindByRecurringGiftTransferByGifteeSubscriptionIdentifier;
    private FinderPath _finderPathCountByRecurringGiftTransferByGifteeSubscriptionIdentifier;


    /**
     * Returns all the recurring gift transfers where gifteeSubscriptionIdentifier = &#63;
     * and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId)
    {
        return findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the recurring gift transfers where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId,
            int start, int end)
    {
        return findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, start, end, orderByComparator,
                true);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId,
            int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        gifteeSubscriptionIdentifier = Objects.toString(gifteeSubscriptionIdentifier, "");
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRecurringGiftTransferByGifteeSubscriptionIdentifier;
                finderArgs = new Object[]{gifteeSubscriptionIdentifier, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRecurringGiftTransferByGifteeSubscriptionIdentifier;
            finderArgs = new Object[]{gifteeSubscriptionIdentifier, companyId, start, end, orderByComparator};
        }
        List<RecurringGiftTransfer> list = null;
        if (useFinderCache)
        {
            list = (List<RecurringGiftTransfer>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RecurringGiftTransfer recurringGiftTransfer : list)
                {
                    if (!gifteeSubscriptionIdentifier.equals(recurringGiftTransfer.getGifteeSubscriptionIdentifier())
                            || (companyId != recurringGiftTransfer.getCompanyId()))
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
            sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
            boolean bindGifteeSubscriptionIdentifier = false;
            if (gifteeSubscriptionIdentifier.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_3);
            }
            else
            {
                bindGifteeSubscriptionIdentifier = true;
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_2);
            }
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindGifteeSubscriptionIdentifier)
                {
                    queryPos.add(gifteeSubscriptionIdentifier);
                }
                queryPos.add(companyId);
                list = (List<RecurringGiftTransfer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(String gifteeSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(gifteeSubscriptionIdentifier,
                companyId, orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifteeSubscriptionIdentifier=");
        sb.append(gifteeSubscriptionIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_First(String gifteeSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(String gifteeSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(gifteeSubscriptionIdentifier,
                companyId, orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifteeSubscriptionIdentifier=");
        sb.append(gifteeSubscriptionIdentifier);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriptionIdentifier = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriptionIdentifier_Last(String gifteeSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        int count = countByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId);
        if (count == 0)
        {
            return null;
        }
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier, companyId,
                count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifteeSubscriptionIdentifier = &#63; and
     * companyId = &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(long recurringGiftTransferIndex,
            String gifteeSubscriptionIdentifier, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException
    {
        gifteeSubscriptionIdentifier = Objects.toString(gifteeSubscriptionIdentifier, "");
        RecurringGiftTransfer recurringGiftTransfer = findByPrimaryKey(recurringGiftTransferIndex);
        Session session = null;
        try
        {
            session = openSession();
            RecurringGiftTransfer[] array = new RecurringGiftTransferImpl[3];
            array[0] = getByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(session, recurringGiftTransfer,
                    gifteeSubscriptionIdentifier, companyId, orderByComparator, true);
            array[1] = recurringGiftTransfer;
            array[2] = getByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(session, recurringGiftTransfer,
                    gifteeSubscriptionIdentifier, companyId, orderByComparator, false);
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


    protected RecurringGiftTransfer getByRecurringGiftTransferByGifteeSubscriptionIdentifier_PrevAndNext(Session session,
            RecurringGiftTransfer recurringGiftTransfer, String gifteeSubscriptionIdentifier, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
        boolean bindGifteeSubscriptionIdentifier = false;
        if (gifteeSubscriptionIdentifier.isEmpty())
        {
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_3);
        }
        else
        {
            bindGifteeSubscriptionIdentifier = true;
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_2);
        }
        sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_COMPANYID_2);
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
            sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        if (bindGifteeSubscriptionIdentifier)
        {
            queryPos.add(gifteeSubscriptionIdentifier);
        }
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(recurringGiftTransfer))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RecurringGiftTransfer> list = query.list();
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
     * Removes all the recurring gift transfers where gifteeSubscriptionIdentifier = &#63;
     * and companyId = &#63; from the database.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     */
    @Override
    public void removeByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : findByRecurringGiftTransferByGifteeSubscriptionIdentifier(gifteeSubscriptionIdentifier,
                companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(recurringGiftTransfer);
        }
    }


    /**
     * Returns the number of recurring gift transfers where gifteeSubscriptionIdentifier =
     * &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriptionIdentifier the giftee subscription identifier
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    @Override
    public int countByRecurringGiftTransferByGifteeSubscriptionIdentifier(String gifteeSubscriptionIdentifier, long companyId)
    {
        gifteeSubscriptionIdentifier = Objects.toString(gifteeSubscriptionIdentifier, "");
        FinderPath finderPath = _finderPathCountByRecurringGiftTransferByGifteeSubscriptionIdentifier;
        Object[] finderArgs = new Object[]{gifteeSubscriptionIdentifier, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_RECURRINGGIFTTRANSFER_WHERE);
            boolean bindGifteeSubscriptionIdentifier = false;
            if (gifteeSubscriptionIdentifier.isEmpty())
            {
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_3);
            }
            else
            {
                bindGifteeSubscriptionIdentifier = true;
                sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_2);
            }
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindGifteeSubscriptionIdentifier)
                {
                    queryPos.add(gifteeSubscriptionIdentifier);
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

    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_2 = "recurringGiftTransfer.gifteeSubscriptionIdentifier = ? AND ";
    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_GIFTEESUBSCRIPTIONIDENTIFIER_3 = "(recurringGiftTransfer.gifteeSubscriptionIdentifier IS NULL OR recurringGiftTransfer.gifteeSubscriptionIdentifier = '') AND ";
    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIPTIONIDENTIFIER_COMPANYID_2 = "recurringGiftTransfer.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRecurringGiftTransferByGifterSubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindByRecurringGiftTransferByGifterSubscriberIndex;
    private FinderPath _finderPathCountByRecurringGiftTransferByGifterSubscriberIndex;


    /**
     * Returns all the recurring gift transfers where gifterSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId)
    {
        return findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the recurring gift transfers where gifterSubscriberIndex =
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
     * include the default ORDER BY logic from
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId, int start,
            int end)
    {
        return findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId, int start,
            int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId, int start,
            int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRecurringGiftTransferByGifterSubscriberIndex;
                finderArgs = new Object[]{gifterSubscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRecurringGiftTransferByGifterSubscriberIndex;
            finderArgs = new Object[]{gifterSubscriberIndex, companyId, start, end, orderByComparator};
        }
        List<RecurringGiftTransfer> list = null;
        if (useFinderCache)
        {
            list = (List<RecurringGiftTransfer>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RecurringGiftTransfer recurringGiftTransfer : list)
                {
                    if ((gifterSubscriberIndex != recurringGiftTransfer.getGifterSubscriberIndex())
                            || (companyId != recurringGiftTransfer.getCompanyId()))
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
            sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_GIFTERSUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(gifterSubscriberIndex);
                queryPos.add(companyId);
                list = (List<RecurringGiftTransfer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriberIndex_First(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifterSubscriberIndex_First(gifterSubscriberIndex, companyId,
                orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifterSubscriberIndex=");
        sb.append(gifterSubscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriberIndex_First(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifterSubscriberIndex_Last(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifterSubscriberIndex_Last(gifterSubscriberIndex, companyId,
                orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifterSubscriberIndex=");
        sb.append(gifterSubscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifterSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifterSubscriberIndex_Last(long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        int count = countByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifterSubscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(long recurringGiftTransferIndex,
            long gifterSubscriberIndex, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = findByPrimaryKey(recurringGiftTransferIndex);
        Session session = null;
        try
        {
            session = openSession();
            RecurringGiftTransfer[] array = new RecurringGiftTransferImpl[3];
            array[0] = getByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(session, recurringGiftTransfer, gifterSubscriberIndex, companyId,
                    orderByComparator, true);
            array[1] = recurringGiftTransfer;
            array[2] = getByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(session, recurringGiftTransfer, gifterSubscriberIndex, companyId,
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


    protected RecurringGiftTransfer getByRecurringGiftTransferByGifterSubscriberIndex_PrevAndNext(Session session,
            RecurringGiftTransfer recurringGiftTransfer, long gifterSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
        sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_GIFTERSUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(gifterSubscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(recurringGiftTransfer))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RecurringGiftTransfer> list = query.list();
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
     * Removes all the recurring gift transfers where gifterSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : findByRecurringGiftTransferByGifterSubscriberIndex(gifterSubscriberIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(recurringGiftTransfer);
        }
    }


    /**
     * Returns the number of recurring gift transfers where gifterSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param gifterSubscriberIndex the gifter subscriber index
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    @Override
    public int countByRecurringGiftTransferByGifterSubscriberIndex(long gifterSubscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRecurringGiftTransferByGifterSubscriberIndex;
        Object[] finderArgs = new Object[]{gifterSubscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_RECURRINGGIFTTRANSFER_WHERE);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_GIFTERSUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(gifterSubscriberIndex);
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

    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_GIFTERSUBSCRIBERINDEX_2 = "recurringGiftTransfer.gifterSubscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTERSUBSCRIBERINDEX_COMPANYID_2 = "recurringGiftTransfer.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByRecurringGiftTransferByGifteeSubscriberIndex;
    private FinderPath _finderPathWithoutPaginationFindByRecurringGiftTransferByGifteeSubscriberIndex;
    private FinderPath _finderPathCountByRecurringGiftTransferByGifteeSubscriberIndex;


    /**
     * Returns all the recurring gift transfers where gifteeSubscriberIndex = &#63; and
     * companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId)
    {
        return findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the recurring gift transfers where gifteeSubscriberIndex =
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
     * include the default ORDER BY logic from
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId, int start,
            int end)
    {
        return findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId, int start,
            int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId, int start,
            int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByRecurringGiftTransferByGifteeSubscriberIndex;
                finderArgs = new Object[]{gifteeSubscriberIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByRecurringGiftTransferByGifteeSubscriberIndex;
            finderArgs = new Object[]{gifteeSubscriberIndex, companyId, start, end, orderByComparator};
        }
        List<RecurringGiftTransfer> list = null;
        if (useFinderCache)
        {
            list = (List<RecurringGiftTransfer>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RecurringGiftTransfer recurringGiftTransfer : list)
                {
                    if ((gifteeSubscriberIndex != recurringGiftTransfer.getGifteeSubscriberIndex())
                            || (companyId != recurringGiftTransfer.getCompanyId()))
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
            sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_GIFTEESUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(gifteeSubscriberIndex);
                queryPos.add(companyId);
                list = (List<RecurringGiftTransfer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriberIndex_First(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifteeSubscriberIndex_First(gifteeSubscriberIndex, companyId,
                orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifteeSubscriberIndex=");
        sb.append(gifteeSubscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the first recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriberIndex_First(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, 0, 1,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByRecurringGiftTransferByGifteeSubscriberIndex_Last(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByRecurringGiftTransferByGifteeSubscriberIndex_Last(gifteeSubscriberIndex, companyId,
                orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("gifteeSubscriberIndex=");
        sb.append(gifteeSubscriberIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where
     * gifteeSubscriberIndex = &#63; and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByRecurringGiftTransferByGifteeSubscriberIndex_Last(long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        int count = countByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<RecurringGiftTransfer> list = findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId, count - 1, count,
                orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where gifteeSubscriberIndex = &#63; and companyId =
     * &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer[] findByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(long recurringGiftTransferIndex,
            long gifteeSubscriberIndex, long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = findByPrimaryKey(recurringGiftTransferIndex);
        Session session = null;
        try
        {
            session = openSession();
            RecurringGiftTransfer[] array = new RecurringGiftTransferImpl[3];
            array[0] = getByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(session, recurringGiftTransfer, gifteeSubscriberIndex, companyId,
                    orderByComparator, true);
            array[1] = recurringGiftTransfer;
            array[2] = getByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(session, recurringGiftTransfer, gifteeSubscriberIndex, companyId,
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


    protected RecurringGiftTransfer getByRecurringGiftTransferByGifteeSubscriberIndex_PrevAndNext(Session session,
            RecurringGiftTransfer recurringGiftTransfer, long gifteeSubscriberIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
        sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_GIFTEESUBSCRIBERINDEX_2);
        sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_COMPANYID_2);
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
            sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(gifteeSubscriberIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(recurringGiftTransfer))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RecurringGiftTransfer> list = query.list();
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
     * Removes all the recurring gift transfers where gifteeSubscriberIndex = &#63; and
     * companyId = &#63; from the database.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     */
    @Override
    public void removeByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : findByRecurringGiftTransferByGifteeSubscriberIndex(gifteeSubscriberIndex, companyId,
                QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(recurringGiftTransfer);
        }
    }


    /**
     * Returns the number of recurring gift transfers where gifteeSubscriberIndex = &#63;
     * and companyId = &#63;.
     *
     * @param gifteeSubscriberIndex the giftee subscriber index
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
     */
    @Override
    public int countByRecurringGiftTransferByGifteeSubscriberIndex(long gifteeSubscriberIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByRecurringGiftTransferByGifteeSubscriberIndex;
        Object[] finderArgs = new Object[]{gifteeSubscriberIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_RECURRINGGIFTTRANSFER_WHERE);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_GIFTEESUBSCRIBERINDEX_2);
            sb.append(_FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(gifteeSubscriberIndex);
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

    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_GIFTEESUBSCRIBERINDEX_2 = "recurringGiftTransfer.gifteeSubscriberIndex = ? AND ";
    private static final String _FINDER_COLUMN_RECURRINGGIFTTRANSFERBYGIFTEESUBSCRIBERINDEX_COMPANYID_2 = "recurringGiftTransfer.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the recurring gift transfers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the recurring gift transfers where companyId = &#63;.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where companyId =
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers where companyId =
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findByCompanyId(long companyId, int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator,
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
        List<RecurringGiftTransfer> list = null;
        if (useFinderCache)
        {
            list = (List<RecurringGiftTransfer>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (RecurringGiftTransfer recurringGiftTransfer : list)
                {
                    if (companyId != recurringGiftTransfer.getCompanyId())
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
            sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<RecurringGiftTransfer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByCompanyId_First(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByCompanyId_First(companyId, orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the first recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByCompanyId_First(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        List<RecurringGiftTransfer> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a matching recurring gift transfer
     *             could not be found
     */
    @Override
    public RecurringGiftTransfer findByCompanyId_Last(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
            throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByCompanyId_Last(companyId, orderByComparator);
        if (recurringGiftTransfer != null)
        {
            return recurringGiftTransfer;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchRecurringGiftTransferException(sb.toString());
    }


    /**
     * Returns the last recurring gift transfer in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching recurring gift transfer, or <code>null</code> if a
     *         matching recurring gift transfer could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByCompanyId_Last(long companyId, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<RecurringGiftTransfer> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the recurring gift transfers before and after the current recurring gift
     * transfer in the ordered set where companyId = &#63;.
     *
     * @param recurringGiftTransferIndex the primary key of the current recurring gift
     *            transfer
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer[] findByCompanyId_PrevAndNext(long recurringGiftTransferIndex, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = findByPrimaryKey(recurringGiftTransferIndex);
        Session session = null;
        try
        {
            session = openSession();
            RecurringGiftTransfer[] array = new RecurringGiftTransferImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, recurringGiftTransfer, companyId, orderByComparator, true);
            array[1] = recurringGiftTransfer;
            array[2] = getByCompanyId_PrevAndNext(session, recurringGiftTransfer, companyId, orderByComparator, false);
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


    protected RecurringGiftTransfer getByCompanyId_PrevAndNext(Session session, RecurringGiftTransfer recurringGiftTransfer, long companyId,
            OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE);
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
            sb.append(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(recurringGiftTransfer))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<RecurringGiftTransfer> list = query.list();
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
     * Removes all the recurring gift transfers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(recurringGiftTransfer);
        }
    }


    /**
     * Returns the number of recurring gift transfers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching recurring gift transfers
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
            sb.append(_SQL_COUNT_RECURRINGGIFTTRANSFER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "recurringGiftTransfer.companyId = ?";


    public RecurringGiftTransferPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("gifterSubscriptionIdentifier", "GifterSubscriptionIdentifier");
        setDBColumnNames(dbColumnNames);
        setModelClass(RecurringGiftTransfer.class);
        setModelImplClass(RecurringGiftTransferImpl.class);
        setModelPKClass(long.class);
        setTable(RecurringGiftTransferTable.INSTANCE);
    }


    /**
     * Caches the recurring gift transfer in the entity cache if it is enabled.
     *
     * @param recurringGiftTransfer the recurring gift transfer
     */
    @Override
    public void cacheResult(RecurringGiftTransfer recurringGiftTransfer)
    {
        dummyEntityCache.putResult(RecurringGiftTransferImpl.class, recurringGiftTransfer.getPrimaryKey(), recurringGiftTransfer);
    }


    /**
     * Caches the recurring gift transfers in the entity cache if it is enabled.
     *
     * @param recurringGiftTransfers the recurring gift transfers
     */
    @Override
    public void cacheResult(List<RecurringGiftTransfer> recurringGiftTransfers)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : recurringGiftTransfers)
        {
            if (dummyEntityCache.getResult(RecurringGiftTransferImpl.class, recurringGiftTransfer.getPrimaryKey()) == null)
            {
                cacheResult(recurringGiftTransfer);
            }
        }
    }


    /**
     * Clears the cache for all recurring gift transfers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(RecurringGiftTransferImpl.class);
        dummyFinderCache.clearCache(RecurringGiftTransferImpl.class);
    }


    /**
     * Clears the cache for the recurring gift transfer.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(RecurringGiftTransfer recurringGiftTransfer)
    {
        dummyEntityCache.removeResult(RecurringGiftTransferImpl.class, recurringGiftTransfer);
    }


    @Override
    public void clearCache(List<RecurringGiftTransfer> recurringGiftTransfers)
    {
        for (RecurringGiftTransfer recurringGiftTransfer : recurringGiftTransfers)
        {
            dummyEntityCache.removeResult(RecurringGiftTransferImpl.class, recurringGiftTransfer);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(RecurringGiftTransferImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(RecurringGiftTransferImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new recurring gift transfer with the primary key. Does not add the
     * recurring gift transfer to the database.
     *
     * @param recurringGiftTransferIndex the primary key for the new recurring gift
     *            transfer
     * @return the new recurring gift transfer
     */
    @Override
    public RecurringGiftTransfer create(long recurringGiftTransferIndex)
    {
        RecurringGiftTransfer recurringGiftTransfer = new RecurringGiftTransferImpl();
        recurringGiftTransfer.setNew(true);
        recurringGiftTransfer.setPrimaryKey(recurringGiftTransferIndex);
        recurringGiftTransfer.setCompanyId(CompanyThreadLocal.getCompanyId());
        return recurringGiftTransfer;
    }


    /**
     * Removes the recurring gift transfer with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer that was removed
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer remove(long recurringGiftTransferIndex) throws NoSuchRecurringGiftTransferException
    {
        return remove((Serializable) recurringGiftTransferIndex);
    }


    /**
     * Removes the recurring gift transfer with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the recurring gift transfer
     * @return the recurring gift transfer that was removed
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer remove(Serializable primaryKey) throws NoSuchRecurringGiftTransferException
    {
        Session session = null;
        try
        {
            session = openSession();
            RecurringGiftTransfer recurringGiftTransfer = (RecurringGiftTransfer) session.get(RecurringGiftTransferImpl.class, primaryKey);
            if (recurringGiftTransfer == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchRecurringGiftTransferException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(recurringGiftTransfer);
        }
        catch (NoSuchRecurringGiftTransferException noSuchEntityException)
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
    protected RecurringGiftTransfer removeImpl(RecurringGiftTransfer recurringGiftTransfer)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(recurringGiftTransfer))
            {
                recurringGiftTransfer = (RecurringGiftTransfer) session.get(RecurringGiftTransferImpl.class,
                        recurringGiftTransfer.getPrimaryKeyObj());
            }
            if (recurringGiftTransfer != null)
            {
                session.delete(recurringGiftTransfer);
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
        if (recurringGiftTransfer != null)
        {
            clearCache(recurringGiftTransfer);
        }
        return recurringGiftTransfer;
    }


    @Override
    public RecurringGiftTransfer updateImpl(RecurringGiftTransfer recurringGiftTransfer)
    {
        boolean isNew = recurringGiftTransfer.isNew();
        if (!(recurringGiftTransfer instanceof RecurringGiftTransferModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(recurringGiftTransfer.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(recurringGiftTransfer);
                throw new IllegalArgumentException("Implement ModelWrapper in recurringGiftTransfer proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom RecurringGiftTransfer implementation " + recurringGiftTransfer.getClass());
        }
        RecurringGiftTransferModelImpl recurringGiftTransferModelImpl = (RecurringGiftTransferModelImpl) recurringGiftTransfer;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(recurringGiftTransfer);
            }
            else
            {
                recurringGiftTransfer = (RecurringGiftTransfer) session.merge(recurringGiftTransfer);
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
        dummyEntityCache.putResult(RecurringGiftTransferImpl.class, recurringGiftTransferModelImpl, false, true);
        if (isNew)
        {
            recurringGiftTransfer.setNew(false);
        }
        recurringGiftTransfer.resetOriginalValues();
        return recurringGiftTransfer;
    }


    /**
     * Returns the recurring gift transfer with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the recurring gift transfer
     * @return the recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer findByPrimaryKey(Serializable primaryKey) throws NoSuchRecurringGiftTransferException
    {
        RecurringGiftTransfer recurringGiftTransfer = fetchByPrimaryKey(primaryKey);
        if (recurringGiftTransfer == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchRecurringGiftTransferException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return recurringGiftTransfer;
    }


    /**
     * Returns the recurring gift transfer with the primary key or throws a
     * <code>NoSuchRecurringGiftTransferException</code> if it could not be found.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer
     * @throws NoSuchRecurringGiftTransferException if a recurring gift transfer with the
     *             primary key could not be found
     */
    @Override
    public RecurringGiftTransfer findByPrimaryKey(long recurringGiftTransferIndex) throws NoSuchRecurringGiftTransferException
    {
        return findByPrimaryKey((Serializable) recurringGiftTransferIndex);
    }


    /**
     * Returns the recurring gift transfer with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param recurringGiftTransferIndex the primary key of the recurring gift transfer
     * @return the recurring gift transfer, or <code>null</code> if a recurring gift
     *         transfer with the primary key could not be found
     */
    @Override
    public RecurringGiftTransfer fetchByPrimaryKey(long recurringGiftTransferIndex)
    {
        return fetchByPrimaryKey((Serializable) recurringGiftTransferIndex);
    }


    /**
     * Returns all the recurring gift transfers.
     *
     * @return the recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the recurring gift transfers.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @return the range of recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findAll(int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the recurring gift transfers.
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
     * <code>RecurringGiftTransferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of recurring gift transfers
     * @param end the upper bound of the range of recurring gift transfers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of recurring gift transfers
     */
    @Override
    public List<RecurringGiftTransfer> findAll(int start, int end, OrderByComparator<RecurringGiftTransfer> orderByComparator, boolean useFinderCache)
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
        List<RecurringGiftTransfer> list = null;
        if (useFinderCache)
        {
            list = (List<RecurringGiftTransfer>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_RECURRINGGIFTTRANSFER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_RECURRINGGIFTTRANSFER;
                sql = sql.concat(RecurringGiftTransferModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<RecurringGiftTransfer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the recurring gift transfers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (RecurringGiftTransfer recurringGiftTransfer : findAll())
        {
            remove(recurringGiftTransfer);
        }
    }


    /**
     * Returns the number of recurring gift transfers.
     *
     * @return the number of recurring gift transfers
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
                Query query = session.createQuery(_SQL_COUNT_RECURRINGGIFTTRANSFER);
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
        return "recurringGiftTransferIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_RECURRINGGIFTTRANSFER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return RecurringGiftTransferModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the recurring gift transfer persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new RecurringGiftTransferModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByRecurringGiftTransferByGifterSubscriptionIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByRecurringGiftTransferByGifterSubscriptionIdentifier", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"GifterSubscriptionIdentifier", "companyId"}, true);
        _finderPathWithoutPaginationFindByRecurringGiftTransferByGifterSubscriptionIdentifier = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRecurringGiftTransferByGifterSubscriptionIdentifier",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"GifterSubscriptionIdentifier", "companyId"}, true);
        _finderPathCountByRecurringGiftTransferByGifterSubscriptionIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByRecurringGiftTransferByGifterSubscriptionIdentifier", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"GifterSubscriptionIdentifier", "companyId"}, false);
        _finderPathWithPaginationFindByRecurringGiftTransferByGifteeSubscriptionIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByRecurringGiftTransferByGifteeSubscriptionIdentifier", new String[]{String.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"gifteeSubscriptionIdentifier", "companyId"}, true);
        _finderPathWithoutPaginationFindByRecurringGiftTransferByGifteeSubscriptionIdentifier = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByRecurringGiftTransferByGifteeSubscriptionIdentifier",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"gifteeSubscriptionIdentifier", "companyId"}, true);
        _finderPathCountByRecurringGiftTransferByGifteeSubscriptionIdentifier = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByRecurringGiftTransferByGifteeSubscriptionIdentifier", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"gifteeSubscriptionIdentifier", "companyId"}, false);
        _finderPathWithPaginationFindByRecurringGiftTransferByGifterSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByRecurringGiftTransferByGifterSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"gifterSubscriberIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByRecurringGiftTransferByGifterSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByRecurringGiftTransferByGifterSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"gifterSubscriberIndex", "companyId"}, true);
        _finderPathCountByRecurringGiftTransferByGifterSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByRecurringGiftTransferByGifterSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"gifterSubscriberIndex", "companyId"}, false);
        _finderPathWithPaginationFindByRecurringGiftTransferByGifteeSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION,
                "findByRecurringGiftTransferByGifteeSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"gifteeSubscriberIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByRecurringGiftTransferByGifteeSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByRecurringGiftTransferByGifteeSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"gifteeSubscriberIndex", "companyId"}, true);
        _finderPathCountByRecurringGiftTransferByGifteeSubscriberIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countByRecurringGiftTransferByGifteeSubscriberIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"gifteeSubscriberIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(RecurringGiftTransferImpl.class.getName());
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
    private static final String _SQL_SELECT_RECURRINGGIFTTRANSFER = "SELECT recurringGiftTransfer FROM RecurringGiftTransfer recurringGiftTransfer";
    private static final String _SQL_SELECT_RECURRINGGIFTTRANSFER_WHERE = "SELECT recurringGiftTransfer FROM RecurringGiftTransfer recurringGiftTransfer WHERE ";
    private static final String _SQL_COUNT_RECURRINGGIFTTRANSFER = "SELECT COUNT(recurringGiftTransfer) FROM RecurringGiftTransfer recurringGiftTransfer";
    private static final String _SQL_COUNT_RECURRINGGIFTTRANSFER_WHERE = "SELECT COUNT(recurringGiftTransfer) FROM RecurringGiftTransfer recurringGiftTransfer WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "recurringGiftTransfer.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No RecurringGiftTransfer exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No RecurringGiftTransfer exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(RecurringGiftTransferPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"gifterSubscriptionIdentifier"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class RecurringGiftTransferModelArgumentsResolver implements ArgumentsResolver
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
            RecurringGiftTransferModelImpl recurringGiftTransferModelImpl = (RecurringGiftTransferModelImpl) baseModel;
            long columnBitmask = recurringGiftTransferModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(recurringGiftTransferModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= recurringGiftTransferModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(recurringGiftTransferModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return RecurringGiftTransferImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return RecurringGiftTransferTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(RecurringGiftTransferModelImpl recurringGiftTransferModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = recurringGiftTransferModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = recurringGiftTransferModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}