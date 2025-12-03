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

import com.alepo.se.crm.subscriber.exception.NoSuchCustomerPasswordPolicyException;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicy;
import com.alepo.se.crm.subscriber.model.CustomerPasswordPolicyTable;
import com.alepo.se.crm.subscriber.model.impl.CustomerPasswordPolicyImpl;
import com.alepo.se.crm.subscriber.model.impl.CustomerPasswordPolicyModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.CustomerPasswordPolicyPersistence;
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
 * The persistence implementation for the customer password policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CustomerPasswordPolicyPersistence.class, BasePersistence.class})
public class CustomerPasswordPolicyPersistenceImpl extends BasePersistenceImpl<CustomerPasswordPolicy> implements CustomerPasswordPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CustomerPasswordPolicyUtil</code> to access the customer password policy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CustomerPasswordPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the customer password policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the customer password policies where companyId = &#63;.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @return the range of matching customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the customer password policies where companyId =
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomerPasswordPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the customer password policies where companyId =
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomerPasswordPolicy> orderByComparator, boolean useFinderCache)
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
        List<CustomerPasswordPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<CustomerPasswordPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CustomerPasswordPolicy customerPasswordPolicy : list)
                {
                    if (companyId != customerPasswordPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_CUSTOMERPASSWORDPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CustomerPasswordPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CustomerPasswordPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a matching customer password
     *             policy could not be found
     */
    @Override
    public CustomerPasswordPolicy findByCompanyId_First(long companyId, OrderByComparator<CustomerPasswordPolicy> orderByComparator)
            throws NoSuchCustomerPasswordPolicyException
    {
        CustomerPasswordPolicy customerPasswordPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (customerPasswordPolicy != null)
        {
            return customerPasswordPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomerPasswordPolicyException(sb.toString());
    }


    /**
     * Returns the first customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer password policy, or <code>null</code> if a
     *         matching customer password policy could not be found
     */
    @Override
    public CustomerPasswordPolicy fetchByCompanyId_First(long companyId, OrderByComparator<CustomerPasswordPolicy> orderByComparator)
    {
        List<CustomerPasswordPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a matching customer password
     *             policy could not be found
     */
    @Override
    public CustomerPasswordPolicy findByCompanyId_Last(long companyId, OrderByComparator<CustomerPasswordPolicy> orderByComparator)
            throws NoSuchCustomerPasswordPolicyException
    {
        CustomerPasswordPolicy customerPasswordPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (customerPasswordPolicy != null)
        {
            return customerPasswordPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomerPasswordPolicyException(sb.toString());
    }


    /**
     * Returns the last customer password policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer password policy, or <code>null</code> if a
     *         matching customer password policy could not be found
     */
    @Override
    public CustomerPasswordPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<CustomerPasswordPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CustomerPasswordPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the customer password policies before and after the current customer
     * password policy in the ordered set where companyId = &#63;.
     *
     * @param policyIndex the primary key of the current customer password policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    @Override
    public CustomerPasswordPolicy[] findByCompanyId_PrevAndNext(long policyIndex, long companyId,
            OrderByComparator<CustomerPasswordPolicy> orderByComparator) throws NoSuchCustomerPasswordPolicyException
    {
        CustomerPasswordPolicy customerPasswordPolicy = findByPrimaryKey(policyIndex);
        Session session = null;
        try
        {
            session = openSession();
            CustomerPasswordPolicy[] array = new CustomerPasswordPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, customerPasswordPolicy, companyId, orderByComparator, true);
            array[1] = customerPasswordPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, customerPasswordPolicy, companyId, orderByComparator, false);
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


    protected CustomerPasswordPolicy getByCompanyId_PrevAndNext(Session session, CustomerPasswordPolicy customerPasswordPolicy, long companyId,
            OrderByComparator<CustomerPasswordPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CUSTOMERPASSWORDPOLICY_WHERE);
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
            sb.append(CustomerPasswordPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(customerPasswordPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CustomerPasswordPolicy> list = query.list();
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
     * Removes all the customer password policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CustomerPasswordPolicy customerPasswordPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(customerPasswordPolicy);
        }
    }


    /**
     * Returns the number of customer password policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer password policies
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
            sb.append(_SQL_COUNT_CUSTOMERPASSWORDPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "customerPasswordPolicy.companyId = ?";


    public CustomerPasswordPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("policyIndex", "policyindex");
        dbColumnNames.put("uniquePasswordCount", "uniquepasswordcount");
        dbColumnNames.put("validityUnit", "validityunit");
        dbColumnNames.put("retryAttempts", "retryattempts");
        dbColumnNames.put("lockoutDuration", "lockoutduration");
        dbColumnNames.put("lockoutDurationUnit", "lockoutdurationunit");
        dbColumnNames.put("notificationEnabled", "notificationenabled");
        dbColumnNames.put("notificationPeriod", "notificationperiod");
        dbColumnNames.put("notificationPeriodUnit", "notificationperiodunit");
        setDBColumnNames(dbColumnNames);
        setModelClass(CustomerPasswordPolicy.class);
        setModelImplClass(CustomerPasswordPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(CustomerPasswordPolicyTable.INSTANCE);
    }


    /**
     * Caches the customer password policy in the entity cache if it is enabled.
     *
     * @param customerPasswordPolicy the customer password policy
     */
    @Override
    public void cacheResult(CustomerPasswordPolicy customerPasswordPolicy)
    {
        entityCache.putResult(CustomerPasswordPolicyImpl.class, customerPasswordPolicy.getPrimaryKey(), customerPasswordPolicy);
    }


    /**
     * Caches the customer password policies in the entity cache if it is enabled.
     *
     * @param customerPasswordPolicies the customer password policies
     */
    @Override
    public void cacheResult(List<CustomerPasswordPolicy> customerPasswordPolicies)
    {
        for (CustomerPasswordPolicy customerPasswordPolicy : customerPasswordPolicies)
        {
            if (entityCache.getResult(CustomerPasswordPolicyImpl.class, customerPasswordPolicy.getPrimaryKey()) == null)
            {
                cacheResult(customerPasswordPolicy);
            }
        }
    }


    /**
     * Clears the cache for all customer password policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(CustomerPasswordPolicyImpl.class);
        finderCache.clearCache(CustomerPasswordPolicyImpl.class);
    }


    /**
     * Clears the cache for the customer password policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CustomerPasswordPolicy customerPasswordPolicy)
    {
        entityCache.removeResult(CustomerPasswordPolicyImpl.class, customerPasswordPolicy);
    }


    @Override
    public void clearCache(List<CustomerPasswordPolicy> customerPasswordPolicies)
    {
        for (CustomerPasswordPolicy customerPasswordPolicy : customerPasswordPolicies)
        {
            entityCache.removeResult(CustomerPasswordPolicyImpl.class, customerPasswordPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(CustomerPasswordPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(CustomerPasswordPolicyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new customer password policy with the primary key. Does not add the
     * customer password policy to the database.
     *
     * @param policyIndex the primary key for the new customer password policy
     * @return the new customer password policy
     */
    @Override
    public CustomerPasswordPolicy create(long policyIndex)
    {
        CustomerPasswordPolicy customerPasswordPolicy = new CustomerPasswordPolicyImpl();
        customerPasswordPolicy.setNew(true);
        customerPasswordPolicy.setPrimaryKey(policyIndex);
        customerPasswordPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customerPasswordPolicy;
    }


    /**
     * Removes the customer password policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy that was removed
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    @Override
    public CustomerPasswordPolicy remove(long policyIndex) throws NoSuchCustomerPasswordPolicyException
    {
        return remove((Serializable) policyIndex);
    }


    /**
     * Removes the customer password policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the customer password policy
     * @return the customer password policy that was removed
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    @Override
    public CustomerPasswordPolicy remove(Serializable primaryKey) throws NoSuchCustomerPasswordPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            CustomerPasswordPolicy customerPasswordPolicy = (CustomerPasswordPolicy) session.get(CustomerPasswordPolicyImpl.class, primaryKey);
            if (customerPasswordPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCustomerPasswordPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(customerPasswordPolicy);
        }
        catch (NoSuchCustomerPasswordPolicyException noSuchEntityException)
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
    protected CustomerPasswordPolicy removeImpl(CustomerPasswordPolicy customerPasswordPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(customerPasswordPolicy))
            {
                customerPasswordPolicy = (CustomerPasswordPolicy) session.get(CustomerPasswordPolicyImpl.class,
                        customerPasswordPolicy.getPrimaryKeyObj());
            }
            if (customerPasswordPolicy != null)
            {
                session.delete(customerPasswordPolicy);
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
        if (customerPasswordPolicy != null)
        {
            clearCache(customerPasswordPolicy);
        }
        return customerPasswordPolicy;
    }


    @Override
    public CustomerPasswordPolicy updateImpl(CustomerPasswordPolicy customerPasswordPolicy)
    {
        boolean isNew = customerPasswordPolicy.isNew();
        if (!(customerPasswordPolicy instanceof CustomerPasswordPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(customerPasswordPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(customerPasswordPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in customerPasswordPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom CustomerPasswordPolicy implementation " + customerPasswordPolicy.getClass());
        }
        CustomerPasswordPolicyModelImpl customerPasswordPolicyModelImpl = (CustomerPasswordPolicyModelImpl) customerPasswordPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(customerPasswordPolicy);
            }
            else
            {
                customerPasswordPolicy = (CustomerPasswordPolicy) session.merge(customerPasswordPolicy);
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
        entityCache.putResult(CustomerPasswordPolicyImpl.class, customerPasswordPolicyModelImpl, false, true);
        if (isNew)
        {
            customerPasswordPolicy.setNew(false);
        }
        customerPasswordPolicy.resetOriginalValues();
        return customerPasswordPolicy;
    }


    /**
     * Returns the customer password policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the customer password policy
     * @return the customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    @Override
    public CustomerPasswordPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchCustomerPasswordPolicyException
    {
        CustomerPasswordPolicy customerPasswordPolicy = fetchByPrimaryKey(primaryKey);
        if (customerPasswordPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCustomerPasswordPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return customerPasswordPolicy;
    }


    /**
     * Returns the customer password policy with the primary key or throws a
     * <code>NoSuchCustomerPasswordPolicyException</code> if it could not be found.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy
     * @throws NoSuchCustomerPasswordPolicyException if a customer password policy with
     *             the primary key could not be found
     */
    @Override
    public CustomerPasswordPolicy findByPrimaryKey(long policyIndex) throws NoSuchCustomerPasswordPolicyException
    {
        return findByPrimaryKey((Serializable) policyIndex);
    }


    /**
     * Returns the customer password policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param policyIndex the primary key of the customer password policy
     * @return the customer password policy, or <code>null</code> if a customer password
     *         policy with the primary key could not be found
     */
    @Override
    public CustomerPasswordPolicy fetchByPrimaryKey(long policyIndex)
    {
        return fetchByPrimaryKey((Serializable) policyIndex);
    }


    /**
     * Returns all the customer password policies.
     *
     * @return the customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the customer password policies.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @return the range of customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the customer password policies.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findAll(int start, int end, OrderByComparator<CustomerPasswordPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the customer password policies.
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
     * <code>CustomerPasswordPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer password policies
     * @param end the upper bound of the range of customer password policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of customer password policies
     */
    @Override
    public List<CustomerPasswordPolicy> findAll(int start, int end, OrderByComparator<CustomerPasswordPolicy> orderByComparator,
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
        List<CustomerPasswordPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<CustomerPasswordPolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CUSTOMERPASSWORDPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CUSTOMERPASSWORDPOLICY;
                sql = sql.concat(CustomerPasswordPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CustomerPasswordPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the customer password policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CustomerPasswordPolicy customerPasswordPolicy : findAll())
        {
            remove(customerPasswordPolicy);
        }
    }


    /**
     * Returns the number of customer password policies.
     *
     * @return the number of customer password policies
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
                Query query = session.createQuery(_SQL_COUNT_CUSTOMERPASSWORDPOLICY);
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
        return "policyindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CUSTOMERPASSWORDPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CustomerPasswordPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the customer password policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CustomerPasswordPolicyModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(CustomerPasswordPolicyImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_CUSTOMERPASSWORDPOLICY = "SELECT customerPasswordPolicy FROM CustomerPasswordPolicy customerPasswordPolicy";
    private static final String _SQL_SELECT_CUSTOMERPASSWORDPOLICY_WHERE = "SELECT customerPasswordPolicy FROM CustomerPasswordPolicy customerPasswordPolicy WHERE ";
    private static final String _SQL_COUNT_CUSTOMERPASSWORDPOLICY = "SELECT COUNT(customerPasswordPolicy) FROM CustomerPasswordPolicy customerPasswordPolicy";
    private static final String _SQL_COUNT_CUSTOMERPASSWORDPOLICY_WHERE = "SELECT COUNT(customerPasswordPolicy) FROM CustomerPasswordPolicy customerPasswordPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "customerPasswordPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CustomerPasswordPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CustomerPasswordPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CustomerPasswordPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"policyIndex", "uniquePasswordCount", "validityUnit",
            "retryAttempts", "lockoutDuration", "lockoutDurationUnit", "notificationEnabled", "notificationPeriod", "notificationPeriodUnit"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CustomerPasswordPolicyModelArgumentsResolver implements ArgumentsResolver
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
            CustomerPasswordPolicyModelImpl customerPasswordPolicyModelImpl = (CustomerPasswordPolicyModelImpl) baseModel;
            long columnBitmask = customerPasswordPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(customerPasswordPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= customerPasswordPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(customerPasswordPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CustomerPasswordPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CustomerPasswordPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CustomerPasswordPolicyModelImpl customerPasswordPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = customerPasswordPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = customerPasswordPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}