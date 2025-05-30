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

import com.alepo.se.crm.billing.exception.NoSuchCashRegisterAuditException;
import com.alepo.se.crm.billing.model.CashRegisterAudit;
import com.alepo.se.crm.billing.model.CashRegisterAuditTable;
import com.alepo.se.crm.billing.model.impl.CashRegisterAuditImpl;
import com.alepo.se.crm.billing.model.impl.CashRegisterAuditModelImpl;
import com.alepo.se.crm.billing.service.persistence.CashRegisterAuditPersistence;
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
import com.liferay.portal.kernel.util.StringUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Collections;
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
 * The persistence implementation for the cash register audit service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CashRegisterAuditPersistence.class, BasePersistence.class})
public class CashRegisterAuditPersistenceImpl extends BasePersistenceImpl<CashRegisterAudit> implements CashRegisterAuditPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CashRegisterAuditUtil</code> to access the cash register audit persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CashRegisterAuditImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByCashRegisterAudit;
    private FinderPath _finderPathCountByCashRegisterAudit;


    /**
     * Returns the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; or throws a <code>NoSuchCashRegisterAuditException</code> if it
     * could not be found.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the matching cash register audit
     * @throws NoSuchCashRegisterAuditException if a matching cash register audit could
     *             not be found
     */
    @Override
    public CashRegisterAudit findByCashRegisterAudit(String cashRegisterId, int status, long companyId) throws NoSuchCashRegisterAuditException
    {
        CashRegisterAudit cashRegisterAudit = fetchByCashRegisterAudit(cashRegisterId, status, companyId);
        if (cashRegisterAudit == null)
        {
            StringBundler sb = new StringBundler(8);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("cashRegisterId=");
            sb.append(cashRegisterId);
            sb.append(", status=");
            sb.append(status);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchCashRegisterAuditException(sb.toString());
        }
        return cashRegisterAudit;
    }


    /**
     * Returns the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found. Uses the
     * finder cache.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the matching cash register audit, or <code>null</code> if a matching cash
     *         register audit could not be found
     */
    @Override
    public CashRegisterAudit fetchByCashRegisterAudit(String cashRegisterId, int status, long companyId)
    {
        return fetchByCashRegisterAudit(cashRegisterId, status, companyId, true);
    }


    /**
     * Returns the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; or returns <code>null</code> if it could not be found, optionally
     * using the finder cache.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching cash register audit, or <code>null</code> if a matching cash
     *         register audit could not be found
     */
    @Override
    public CashRegisterAudit fetchByCashRegisterAudit(String cashRegisterId, int status, long companyId, boolean useFinderCache)
    {
        cashRegisterId = Objects.toString(cashRegisterId, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{cashRegisterId, status, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = dummyFinderCache.getResult(_finderPathFetchByCashRegisterAudit, finderArgs);
        }
        if (result instanceof CashRegisterAudit)
        {
            CashRegisterAudit cashRegisterAudit = (CashRegisterAudit) result;
            if (!Objects.equals(cashRegisterId, cashRegisterAudit.getCashRegisterId()) || (status != cashRegisterAudit.getStatus())
                    || (companyId != cashRegisterAudit.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(5);
            sb.append(_SQL_SELECT_CASHREGISTERAUDIT_WHERE);
            boolean bindCashRegisterId = false;
            if (cashRegisterId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_CASHREGISTERID_3);
            }
            else
            {
                bindCashRegisterId = true;
                sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_CASHREGISTERID_2);
            }
            sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_STATUS_2);
            sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCashRegisterId)
                {
                    queryPos.add(cashRegisterId);
                }
                queryPos.add(status);
                queryPos.add(companyId);
                List<CashRegisterAudit> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        dummyFinderCache.putResult(_finderPathFetchByCashRegisterAudit, finderArgs, list);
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
                                finderArgs = new Object[]{cashRegisterId, status, companyId};
                            }
                            _log.warn("CashRegisterAuditPersistenceImpl.fetchByCashRegisterAudit(String, int, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    CashRegisterAudit cashRegisterAudit = list.get(0);
                    result = cashRegisterAudit;
                    cacheResult(cashRegisterAudit);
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
            return (CashRegisterAudit) result;
        }
    }


    /**
     * Removes the cash register audit where cashRegisterId = &#63; and status = &#63; and
     * companyId = &#63; from the database.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the cash register audit that was removed
     */
    @Override
    public CashRegisterAudit removeByCashRegisterAudit(String cashRegisterId, int status, long companyId) throws NoSuchCashRegisterAuditException
    {
        CashRegisterAudit cashRegisterAudit = findByCashRegisterAudit(cashRegisterId, status, companyId);
        return remove(cashRegisterAudit);
    }


    /**
     * Returns the number of cash register audits where cashRegisterId = &#63; and status
     * = &#63; and companyId = &#63;.
     *
     * @param cashRegisterId the cash register ID
     * @param status the status
     * @param companyId the company ID
     * @return the number of matching cash register audits
     */
    @Override
    public int countByCashRegisterAudit(String cashRegisterId, int status, long companyId)
    {
        cashRegisterId = Objects.toString(cashRegisterId, "");
        FinderPath finderPath = _finderPathCountByCashRegisterAudit;
        Object[] finderArgs = new Object[]{cashRegisterId, status, companyId};
        Long count = (Long) dummyFinderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_COUNT_CASHREGISTERAUDIT_WHERE);
            boolean bindCashRegisterId = false;
            if (cashRegisterId.isEmpty())
            {
                sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_CASHREGISTERID_3);
            }
            else
            {
                bindCashRegisterId = true;
                sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_CASHREGISTERID_2);
            }
            sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_STATUS_2);
            sb.append(_FINDER_COLUMN_CASHREGISTERAUDIT_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindCashRegisterId)
                {
                    queryPos.add(cashRegisterId);
                }
                queryPos.add(status);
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

    private static final String _FINDER_COLUMN_CASHREGISTERAUDIT_CASHREGISTERID_2 = "cashRegisterAudit.cashRegisterId = ? AND ";
    private static final String _FINDER_COLUMN_CASHREGISTERAUDIT_CASHREGISTERID_3 = "(cashRegisterAudit.cashRegisterId IS NULL OR cashRegisterAudit.cashRegisterId = '') AND ";
    private static final String _FINDER_COLUMN_CASHREGISTERAUDIT_STATUS_2 = "cashRegisterAudit.status = ? AND ";
    private static final String _FINDER_COLUMN_CASHREGISTERAUDIT_COMPANYID_2 = "cashRegisterAudit.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the cash register audits where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching cash register audits
     */
    @Override
    public List<CashRegisterAudit> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the cash register audits where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @return the range of matching cash register audits
     */
    @Override
    public List<CashRegisterAudit> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the cash register audits where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching cash register audits
     */
    @Override
    public List<CashRegisterAudit> findByCompanyId(long companyId, int start, int end, OrderByComparator<CashRegisterAudit> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the cash register audits where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching cash register audits
     */
    @Override
    public List<CashRegisterAudit> findByCompanyId(long companyId, int start, int end, OrderByComparator<CashRegisterAudit> orderByComparator,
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
        List<CashRegisterAudit> list = null;
        if (useFinderCache)
        {
            list = (List<CashRegisterAudit>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CashRegisterAudit cashRegisterAudit : list)
                {
                    if (companyId != cashRegisterAudit.getCompanyId())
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
            sb.append(_SQL_SELECT_CASHREGISTERAUDIT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CashRegisterAuditModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CashRegisterAudit>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register audit
     * @throws NoSuchCashRegisterAuditException if a matching cash register audit could
     *             not be found
     */
    @Override
    public CashRegisterAudit findByCompanyId_First(long companyId, OrderByComparator<CashRegisterAudit> orderByComparator)
            throws NoSuchCashRegisterAuditException
    {
        CashRegisterAudit cashRegisterAudit = fetchByCompanyId_First(companyId, orderByComparator);
        if (cashRegisterAudit != null)
        {
            return cashRegisterAudit;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCashRegisterAuditException(sb.toString());
    }


    /**
     * Returns the first cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching cash register audit, or <code>null</code> if a matching
     *         cash register audit could not be found
     */
    @Override
    public CashRegisterAudit fetchByCompanyId_First(long companyId, OrderByComparator<CashRegisterAudit> orderByComparator)
    {
        List<CashRegisterAudit> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register audit
     * @throws NoSuchCashRegisterAuditException if a matching cash register audit could
     *             not be found
     */
    @Override
    public CashRegisterAudit findByCompanyId_Last(long companyId, OrderByComparator<CashRegisterAudit> orderByComparator)
            throws NoSuchCashRegisterAuditException
    {
        CashRegisterAudit cashRegisterAudit = fetchByCompanyId_Last(companyId, orderByComparator);
        if (cashRegisterAudit != null)
        {
            return cashRegisterAudit;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCashRegisterAuditException(sb.toString());
    }


    /**
     * Returns the last cash register audit in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching cash register audit, or <code>null</code> if a matching
     *         cash register audit could not be found
     */
    @Override
    public CashRegisterAudit fetchByCompanyId_Last(long companyId, OrderByComparator<CashRegisterAudit> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CashRegisterAudit> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the cash register audits before and after the current cash register audit
     * in the ordered set where companyId = &#63;.
     *
     * @param auditIndex the primary key of the current cash register audit
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next cash register audit
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    @Override
    public CashRegisterAudit[] findByCompanyId_PrevAndNext(long auditIndex, long companyId, OrderByComparator<CashRegisterAudit> orderByComparator)
            throws NoSuchCashRegisterAuditException
    {
        CashRegisterAudit cashRegisterAudit = findByPrimaryKey(auditIndex);
        Session session = null;
        try
        {
            session = openSession();
            CashRegisterAudit[] array = new CashRegisterAuditImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, cashRegisterAudit, companyId, orderByComparator, true);
            array[1] = cashRegisterAudit;
            array[2] = getByCompanyId_PrevAndNext(session, cashRegisterAudit, companyId, orderByComparator, false);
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


    protected CashRegisterAudit getByCompanyId_PrevAndNext(Session session, CashRegisterAudit cashRegisterAudit, long companyId,
            OrderByComparator<CashRegisterAudit> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CASHREGISTERAUDIT_WHERE);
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
            sb.append(CashRegisterAuditModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(cashRegisterAudit))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CashRegisterAudit> list = query.list();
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
     * Removes all the cash register audits where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CashRegisterAudit cashRegisterAudit : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(cashRegisterAudit);
        }
    }


    /**
     * Returns the number of cash register audits where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching cash register audits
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
            sb.append(_SQL_COUNT_CASHREGISTERAUDIT_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "cashRegisterAudit.companyId = ?";


    public CashRegisterAuditPersistenceImpl()
    {
        setModelClass(CashRegisterAudit.class);
        setModelImplClass(CashRegisterAuditImpl.class);
        setModelPKClass(long.class);
        setTable(CashRegisterAuditTable.INSTANCE);
    }


    /**
     * Caches the cash register audit in the entity cache if it is enabled.
     *
     * @param cashRegisterAudit the cash register audit
     */
    @Override
    public void cacheResult(CashRegisterAudit cashRegisterAudit)
    {
        dummyEntityCache.putResult(CashRegisterAuditImpl.class, cashRegisterAudit.getPrimaryKey(), cashRegisterAudit);
        dummyFinderCache.putResult(_finderPathFetchByCashRegisterAudit,
                new Object[]{cashRegisterAudit.getCashRegisterId(), cashRegisterAudit.getStatus(), cashRegisterAudit.getCompanyId()},
                cashRegisterAudit);
    }


    /**
     * Caches the cash register audits in the entity cache if it is enabled.
     *
     * @param cashRegisterAudits the cash register audits
     */
    @Override
    public void cacheResult(List<CashRegisterAudit> cashRegisterAudits)
    {
        for (CashRegisterAudit cashRegisterAudit : cashRegisterAudits)
        {
            if (dummyEntityCache.getResult(CashRegisterAuditImpl.class, cashRegisterAudit.getPrimaryKey()) == null)
            {
                cacheResult(cashRegisterAudit);
            }
        }
    }


    /**
     * Clears the cache for all cash register audits.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(CashRegisterAuditImpl.class);
        dummyFinderCache.clearCache(CashRegisterAuditImpl.class);
    }


    /**
     * Clears the cache for the cash register audit.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CashRegisterAudit cashRegisterAudit)
    {
        dummyEntityCache.removeResult(CashRegisterAuditImpl.class, cashRegisterAudit);
    }


    @Override
    public void clearCache(List<CashRegisterAudit> cashRegisterAudits)
    {
        for (CashRegisterAudit cashRegisterAudit : cashRegisterAudits)
        {
            dummyEntityCache.removeResult(CashRegisterAuditImpl.class, cashRegisterAudit);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(CashRegisterAuditImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(CashRegisterAuditImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(CashRegisterAuditModelImpl cashRegisterAuditModelImpl)
    {
        Object[] args = new Object[]{cashRegisterAuditModelImpl.getCashRegisterId(), cashRegisterAuditModelImpl.getStatus(),
                cashRegisterAuditModelImpl.getCompanyId()};
        dummyFinderCache.putResult(_finderPathCountByCashRegisterAudit, args, Long.valueOf(1));
        dummyFinderCache.putResult(_finderPathFetchByCashRegisterAudit, args, cashRegisterAuditModelImpl);
    }


    /**
     * Creates a new cash register audit with the primary key. Does not add the cash
     * register audit to the database.
     *
     * @param auditIndex the primary key for the new cash register audit
     * @return the new cash register audit
     */
    @Override
    public CashRegisterAudit create(long auditIndex)
    {
        CashRegisterAudit cashRegisterAudit = new CashRegisterAuditImpl();
        cashRegisterAudit.setNew(true);
        cashRegisterAudit.setPrimaryKey(auditIndex);
        cashRegisterAudit.setCompanyId(CompanyThreadLocal.getCompanyId());
        return cashRegisterAudit;
    }


    /**
     * Removes the cash register audit with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit that was removed
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    @Override
    public CashRegisterAudit remove(long auditIndex) throws NoSuchCashRegisterAuditException
    {
        return remove((Serializable) auditIndex);
    }


    /**
     * Removes the cash register audit with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the cash register audit
     * @return the cash register audit that was removed
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    @Override
    public CashRegisterAudit remove(Serializable primaryKey) throws NoSuchCashRegisterAuditException
    {
        Session session = null;
        try
        {
            session = openSession();
            CashRegisterAudit cashRegisterAudit = (CashRegisterAudit) session.get(CashRegisterAuditImpl.class, primaryKey);
            if (cashRegisterAudit == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCashRegisterAuditException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(cashRegisterAudit);
        }
        catch (NoSuchCashRegisterAuditException noSuchEntityException)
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
    protected CashRegisterAudit removeImpl(CashRegisterAudit cashRegisterAudit)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(cashRegisterAudit))
            {
                cashRegisterAudit = (CashRegisterAudit) session.get(CashRegisterAuditImpl.class, cashRegisterAudit.getPrimaryKeyObj());
            }
            if (cashRegisterAudit != null)
            {
                session.delete(cashRegisterAudit);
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
        if (cashRegisterAudit != null)
        {
            clearCache(cashRegisterAudit);
        }
        return cashRegisterAudit;
    }


    @Override
    public CashRegisterAudit updateImpl(CashRegisterAudit cashRegisterAudit)
    {
        boolean isNew = cashRegisterAudit.isNew();
        if (!(cashRegisterAudit instanceof CashRegisterAuditModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(cashRegisterAudit.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(cashRegisterAudit);
                throw new IllegalArgumentException("Implement ModelWrapper in cashRegisterAudit proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom CashRegisterAudit implementation " + cashRegisterAudit.getClass());
        }
        CashRegisterAuditModelImpl cashRegisterAuditModelImpl = (CashRegisterAuditModelImpl) cashRegisterAudit;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(cashRegisterAudit);
            }
            else
            {
                cashRegisterAudit = (CashRegisterAudit) session.merge(cashRegisterAudit);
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
        dummyEntityCache.putResult(CashRegisterAuditImpl.class, cashRegisterAuditModelImpl, false, true);
        cacheUniqueFindersCache(cashRegisterAuditModelImpl);
        if (isNew)
        {
            cashRegisterAudit.setNew(false);
        }
        cashRegisterAudit.resetOriginalValues();
        return cashRegisterAudit;
    }


    /**
     * Returns the cash register audit with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the cash register audit
     * @return the cash register audit
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    @Override
    public CashRegisterAudit findByPrimaryKey(Serializable primaryKey) throws NoSuchCashRegisterAuditException
    {
        CashRegisterAudit cashRegisterAudit = fetchByPrimaryKey(primaryKey);
        if (cashRegisterAudit == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCashRegisterAuditException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return cashRegisterAudit;
    }


    /**
     * Returns the cash register audit with the primary key or throws a
     * <code>NoSuchCashRegisterAuditException</code> if it could not be found.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit
     * @throws NoSuchCashRegisterAuditException if a cash register audit with the primary
     *             key could not be found
     */
    @Override
    public CashRegisterAudit findByPrimaryKey(long auditIndex) throws NoSuchCashRegisterAuditException
    {
        return findByPrimaryKey((Serializable) auditIndex);
    }


    /**
     * Returns the cash register audit with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param auditIndex the primary key of the cash register audit
     * @return the cash register audit, or <code>null</code> if a cash register audit with
     *         the primary key could not be found
     */
    @Override
    public CashRegisterAudit fetchByPrimaryKey(long auditIndex)
    {
        return fetchByPrimaryKey((Serializable) auditIndex);
    }


    /**
     * Returns all the cash register audits.
     *
     * @return the cash register audits
     */
    @Override
    public List<CashRegisterAudit> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the cash register audits.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @return the range of cash register audits
     */
    @Override
    public List<CashRegisterAudit> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the cash register audits.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of cash register audits
     */
    @Override
    public List<CashRegisterAudit> findAll(int start, int end, OrderByComparator<CashRegisterAudit> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the cash register audits.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CashRegisterAuditModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of cash register audits
     * @param end the upper bound of the range of cash register audits (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of cash register audits
     */
    @Override
    public List<CashRegisterAudit> findAll(int start, int end, OrderByComparator<CashRegisterAudit> orderByComparator, boolean useFinderCache)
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
        List<CashRegisterAudit> list = null;
        if (useFinderCache)
        {
            list = (List<CashRegisterAudit>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CASHREGISTERAUDIT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CASHREGISTERAUDIT;
                sql = sql.concat(CashRegisterAuditModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CashRegisterAudit>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the cash register audits from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CashRegisterAudit cashRegisterAudit : findAll())
        {
            remove(cashRegisterAudit);
        }
    }


    /**
     * Returns the number of cash register audits.
     *
     * @return the number of cash register audits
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
                Query query = session.createQuery(_SQL_COUNT_CASHREGISTERAUDIT);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "auditIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CASHREGISTERAUDIT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CashRegisterAuditModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the cash register audit persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new CashRegisterAuditModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByCashRegisterAudit = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByCashRegisterAudit",
                new String[]{String.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"cashRegisterId", "status", "companyId"}, true);
        _finderPathCountByCashRegisterAudit = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByCashRegisterAudit",
                new String[]{String.class.getName(), Integer.class.getName(), Long.class.getName()},
                new String[]{"cashRegisterId", "status", "companyId"}, false);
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
        dummyEntityCache.removeCache(CashRegisterAuditImpl.class.getName());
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
    private static final String _SQL_SELECT_CASHREGISTERAUDIT = "SELECT cashRegisterAudit FROM CashRegisterAudit cashRegisterAudit";
    private static final String _SQL_SELECT_CASHREGISTERAUDIT_WHERE = "SELECT cashRegisterAudit FROM CashRegisterAudit cashRegisterAudit WHERE ";
    private static final String _SQL_COUNT_CASHREGISTERAUDIT = "SELECT COUNT(cashRegisterAudit) FROM CashRegisterAudit cashRegisterAudit";
    private static final String _SQL_COUNT_CASHREGISTERAUDIT_WHERE = "SELECT COUNT(cashRegisterAudit) FROM CashRegisterAudit cashRegisterAudit WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "cashRegisterAudit.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CashRegisterAudit exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CashRegisterAudit exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CashRegisterAuditPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CashRegisterAuditModelArgumentsResolver implements ArgumentsResolver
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
            CashRegisterAuditModelImpl cashRegisterAuditModelImpl = (CashRegisterAuditModelImpl) baseModel;
            long columnBitmask = cashRegisterAuditModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(cashRegisterAuditModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= cashRegisterAuditModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(cashRegisterAuditModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CashRegisterAuditImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CashRegisterAuditTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CashRegisterAuditModelImpl cashRegisterAuditModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = cashRegisterAuditModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = cashRegisterAuditModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}