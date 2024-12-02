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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.model.BankTypesTable;
import com.alepo.se.crm.rc.model.impl.BankTypesImpl;
import com.alepo.se.crm.rc.model.impl.BankTypesModelImpl;
import com.alepo.se.crm.rc.service.persistence.BankTypesPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the bank types service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BankTypesPersistence.class, BasePersistence.class})
public class BankTypesPersistenceImpl extends BasePersistenceImpl<BankTypes> implements BankTypesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BankTypesUtil</code> to access the bank types persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BankTypesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the bank typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching bank typeses
     */
    @Override
    public List<BankTypes> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByCompanyId(long companyId, int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank typeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByCompanyId(long companyId, int start, int end, OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache)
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
        List<BankTypes> list = null;
        if (useFinderCache)
        {
            list = (List<BankTypes>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankTypes bankTypes : list)
                {
                    if (companyId != bankTypes.getCompanyId())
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
            sb.append(_SQL_SELECT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankTypesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<BankTypes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByCompanyId_First(long companyId, OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByCompanyId_First(companyId, orderByComparator);
        if (bankTypes != null)
        {
            return bankTypes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankTypesException(sb.toString());
    }


    /**
     * Returns the first bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    @Override
    public BankTypes fetchByCompanyId_First(long companyId, OrderByComparator<BankTypes> orderByComparator)
    {
        List<BankTypes> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByCompanyId_Last(long companyId, OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByCompanyId_Last(companyId, orderByComparator);
        if (bankTypes != null)
        {
            return bankTypes;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankTypesException(sb.toString());
    }


    /**
     * Returns the last bank types in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByCompanyId_Last(long companyId, OrderByComparator<BankTypes> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankTypes> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where companyId = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes[] findByCompanyId_PrevAndNext(long bankTypeIndex, long companyId, OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException
    {
        BankTypes bankTypes = findByPrimaryKey(bankTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankTypes[] array = new BankTypesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, bankTypes, companyId, orderByComparator, true);
            array[1] = bankTypes;
            array[2] = getByCompanyId_PrevAndNext(session, bankTypes, companyId, orderByComparator, false);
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


    protected BankTypes getByCompanyId_PrevAndNext(Session session, BankTypes bankTypes, long companyId,
            OrderByComparator<BankTypes> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKTYPES_WHERE);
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
            sb.append(BankTypesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankTypes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankTypes> list = query.list();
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
     * Removes all the bank typeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (BankTypes bankTypes : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankTypes);
        }
    }


    /**
     * Returns the number of bank typeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching bank typeses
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
            sb.append(_SQL_COUNT_BANKTYPES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "bankTypes.companyId = ?";
    private FinderPath _finderPathFetchByBankCategory;
    private FinderPath _finderPathCountByBankCategory;


    /**
     * Returns the bank types where bankTypeIndex = &#63; and companyId = &#63; or throws
     * a <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByBankCategory(long bankTypeIndex, long companyId) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByBankCategory(bankTypeIndex, companyId);
        if (bankTypes == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("bankTypeIndex=");
            sb.append(bankTypeIndex);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBankTypesException(sb.toString());
        }
        return bankTypes;
    }


    /**
     * Returns the bank types where bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByBankCategory(long bankTypeIndex, long companyId)
    {
        return fetchByBankCategory(bankTypeIndex, companyId, true);
    }


    /**
     * Returns the bank types where bankTypeIndex = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByBankCategory(long bankTypeIndex, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{bankTypeIndex, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByBankCategory, finderArgs);
        }
        if (result instanceof BankTypes)
        {
            BankTypes bankTypes = (BankTypes) result;
            if ((bankTypeIndex != bankTypes.getBankTypeIndex()) || (companyId != bankTypes.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_BANKCATEGORY_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKCATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankTypeIndex);
                queryPos.add(companyId);
                List<BankTypes> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByBankCategory, finderArgs, list);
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
                                finderArgs = new Object[]{bankTypeIndex, companyId};
                            }
                            _log.warn("BankTypesPersistenceImpl.fetchByBankCategory(long, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    BankTypes bankTypes = list.get(0);
                    result = bankTypes;
                    cacheResult(bankTypes);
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
            return (BankTypes) result;
        }
    }


    /**
     * Removes the bank types where bankTypeIndex = &#63; and companyId = &#63; from the
     * database.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the bank types that was removed
     */
    @Override
    public BankTypes removeByBankCategory(long bankTypeIndex, long companyId) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = findByBankCategory(bankTypeIndex, companyId);
        return remove(bankTypes);
    }


    /**
     * Returns the number of bank typeses where bankTypeIndex = &#63; and companyId =
     * &#63;.
     *
     * @param bankTypeIndex the bank type index
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    @Override
    public int countByBankCategory(long bankTypeIndex, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBankCategory;
        Object[] finderArgs = new Object[]{bankTypeIndex, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_BANKCATEGORY_BANKTYPEINDEX_2);
            sb.append(_FINDER_COLUMN_BANKCATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankTypeIndex);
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

    private static final String _FINDER_COLUMN_BANKCATEGORY_BANKTYPEINDEX_2 = "bankTypes.bankTypeIndex = ? AND ";
    private static final String _FINDER_COLUMN_BANKCATEGORY_COMPANYID_2 = "bankTypes.companyId = ?";
    private FinderPath _finderPathFetchByBankName;
    private FinderPath _finderPathCountByBankName;


    /**
     * Returns the bank types where bankName = &#63; and companyId = &#63; or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByBankName(String bankName, long companyId) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByBankName(bankName, companyId);
        if (bankTypes == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("bankName=");
            sb.append(bankName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchBankTypesException(sb.toString());
        }
        return bankTypes;
    }


    /**
     * Returns the bank types where bankName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByBankName(String bankName, long companyId)
    {
        return fetchByBankName(bankName, companyId, true);
    }


    /**
     * Returns the bank types where bankName = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByBankName(String bankName, long companyId, boolean useFinderCache)
    {
        bankName = Objects.toString(bankName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{bankName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByBankName, finderArgs);
        }
        if (result instanceof BankTypes)
        {
            BankTypes bankTypes = (BankTypes) result;
            if (!Objects.equals(bankName, bankTypes.getBankName()) || (companyId != bankTypes.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_BANKTYPES_WHERE);
            boolean bindBankName = false;
            if (bankName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKNAME_BANKNAME_3);
            }
            else
            {
                bindBankName = true;
                sb.append(_FINDER_COLUMN_BANKNAME_BANKNAME_2);
            }
            sb.append(_FINDER_COLUMN_BANKNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindBankName)
                {
                    queryPos.add(bankName);
                }
                queryPos.add(companyId);
                List<BankTypes> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByBankName, finderArgs, list);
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
                                finderArgs = new Object[]{bankName, companyId};
                            }
                            _log.warn("BankTypesPersistenceImpl.fetchByBankName(String, long, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    BankTypes bankTypes = list.get(0);
                    result = bankTypes;
                    cacheResult(bankTypes);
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
            return (BankTypes) result;
        }
    }


    /**
     * Removes the bank types where bankName = &#63; and companyId = &#63; from the
     * database.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the bank types that was removed
     */
    @Override
    public BankTypes removeByBankName(String bankName, long companyId) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = findByBankName(bankName, companyId);
        return remove(bankTypes);
    }


    /**
     * Returns the number of bank typeses where bankName = &#63; and companyId = &#63;.
     *
     * @param bankName the bank name
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    @Override
    public int countByBankName(String bankName, long companyId)
    {
        bankName = Objects.toString(bankName, "");
        FinderPath finderPath = _finderPathCountByBankName;
        Object[] finderArgs = new Object[]{bankName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BANKTYPES_WHERE);
            boolean bindBankName = false;
            if (bankName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_BANKNAME_BANKNAME_3);
            }
            else
            {
                bindBankName = true;
                sb.append(_FINDER_COLUMN_BANKNAME_BANKNAME_2);
            }
            sb.append(_FINDER_COLUMN_BANKNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindBankName)
                {
                    queryPos.add(bankName);
                }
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

    private static final String _FINDER_COLUMN_BANKNAME_BANKNAME_2 = "bankTypes.bankName = ? AND ";
    private static final String _FINDER_COLUMN_BANKNAME_BANKNAME_3 = "(bankTypes.bankName IS NULL OR bankTypes.bankName = '') AND ";
    private static final String _FINDER_COLUMN_BANKNAME_COMPANYID_2 = "bankTypes.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByStatus;
    private FinderPath _finderPathWithoutPaginationFindByStatus;
    private FinderPath _finderPathCountByStatus;


    /**
     * Returns all the bank typeses where isActive = &#63; and companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @return the matching bank typeses
     */
    @Override
    public List<BankTypes> findByStatus(int isActive, long companyId)
    {
        return findByStatus(isActive, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank typeses where isActive = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByStatus(int isActive, long companyId, int start, int end)
    {
        return findByStatus(isActive, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank typeses where isActive = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByStatus(int isActive, long companyId, int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return findByStatus(isActive, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank typeses where isActive = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByStatus(int isActive, long companyId, int start, int end, OrderByComparator<BankTypes> orderByComparator,
            boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByStatus;
                finderArgs = new Object[]{isActive, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByStatus;
            finderArgs = new Object[]{isActive, companyId, start, end, orderByComparator};
        }
        List<BankTypes> list = null;
        if (useFinderCache)
        {
            list = (List<BankTypes>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankTypes bankTypes : list)
                {
                    if ((isActive != bankTypes.getIsActive()) || (companyId != bankTypes.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_STATUS_ISACTIVE_2);
            sb.append(_FINDER_COLUMN_STATUS_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankTypesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isActive);
                queryPos.add(companyId);
                list = (List<BankTypes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank types in the ordered set where isActive = &#63; and
     * companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByStatus_First(int isActive, long companyId, OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByStatus_First(isActive, companyId, orderByComparator);
        if (bankTypes != null)
        {
            return bankTypes;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isActive=");
        sb.append(isActive);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankTypesException(sb.toString());
    }


    /**
     * Returns the first bank types in the ordered set where isActive = &#63; and
     * companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    @Override
    public BankTypes fetchByStatus_First(int isActive, long companyId, OrderByComparator<BankTypes> orderByComparator)
    {
        List<BankTypes> list = findByStatus(isActive, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank types in the ordered set where isActive = &#63; and companyId
     * = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByStatus_Last(int isActive, long companyId, OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByStatus_Last(isActive, companyId, orderByComparator);
        if (bankTypes != null)
        {
            return bankTypes;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("isActive=");
        sb.append(isActive);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankTypesException(sb.toString());
    }


    /**
     * Returns the last bank types in the ordered set where isActive = &#63; and companyId
     * = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByStatus_Last(int isActive, long companyId, OrderByComparator<BankTypes> orderByComparator)
    {
        int count = countByStatus(isActive, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankTypes> list = findByStatus(isActive, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where isActive = &#63; and companyId = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param isActive the is active
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes[] findByStatus_PrevAndNext(long bankTypeIndex, int isActive, long companyId, OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException
    {
        BankTypes bankTypes = findByPrimaryKey(bankTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankTypes[] array = new BankTypesImpl[3];
            array[0] = getByStatus_PrevAndNext(session, bankTypes, isActive, companyId, orderByComparator, true);
            array[1] = bankTypes;
            array[2] = getByStatus_PrevAndNext(session, bankTypes, isActive, companyId, orderByComparator, false);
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


    protected BankTypes getByStatus_PrevAndNext(Session session, BankTypes bankTypes, int isActive, long companyId,
            OrderByComparator<BankTypes> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKTYPES_WHERE);
        sb.append(_FINDER_COLUMN_STATUS_ISACTIVE_2);
        sb.append(_FINDER_COLUMN_STATUS_COMPANYID_2);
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
            sb.append(BankTypesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(isActive);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankTypes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankTypes> list = query.list();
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
     * Removes all the bank typeses where isActive = &#63; and companyId = &#63; from the
     * database.
     *
     * @param isActive the is active
     * @param companyId the company ID
     */
    @Override
    public void removeByStatus(int isActive, long companyId)
    {
        for (BankTypes bankTypes : findByStatus(isActive, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankTypes);
        }
    }


    /**
     * Returns the number of bank typeses where isActive = &#63; and companyId = &#63;.
     *
     * @param isActive the is active
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    @Override
    public int countByStatus(int isActive, long companyId)
    {
        FinderPath finderPath = _finderPathCountByStatus;
        Object[] finderArgs = new Object[]{isActive, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_STATUS_ISACTIVE_2);
            sb.append(_FINDER_COLUMN_STATUS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(isActive);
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

    private static final String _FINDER_COLUMN_STATUS_ISACTIVE_2 = "bankTypes.isActive = ? AND ";
    private static final String _FINDER_COLUMN_STATUS_COMPANYID_2 = "bankTypes.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByBankTypesByCategory;
    private FinderPath _finderPathWithoutPaginationFindByBankTypesByCategory;
    private FinderPath _finderPathCountByBankTypesByCategory;


    /**
     * Returns all the bank typeses where bankCategory = &#63; and companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @return the matching bank typeses
     */
    @Override
    public List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId)
    {
        return findByBankTypesByCategory(bankCategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank typeses where bankCategory = &#63; and companyId =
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId, int start, int end)
    {
        return findByBankTypesByCategory(bankCategory, companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the bank typeses where bankCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId, int start, int end,
            OrderByComparator<BankTypes> orderByComparator)
    {
        return findByBankTypesByCategory(bankCategory, companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank typeses where bankCategory = &#63; and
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
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching bank typeses
     */
    @Override
    public List<BankTypes> findByBankTypesByCategory(int bankCategory, long companyId, int start, int end,
            OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache)
    {
        FinderPath finderPath = null;
        Object[] finderArgs = null;
        if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) && (orderByComparator == null))
        {
            if (useFinderCache)
            {
                finderPath = _finderPathWithoutPaginationFindByBankTypesByCategory;
                finderArgs = new Object[]{bankCategory, companyId};
            }
        }
        else if (useFinderCache)
        {
            finderPath = _finderPathWithPaginationFindByBankTypesByCategory;
            finderArgs = new Object[]{bankCategory, companyId, start, end, orderByComparator};
        }
        List<BankTypes> list = null;
        if (useFinderCache)
        {
            list = (List<BankTypes>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (BankTypes bankTypes : list)
                {
                    if ((bankCategory != bankTypes.getBankCategory()) || (companyId != bankTypes.getCompanyId()))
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
            sb.append(_SQL_SELECT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_BANKTYPESBYCATEGORY_BANKCATEGORY_2);
            sb.append(_FINDER_COLUMN_BANKTYPESBYCATEGORY_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(BankTypesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankCategory);
                queryPos.add(companyId);
                list = (List<BankTypes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByBankTypesByCategory_First(int bankCategory, long companyId, OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByBankTypesByCategory_First(bankCategory, companyId, orderByComparator);
        if (bankTypes != null)
        {
            return bankTypes;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("bankCategory=");
        sb.append(bankCategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankTypesException(sb.toString());
    }


    /**
     * Returns the first bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching bank types, or <code>null</code> if a matching bank
     *         types could not be found
     */
    @Override
    public BankTypes fetchByBankTypesByCategory_First(int bankCategory, long companyId, OrderByComparator<BankTypes> orderByComparator)
    {
        List<BankTypes> list = findByBankTypesByCategory(bankCategory, companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types
     * @throws NoSuchBankTypesException if a matching bank types could not be found
     */
    @Override
    public BankTypes findByBankTypesByCategory_Last(int bankCategory, long companyId, OrderByComparator<BankTypes> orderByComparator)
            throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByBankTypesByCategory_Last(bankCategory, companyId, orderByComparator);
        if (bankTypes != null)
        {
            return bankTypes;
        }
        StringBundler sb = new StringBundler(6);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("bankCategory=");
        sb.append(bankCategory);
        sb.append(", companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchBankTypesException(sb.toString());
    }


    /**
     * Returns the last bank types in the ordered set where bankCategory = &#63; and
     * companyId = &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching bank types, or <code>null</code> if a matching bank types
     *         could not be found
     */
    @Override
    public BankTypes fetchByBankTypesByCategory_Last(int bankCategory, long companyId, OrderByComparator<BankTypes> orderByComparator)
    {
        int count = countByBankTypesByCategory(bankCategory, companyId);
        if (count == 0)
        {
            return null;
        }
        List<BankTypes> list = findByBankTypesByCategory(bankCategory, companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the bank typeses before and after the current bank types in the ordered set
     * where bankCategory = &#63; and companyId = &#63;.
     *
     * @param bankTypeIndex the primary key of the current bank types
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes[] findByBankTypesByCategory_PrevAndNext(long bankTypeIndex, int bankCategory, long companyId,
            OrderByComparator<BankTypes> orderByComparator) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = findByPrimaryKey(bankTypeIndex);
        Session session = null;
        try
        {
            session = openSession();
            BankTypes[] array = new BankTypesImpl[3];
            array[0] = getByBankTypesByCategory_PrevAndNext(session, bankTypes, bankCategory, companyId, orderByComparator, true);
            array[1] = bankTypes;
            array[2] = getByBankTypesByCategory_PrevAndNext(session, bankTypes, bankCategory, companyId, orderByComparator, false);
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


    protected BankTypes getByBankTypesByCategory_PrevAndNext(Session session, BankTypes bankTypes, int bankCategory, long companyId,
            OrderByComparator<BankTypes> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_BANKTYPES_WHERE);
        sb.append(_FINDER_COLUMN_BANKTYPESBYCATEGORY_BANKCATEGORY_2);
        sb.append(_FINDER_COLUMN_BANKTYPESBYCATEGORY_COMPANYID_2);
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
            sb.append(BankTypesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(bankCategory);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(bankTypes))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<BankTypes> list = query.list();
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
     * Removes all the bank typeses where bankCategory = &#63; and companyId = &#63; from
     * the database.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     */
    @Override
    public void removeByBankTypesByCategory(int bankCategory, long companyId)
    {
        for (BankTypes bankTypes : findByBankTypesByCategory(bankCategory, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(bankTypes);
        }
    }


    /**
     * Returns the number of bank typeses where bankCategory = &#63; and companyId =
     * &#63;.
     *
     * @param bankCategory the bank category
     * @param companyId the company ID
     * @return the number of matching bank typeses
     */
    @Override
    public int countByBankTypesByCategory(int bankCategory, long companyId)
    {
        FinderPath finderPath = _finderPathCountByBankTypesByCategory;
        Object[] finderArgs = new Object[]{bankCategory, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_BANKTYPES_WHERE);
            sb.append(_FINDER_COLUMN_BANKTYPESBYCATEGORY_BANKCATEGORY_2);
            sb.append(_FINDER_COLUMN_BANKTYPESBYCATEGORY_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(bankCategory);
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

    private static final String _FINDER_COLUMN_BANKTYPESBYCATEGORY_BANKCATEGORY_2 = "bankTypes.bankCategory = ? AND ";
    private static final String _FINDER_COLUMN_BANKTYPESBYCATEGORY_COMPANYID_2 = "bankTypes.companyId = ?";


    public BankTypesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("serviceUnitType", "ServiceUnitType");
        dbColumnNames.put("glCodeForOverageUsage", "GLCodeForOverageUsage");
        dbColumnNames.put("isExternalBank", "IsExternalBank");
        setDBColumnNames(dbColumnNames);
        setModelClass(BankTypes.class);
        setModelImplClass(BankTypesImpl.class);
        setModelPKClass(long.class);
        setTable(BankTypesTable.INSTANCE);
    }


    /**
     * Caches the bank types in the entity cache if it is enabled.
     *
     * @param bankTypes the bank types
     */
    @Override
    public void cacheResult(BankTypes bankTypes)
    {
        entityCache.putResult(BankTypesImpl.class, bankTypes.getPrimaryKey(), bankTypes);
        finderCache.putResult(_finderPathFetchByBankCategory, new Object[]{bankTypes.getBankTypeIndex(), bankTypes.getCompanyId()}, bankTypes);
        finderCache.putResult(_finderPathFetchByBankName, new Object[]{bankTypes.getBankName(), bankTypes.getCompanyId()}, bankTypes);
    }


    /**
     * Caches the bank typeses in the entity cache if it is enabled.
     *
     * @param bankTypeses the bank typeses
     */
    @Override
    public void cacheResult(List<BankTypes> bankTypeses)
    {
        for (BankTypes bankTypes : bankTypeses)
        {
            if (entityCache.getResult(BankTypesImpl.class, bankTypes.getPrimaryKey()) == null)
            {
                cacheResult(bankTypes);
            }
        }
    }


    /**
     * Clears the cache for all bank typeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(BankTypesImpl.class);
        finderCache.clearCache(BankTypesImpl.class);
    }


    /**
     * Clears the cache for the bank types.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BankTypes bankTypes)
    {
        entityCache.removeResult(BankTypesImpl.class, bankTypes);
    }


    @Override
    public void clearCache(List<BankTypes> bankTypeses)
    {
        for (BankTypes bankTypes : bankTypeses)
        {
            entityCache.removeResult(BankTypesImpl.class, bankTypes);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(BankTypesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(BankTypesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(BankTypesModelImpl bankTypesModelImpl)
    {
        Object[] args = new Object[]{bankTypesModelImpl.getBankTypeIndex(), bankTypesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByBankCategory, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByBankCategory, args, bankTypesModelImpl);
        args = new Object[]{bankTypesModelImpl.getBankName(), bankTypesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByBankName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByBankName, args, bankTypesModelImpl);
    }


    /**
     * Creates a new bank types with the primary key. Does not add the bank types to the
     * database.
     *
     * @param bankTypeIndex the primary key for the new bank types
     * @return the new bank types
     */
    @Override
    public BankTypes create(long bankTypeIndex)
    {
        BankTypes bankTypes = new BankTypesImpl();
        bankTypes.setNew(true);
        bankTypes.setPrimaryKey(bankTypeIndex);
        bankTypes.setCompanyId(CompanyThreadLocal.getCompanyId());
        return bankTypes;
    }


    /**
     * Removes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types that was removed
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes remove(long bankTypeIndex) throws NoSuchBankTypesException
    {
        return remove((Serializable) bankTypeIndex);
    }


    /**
     * Removes the bank types with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the bank types
     * @return the bank types that was removed
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes remove(Serializable primaryKey) throws NoSuchBankTypesException
    {
        Session session = null;
        try
        {
            session = openSession();
            BankTypes bankTypes = (BankTypes) session.get(BankTypesImpl.class, primaryKey);
            if (bankTypes == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBankTypesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(bankTypes);
        }
        catch (NoSuchBankTypesException noSuchEntityException)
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
    protected BankTypes removeImpl(BankTypes bankTypes)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(bankTypes))
            {
                bankTypes = (BankTypes) session.get(BankTypesImpl.class, bankTypes.getPrimaryKeyObj());
            }
            if (bankTypes != null)
            {
                session.delete(bankTypes);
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
        if (bankTypes != null)
        {
            clearCache(bankTypes);
        }
        return bankTypes;
    }


    @Override
    public BankTypes updateImpl(BankTypes bankTypes)
    {
        boolean isNew = bankTypes.isNew();
        if (!(bankTypes instanceof BankTypesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(bankTypes.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(bankTypes);
                throw new IllegalArgumentException("Implement ModelWrapper in bankTypes proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom BankTypes implementation " + bankTypes.getClass());
        }
        BankTypesModelImpl bankTypesModelImpl = (BankTypesModelImpl) bankTypes;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(bankTypes);
            }
            else
            {
                bankTypes = (BankTypes) session.merge(bankTypes);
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
        entityCache.putResult(BankTypesImpl.class, bankTypesModelImpl, false, true);
        cacheUniqueFindersCache(bankTypesModelImpl);
        if (isNew)
        {
            bankTypes.setNew(false);
        }
        bankTypes.resetOriginalValues();
        return bankTypes;
    }


    /**
     * Returns the bank types with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bank types
     * @return the bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes findByPrimaryKey(Serializable primaryKey) throws NoSuchBankTypesException
    {
        BankTypes bankTypes = fetchByPrimaryKey(primaryKey);
        if (bankTypes == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBankTypesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return bankTypes;
    }


    /**
     * Returns the bank types with the primary key or throws a
     * <code>NoSuchBankTypesException</code> if it could not be found.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types
     * @throws NoSuchBankTypesException if a bank types with the primary key could not be
     *             found
     */
    @Override
    public BankTypes findByPrimaryKey(long bankTypeIndex) throws NoSuchBankTypesException
    {
        return findByPrimaryKey((Serializable) bankTypeIndex);
    }


    /**
     * Returns the bank types with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param bankTypeIndex the primary key of the bank types
     * @return the bank types, or <code>null</code> if a bank types with the primary key
     *         could not be found
     */
    @Override
    public BankTypes fetchByPrimaryKey(long bankTypeIndex)
    {
        return fetchByPrimaryKey((Serializable) bankTypeIndex);
    }


    /**
     * Returns all the bank typeses.
     *
     * @return the bank typeses
     */
    @Override
    public List<BankTypes> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bank typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @return the range of bank typeses
     */
    @Override
    public List<BankTypes> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the bank typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bank typeses
     */
    @Override
    public List<BankTypes> findAll(int start, int end, OrderByComparator<BankTypes> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bank typeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BankTypesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank typeses
     * @param end the upper bound of the range of bank typeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bank typeses
     */
    @Override
    public List<BankTypes> findAll(int start, int end, OrderByComparator<BankTypes> orderByComparator, boolean useFinderCache)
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
        List<BankTypes> list = null;
        if (useFinderCache)
        {
            list = (List<BankTypes>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BANKTYPES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BANKTYPES;
                sql = sql.concat(BankTypesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BankTypes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the bank typeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BankTypes bankTypes : findAll())
        {
            remove(bankTypes);
        }
    }


    /**
     * Returns the number of bank typeses.
     *
     * @return the number of bank typeses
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
                Query query = session.createQuery(_SQL_COUNT_BANKTYPES);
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
        return "bankTypeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BANKTYPES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BankTypesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bank types persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BankTypesModelArgumentsResolver(),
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
        _finderPathFetchByBankCategory = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBankCategory",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"bankTypeIndex", "companyId"}, true);
        _finderPathCountByBankCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBankCategory",
                new String[]{Long.class.getName(), Long.class.getName()}, new String[]{"bankTypeIndex", "companyId"}, false);
        _finderPathFetchByBankName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByBankName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"bankName", "companyId"}, true);
        _finderPathCountByBankName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBankName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"bankName", "companyId"}, false);
        _finderPathWithPaginationFindByStatus = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByStatus", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"isActive", "companyId"}, true);
        _finderPathWithoutPaginationFindByStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByStatus",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"isActive", "companyId"}, true);
        _finderPathCountByStatus = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByStatus",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"isActive", "companyId"}, false);
        _finderPathWithPaginationFindByBankTypesByCategory = new FinderPath(
                FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByBankTypesByCategory", new String[]{Integer.class.getName(), Long.class.getName(),
                        Integer.class.getName(), Integer.class.getName(), OrderByComparator.class.getName()},
                new String[]{"bankCategory", "companyId"}, true);
        _finderPathWithoutPaginationFindByBankTypesByCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByBankTypesByCategory",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"bankCategory", "companyId"}, true);
        _finderPathCountByBankTypesByCategory = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByBankTypesByCategory",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"bankCategory", "companyId"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(BankTypesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_BANKTYPES = "SELECT bankTypes FROM BankTypes bankTypes";
    private static final String _SQL_SELECT_BANKTYPES_WHERE = "SELECT bankTypes FROM BankTypes bankTypes WHERE ";
    private static final String _SQL_COUNT_BANKTYPES = "SELECT COUNT(bankTypes) FROM BankTypes bankTypes";
    private static final String _SQL_COUNT_BANKTYPES_WHERE = "SELECT COUNT(bankTypes) FROM BankTypes bankTypes WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "bankTypes.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BankTypes exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No BankTypes exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(BankTypesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"serviceUnitType", "glCodeForOverageUsage", "isExternalBank"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BankTypesModelArgumentsResolver implements ArgumentsResolver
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
            BankTypesModelImpl bankTypesModelImpl = (BankTypesModelImpl) baseModel;
            long columnBitmask = bankTypesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(bankTypesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= bankTypesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(bankTypesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BankTypesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BankTypesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BankTypesModelImpl bankTypesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = bankTypesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = bankTypesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}