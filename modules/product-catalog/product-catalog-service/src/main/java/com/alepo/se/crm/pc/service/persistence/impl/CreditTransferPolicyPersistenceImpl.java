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

import com.alepo.se.crm.pc.exception.NoSuchCreditTransferPolicyException;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.pc.model.CreditTransferPolicyTable;
import com.alepo.se.crm.pc.model.impl.CreditTransferPolicyImpl;
import com.alepo.se.crm.pc.model.impl.CreditTransferPolicyModelImpl;
import com.alepo.se.crm.pc.service.persistence.CreditTransferPolicyPersistence;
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
 * The persistence implementation for the credit transfer policy service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {CreditTransferPolicyPersistence.class, BasePersistence.class})
public class CreditTransferPolicyPersistenceImpl extends BasePersistenceImpl<CreditTransferPolicy> implements CreditTransferPolicyPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>CreditTransferPolicyUtil</code> to access the credit transfer policy
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = CreditTransferPolicyImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathFetchByGifterAndGifteePlan;
    private FinderPath _finderPathCountByGifterAndGifteePlan;


    /**
     * Returns the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; or throws a <code>NoSuchCreditTransferPolicyException</code> if it could
     * not be found.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @return the matching credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a matching credit transfer policy
     *             could not be found
     */
    @Override
    public CreditTransferPolicy findByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex) throws NoSuchCreditTransferPolicyException
    {
        CreditTransferPolicy creditTransferPolicy = fetchByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex);
        if (creditTransferPolicy == null)
        {
            StringBundler sb = new StringBundler(6);
            sb.append(_NO_SUCH_ENTITY_WITH_KEY);
            sb.append("allowedPlanIndex=");
            sb.append(allowedPlanIndex);
            sb.append(", destPlanIndex=");
            sb.append(destPlanIndex);
            sb.append("}");
            if (_log.isDebugEnabled())
            {
                _log.debug(sb.toString());
            }
            throw new NoSuchCreditTransferPolicyException(sb.toString());
        }
        return creditTransferPolicy;
    }


    /**
     * Returns the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; or returns <code>null</code> if it could not be found. Uses the finder
     * cache.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @return the matching credit transfer policy, or <code>null</code> if a matching
     *         credit transfer policy could not be found
     */
    @Override
    public CreditTransferPolicy fetchByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex)
    {
        return fetchByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex, true);
    }


    /**
     * Returns the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; or returns <code>null</code> if it could not be found, optionally using the
     * finder cache.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @param useFinderCache whether to use the finder cache
     * @return the matching credit transfer policy, or <code>null</code> if a matching
     *         credit transfer policy could not be found
     */
    @Override
    public CreditTransferPolicy fetchByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex, boolean useFinderCache)
    {
        allowedPlanIndex = Objects.toString(allowedPlanIndex, "");
        destPlanIndex = Objects.toString(destPlanIndex, "");
        Object[] finderArgs = null;
        if (useFinderCache)
        {
            finderArgs = new Object[]{allowedPlanIndex, destPlanIndex};
        }
        Object result = null;
        if (useFinderCache)
        {
            result = finderCache.getResult(_finderPathFetchByGifterAndGifteePlan, finderArgs);
        }
        if (result instanceof CreditTransferPolicy)
        {
            CreditTransferPolicy creditTransferPolicy = (CreditTransferPolicy) result;
            if (!Objects.equals(allowedPlanIndex, creditTransferPolicy.getAllowedPlanIndex())
                    || !Objects.equals(destPlanIndex, creditTransferPolicy.getDestPlanIndex()))
            {
                result = null;
            }
        }
        if (result == null)
        {
            StringBundler sb = new StringBundler(4);
            sb.append(_SQL_SELECT_CREDITTRANSFERPOLICY_WHERE);
            boolean bindAllowedPlanIndex = false;
            if (allowedPlanIndex.isEmpty())
            {
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_ALLOWEDPLANINDEX_3);
            }
            else
            {
                bindAllowedPlanIndex = true;
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_ALLOWEDPLANINDEX_2);
            }
            boolean bindDestPlanIndex = false;
            if (destPlanIndex.isEmpty())
            {
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_DESTPLANINDEX_3);
            }
            else
            {
                bindDestPlanIndex = true;
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_DESTPLANINDEX_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindAllowedPlanIndex)
                {
                    queryPos.add(allowedPlanIndex);
                }
                if (bindDestPlanIndex)
                {
                    queryPos.add(destPlanIndex);
                }
                List<CreditTransferPolicy> list = query.list();
                if (list.isEmpty())
                {
                    if (useFinderCache)
                    {
                        finderCache.putResult(_finderPathFetchByGifterAndGifteePlan, finderArgs, list);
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
                                finderArgs = new Object[]{allowedPlanIndex, destPlanIndex};
                            }
                            _log.warn("CreditTransferPolicyPersistenceImpl.fetchByGifterAndGifteePlan(String, String, boolean) with parameters ("
                                    + StringUtil.merge(finderArgs)
                                    + ") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
                        }
                    }
                    CreditTransferPolicy creditTransferPolicy = list.get(0);
                    result = creditTransferPolicy;
                    cacheResult(creditTransferPolicy);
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
            return (CreditTransferPolicy) result;
        }
    }


    /**
     * Removes the credit transfer policy where allowedPlanIndex = &#63; and destPlanIndex
     * = &#63; from the database.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @return the credit transfer policy that was removed
     */
    @Override
    public CreditTransferPolicy removeByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex) throws NoSuchCreditTransferPolicyException
    {
        CreditTransferPolicy creditTransferPolicy = findByGifterAndGifteePlan(allowedPlanIndex, destPlanIndex);
        return remove(creditTransferPolicy);
    }


    /**
     * Returns the number of credit transfer policies where allowedPlanIndex = &#63; and
     * destPlanIndex = &#63;.
     *
     * @param allowedPlanIndex the allowed plan index
     * @param destPlanIndex the dest plan index
     * @return the number of matching credit transfer policies
     */
    @Override
    public int countByGifterAndGifteePlan(String allowedPlanIndex, String destPlanIndex)
    {
        allowedPlanIndex = Objects.toString(allowedPlanIndex, "");
        destPlanIndex = Objects.toString(destPlanIndex, "");
        FinderPath finderPath = _finderPathCountByGifterAndGifteePlan;
        Object[] finderArgs = new Object[]{allowedPlanIndex, destPlanIndex};
        Long count = (Long) finderCache.getResult(finderPath, finderArgs);
        if (count == null)
        {
            StringBundler sb = new StringBundler(3);
            sb.append(_SQL_COUNT_CREDITTRANSFERPOLICY_WHERE);
            boolean bindAllowedPlanIndex = false;
            if (allowedPlanIndex.isEmpty())
            {
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_ALLOWEDPLANINDEX_3);
            }
            else
            {
                bindAllowedPlanIndex = true;
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_ALLOWEDPLANINDEX_2);
            }
            boolean bindDestPlanIndex = false;
            if (destPlanIndex.isEmpty())
            {
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_DESTPLANINDEX_3);
            }
            else
            {
                bindDestPlanIndex = true;
                sb.append(_FINDER_COLUMN_GIFTERANDGIFTEEPLAN_DESTPLANINDEX_2);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                if (bindAllowedPlanIndex)
                {
                    queryPos.add(allowedPlanIndex);
                }
                if (bindDestPlanIndex)
                {
                    queryPos.add(destPlanIndex);
                }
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

    private static final String _FINDER_COLUMN_GIFTERANDGIFTEEPLAN_ALLOWEDPLANINDEX_2 = "creditTransferPolicy.allowedPlanIndex = ? AND ";
    private static final String _FINDER_COLUMN_GIFTERANDGIFTEEPLAN_ALLOWEDPLANINDEX_3 = "(creditTransferPolicy.allowedPlanIndex IS NULL OR creditTransferPolicy.allowedPlanIndex = '') AND ";
    private static final String _FINDER_COLUMN_GIFTERANDGIFTEEPLAN_DESTPLANINDEX_2 = "creditTransferPolicy.destPlanIndex = ?";
    private static final String _FINDER_COLUMN_GIFTERANDGIFTEEPLAN_DESTPLANINDEX_3 = "(creditTransferPolicy.destPlanIndex IS NULL OR creditTransferPolicy.destPlanIndex = '')";


    public CreditTransferPolicyPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("creditTransferPolicyIndex", "CreditTransferPolicyIndex");
        dbColumnNames.put("policyName", "PolicyName");
        dbColumnNames.put("allowedPlanIndex", "AllowedPlanIndex");
        dbColumnNames.put("destPlanIndex", "DestPlanIndex");
        dbColumnNames.put("allowedTransfer", "AllowedTransfer");
        dbColumnNames.put("dataCommissionUnit", "DataCommissionUnit");
        dbColumnNames.put("chargeAmountType", "ChargeAmountType");
        dbColumnNames.put("dataCommissionType", "DataCommissionType");
        dbColumnNames.put("description", "Description");
        setDBColumnNames(dbColumnNames);
        setModelClass(CreditTransferPolicy.class);
        setModelImplClass(CreditTransferPolicyImpl.class);
        setModelPKClass(long.class);
        setTable(CreditTransferPolicyTable.INSTANCE);
    }


    /**
     * Caches the credit transfer policy in the entity cache if it is enabled.
     *
     * @param creditTransferPolicy the credit transfer policy
     */
    @Override
    public void cacheResult(CreditTransferPolicy creditTransferPolicy)
    {
        entityCache.putResult(CreditTransferPolicyImpl.class, creditTransferPolicy.getPrimaryKey(), creditTransferPolicy);
        finderCache.putResult(_finderPathFetchByGifterAndGifteePlan,
                new Object[]{creditTransferPolicy.getAllowedPlanIndex(), creditTransferPolicy.getDestPlanIndex()}, creditTransferPolicy);
    }


    /**
     * Caches the credit transfer policies in the entity cache if it is enabled.
     *
     * @param creditTransferPolicies the credit transfer policies
     */
    @Override
    public void cacheResult(List<CreditTransferPolicy> creditTransferPolicies)
    {
        for (CreditTransferPolicy creditTransferPolicy : creditTransferPolicies)
        {
            if (entityCache.getResult(CreditTransferPolicyImpl.class, creditTransferPolicy.getPrimaryKey()) == null)
            {
                cacheResult(creditTransferPolicy);
            }
        }
    }


    /**
     * Clears the cache for all credit transfer policies.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(CreditTransferPolicyImpl.class);
        finderCache.clearCache(CreditTransferPolicyImpl.class);
    }


    /**
     * Clears the cache for the credit transfer policy.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(CreditTransferPolicy creditTransferPolicy)
    {
        entityCache.removeResult(CreditTransferPolicyImpl.class, creditTransferPolicy);
    }


    @Override
    public void clearCache(List<CreditTransferPolicy> creditTransferPolicies)
    {
        for (CreditTransferPolicy creditTransferPolicy : creditTransferPolicies)
        {
            entityCache.removeResult(CreditTransferPolicyImpl.class, creditTransferPolicy);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(CreditTransferPolicyImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(CreditTransferPolicyImpl.class, primaryKey);
        }
    }


    protected void cacheUniqueFindersCache(CreditTransferPolicyModelImpl creditTransferPolicyModelImpl)
    {
        Object[] args = new Object[]{creditTransferPolicyModelImpl.getAllowedPlanIndex(), creditTransferPolicyModelImpl.getDestPlanIndex()};
        finderCache.putResult(_finderPathCountByGifterAndGifteePlan, args, Long.valueOf(1));
        finderCache.putResult(_finderPathFetchByGifterAndGifteePlan, args, creditTransferPolicyModelImpl);
    }


    /**
     * Creates a new credit transfer policy with the primary key. Does not add the credit
     * transfer policy to the database.
     *
     * @param creditTransferPolicyIndex the primary key for the new credit transfer policy
     * @return the new credit transfer policy
     */
    @Override
    public CreditTransferPolicy create(long creditTransferPolicyIndex)
    {
        CreditTransferPolicy creditTransferPolicy = new CreditTransferPolicyImpl();
        creditTransferPolicy.setNew(true);
        creditTransferPolicy.setPrimaryKey(creditTransferPolicyIndex);
        return creditTransferPolicy;
    }


    /**
     * Removes the credit transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferPolicy remove(long creditTransferPolicyIndex) throws NoSuchCreditTransferPolicyException
    {
        return remove((Serializable) creditTransferPolicyIndex);
    }


    /**
     * Removes the credit transfer policy with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the credit transfer policy
     * @return the credit transfer policy that was removed
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferPolicy remove(Serializable primaryKey) throws NoSuchCreditTransferPolicyException
    {
        Session session = null;
        try
        {
            session = openSession();
            CreditTransferPolicy creditTransferPolicy = (CreditTransferPolicy) session.get(CreditTransferPolicyImpl.class, primaryKey);
            if (creditTransferPolicy == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchCreditTransferPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(creditTransferPolicy);
        }
        catch (NoSuchCreditTransferPolicyException noSuchEntityException)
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
    protected CreditTransferPolicy removeImpl(CreditTransferPolicy creditTransferPolicy)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(creditTransferPolicy))
            {
                creditTransferPolicy = (CreditTransferPolicy) session.get(CreditTransferPolicyImpl.class, creditTransferPolicy.getPrimaryKeyObj());
            }
            if (creditTransferPolicy != null)
            {
                session.delete(creditTransferPolicy);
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
        if (creditTransferPolicy != null)
        {
            clearCache(creditTransferPolicy);
        }
        return creditTransferPolicy;
    }


    @Override
    public CreditTransferPolicy updateImpl(CreditTransferPolicy creditTransferPolicy)
    {
        boolean isNew = creditTransferPolicy.isNew();
        if (!(creditTransferPolicy instanceof CreditTransferPolicyModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(creditTransferPolicy.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(creditTransferPolicy);
                throw new IllegalArgumentException("Implement ModelWrapper in creditTransferPolicy proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException(
                    "Implement ModelWrapper in custom CreditTransferPolicy implementation " + creditTransferPolicy.getClass());
        }
        CreditTransferPolicyModelImpl creditTransferPolicyModelImpl = (CreditTransferPolicyModelImpl) creditTransferPolicy;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(creditTransferPolicy);
            }
            else
            {
                creditTransferPolicy = (CreditTransferPolicy) session.merge(creditTransferPolicy);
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
        entityCache.putResult(CreditTransferPolicyImpl.class, creditTransferPolicyModelImpl, false, true);
        cacheUniqueFindersCache(creditTransferPolicyModelImpl);
        if (isNew)
        {
            creditTransferPolicy.setNew(false);
        }
        creditTransferPolicy.resetOriginalValues();
        return creditTransferPolicy;
    }


    /**
     * Returns the credit transfer policy with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferPolicy findByPrimaryKey(Serializable primaryKey) throws NoSuchCreditTransferPolicyException
    {
        CreditTransferPolicy creditTransferPolicy = fetchByPrimaryKey(primaryKey);
        if (creditTransferPolicy == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchCreditTransferPolicyException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return creditTransferPolicy;
    }


    /**
     * Returns the credit transfer policy with the primary key or throws a
     * <code>NoSuchCreditTransferPolicyException</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy
     * @throws NoSuchCreditTransferPolicyException if a credit transfer policy with the
     *             primary key could not be found
     */
    @Override
    public CreditTransferPolicy findByPrimaryKey(long creditTransferPolicyIndex) throws NoSuchCreditTransferPolicyException
    {
        return findByPrimaryKey((Serializable) creditTransferPolicyIndex);
    }


    /**
     * Returns the credit transfer policy with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param creditTransferPolicyIndex the primary key of the credit transfer policy
     * @return the credit transfer policy, or <code>null</code> if a credit transfer
     *         policy with the primary key could not be found
     */
    @Override
    public CreditTransferPolicy fetchByPrimaryKey(long creditTransferPolicyIndex)
    {
        return fetchByPrimaryKey((Serializable) creditTransferPolicyIndex);
    }


    /**
     * Returns all the credit transfer policies.
     *
     * @return the credit transfer policies
     */
    @Override
    public List<CreditTransferPolicy> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the credit transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @return the range of credit transfer policies
     */
    @Override
    public List<CreditTransferPolicy> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the credit transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of credit transfer policies
     */
    @Override
    public List<CreditTransferPolicy> findAll(int start, int end, OrderByComparator<CreditTransferPolicy> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the credit transfer policies.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>CreditTransferPolicyModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of credit transfer policies
     * @param end the upper bound of the range of credit transfer policies (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of credit transfer policies
     */
    @Override
    public List<CreditTransferPolicy> findAll(int start, int end, OrderByComparator<CreditTransferPolicy> orderByComparator, boolean useFinderCache)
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
        List<CreditTransferPolicy> list = null;
        if (useFinderCache)
        {
            list = (List<CreditTransferPolicy>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_CREDITTRANSFERPOLICY);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_CREDITTRANSFERPOLICY;
                sql = sql.concat(CreditTransferPolicyModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<CreditTransferPolicy>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the credit transfer policies from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (CreditTransferPolicy creditTransferPolicy : findAll())
        {
            remove(creditTransferPolicy);
        }
    }


    /**
     * Returns the number of credit transfer policies.
     *
     * @return the number of credit transfer policies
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
                Query query = session.createQuery(_SQL_COUNT_CREDITTRANSFERPOLICY);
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
        return "CreditTransferPolicyIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_CREDITTRANSFERPOLICY;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return CreditTransferPolicyModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the credit transfer policy persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new CreditTransferPolicyModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
        _finderPathFetchByGifterAndGifteePlan = new FinderPath(FINDER_CLASS_NAME_ENTITY, "fetchByGifterAndGifteePlan",
                new String[]{String.class.getName(), String.class.getName()}, new String[]{"AllowedPlanIndex", "DestPlanIndex"}, true);
        _finderPathCountByGifterAndGifteePlan = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByGifterAndGifteePlan",
                new String[]{String.class.getName(), String.class.getName()}, new String[]{"AllowedPlanIndex", "DestPlanIndex"}, false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(CreditTransferPolicyImpl.class.getName());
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
    private static final String _SQL_SELECT_CREDITTRANSFERPOLICY = "SELECT creditTransferPolicy FROM CreditTransferPolicy creditTransferPolicy";
    private static final String _SQL_SELECT_CREDITTRANSFERPOLICY_WHERE = "SELECT creditTransferPolicy FROM CreditTransferPolicy creditTransferPolicy WHERE ";
    private static final String _SQL_COUNT_CREDITTRANSFERPOLICY = "SELECT COUNT(creditTransferPolicy) FROM CreditTransferPolicy creditTransferPolicy";
    private static final String _SQL_COUNT_CREDITTRANSFERPOLICY_WHERE = "SELECT COUNT(creditTransferPolicy) FROM CreditTransferPolicy creditTransferPolicy WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "creditTransferPolicy.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No CreditTransferPolicy exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No CreditTransferPolicy exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(CreditTransferPolicyPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"creditTransferPolicyIndex", "policyName", "allowedPlanIndex",
            "destPlanIndex", "allowedTransfer", "dataCommissionUnit", "chargeAmountType", "dataCommissionType", "description"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class CreditTransferPolicyModelArgumentsResolver implements ArgumentsResolver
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
            CreditTransferPolicyModelImpl creditTransferPolicyModelImpl = (CreditTransferPolicyModelImpl) baseModel;
            long columnBitmask = creditTransferPolicyModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(creditTransferPolicyModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= creditTransferPolicyModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(creditTransferPolicyModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return CreditTransferPolicyImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return CreditTransferPolicyTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(CreditTransferPolicyModelImpl creditTransferPolicyModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = creditTransferPolicyModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = creditTransferPolicyModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}