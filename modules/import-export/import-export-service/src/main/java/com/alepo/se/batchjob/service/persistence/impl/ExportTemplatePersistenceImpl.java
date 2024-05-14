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
package com.alepo.se.batchjob.service.persistence.impl;

import com.alepo.se.batchjob.exception.NoSuchExportTemplateException;
import com.alepo.se.batchjob.model.ExportTemplate;
import com.alepo.se.batchjob.model.ExportTemplateTable;
import com.alepo.se.batchjob.model.impl.ExportTemplateImpl;
import com.alepo.se.batchjob.model.impl.ExportTemplateModelImpl;
import com.alepo.se.batchjob.service.persistence.ExportTemplatePersistence;
import com.alepo.se.batchjob.service.persistence.impl.constants.importexportPersistenceConstants;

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
 * The persistence implementation for the export template service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Jitendra Jaware
 * @generated
 */
@Component(service = {ExportTemplatePersistence.class, BasePersistence.class})
public class ExportTemplatePersistenceImpl extends BasePersistenceImpl<ExportTemplate> implements ExportTemplatePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>ExportTemplateUtil</code> to access the export template persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = ExportTemplateImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public ExportTemplatePersistenceImpl()
    {
        setModelClass(ExportTemplate.class);
        setModelImplClass(ExportTemplateImpl.class);
        setModelPKClass(long.class);
        setTable(ExportTemplateTable.INSTANCE);
    }


    /**
     * Caches the export template in the entity cache if it is enabled.
     *
     * @param exportTemplate the export template
     */
    @Override
    public void cacheResult(ExportTemplate exportTemplate)
    {
        dummyEntityCache.putResult(ExportTemplateImpl.class, exportTemplate.getPrimaryKey(), exportTemplate);
    }


    /**
     * Caches the export templates in the entity cache if it is enabled.
     *
     * @param exportTemplates the export templates
     */
    @Override
    public void cacheResult(List<ExportTemplate> exportTemplates)
    {
        for (ExportTemplate exportTemplate : exportTemplates)
        {
            if (dummyEntityCache.getResult(ExportTemplateImpl.class, exportTemplate.getPrimaryKey()) == null)
            {
                cacheResult(exportTemplate);
            }
        }
    }


    /**
     * Clears the cache for all export templates.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(ExportTemplateImpl.class);
        dummyFinderCache.clearCache(ExportTemplateImpl.class);
    }


    /**
     * Clears the cache for the export template.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(ExportTemplate exportTemplate)
    {
        dummyEntityCache.removeResult(ExportTemplateImpl.class, exportTemplate);
    }


    @Override
    public void clearCache(List<ExportTemplate> exportTemplates)
    {
        for (ExportTemplate exportTemplate : exportTemplates)
        {
            dummyEntityCache.removeResult(ExportTemplateImpl.class, exportTemplate);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(ExportTemplateImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(ExportTemplateImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new export template with the primary key. Does not add the export
     * template to the database.
     *
     * @param templateIndex the primary key for the new export template
     * @return the new export template
     */
    @Override
    public ExportTemplate create(long templateIndex)
    {
        ExportTemplate exportTemplate = new ExportTemplateImpl();
        exportTemplate.setNew(true);
        exportTemplate.setPrimaryKey(templateIndex);
        return exportTemplate;
    }


    /**
     * Removes the export template with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template that was removed
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    @Override
    public ExportTemplate remove(long templateIndex) throws NoSuchExportTemplateException
    {
        return remove((Serializable) templateIndex);
    }


    /**
     * Removes the export template with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * @param primaryKey the primary key of the export template
     * @return the export template that was removed
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    @Override
    public ExportTemplate remove(Serializable primaryKey) throws NoSuchExportTemplateException
    {
        Session session = null;
        try
        {
            session = openSession();
            ExportTemplate exportTemplate = (ExportTemplate) session.get(ExportTemplateImpl.class, primaryKey);
            if (exportTemplate == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchExportTemplateException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(exportTemplate);
        }
        catch (NoSuchExportTemplateException noSuchEntityException)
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
    protected ExportTemplate removeImpl(ExportTemplate exportTemplate)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(exportTemplate))
            {
                exportTemplate = (ExportTemplate) session.get(ExportTemplateImpl.class, exportTemplate.getPrimaryKeyObj());
            }
            if (exportTemplate != null)
            {
                session.delete(exportTemplate);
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
        if (exportTemplate != null)
        {
            clearCache(exportTemplate);
        }
        return exportTemplate;
    }


    @Override
    public ExportTemplate updateImpl(ExportTemplate exportTemplate)
    {
        boolean isNew = exportTemplate.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(exportTemplate);
            }
            else
            {
                exportTemplate = (ExportTemplate) session.merge(exportTemplate);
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
        dummyEntityCache.putResult(ExportTemplateImpl.class, exportTemplate, false, true);
        if (isNew)
        {
            exportTemplate.setNew(false);
        }
        exportTemplate.resetOriginalValues();
        return exportTemplate;
    }


    /**
     * Returns the export template with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the export template
     * @return the export template
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    @Override
    public ExportTemplate findByPrimaryKey(Serializable primaryKey) throws NoSuchExportTemplateException
    {
        ExportTemplate exportTemplate = fetchByPrimaryKey(primaryKey);
        if (exportTemplate == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchExportTemplateException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return exportTemplate;
    }


    /**
     * Returns the export template with the primary key or throws a
     * <code>NoSuchExportTemplateException</code> if it could not be found.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template
     * @throws NoSuchExportTemplateException if a export template with the primary key
     *             could not be found
     */
    @Override
    public ExportTemplate findByPrimaryKey(long templateIndex) throws NoSuchExportTemplateException
    {
        return findByPrimaryKey((Serializable) templateIndex);
    }


    /**
     * Returns the export template with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param templateIndex the primary key of the export template
     * @return the export template, or <code>null</code> if a export template with the
     *         primary key could not be found
     */
    @Override
    public ExportTemplate fetchByPrimaryKey(long templateIndex)
    {
        return fetchByPrimaryKey((Serializable) templateIndex);
    }


    /**
     * Returns all the export templates.
     *
     * @return the export templates
     */
    @Override
    public List<ExportTemplate> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the export templates.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @return the range of export templates
     */
    @Override
    public List<ExportTemplate> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the export templates.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of export templates
     */
    @Override
    public List<ExportTemplate> findAll(int start, int end, OrderByComparator<ExportTemplate> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the export templates.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>ExportTemplateModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of export templates
     * @param end the upper bound of the range of export templates (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of export templates
     */
    @Override
    public List<ExportTemplate> findAll(int start, int end, OrderByComparator<ExportTemplate> orderByComparator, boolean useFinderCache)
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
        List<ExportTemplate> list = null;
        if (useFinderCache)
        {
            list = (List<ExportTemplate>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EXPORTTEMPLATE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EXPORTTEMPLATE;
                sql = sql.concat(ExportTemplateModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<ExportTemplate>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the export templates from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (ExportTemplate exportTemplate : findAll())
        {
            remove(exportTemplate);
        }
    }


    /**
     * Returns the number of export templates.
     *
     * @return the number of export templates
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
                Query query = session.createQuery(_SQL_COUNT_EXPORTTEMPLATE);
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
        return "templateIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EXPORTTEMPLATE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return ExportTemplateModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the export template persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new ExportTemplateModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(ExportTemplateImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = importexportPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = importexportPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = importexportPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_EXPORTTEMPLATE = "SELECT exportTemplate FROM ExportTemplate exportTemplate";
    private static final String _SQL_COUNT_EXPORTTEMPLATE = "SELECT COUNT(exportTemplate) FROM ExportTemplate exportTemplate";
    private static final String _ORDER_BY_ENTITY_ALIAS = "exportTemplate.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No ExportTemplate exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(ExportTemplatePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class ExportTemplateModelArgumentsResolver implements ArgumentsResolver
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
            ExportTemplateModelImpl exportTemplateModelImpl = (ExportTemplateModelImpl) baseModel;
            long columnBitmask = exportTemplateModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(exportTemplateModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= exportTemplateModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(exportTemplateModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return ExportTemplateImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return ExportTemplateTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(ExportTemplateModelImpl exportTemplateModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = exportTemplateModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = exportTemplateModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}