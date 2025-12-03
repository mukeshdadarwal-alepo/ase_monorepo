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
package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchMessageAttributesException;
import com.alepo.se.crm.rc.model.MessageAttributes;
import com.alepo.se.crm.rc.model.MessageAttributesTable;
import com.alepo.se.crm.rc.model.impl.MessageAttributesImpl;
import com.alepo.se.crm.rc.model.impl.MessageAttributesModelImpl;
import com.alepo.se.crm.rc.service.persistence.MessageAttributesPersistence;
import com.alepo.se.crm.rc.service.persistence.impl.constants.ratingchargingPersistenceConstants;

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
 * The persistence implementation for the message attributes service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {MessageAttributesPersistence.class, BasePersistence.class})
public class MessageAttributesPersistenceImpl extends BasePersistenceImpl<MessageAttributes> implements MessageAttributesPersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>MessageAttributesUtil</code> to access the message attributes persistence.
     * Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = MessageAttributesImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public MessageAttributesPersistenceImpl()
    {
        setModelClass(MessageAttributes.class);
        setModelImplClass(MessageAttributesImpl.class);
        setModelPKClass(long.class);
        setTable(MessageAttributesTable.INSTANCE);
    }


    /**
     * Caches the message attributes in the entity cache if it is enabled.
     *
     * @param messageAttributes the message attributes
     */
    @Override
    public void cacheResult(MessageAttributes messageAttributes)
    {
        dummyEntityCache.putResult(MessageAttributesImpl.class, messageAttributes.getPrimaryKey(), messageAttributes);
    }


    /**
     * Caches the message attributeses in the entity cache if it is enabled.
     *
     * @param messageAttributeses the message attributeses
     */
    @Override
    public void cacheResult(List<MessageAttributes> messageAttributeses)
    {
        for (MessageAttributes messageAttributes : messageAttributeses)
        {
            if (dummyEntityCache.getResult(MessageAttributesImpl.class, messageAttributes.getPrimaryKey()) == null)
            {
                cacheResult(messageAttributes);
            }
        }
    }


    /**
     * Clears the cache for all message attributeses.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        dummyEntityCache.clearCache(MessageAttributesImpl.class);
        dummyFinderCache.clearCache(MessageAttributesImpl.class);
    }


    /**
     * Clears the cache for the message attributes.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(MessageAttributes messageAttributes)
    {
        dummyEntityCache.removeResult(MessageAttributesImpl.class, messageAttributes);
    }


    @Override
    public void clearCache(List<MessageAttributes> messageAttributeses)
    {
        for (MessageAttributes messageAttributes : messageAttributeses)
        {
            dummyEntityCache.removeResult(MessageAttributesImpl.class, messageAttributes);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        dummyFinderCache.clearCache(MessageAttributesImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            dummyEntityCache.removeResult(MessageAttributesImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new message attributes with the primary key. Does not add the message
     * attributes to the database.
     *
     * @param messageAttributeIndex the primary key for the new message attributes
     * @return the new message attributes
     */
    @Override
    public MessageAttributes create(long messageAttributeIndex)
    {
        MessageAttributes messageAttributes = new MessageAttributesImpl();
        messageAttributes.setNew(true);
        messageAttributes.setPrimaryKey(messageAttributeIndex);
        return messageAttributes;
    }


    /**
     * Removes the message attributes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes that was removed
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    @Override
    public MessageAttributes remove(long messageAttributeIndex) throws NoSuchMessageAttributesException
    {
        return remove((Serializable) messageAttributeIndex);
    }


    /**
     * Removes the message attributes with the primary key from the database. Also
     * notifies the appropriate model listeners.
     *
     * @param primaryKey the primary key of the message attributes
     * @return the message attributes that was removed
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    @Override
    public MessageAttributes remove(Serializable primaryKey) throws NoSuchMessageAttributesException
    {
        Session session = null;
        try
        {
            session = openSession();
            MessageAttributes messageAttributes = (MessageAttributes) session.get(MessageAttributesImpl.class, primaryKey);
            if (messageAttributes == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchMessageAttributesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(messageAttributes);
        }
        catch (NoSuchMessageAttributesException noSuchEntityException)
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
    protected MessageAttributes removeImpl(MessageAttributes messageAttributes)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(messageAttributes))
            {
                messageAttributes = (MessageAttributes) session.get(MessageAttributesImpl.class, messageAttributes.getPrimaryKeyObj());
            }
            if (messageAttributes != null)
            {
                session.delete(messageAttributes);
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
        if (messageAttributes != null)
        {
            clearCache(messageAttributes);
        }
        return messageAttributes;
    }


    @Override
    public MessageAttributes updateImpl(MessageAttributes messageAttributes)
    {
        boolean isNew = messageAttributes.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(messageAttributes);
            }
            else
            {
                messageAttributes = (MessageAttributes) session.merge(messageAttributes);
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
        dummyEntityCache.putResult(MessageAttributesImpl.class, messageAttributes, false, true);
        if (isNew)
        {
            messageAttributes.setNew(false);
        }
        messageAttributes.resetOriginalValues();
        return messageAttributes;
    }


    /**
     * Returns the message attributes with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the message attributes
     * @return the message attributes
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    @Override
    public MessageAttributes findByPrimaryKey(Serializable primaryKey) throws NoSuchMessageAttributesException
    {
        MessageAttributes messageAttributes = fetchByPrimaryKey(primaryKey);
        if (messageAttributes == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchMessageAttributesException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return messageAttributes;
    }


    /**
     * Returns the message attributes with the primary key or throws a
     * <code>NoSuchMessageAttributesException</code> if it could not be found.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes
     * @throws NoSuchMessageAttributesException if a message attributes with the primary
     *             key could not be found
     */
    @Override
    public MessageAttributes findByPrimaryKey(long messageAttributeIndex) throws NoSuchMessageAttributesException
    {
        return findByPrimaryKey((Serializable) messageAttributeIndex);
    }


    /**
     * Returns the message attributes with the primary key or returns <code>null</code> if
     * it could not be found.
     *
     * @param messageAttributeIndex the primary key of the message attributes
     * @return the message attributes, or <code>null</code> if a message attributes with
     *         the primary key could not be found
     */
    @Override
    public MessageAttributes fetchByPrimaryKey(long messageAttributeIndex)
    {
        return fetchByPrimaryKey((Serializable) messageAttributeIndex);
    }


    /**
     * Returns all the message attributeses.
     *
     * @return the message attributeses
     */
    @Override
    public List<MessageAttributes> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the message attributeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @return the range of message attributeses
     */
    @Override
    public List<MessageAttributes> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the message attributeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of message attributeses
     */
    @Override
    public List<MessageAttributes> findAll(int start, int end, OrderByComparator<MessageAttributes> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the message attributeses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>MessageAttributesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of message attributeses
     * @param end the upper bound of the range of message attributeses (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of message attributeses
     */
    @Override
    public List<MessageAttributes> findAll(int start, int end, OrderByComparator<MessageAttributes> orderByComparator, boolean useFinderCache)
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
        List<MessageAttributes> list = null;
        if (useFinderCache)
        {
            list = (List<MessageAttributes>) dummyFinderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_MESSAGEATTRIBUTES);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_MESSAGEATTRIBUTES;
                sql = sql.concat(MessageAttributesModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<MessageAttributes>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the message attributeses from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (MessageAttributes messageAttributes : findAll())
        {
            remove(messageAttributes);
        }
    }


    /**
     * Returns the number of message attributeses.
     *
     * @return the number of message attributeses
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
                Query query = session.createQuery(_SQL_COUNT_MESSAGEATTRIBUTES);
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
        return "messageAttributeIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_MESSAGEATTRIBUTES;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return MessageAttributesModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the message attributes persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new MessageAttributesModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        dummyEntityCache.removeCache(MessageAttributesImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    private static final String _SQL_SELECT_MESSAGEATTRIBUTES = "SELECT messageAttributes FROM MessageAttributes messageAttributes";
    private static final String _SQL_COUNT_MESSAGEATTRIBUTES = "SELECT COUNT(messageAttributes) FROM MessageAttributes messageAttributes";
    private static final String _ORDER_BY_ENTITY_ALIAS = "messageAttributes.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No MessageAttributes exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(MessageAttributesPersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return dummyFinderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class MessageAttributesModelArgumentsResolver implements ArgumentsResolver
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
            MessageAttributesModelImpl messageAttributesModelImpl = (MessageAttributesModelImpl) baseModel;
            long columnBitmask = messageAttributesModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(messageAttributesModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= messageAttributesModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(messageAttributesModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return MessageAttributesImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return MessageAttributesTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(MessageAttributesModelImpl messageAttributesModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = messageAttributesModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = messageAttributesModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}