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

import com.alepo.se.crm.subscriber.exception.NoSuchCustomerViewHistoryTabException;
import com.alepo.se.crm.subscriber.model.CustomerViewHistoryTab;
import com.alepo.se.crm.subscriber.model.CustomerViewHistoryTabTable;
import com.alepo.se.crm.subscriber.model.impl.CustomerViewHistoryTabImpl;
import com.alepo.se.crm.subscriber.model.impl.CustomerViewHistoryTabModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.CustomerViewHistoryTabPersistence;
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

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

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
 * The persistence implementation for the customer view history tab service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CustomerViewHistoryTabPersistence.class, BasePersistence.class})
public class CustomerViewHistoryTabPersistenceImpl extends BasePersistenceImpl<CustomerViewHistoryTab> implements CustomerViewHistoryTabPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CustomerViewHistoryTabUtil</code> to access the customer view history tab
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CustomerViewHistoryTabImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the customer view history tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the customer view history tabs where companyId = &#63;.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @return the range of matching customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the customer view history tabs where companyId =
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the customer view history tabs where companyId =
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findByCompanyId(long companyId, int start, int end,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator, boolean useFinderCache)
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
        List<CustomerViewHistoryTab> list = null;
        if (useFinderCache)
        {
            list = (List<CustomerViewHistoryTab>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (CustomerViewHistoryTab customerViewHistoryTab : list)
                {
                    if (companyId != customerViewHistoryTab.getCompanyId())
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
            sb.append(_SQL_SELECT_CUSTOMERVIEWHISTORYTAB_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(CustomerViewHistoryTabModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<CustomerViewHistoryTab>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a matching customer view history
     *             tab could not be found
     */
    @Override
    public CustomerViewHistoryTab findByCompanyId_First(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
            throws NoSuchCustomerViewHistoryTabException
    {
        CustomerViewHistoryTab customerViewHistoryTab = fetchByCompanyId_First(companyId, orderByComparator);
        if (customerViewHistoryTab != null)
        {
            return customerViewHistoryTab;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomerViewHistoryTabException(sb.toString());
    }


    /**
     * Returns the first customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching customer view history tab, or <code>null</code> if a
     *         matching customer view history tab could not be found
     */
    @Override
    public CustomerViewHistoryTab fetchByCompanyId_First(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        List<CustomerViewHistoryTab> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a matching customer view history
     *             tab could not be found
     */
    @Override
    public CustomerViewHistoryTab findByCompanyId_Last(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
            throws NoSuchCustomerViewHistoryTabException
    {
        CustomerViewHistoryTab customerViewHistoryTab = fetchByCompanyId_Last(companyId, orderByComparator);
        if (customerViewHistoryTab != null)
        {
            return customerViewHistoryTab;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchCustomerViewHistoryTabException(sb.toString());
    }


    /**
     * Returns the last customer view history tab in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching customer view history tab, or <code>null</code> if a
     *         matching customer view history tab could not be found
     */
    @Override
    public CustomerViewHistoryTab fetchByCompanyId_Last(long companyId, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<CustomerViewHistoryTab> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the customer view history tabs before and after the current customer view
     * history tab in the ordered set where companyId = &#63;.
     *
     * @param tabIndex the primary key of the current customer view history tab
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    @Override
    public CustomerViewHistoryTab[] findByCompanyId_PrevAndNext(long tabIndex, long companyId,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator) throws NoSuchCustomerViewHistoryTabException
    {
        CustomerViewHistoryTab customerViewHistoryTab = findByPrimaryKey(tabIndex);
        Session session = null;
        try
        {
            session = openSession();
            CustomerViewHistoryTab[] array = new CustomerViewHistoryTabImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, customerViewHistoryTab, companyId, orderByComparator, true);
            array[1] = customerViewHistoryTab;
            array[2] = getByCompanyId_PrevAndNext(session, customerViewHistoryTab, companyId, orderByComparator, false);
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


    protected CustomerViewHistoryTab getByCompanyId_PrevAndNext(Session session, CustomerViewHistoryTab customerViewHistoryTab, long companyId,
            OrderByComparator<CustomerViewHistoryTab> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_CUSTOMERVIEWHISTORYTAB_WHERE);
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
            sb.append(CustomerViewHistoryTabModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(customerViewHistoryTab))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<CustomerViewHistoryTab> list = query.list();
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
     * Removes all the customer view history tabs where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (CustomerViewHistoryTab customerViewHistoryTab : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(customerViewHistoryTab);
        }
    }


    /**
     * Returns the number of customer view history tabs where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching customer view history tabs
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
            sb.append(_SQL_COUNT_CUSTOMERVIEWHISTORYTAB_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "customerViewHistoryTab.companyId = ?";


    public CustomerViewHistoryTabPersistenceImpl()
    {
        setModelClass(CustomerViewHistoryTab.class);
        setModelImplClass(CustomerViewHistoryTabImpl.class);
        setModelPKClass(long.class);
        setTable(CustomerViewHistoryTabTable.INSTANCE);
    }


    /**
     * Caches the customer view history tab in the entity cache if it is enabled.
     *
     * @param customerViewHistoryTab the customer view history tab
     */
    @Override
    public void cacheResult(CustomerViewHistoryTab customerViewHistoryTab)
    {
        entityCache.putResult(CustomerViewHistoryTabImpl.class, customerViewHistoryTab.getPrimaryKey(), customerViewHistoryTab);
    }


    /**
     * Caches the customer view history tabs in the entity cache if it is enabled.
     *
     * @param customerViewHistoryTabs the customer view history tabs
     */
    @Override
    public void cacheResult(List<CustomerViewHistoryTab> customerViewHistoryTabs)
    {
        for (CustomerViewHistoryTab customerViewHistoryTab : customerViewHistoryTabs)
        {
            if (entityCache.getResult(CustomerViewHistoryTabImpl.class, customerViewHistoryTab.getPrimaryKey()) == null)
            {
                cacheResult(customerViewHistoryTab);
            }
        }
    }


    /**
     * Clears the cache for all customer view history tabs.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(CustomerViewHistoryTabImpl.class);
        finderCache.clearCache(CustomerViewHistoryTabImpl.class);
    }


    /**
     * Clears the cache for the customer view history tab.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CustomerViewHistoryTab customerViewHistoryTab)
    {
        entityCache.removeResult(CustomerViewHistoryTabImpl.class, customerViewHistoryTab);
    }


    @Override
    public void clearCache(List<CustomerViewHistoryTab> customerViewHistoryTabs)
    {
        for (CustomerViewHistoryTab customerViewHistoryTab : customerViewHistoryTabs)
        {
            entityCache.removeResult(CustomerViewHistoryTabImpl.class, customerViewHistoryTab);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(CustomerViewHistoryTabImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(CustomerViewHistoryTabImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new customer view history tab with the primary key. Does not add the
     * customer view history tab to the database.
     *
     * @param tabIndex the primary key for the new customer view history tab
     * @return the new customer view history tab
     */
    @Override
    public CustomerViewHistoryTab create(long tabIndex)
    {
        CustomerViewHistoryTab customerViewHistoryTab = new CustomerViewHistoryTabImpl();
        customerViewHistoryTab.setNew(true);
        customerViewHistoryTab.setPrimaryKey(tabIndex);
        customerViewHistoryTab.setCompanyId(CompanyThreadLocal.getCompanyId());
        return customerViewHistoryTab;
    }


    /**
     * Removes the customer view history tab with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab that was removed
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    @Override
    public CustomerViewHistoryTab remove(long tabIndex) throws NoSuchCustomerViewHistoryTabException
    {
        return remove((Serializable) tabIndex);
    }


    /**
     * Removes the customer view history tab with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the customer view history tab
     * @return the customer view history tab that was removed
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    @Override
    public CustomerViewHistoryTab remove(Serializable primaryKey) throws NoSuchCustomerViewHistoryTabException
    {
        Session session = null;
        try
        {
            session = openSession();
            CustomerViewHistoryTab customerViewHistoryTab = (CustomerViewHistoryTab) session.get(CustomerViewHistoryTabImpl.class, primaryKey);
            if (customerViewHistoryTab == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCustomerViewHistoryTabException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(customerViewHistoryTab);
        }
        catch (NoSuchCustomerViewHistoryTabException noSuchEntityException)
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
    protected CustomerViewHistoryTab removeImpl(CustomerViewHistoryTab customerViewHistoryTab)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(customerViewHistoryTab))
            {
                customerViewHistoryTab = (CustomerViewHistoryTab) session.get(CustomerViewHistoryTabImpl.class,
                        customerViewHistoryTab.getPrimaryKeyObj());
            }
            if (customerViewHistoryTab != null)
            {
                session.delete(customerViewHistoryTab);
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
        if (customerViewHistoryTab != null)
        {
            clearCache(customerViewHistoryTab);
        }
        return customerViewHistoryTab;
    }


    @Override
    public CustomerViewHistoryTab updateImpl(CustomerViewHistoryTab customerViewHistoryTab)
    {
        boolean isNew = customerViewHistoryTab.isNew();
        if (!(customerViewHistoryTab instanceof CustomerViewHistoryTabModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(customerViewHistoryTab.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(customerViewHistoryTab);
                throw new IllegalArgumentException("Implement ModelWrapper in customerViewHistoryTab proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom CustomerViewHistoryTab implementation " + customerViewHistoryTab.getClass());
        }
        CustomerViewHistoryTabModelImpl customerViewHistoryTabModelImpl = (CustomerViewHistoryTabModelImpl) customerViewHistoryTab;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(customerViewHistoryTab);
            }
            else
            {
                customerViewHistoryTab = (CustomerViewHistoryTab) session.merge(customerViewHistoryTab);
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
        entityCache.putResult(CustomerViewHistoryTabImpl.class, customerViewHistoryTabModelImpl, false, true);
        if (isNew)
        {
            customerViewHistoryTab.setNew(false);
        }
        customerViewHistoryTab.resetOriginalValues();
        return customerViewHistoryTab;
    }


    /**
     * Returns the customer view history tab with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the customer view history tab
     * @return the customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    @Override
    public CustomerViewHistoryTab findByPrimaryKey(Serializable primaryKey) throws NoSuchCustomerViewHistoryTabException
    {
        CustomerViewHistoryTab customerViewHistoryTab = fetchByPrimaryKey(primaryKey);
        if (customerViewHistoryTab == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCustomerViewHistoryTabException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return customerViewHistoryTab;
    }


    /**
     * Returns the customer view history tab with the primary key or throws a
     * <code>NoSuchCustomerViewHistoryTabException</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab
     * @throws NoSuchCustomerViewHistoryTabException if a customer view history tab with
     *             the primary key could not be found
     */
    @Override
    public CustomerViewHistoryTab findByPrimaryKey(long tabIndex) throws NoSuchCustomerViewHistoryTabException
    {
        return findByPrimaryKey((Serializable) tabIndex);
    }


    /**
     * Returns the customer view history tab with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param tabIndex the primary key of the customer view history tab
     * @return the customer view history tab, or <code>null</code> if a customer view
     *         history tab with the primary key could not be found
     */
    @Override
    public CustomerViewHistoryTab fetchByPrimaryKey(long tabIndex)
    {
        return fetchByPrimaryKey((Serializable) tabIndex);
    }


    /**
     * Returns all the customer view history tabs.
     *
     * @return the customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the customer view history tabs.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @return the range of customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the customer view history tabs.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findAll(int start, int end, OrderByComparator<CustomerViewHistoryTab> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the customer view history tabs.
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
     * <code>CustomerViewHistoryTabModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of customer view history tabs
     * @param end the upper bound of the range of customer view history tabs (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of customer view history tabs
     */
    @Override
    public List<CustomerViewHistoryTab> findAll(int start, int end, OrderByComparator<CustomerViewHistoryTab> orderByComparator,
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
        List<CustomerViewHistoryTab> list = null;
        if (useFinderCache)
        {
            list = (List<CustomerViewHistoryTab>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CUSTOMERVIEWHISTORYTAB);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CUSTOMERVIEWHISTORYTAB;
                sql = sql.concat(CustomerViewHistoryTabModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CustomerViewHistoryTab>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the customer view history tabs from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CustomerViewHistoryTab customerViewHistoryTab : findAll())
        {
            remove(customerViewHistoryTab);
        }
    }


    /**
     * Returns the number of customer view history tabs.
     *
     * @return the number of customer view history tabs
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
                Query query = session.createQuery(_SQL_COUNT_CUSTOMERVIEWHISTORYTAB);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "tabIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CUSTOMERVIEWHISTORYTAB;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CustomerViewHistoryTabModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the customer view history tab persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CustomerViewHistoryTabModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(CustomerViewHistoryTabImpl.class.getName());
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
    private static final String _SQL_SELECT_CUSTOMERVIEWHISTORYTAB = "SELECT customerViewHistoryTab FROM CustomerViewHistoryTab customerViewHistoryTab";
    private static final String _SQL_SELECT_CUSTOMERVIEWHISTORYTAB_WHERE = "SELECT customerViewHistoryTab FROM CustomerViewHistoryTab customerViewHistoryTab WHERE ";
    private static final String _SQL_COUNT_CUSTOMERVIEWHISTORYTAB = "SELECT COUNT(customerViewHistoryTab) FROM CustomerViewHistoryTab customerViewHistoryTab";
    private static final String _SQL_COUNT_CUSTOMERVIEWHISTORYTAB_WHERE = "SELECT COUNT(customerViewHistoryTab) FROM CustomerViewHistoryTab customerViewHistoryTab WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "customerViewHistoryTab.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CustomerViewHistoryTab exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CustomerViewHistoryTab exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CustomerViewHistoryTabPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CustomerViewHistoryTabModelArgumentsResolver implements ArgumentsResolver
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
            CustomerViewHistoryTabModelImpl customerViewHistoryTabModelImpl = (CustomerViewHistoryTabModelImpl) baseModel;
            long columnBitmask = customerViewHistoryTabModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(customerViewHistoryTabModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= customerViewHistoryTabModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(customerViewHistoryTabModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CustomerViewHistoryTabImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CustomerViewHistoryTabTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CustomerViewHistoryTabModelImpl customerViewHistoryTabModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = customerViewHistoryTabModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = customerViewHistoryTabModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}