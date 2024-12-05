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

import com.alepo.se.crm.pc.exception.NoSuchContractException;
import com.alepo.se.crm.pc.model.Contract;
import com.alepo.se.crm.pc.model.ContractTable;
import com.alepo.se.crm.pc.model.impl.ContractImpl;
import com.alepo.se.crm.pc.model.impl.ContractModelImpl;
import com.alepo.se.crm.pc.service.persistence.ContractPersistence;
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
 * The persistence implementation for the contract service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ContractPersistence.class, BasePersistence.class})
public class ContractPersistenceImpl extends BasePersistenceImpl<Contract> implements ContractPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use <code>ContractUtil</code>
     * to access the contract persistence. Modify <code>service.xml</code> and rerun
     * ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ContractImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByName;
    private FinderPath _finderPathCountByName;


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or throws a
     * <code>NoSuchContractException</code> if it could not be found.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    @Override
    public Contract findByName(String name, long companyId) throws NoSuchContractException
    {
        Contract contract = fetchByName(name, companyId);
        if (contract == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("name=");
            sb.append(name);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchContractException(sb.toString());
        }
        return contract;
    }


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the matching contract, or <code>null</code> if a matching contract could
     *         not be found
     */
    @Override
    public Contract fetchByName(String name, long companyId)
    {
        return fetchByName(name, companyId, true);
    }


    /**
     * Returns the contract where name = &#63; and companyId = &#63; or returns
     * <code>null</code> if it could not be found, optionally using the finder cache.
     *
     * @param name the name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching contract, or <code>null</code> if a matching contract could
     *         not be found
     */
    @Override
    public Contract fetchByName(String name, long companyId, boolean useFinderCache)
    {
        name = Objects.toString(name, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{name, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByName, finderArgs);
        }
        if (result instanceof Contract)
        {
            Contract contract = (Contract) result;
            if (!Objects.equals(name, contract.getName()) || (companyId != contract.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_CONTRACT_WHERE);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_NAME_NAME_2);
            }
            sb.append(_FINDER_COLUMN_NAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindName)
                {
                    queryPos.add(name);
                }
                queryPos.add(companyId);
                List<Contract> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByName, finderArgs, list);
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
                                finderArgs = new Object[]{name, companyId};
                            }
                            _log.warn("ContractPersistenceImpl.fetchByName(String, long, boolean) with parameters (" + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    Contract contract = list.get(0);
                    result = contract;
                    cacheResult(contract);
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
            return (Contract) result;
        }
    }


    /**
     * Removes the contract where name = &#63; and companyId = &#63; from the database.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the contract that was removed
     */
    @Override
    public Contract removeByName(String name, long companyId) throws NoSuchContractException
    {
        Contract contract = findByName(name, companyId);
        return remove(contract);
    }


    /**
     * Returns the number of contracts where name = &#63; and companyId = &#63;.
     *
     * @param name the name
     * @param companyId the company ID
     * @return the number of matching contracts
     */
    @Override
    public int countByName(String name, long companyId)
    {
        name = Objects.toString(name, "");
        FinderPath finderPath = _finderPathCountByName;
        Object[] finderArgs = new Object[]{name, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CONTRACT_WHERE);
            boolean bindName = false;
            if (name.isEmpty())
            {
                sb.append(_FINDER_COLUMN_NAME_NAME_3);
            }
            else
            {
                bindName = true;
                sb.append(_FINDER_COLUMN_NAME_NAME_2);
            }
            sb.append(_FINDER_COLUMN_NAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindName)
                {
                    queryPos.add(name);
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

    private static final String _FINDER_COLUMN_NAME_NAME_2 = "contract.name = ? AND ";
    private static final String _FINDER_COLUMN_NAME_NAME_3 = "(contract.name IS NULL OR contract.name = '') AND ";
    private static final String _FINDER_COLUMN_NAME_COMPANYID_2 = "contract.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the contracts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching contracts
     */
    @Override
    public List<Contract> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the contracts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @return the range of matching contracts
     */
    @Override
    public List<Contract> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the contracts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching contracts
     */
    @Override
    public List<Contract> findByCompanyId(long companyId, int start, int end, OrderByComparator<Contract> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the contracts where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching contracts
     */
    @Override
    public List<Contract> findByCompanyId(long companyId, int start, int end, OrderByComparator<Contract> orderByComparator, boolean useFinderCache)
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
        List<Contract> list = null;
        if (useFinderCache)
        {
            list = (List<Contract>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (Contract contract : list)
                {
                    if (companyId != contract.getCompanyId())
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
            sb.append(_SQL_SELECT_CONTRACT_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ContractModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<Contract>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    @Override
    public Contract findByCompanyId_First(long companyId, OrderByComparator<Contract> orderByComparator) throws NoSuchContractException
    {
        Contract contract = fetchByCompanyId_First(companyId, orderByComparator);
        if (contract != null)
        {
            return contract;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchContractException(sb.toString());
    }


    /**
     * Returns the first contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching contract, or <code>null</code> if a matching contract
     *         could not be found
     */
    @Override
    public Contract fetchByCompanyId_First(long companyId, OrderByComparator<Contract> orderByComparator)
    {
        List<Contract> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching contract
     * @throws NoSuchContractException if a matching contract could not be found
     */
    @Override
    public Contract findByCompanyId_Last(long companyId, OrderByComparator<Contract> orderByComparator) throws NoSuchContractException
    {
        Contract contract = fetchByCompanyId_Last(companyId, orderByComparator);
        if (contract != null)
        {
            return contract;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchContractException(sb.toString());
    }


    /**
     * Returns the last contract in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching contract, or <code>null</code> if a matching contract
     *         could not be found
     */
    @Override
    public Contract fetchByCompanyId_Last(long companyId, OrderByComparator<Contract> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<Contract> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the contracts before and after the current contract in the ordered set
     * where companyId = &#63;.
     *
     * @param contractIndex the primary key of the current contract
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next contract
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    @Override
    public Contract[] findByCompanyId_PrevAndNext(long contractIndex, long companyId, OrderByComparator<Contract> orderByComparator)
            throws NoSuchContractException
    {
        Contract contract = findByPrimaryKey(contractIndex);
        Session session = null;
        try
        {
            session = openSession();
            Contract[] array = new ContractImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, contract, companyId, orderByComparator, true);
            array[1] = contract;
            array[2] = getByCompanyId_PrevAndNext(session, contract, companyId, orderByComparator, false);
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


    protected Contract getByCompanyId_PrevAndNext(Session session, Contract contract, long companyId, OrderByComparator<Contract> orderByComparator,
            boolean previous)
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
        sb.append(_SQL_SELECT_CONTRACT_WHERE);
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
            sb.append(ContractModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(contract))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<Contract> list = query.list();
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
     * Removes all the contracts where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (Contract contract : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(contract);
        }
    }


    /**
     * Returns the number of contracts where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching contracts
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
            sb.append(_SQL_COUNT_CONTRACT_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "contract.companyId = ?";


    public ContractPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("contractIndex", "ContractIndex");
        dbColumnNames.put("name", "Name");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("tenure", "Tenure");
        dbColumnNames.put("availableFrom", "AvailableFrom");
        dbColumnNames.put("withdrawOn", "WithdrawOn");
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
        dbColumnNames.put("customNumField6", "CustomNumField6");
        dbColumnNames.put("customNumField7", "CustomNumField7");
        dbColumnNames.put("customNumField8", "CustomNumField8");
        dbColumnNames.put("customNumField9", "CustomNumField9");
        dbColumnNames.put("customNumField10", "CustomNumField10");
        dbColumnNames.put("customDate1", "CustomDate1");
        dbColumnNames.put("customDate2", "CustomDate2");
        dbColumnNames.put("customDate3", "CustomDate3");
        dbColumnNames.put("customDate4", "CustomDate4");
        dbColumnNames.put("customDate5", "CustomDate5");
        setDBColumnNames(dbColumnNames);
        setModelClass(Contract.class);
        setModelImplClass(ContractImpl.class);
        setModelPKClass(long.class);
        setTable(ContractTable.INSTANCE);
    }


    /**
     * Caches the contract in the entity cache if it is enabled.
     *
     * @param contract the contract
     */
    @Override
    public void cacheResult(Contract contract)
    {
        entityCache.putResult(ContractImpl.class, contract.getPrimaryKey(), contract);
        finderCache.putResult(_finderPathFetchByName, new Object[]{contract.getName(), contract.getCompanyId()}, contract);
    }


    /**
     * Caches the contracts in the entity cache if it is enabled.
     *
     * @param contracts the contracts
     */
    @Override
    public void cacheResult(List<Contract> contracts)
    {
        for (Contract contract : contracts)
        {
            if (entityCache.getResult(ContractImpl.class, contract.getPrimaryKey()) == null)
            {
                cacheResult(contract);
            }
        }
    }


    /**
     * Clears the cache for all contracts.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(ContractImpl.class);
        finderCache.clearCache(ContractImpl.class);
    }


    /**
     * Clears the cache for the contract.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(Contract contract)
    {
        entityCache.removeResult(ContractImpl.class, contract);
    }


    @Override
    public void clearCache(List<Contract> contracts)
    {
        for (Contract contract : contracts)
        {
            entityCache.removeResult(ContractImpl.class, contract);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(ContractImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(ContractImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(ContractModelImpl contractModelImpl)
    {
        Object[] args = new Object[]{contractModelImpl.getName(), contractModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountByName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByName, args, contractModelImpl);
    }


    /**
     * Creates a new contract with the primary key. Does not add the contract to the
     * database.
     *
     * @param contractIndex the primary key for the new contract
     * @return the new contract
     */
    @Override
    public Contract create(long contractIndex)
    {
        Contract contract = new ContractImpl();
        contract.setNew(true);
        contract.setPrimaryKey(contractIndex);
        contract.setCompanyId(CompanyThreadLocal.getCompanyId());
        return contract;
    }


    /**
     * Removes the contract with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract that was removed
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    @Override
    public Contract remove(long contractIndex) throws NoSuchContractException
    {
        return remove((Serializable) contractIndex);
    }


    /**
     * Removes the contract with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the contract
     * @return the contract that was removed
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    @Override
    public Contract remove(Serializable primaryKey) throws NoSuchContractException
    {
        Session session = null;
        try
        {
            session = openSession();
            Contract contract = (Contract) session.get(ContractImpl.class, primaryKey);
            if (contract == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchContractException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(contract);
        }
        catch (NoSuchContractException noSuchEntityException)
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
    protected Contract removeImpl(Contract contract)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(contract))
            {
                contract = (Contract) session.get(ContractImpl.class, contract.getPrimaryKeyObj());
            }
            if (contract != null)
            {
                session.delete(contract);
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
        if (contract != null)
        {
            clearCache(contract);
        }
        return contract;
    }


    @Override
    public Contract updateImpl(Contract contract)
    {
        boolean isNew = contract.isNew();
        if (!(contract instanceof ContractModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(contract.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(contract);
                throw new IllegalArgumentException("Implement ModelWrapper in contract proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom Contract implementation " + contract.getClass());
        }
        ContractModelImpl contractModelImpl = (ContractModelImpl) contract;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(contract);
            }
            else
            {
                contract = (Contract) session.merge(contract);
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
        entityCache.putResult(ContractImpl.class, contractModelImpl, false, true);
        cacheUniqueFindersCache(contractModelImpl);
        if (isNew)
        {
            contract.setNew(false);
        }
        contract.resetOriginalValues();
        return contract;
    }


    /**
     * Returns the contract with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the contract
     * @return the contract
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    @Override
    public Contract findByPrimaryKey(Serializable primaryKey) throws NoSuchContractException
    {
        Contract contract = fetchByPrimaryKey(primaryKey);
        if (contract == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchContractException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return contract;
    }


    /**
     * Returns the contract with the primary key or throws a
     * <code>NoSuchContractException</code> if it could not be found.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract
     * @throws NoSuchContractException if a contract with the primary key could not be
     *             found
     */
    @Override
    public Contract findByPrimaryKey(long contractIndex) throws NoSuchContractException
    {
        return findByPrimaryKey((Serializable) contractIndex);
    }


    /**
     * Returns the contract with the primary key or returns <code>null</code> if it could
     * not be found.
     *
     * @param contractIndex the primary key of the contract
     * @return the contract, or <code>null</code> if a contract with the primary key could
     *         not be found
     */
    @Override
    public Contract fetchByPrimaryKey(long contractIndex)
    {
        return fetchByPrimaryKey((Serializable) contractIndex);
    }


    /**
     * Returns all the contracts.
     *
     * @return the contracts
     */
    @Override
    public List<Contract> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @return the range of contracts
     */
    @Override
    public List<Contract> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of contracts
     */
    @Override
    public List<Contract> findAll(int start, int end, OrderByComparator<Contract> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the contracts.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ContractModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of contracts
     * @param end the upper bound of the range of contracts (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of contracts
     */
    @Override
    public List<Contract> findAll(int start, int end, OrderByComparator<Contract> orderByComparator, boolean useFinderCache)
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
        List<Contract> list = null;
        if (useFinderCache)
        {
            list = (List<Contract>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CONTRACT);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CONTRACT;
                sql = sql.concat(ContractModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<Contract>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the contracts from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (Contract contract : findAll())
        {
            remove(contract);
        }
    }


    /**
     * Returns the number of contracts.
     *
     * @return the number of contracts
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
                Query query = session.createQuery(_SQL_COUNT_CONTRACT);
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
        return "ContractIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CONTRACT;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ContractModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the contract persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ContractModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByName", new String[]{String.class.getName(), Long.class.getName()},
                new String[]{"Name", "companyId"}, true);
        _finderPathCountByName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"Name", "companyId"}, false);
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
        entityCache.removeCache(ContractImpl.class.getName());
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
    private static final String _SQL_SELECT_CONTRACT = "SELECT contract FROM Contract contract";
    private static final String _SQL_SELECT_CONTRACT_WHERE = "SELECT contract FROM Contract contract WHERE ";
    private static final String _SQL_COUNT_CONTRACT = "SELECT COUNT(contract) FROM Contract contract";
    private static final String _SQL_COUNT_CONTRACT_WHERE = "SELECT COUNT(contract) FROM Contract contract WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "contract.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No Contract exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No Contract exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ContractPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"contractIndex", "name", "description", "tenure",
            "availableFrom", "withdrawOn", "customField1", "customField2", "customField3", "customField4", "customField5", "customNumField1",
            "customNumField2", "customNumField3", "customNumField4", "customNumField5", "customNumField6", "customNumField7", "customNumField8",
            "customNumField9", "customNumField10", "customDate1", "customDate2", "customDate3", "customDate4", "customDate5"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ContractModelArgumentsResolver implements ArgumentsResolver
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
            ContractModelImpl contractModelImpl = (ContractModelImpl) baseModel;
            long columnBitmask = contractModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(contractModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= contractModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(contractModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ContractImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ContractTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ContractModelImpl contractModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = contractModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = contractModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}