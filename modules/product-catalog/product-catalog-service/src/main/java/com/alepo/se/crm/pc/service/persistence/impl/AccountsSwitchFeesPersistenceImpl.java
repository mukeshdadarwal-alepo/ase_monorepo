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

import com.alepo.se.crm.pc.exception.NoSuchAccountsSwitchFeesException;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.model.AccountsSwitchFeesTable;
import com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesImpl;
import com.alepo.se.crm.pc.model.impl.AccountsSwitchFeesModelImpl;
import com.alepo.se.crm.pc.service.persistence.AccountsSwitchFeesPersistence;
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
 * The persistence implementation for the accounts switch fees service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AccountsSwitchFeesPersistence.class, BasePersistence.class})
public class AccountsSwitchFeesPersistenceImpl extends BasePersistenceImpl<AccountsSwitchFees> implements AccountsSwitchFeesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AccountsSwitchFeesUtil</code> to access the accounts switch fees persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AccountsSwitchFeesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the accounts switch feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of matching accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findByCompanyId(long companyId, int start, int end, OrderByComparator<AccountsSwitchFees> orderByComparator,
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
        List<AccountsSwitchFees> list = null;
        if (useFinderCache)
        {
            list = (List<AccountsSwitchFees>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AccountsSwitchFees accountsSwitchFees : list)
                {
                    if (companyId != accountsSwitchFees.getCompanyId())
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
            sb.append(_SQL_SELECT_ACCOUNTSSWITCHFEES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AccountsSwitchFeesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AccountsSwitchFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a matching accounts switch fees could
     *             not be found
     */
    @Override
    public AccountsSwitchFees findByCompanyId_First(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
            throws NoSuchAccountsSwitchFeesException
    {
        AccountsSwitchFees accountsSwitchFees = fetchByCompanyId_First(companyId, orderByComparator);
        if (accountsSwitchFees != null)
        {
            return accountsSwitchFees;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAccountsSwitchFeesException(sb.toString());
    }


    /**
     * Returns the first accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching accounts switch fees, or <code>null</code> if a matching
     *         accounts switch fees could not be found
     */
    @Override
    public AccountsSwitchFees fetchByCompanyId_First(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        List<AccountsSwitchFees> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a matching accounts switch fees could
     *             not be found
     */
    @Override
    public AccountsSwitchFees findByCompanyId_Last(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
            throws NoSuchAccountsSwitchFeesException
    {
        AccountsSwitchFees accountsSwitchFees = fetchByCompanyId_Last(companyId, orderByComparator);
        if (accountsSwitchFees != null)
        {
            return accountsSwitchFees;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAccountsSwitchFeesException(sb.toString());
    }


    /**
     * Returns the last accounts switch fees in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching accounts switch fees, or <code>null</code> if a matching
     *         accounts switch fees could not be found
     */
    @Override
    public AccountsSwitchFees fetchByCompanyId_Last(long companyId, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AccountsSwitchFees> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the accounts switch feeses before and after the current accounts switch
     * fees in the ordered set where companyId = &#63;.
     *
     * @param accountsSwitchFeesIndex the primary key of the current accounts switch fees
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    @Override
    public AccountsSwitchFees[] findByCompanyId_PrevAndNext(long accountsSwitchFeesIndex, long companyId,
            OrderByComparator<AccountsSwitchFees> orderByComparator) throws NoSuchAccountsSwitchFeesException
    {
        AccountsSwitchFees accountsSwitchFees = findByPrimaryKey(accountsSwitchFeesIndex);
        Session session = null;
        try
        {
            session = openSession();
            AccountsSwitchFees[] array = new AccountsSwitchFeesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, accountsSwitchFees, companyId, orderByComparator, true);
            array[1] = accountsSwitchFees;
            array[2] = getByCompanyId_PrevAndNext(session, accountsSwitchFees, companyId, orderByComparator, false);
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


    protected AccountsSwitchFees getByCompanyId_PrevAndNext(Session session, AccountsSwitchFees accountsSwitchFees, long companyId,
            OrderByComparator<AccountsSwitchFees> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_ACCOUNTSSWITCHFEES_WHERE);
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
            sb.append(AccountsSwitchFeesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(accountsSwitchFees))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AccountsSwitchFees> list = query.list();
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
     * Removes all the accounts switch feeses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AccountsSwitchFees accountsSwitchFees : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(accountsSwitchFees);
        }
    }


    /**
     * Returns the number of accounts switch feeses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching accounts switch feeses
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
            sb.append(_SQL_COUNT_ACCOUNTSSWITCHFEES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "accountsSwitchFees.companyId = ?";


    public AccountsSwitchFeesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("accountsSwitchFeesIndex", "AccountsSwitchFeesIndex");
        dbColumnNames.put("origAccountIndex", "OrigAccountIndex");
        dbColumnNames.put("destAccountIndex", "DestAccountIndex");
        dbColumnNames.put("charge", "Charge");
        dbColumnNames.put("adminImmediate", "AdminImmediate");
        dbColumnNames.put("adminPeriodEnd", "AdminPeriodEnd");
        dbColumnNames.put("userImmediate", "UserImmediate");
        dbColumnNames.put("userPeriodEnd", "UserPeriodEnd");
        dbColumnNames.put("servicesSetupFee", "ServicesSetupFee");
        dbColumnNames.put("switchGlCode", "SwitchGLCode");
        dbColumnNames.put("resetCycleCountonSwitch", "ResetCycleCountonSwitch");
        dbColumnNames.put("noRefundOnSwitch", "NoRefundOnSwitch");
        dbColumnNames.put("accountResetRemainBank", "AccountResetRemainBank");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("customNumField1", "CustomNumField1");
        dbColumnNames.put("customNumField2", "CustomNumField2");
        dbColumnNames.put("customNumField3", "CustomNumField3");
        dbColumnNames.put("customNumField4", "CustomNumField4");
        dbColumnNames.put("customNumField5", "CustomNumField5");
        setDBColumnNames(dbColumnNames);
        setModelClass(AccountsSwitchFees.class);
        setModelImplClass(AccountsSwitchFeesImpl.class);
        setModelPKClass(long.class);
        setTable(AccountsSwitchFeesTable.INSTANCE);
    }


    /**
     * Caches the accounts switch fees in the entity cache if it is enabled.
     *
     * @param accountsSwitchFees the accounts switch fees
     */
    @Override
    public void cacheResult(AccountsSwitchFees accountsSwitchFees)
    {
        entityCache.putResult(AccountsSwitchFeesImpl.class, accountsSwitchFees.getPrimaryKey(), accountsSwitchFees);
    }


    /**
     * Caches the accounts switch feeses in the entity cache if it is enabled.
     *
     * @param accountsSwitchFeeses the accounts switch feeses
     */
    @Override
    public void cacheResult(List<AccountsSwitchFees> accountsSwitchFeeses)
    {
        for (AccountsSwitchFees accountsSwitchFees : accountsSwitchFeeses)
        {
            if (entityCache.getResult(AccountsSwitchFeesImpl.class, accountsSwitchFees.getPrimaryKey()) == null)
            {
                cacheResult(accountsSwitchFees);
            }
        }
    }


    /**
     * Clears the cache for all accounts switch feeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AccountsSwitchFeesImpl.class);
        finderCache.clearCache(AccountsSwitchFeesImpl.class);
    }


    /**
     * Clears the cache for the accounts switch fees.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AccountsSwitchFees accountsSwitchFees)
    {
        entityCache.removeResult(AccountsSwitchFeesImpl.class, accountsSwitchFees);
    }


    @Override
    public void clearCache(List<AccountsSwitchFees> accountsSwitchFeeses)
    {
        for (AccountsSwitchFees accountsSwitchFees : accountsSwitchFeeses)
        {
            entityCache.removeResult(AccountsSwitchFeesImpl.class, accountsSwitchFees);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AccountsSwitchFeesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AccountsSwitchFeesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new accounts switch fees with the primary key. Does not add the accounts
     * switch fees to the database.
     *
     * @param accountsSwitchFeesIndex the primary key for the new accounts switch fees
     * @return the new accounts switch fees
     */
    @Override
    public AccountsSwitchFees create(long accountsSwitchFeesIndex)
    {
        AccountsSwitchFees accountsSwitchFees = new AccountsSwitchFeesImpl();
        accountsSwitchFees.setNew(true);
        accountsSwitchFees.setPrimaryKey(accountsSwitchFeesIndex);
        accountsSwitchFees.setCompanyId(CompanyThreadLocal.getCompanyId());
        return accountsSwitchFees;
    }


    /**
     * Removes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    @Override
    public AccountsSwitchFees remove(long accountsSwitchFeesIndex) throws NoSuchAccountsSwitchFeesException
    {
        return remove((Serializable) accountsSwitchFeesIndex);
    }


    /**
     * Removes the accounts switch fees with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the accounts switch fees
     * @return the accounts switch fees that was removed
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    @Override
    public AccountsSwitchFees remove(Serializable primaryKey) throws NoSuchAccountsSwitchFeesException
    {
        Session session = null;
        try
        {
            session = openSession();
            AccountsSwitchFees accountsSwitchFees = (AccountsSwitchFees) session.get(AccountsSwitchFeesImpl.class, primaryKey);
            if (accountsSwitchFees == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAccountsSwitchFeesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(accountsSwitchFees);
        }
        catch (NoSuchAccountsSwitchFeesException noSuchEntityException)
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
    protected AccountsSwitchFees removeImpl(AccountsSwitchFees accountsSwitchFees)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(accountsSwitchFees))
            {
                accountsSwitchFees = (AccountsSwitchFees) session.get(AccountsSwitchFeesImpl.class, accountsSwitchFees.getPrimaryKeyObj());
            }
            if (accountsSwitchFees != null)
            {
                session.delete(accountsSwitchFees);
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
        if (accountsSwitchFees != null)
        {
            clearCache(accountsSwitchFees);
        }
        return accountsSwitchFees;
    }


    @Override
    public AccountsSwitchFees updateImpl(AccountsSwitchFees accountsSwitchFees)
    {
        boolean isNew = accountsSwitchFees.isNew();
        if (!(accountsSwitchFees instanceof AccountsSwitchFeesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(accountsSwitchFees.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(accountsSwitchFees);
                throw new IllegalArgumentException("Implement ModelWrapper in accountsSwitchFees proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom AccountsSwitchFees implementation " + accountsSwitchFees.getClass());
        }
        AccountsSwitchFeesModelImpl accountsSwitchFeesModelImpl = (AccountsSwitchFeesModelImpl) accountsSwitchFees;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(accountsSwitchFees);
            }
            else
            {
                accountsSwitchFees = (AccountsSwitchFees) session.merge(accountsSwitchFees);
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
        entityCache.putResult(AccountsSwitchFeesImpl.class, accountsSwitchFeesModelImpl, false, true);
        if (isNew)
        {
            accountsSwitchFees.setNew(false);
        }
        accountsSwitchFees.resetOriginalValues();
        return accountsSwitchFees;
    }


    /**
     * Returns the accounts switch fees with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    @Override
    public AccountsSwitchFees findByPrimaryKey(Serializable primaryKey) throws NoSuchAccountsSwitchFeesException
    {
        AccountsSwitchFees accountsSwitchFees = fetchByPrimaryKey(primaryKey);
        if (accountsSwitchFees == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAccountsSwitchFeesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return accountsSwitchFees;
    }


    /**
     * Returns the accounts switch fees with the primary key or throws a
     * <code>NoSuchAccountsSwitchFeesException</code> if it could not be found.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees
     * @throws NoSuchAccountsSwitchFeesException if a accounts switch fees with the
     *             primary key could not be found
     */
    @Override
    public AccountsSwitchFees findByPrimaryKey(long accountsSwitchFeesIndex) throws NoSuchAccountsSwitchFeesException
    {
        return findByPrimaryKey((Serializable) accountsSwitchFeesIndex);
    }


    /**
     * Returns the accounts switch fees with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param accountsSwitchFeesIndex the primary key of the accounts switch fees
     * @return the accounts switch fees, or <code>null</code> if a accounts switch fees
     *         with the primary key could not be found
     */
    @Override
    public AccountsSwitchFees fetchByPrimaryKey(long accountsSwitchFeesIndex)
    {
        return fetchByPrimaryKey((Serializable) accountsSwitchFeesIndex);
    }


    /**
     * Returns all the accounts switch feeses.
     *
     * @return the accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @return the range of accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findAll(int start, int end, OrderByComparator<AccountsSwitchFees> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the accounts switch feeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AccountsSwitchFeesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of accounts switch feeses
     * @param end the upper bound of the range of accounts switch feeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of accounts switch feeses
     */
    @Override
    public List<AccountsSwitchFees> findAll(int start, int end, OrderByComparator<AccountsSwitchFees> orderByComparator, boolean useFinderCache)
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
        List<AccountsSwitchFees> list = null;
        if (useFinderCache)
        {
            list = (List<AccountsSwitchFees>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_ACCOUNTSSWITCHFEES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_ACCOUNTSSWITCHFEES;
                sql = sql.concat(AccountsSwitchFeesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AccountsSwitchFees>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the accounts switch feeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AccountsSwitchFees accountsSwitchFees : findAll())
        {
            remove(accountsSwitchFees);
        }
    }


    /**
     * Returns the number of accounts switch feeses.
     *
     * @return the number of accounts switch feeses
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
                Query query = session.createQuery(_SQL_COUNT_ACCOUNTSSWITCHFEES);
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
        return "AccountsSwitchFeesIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_ACCOUNTSSWITCHFEES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AccountsSwitchFeesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the accounts switch fees persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AccountsSwitchFeesModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(AccountsSwitchFeesImpl.class.getName());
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
    private static final String _SQL_SELECT_ACCOUNTSSWITCHFEES = "SELECT accountsSwitchFees FROM AccountsSwitchFees accountsSwitchFees";
    private static final String _SQL_SELECT_ACCOUNTSSWITCHFEES_WHERE = "SELECT accountsSwitchFees FROM AccountsSwitchFees accountsSwitchFees WHERE ";
    private static final String _SQL_COUNT_ACCOUNTSSWITCHFEES = "SELECT COUNT(accountsSwitchFees) FROM AccountsSwitchFees accountsSwitchFees";
    private static final String _SQL_COUNT_ACCOUNTSSWITCHFEES_WHERE = "SELECT COUNT(accountsSwitchFees) FROM AccountsSwitchFees accountsSwitchFees WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "accountsSwitchFees.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AccountsSwitchFees exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AccountsSwitchFees exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AccountsSwitchFeesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"accountsSwitchFeesIndex", "origAccountIndex",
            "destAccountIndex", "charge", "adminImmediate", "adminPeriodEnd", "userImmediate", "userPeriodEnd", "servicesSetupFee", "switchGlCode",
            "resetCycleCountonSwitch", "noRefundOnSwitch", "accountResetRemainBank", "customField1", "customField3", "customField4", "customField5",
            "customNumField1", "customNumField2", "customNumField3", "customNumField4", "customNumField5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AccountsSwitchFeesModelArgumentsResolver implements ArgumentsResolver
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
            AccountsSwitchFeesModelImpl accountsSwitchFeesModelImpl = (AccountsSwitchFeesModelImpl) baseModel;
            long columnBitmask = accountsSwitchFeesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(accountsSwitchFeesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= accountsSwitchFeesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(accountsSwitchFeesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AccountsSwitchFeesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AccountsSwitchFeesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AccountsSwitchFeesModelImpl accountsSwitchFeesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = accountsSwitchFeesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = accountsSwitchFeesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}