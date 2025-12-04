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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchProvisioningTransactionException;
import com.alepo.se.crm.billing.model.ProvisioningTransaction;
import com.alepo.se.crm.billing.model.ProvisioningTransactionTable;
import com.alepo.se.crm.billing.model.impl.ProvisioningTransactionImpl;
import com.alepo.se.crm.billing.model.impl.ProvisioningTransactionModelImpl;
import com.alepo.se.crm.billing.service.persistence.ProvisioningTransactionPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the provisioning transaction service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ProvisioningTransactionPersistence.class, BasePersistence.class})
public class ProvisioningTransactionPersistenceImpl extends BasePersistenceImpl<ProvisioningTransaction> implements ProvisioningTransactionPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ProvisioningTransactionUtil</code> to access the provisioning transaction
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ProvisioningTransactionImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByBillIndex;
    private FinderPath _finderPathWithoutPaginationFindByBillIndex;
    private FinderPath _finderPathCountByBillIndex;


    /**
     * Returns all the provisioning transactions where billIndex = &#63; and companyId =
     * &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @return the matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId)
    {
        return findByBillIndex(billIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning transactions where billIndex = &#63; and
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end)
    {
        return findByBillIndex(billIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where billIndex =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return findByBillIndex(billIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where billIndex =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByBillIndex(long billIndex, long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByBillIndex;
                finderArgs = new Object[]{billIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByBillIndex;
            finderArgs = new Object[]{billIndex, companyId, start, end, orderByComparator};
        }
        List<ProvisioningTransaction> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTransaction>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningTransaction provisioningTransaction : list)
                {
                    if ((billIndex != provisioningTransaction.getBillIndex()) || (companyId != provisioningTransaction.getCompanyId()))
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
            sb.append(_SQL_SELECT_PROVISIONINGTRANSACTION_WHERE);
            sb.append(_FINDER_COLUMN_BILLINDEX_BILLINDEX_2);
            sb.append(_FINDER_COLUMN_BILLINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningTransactionModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(billIndex);
                queryPos.add(companyId);
                list = (List<ProvisioningTransaction>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    @Override
    public ProvisioningTransaction findByBillIndex_First(long billIndex, long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = fetchByBillIndex_First(billIndex, companyId, orderByComparator);
        if (provisioningTransaction != null)
        {
            return provisioningTransaction;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("billIndex=");
        sb.append(billIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTransactionException(sb.toString());
    }


    /**
     * Returns the first provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    @Override
    public ProvisioningTransaction fetchByBillIndex_First(long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        List<ProvisioningTransaction> list = findByBillIndex(billIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    @Override
    public ProvisioningTransaction findByBillIndex_Last(long billIndex, long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = fetchByBillIndex_Last(billIndex, companyId, orderByComparator);
        if (provisioningTransaction != null)
        {
            return provisioningTransaction;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("billIndex=");
        sb.append(billIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTransactionException(sb.toString());
    }


    /**
     * Returns the last provisioning transaction in the ordered set where billIndex =
     * &#63; and companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    @Override
    public ProvisioningTransaction fetchByBillIndex_Last(long billIndex, long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        int count = countByBillIndex(billIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningTransaction> list = findByBillIndex(billIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning transactions before and after the current provisioning
     * transaction in the ordered set where billIndex = &#63; and companyId = &#63;.
     *
     * @param provisioningTransactionIndex the primary key of the current provisioning
     *            transaction
     * @param billIndex the bill index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    @Override
    public ProvisioningTransaction[] findByBillIndex_PrevAndNext(long provisioningTransactionIndex, long billIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator) throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = findByPrimaryKey(provisioningTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTransaction[] array = new ProvisioningTransactionImpl[3];
            array[0] = getByBillIndex_PrevAndNext(session, provisioningTransaction, billIndex, companyId, orderByComparator, true);
            array[1] = provisioningTransaction;
            array[2] = getByBillIndex_PrevAndNext(session, provisioningTransaction, billIndex, companyId, orderByComparator, false);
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


    protected ProvisioningTransaction getByBillIndex_PrevAndNext(Session session, ProvisioningTransaction provisioningTransaction, long billIndex,
            long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGTRANSACTION_WHERE);
        sb.append(_FINDER_COLUMN_BILLINDEX_BILLINDEX_2);
        sb.append(_FINDER_COLUMN_BILLINDEX_COMPANYID_2);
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
            sb.append(ProvisioningTransactionModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(billIndex);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningTransaction))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningTransaction> list = query.list();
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
     * Removes all the provisioning transactions where billIndex = &#63; and companyId =
     * &#63; from the database.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     */
    @Override
    public void removeByBillIndex(long billIndex, long companyId)
    {
        for (ProvisioningTransaction provisioningTransaction : findByBillIndex(billIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningTransaction);
        }
    }


    /**
     * Returns the number of provisioning transactions where billIndex = &#63; and
     * companyId = &#63;.
     *
     * @param billIndex the bill index
     * @param companyId the company ID
     * @return the number of matching provisioning transactions
     */
    @Override
    public int countByBillIndex(long billIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBillIndex;
        Object[] finderArgs = new Object[]{billIndex, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_PROVISIONINGTRANSACTION_WHERE);
            sb.append(_FINDER_COLUMN_BILLINDEX_BILLINDEX_2);
            sb.append(_FINDER_COLUMN_BILLINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(billIndex);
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

    private static final String _FINDER_COLUMN_BILLINDEX_BILLINDEX_2 = "provisioningTransaction.billIndex = ? AND ";
    private static final String _FINDER_COLUMN_BILLINDEX_COMPANYID_2 = "provisioningTransaction.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the provisioning transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning transactions where companyId = &#63;.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where companyId =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning transactions where companyId =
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<ProvisioningTransaction> orderByComparator, boolean useFinderCache)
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
        List<ProvisioningTransaction> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTransaction>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ProvisioningTransaction provisioningTransaction : list)
                {
                    if (companyId != provisioningTransaction.getCompanyId())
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
            sb.append(_SQL_SELECT_PROVISIONINGTRANSACTION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ProvisioningTransactionModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ProvisioningTransaction>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    @Override
    public ProvisioningTransaction findByCompanyId_First(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = fetchByCompanyId_First(companyId, orderByComparator);
        if (provisioningTransaction != null)
        {
            return provisioningTransaction;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTransactionException(sb.toString());
    }


    /**
     * Returns the first provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    @Override
    public ProvisioningTransaction fetchByCompanyId_First(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        List<ProvisioningTransaction> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a matching provisioning
     *             transaction could not be found
     */
    @Override
    public ProvisioningTransaction findByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
            throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = fetchByCompanyId_Last(companyId, orderByComparator);
        if (provisioningTransaction != null)
        {
            return provisioningTransaction;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchProvisioningTransactionException(sb.toString());
    }


    /**
     * Returns the last provisioning transaction in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching provisioning transaction, or <code>null</code> if a
     *         matching provisioning transaction could not be found
     */
    @Override
    public ProvisioningTransaction fetchByCompanyId_Last(long companyId, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ProvisioningTransaction> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the provisioning transactions before and after the current provisioning
     * transaction in the ordered set where companyId = &#63;.
     *
     * @param provisioningTransactionIndex the primary key of the current provisioning
     *            transaction
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    @Override
    public ProvisioningTransaction[] findByCompanyId_PrevAndNext(long provisioningTransactionIndex, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator) throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = findByPrimaryKey(provisioningTransactionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTransaction[] array = new ProvisioningTransactionImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, provisioningTransaction, companyId, orderByComparator, true);
            array[1] = provisioningTransaction;
            array[2] = getByCompanyId_PrevAndNext(session, provisioningTransaction, companyId, orderByComparator, false);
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


    protected ProvisioningTransaction getByCompanyId_PrevAndNext(Session session, ProvisioningTransaction provisioningTransaction, long companyId,
            OrderByComparator<ProvisioningTransaction> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROVISIONINGTRANSACTION_WHERE);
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
            sb.append(ProvisioningTransactionModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(provisioningTransaction))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ProvisioningTransaction> list = query.list();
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
     * Removes all the provisioning transactions where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ProvisioningTransaction provisioningTransaction : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(provisioningTransaction);
        }
    }


    /**
     * Returns the number of provisioning transactions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching provisioning transactions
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
            sb.append(_SQL_COUNT_PROVISIONINGTRANSACTION_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "provisioningTransaction.companyId = ?";


    public ProvisioningTransactionPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("operationName", "OperationName");
        dbColumnNames.put("subscriberIndex", "SubscriberIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(ProvisioningTransaction.class);
        setModelImplClass(ProvisioningTransactionImpl.class);
        setModelPKClass(long.class);
        setTable(ProvisioningTransactionTable.INSTANCE);
    }


    /**
     * Caches the provisioning transaction in the entity cache if it is enabled.
     *
     * @param provisioningTransaction the provisioning transaction
     */
    @Override
    public void cacheResult(ProvisioningTransaction provisioningTransaction)
    {
        dummyEntityCache.putResult(ProvisioningTransactionImpl.class, provisioningTransaction.getPrimaryKey(), provisioningTransaction);
    }


    /**
     * Caches the provisioning transactions in the entity cache if it is enabled.
     *
     * @param provisioningTransactions the provisioning transactions
     */
    @Override
    public void cacheResult(List<ProvisioningTransaction> provisioningTransactions)
    {
        for (ProvisioningTransaction provisioningTransaction : provisioningTransactions)
        {
            if (dummyEntityCache.getResult(ProvisioningTransactionImpl.class, provisioningTransaction.getPrimaryKey()) == null)
            {
                cacheResult(provisioningTransaction);
            }
        }
    }


    /**
     * Clears the cache for all provisioning transactions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ProvisioningTransactionImpl.class);
        dummyFinderCache.clearCache(ProvisioningTransactionImpl.class);
    }


    /**
     * Clears the cache for the provisioning transaction.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ProvisioningTransaction provisioningTransaction)
    {
        dummyEntityCache.removeResult(ProvisioningTransactionImpl.class, provisioningTransaction);
    }


    @Override
    public void clearCache(List<ProvisioningTransaction> provisioningTransactions)
    {
        for (ProvisioningTransaction provisioningTransaction : provisioningTransactions)
        {
            dummyEntityCache.removeResult(ProvisioningTransactionImpl.class, provisioningTransaction);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ProvisioningTransactionImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ProvisioningTransactionImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new provisioning transaction with the primary key. Does not add the
     * provisioning transaction to the database.
     *
     * @param provisioningTransactionIndex the primary key for the new provisioning
     *            transaction
     * @return the new provisioning transaction
     */
    @Override
    public ProvisioningTransaction create(long provisioningTransactionIndex)
    {
        ProvisioningTransaction provisioningTransaction = new ProvisioningTransactionImpl();
        provisioningTransaction.setNew(true);
        provisioningTransaction.setPrimaryKey(provisioningTransactionIndex);
        provisioningTransaction.setCompanyId(CompanyThreadLocal.getCompanyId());
        return provisioningTransaction;
    }


    /**
     * Removes the provisioning transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction that was removed
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    @Override
    public ProvisioningTransaction remove(long provisioningTransactionIndex) throws NoSuchProvisioningTransactionException
    {
        return remove((Serializable) provisioningTransactionIndex);
    }


    /**
     * Removes the provisioning transaction with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the provisioning transaction
     * @return the provisioning transaction that was removed
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    @Override
    public ProvisioningTransaction remove(Serializable primaryKey) throws NoSuchProvisioningTransactionException
    {
        Session session = null;
        try
        {
            session = openSession();
            ProvisioningTransaction provisioningTransaction = (ProvisioningTransaction) session.get(ProvisioningTransactionImpl.class, primaryKey);
            if (provisioningTransaction == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchProvisioningTransactionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(provisioningTransaction);
        }
        catch (NoSuchProvisioningTransactionException noSuchEntityException)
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
    protected ProvisioningTransaction removeImpl(ProvisioningTransaction provisioningTransaction)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(provisioningTransaction))
            {
                provisioningTransaction = (ProvisioningTransaction) session.get(ProvisioningTransactionImpl.class,
                        provisioningTransaction.getPrimaryKeyObj());
            }
            if (provisioningTransaction != null)
            {
                session.delete(provisioningTransaction);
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
        if (provisioningTransaction != null)
        {
            clearCache(provisioningTransaction);
        }
        return provisioningTransaction;
    }


    @Override
    public ProvisioningTransaction updateImpl(ProvisioningTransaction provisioningTransaction)
    {
        boolean isNew = provisioningTransaction.isNew();
        if (!(provisioningTransaction instanceof ProvisioningTransactionModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(provisioningTransaction.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(provisioningTransaction);
                throw new IllegalArgumentException("Implement ModelWrapper in provisioningTransaction proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom ProvisioningTransaction implementation " + provisioningTransaction.getClass());
        }
        ProvisioningTransactionModelImpl provisioningTransactionModelImpl = (ProvisioningTransactionModelImpl) provisioningTransaction;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(provisioningTransaction);
            }
            else
            {
                provisioningTransaction = (ProvisioningTransaction) session.merge(provisioningTransaction);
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
        dummyEntityCache.putResult(ProvisioningTransactionImpl.class, provisioningTransactionModelImpl, false, true);
        if (isNew)
        {
            provisioningTransaction.setNew(false);
        }
        provisioningTransaction.resetOriginalValues();
        return provisioningTransaction;
    }


    /**
     * Returns the provisioning transaction with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    @Override
    public ProvisioningTransaction findByPrimaryKey(Serializable primaryKey) throws NoSuchProvisioningTransactionException
    {
        ProvisioningTransaction provisioningTransaction = fetchByPrimaryKey(primaryKey);
        if (provisioningTransaction == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchProvisioningTransactionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return provisioningTransaction;
    }


    /**
     * Returns the provisioning transaction with the primary key or throws a
     * <code>NoSuchProvisioningTransactionException</code> if it could not be found.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction
     * @throws NoSuchProvisioningTransactionException if a provisioning transaction with
     *             the primary key could not be found
     */
    @Override
    public ProvisioningTransaction findByPrimaryKey(long provisioningTransactionIndex) throws NoSuchProvisioningTransactionException
    {
        return findByPrimaryKey((Serializable) provisioningTransactionIndex);
    }


    /**
     * Returns the provisioning transaction with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param provisioningTransactionIndex the primary key of the provisioning transaction
     * @return the provisioning transaction, or <code>null</code> if a provisioning
     *         transaction with the primary key could not be found
     */
    @Override
    public ProvisioningTransaction fetchByPrimaryKey(long provisioningTransactionIndex)
    {
        return fetchByPrimaryKey((Serializable) provisioningTransactionIndex);
    }


    /**
     * Returns all the provisioning transactions.
     *
     * @return the provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the provisioning transactions.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @return the range of provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the provisioning transactions.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findAll(int start, int end, OrderByComparator<ProvisioningTransaction> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the provisioning transactions.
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
     * <code>ProvisioningTransactionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of provisioning transactions
     * @param end the upper bound of the range of provisioning transactions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of provisioning transactions
     */
    @Override
    public List<ProvisioningTransaction> findAll(int start, int end, OrderByComparator<ProvisioningTransaction> orderByComparator,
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
        List<ProvisioningTransaction> list = null;
        if (useFinderCache)
        {
            list = (List<ProvisioningTransaction>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROVISIONINGTRANSACTION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROVISIONINGTRANSACTION;
                sql = sql.concat(ProvisioningTransactionModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ProvisioningTransaction>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the provisioning transactions from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ProvisioningTransaction provisioningTransaction : findAll())
        {
            remove(provisioningTransaction);
        }
    }


    /**
     * Returns the number of provisioning transactions.
     *
     * @return the number of provisioning transactions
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
                Query query = session.createQuery(_SQL_COUNT_PROVISIONINGTRANSACTION);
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
        return "provisioningTransactionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROVISIONINGTRANSACTION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ProvisioningTransactionModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the provisioning transaction persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new ProvisioningTransactionModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByBillIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByBillIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"billIndex", "companyId"}, true);
        _finderPathWithoutPaginationFindByBillIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByBillIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"billIndex", "companyId"}, true);
        _finderPathCountByBillIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBillIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"billIndex", "companyId"}, false);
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
        dummyEntityCache.removeCache(ProvisioningTransactionImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_PROVISIONINGTRANSACTION = "SELECT provisioningTransaction FROM ProvisioningTransaction provisioningTransaction";
    private static final String _SQL_SELECT_PROVISIONINGTRANSACTION_WHERE = "SELECT provisioningTransaction FROM ProvisioningTransaction provisioningTransaction WHERE ";
    private static final String _SQL_COUNT_PROVISIONINGTRANSACTION = "SELECT COUNT(provisioningTransaction) FROM ProvisioningTransaction provisioningTransaction";
    private static final String _SQL_COUNT_PROVISIONINGTRANSACTION_WHERE = "SELECT COUNT(provisioningTransaction) FROM ProvisioningTransaction provisioningTransaction WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "provisioningTransaction.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ProvisioningTransaction exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ProvisioningTransaction exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ProvisioningTransactionPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"operationName", "subscriberIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ProvisioningTransactionModelArgumentsResolver implements ArgumentsResolver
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
            ProvisioningTransactionModelImpl provisioningTransactionModelImpl = (ProvisioningTransactionModelImpl) baseModel;
            long columnBitmask = provisioningTransactionModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(provisioningTransactionModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= provisioningTransactionModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(provisioningTransactionModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ProvisioningTransactionImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ProvisioningTransactionTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ProvisioningTransactionModelImpl provisioningTransactionModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = provisioningTransactionModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = provisioningTransactionModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}