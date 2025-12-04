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
package com.alepo.se.crm.pc.service.persistence.impl;

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferLimitsException;
import com.alepo.se.crm.pc.model.CreditTransferLimits;
import com.alepo.se.crm.pc.model.CreditTransferLimitsTable;
import com.alepo.se.crm.pc.model.impl.CreditTransferLimitsImpl;
import com.alepo.se.crm.pc.model.impl.CreditTransferLimitsModelImpl;
import com.alepo.se.crm.pc.service.persistence.CreditTransferLimitsPersistence;
import com.alepo.se.crm.pc.service.persistence.impl.constants.productcatalogPersistenceConstants;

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

import java.util.Collections;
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
 * The persistence implementation for the credit transfer limits service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CreditTransferLimitsPersistence.class, BasePersistence.class})
public class CreditTransferLimitsPersistenceImpl extends BasePersistenceImpl<CreditTransferLimits> implements CreditTransferLimitsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CreditTransferLimitsUtil</code> to access the credit transfer limits
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CreditTransferLimitsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCreditTransferPolicyIndex;
    private FinderPath _finderPathWithoutPaginationFindByCreditTransferPolicyIndex;
    private FinderPath _finderPathCountByCreditTransferPolicyIndex;


    /**
     * Returns all the credit transfer limitses where creditTransferPolicyIndex = &#63;
     * and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @return the matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId)
    {
        return findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the credit transfer limitses where creditTransferPolicyIndex
     * = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end)
    {
        return findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId, int start, int end,
            OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByCreditTransferPolicyIndex;
                finderArgs = new Object[]{creditTransferPolicyIndex, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByCreditTransferPolicyIndex;
            finderArgs = new Object[]{creditTransferPolicyIndex, companyId, start, end, orderByComparator};
        }
        List<CreditTransferLimits> list = null;
        if (useFinderCache)
        {
            list = (List<CreditTransferLimits>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CreditTransferLimits creditTransferLimits : list)
                {
                    if (!Objects.equals(creditTransferPolicyIndex, creditTransferLimits.getCreditTransferPolicyIndex())
                            || (companyId != creditTransferLimits.getCompanyId()))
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
            sb.append(_SQL_SELECT_CREDITTRANSFERLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_CREDITTRANSFERPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CreditTransferLimitsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(creditTransferPolicyIndex.longValue());
                queryPos.add(companyId);
                list = (List<CreditTransferLimits>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    @Override
    public CreditTransferLimits findByCreditTransferPolicyIndex_First(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = fetchByCreditTransferPolicyIndex_First(creditTransferPolicyIndex, companyId, orderByComparator);
        if (creditTransferLimits != null)
        {
            return creditTransferLimits;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("creditTransferPolicyIndex=");
        sb.append(creditTransferPolicyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCreditTransferLimitsException(sb.toString());
    }


    /**
     * Returns the first credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    @Override
    public CreditTransferLimits fetchByCreditTransferPolicyIndex_First(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        List<CreditTransferLimits> list = findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    @Override
    public CreditTransferLimits findByCreditTransferPolicyIndex_Last(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = fetchByCreditTransferPolicyIndex_Last(creditTransferPolicyIndex, companyId, orderByComparator);
        if (creditTransferLimits != null)
        {
            return creditTransferLimits;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("creditTransferPolicyIndex=");
        sb.append(creditTransferPolicyIndex);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCreditTransferLimitsException(sb.toString());
    }


    /**
     * Returns the last credit transfer limits in the ordered set where
     * creditTransferPolicyIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    @Override
    public CreditTransferLimits fetchByCreditTransferPolicyIndex_Last(Long creditTransferPolicyIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        int count = countByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId);
        if (count == 0)
        {
            return null;
        }
        List<CreditTransferLimits> list = findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the credit transfer limitses before and after the current credit transfer
     * limits in the ordered set where creditTransferPolicyIndex = &#63; and companyId =
     * &#63;.
     *
     * @param creditTransferLimitIndex the primary key of the current credit transfer
     *            limits
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferLimits[] findByCreditTransferPolicyIndex_PrevAndNext(long creditTransferLimitIndex, Long creditTransferPolicyIndex,
            long companyId, OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = findByPrimaryKey(creditTransferLimitIndex);
        Session session = null;
        try
        {
            session = openSession();
            CreditTransferLimits[] array = new CreditTransferLimitsImpl[3];
            array[0] = getByCreditTransferPolicyIndex_PrevAndNext(session, creditTransferLimits, creditTransferPolicyIndex, companyId,
                    orderByComparator, true);
            array[1] = creditTransferLimits;
            array[2] = getByCreditTransferPolicyIndex_PrevAndNext(session, creditTransferLimits, creditTransferPolicyIndex, companyId,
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


    protected CreditTransferLimits getByCreditTransferPolicyIndex_PrevAndNext(Session session, CreditTransferLimits creditTransferLimits,
            Long creditTransferPolicyIndex, long companyId, OrderByComparator<CreditTransferLimits> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CREDITTRANSFERLIMITS_WHERE);
        sb.append(_FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_CREDITTRANSFERPOLICYINDEX_2);
        sb.append(_FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_COMPANYID_2);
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
            sb.append(CreditTransferLimitsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(creditTransferPolicyIndex.longValue());
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(creditTransferLimits))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CreditTransferLimits> list = query.list();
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
     * Removes all the credit transfer limitses where creditTransferPolicyIndex = &#63;
     * and companyId = &#63; from the database.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     */
    @Override
    public void removeByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId)
    {
        for (CreditTransferLimits creditTransferLimits : findByCreditTransferPolicyIndex(creditTransferPolicyIndex, companyId, QueryUtil.ALL_POS,
                QueryUtil.ALL_POS, null))
        {
            remove(creditTransferLimits);
        }
    }


    /**
     * Returns the number of credit transfer limitses where creditTransferPolicyIndex =
     * &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    @Override
    public int countByCreditTransferPolicyIndex(Long creditTransferPolicyIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByCreditTransferPolicyIndex;
        Object[] finderArgs = new Object[]{creditTransferPolicyIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CREDITTRANSFERLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_CREDITTRANSFERPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(creditTransferPolicyIndex.longValue());
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_CREDITTRANSFERPOLICYINDEX_2 = "creditTransferLimits.creditTransferPolicyIndex = ? AND ";
    private static final String _FINDER_COLUMN_CREDITTRANSFERPOLICYINDEX_COMPANYID_2 = "creditTransferLimits.companyId = ?";
    private FinderPath _finderPathFetchByPolicyLimitypeAndBank;
    private FinderPath _finderPathCountByPolicyLimitypeAndBank;


    /**
     * Returns the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; or throws a
     * <code>NoSuchCreditTransferLimitsException</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    @Override
    public CreditTransferLimits findByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
            throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = fetchByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId);
        if (creditTransferLimits == null)
        {
            StringBundler sb = new StringBundler(10);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("creditTransferPolicyIndex=");
            sb.append(creditTransferPolicyIndex);
            sb.append(", limitType=");
            sb.append(limitType);
            sb.append(", bankTypeIndex=");
            sb.append(bankTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchCreditTransferLimitsException(sb.toString());
        }
        return creditTransferLimits;
    }


    /**
     * Returns the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching credit transfer limits, or <code>null</code> if a matching
     *         credit transfer limits could not be found
     */
    @Override
    public CreditTransferLimits fetchByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
    {
        return fetchByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId, true);
    }


    /**
     * Returns the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching credit transfer limits, or <code>null</code> if a matching
     *         credit transfer limits could not be found
     */
    @Override
    public CreditTransferLimits fetchByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId,
            boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{creditTransferPolicyIndex, limitType, bankTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByPolicyLimitypeAndBank, finderArgs);
        }
        if (result instanceof CreditTransferLimits)
        {
            CreditTransferLimits creditTransferLimits = (CreditTransferLimits) result;
            if (!Objects.equals(creditTransferPolicyIndex, creditTransferLimits.getCreditTransferPolicyIndex())
                    || !Objects.equals(limitType, creditTransferLimits.getLimitType())
                    || !Objects.equals(bankTypeIndex, creditTransferLimits.getBankTypeIndex()) || (companyId != creditTransferLimits.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_SQL_SELECT_CREDITTRANSFERLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_CREDITTRANSFERPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_LIMITTYPE_2);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(creditTransferPolicyIndex.longValue());
                queryPos.add(limitType.intValue());
                queryPos.add(bankTypeIndex.longValue());
                queryPos.add(companyId);
                List<CreditTransferLimits> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByPolicyLimitypeAndBank, finderArgs, list);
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
                                finderArgs = new Object[]{creditTransferPolicyIndex, limitType, bankTypeIndex, companyId};
                            }
                            _log.warn(
                                    "CreditTransferLimitsPersistenceImpl.fetchByPolicyLimitypeAndBank(Long, Integer, Long, long, boolean) with parameters ("
                                            + StringUtil.merge(finderArgs)
                                            + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    CreditTransferLimits creditTransferLimits = list.get(0);
                    result = creditTransferLimits;
                    cacheResult(creditTransferLimits);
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
            return (CreditTransferLimits) result;
        }
    }


    /**
     * Removes the credit transfer limits where creditTransferPolicyIndex = &#63; and
     * limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the credit transfer limits that was removed
     */
    @Override
    public CreditTransferLimits removeByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
            throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = findByPolicyLimitypeAndBank(creditTransferPolicyIndex, limitType, bankTypeIndex, companyId);
        return remove(creditTransferLimits);
    }


    /**
     * Returns the number of credit transfer limitses where creditTransferPolicyIndex =
     * &#63; and limitType = &#63; and bankTypeIndex = &#63; and companyId = &#63;.
     *
     * @param creditTransferPolicyIndex the credit transfer policy index
     * @param limitType the limit type
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    @Override
    public int countByPolicyLimitypeAndBank(Long creditTransferPolicyIndex, Integer limitType, Long bankTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByPolicyLimitypeAndBank;
        Object[] finderArgs = new Object[]{creditTransferPolicyIndex, limitType, bankTypeIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_COUNT_CREDITTRANSFERLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_CREDITTRANSFERPOLICYINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_LIMITTYPE_2);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_POLICYLIMITYPEANDBANK_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(creditTransferPolicyIndex.longValue());
                queryPos.add(limitType.intValue());
                queryPos.add(bankTypeIndex.longValue());
                queryPos.add(companyId);
                count = (Long) query.uniqueResult();
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_POLICYLIMITYPEANDBANK_CREDITTRANSFERPOLICYINDEX_2 = "creditTransferLimits.creditTransferPolicyIndex = ? AND ";
    private static final String _FINDER_COLUMN_POLICYLIMITYPEANDBANK_LIMITTYPE_2 = "creditTransferLimits.limitType = ? AND ";
    private static final String _FINDER_COLUMN_POLICYLIMITYPEANDBANK_BANKTYPEINDEX_2 = "creditTransferLimits.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_POLICYLIMITYPEANDBANK_COMPANYID_2 = "creditTransferLimits.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the credit transfer limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the credit transfer limitses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where companyId =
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
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses where companyId =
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
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findByCompanyId(long companyId, int start, int end, OrderByComparator<CreditTransferLimits> orderByComparator,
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
        List<CreditTransferLimits> list = null;
        if (useFinderCache)
        {
            list = (List<CreditTransferLimits>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CreditTransferLimits creditTransferLimits : list)
                {
                    if (companyId != creditTransferLimits.getCompanyId())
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
            sb.append(_SQL_SELECT_CREDITTRANSFERLIMITS_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CreditTransferLimitsModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CreditTransferLimits>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Returns the first credit transfer limits in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    @Override
    public CreditTransferLimits findByCompanyId_First(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
            throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = fetchByCompanyId_First(companyId, orderByComparator);
        if (creditTransferLimits != null)
        {
            return creditTransferLimits;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCreditTransferLimitsException(sb.toString());
    }


    /**
     * Returns the first credit transfer limits in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    @Override
    public CreditTransferLimits fetchByCompanyId_First(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        List<CreditTransferLimits> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last credit transfer limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a matching credit transfer limits
     *             could not be found
     */
    @Override
    public CreditTransferLimits findByCompanyId_Last(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
            throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = fetchByCompanyId_Last(companyId, orderByComparator);
        if (creditTransferLimits != null)
        {
            return creditTransferLimits;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCreditTransferLimitsException(sb.toString());
    }


    /**
     * Returns the last credit transfer limits in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching credit transfer limits, or <code>null</code> if a
     *         matching credit transfer limits could not be found
     */
    @Override
    public CreditTransferLimits fetchByCompanyId_Last(long companyId, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CreditTransferLimits> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the credit transfer limitses before and after the current credit transfer
     * limits in the ordered set where companyId = &#63;.
     *
     * @param creditTransferLimitIndex the primary key of the current credit transfer
     *            limits
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferLimits[] findByCompanyId_PrevAndNext(long creditTransferLimitIndex, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator) throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = findByPrimaryKey(creditTransferLimitIndex);
        Session session = null;
        try
        {
            session = openSession();
            CreditTransferLimits[] array = new CreditTransferLimitsImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, creditTransferLimits, companyId, orderByComparator, true);
            array[1] = creditTransferLimits;
            array[2] = getByCompanyId_PrevAndNext(session, creditTransferLimits, companyId, orderByComparator, false);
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


    protected CreditTransferLimits getByCompanyId_PrevAndNext(Session session, CreditTransferLimits creditTransferLimits, long companyId,
            OrderByComparator<CreditTransferLimits> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CREDITTRANSFERLIMITS_WHERE);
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
            sb.append(CreditTransferLimitsModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(creditTransferLimits))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CreditTransferLimits> list = query.list();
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
     * Removes all the credit transfer limitses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CreditTransferLimits creditTransferLimits : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(creditTransferLimits);
        }
    }


    /**
     * Returns the number of credit transfer limitses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching credit transfer limitses
     */
    @Override
    public int countByCompanyId(long companyId)
    {
        FinderPath finderPath = _finderPathCountByCompanyId;
        Object[] finderArgs = new Object[]{companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(2);
            sb.append(_SQL_COUNT_CREDITTRANSFERLIMITS_WHERE);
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
                finderCache.putResult(finderPath, finderArgs, count);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "creditTransferLimits.companyId = ?";


    public CreditTransferLimitsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("creditTransferLimitIndex", "CREDITTRANSFERLIMITINDEX");
        dbColumnNames.put("creditTransferPolicyIndex", "CREDITTRANSFERPOLICYINDEX");
        dbColumnNames.put("bankTypeIndex", "BANKTYPEINDEX");
        dbColumnNames.put("limitType", "LIMITTYPE");
        dbColumnNames.put("minTransactionValue", "MINIMUMTRANSACTIONVALUE");
        dbColumnNames.put("maxTransactionValue", "MAXIMUMTRANSACTIONVALUE");
        dbColumnNames.put("offerId", "OFFERID");
        dbColumnNames.put("customField1", "CUSTOMFIELD1");
        dbColumnNames.put("customField2", "CUSTOMFIELD2");
        dbColumnNames.put("customField3", "CUSTOMFIELD3");
        dbColumnNames.put("customField4", "CUSTOMFIELD4");
        dbColumnNames.put("customField5", "CUSTOMFIELD5");
        dbColumnNames.put("customNumField1", "CUSTOMNUMFIELD1");
        dbColumnNames.put("customNumField2", "CUSTOMNUMFIELD2");
        dbColumnNames.put("customNumField3", "CUSTOMNUMFIELD3");
        dbColumnNames.put("customNumField4", "CUSTOMNUMFIELD4");
        dbColumnNames.put("customNumField5", "CUSTOMNUMFIELD5");
        dbColumnNames.put("customDate1", "CUSTOMDATE1");
        dbColumnNames.put("customDate2", "CUSTOMDATE2");
        dbColumnNames.put("customDate3", "CUSTOMDATE3");
        dbColumnNames.put("customDate4", "CUSTOMDATE4");
        dbColumnNames.put("customDate5", "CUSTOMDATE5");
        setDBColumnNames(dbColumnNames);
        setModelClass(CreditTransferLimits.class);
        setModelImplClass(CreditTransferLimitsImpl.class);
        setModelPKClass(long.class);
        setTable(CreditTransferLimitsTable.INSTANCE);
    }


    /**
     * Caches the credit transfer limits in the entity cache if it is enabled.
     *
     * @param creditTransferLimits the credit transfer limits
     */
    @Override
    public void cacheResult(CreditTransferLimits creditTransferLimits)
    {
        entityCache.putResult(CreditTransferLimitsImpl.class, creditTransferLimits.getPrimaryKey(), creditTransferLimits);
        finderCache.putResult(
                _finderPathFetchByPolicyLimitypeAndBank, new Object[]{creditTransferLimits.getCreditTransferPolicyIndex(),
                        creditTransferLimits.getLimitType(), creditTransferLimits.getBankTypeIndex(), creditTransferLimits.getCompanyId()},
                creditTransferLimits);
    }


    /**
     * Caches the credit transfer limitses in the entity cache if it is enabled.
     *
     * @param creditTransferLimitses the credit transfer limitses
     */
    @Override
    public void cacheResult(List<CreditTransferLimits> creditTransferLimitses)
    {
        for (CreditTransferLimits creditTransferLimits : creditTransferLimitses)
        {
            if (entityCache.getResult(CreditTransferLimitsImpl.class, creditTransferLimits.getPrimaryKey()) == null)
            {
                cacheResult(creditTransferLimits);
            }
        }
    }


    /**
     * Clears the cache for all credit transfer limitses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(CreditTransferLimitsImpl.class);
        finderCache.clearCache(CreditTransferLimitsImpl.class);
    }


    /**
     * Clears the cache for the credit transfer limits.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CreditTransferLimits creditTransferLimits)
    {
        entityCache.removeResult(CreditTransferLimitsImpl.class, creditTransferLimits);
    }


    @Override
    public void clearCache(List<CreditTransferLimits> creditTransferLimitses)
    {
        for (CreditTransferLimits creditTransferLimits : creditTransferLimitses)
        {
            entityCache.removeResult(CreditTransferLimitsImpl.class, creditTransferLimits);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(CreditTransferLimitsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(CreditTransferLimitsImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(CreditTransferLimitsModelImpl creditTransferLimitsModelImpl)
    {
        Object[] args = new Object[]{creditTransferLimitsModelImpl.getCreditTransferPolicyIndex(), creditTransferLimitsModelImpl.getLimitType(),
                creditTransferLimitsModelImpl.getBankTypeIndex(), creditTransferLimitsModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByPolicyLimitypeAndBank, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByPolicyLimitypeAndBank, args, creditTransferLimitsModelImpl);
    }


    /**
     * Creates a new credit transfer limits with the primary key. Does not add the credit
     * transfer limits to the database.
     *
     * @param creditTransferLimitIndex the primary key for the new credit transfer limits
     * @return the new credit transfer limits
     */
    @Override
    public CreditTransferLimits create(long creditTransferLimitIndex)
    {
        CreditTransferLimits creditTransferLimits = new CreditTransferLimitsImpl();
        creditTransferLimits.setNew(true);
        creditTransferLimits.setPrimaryKey(creditTransferLimitIndex);
        creditTransferLimits.setCompanyId(CompanyThreadLocal.getCompanyId());
        return creditTransferLimits;
    }


    /**
     * Removes the credit transfer limits with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits that was removed
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferLimits remove(long creditTransferLimitIndex) throws NoSuchCreditTransferLimitsException
    {
        return remove((Serializable) creditTransferLimitIndex);
    }


    /**
     * Removes the credit transfer limits with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the credit transfer limits
     * @return the credit transfer limits that was removed
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferLimits remove(Serializable primaryKey) throws NoSuchCreditTransferLimitsException
    {
        Session session = null;
        try
        {
            session = openSession();
            CreditTransferLimits creditTransferLimits = (CreditTransferLimits) session.get(CreditTransferLimitsImpl.class, primaryKey);
            if (creditTransferLimits == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCreditTransferLimitsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(creditTransferLimits);
        }
        catch (NoSuchCreditTransferLimitsException noSuchEntityException)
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
    protected CreditTransferLimits removeImpl(CreditTransferLimits creditTransferLimits)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(creditTransferLimits))
            {
                creditTransferLimits = (CreditTransferLimits) session.get(CreditTransferLimitsImpl.class, creditTransferLimits.getPrimaryKeyObj());
            }
            if (creditTransferLimits != null)
            {
                session.delete(creditTransferLimits);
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
        if (creditTransferLimits != null)
        {
            clearCache(creditTransferLimits);
        }
        return creditTransferLimits;
    }


    @Override
    public CreditTransferLimits updateImpl(CreditTransferLimits creditTransferLimits)
    {
        boolean isNew = creditTransferLimits.isNew();
        if (!(creditTransferLimits instanceof CreditTransferLimitsModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(creditTransferLimits.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(creditTransferLimits);
                throw new IllegalArgumentException("Implement ModelWrapper in creditTransferLimits proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom CreditTransferLimits implementation " + creditTransferLimits.getClass());
        }
        CreditTransferLimitsModelImpl creditTransferLimitsModelImpl = (CreditTransferLimitsModelImpl) creditTransferLimits;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(creditTransferLimits);
            }
            else
            {
                creditTransferLimits = (CreditTransferLimits) session.merge(creditTransferLimits);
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
        entityCache.putResult(CreditTransferLimitsImpl.class, creditTransferLimitsModelImpl, false, true);
        cacheUniqueFindersCache(creditTransferLimitsModelImpl);
        if (isNew)
        {
            creditTransferLimits.setNew(false);
        }
        creditTransferLimits.resetOriginalValues();
        return creditTransferLimits;
    }


    /**
     * Returns the credit transfer limits with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the credit transfer limits
     * @return the credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferLimits findByPrimaryKey(Serializable primaryKey) throws NoSuchCreditTransferLimitsException
    {
        CreditTransferLimits creditTransferLimits = fetchByPrimaryKey(primaryKey);
        if (creditTransferLimits == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCreditTransferLimitsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return creditTransferLimits;
    }


    /**
     * Returns the credit transfer limits with the primary key or throws a
     * <code>NoSuchCreditTransferLimitsException</code> if it could not be found.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits
     * @throws NoSuchCreditTransferLimitsException if a credit transfer limits with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferLimits findByPrimaryKey(long creditTransferLimitIndex) throws NoSuchCreditTransferLimitsException
    {
        return findByPrimaryKey((Serializable) creditTransferLimitIndex);
    }


    /**
     * Returns the credit transfer limits with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param creditTransferLimitIndex the primary key of the credit transfer limits
     * @return the credit transfer limits, or <code>null</code> if a credit transfer
     *         limits with the primary key could not be found
     */
    @Override
    public CreditTransferLimits fetchByPrimaryKey(long creditTransferLimitIndex)
    {
        return fetchByPrimaryKey((Serializable) creditTransferLimitIndex);
    }


    /**
     * Returns all the credit transfer limitses.
     *
     * @return the credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @return the range of credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findAll(int start, int end, OrderByComparator<CreditTransferLimits> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the credit transfer limitses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferLimitsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer limitses
     * @param end the upper bound of the range of credit transfer limitses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit transfer limitses
     */
    @Override
    public List<CreditTransferLimits> findAll(int start, int end, OrderByComparator<CreditTransferLimits> orderByComparator, boolean useFinderCache)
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
        List<CreditTransferLimits> list = null;
        if (useFinderCache)
        {
            list = (List<CreditTransferLimits>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CREDITTRANSFERLIMITS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CREDITTRANSFERLIMITS;
                sql = sql.concat(CreditTransferLimitsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CreditTransferLimits>) QueryUtil.list(query, getDialect(), start, end);
                cacheResult(list);
                if (useFinderCache)
                {
                    finderCache.putResult(finderPath, finderArgs, list);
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
     * Removes all the credit transfer limitses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CreditTransferLimits creditTransferLimits : findAll())
        {
            remove(creditTransferLimits);
        }
    }


    /**
     * Returns the number of credit transfer limitses.
     *
     * @return the number of credit transfer limitses
     */
    @Override
    public int countAll()
    {
        Long count = (Long) finderCache.getResult(_finderPathCountAll, FINDER_ARGS_EMPTY);
        if (count == null)
        {
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(_SQL_COUNT_CREDITTRANSFERLIMITS);
                count = (Long) query.uniqueResult();
                finderCache.putResult(_finderPathCountAll, FINDER_ARGS_EMPTY, count);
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
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "CREDITTRANSFERLIMITINDEX";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CREDITTRANSFERLIMITS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CreditTransferLimitsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the credit transfer limits persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CreditTransferLimitsModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathWithPaginationFindByCreditTransferPolicyIndex = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByCreditTransferPolicyIndex", new String[]{Long.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"CREDITTRANSFERPOLICYINDEX", "companyId"}, true);
        _finderPathWithoutPaginationFindByCreditTransferPolicyIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "findByCreditTransferPolicyIndex", new String[]{Long.class.getName(), Long.class.getName()},
                new String[]{"CREDITTRANSFERPOLICYINDEX", "companyId"}, true);
        _finderPathCountByCreditTransferPolicyIndex = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCreditTransferPolicyIndex",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"CREDITTRANSFERPOLICYINDEX", "companyId"}, false);
        _finderPathFetchByPolicyLimitypeAndBank = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByPolicyLimitypeAndBank",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"CREDITTRANSFERPOLICYINDEX", "LIMITTYPE", "BANKTYPEINDEX", "companyId"}, true);
        _finderPathCountByPolicyLimitypeAndBank = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByPolicyLimitypeAndBank",
                new String[]{Long.class.getName(), Integer.class.getName(), Long.class.getName(), Long.class.getName()},
                new String[]{"CREDITTRANSFERPOLICYINDEX", "LIMITTYPE", "BANKTYPEINDEX", "companyId"}, false);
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
        entityCache.removeCache(CreditTransferLimitsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = productcatalogPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_CREDITTRANSFERLIMITS = "SELECT creditTransferLimits FROM CreditTransferLimits creditTransferLimits";
    private static final String _SQL_SELECT_CREDITTRANSFERLIMITS_WHERE = "SELECT creditTransferLimits FROM CreditTransferLimits creditTransferLimits WHERE ";
    private static final String _SQL_COUNT_CREDITTRANSFERLIMITS = "SELECT COUNT(creditTransferLimits) FROM CreditTransferLimits creditTransferLimits";
    private static final String _SQL_COUNT_CREDITTRANSFERLIMITS_WHERE = "SELECT COUNT(creditTransferLimits) FROM CreditTransferLimits creditTransferLimits WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "creditTransferLimits.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CreditTransferLimits exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CreditTransferLimits exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CreditTransferLimitsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"creditTransferLimitIndex", "creditTransferPolicyIndex",
            "bankTypeIndex", "limitType", "minTransactionValue", "maxTransactionValue", "offerId", "customField1", "customField2", "customField3",
            "customField4", "customField5", "customNumField1", "customNumField2", "customNumField3", "customNumField4", "customNumField5",
            "customDate1", "customDate2", "customDate3", "customDate4", "customDate5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CreditTransferLimitsModelArgumentsResolver implements ArgumentsResolver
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
            CreditTransferLimitsModelImpl creditTransferLimitsModelImpl = (CreditTransferLimitsModelImpl) baseModel;
            long columnBitmask = creditTransferLimitsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(creditTransferLimitsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= creditTransferLimitsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(creditTransferLimitsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CreditTransferLimitsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CreditTransferLimitsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CreditTransferLimitsModelImpl creditTransferLimitsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = creditTransferLimitsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = creditTransferLimitsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}