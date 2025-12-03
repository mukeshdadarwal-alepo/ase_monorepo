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
package com.alepo.se.crm.reseller.service.persistence.impl;

import com.alepo.se.crm.reseller.exception.NoSuchAirTimeReversalPolicyException;
import com.alepo.se.crm.reseller.model.AirTimeReversalPolicy;
import com.alepo.se.crm.reseller.model.AirTimeReversalPolicyTable;
import com.alepo.se.crm.reseller.model.impl.AirTimeReversalPolicyImpl;
import com.alepo.se.crm.reseller.model.impl.AirTimeReversalPolicyModelImpl;
import com.alepo.se.crm.reseller.service.persistence.AirTimeReversalPolicyPersistence;
import com.alepo.se.crm.reseller.service.persistence.impl.constants.resellermanagementPersistenceConstants;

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
 * The persistence implementation for the air time reversal policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AirTimeReversalPolicyPersistence.class, BasePersistence.class})
public class AirTimeReversalPolicyPersistenceImpl extends BasePersistenceImpl<AirTimeReversalPolicy> implements AirTimeReversalPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AirTimeReversalPolicyUtil</code> to access the air time reversal policy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AirTimeReversalPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the air time reversal policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the air time reversal policies where companyId = &#63;.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @return the range of matching air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the air time reversal policies where companyId =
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<AirTimeReversalPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the air time reversal policies where companyId =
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<AirTimeReversalPolicy> orderByComparator,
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
        List<AirTimeReversalPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<AirTimeReversalPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AirTimeReversalPolicy airTimeReversalPolicy : list)
                {
                    if (companyId != airTimeReversalPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_AIRTIMEREVERSALPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AirTimeReversalPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AirTimeReversalPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a matching air time reversal policy
     *             could not be found
     */
    @Override
    public AirTimeReversalPolicy findByCompanyId_First(long companyId, OrderByComparator<AirTimeReversalPolicy> orderByComparator)
            throws NoSuchAirTimeReversalPolicyException
    {
        AirTimeReversalPolicy airTimeReversalPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (airTimeReversalPolicy != null)
        {
            return airTimeReversalPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAirTimeReversalPolicyException(sb.toString());
    }


    /**
     * Returns the first air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching air time reversal policy, or <code>null</code> if a
     *         matching air time reversal policy could not be found
     */
    @Override
    public AirTimeReversalPolicy fetchByCompanyId_First(long companyId, OrderByComparator<AirTimeReversalPolicy> orderByComparator)
    {
        List<AirTimeReversalPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a matching air time reversal policy
     *             could not be found
     */
    @Override
    public AirTimeReversalPolicy findByCompanyId_Last(long companyId, OrderByComparator<AirTimeReversalPolicy> orderByComparator)
            throws NoSuchAirTimeReversalPolicyException
    {
        AirTimeReversalPolicy airTimeReversalPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (airTimeReversalPolicy != null)
        {
            return airTimeReversalPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAirTimeReversalPolicyException(sb.toString());
    }


    /**
     * Returns the last air time reversal policy in the ordered set where companyId =
     * &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching air time reversal policy, or <code>null</code> if a
     *         matching air time reversal policy could not be found
     */
    @Override
    public AirTimeReversalPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<AirTimeReversalPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AirTimeReversalPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the air time reversal policies before and after the current air time
     * reversal policy in the ordered set where companyId = &#63;.
     *
     * @param airtimeReversalPolicyIndex the primary key of the current air time reversal
     *            policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    @Override
    public AirTimeReversalPolicy[] findByCompanyId_PrevAndNext(long airtimeReversalPolicyIndex, long companyId,
            OrderByComparator<AirTimeReversalPolicy> orderByComparator) throws NoSuchAirTimeReversalPolicyException
    {
        AirTimeReversalPolicy airTimeReversalPolicy = findByPrimaryKey(airtimeReversalPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            AirTimeReversalPolicy[] array = new AirTimeReversalPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, airTimeReversalPolicy, companyId, orderByComparator, true);
            array[1] = airTimeReversalPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, airTimeReversalPolicy, companyId, orderByComparator, false);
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


    protected AirTimeReversalPolicy getByCompanyId_PrevAndNext(Session session, AirTimeReversalPolicy airTimeReversalPolicy, long companyId,
            OrderByComparator<AirTimeReversalPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AIRTIMEREVERSALPOLICY_WHERE);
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
            sb.append(AirTimeReversalPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(airTimeReversalPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AirTimeReversalPolicy> list = query.list();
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
     * Removes all the air time reversal policies where companyId = &#63; from the
     * database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AirTimeReversalPolicy airTimeReversalPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(airTimeReversalPolicy);
        }
    }


    /**
     * Returns the number of air time reversal policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching air time reversal policies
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
            sb.append(_SQL_COUNT_AIRTIMEREVERSALPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "airTimeReversalPolicy.companyId = ?";


    public AirTimeReversalPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("airtimeReversalPolicyIndex", "airtimereversalpolicyindex");
        dbColumnNames.put("policyName", "policyname");
        dbColumnNames.put("reversalTimeLimit", "reversaltimelimit");
        dbColumnNames.put("reversalTimeUnit", "reversaltimeunit");
        dbColumnNames.put("limitPerDay", "limitperday");
        dbColumnNames.put("limitPerMonth", "limitpermonth");
        dbColumnNames.put("affiliateIndex", "affiliateindex");
        setDBColumnNames(dbColumnNames);
        setModelClass(AirTimeReversalPolicy.class);
        setModelImplClass(AirTimeReversalPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(AirTimeReversalPolicyTable.INSTANCE);
    }


    /**
     * Caches the air time reversal policy in the entity cache if it is enabled.
     *
     * @param airTimeReversalPolicy the air time reversal policy
     */
    @Override
    public void cacheResult(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        dummyEntityCache.putResult(AirTimeReversalPolicyImpl.class, airTimeReversalPolicy.getPrimaryKey(), airTimeReversalPolicy);
    }


    /**
     * Caches the air time reversal policies in the entity cache if it is enabled.
     *
     * @param airTimeReversalPolicies the air time reversal policies
     */
    @Override
    public void cacheResult(List<AirTimeReversalPolicy> airTimeReversalPolicies)
    {
        for (AirTimeReversalPolicy airTimeReversalPolicy : airTimeReversalPolicies)
        {
            if (dummyEntityCache.getResult(AirTimeReversalPolicyImpl.class, airTimeReversalPolicy.getPrimaryKey()) == null)
            {
                cacheResult(airTimeReversalPolicy);
            }
        }
    }


    /**
     * Clears the cache for all air time reversal policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(AirTimeReversalPolicyImpl.class);
        dummyFinderCache.clearCache(AirTimeReversalPolicyImpl.class);
    }


    /**
     * Clears the cache for the air time reversal policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        dummyEntityCache.removeResult(AirTimeReversalPolicyImpl.class, airTimeReversalPolicy);
    }


    @Override
    public void clearCache(List<AirTimeReversalPolicy> airTimeReversalPolicies)
    {
        for (AirTimeReversalPolicy airTimeReversalPolicy : airTimeReversalPolicies)
        {
            dummyEntityCache.removeResult(AirTimeReversalPolicyImpl.class, airTimeReversalPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(AirTimeReversalPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(AirTimeReversalPolicyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new air time reversal policy with the primary key. Does not add the air
     * time reversal policy to the database.
     *
     * @param airtimeReversalPolicyIndex the primary key for the new air time reversal
     *            policy
     * @return the new air time reversal policy
     */
    @Override
    public AirTimeReversalPolicy create(long airtimeReversalPolicyIndex)
    {
        AirTimeReversalPolicy airTimeReversalPolicy = new AirTimeReversalPolicyImpl();
        airTimeReversalPolicy.setNew(true);
        airTimeReversalPolicy.setPrimaryKey(airtimeReversalPolicyIndex);
        airTimeReversalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return airTimeReversalPolicy;
    }


    /**
     * Removes the air time reversal policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy that was removed
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    @Override
    public AirTimeReversalPolicy remove(long airtimeReversalPolicyIndex) throws NoSuchAirTimeReversalPolicyException
    {
        return remove((Serializable) airtimeReversalPolicyIndex);
    }


    /**
     * Removes the air time reversal policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the air time reversal policy
     * @return the air time reversal policy that was removed
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    @Override
    public AirTimeReversalPolicy remove(Serializable primaryKey) throws NoSuchAirTimeReversalPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            AirTimeReversalPolicy airTimeReversalPolicy = (AirTimeReversalPolicy) session.get(AirTimeReversalPolicyImpl.class, primaryKey);
            if (airTimeReversalPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAirTimeReversalPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(airTimeReversalPolicy);
        }
        catch (NoSuchAirTimeReversalPolicyException noSuchEntityException)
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
    protected AirTimeReversalPolicy removeImpl(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(airTimeReversalPolicy))
            {
                airTimeReversalPolicy = (AirTimeReversalPolicy) session.get(AirTimeReversalPolicyImpl.class,
                        airTimeReversalPolicy.getPrimaryKeyObj());
            }
            if (airTimeReversalPolicy != null)
            {
                session.delete(airTimeReversalPolicy);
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
        if (airTimeReversalPolicy != null)
        {
            clearCache(airTimeReversalPolicy);
        }
        return airTimeReversalPolicy;
    }


    @Override
    public AirTimeReversalPolicy updateImpl(AirTimeReversalPolicy airTimeReversalPolicy)
    {
        boolean isNew = airTimeReversalPolicy.isNew();
        if (!(airTimeReversalPolicy instanceof AirTimeReversalPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(airTimeReversalPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(airTimeReversalPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in airTimeReversalPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom AirTimeReversalPolicy implementation " + airTimeReversalPolicy.getClass());
        }
        AirTimeReversalPolicyModelImpl airTimeReversalPolicyModelImpl = (AirTimeReversalPolicyModelImpl) airTimeReversalPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(airTimeReversalPolicy);
            }
            else
            {
                airTimeReversalPolicy = (AirTimeReversalPolicy) session.merge(airTimeReversalPolicy);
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
        dummyEntityCache.putResult(AirTimeReversalPolicyImpl.class, airTimeReversalPolicyModelImpl, false, true);
        if (isNew)
        {
            airTimeReversalPolicy.setNew(false);
        }
        airTimeReversalPolicy.resetOriginalValues();
        return airTimeReversalPolicy;
    }


    /**
     * Returns the air time reversal policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the air time reversal policy
     * @return the air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    @Override
    public AirTimeReversalPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchAirTimeReversalPolicyException
    {
        AirTimeReversalPolicy airTimeReversalPolicy = fetchByPrimaryKey(primaryKey);
        if (airTimeReversalPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAirTimeReversalPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return airTimeReversalPolicy;
    }


    /**
     * Returns the air time reversal policy with the primary key or throws a
     * <code>NoSuchAirTimeReversalPolicyException</code> if it could not be found.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy
     * @throws NoSuchAirTimeReversalPolicyException if a air time reversal policy with the
     *             primary key could not be found
     */
    @Override
    public AirTimeReversalPolicy findByPrimaryKey(long airtimeReversalPolicyIndex) throws NoSuchAirTimeReversalPolicyException
    {
        return findByPrimaryKey((Serializable) airtimeReversalPolicyIndex);
    }


    /**
     * Returns the air time reversal policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param airtimeReversalPolicyIndex the primary key of the air time reversal policy
     * @return the air time reversal policy, or <code>null</code> if a air time reversal
     *         policy with the primary key could not be found
     */
    @Override
    public AirTimeReversalPolicy fetchByPrimaryKey(long airtimeReversalPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) airtimeReversalPolicyIndex);
    }


    /**
     * Returns all the air time reversal policies.
     *
     * @return the air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the air time reversal policies.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @return the range of air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the air time reversal policies.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findAll(int start, int end, OrderByComparator<AirTimeReversalPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the air time reversal policies.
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
     * <code>AirTimeReversalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of air time reversal policies
     * @param end the upper bound of the range of air time reversal policies (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of air time reversal policies
     */
    @Override
    public List<AirTimeReversalPolicy> findAll(int start, int end, OrderByComparator<AirTimeReversalPolicy> orderByComparator, boolean useFinderCache)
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
        List<AirTimeReversalPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<AirTimeReversalPolicy>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AIRTIMEREVERSALPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AIRTIMEREVERSALPOLICY;
                sql = sql.concat(AirTimeReversalPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AirTimeReversalPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the air time reversal policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AirTimeReversalPolicy airTimeReversalPolicy : findAll())
        {
            remove(airTimeReversalPolicy);
        }
    }


    /**
     * Returns the number of air time reversal policies.
     *
     * @return the number of air time reversal policies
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
                Query query = session.createQuery(_SQL_COUNT_AIRTIMEREVERSALPOLICY);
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
        return "airtimereversalpolicyindex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AIRTIMEREVERSALPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AirTimeReversalPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the air time reversal policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AirTimeReversalPolicyModelArgumentsResolver(), new HashMapDictionary<>());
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
        dummyEntityCache.removeCache(AirTimeReversalPolicyImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = resellermanagementPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = resellermanagementPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = resellermanagementPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_AIRTIMEREVERSALPOLICY = "SELECT airTimeReversalPolicy FROM AirTimeReversalPolicy airTimeReversalPolicy";
    private static final String _SQL_SELECT_AIRTIMEREVERSALPOLICY_WHERE = "SELECT airTimeReversalPolicy FROM AirTimeReversalPolicy airTimeReversalPolicy WHERE ";
    private static final String _SQL_COUNT_AIRTIMEREVERSALPOLICY = "SELECT COUNT(airTimeReversalPolicy) FROM AirTimeReversalPolicy airTimeReversalPolicy";
    private static final String _SQL_COUNT_AIRTIMEREVERSALPOLICY_WHERE = "SELECT COUNT(airTimeReversalPolicy) FROM AirTimeReversalPolicy airTimeReversalPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "airTimeReversalPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AirTimeReversalPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AirTimeReversalPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AirTimeReversalPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"airtimeReversalPolicyIndex", "policyName", "reversalTimeLimit",
            "reversalTimeUnit", "limitPerDay", "limitPerMonth", "affiliateIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AirTimeReversalPolicyModelArgumentsResolver implements ArgumentsResolver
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
            AirTimeReversalPolicyModelImpl airTimeReversalPolicyModelImpl = (AirTimeReversalPolicyModelImpl) baseModel;
            long columnBitmask = airTimeReversalPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(airTimeReversalPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= airTimeReversalPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(airTimeReversalPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AirTimeReversalPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AirTimeReversalPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AirTimeReversalPolicyModelImpl airTimeReversalPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = airTimeReversalPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = airTimeReversalPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}