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

import com.alepo.se.crm.reseller.exception.NoSuchAffiliateCommissionException;
import com.alepo.se.crm.reseller.model.AffiliateCommission;
import com.alepo.se.crm.reseller.model.AffiliateCommissionTable;
import com.alepo.se.crm.reseller.model.impl.AffiliateCommissionImpl;
import com.alepo.se.crm.reseller.model.impl.AffiliateCommissionModelImpl;
import com.alepo.se.crm.reseller.service.persistence.AffiliateCommissionPersistence;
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
 * The persistence implementation for the affiliate commission service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AffiliateCommissionPersistence.class, BasePersistence.class})
public class AffiliateCommissionPersistenceImpl extends BasePersistenceImpl<AffiliateCommission> implements AffiliateCommissionPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>AffiliateCommissionUtil</code> to access the affiliate commission
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = AffiliateCommissionImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the affiliate commissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of matching affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate commissions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findByCompanyId(long companyId, int start, int end, OrderByComparator<AffiliateCommission> orderByComparator,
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
        List<AffiliateCommission> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateCommission>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (AffiliateCommission affiliateCommission : list)
                {
                    if (companyId != affiliateCommission.getCompanyId())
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
            sb.append(_SQL_SELECT_AFFILIATECOMMISSION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(AffiliateCommissionModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<AffiliateCommission>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate commission
     * @throws NoSuchAffiliateCommissionException if a matching affiliate commission could
     *             not be found
     */
    @Override
    public AffiliateCommission findByCompanyId_First(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
            throws NoSuchAffiliateCommissionException
    {
        AffiliateCommission affiliateCommission = fetchByCompanyId_First(companyId, orderByComparator);
        if (affiliateCommission != null)
        {
            return affiliateCommission;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateCommissionException(sb.toString());
    }


    /**
     * Returns the first affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching affiliate commission, or <code>null</code> if a matching
     *         affiliate commission could not be found
     */
    @Override
    public AffiliateCommission fetchByCompanyId_First(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        List<AffiliateCommission> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate commission
     * @throws NoSuchAffiliateCommissionException if a matching affiliate commission could
     *             not be found
     */
    @Override
    public AffiliateCommission findByCompanyId_Last(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
            throws NoSuchAffiliateCommissionException
    {
        AffiliateCommission affiliateCommission = fetchByCompanyId_Last(companyId, orderByComparator);
        if (affiliateCommission != null)
        {
            return affiliateCommission;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchAffiliateCommissionException(sb.toString());
    }


    /**
     * Returns the last affiliate commission in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching affiliate commission, or <code>null</code> if a matching
     *         affiliate commission could not be found
     */
    @Override
    public AffiliateCommission fetchByCompanyId_Last(long companyId, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<AffiliateCommission> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the affiliate commissions before and after the current affiliate commission
     * in the ordered set where companyId = &#63;.
     *
     * @param affiliateCommissionIndex the primary key of the current affiliate commission
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    @Override
    public AffiliateCommission[] findByCompanyId_PrevAndNext(long affiliateCommissionIndex, long companyId,
            OrderByComparator<AffiliateCommission> orderByComparator) throws NoSuchAffiliateCommissionException
    {
        AffiliateCommission affiliateCommission = findByPrimaryKey(affiliateCommissionIndex);
        Session session = null;
        try
        {
            session = openSession();
            AffiliateCommission[] array = new AffiliateCommissionImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, affiliateCommission, companyId, orderByComparator, true);
            array[1] = affiliateCommission;
            array[2] = getByCompanyId_PrevAndNext(session, affiliateCommission, companyId, orderByComparator, false);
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


    protected AffiliateCommission getByCompanyId_PrevAndNext(Session session, AffiliateCommission affiliateCommission, long companyId,
            OrderByComparator<AffiliateCommission> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_AFFILIATECOMMISSION_WHERE);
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
            sb.append(AffiliateCommissionModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(affiliateCommission))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<AffiliateCommission> list = query.list();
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
     * Removes all the affiliate commissions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (AffiliateCommission affiliateCommission : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(affiliateCommission);
        }
    }


    /**
     * Returns the number of affiliate commissions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching affiliate commissions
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
            sb.append(_SQL_COUNT_AFFILIATECOMMISSION_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "affiliateCommission.companyId = ?";


    public AffiliateCommissionPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("affiliateCommissionIndex", "AffiliateCommissionIndex");
        dbColumnNames.put("affiliateUserIndex", "AffiliateUserIndex");
        dbColumnNames.put("billIndex", "BillIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("commissionAmount", "CommissionAmount");
        dbColumnNames.put("createDate", "CreateDate");
        dbColumnNames.put("commissionPer", "CommissionPer");
        setDBColumnNames(dbColumnNames);
        setModelClass(AffiliateCommission.class);
        setModelImplClass(AffiliateCommissionImpl.class);
        setModelPKClass(long.class);
        setTable(AffiliateCommissionTable.INSTANCE);
    }


    /**
     * Caches the affiliate commission in the entity cache if it is enabled.
     *
     * @param affiliateCommission the affiliate commission
     */
    @Override
    public void cacheResult(AffiliateCommission affiliateCommission)
    {
        entityCache.putResult(AffiliateCommissionImpl.class, affiliateCommission.getPrimaryKey(), affiliateCommission);
    }


    /**
     * Caches the affiliate commissions in the entity cache if it is enabled.
     *
     * @param affiliateCommissions the affiliate commissions
     */
    @Override
    public void cacheResult(List<AffiliateCommission> affiliateCommissions)
    {
        for (AffiliateCommission affiliateCommission : affiliateCommissions)
        {
            if (entityCache.getResult(AffiliateCommissionImpl.class, affiliateCommission.getPrimaryKey()) == null)
            {
                cacheResult(affiliateCommission);
            }
        }
    }


    /**
     * Clears the cache for all affiliate commissions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(AffiliateCommissionImpl.class);
        finderCache.clearCache(AffiliateCommissionImpl.class);
    }


    /**
     * Clears the cache for the affiliate commission.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(AffiliateCommission affiliateCommission)
    {
        entityCache.removeResult(AffiliateCommissionImpl.class, affiliateCommission);
    }


    @Override
    public void clearCache(List<AffiliateCommission> affiliateCommissions)
    {
        for (AffiliateCommission affiliateCommission : affiliateCommissions)
        {
            entityCache.removeResult(AffiliateCommissionImpl.class, affiliateCommission);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(AffiliateCommissionImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(AffiliateCommissionImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new affiliate commission with the primary key. Does not add the affiliate
     * commission to the database.
     *
     * @param affiliateCommissionIndex the primary key for the new affiliate commission
     * @return the new affiliate commission
     */
    @Override
    public AffiliateCommission create(long affiliateCommissionIndex)
    {
        AffiliateCommission affiliateCommission = new AffiliateCommissionImpl();
        affiliateCommission.setNew(true);
        affiliateCommission.setPrimaryKey(affiliateCommissionIndex);
        affiliateCommission.setCompanyId(CompanyThreadLocal.getCompanyId());
        return affiliateCommission;
    }


    /**
     * Removes the affiliate commission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission that was removed
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    @Override
    public AffiliateCommission remove(long affiliateCommissionIndex) throws NoSuchAffiliateCommissionException
    {
        return remove((Serializable) affiliateCommissionIndex);
    }


    /**
     * Removes the affiliate commission with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the affiliate commission
     * @return the affiliate commission that was removed
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    @Override
    public AffiliateCommission remove(Serializable primaryKey) throws NoSuchAffiliateCommissionException
    {
        Session session = null;
        try
        {
            session = openSession();
            AffiliateCommission affiliateCommission = (AffiliateCommission) session.get(AffiliateCommissionImpl.class, primaryKey);
            if (affiliateCommission == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchAffiliateCommissionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(affiliateCommission);
        }
        catch (NoSuchAffiliateCommissionException noSuchEntityException)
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
    protected AffiliateCommission removeImpl(AffiliateCommission affiliateCommission)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(affiliateCommission))
            {
                affiliateCommission = (AffiliateCommission) session.get(AffiliateCommissionImpl.class, affiliateCommission.getPrimaryKeyObj());
            }
            if (affiliateCommission != null)
            {
                session.delete(affiliateCommission);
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
        if (affiliateCommission != null)
        {
            clearCache(affiliateCommission);
        }
        return affiliateCommission;
    }


    @Override
    public AffiliateCommission updateImpl(AffiliateCommission affiliateCommission)
    {
        boolean isNew = affiliateCommission.isNew();
        if (!(affiliateCommission instanceof AffiliateCommissionModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(affiliateCommission.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(affiliateCommission);
                throw new IllegalArgumentException("Implement ModelWrapper in affiliateCommission proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom AffiliateCommission implementation " + affiliateCommission.getClass());
        }
        AffiliateCommissionModelImpl affiliateCommissionModelImpl = (AffiliateCommissionModelImpl) affiliateCommission;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(affiliateCommission);
            }
            else
            {
                affiliateCommission = (AffiliateCommission) session.merge(affiliateCommission);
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
        entityCache.putResult(AffiliateCommissionImpl.class, affiliateCommissionModelImpl, false, true);
        if (isNew)
        {
            affiliateCommission.setNew(false);
        }
        affiliateCommission.resetOriginalValues();
        return affiliateCommission;
    }


    /**
     * Returns the affiliate commission with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the affiliate commission
     * @return the affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    @Override
    public AffiliateCommission findByPrimaryKey(Serializable primaryKey) throws NoSuchAffiliateCommissionException
    {
        AffiliateCommission affiliateCommission = fetchByPrimaryKey(primaryKey);
        if (affiliateCommission == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchAffiliateCommissionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return affiliateCommission;
    }


    /**
     * Returns the affiliate commission with the primary key or throws a
     * <code>NoSuchAffiliateCommissionException</code> if it could not be found.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission
     * @throws NoSuchAffiliateCommissionException if a affiliate commission with the
     *             primary key could not be found
     */
    @Override
    public AffiliateCommission findByPrimaryKey(long affiliateCommissionIndex) throws NoSuchAffiliateCommissionException
    {
        return findByPrimaryKey((Serializable) affiliateCommissionIndex);
    }


    /**
     * Returns the affiliate commission with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param affiliateCommissionIndex the primary key of the affiliate commission
     * @return the affiliate commission, or <code>null</code> if a affiliate commission
     *         with the primary key could not be found
     */
    @Override
    public AffiliateCommission fetchByPrimaryKey(long affiliateCommissionIndex)
    {
        return fetchByPrimaryKey((Serializable) affiliateCommissionIndex);
    }


    /**
     * Returns all the affiliate commissions.
     *
     * @return the affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @return the range of affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findAll(int start, int end, OrderByComparator<AffiliateCommission> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the affiliate commissions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>AffiliateCommissionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of affiliate commissions
     * @param end the upper bound of the range of affiliate commissions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of affiliate commissions
     */
    @Override
    public List<AffiliateCommission> findAll(int start, int end, OrderByComparator<AffiliateCommission> orderByComparator, boolean useFinderCache)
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
        List<AffiliateCommission> list = null;
        if (useFinderCache)
        {
            list = (List<AffiliateCommission>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_AFFILIATECOMMISSION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_AFFILIATECOMMISSION;
                sql = sql.concat(AffiliateCommissionModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<AffiliateCommission>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the affiliate commissions from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (AffiliateCommission affiliateCommission : findAll())
        {
            remove(affiliateCommission);
        }
    }


    /**
     * Returns the number of affiliate commissions.
     *
     * @return the number of affiliate commissions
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
                Query query = session.createQuery(_SQL_COUNT_AFFILIATECOMMISSION);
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
        return "AffiliateCommissionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_AFFILIATECOMMISSION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return AffiliateCommissionModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the affiliate commission persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new AffiliateCommissionModelArgumentsResolver(), new HashMapDictionary<>());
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
        entityCache.removeCache(AffiliateCommissionImpl.class.getName());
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
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_AFFILIATECOMMISSION = "SELECT affiliateCommission FROM AffiliateCommission affiliateCommission";
    private static final String _SQL_SELECT_AFFILIATECOMMISSION_WHERE = "SELECT affiliateCommission FROM AffiliateCommission affiliateCommission WHERE ";
    private static final String _SQL_COUNT_AFFILIATECOMMISSION = "SELECT COUNT(affiliateCommission) FROM AffiliateCommission affiliateCommission";
    private static final String _SQL_COUNT_AFFILIATECOMMISSION_WHERE = "SELECT COUNT(affiliateCommission) FROM AffiliateCommission affiliateCommission WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "affiliateCommission.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No AffiliateCommission exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No AffiliateCommission exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(AffiliateCommissionPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"affiliateCommissionIndex", "affiliateUserIndex", "billIndex",
            "userIndex", "commissionAmount", "createDate", "commissionPer"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class AffiliateCommissionModelArgumentsResolver implements ArgumentsResolver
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
            AffiliateCommissionModelImpl affiliateCommissionModelImpl = (AffiliateCommissionModelImpl) baseModel;
            long columnBitmask = affiliateCommissionModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(affiliateCommissionModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= affiliateCommissionModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(affiliateCommissionModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return AffiliateCommissionImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return AffiliateCommissionTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(AffiliateCommissionModelImpl affiliateCommissionModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = affiliateCommissionModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = affiliateCommissionModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}