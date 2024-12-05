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
package com.alepo.report.birt.service.persistence.impl;

import com.alepo.report.birt.exception.NoSuchReportRoleMappingException;
import com.alepo.report.birt.model.ReportRoleMapping;
import com.alepo.report.birt.model.ReportRoleMappingTable;
import com.alepo.report.birt.model.impl.ReportRoleMappingImpl;
import com.alepo.report.birt.model.impl.ReportRoleMappingModelImpl;
import com.alepo.report.birt.service.persistence.ReportRoleMappingPersistence;
import com.alepo.report.birt.service.persistence.impl.constants.reportsPersistenceConstants;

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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.persistence.BasePersistence;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.HashMapDictionary;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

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
 * The persistence implementation for the report role mapping service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {ReportRoleMappingPersistence.class, BasePersistence.class})
public class ReportRoleMappingPersistenceImpl extends BasePersistenceImpl<ReportRoleMapping> implements ReportRoleMappingPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ReportRoleMappingUtil</code> to access the report role mapping persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ReportRoleMappingImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public ReportRoleMappingPersistenceImpl()
    {
        setModelClass(ReportRoleMapping.class);
        setModelImplClass(ReportRoleMappingImpl.class);
        setModelPKClass(long.class);
        setTable(ReportRoleMappingTable.INSTANCE);
    }


    /**
     * Caches the report role mapping in the entity cache if it is enabled.
     *
     * @param reportRoleMapping the report role mapping
     */
    @Override
    public void cacheResult(ReportRoleMapping reportRoleMapping)
    {
        dummyEntityCache.putResult(ReportRoleMappingImpl.class, reportRoleMapping.getPrimaryKey(), reportRoleMapping);
    }


    /**
     * Caches the report role mappings in the entity cache if it is enabled.
     *
     * @param reportRoleMappings the report role mappings
     */
    @Override
    public void cacheResult(List<ReportRoleMapping> reportRoleMappings)
    {
        for (ReportRoleMapping reportRoleMapping : reportRoleMappings)
        {
            if (dummyEntityCache.getResult(ReportRoleMappingImpl.class, reportRoleMapping.getPrimaryKey()) == null)
            {
                cacheResult(reportRoleMapping);
            }
        }
    }


    /**
     * Clears the cache for all report role mappings.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ReportRoleMappingImpl.class);
        dummyFinderCache.clearCache(ReportRoleMappingImpl.class);
    }


    /**
     * Clears the cache for the report role mapping.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ReportRoleMapping reportRoleMapping)
    {
        dummyEntityCache.removeResult(ReportRoleMappingImpl.class, reportRoleMapping);
    }


    @Override
    public void clearCache(List<ReportRoleMapping> reportRoleMappings)
    {
        for (ReportRoleMapping reportRoleMapping : reportRoleMappings)
        {
            dummyEntityCache.removeResult(ReportRoleMappingImpl.class, reportRoleMapping);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ReportRoleMappingImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ReportRoleMappingImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new report role mapping with the primary key. Does not add the report
     * role mapping to the database.
     *
     * @param mappingIndex the primary key for the new report role mapping
     * @return the new report role mapping
     */
    @Override
    public ReportRoleMapping create(long mappingIndex)
    {
        ReportRoleMapping reportRoleMapping = new ReportRoleMappingImpl();
        reportRoleMapping.setNew(true);
        reportRoleMapping.setPrimaryKey(mappingIndex);
        reportRoleMapping.setCompanyId(CompanyThreadLocal.getCompanyId());
        return reportRoleMapping;
    }


    /**
     * Removes the report role mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping that was removed
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    @Override
    public ReportRoleMapping remove(long mappingIndex) throws NoSuchReportRoleMappingException
    {
        return remove((Serializable) mappingIndex);
    }


    /**
     * Removes the report role mapping with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the report role mapping
     * @return the report role mapping that was removed
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    @Override
    public ReportRoleMapping remove(Serializable primaryKey) throws NoSuchReportRoleMappingException
    {
        Session session = null;
        try
        {
            session = openSession();
            ReportRoleMapping reportRoleMapping = (ReportRoleMapping) session.get(ReportRoleMappingImpl.class, primaryKey);
            if (reportRoleMapping == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchReportRoleMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(reportRoleMapping);
        }
        catch (NoSuchReportRoleMappingException noSuchEntityException)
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
    protected ReportRoleMapping removeImpl(ReportRoleMapping reportRoleMapping)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(reportRoleMapping))
            {
                reportRoleMapping = (ReportRoleMapping) session.get(ReportRoleMappingImpl.class, reportRoleMapping.getPrimaryKeyObj());
            }
            if (reportRoleMapping != null)
            {
                session.delete(reportRoleMapping);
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
        if (reportRoleMapping != null)
        {
            clearCache(reportRoleMapping);
        }
        return reportRoleMapping;
    }


    @Override
    public ReportRoleMapping updateImpl(ReportRoleMapping reportRoleMapping)
    {
        boolean isNew = reportRoleMapping.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(reportRoleMapping);
            }
            else
            {
                reportRoleMapping = (ReportRoleMapping) session.merge(reportRoleMapping);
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
        dummyEntityCache.putResult(ReportRoleMappingImpl.class, reportRoleMapping, false, true);
        if (isNew)
        {
            reportRoleMapping.setNew(false);
        }
        reportRoleMapping.resetOriginalValues();
        return reportRoleMapping;
    }


    /**
     * Returns the report role mapping with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the report role mapping
     * @return the report role mapping
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    @Override
    public ReportRoleMapping findByPrimaryKey(Serializable primaryKey) throws NoSuchReportRoleMappingException
    {
        ReportRoleMapping reportRoleMapping = fetchByPrimaryKey(primaryKey);
        if (reportRoleMapping == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchReportRoleMappingException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return reportRoleMapping;
    }


    /**
     * Returns the report role mapping with the primary key or throws a
     * <code>NoSuchReportRoleMappingException</code> if it could not be found.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping
     * @throws NoSuchReportRoleMappingException if a report role mapping with the primary
     *             key could not be found
     */
    @Override
    public ReportRoleMapping findByPrimaryKey(long mappingIndex) throws NoSuchReportRoleMappingException
    {
        return findByPrimaryKey((Serializable) mappingIndex);
    }


    /**
     * Returns the report role mapping with the primary key or returns <code>null</code>
     * if it could not be found.
     *
     * @param mappingIndex the primary key of the report role mapping
     * @return the report role mapping, or <code>null</code> if a report role mapping with
     *         the primary key could not be found
     */
    @Override
    public ReportRoleMapping fetchByPrimaryKey(long mappingIndex)
    {
        return fetchByPrimaryKey((Serializable) mappingIndex);
    }


    /**
     * Returns all the report role mappings.
     *
     * @return the report role mappings
     */
    @Override
    public List<ReportRoleMapping> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the report role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @return the range of report role mappings
     */
    @Override
    public List<ReportRoleMapping> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the report role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of report role mappings
     */
    @Override
    public List<ReportRoleMapping> findAll(int start, int end, OrderByComparator<ReportRoleMapping> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the report role mappings.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ReportRoleMappingModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of report role mappings
     * @param end the upper bound of the range of report role mappings (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of report role mappings
     */
    @Override
    public List<ReportRoleMapping> findAll(int start, int end, OrderByComparator<ReportRoleMapping> orderByComparator, boolean useFinderCache)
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
        List<ReportRoleMapping> list = null;
        if (useFinderCache)
        {
            list = (List<ReportRoleMapping>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_REPORTROLEMAPPING);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_REPORTROLEMAPPING;
                sql = sql.concat(ReportRoleMappingModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ReportRoleMapping>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the report role mappings from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ReportRoleMapping reportRoleMapping : findAll())
        {
            remove(reportRoleMapping);
        }
    }


    /**
     * Returns the number of report role mappings.
     *
     * @return the number of report role mappings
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
                Query query = session.createQuery(_SQL_COUNT_REPORTROLEMAPPING);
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
    protected EntityCache getEntityCache()
    {
        return dummyEntityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "mappingIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_REPORTROLEMAPPING;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ReportRoleMappingModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the report role mapping persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ReportRoleMappingModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(ReportRoleMappingImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = reportsPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = reportsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = reportsPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_REPORTROLEMAPPING = "SELECT reportRoleMapping FROM ReportRoleMapping reportRoleMapping";
    private static final String _SQL_COUNT_REPORTROLEMAPPING = "SELECT COUNT(reportRoleMapping) FROM ReportRoleMapping reportRoleMapping";
    private static final String _ORDER_BY_ENTITY_ALIAS = "reportRoleMapping.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ReportRoleMapping exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(ReportRoleMappingPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ReportRoleMappingModelArgumentsResolver implements ArgumentsResolver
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
            ReportRoleMappingModelImpl reportRoleMappingModelImpl = (ReportRoleMappingModelImpl) baseModel;
            long columnBitmask = reportRoleMappingModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(reportRoleMappingModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= reportRoleMappingModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(reportRoleMappingModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ReportRoleMappingImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ReportRoleMappingTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ReportRoleMappingModelImpl reportRoleMappingModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = reportRoleMappingModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = reportRoleMappingModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}