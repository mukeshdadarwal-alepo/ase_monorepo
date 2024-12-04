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
package com.alepo.se.crm.billing.service.persistence.impl;

import com.alepo.se.crm.billing.exception.NoSuchBillsSectionsException;
import com.alepo.se.crm.billing.model.BillsSections;
import com.alepo.se.crm.billing.model.BillsSectionsTable;
import com.alepo.se.crm.billing.model.impl.BillsSectionsImpl;
import com.alepo.se.crm.billing.model.impl.BillsSectionsModelImpl;
import com.alepo.se.crm.billing.service.persistence.BillsSectionsPK;
import com.alepo.se.crm.billing.service.persistence.BillsSectionsPersistence;
import com.alepo.se.crm.billing.service.persistence.impl.constants.billingPersistenceConstants;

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
 * The persistence implementation for the bills sections service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {BillsSectionsPersistence.class, BasePersistence.class})
public class BillsSectionsPersistenceImpl extends BasePersistenceImpl<BillsSections> implements BillsSectionsPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>BillsSectionsUtil</code> to access the bills sections persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = BillsSectionsImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public BillsSectionsPersistenceImpl()
    {
        Map<String, String> dbColumnNames = new HashMap<String, String>();
        dbColumnNames.put("billSectionIndex", "BillSectionIndex");
        dbColumnNames.put("billIndex", "BillIndex");
        dbColumnNames.put("type", "Type");
        dbColumnNames.put("charge", "Charge");
        dbColumnNames.put("infoOne", "Info1");
        dbColumnNames.put("infoTwo", "Info2");
        dbColumnNames.put("infoThree", "Info3");
        dbColumnNames.put("remark", "Remark");
        dbColumnNames.put("glCode", "GLCode");
        dbColumnNames.put("foreignCurrencyCharge", "ForeignCurrencyCharge");
        dbColumnNames.put("customField1", "CustomField1");
        dbColumnNames.put("customField2", "CustomField2");
        dbColumnNames.put("customField3", "CustomField3");
        dbColumnNames.put("customField4", "CustomField4");
        dbColumnNames.put("customField5", "CustomField5");
        dbColumnNames.put("serviceTransactionIndex", "ServiceTransactionIndex");
        dbColumnNames.put("serviceOptionIndex", "ServiceOptionIndex");
        dbColumnNames.put("productIndex", "ProductIndex");
        setDBColumnNames(dbColumnNames);
        setModelClass(BillsSections.class);
        setModelImplClass(BillsSectionsImpl.class);
        setModelPKClass(BillsSectionsPK.class);
        setTable(BillsSectionsTable.INSTANCE);
    }


    /**
     * Caches the bills sections in the entity cache if it is enabled.
     *
     * @param billsSections the bills sections
     */
    @Override
    public void cacheResult(BillsSections billsSections)
    {
        dummyEntityCache.putResult(BillsSectionsImpl.class, billsSections.getPrimaryKey(), billsSections);
    }


    /**
     * Caches the bills sectionses in the entity cache if it is enabled.
     *
     * @param billsSectionses the bills sectionses
     */
    @Override
    public void cacheResult(List<BillsSections> billsSectionses)
    {
        for (BillsSections billsSections : billsSectionses)
        {
            if (dummyEntityCache.getResult(BillsSectionsImpl.class, billsSections.getPrimaryKey()) == null)
            {
                cacheResult(billsSections);
            }
        }
    }


    /**
     * Clears the cache for all bills sectionses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(BillsSectionsImpl.class);
        dummyFinderCache.clearCache(BillsSectionsImpl.class);
    }


    /**
     * Clears the cache for the bills sections.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(BillsSections billsSections)
    {
        dummyEntityCache.removeResult(BillsSectionsImpl.class, billsSections);
    }


    @Override
    public void clearCache(List<BillsSections> billsSectionses)
    {
        for (BillsSections billsSections : billsSectionses)
        {
            dummyEntityCache.removeResult(BillsSectionsImpl.class, billsSections);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(BillsSectionsImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(BillsSectionsImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new bills sections with the primary key. Does not add the bills sections
     * to the database.
     *
     * @param billsSectionsPK the primary key for the new bills sections
     * @return the new bills sections
     */
    @Override
    public BillsSections create(BillsSectionsPK billsSectionsPK)
    {
        BillsSections billsSections = new BillsSectionsImpl();
        billsSections.setNew(true);
        billsSections.setPrimaryKey(billsSectionsPK);
        return billsSections;
    }


    /**
     * Removes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections remove(BillsSectionsPK billsSectionsPK) throws NoSuchBillsSectionsException
    {
        return remove((Serializable) billsSectionsPK);
    }


    /**
     * Removes the bills sections with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the bills sections
     * @return the bills sections that was removed
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections remove(Serializable primaryKey) throws NoSuchBillsSectionsException
    {
        Session session = null;
        try
        {
            session = openSession();
            BillsSections billsSections = (BillsSections) session.get(BillsSectionsImpl.class, primaryKey);
            if (billsSections == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchBillsSectionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(billsSections);
        }
        catch (NoSuchBillsSectionsException noSuchEntityException)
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
    protected BillsSections removeImpl(BillsSections billsSections)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(billsSections))
            {
                billsSections = (BillsSections) session.get(BillsSectionsImpl.class, billsSections.getPrimaryKeyObj());
            }
            if (billsSections != null)
            {
                session.delete(billsSections);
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
        if (billsSections != null)
        {
            clearCache(billsSections);
        }
        return billsSections;
    }


    @Override
    public BillsSections updateImpl(BillsSections billsSections)
    {
        boolean isNew = billsSections.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(billsSections);
            }
            else
            {
                billsSections = (BillsSections) session.merge(billsSections);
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
        dummyEntityCache.putResult(BillsSectionsImpl.class, billsSections, false, true);
        if (isNew)
        {
            billsSections.setNew(false);
        }
        billsSections.resetOriginalValues();
        return billsSections;
    }


    /**
     * Returns the bills sections with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the bills sections
     * @return the bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections findByPrimaryKey(Serializable primaryKey) throws NoSuchBillsSectionsException
    {
        BillsSections billsSections = fetchByPrimaryKey(primaryKey);
        if (billsSections == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchBillsSectionsException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return billsSections;
    }


    /**
     * Returns the bills sections with the primary key or throws a
     * <code>NoSuchBillsSectionsException</code> if it could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections
     * @throws NoSuchBillsSectionsException if a bills sections with the primary key could
     *             not be found
     */
    @Override
    public BillsSections findByPrimaryKey(BillsSectionsPK billsSectionsPK) throws NoSuchBillsSectionsException
    {
        return findByPrimaryKey((Serializable) billsSectionsPK);
    }


    /**
     * Returns the bills sections with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param billsSectionsPK the primary key of the bills sections
     * @return the bills sections, or <code>null</code> if a bills sections with the
     *         primary key could not be found
     */
    @Override
    public BillsSections fetchByPrimaryKey(BillsSectionsPK billsSectionsPK)
    {
        return fetchByPrimaryKey((Serializable) billsSectionsPK);
    }


    /**
     * Returns all the bills sectionses.
     *
     * @return the bills sectionses
     */
    @Override
    public List<BillsSections> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @return the range of bills sectionses
     */
    @Override
    public List<BillsSections> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of bills sectionses
     */
    @Override
    public List<BillsSections> findAll(int start, int end, OrderByComparator<BillsSections> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the bills sectionses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>BillsSectionsModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bills sectionses
     * @param end the upper bound of the range of bills sectionses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of bills sectionses
     */
    @Override
    public List<BillsSections> findAll(int start, int end, OrderByComparator<BillsSections> orderByComparator, boolean useFinderCache)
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
        List<BillsSections> list = null;
        if (useFinderCache)
        {
            list = (List<BillsSections>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_BILLSSECTIONS);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_BILLSSECTIONS;
                sql = sql.concat(BillsSectionsModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<BillsSections>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the bills sectionses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (BillsSections billsSections : findAll())
        {
            remove(billsSections);
        }
    }


    /**
     * Returns the number of bills sectionses.
     *
     * @return the number of bills sectionses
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
                Query query = session.createQuery(_SQL_COUNT_BILLSSECTIONS);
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
    public Set<String> getCompoundPKColumnNames()
    {
        return _compoundPKColumnNames;
    }


    @Override
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "billsSectionsPK";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_BILLSSECTIONS;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return BillsSectionsModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the bills sections persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new BillsSectionsModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(BillsSectionsImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = billingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = billingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_BILLSSECTIONS = "SELECT billsSections FROM BillsSections billsSections";
    private static final String _SQL_COUNT_BILLSSECTIONS = "SELECT COUNT(billsSections) FROM BillsSections billsSections";
    private static final String _ORDER_BY_ENTITY_ALIAS = "billsSections.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No BillsSections exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(BillsSectionsPersistenceImpl.class);
    private static final Set<String> _badColumnNames = SetUtil.fromArray(new String[]{"billSectionIndex", "billIndex", "type", "charge", "infoOne",
            "infoTwo", "infoThree", "remark", "glCode", "foreignCurrencyCharge", "customField1", "customField2", "customField3", "customField4",
            "customField5", "serviceTransactionIndex", "serviceOptionIndex", "productIndex"});
    private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(new String[]{"billSectionIndex", "billIndex"});


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class BillsSectionsModelArgumentsResolver implements ArgumentsResolver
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
            BillsSectionsModelImpl billsSectionsModelImpl = (BillsSectionsModelImpl) baseModel;
            long columnBitmask = billsSectionsModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(billsSectionsModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= billsSectionsModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(billsSectionsModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return BillsSectionsImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return BillsSectionsTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(BillsSectionsModelImpl billsSectionsModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = billsSectionsModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = billsSectionsModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}