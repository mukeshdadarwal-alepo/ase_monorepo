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
package com.alepo.se.crm.pg.service.persistence.impl;

import com.alepo.se.crm.pg.exception.NoSuchWebPaymentRetryResponseException;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponseTable;
import com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseImpl;
import com.alepo.se.crm.pg.model.impl.WebPaymentRetryResponseModelImpl;
import com.alepo.se.crm.pg.service.persistence.WebPaymentRetryResponsePersistence;
import com.alepo.se.crm.pg.service.persistence.impl.constants.paymentgatewayPersistenceConstants;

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
 * The persistence implementation for the web payment retry response service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {WebPaymentRetryResponsePersistence.class, BasePersistence.class})
public class WebPaymentRetryResponsePersistenceImpl extends BasePersistenceImpl<WebPaymentRetryResponse> implements WebPaymentRetryResponsePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>WebPaymentRetryResponseUtil</code> to access the web payment retry response
     * persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate
     * this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = WebPaymentRetryResponseImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public WebPaymentRetryResponsePersistenceImpl()
    {
        setModelClass(WebPaymentRetryResponse.class);
        setModelImplClass(WebPaymentRetryResponseImpl.class);
        setModelPKClass(long.class);
        setTable(WebPaymentRetryResponseTable.INSTANCE);
    }


    /**
     * Caches the web payment retry response in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponse the web payment retry response
     */
    @Override
    public void cacheResult(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        dummyEntityCache.putResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse.getPrimaryKey(), webPaymentRetryResponse);
    }


    /**
     * Caches the web payment retry responses in the entity cache if it is enabled.
     *
     * @param webPaymentRetryResponses the web payment retry responses
     */
    @Override
    public void cacheResult(List<WebPaymentRetryResponse> webPaymentRetryResponses)
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : webPaymentRetryResponses)
        {
            if (dummyEntityCache.getResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse.getPrimaryKey()) == null)
            {
                cacheResult(webPaymentRetryResponse);
            }
        }
    }


    /**
     * Clears the cache for all web payment retry responses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(WebPaymentRetryResponseImpl.class);
        dummyFinderCache.clearCache(WebPaymentRetryResponseImpl.class);
    }


    /**
     * Clears the cache for the web payment retry response.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        dummyEntityCache.removeResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse);
    }


    @Override
    public void clearCache(List<WebPaymentRetryResponse> webPaymentRetryResponses)
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : webPaymentRetryResponses)
        {
            dummyEntityCache.removeResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(WebPaymentRetryResponseImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(WebPaymentRetryResponseImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new web payment retry response with the primary key. Does not add the web
     * payment retry response to the database.
     *
     * @param responseLogIndex the primary key for the new web payment retry response
     * @return the new web payment retry response
     */
    @Override
    public WebPaymentRetryResponse create(long responseLogIndex)
    {
        WebPaymentRetryResponse webPaymentRetryResponse = new WebPaymentRetryResponseImpl();
        webPaymentRetryResponse.setNew(true);
        webPaymentRetryResponse.setPrimaryKey(responseLogIndex);
        return webPaymentRetryResponse;
    }


    /**
     * Removes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse remove(long responseLogIndex) throws NoSuchWebPaymentRetryResponseException
    {
        return remove((Serializable) responseLogIndex);
    }


    /**
     * Removes the web payment retry response with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the web payment retry response
     * @return the web payment retry response that was removed
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse remove(Serializable primaryKey) throws NoSuchWebPaymentRetryResponseException
    {
        Session session = null;
        try
        {
            session = openSession();
            WebPaymentRetryResponse webPaymentRetryResponse = (WebPaymentRetryResponse) session.get(WebPaymentRetryResponseImpl.class, primaryKey);
            if (webPaymentRetryResponse == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchWebPaymentRetryResponseException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(webPaymentRetryResponse);
        }
        catch (NoSuchWebPaymentRetryResponseException noSuchEntityException)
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
    protected WebPaymentRetryResponse removeImpl(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(webPaymentRetryResponse))
            {
                webPaymentRetryResponse = (WebPaymentRetryResponse) session.get(WebPaymentRetryResponseImpl.class,
                        webPaymentRetryResponse.getPrimaryKeyObj());
            }
            if (webPaymentRetryResponse != null)
            {
                session.delete(webPaymentRetryResponse);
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
        if (webPaymentRetryResponse != null)
        {
            clearCache(webPaymentRetryResponse);
        }
        return webPaymentRetryResponse;
    }


    @Override
    public WebPaymentRetryResponse updateImpl(WebPaymentRetryResponse webPaymentRetryResponse)
    {
        boolean isNew = webPaymentRetryResponse.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(webPaymentRetryResponse);
            }
            else
            {
                webPaymentRetryResponse = (WebPaymentRetryResponse) session.merge(webPaymentRetryResponse);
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
        dummyEntityCache.putResult(WebPaymentRetryResponseImpl.class, webPaymentRetryResponse, false, true);
        if (isNew)
        {
            webPaymentRetryResponse.setNew(false);
        }
        webPaymentRetryResponse.resetOriginalValues();
        return webPaymentRetryResponse;
    }


    /**
     * Returns the web payment retry response with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse findByPrimaryKey(Serializable primaryKey) throws NoSuchWebPaymentRetryResponseException
    {
        WebPaymentRetryResponse webPaymentRetryResponse = fetchByPrimaryKey(primaryKey);
        if (webPaymentRetryResponse == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchWebPaymentRetryResponseException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return webPaymentRetryResponse;
    }


    /**
     * Returns the web payment retry response with the primary key or throws a
     * <code>NoSuchWebPaymentRetryResponseException</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response
     * @throws NoSuchWebPaymentRetryResponseException if a web payment retry response with
     *             the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse findByPrimaryKey(long responseLogIndex) throws NoSuchWebPaymentRetryResponseException
    {
        return findByPrimaryKey((Serializable) responseLogIndex);
    }


    /**
     * Returns the web payment retry response with the primary key or returns
     * <code>null</code> if it could not be found.
     *
     * @param responseLogIndex the primary key of the web payment retry response
     * @return the web payment retry response, or <code>null</code> if a web payment retry
     *         response with the primary key could not be found
     */
    @Override
    public WebPaymentRetryResponse fetchByPrimaryKey(long responseLogIndex)
    {
        return fetchByPrimaryKey((Serializable) responseLogIndex);
    }


    /**
     * Returns all the web payment retry responses.
     *
     * @return the web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @return the range of web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll(int start, int end, OrderByComparator<WebPaymentRetryResponse> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the web payment retry responses.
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
     * <code>WebPaymentRetryResponseModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of web payment retry responses
     * @param end the upper bound of the range of web payment retry responses (not
     *            inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of web payment retry responses
     */
    @Override
    public List<WebPaymentRetryResponse> findAll(int start, int end, OrderByComparator<WebPaymentRetryResponse> orderByComparator,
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
        List<WebPaymentRetryResponse> list = null;
        if (useFinderCache)
        {
            list = (List<WebPaymentRetryResponse>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_WEBPAYMENTRETRYRESPONSE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_WEBPAYMENTRETRYRESPONSE;
                sql = sql.concat(WebPaymentRetryResponseModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<WebPaymentRetryResponse>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the web payment retry responses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (WebPaymentRetryResponse webPaymentRetryResponse : findAll())
        {
            remove(webPaymentRetryResponse);
        }
    }


    /**
     * Returns the number of web payment retry responses.
     *
     * @return the number of web payment retry responses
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
                Query query = session.createQuery(_SQL_COUNT_WEBPAYMENTRETRYRESPONSE);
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
        return "responseLogIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_WEBPAYMENTRETRYRESPONSE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return WebPaymentRetryResponseModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the web payment retry response persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class,
                new WebPaymentRetryResponseModelArgumentsResolver(), new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(WebPaymentRetryResponseImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = paymentgatewayPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = paymentgatewayPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = paymentgatewayPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_WEBPAYMENTRETRYRESPONSE = "SELECT webPaymentRetryResponse FROM WebPaymentRetryResponse webPaymentRetryResponse";
    private static final String _SQL_COUNT_WEBPAYMENTRETRYRESPONSE = "SELECT COUNT(webPaymentRetryResponse) FROM WebPaymentRetryResponse webPaymentRetryResponse";
    private static final String _ORDER_BY_ENTITY_ALIAS = "webPaymentRetryResponse.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No WebPaymentRetryResponse exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(WebPaymentRetryResponsePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class WebPaymentRetryResponseModelArgumentsResolver implements ArgumentsResolver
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
            WebPaymentRetryResponseModelImpl webPaymentRetryResponseModelImpl = (WebPaymentRetryResponseModelImpl) baseModel;
            long columnBitmask = webPaymentRetryResponseModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(webPaymentRetryResponseModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= webPaymentRetryResponseModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(webPaymentRetryResponseModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return WebPaymentRetryResponseImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return WebPaymentRetryResponseTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(WebPaymentRetryResponseModelImpl webPaymentRetryResponseModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = webPaymentRetryResponseModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = webPaymentRetryResponseModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}