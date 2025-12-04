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

import com.alepo.se.crm.pc.exception.NoSuchDiscountPoliciesException;
import com.alepo.se.crm.pc.model.DiscountPolicies;
import com.alepo.se.crm.pc.model.DiscountPoliciesTable;
import com.alepo.se.crm.pc.model.impl.DiscountPoliciesImpl;
import com.alepo.se.crm.pc.model.impl.DiscountPoliciesModelImpl;
import com.alepo.se.crm.pc.service.persistence.DiscountPoliciesPersistence;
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
 * The persistence implementation for the discount policies service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {DiscountPoliciesPersistence.class, BasePersistence.class})
public class DiscountPoliciesPersistenceImpl extends BasePersistenceImpl<DiscountPolicies> implements DiscountPoliciesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>DiscountPoliciesUtil</code> to access the discount policies persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = DiscountPoliciesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchBydiscountPolicyName;
    private FinderPath _finderPathCountBydiscountPolicyName;


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or throws a <code>NoSuchDiscountPoliciesException</code> if it could not be
     * found.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    @Override
    public DiscountPolicies findBydiscountPolicyName(String discountPolicyName, long companyId) throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = fetchBydiscountPolicyName(discountPolicyName, companyId);
        if (discountPolicies == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("discountPolicyName=");
            sb.append(discountPolicyName);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchDiscountPoliciesException(sb.toString());
        }
        return discountPolicies;
    }


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    @Override
    public DiscountPolicies fetchBydiscountPolicyName(String discountPolicyName, long companyId)
    {
        return fetchBydiscountPolicyName(discountPolicyName, companyId, true);
    }


    /**
     * Returns the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    @Override
    public DiscountPolicies fetchBydiscountPolicyName(String discountPolicyName, long companyId, boolean useFinderCache)
    {
        discountPolicyName = Objects.toString(discountPolicyName, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{discountPolicyName, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchBydiscountPolicyName, finderArgs);
        }
        if (result instanceof DiscountPolicies)
        {
            DiscountPolicies discountPolicies = (DiscountPolicies) result;
            if (!Objects.equals(discountPolicyName, discountPolicies.getDiscountPolicyName()) || (companyId != discountPolicies.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_DISCOUNTPOLICIES_WHERE);
            boolean bindDiscountPolicyName = false;
            if (discountPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_DISCOUNTPOLICYNAME_DISCOUNTPOLICYNAME_3);
            }
            else
            {
                bindDiscountPolicyName = true;
                sb.append(_FINDER_COLUMN_DISCOUNTPOLICYNAME_DISCOUNTPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_DISCOUNTPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindDiscountPolicyName)
                {
                    queryPos.add(discountPolicyName);
                }
                queryPos.add(companyId);
                List<DiscountPolicies> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchBydiscountPolicyName, finderArgs, list);
                    }
                }
                else
                {
                    DiscountPolicies discountPolicies = list.get(0);
                    result = discountPolicies;
                    cacheResult(discountPolicies);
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
            return (DiscountPolicies) result;
        }
    }


    /**
     * Removes the discount policies where discountPolicyName = &#63; and companyId =
     * &#63; from the database.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the discount policies that was removed
     */
    @Override
    public DiscountPolicies removeBydiscountPolicyName(String discountPolicyName, long companyId) throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = findBydiscountPolicyName(discountPolicyName, companyId);
        return remove(discountPolicies);
    }


    /**
     * Returns the number of discount policieses where discountPolicyName = &#63; and
     * companyId = &#63;.
     *
     * @param discountPolicyName the discount policy name
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    @Override
    public int countBydiscountPolicyName(String discountPolicyName, long companyId)
    {
        discountPolicyName = Objects.toString(discountPolicyName, "");
        FinderPath finderPath = _finderPathCountBydiscountPolicyName;
        Object[] finderArgs = new Object[]{discountPolicyName, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_DISCOUNTPOLICIES_WHERE);
            boolean bindDiscountPolicyName = false;
            if (discountPolicyName.isEmpty())
            {
                sb.append(_FINDER_COLUMN_DISCOUNTPOLICYNAME_DISCOUNTPOLICYNAME_3);
            }
            else
            {
                bindDiscountPolicyName = true;
                sb.append(_FINDER_COLUMN_DISCOUNTPOLICYNAME_DISCOUNTPOLICYNAME_2);
            }
            sb.append(_FINDER_COLUMN_DISCOUNTPOLICYNAME_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindDiscountPolicyName)
                {
                    queryPos.add(discountPolicyName);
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

    private static final String _FINDER_COLUMN_DISCOUNTPOLICYNAME_DISCOUNTPOLICYNAME_2 = "discountPolicies.discountPolicyName = ? AND ";
    private static final String _FINDER_COLUMN_DISCOUNTPOLICYNAME_DISCOUNTPOLICYNAME_3 = "(discountPolicies.discountPolicyName IS NULL OR discountPolicies.discountPolicyName = '') AND ";
    private static final String _FINDER_COLUMN_DISCOUNTPOLICYNAME_COMPANYID_2 = "discountPolicies.companyId = ?";
    private FinderPath _finderPathFetchBydiscountPoliciesByNoOfRentals;
    private FinderPath _finderPathCountBydiscountPoliciesByNoOfRentals;


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * throws a <code>NoSuchDiscountPoliciesException</code> if it could not be found.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    @Override
    public DiscountPolicies findBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId) throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = fetchBydiscountPoliciesByNoOfRentals(noOfRentals, companyId);
        if (discountPolicies == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("noOfRentals=");
            sb.append(noOfRentals);
            sb.append(", companyId=");
            sb.append(companyId);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchDiscountPoliciesException(sb.toString());
        }
        return discountPolicies;
    }


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found. Uses the finder cache.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    @Override
    public DiscountPolicies fetchBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId)
    {
        return fetchBydiscountPoliciesByNoOfRentals(noOfRentals, companyId, true);
    }


    /**
     * Returns the discount policies where noOfRentals = &#63; and companyId = &#63; or
     * returns <code>null</code> if it could not be found, optionally using the finder
     * cache.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @param useFinderCache whether to use the finder cache
     * @return the matching discount policies, or <code>null</code> if a matching discount
     *         policies could not be found
     */
    @Override
    public DiscountPolicies fetchBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId, boolean useFinderCache)
    {
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{noOfRentals, companyId};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchBydiscountPoliciesByNoOfRentals, finderArgs);
        }
        if (result instanceof DiscountPolicies)
        {
            DiscountPolicies discountPolicies = (DiscountPolicies) result;
            if ((noOfRentals != discountPolicies.getNoOfRentals()) || (companyId != discountPolicies.getCompanyId()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_DISCOUNTPOLICIES_WHERE);
            sb.append(_FINDER_COLUMN_DISCOUNTPOLICIESBYNOOFRENTALS_NOOFRENTALS_2);
            sb.append(_FINDER_COLUMN_DISCOUNTPOLICIESBYNOOFRENTALS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(noOfRentals);
                queryPos.add(companyId);
                List<DiscountPolicies> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchBydiscountPoliciesByNoOfRentals, finderArgs, list);
                    }
                }
                else
                {
                    DiscountPolicies discountPolicies = list.get(0);
                    result = discountPolicies;
                    cacheResult(discountPolicies);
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
            return (DiscountPolicies) result;
        }
    }


    /**
     * Removes the discount policies where noOfRentals = &#63; and companyId = &#63; from
     * the database.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the discount policies that was removed
     */
    @Override
    public DiscountPolicies removeBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId) throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = findBydiscountPoliciesByNoOfRentals(noOfRentals, companyId);
        return remove(discountPolicies);
    }


    /**
     * Returns the number of discount policieses where noOfRentals = &#63; and companyId =
     * &#63;.
     *
     * @param noOfRentals the no of rentals
     * @param companyId the company ID
     * @return the number of matching discount policieses
     */
    @Override
    public int countBydiscountPoliciesByNoOfRentals(int noOfRentals, long companyId)
    {
        FinderPath finderPath = _finderPathCountBydiscountPoliciesByNoOfRentals;
        Object[] finderArgs = new Object[]{noOfRentals, companyId};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_DISCOUNTPOLICIES_WHERE);
            sb.append(_FINDER_COLUMN_DISCOUNTPOLICIESBYNOOFRENTALS_NOOFRENTALS_2);
            sb.append(_FINDER_COLUMN_DISCOUNTPOLICIESBYNOOFRENTALS_COMPANYID_2);
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(noOfRentals);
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

    private static final String _FINDER_COLUMN_DISCOUNTPOLICIESBYNOOFRENTALS_NOOFRENTALS_2 = "discountPolicies.noOfRentals = ? AND ";
    private static final String _FINDER_COLUMN_DISCOUNTPOLICIESBYNOOFRENTALS_COMPANYID_2 = "discountPolicies.companyId = ?";
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the discount policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching discount policieses
     */
    @Override
    public List<DiscountPolicies> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of matching discount policieses
     */
    @Override
    public List<DiscountPolicies> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching discount policieses
     */
    @Override
    public List<DiscountPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the discount policieses where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching discount policieses
     */
    @Override
    public List<DiscountPolicies> findByCompanyId(long companyId, int start, int end, OrderByComparator<DiscountPolicies> orderByComparator,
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
        List<DiscountPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<DiscountPolicies>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (DiscountPolicies discountPolicies : list)
                {
                    if (companyId != discountPolicies.getCompanyId())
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
            sb.append(_SQL_SELECT_DISCOUNTPOLICIES_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(DiscountPoliciesModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<DiscountPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    @Override
    public DiscountPolicies findByCompanyId_First(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
            throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = fetchByCompanyId_First(companyId, orderByComparator);
        if (discountPolicies != null)
        {
            return discountPolicies;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDiscountPoliciesException(sb.toString());
    }


    /**
     * Returns the first discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching discount policies, or <code>null</code> if a matching
     *         discount policies could not be found
     */
    @Override
    public DiscountPolicies fetchByCompanyId_First(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        List<DiscountPolicies> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching discount policies
     * @throws NoSuchDiscountPoliciesException if a matching discount policies could not
     *             be found
     */
    @Override
    public DiscountPolicies findByCompanyId_Last(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
            throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = fetchByCompanyId_Last(companyId, orderByComparator);
        if (discountPolicies != null)
        {
            return discountPolicies;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchDiscountPoliciesException(sb.toString());
    }


    /**
     * Returns the last discount policies in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching discount policies, or <code>null</code> if a matching
     *         discount policies could not be found
     */
    @Override
    public DiscountPolicies fetchByCompanyId_Last(long companyId, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<DiscountPolicies> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the discount policieses before and after the current discount policies in
     * the ordered set where companyId = &#63;.
     *
     * @param discountPolicyIndex the primary key of the current discount policies
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    @Override
    public DiscountPolicies[] findByCompanyId_PrevAndNext(long discountPolicyIndex, long companyId,
            OrderByComparator<DiscountPolicies> orderByComparator) throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = findByPrimaryKey(discountPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            DiscountPolicies[] array = new DiscountPoliciesImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, discountPolicies, companyId, orderByComparator, true);
            array[1] = discountPolicies;
            array[2] = getByCompanyId_PrevAndNext(session, discountPolicies, companyId, orderByComparator, false);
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


    protected DiscountPolicies getByCompanyId_PrevAndNext(Session session, DiscountPolicies discountPolicies, long companyId,
            OrderByComparator<DiscountPolicies> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_DISCOUNTPOLICIES_WHERE);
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
            sb.append(DiscountPoliciesModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(discountPolicies))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<DiscountPolicies> list = query.list();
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
     * Removes all the discount policieses where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (DiscountPolicies discountPolicies : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(discountPolicies);
        }
    }


    /**
     * Returns the number of discount policieses where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching discount policieses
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
            sb.append(_SQL_COUNT_DISCOUNTPOLICIES_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "discountPolicies.companyId = ?";


    public DiscountPoliciesPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("discountPolicyIndex", "DiscountPolicyIndex");
        dbColumnNames.put("discountPolicyName", "DiscountPolicyName");
        dbColumnNames.put("active", "Active");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("referralCount", "ReferralCount");
        dbColumnNames.put("percentDiscount", "PercentDiscount");
        dbColumnNames.put("fixedDiscount", "FixedDiscount");
        dbColumnNames.put("promotionOfferId", "PromotionOfferId");
        dbColumnNames.put("noOfRentals", "NoOfRentals");
        dbColumnNames.put("offerDetails", "OfferDetails");
        dbColumnNames.put("prorateFlatDiscount", "PRORATEFLATDISCOUNT");
        dbColumnNames.put("startDate", "StartDate");
        dbColumnNames.put("endDate", "EndDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(DiscountPolicies.class);
        setModelImplClass(DiscountPoliciesImpl.class);
        setModelPKClass(long.class);
        setTable(DiscountPoliciesTable.INSTANCE);
    }


    /**
     * Caches the discount policies in the entity cache if it is enabled.
     *
     * @param discountPolicies the discount policies
     */
    @Override
    public void cacheResult(DiscountPolicies discountPolicies)
    {
        entityCache.putResult(DiscountPoliciesImpl.class, discountPolicies.getPrimaryKey(), discountPolicies);
        finderCache.putResult(_finderPathFetchBydiscountPolicyName,
                new Object[]{discountPolicies.getDiscountPolicyName(), discountPolicies.getCompanyId()}, discountPolicies);
        finderCache.putResult(_finderPathFetchBydiscountPoliciesByNoOfRentals,
                new Object[]{discountPolicies.getNoOfRentals(), discountPolicies.getCompanyId()}, discountPolicies);
    }


    /**
     * Caches the discount policieses in the entity cache if it is enabled.
     *
     * @param discountPolicieses the discount policieses
     */
    @Override
    public void cacheResult(List<DiscountPolicies> discountPolicieses)
    {
        for (DiscountPolicies discountPolicies : discountPolicieses)
        {
            if (entityCache.getResult(DiscountPoliciesImpl.class, discountPolicies.getPrimaryKey()) == null)
            {
                cacheResult(discountPolicies);
            }
        }
    }


    /**
     * Clears the cache for all discount policieses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(DiscountPoliciesImpl.class);
        finderCache.clearCache(DiscountPoliciesImpl.class);
    }


    /**
     * Clears the cache for the discount policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(DiscountPolicies discountPolicies)
    {
        entityCache.removeResult(DiscountPoliciesImpl.class, discountPolicies);
    }


    @Override
    public void clearCache(List<DiscountPolicies> discountPolicieses)
    {
        for (DiscountPolicies discountPolicies : discountPolicieses)
        {
            entityCache.removeResult(DiscountPoliciesImpl.class, discountPolicies);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(DiscountPoliciesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(DiscountPoliciesImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(DiscountPoliciesModelImpl discountPoliciesModelImpl)
    {
        Object[] args = new Object[]{discountPoliciesModelImpl.getDiscountPolicyName(), discountPoliciesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountBydiscountPolicyName, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchBydiscountPolicyName, args, discountPoliciesModelImpl);
        args = new Object[]{discountPoliciesModelImpl.getNoOfRentals(), discountPoliciesModelImpl.getCompanyId()};
        finderCache.putResult(_finderPathCountBydiscountPoliciesByNoOfRentals, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchBydiscountPoliciesByNoOfRentals, args, discountPoliciesModelImpl);
    }


    /**
     * Creates a new discount policies with the primary key. Does not add the discount
     * policies to the database.
     *
     * @param discountPolicyIndex the primary key for the new discount policies
     * @return the new discount policies
     */
    @Override
    public DiscountPolicies create(long discountPolicyIndex)
    {
        DiscountPolicies discountPolicies = new DiscountPoliciesImpl();
        discountPolicies.setNew(true);
        discountPolicies.setPrimaryKey(discountPolicyIndex);
        discountPolicies.setCompanyId(CompanyThreadLocal.getCompanyId());
        return discountPolicies;
    }


    /**
     * Removes the discount policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies that was removed
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    @Override
    public DiscountPolicies remove(long discountPolicyIndex) throws NoSuchDiscountPoliciesException
    {
        return remove((Serializable) discountPolicyIndex);
    }


    /**
     * Removes the discount policies with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the discount policies
     * @return the discount policies that was removed
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    @Override
    public DiscountPolicies remove(Serializable primaryKey) throws NoSuchDiscountPoliciesException
    {
        Session session = null;
        try
        {
            session = openSession();
            DiscountPolicies discountPolicies = (DiscountPolicies) session.get(DiscountPoliciesImpl.class, primaryKey);
            if (discountPolicies == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchDiscountPoliciesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(discountPolicies);
        }
        catch (NoSuchDiscountPoliciesException noSuchEntityException)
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
    protected DiscountPolicies removeImpl(DiscountPolicies discountPolicies)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(discountPolicies))
            {
                discountPolicies = (DiscountPolicies) session.get(DiscountPoliciesImpl.class, discountPolicies.getPrimaryKeyObj());
            }
            if (discountPolicies != null)
            {
                session.delete(discountPolicies);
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
        if (discountPolicies != null)
        {
            clearCache(discountPolicies);
        }
        return discountPolicies;
    }


    @Override
    public DiscountPolicies updateImpl(DiscountPolicies discountPolicies)
    {
        boolean isNew = discountPolicies.isNew();
        if (!(discountPolicies instanceof DiscountPoliciesModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(discountPolicies.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(discountPolicies);
                throw new IllegalArgumentException("Implement ModelWrapper in discountPolicies proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom DiscountPolicies implementation " + discountPolicies.getClass());
        }
        DiscountPoliciesModelImpl discountPoliciesModelImpl = (DiscountPoliciesModelImpl) discountPolicies;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(discountPolicies);
            }
            else
            {
                discountPolicies = (DiscountPolicies) session.merge(discountPolicies);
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
        entityCache.putResult(DiscountPoliciesImpl.class, discountPoliciesModelImpl, false, true);
        cacheUniqueFindersCache(discountPoliciesModelImpl);
        if (isNew)
        {
            discountPolicies.setNew(false);
        }
        discountPolicies.resetOriginalValues();
        return discountPolicies;
    }


    /**
     * Returns the discount policies with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the discount policies
     * @return the discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    @Override
    public DiscountPolicies findByPrimaryKey(Serializable primaryKey) throws NoSuchDiscountPoliciesException
    {
        DiscountPolicies discountPolicies = fetchByPrimaryKey(primaryKey);
        if (discountPolicies == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchDiscountPoliciesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return discountPolicies;
    }


    /**
     * Returns the discount policies with the primary key or throws a
     * <code>NoSuchDiscountPoliciesException</code> if it could not be found.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies
     * @throws NoSuchDiscountPoliciesException if a discount policies with the primary key
     *             could not be found
     */
    @Override
    public DiscountPolicies findByPrimaryKey(long discountPolicyIndex) throws NoSuchDiscountPoliciesException
    {
        return findByPrimaryKey((Serializable) discountPolicyIndex);
    }


    /**
     * Returns the discount policies with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param discountPolicyIndex the primary key of the discount policies
     * @return the discount policies, or <code>null</code> if a discount policies with the
     *         primary key could not be found
     */
    @Override
    public DiscountPolicies fetchByPrimaryKey(long discountPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) discountPolicyIndex);
    }


    /**
     * Returns all the discount policieses.
     *
     * @return the discount policieses
     */
    @Override
    public List<DiscountPolicies> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @return the range of discount policieses
     */
    @Override
    public List<DiscountPolicies> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of discount policieses
     */
    @Override
    public List<DiscountPolicies> findAll(int start, int end, OrderByComparator<DiscountPolicies> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the discount policieses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>DiscountPoliciesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of discount policieses
     * @param end the upper bound of the range of discount policieses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of discount policieses
     */
    @Override
    public List<DiscountPolicies> findAll(int start, int end, OrderByComparator<DiscountPolicies> orderByComparator, boolean useFinderCache)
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
        List<DiscountPolicies> list = null;
        if (useFinderCache)
        {
            list = (List<DiscountPolicies>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_DISCOUNTPOLICIES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_DISCOUNTPOLICIES;
                sql = sql.concat(DiscountPoliciesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<DiscountPolicies>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the discount policieses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (DiscountPolicies discountPolicies : findAll())
        {
            remove(discountPolicies);
        }
    }


    /**
     * Returns the number of discount policieses.
     *
     * @return the number of discount policieses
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
                Query query = session.createQuery(_SQL_COUNT_DISCOUNTPOLICIES);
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
        return "DiscountPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_DISCOUNTPOLICIES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return DiscountPoliciesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the discount policies persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new DiscountPoliciesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchBydiscountPolicyName = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBydiscountPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"DiscountPolicyName", "companyId"}, true);
        _finderPathCountBydiscountPolicyName = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBydiscountPolicyName",
                new String[]{String.class.getName(), Long.class.getName()}, new String[]{"DiscountPolicyName", "companyId"}, false);
        _finderPathFetchBydiscountPoliciesByNoOfRentals = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchBydiscountPoliciesByNoOfRentals",
                new String[]{Integer.class.getName(), Long.class.getName()}, new String[]{"NoOfRentals", "companyId"}, true);
        _finderPathCountBydiscountPoliciesByNoOfRentals = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION,
                "countBydiscountPoliciesByNoOfRentals", new String[]{Integer.class.getName(), Long.class.getName()},
                new String[]{"NoOfRentals", "companyId"}, false);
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
        entityCache.removeCache(DiscountPoliciesImpl.class.getName());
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
    private static final String _SQL_SELECT_DISCOUNTPOLICIES = "SELECT discountPolicies FROM DiscountPolicies discountPolicies";
    private static final String _SQL_SELECT_DISCOUNTPOLICIES_WHERE = "SELECT discountPolicies FROM DiscountPolicies discountPolicies WHERE ";
    private static final String _SQL_COUNT_DISCOUNTPOLICIES = "SELECT COUNT(discountPolicies) FROM DiscountPolicies discountPolicies";
    private static final String _SQL_COUNT_DISCOUNTPOLICIES_WHERE = "SELECT COUNT(discountPolicies) FROM DiscountPolicies discountPolicies WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "discountPolicies.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No DiscountPolicies exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No DiscountPolicies exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(DiscountPoliciesPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"discountPolicyIndex", "discountPolicyName", "active", "description", "referralCount", "percentDiscount",
                    "fixedDiscount", "promotionOfferId", "noOfRentals", "offerDetails", "prorateFlatDiscount", "startDate", "endDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class DiscountPoliciesModelArgumentsResolver implements ArgumentsResolver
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
            DiscountPoliciesModelImpl discountPoliciesModelImpl = (DiscountPoliciesModelImpl) baseModel;
            long columnBitmask = discountPoliciesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(discountPoliciesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= discountPoliciesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(discountPoliciesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return DiscountPoliciesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return DiscountPoliciesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(DiscountPoliciesModelImpl discountPoliciesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = discountPoliciesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = discountPoliciesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}