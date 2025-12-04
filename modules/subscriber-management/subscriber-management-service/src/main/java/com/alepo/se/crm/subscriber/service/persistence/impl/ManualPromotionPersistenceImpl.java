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

import com.alepo.se.crm.subscriber.exception.NoSuchManualPromotionException;
import com.alepo.se.crm.subscriber.model.ManualPromotion;
import com.alepo.se.crm.subscriber.model.ManualPromotionTable;
import com.alepo.se.crm.subscriber.model.impl.ManualPromotionImpl;
import com.alepo.se.crm.subscriber.model.impl.ManualPromotionModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.ManualPromotionPersistence;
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
 * The persistence implementation for the manual promotion service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ManualPromotionPersistence.class, BasePersistence.class})
public class ManualPromotionPersistenceImpl extends BasePersistenceImpl<ManualPromotion> implements ManualPromotionPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ManualPromotionUtil</code> to access the manual promotion persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ManualPromotionImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the manual promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching manual promotions
     */
    @Override
    public List<ManualPromotion> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the manual promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @return the range of matching manual promotions
     */
    @Override
    public List<ManualPromotion> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the manual promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching manual promotions
     */
    @Override
    public List<ManualPromotion> findByCompanyId(long companyId, int start, int end, OrderByComparator<ManualPromotion> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the manual promotions where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching manual promotions
     */
    @Override
    public List<ManualPromotion> findByCompanyId(long companyId, int start, int end, OrderByComparator<ManualPromotion> orderByComparator,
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
        List<ManualPromotion> list = null;
        if (useFinderCache)
        {
            list = (List<ManualPromotion>) dummyFinderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (ManualPromotion manualPromotion : list)
                {
                    if (companyId != manualPromotion.getCompanyId())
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
            sb.append(_SQL_SELECT_MANUALPROMOTION_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(ManualPromotionModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<ManualPromotion>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual promotion
     * @throws NoSuchManualPromotionException if a matching manual promotion could not be
     *             found
     */
    @Override
    public ManualPromotion findByCompanyId_First(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
            throws NoSuchManualPromotionException
    {
        ManualPromotion manualPromotion = fetchByCompanyId_First(companyId, orderByComparator);
        if (manualPromotion != null)
        {
            return manualPromotion;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchManualPromotionException(sb.toString());
    }


    /**
     * Returns the first manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching manual promotion, or <code>null</code> if a matching
     *         manual promotion could not be found
     */
    @Override
    public ManualPromotion fetchByCompanyId_First(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
    {
        List<ManualPromotion> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual promotion
     * @throws NoSuchManualPromotionException if a matching manual promotion could not be
     *             found
     */
    @Override
    public ManualPromotion findByCompanyId_Last(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
            throws NoSuchManualPromotionException
    {
        ManualPromotion manualPromotion = fetchByCompanyId_Last(companyId, orderByComparator);
        if (manualPromotion != null)
        {
            return manualPromotion;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchManualPromotionException(sb.toString());
    }


    /**
     * Returns the last manual promotion in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching manual promotion, or <code>null</code> if a matching
     *         manual promotion could not be found
     */
    @Override
    public ManualPromotion fetchByCompanyId_Last(long companyId, OrderByComparator<ManualPromotion> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<ManualPromotion> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the manual promotions before and after the current manual promotion in the
     * ordered set where companyId = &#63;.
     *
     * @param manualPromotionIndex the primary key of the current manual promotion
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next manual promotion
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    @Override
    public ManualPromotion[] findByCompanyId_PrevAndNext(long manualPromotionIndex, long companyId,
            OrderByComparator<ManualPromotion> orderByComparator) throws NoSuchManualPromotionException
    {
        ManualPromotion manualPromotion = findByPrimaryKey(manualPromotionIndex);
        Session session = null;
        try
        {
            session = openSession();
            ManualPromotion[] array = new ManualPromotionImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, manualPromotion, companyId, orderByComparator, true);
            array[1] = manualPromotion;
            array[2] = getByCompanyId_PrevAndNext(session, manualPromotion, companyId, orderByComparator, false);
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


    protected ManualPromotion getByCompanyId_PrevAndNext(Session session, ManualPromotion manualPromotion, long companyId,
            OrderByComparator<ManualPromotion> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_MANUALPROMOTION_WHERE);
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
            sb.append(ManualPromotionModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(manualPromotion))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<ManualPromotion> list = query.list();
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
     * Removes all the manual promotions where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (ManualPromotion manualPromotion : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(manualPromotion);
        }
    }


    /**
     * Returns the number of manual promotions where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching manual promotions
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
            sb.append(_SQL_COUNT_MANUALPROMOTION_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "manualPromotion.companyId = ?";


    public ManualPromotionPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("manualPromotionIndex", "ManualPromotionIndex");
        dbColumnNames.put("userIndex", "UserIndex");
        dbColumnNames.put("promotionalOfferIndex", "PromotionalOfferIndex");
        dbColumnNames.put("offerGivenBy", "OfferGivenBy");
        dbColumnNames.put("offerGivenDate", "OfferGivenDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(ManualPromotion.class);
        setModelImplClass(ManualPromotionImpl.class);
        setModelPKClass(long.class);
        setTable(ManualPromotionTable.INSTANCE);
    }


    /**
     * Caches the manual promotion in the entity cache if it is enabled.
     *
     * @param manualPromotion the manual promotion
     */
    @Override
    public void cacheResult(ManualPromotion manualPromotion)
    {
        dummyEntityCache.putResult(ManualPromotionImpl.class, manualPromotion.getPrimaryKey(), manualPromotion);
    }


    /**
     * Caches the manual promotions in the entity cache if it is enabled.
     *
     * @param manualPromotions the manual promotions
     */
    @Override
    public void cacheResult(List<ManualPromotion> manualPromotions)
    {
        for (ManualPromotion manualPromotion : manualPromotions)
        {
            if (dummyEntityCache.getResult(ManualPromotionImpl.class, manualPromotion.getPrimaryKey()) == null)
            {
                cacheResult(manualPromotion);
            }
        }
    }


    /**
     * Clears the cache for all manual promotions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ManualPromotionImpl.class);
        dummyFinderCache.clearCache(ManualPromotionImpl.class);
    }


    /**
     * Clears the cache for the manual promotion.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ManualPromotion manualPromotion)
    {
        dummyEntityCache.removeResult(ManualPromotionImpl.class, manualPromotion);
    }


    @Override
    public void clearCache(List<ManualPromotion> manualPromotions)
    {
        for (ManualPromotion manualPromotion : manualPromotions)
        {
            dummyEntityCache.removeResult(ManualPromotionImpl.class, manualPromotion);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ManualPromotionImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ManualPromotionImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new manual promotion with the primary key. Does not add the manual
     * promotion to the database.
     *
     * @param manualPromotionIndex the primary key for the new manual promotion
     * @return the new manual promotion
     */
    @Override
    public ManualPromotion create(long manualPromotionIndex)
    {
        ManualPromotion manualPromotion = new ManualPromotionImpl();
        manualPromotion.setNew(true);
        manualPromotion.setPrimaryKey(manualPromotionIndex);
        manualPromotion.setCompanyId(CompanyThreadLocal.getCompanyId());
        return manualPromotion;
    }


    /**
     * Removes the manual promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion that was removed
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    @Override
    public ManualPromotion remove(long manualPromotionIndex) throws NoSuchManualPromotionException
    {
        return remove((Serializable) manualPromotionIndex);
    }


    /**
     * Removes the manual promotion with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the manual promotion
     * @return the manual promotion that was removed
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    @Override
    public ManualPromotion remove(Serializable primaryKey) throws NoSuchManualPromotionException
    {
        Session session = null;
        try
        {
            session = openSession();
            ManualPromotion manualPromotion = (ManualPromotion) session.get(ManualPromotionImpl.class, primaryKey);
            if (manualPromotion == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchManualPromotionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(manualPromotion);
        }
        catch (NoSuchManualPromotionException noSuchEntityException)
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
    protected ManualPromotion removeImpl(ManualPromotion manualPromotion)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(manualPromotion))
            {
                manualPromotion = (ManualPromotion) session.get(ManualPromotionImpl.class, manualPromotion.getPrimaryKeyObj());
            }
            if (manualPromotion != null)
            {
                session.delete(manualPromotion);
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
        if (manualPromotion != null)
        {
            clearCache(manualPromotion);
        }
        return manualPromotion;
    }


    @Override
    public ManualPromotion updateImpl(ManualPromotion manualPromotion)
    {
        boolean isNew = manualPromotion.isNew();
        if (!(manualPromotion instanceof ManualPromotionModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(manualPromotion.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(manualPromotion);
                throw new IllegalArgumentException("Implement ModelWrapper in manualPromotion proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom ManualPromotion implementation " + manualPromotion.getClass());
        }
        ManualPromotionModelImpl manualPromotionModelImpl = (ManualPromotionModelImpl) manualPromotion;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(manualPromotion);
            }
            else
            {
                manualPromotion = (ManualPromotion) session.merge(manualPromotion);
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
        dummyEntityCache.putResult(ManualPromotionImpl.class, manualPromotionModelImpl, false, true);
        if (isNew)
        {
            manualPromotion.setNew(false);
        }
        manualPromotion.resetOriginalValues();
        return manualPromotion;
    }


    /**
     * Returns the manual promotion with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the manual promotion
     * @return the manual promotion
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    @Override
    public ManualPromotion findByPrimaryKey(Serializable primaryKey) throws NoSuchManualPromotionException
    {
        ManualPromotion manualPromotion = fetchByPrimaryKey(primaryKey);
        if (manualPromotion == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchManualPromotionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return manualPromotion;
    }


    /**
     * Returns the manual promotion with the primary key or throws a
     * <code>NoSuchManualPromotionException</code> if it could not be found.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion
     * @throws NoSuchManualPromotionException if a manual promotion with the primary key
     *             could not be found
     */
    @Override
    public ManualPromotion findByPrimaryKey(long manualPromotionIndex) throws NoSuchManualPromotionException
    {
        return findByPrimaryKey((Serializable) manualPromotionIndex);
    }


    /**
     * Returns the manual promotion with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param manualPromotionIndex the primary key of the manual promotion
     * @return the manual promotion, or <code>null</code> if a manual promotion with the
     *         primary key could not be found
     */
    @Override
    public ManualPromotion fetchByPrimaryKey(long manualPromotionIndex)
    {
        return fetchByPrimaryKey((Serializable) manualPromotionIndex);
    }


    /**
     * Returns all the manual promotions.
     *
     * @return the manual promotions
     */
    @Override
    public List<ManualPromotion> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the manual promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @return the range of manual promotions
     */
    @Override
    public List<ManualPromotion> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the manual promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of manual promotions
     */
    @Override
    public List<ManualPromotion> findAll(int start, int end, OrderByComparator<ManualPromotion> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the manual promotions.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ManualPromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of manual promotions
     * @param end the upper bound of the range of manual promotions (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of manual promotions
     */
    @Override
    public List<ManualPromotion> findAll(int start, int end, OrderByComparator<ManualPromotion> orderByComparator, boolean useFinderCache)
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
        List<ManualPromotion> list = null;
        if (useFinderCache)
        {
            list = (List<ManualPromotion>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_MANUALPROMOTION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_MANUALPROMOTION;
                sql = sql.concat(ManualPromotionModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ManualPromotion>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the manual promotions from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ManualPromotion manualPromotion : findAll())
        {
            remove(manualPromotion);
        }
    }


    /**
     * Returns the number of manual promotions.
     *
     * @return the number of manual promotions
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
                Query query = session.createQuery(_SQL_COUNT_MANUALPROMOTION);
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
        return "ManualPromotionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_MANUALPROMOTION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ManualPromotionModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the manual promotion persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ManualPromotionModelArgumentsResolver(),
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
        dummyEntityCache.removeCache(ManualPromotionImpl.class.getName());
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
    private static final String _SQL_SELECT_MANUALPROMOTION = "SELECT manualPromotion FROM ManualPromotion manualPromotion";
    private static final String _SQL_SELECT_MANUALPROMOTION_WHERE = "SELECT manualPromotion FROM ManualPromotion manualPromotion WHERE ";
    private static final String _SQL_COUNT_MANUALPROMOTION = "SELECT COUNT(manualPromotion) FROM ManualPromotion manualPromotion";
    private static final String _SQL_COUNT_MANUALPROMOTION_WHERE = "SELECT COUNT(manualPromotion) FROM ManualPromotion manualPromotion WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "manualPromotion.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ManualPromotion exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No ManualPromotion exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(ManualPromotionPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"manualPromotionIndex", "userIndex", "promotionalOfferIndex", "offerGivenBy", "offerGivenDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ManualPromotionModelArgumentsResolver implements ArgumentsResolver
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
            ManualPromotionModelImpl manualPromotionModelImpl = (ManualPromotionModelImpl) baseModel;
            long columnBitmask = manualPromotionModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(manualPromotionModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= manualPromotionModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(manualPromotionModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ManualPromotionImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ManualPromotionTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ManualPromotionModelImpl manualPromotionModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = manualPromotionModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = manualPromotionModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}