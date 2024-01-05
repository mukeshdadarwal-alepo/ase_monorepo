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

import com.alepo.se.crm.subscriber.exception.NoSuchBillingAllowancePromotionException;
import com.alepo.se.crm.subscriber.model.BillingAllowancePromotion;
import com.alepo.se.crm.subscriber.model.BillingAllowancePromotionTable;
import com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionImpl;
import com.alepo.se.crm.subscriber.model.impl.BillingAllowancePromotionModelImpl;
import com.alepo.se.crm.subscriber.service.persistence.BillingAllowancePromotionPersistence;
import com.alepo.se.crm.subscriber.service.persistence.impl.constants.subscriberPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.ArgumentsResolver;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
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
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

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
 * The persistence implementation for the billing allowance promotion service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BillingAllowancePromotionPersistence.class, BasePersistence.class})
public class BillingAllowancePromotionPersistenceImpl extends BasePersistenceImpl<BillingAllowancePromotion>
        implements
            BillingAllowancePromotionPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BillingAllowancePromotionUtil</code> to access the billing allowance
     * promotion persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to
     * regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BillingAllowancePromotionImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public BillingAllowancePromotionPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("promotionIndex", "PromotionIndex");
        dbColumnNames.put("subscriberIndex", "SubscriberIndex");
        dbColumnNames.put("offerId", "OfferId");
        dbColumnNames.put("promotionDate", "PromotionDate");
        setDBColumnNames(dbColumnNames);
        setModelClass(BillingAllowancePromotion.class);
        setModelImplClass(BillingAllowancePromotionImpl.class);
        setModelPKClass(long.class);
        setTable(BillingAllowancePromotionTable.INSTANCE);
    }


    /**
     * Caches the billing allowance promotion in the entity cache if it is enabled.
     *
     * @param billingAllowancePromotion the billing allowance promotion
     */
    @Override
    public void cacheResult(BillingAllowancePromotion billingAllowancePromotion)
    {
        dummyEntityCache.putResult(BillingAllowancePromotionImpl.class, billingAllowancePromotion.getPrimaryKey(), billingAllowancePromotion);
    }


    /**
     * Caches the billing allowance promotions in the entity cache if it is enabled.
     *
     * @param billingAllowancePromotions the billing allowance promotions
     */
    @Override
    public void cacheResult(List<BillingAllowancePromotion> billingAllowancePromotions)
    {
        for (BillingAllowancePromotion billingAllowancePromotion : billingAllowancePromotions)
        {
            if (dummyEntityCache.getResult(BillingAllowancePromotionImpl.class, billingAllowancePromotion.getPrimaryKey()) == null)
            {
                cacheResult(billingAllowancePromotion);
            }
        }
    }


    /**
     * Clears the cache for all billing allowance promotions.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BillingAllowancePromotionImpl.class);
        dummyFinderCache.clearCache(BillingAllowancePromotionImpl.class);
    }


    /**
     * Clears the cache for the billing allowance promotion.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BillingAllowancePromotion billingAllowancePromotion)
    {
        dummyEntityCache.removeResult(BillingAllowancePromotionImpl.class, billingAllowancePromotion);
    }


    @Override
    public void clearCache(List<BillingAllowancePromotion> billingAllowancePromotions)
    {
        for (BillingAllowancePromotion billingAllowancePromotion : billingAllowancePromotions)
        {
            dummyEntityCache.removeResult(BillingAllowancePromotionImpl.class, billingAllowancePromotion);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BillingAllowancePromotionImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BillingAllowancePromotionImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new billing allowance promotion with the primary key. Does not add the
     * billing allowance promotion to the database.
     *
     * @param promotionIndex the primary key for the new billing allowance promotion
     * @return the new billing allowance promotion
     */
    @Override
    public BillingAllowancePromotion create(long promotionIndex)
    {
        BillingAllowancePromotion billingAllowancePromotion = new BillingAllowancePromotionImpl();
        billingAllowancePromotion.setNew(true);
        billingAllowancePromotion.setPrimaryKey(promotionIndex);
        return billingAllowancePromotion;
    }


    /**
     * Removes the billing allowance promotion with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion that was removed
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    @Override
    public BillingAllowancePromotion remove(long promotionIndex) throws NoSuchBillingAllowancePromotionException
    {
        return remove((Serializable) promotionIndex);
    }


    /**
     * Removes the billing allowance promotion with the primary key from the database.
     * Also notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the billing allowance promotion
     * @return the billing allowance promotion that was removed
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    @Override
    public BillingAllowancePromotion remove(Serializable primaryKey) throws NoSuchBillingAllowancePromotionException
    {
        Session session = null;
        try
        {
            session = openSession();
            BillingAllowancePromotion billingAllowancePromotion = (BillingAllowancePromotion) session.get(BillingAllowancePromotionImpl.class,
                    primaryKey);
            if (billingAllowancePromotion == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBillingAllowancePromotionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(billingAllowancePromotion);
        }
        catch (NoSuchBillingAllowancePromotionException noSuchEntityException)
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
    protected BillingAllowancePromotion removeImpl(BillingAllowancePromotion billingAllowancePromotion)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(billingAllowancePromotion))
            {
                billingAllowancePromotion = (BillingAllowancePromotion) session.get(BillingAllowancePromotionImpl.class,
                        billingAllowancePromotion.getPrimaryKeyObj());
            }
            if (billingAllowancePromotion != null)
            {
                session.delete(billingAllowancePromotion);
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
        if (billingAllowancePromotion != null)
        {
            clearCache(billingAllowancePromotion);
        }
        return billingAllowancePromotion;
    }


    @Override
    public BillingAllowancePromotion updateImpl(BillingAllowancePromotion billingAllowancePromotion)
    {
        boolean isNew = billingAllowancePromotion.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(billingAllowancePromotion);
            }
            else
            {
                billingAllowancePromotion = (BillingAllowancePromotion) session.merge(billingAllowancePromotion);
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
        dummyEntityCache.putResult(BillingAllowancePromotionImpl.class, billingAllowancePromotion, false, true);
        if (isNew)
        {
            billingAllowancePromotion.setNew(false);
        }
        billingAllowancePromotion.resetOriginalValues();
        return billingAllowancePromotion;
    }


    /**
     * Returns the billing allowance promotion with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the billing allowance promotion
     * @return the billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    @Override
    public BillingAllowancePromotion findByPrimaryKey(Serializable primaryKey) throws NoSuchBillingAllowancePromotionException
    {
        BillingAllowancePromotion billingAllowancePromotion = fetchByPrimaryKey(primaryKey);
        if (billingAllowancePromotion == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBillingAllowancePromotionException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return billingAllowancePromotion;
    }


    /**
     * Returns the billing allowance promotion with the primary key or throws a
     * <code>NoSuchBillingAllowancePromotionException</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion
     * @throws NoSuchBillingAllowancePromotionException if a billing allowance promotion
     *             with the primary key could not be found
     */
    @Override
    public BillingAllowancePromotion findByPrimaryKey(long promotionIndex) throws NoSuchBillingAllowancePromotionException
    {
        return findByPrimaryKey((Serializable) promotionIndex);
    }


    /**
     * Returns the billing allowance promotion with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param promotionIndex the primary key of the billing allowance promotion
     * @return the billing allowance promotion, or <code>null</code> if a billing
     *         allowance promotion with the primary key could not be found
     */
    @Override
    public BillingAllowancePromotion fetchByPrimaryKey(long promotionIndex)
    {
        return fetchByPrimaryKey((Serializable) promotionIndex);
    }


    /**
     * Returns all the billing allowance promotions.
     *
     * @return the billing allowance promotions
     */
    @Override
    public List<BillingAllowancePromotion> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the billing allowance promotions.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @return the range of billing allowance promotions
     */
    @Override
    public List<BillingAllowancePromotion> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the billing allowance promotions.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of billing allowance promotions
     */
    @Override
    public List<BillingAllowancePromotion> findAll(int start, int end, OrderByComparator<BillingAllowancePromotion> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the billing allowance promotions.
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
     * <code>BillingAllowancePromotionModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of billing allowance promotions
     * @param end the upper bound of the range of billing allowance promotions (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of billing allowance promotions
     */
    @Override
    public List<BillingAllowancePromotion> findAll(int start, int end, OrderByComparator<BillingAllowancePromotion> orderByComparator,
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
        List<BillingAllowancePromotion> list = null;
        if (useFinderCache)
        {
            list = (List<BillingAllowancePromotion>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BILLINGALLOWANCEPROMOTION);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BILLINGALLOWANCEPROMOTION;
                sql = sql.concat(BillingAllowancePromotionModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BillingAllowancePromotion>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the billing allowance promotions from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BillingAllowancePromotion billingAllowancePromotion : findAll())
        {
            remove(billingAllowancePromotion);
        }
    }


    /**
     * Returns the number of billing allowance promotions.
     *
     * @return the number of billing allowance promotions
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
                Query query = session.createQuery(_SQL_COUNT_BILLINGALLOWANCEPROMOTION);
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
        return "PromotionIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BILLINGALLOWANCEPROMOTION;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BillingAllowancePromotionModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the billing allowance promotion persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new BillingAllowancePromotionModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(BillingAllowancePromotionImpl.class.getName());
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
    private static final String _SQL_SELECT_BILLINGALLOWANCEPROMOTION = "SELECT billingAllowancePromotion FROM BillingAllowancePromotion billingAllowancePromotion";
    private static final String _SQL_COUNT_BILLINGALLOWANCEPROMOTION = "SELECT COUNT(billingAllowancePromotion) FROM BillingAllowancePromotion billingAllowancePromotion";
    private static final String _ORDER_BY_ENTITY_ALIAS = "billingAllowancePromotion.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BillingAllowancePromotion exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(BillingAllowancePromotionPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil
            .fromArray(new String[]{"promotionIndex", "subscriberIndex", "offerId", "promotionDate"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BillingAllowancePromotionModelArgumentsResolver implements ArgumentsResolver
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
            BillingAllowancePromotionModelImpl billingAllowancePromotionModelImpl = (BillingAllowancePromotionModelImpl) baseModel;
            long columnBitmask = billingAllowancePromotionModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(billingAllowancePromotionModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= billingAllowancePromotionModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(billingAllowancePromotionModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BillingAllowancePromotionImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BillingAllowancePromotionTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BillingAllowancePromotionModelImpl billingAllowancePromotionModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = billingAllowancePromotionModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = billingAllowancePromotionModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}