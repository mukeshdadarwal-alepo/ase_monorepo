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

import com.alepo.se.crm.pc.exception.NoSuchPromotionalPolicyException;
import com.alepo.se.crm.pc.model.PromotionalPolicy;
import com.alepo.se.crm.pc.model.PromotionalPolicyTable;
import com.alepo.se.crm.pc.model.impl.PromotionalPolicyImpl;
import com.alepo.se.crm.pc.model.impl.PromotionalPolicyModelImpl;
import com.alepo.se.crm.pc.service.persistence.PromotionalPolicyPersistence;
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
 * The persistence implementation for the promotional policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PromotionalPolicyPersistence.class, BasePersistence.class})
public class PromotionalPolicyPersistenceImpl extends BasePersistenceImpl<PromotionalPolicy> implements PromotionalPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PromotionalPolicyUtil</code> to access the promotional policy persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PromotionalPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the promotional policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching promotional policies
     */
    @Override
    public List<PromotionalPolicy> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of matching promotional policies
     */
    @Override
    public List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching promotional policies
     */
    @Override
    public List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the promotional policies where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching promotional policies
     */
    @Override
    public List<PromotionalPolicy> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator,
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
        List<PromotionalPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<PromotionalPolicy>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PromotionalPolicy promotionalPolicy : list)
                {
                    if (companyId != promotionalPolicy.getCompanyId())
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
            sb.append(_SQL_SELECT_PROMOTIONALPOLICY_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PromotionalPolicyModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PromotionalPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional policy
     * @throws NoSuchPromotionalPolicyException if a matching promotional policy could not
     *             be found
     */
    @Override
    public PromotionalPolicy findByCompanyId_First(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
            throws NoSuchPromotionalPolicyException
    {
        PromotionalPolicy promotionalPolicy = fetchByCompanyId_First(companyId, orderByComparator);
        if (promotionalPolicy != null)
        {
            return promotionalPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPromotionalPolicyException(sb.toString());
    }


    /**
     * Returns the first promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional policy, or <code>null</code> if a matching
     *         promotional policy could not be found
     */
    @Override
    public PromotionalPolicy fetchByCompanyId_First(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        List<PromotionalPolicy> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional policy
     * @throws NoSuchPromotionalPolicyException if a matching promotional policy could not
     *             be found
     */
    @Override
    public PromotionalPolicy findByCompanyId_Last(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
            throws NoSuchPromotionalPolicyException
    {
        PromotionalPolicy promotionalPolicy = fetchByCompanyId_Last(companyId, orderByComparator);
        if (promotionalPolicy != null)
        {
            return promotionalPolicy;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPromotionalPolicyException(sb.toString());
    }


    /**
     * Returns the last promotional policy in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional policy, or <code>null</code> if a matching
     *         promotional policy could not be found
     */
    @Override
    public PromotionalPolicy fetchByCompanyId_Last(long companyId, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PromotionalPolicy> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the promotional policies before and after the current promotional policy in
     * the ordered set where companyId = &#63;.
     *
     * @param promotionalPolicyIndex the primary key of the current promotional policy
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    @Override
    public PromotionalPolicy[] findByCompanyId_PrevAndNext(long promotionalPolicyIndex, long companyId,
            OrderByComparator<PromotionalPolicy> orderByComparator) throws NoSuchPromotionalPolicyException
    {
        PromotionalPolicy promotionalPolicy = findByPrimaryKey(promotionalPolicyIndex);
        Session session = null;
        try
        {
            session = openSession();
            PromotionalPolicy[] array = new PromotionalPolicyImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, promotionalPolicy, companyId, orderByComparator, true);
            array[1] = promotionalPolicy;
            array[2] = getByCompanyId_PrevAndNext(session, promotionalPolicy, companyId, orderByComparator, false);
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


    protected PromotionalPolicy getByCompanyId_PrevAndNext(Session session, PromotionalPolicy promotionalPolicy, long companyId,
            OrderByComparator<PromotionalPolicy> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROMOTIONALPOLICY_WHERE);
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
            sb.append(PromotionalPolicyModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(promotionalPolicy))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PromotionalPolicy> list = query.list();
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
     * Removes all the promotional policies where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PromotionalPolicy promotionalPolicy : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(promotionalPolicy);
        }
    }


    /**
     * Returns the number of promotional policies where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching promotional policies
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
            sb.append(_SQL_COUNT_PROMOTIONALPOLICY_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "promotionalPolicy.companyId = ?";


    public PromotionalPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("promotionalPolicyIndex", "PromotionalPolicyIndex");
        dbColumnNames.put("name", "Name");
        dbColumnNames.put("promotionalRule", "PromotionalRule");
        dbColumnNames.put("action", "Action");
        dbColumnNames.put("actionData", "ActionData");
        dbColumnNames.put("description", "Description");
        dbColumnNames.put("promotionalGlCode", "PromotionalGLCode");
        setDBColumnNames(dbColumnNames);
        setModelClass(PromotionalPolicy.class);
        setModelImplClass(PromotionalPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(PromotionalPolicyTable.INSTANCE);
    }


    /**
     * Caches the promotional policy in the entity cache if it is enabled.
     *
     * @param promotionalPolicy the promotional policy
     */
    @Override
    public void cacheResult(PromotionalPolicy promotionalPolicy)
    {
        entityCache.putResult(PromotionalPolicyImpl.class, promotionalPolicy.getPrimaryKey(), promotionalPolicy);
    }


    /**
     * Caches the promotional policies in the entity cache if it is enabled.
     *
     * @param promotionalPolicies the promotional policies
     */
    @Override
    public void cacheResult(List<PromotionalPolicy> promotionalPolicies)
    {
        for (PromotionalPolicy promotionalPolicy : promotionalPolicies)
        {
            if (entityCache.getResult(PromotionalPolicyImpl.class, promotionalPolicy.getPrimaryKey()) == null)
            {
                cacheResult(promotionalPolicy);
            }
        }
    }


    /**
     * Clears the cache for all promotional policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PromotionalPolicyImpl.class);
        finderCache.clearCache(PromotionalPolicyImpl.class);
    }


    /**
     * Clears the cache for the promotional policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PromotionalPolicy promotionalPolicy)
    {
        entityCache.removeResult(PromotionalPolicyImpl.class, promotionalPolicy);
    }


    @Override
    public void clearCache(List<PromotionalPolicy> promotionalPolicies)
    {
        for (PromotionalPolicy promotionalPolicy : promotionalPolicies)
        {
            entityCache.removeResult(PromotionalPolicyImpl.class, promotionalPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PromotionalPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PromotionalPolicyImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new promotional policy with the primary key. Does not add the promotional
     * policy to the database.
     *
     * @param promotionalPolicyIndex the primary key for the new promotional policy
     * @return the new promotional policy
     */
    @Override
    public PromotionalPolicy create(long promotionalPolicyIndex)
    {
        PromotionalPolicy promotionalPolicy = new PromotionalPolicyImpl();
        promotionalPolicy.setNew(true);
        promotionalPolicy.setPrimaryKey(promotionalPolicyIndex);
        promotionalPolicy.setCompanyId(CompanyThreadLocal.getCompanyId());
        return promotionalPolicy;
    }


    /**
     * Removes the promotional policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy that was removed
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    @Override
    public PromotionalPolicy remove(long promotionalPolicyIndex) throws NoSuchPromotionalPolicyException
    {
        return remove((Serializable) promotionalPolicyIndex);
    }


    /**
     * Removes the promotional policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the promotional policy
     * @return the promotional policy that was removed
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    @Override
    public PromotionalPolicy remove(Serializable primaryKey) throws NoSuchPromotionalPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            PromotionalPolicy promotionalPolicy = (PromotionalPolicy) session.get(PromotionalPolicyImpl.class, primaryKey);
            if (promotionalPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPromotionalPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(promotionalPolicy);
        }
        catch (NoSuchPromotionalPolicyException noSuchEntityException)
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
    protected PromotionalPolicy removeImpl(PromotionalPolicy promotionalPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(promotionalPolicy))
            {
                promotionalPolicy = (PromotionalPolicy) session.get(PromotionalPolicyImpl.class, promotionalPolicy.getPrimaryKeyObj());
            }
            if (promotionalPolicy != null)
            {
                session.delete(promotionalPolicy);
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
        if (promotionalPolicy != null)
        {
            clearCache(promotionalPolicy);
        }
        return promotionalPolicy;
    }


    @Override
    public PromotionalPolicy updateImpl(PromotionalPolicy promotionalPolicy)
    {
        boolean isNew = promotionalPolicy.isNew();
        if (!(promotionalPolicy instanceof PromotionalPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(promotionalPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(promotionalPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in promotionalPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PromotionalPolicy implementation " + promotionalPolicy.getClass());
        }
        PromotionalPolicyModelImpl promotionalPolicyModelImpl = (PromotionalPolicyModelImpl) promotionalPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(promotionalPolicy);
            }
            else
            {
                promotionalPolicy = (PromotionalPolicy) session.merge(promotionalPolicy);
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
        entityCache.putResult(PromotionalPolicyImpl.class, promotionalPolicyModelImpl, false, true);
        if (isNew)
        {
            promotionalPolicy.setNew(false);
        }
        promotionalPolicy.resetOriginalValues();
        return promotionalPolicy;
    }


    /**
     * Returns the promotional policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the promotional policy
     * @return the promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    @Override
    public PromotionalPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchPromotionalPolicyException
    {
        PromotionalPolicy promotionalPolicy = fetchByPrimaryKey(primaryKey);
        if (promotionalPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPromotionalPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return promotionalPolicy;
    }


    /**
     * Returns the promotional policy with the primary key or throws a
     * <code>NoSuchPromotionalPolicyException</code> if it could not be found.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy
     * @throws NoSuchPromotionalPolicyException if a promotional policy with the primary
     *             key could not be found
     */
    @Override
    public PromotionalPolicy findByPrimaryKey(long promotionalPolicyIndex) throws NoSuchPromotionalPolicyException
    {
        return findByPrimaryKey((Serializable) promotionalPolicyIndex);
    }


    /**
     * Returns the promotional policy with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param promotionalPolicyIndex the primary key of the promotional policy
     * @return the promotional policy, or <code>null</code> if a promotional policy with
     *         the primary key could not be found
     */
    @Override
    public PromotionalPolicy fetchByPrimaryKey(long promotionalPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) promotionalPolicyIndex);
    }


    /**
     * Returns all the promotional policies.
     *
     * @return the promotional policies
     */
    @Override
    public List<PromotionalPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @return the range of promotional policies
     */
    @Override
    public List<PromotionalPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of promotional policies
     */
    @Override
    public List<PromotionalPolicy> findAll(int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the promotional policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional policies
     * @param end the upper bound of the range of promotional policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of promotional policies
     */
    @Override
    public List<PromotionalPolicy> findAll(int start, int end, OrderByComparator<PromotionalPolicy> orderByComparator, boolean useFinderCache)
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
        List<PromotionalPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<PromotionalPolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROMOTIONALPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROMOTIONALPOLICY;
                sql = sql.concat(PromotionalPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PromotionalPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the promotional policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PromotionalPolicy promotionalPolicy : findAll())
        {
            remove(promotionalPolicy);
        }
    }


    /**
     * Returns the number of promotional policies.
     *
     * @return the number of promotional policies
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
                Query query = session.createQuery(_SQL_COUNT_PROMOTIONALPOLICY);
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
        return "PromotionalPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROMOTIONALPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PromotionalPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the promotional policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PromotionalPolicyModelArgumentsResolver(),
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
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(PromotionalPolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_PROMOTIONALPOLICY = "SELECT promotionalPolicy FROM PromotionalPolicy promotionalPolicy";
    private static final String _SQL_SELECT_PROMOTIONALPOLICY_WHERE = "SELECT promotionalPolicy FROM PromotionalPolicy promotionalPolicy WHERE ";
    private static final String _SQL_COUNT_PROMOTIONALPOLICY = "SELECT COUNT(promotionalPolicy) FROM PromotionalPolicy promotionalPolicy";
    private static final String _SQL_COUNT_PROMOTIONALPOLICY_WHERE = "SELECT COUNT(promotionalPolicy) FROM PromotionalPolicy promotionalPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "promotionalPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PromotionalPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PromotionalPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PromotionalPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"promotionalPolicyIndex", "name", "promotionalRule", "action", "actionData", "description", "promotionalGlCode"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PromotionalPolicyModelArgumentsResolver implements ArgumentsResolver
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
            PromotionalPolicyModelImpl promotionalPolicyModelImpl = (PromotionalPolicyModelImpl) baseModel;
            long columnBitmask = promotionalPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(promotionalPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= promotionalPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(promotionalPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PromotionalPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PromotionalPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PromotionalPolicyModelImpl promotionalPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = promotionalPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = promotionalPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}