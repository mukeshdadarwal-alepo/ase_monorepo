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

import com.alepo.se.crm.pc.exception.NoSuchPromotionalOfferException;
import com.alepo.se.crm.pc.model.PromotionalOffer;
import com.alepo.se.crm.pc.model.PromotionalOfferTable;
import com.alepo.se.crm.pc.model.impl.PromotionalOfferImpl;
import com.alepo.se.crm.pc.model.impl.PromotionalOfferModelImpl;
import com.alepo.se.crm.pc.service.persistence.PromotionalOfferPersistence;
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
 * The persistence implementation for the promotional offer service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {PromotionalOfferPersistence.class, BasePersistence.class})
public class PromotionalOfferPersistenceImpl extends BasePersistenceImpl<PromotionalOffer> implements PromotionalOfferPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>PromotionalOfferUtil</code> to access the promotional offer persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = PromotionalOfferImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;
    private FinderPath _finderPathWithPaginationFindByCompanyId;
    private FinderPath _finderPathWithoutPaginationFindByCompanyId;
    private FinderPath _finderPathCountByCompanyId;


    /**
     * Returns all the promotional offers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the matching promotional offers
     */
    @Override
    public List<PromotionalOffer> findByCompanyId(long companyId)
    {
        return findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of matching promotional offers
     */
    @Override
    public List<PromotionalOffer> findByCompanyId(long companyId, int start, int end)
    {
        return findByCompanyId(companyId, start, end, null);
    }


    /**
     * Returns an ordered range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching promotional offers
     */
    @Override
    public List<PromotionalOffer> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return findByCompanyId(companyId, start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the promotional offers where companyId = &#63;.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param companyId the company ID
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of matching promotional offers
     */
    @Override
    public List<PromotionalOffer> findByCompanyId(long companyId, int start, int end, OrderByComparator<PromotionalOffer> orderByComparator,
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
        List<PromotionalOffer> list = null;
        if (useFinderCache)
        {
            list = (List<PromotionalOffer>) finderCache.getResult(finderPath, finderArgs);
            if ((list != null) && !list.isEmpty())
            {
                for (PromotionalOffer promotionalOffer : list)
                {
                    if (companyId != promotionalOffer.getCompanyId())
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
            sb.append(_SQL_SELECT_PROMOTIONALOFFER_WHERE);
            sb.append(_FINDER_COLUMN_COMPANYID_COMPANYID_2);
            if (orderByComparator != null)
            {
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
            }
            else
            {
                sb.append(PromotionalOfferModelImpl.ORDER_BY_JPQL);
            }
            String sql = sb.toString();
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                QueryPos queryPos = QueryPos.getInstance(query);
                queryPos.add(companyId);
                list = (List<PromotionalOffer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Returns the first promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional offer
     * @throws NoSuchPromotionalOfferException if a matching promotional offer could not
     *             be found
     */
    @Override
    public PromotionalOffer findByCompanyId_First(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
            throws NoSuchPromotionalOfferException
    {
        PromotionalOffer promotionalOffer = fetchByCompanyId_First(companyId, orderByComparator);
        if (promotionalOffer != null)
        {
            return promotionalOffer;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPromotionalOfferException(sb.toString());
    }


    /**
     * Returns the first promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the first matching promotional offer, or <code>null</code> if a matching
     *         promotional offer could not be found
     */
    @Override
    public PromotionalOffer fetchByCompanyId_First(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        List<PromotionalOffer> list = findByCompanyId(companyId, 0, 1, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the last promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional offer
     * @throws NoSuchPromotionalOfferException if a matching promotional offer could not
     *             be found
     */
    @Override
    public PromotionalOffer findByCompanyId_Last(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
            throws NoSuchPromotionalOfferException
    {
        PromotionalOffer promotionalOffer = fetchByCompanyId_Last(companyId, orderByComparator);
        if (promotionalOffer != null)
        {
            return promotionalOffer;
        }
        StringBundler sb = new StringBundler(4);
        sb.append(_NO_SUCH_ENTITY_WITH_KEY);
        sb.append("companyId=");
        sb.append(companyId);
        sb.append("}");
        throw new NoSuchPromotionalOfferException(sb.toString());
    }


    /**
     * Returns the last promotional offer in the ordered set where companyId = &#63;.
     *
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the last matching promotional offer, or <code>null</code> if a matching
     *         promotional offer could not be found
     */
    @Override
    public PromotionalOffer fetchByCompanyId_Last(long companyId, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        int count = countByCompanyId(companyId);
        if (count == 0)
        {
            return null;
        }
        List<PromotionalOffer> list = findByCompanyId(companyId, count - 1, count, orderByComparator);
        if (!list.isEmpty())
        {
            return list.get(0);
        }
        return null;
    }


    /**
     * Returns the promotional offers before and after the current promotional offer in
     * the ordered set where companyId = &#63;.
     *
     * @param promotionalOfferIndex the primary key of the current promotional offer
     * @param companyId the company ID
     * @param orderByComparator the comparator to order the set by (optionally
     *            <code>null</code>)
     * @return the previous, current, and next promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    @Override
    public PromotionalOffer[] findByCompanyId_PrevAndNext(long promotionalOfferIndex, long companyId,
            OrderByComparator<PromotionalOffer> orderByComparator) throws NoSuchPromotionalOfferException
    {
        PromotionalOffer promotionalOffer = findByPrimaryKey(promotionalOfferIndex);
        Session session = null;
        try
        {
            session = openSession();
            PromotionalOffer[] array = new PromotionalOfferImpl[3];
            array[0] = getByCompanyId_PrevAndNext(session, promotionalOffer, companyId, orderByComparator, true);
            array[1] = promotionalOffer;
            array[2] = getByCompanyId_PrevAndNext(session, promotionalOffer, companyId, orderByComparator, false);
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


    protected PromotionalOffer getByCompanyId_PrevAndNext(Session session, PromotionalOffer promotionalOffer, long companyId,
            OrderByComparator<PromotionalOffer> orderByComparator, boolean previous)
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
        sb.append(_SQL_SELECT_PROMOTIONALOFFER_WHERE);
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
            sb.append(PromotionalOfferModelImpl.ORDER_BY_JPQL);
        }
        String sql = sb.toString();
        Query query = session.createQuery(sql);
        query.setFirstResult(0);
        query.setMaxResults(2);
        QueryPos queryPos = QueryPos.getInstance(query);
        queryPos.add(companyId);
        if (orderByComparator != null)
        {
            for (Object orderByConditionValue : orderByComparator.getOrderByConditionValues(promotionalOffer))
            {
                queryPos.add(orderByConditionValue);
            }
        }
        List<PromotionalOffer> list = query.list();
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
     * Removes all the promotional offers where companyId = &#63; from the database.
     *
     * @param companyId the company ID
     */
    @Override
    public void removeByCompanyId(long companyId)
    {
        for (PromotionalOffer promotionalOffer : findByCompanyId(companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null))
        {
            remove(promotionalOffer);
        }
    }


    /**
     * Returns the number of promotional offers where companyId = &#63;.
     *
     * @param companyId the company ID
     * @return the number of matching promotional offers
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
            sb.append(_SQL_COUNT_PROMOTIONALOFFER_WHERE);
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

    private static final String _FINDER_COLUMN_COMPANYID_COMPANYID_2 = "promotionalOffer.companyId = ?";


    public PromotionalOfferPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("promotionalOfferIndex", "PromotionalOfferIndex");
        dbColumnNames.put("promotionalOfferName", "PromotionalOfferName");
        dbColumnNames.put("offerDescription", "OfferDescription");
        dbColumnNames.put("offerStartDate", "OfferStartDate");
        dbColumnNames.put("offerEndDate", "OfferEndDate");
        dbColumnNames.put("sqlQuery", "SqlQuery");
        dbColumnNames.put("imageName", "ImageName");
        dbColumnNames.put("priority", "Priority");
        dbColumnNames.put("products", "Products");
        dbColumnNames.put("promotionType", "PromotionType");
        setDBColumnNames(dbColumnNames);
        setModelClass(PromotionalOffer.class);
        setModelImplClass(PromotionalOfferImpl.class);
        setModelPKClass(long.class);
        setTable(PromotionalOfferTable.INSTANCE);
    }


    /**
     * Caches the promotional offer in the entity cache if it is enabled.
     *
     * @param promotionalOffer the promotional offer
     */
    @Override
    public void cacheResult(PromotionalOffer promotionalOffer)
    {
        entityCache.putResult(PromotionalOfferImpl.class, promotionalOffer.getPrimaryKey(), promotionalOffer);
    }


    /**
     * Caches the promotional offers in the entity cache if it is enabled.
     *
     * @param promotionalOffers the promotional offers
     */
    @Override
    public void cacheResult(List<PromotionalOffer> promotionalOffers)
    {
        for (PromotionalOffer promotionalOffer : promotionalOffers)
        {
            if (entityCache.getResult(PromotionalOfferImpl.class, promotionalOffer.getPrimaryKey()) == null)
            {
                cacheResult(promotionalOffer);
            }
        }
    }


    /**
     * Clears the cache for all promotional offers.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(PromotionalOfferImpl.class);
        finderCache.clearCache(PromotionalOfferImpl.class);
    }


    /**
     * Clears the cache for the promotional offer.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(PromotionalOffer promotionalOffer)
    {
        entityCache.removeResult(PromotionalOfferImpl.class, promotionalOffer);
    }


    @Override
    public void clearCache(List<PromotionalOffer> promotionalOffers)
    {
        for (PromotionalOffer promotionalOffer : promotionalOffers)
        {
            entityCache.removeResult(PromotionalOfferImpl.class, promotionalOffer);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(PromotionalOfferImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(PromotionalOfferImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new promotional offer with the primary key. Does not add the promotional
     * offer to the database.
     *
     * @param promotionalOfferIndex the primary key for the new promotional offer
     * @return the new promotional offer
     */
    @Override
    public PromotionalOffer create(long promotionalOfferIndex)
    {
        PromotionalOffer promotionalOffer = new PromotionalOfferImpl();
        promotionalOffer.setNew(true);
        promotionalOffer.setPrimaryKey(promotionalOfferIndex);
        promotionalOffer.setCompanyId(CompanyThreadLocal.getCompanyId());
        return promotionalOffer;
    }


    /**
     * Removes the promotional offer with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer that was removed
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    @Override
    public PromotionalOffer remove(long promotionalOfferIndex) throws NoSuchPromotionalOfferException
    {
        return remove((Serializable) promotionalOfferIndex);
    }


    /**
     * Removes the promotional offer with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the promotional offer
     * @return the promotional offer that was removed
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    @Override
    public PromotionalOffer remove(Serializable primaryKey) throws NoSuchPromotionalOfferException
    {
        Session session = null;
        try
        {
            session = openSession();
            PromotionalOffer promotionalOffer = (PromotionalOffer) session.get(PromotionalOfferImpl.class, primaryKey);
            if (promotionalOffer == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchPromotionalOfferException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(promotionalOffer);
        }
        catch (NoSuchPromotionalOfferException noSuchEntityException)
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
    protected PromotionalOffer removeImpl(PromotionalOffer promotionalOffer)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(promotionalOffer))
            {
                promotionalOffer = (PromotionalOffer) session.get(PromotionalOfferImpl.class, promotionalOffer.getPrimaryKeyObj());
            }
            if (promotionalOffer != null)
            {
                session.delete(promotionalOffer);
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
        if (promotionalOffer != null)
        {
            clearCache(promotionalOffer);
        }
        return promotionalOffer;
    }


    @Override
    public PromotionalOffer updateImpl(PromotionalOffer promotionalOffer)
    {
        boolean isNew = promotionalOffer.isNew();
        if (!(promotionalOffer instanceof PromotionalOfferModelImpl))
        {
            InvocationHandler invocationHandler = null;
            if (ProxyUtil.isProxyClass(promotionalOffer.getClass()))
            {
                invocationHandler = ProxyUtil.getInvocationHandler(promotionalOffer);
                throw new IllegalArgumentException("Implement ModelWrapper in promotionalOffer proxy " + invocationHandler.getClass());
            }
            throw new IllegalArgumentException("Implement ModelWrapper in custom PromotionalOffer implementation " + promotionalOffer.getClass());
        }
        PromotionalOfferModelImpl promotionalOfferModelImpl = (PromotionalOfferModelImpl) promotionalOffer;
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(promotionalOffer);
            }
            else
            {
                promotionalOffer = (PromotionalOffer) session.merge(promotionalOffer);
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
        entityCache.putResult(PromotionalOfferImpl.class, promotionalOfferModelImpl, false, true);
        if (isNew)
        {
            promotionalOffer.setNew(false);
        }
        promotionalOffer.resetOriginalValues();
        return promotionalOffer;
    }


    /**
     * Returns the promotional offer with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the promotional offer
     * @return the promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    @Override
    public PromotionalOffer findByPrimaryKey(Serializable primaryKey) throws NoSuchPromotionalOfferException
    {
        PromotionalOffer promotionalOffer = fetchByPrimaryKey(primaryKey);
        if (promotionalOffer == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchPromotionalOfferException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return promotionalOffer;
    }


    /**
     * Returns the promotional offer with the primary key or throws a
     * <code>NoSuchPromotionalOfferException</code> if it could not be found.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer
     * @throws NoSuchPromotionalOfferException if a promotional offer with the primary key
     *             could not be found
     */
    @Override
    public PromotionalOffer findByPrimaryKey(long promotionalOfferIndex) throws NoSuchPromotionalOfferException
    {
        return findByPrimaryKey((Serializable) promotionalOfferIndex);
    }


    /**
     * Returns the promotional offer with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param promotionalOfferIndex the primary key of the promotional offer
     * @return the promotional offer, or <code>null</code> if a promotional offer with the
     *         primary key could not be found
     */
    @Override
    public PromotionalOffer fetchByPrimaryKey(long promotionalOfferIndex)
    {
        return fetchByPrimaryKey((Serializable) promotionalOfferIndex);
    }


    /**
     * Returns all the promotional offers.
     *
     * @return the promotional offers
     */
    @Override
    public List<PromotionalOffer> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @return the range of promotional offers
     */
    @Override
    public List<PromotionalOffer> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of promotional offers
     */
    @Override
    public List<PromotionalOffer> findAll(int start, int end, OrderByComparator<PromotionalOffer> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the promotional offers.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>PromotionalOfferModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of promotional offers
     * @param end the upper bound of the range of promotional offers (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of promotional offers
     */
    @Override
    public List<PromotionalOffer> findAll(int start, int end, OrderByComparator<PromotionalOffer> orderByComparator, boolean useFinderCache)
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
        List<PromotionalOffer> list = null;
        if (useFinderCache)
        {
            list = (List<PromotionalOffer>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_PROMOTIONALOFFER);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_PROMOTIONALOFFER;
                sql = sql.concat(PromotionalOfferModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<PromotionalOffer>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the promotional offers from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (PromotionalOffer promotionalOffer : findAll())
        {
            remove(promotionalOffer);
        }
    }


    /**
     * Returns the number of promotional offers.
     *
     * @return the number of promotional offers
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
                Query query = session.createQuery(_SQL_COUNT_PROMOTIONALOFFER);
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
        return "PromotionalOfferIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_PROMOTIONALOFFER;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return PromotionalOfferModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the promotional offer persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new PromotionalOfferModelArgumentsResolver(),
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
        entityCache.removeCache(PromotionalOfferImpl.class.getName());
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
    private static final String _SQL_SELECT_PROMOTIONALOFFER = "SELECT promotionalOffer FROM PromotionalOffer promotionalOffer";
    private static final String _SQL_SELECT_PROMOTIONALOFFER_WHERE = "SELECT promotionalOffer FROM PromotionalOffer promotionalOffer WHERE ";
    private static final String _SQL_COUNT_PROMOTIONALOFFER = "SELECT COUNT(promotionalOffer) FROM PromotionalOffer promotionalOffer";
    private static final String _SQL_COUNT_PROMOTIONALOFFER_WHERE = "SELECT COUNT(promotionalOffer) FROM PromotionalOffer promotionalOffer WHERE ";
    private static final String _ORDER_BY_ENTITY_ALIAS = "promotionalOffer.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No PromotionalOffer exists with the primary key ";
    private static final String _NO_SUCH_ENTITY_WITH_KEY = "No PromotionalOffer exists with the key {";
    private static final Log _log = LogFactoryUtil.getLog(PromotionalOfferPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"promotionalOfferIndex", "promotionalOfferName",
            "offerDescription", "offerStartDate", "offerEndDate", "sqlQuery", "imageName", "priority", "products", "promotionType"});


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class PromotionalOfferModelArgumentsResolver implements ArgumentsResolver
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
            PromotionalOfferModelImpl promotionalOfferModelImpl = (PromotionalOfferModelImpl) baseModel;
            long columnBitmask = promotionalOfferModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(promotionalOfferModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= promotionalOfferModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(promotionalOfferModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return PromotionalOfferImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return PromotionalOfferTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(PromotionalOfferModelImpl promotionalOfferModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = promotionalOfferModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = promotionalOfferModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}