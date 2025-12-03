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
package com.alepo.se.notification.service.persistence.impl;

import com.alepo.se.notification.exception.NoSuchEmailRuleException;
import com.alepo.se.notification.model.EmailRule;
import com.alepo.se.notification.model.EmailRuleTable;
import com.alepo.se.notification.model.impl.EmailRuleImpl;
import com.alepo.se.notification.model.impl.EmailRuleModelImpl;
import com.alepo.se.notification.service.persistence.EmailRulePersistence;
import com.alepo.se.notification.service.persistence.impl.constants.notificationPersistenceConstants;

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
 * The persistence implementation for the email rule service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {EmailRulePersistence.class, BasePersistence.class})
public class EmailRulePersistenceImpl extends BasePersistenceImpl<EmailRule> implements EmailRulePersistence
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify or reference this class directly. Always use
     * <code>EmailRuleUtil</code> to access the email rule persistence. Modify
     * <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
     */
    public static final String FINDER_CLASS_NAME_ENTITY = EmailRuleImpl.class.getName();
    public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List1";
    public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION = FINDER_CLASS_NAME_ENTITY + ".List2";
    private FinderPath _finderPathWithPaginationFindAll;
    private FinderPath _finderPathWithoutPaginationFindAll;
    private FinderPath _finderPathCountAll;


    public EmailRulePersistenceImpl()
    {
        setModelClass(EmailRule.class);
        setModelImplClass(EmailRuleImpl.class);
        setModelPKClass(long.class);
        setTable(EmailRuleTable.INSTANCE);
    }


    /**
     * Caches the email rule in the entity cache if it is enabled.
     *
     * @param emailRule the email rule
     */
    @Override
    public void cacheResult(EmailRule emailRule)
    {
        entityCache.putResult(EmailRuleImpl.class, emailRule.getPrimaryKey(), emailRule);
    }


    /**
     * Caches the email rules in the entity cache if it is enabled.
     *
     * @param emailRules the email rules
     */
    @Override
    public void cacheResult(List<EmailRule> emailRules)
    {
        for (EmailRule emailRule : emailRules)
        {
            if (entityCache.getResult(EmailRuleImpl.class, emailRule.getPrimaryKey()) == null)
            {
                cacheResult(emailRule);
            }
        }
    }


    /**
     * Clears the cache for all email rules.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache()
    {
        entityCache.clearCache(EmailRuleImpl.class);
        finderCache.clearCache(EmailRuleImpl.class);
    }


    /**
     * Clears the cache for the email rule.
     *
     * <p>
     * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this
     * method.
     * </p>
     */
    @Override
    public void clearCache(EmailRule emailRule)
    {
        entityCache.removeResult(EmailRuleImpl.class, emailRule);
    }


    @Override
    public void clearCache(List<EmailRule> emailRules)
    {
        for (EmailRule emailRule : emailRules)
        {
            entityCache.removeResult(EmailRuleImpl.class, emailRule);
        }
    }


    @Override
    public void clearCache(Set<Serializable> primaryKeys)
    {
        finderCache.clearCache(EmailRuleImpl.class);
        for (Serializable primaryKey : primaryKeys)
        {
            entityCache.removeResult(EmailRuleImpl.class, primaryKey);
        }
    }


    /**
     * Creates a new email rule with the primary key. Does not add the email rule to the
     * database.
     *
     * @param ruleIndex the primary key for the new email rule
     * @return the new email rule
     */
    @Override
    public EmailRule create(long ruleIndex)
    {
        EmailRule emailRule = new EmailRuleImpl();
        emailRule.setNew(true);
        emailRule.setPrimaryKey(ruleIndex);
        return emailRule;
    }


    /**
     * Removes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule that was removed
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule remove(long ruleIndex) throws NoSuchEmailRuleException
    {
        return remove((Serializable) ruleIndex);
    }


    /**
     * Removes the email rule with the primary key from the database. Also notifies the
     * appropriate model listeners.
     *
     * @param primaryKey the primary key of the email rule
     * @return the email rule that was removed
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule remove(Serializable primaryKey) throws NoSuchEmailRuleException
    {
        Session session = null;
        try
        {
            session = openSession();
            EmailRule emailRule = (EmailRule) session.get(EmailRuleImpl.class, primaryKey);
            if (emailRule == null)
            {
                if (_log.isDebugEnabled())
                {
                    _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
                }
                throw new NoSuchEmailRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            return remove(emailRule);
        }
        catch (NoSuchEmailRuleException noSuchEntityException)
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
    protected EmailRule removeImpl(EmailRule emailRule)
    {
        Session session = null;
        try
        {
            session = openSession();
            if (!session.contains(emailRule))
            {
                emailRule = (EmailRule) session.get(EmailRuleImpl.class, emailRule.getPrimaryKeyObj());
            }
            if (emailRule != null)
            {
                session.delete(emailRule);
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
        if (emailRule != null)
        {
            clearCache(emailRule);
        }
        return emailRule;
    }


    @Override
    public EmailRule updateImpl(EmailRule emailRule)
    {
        boolean isNew = emailRule.isNew();
        Session session = null;
        try
        {
            session = openSession();
            if (isNew)
            {
                session.save(emailRule);
            }
            else
            {
                emailRule = (EmailRule) session.merge(emailRule);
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
        entityCache.putResult(EmailRuleImpl.class, emailRule, false, true);
        if (isNew)
        {
            emailRule.setNew(false);
        }
        emailRule.resetOriginalValues();
        return emailRule;
    }


    /**
     * Returns the email rule with the primary key or throws a
     * <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could
     * not be found.
     *
     * @param primaryKey the primary key of the email rule
     * @return the email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule findByPrimaryKey(Serializable primaryKey) throws NoSuchEmailRuleException
    {
        EmailRule emailRule = fetchByPrimaryKey(primaryKey);
        if (emailRule == null)
        {
            if (_log.isDebugEnabled())
            {
                _log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
            }
            throw new NoSuchEmailRuleException(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
        }
        return emailRule;
    }


    /**
     * Returns the email rule with the primary key or throws a
     * <code>NoSuchEmailRuleException</code> if it could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule
     * @throws NoSuchEmailRuleException if a email rule with the primary key could not be
     *             found
     */
    @Override
    public EmailRule findByPrimaryKey(long ruleIndex) throws NoSuchEmailRuleException
    {
        return findByPrimaryKey((Serializable) ruleIndex);
    }


    /**
     * Returns the email rule with the primary key or returns <code>null</code> if it
     * could not be found.
     *
     * @param ruleIndex the primary key of the email rule
     * @return the email rule, or <code>null</code> if a email rule with the primary key
     *         could not be found
     */
    @Override
    public EmailRule fetchByPrimaryKey(long ruleIndex)
    {
        return fetchByPrimaryKey((Serializable) ruleIndex);
    }


    /**
     * Returns all the email rules.
     *
     * @return the email rules
     */
    @Override
    public List<EmailRule> findAll()
    {
        return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
    }


    /**
     * Returns a range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @return the range of email rules
     */
    @Override
    public List<EmailRule> findAll(int start, int end)
    {
        return findAll(start, end, null);
    }


    /**
     * Returns an ordered range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of email rules
     */
    @Override
    public List<EmailRule> findAll(int start, int end, OrderByComparator<EmailRule> orderByComparator)
    {
        return findAll(start, end, orderByComparator, true);
    }


    /**
     * Returns an ordered range of all the email rules.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>QueryUtil#ALL_POS</code> will return the full result set. If
     * <code>orderByComparator</code> is specified, then the query will include the given
     * ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will
     * include the default ORDER BY logic from <code>EmailRuleModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of email rules
     * @param end the upper bound of the range of email rules (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @param useFinderCache whether to use the finder cache
     * @return the ordered range of email rules
     */
    @Override
    public List<EmailRule> findAll(int start, int end, OrderByComparator<EmailRule> orderByComparator, boolean useFinderCache)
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
        List<EmailRule> list = null;
        if (useFinderCache)
        {
            list = (List<EmailRule>) finderCache.getResult(finderPath, finderArgs);
        }
        if (list == null)
        {
            StringBundler sb = null;
            String sql = null;
            if (orderByComparator != null)
            {
                sb = new StringBundler(2 + (orderByComparator.getOrderByFields().length * 2));
                sb.append(_SQL_SELECT_EMAILRULE);
                appendOrderByComparator(sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
                sql = sb.toString();
            }
            else
            {
                sql = _SQL_SELECT_EMAILRULE;
                sql = sql.concat(EmailRuleModelImpl.ORDER_BY_JPQL);
            }
            Session session = null;
            try
            {
                session = openSession();
                Query query = session.createQuery(sql);
                list = (List<EmailRule>) QueryUtil.list(query, getDialect(), start, end);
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
     * Removes all the email rules from the database.
     *
     */
    @Override
    public void removeAll()
    {
        for (EmailRule emailRule : findAll())
        {
            remove(emailRule);
        }
    }


    /**
     * Returns the number of email rules.
     *
     * @return the number of email rules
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
                Query query = session.createQuery(_SQL_COUNT_EMAILRULE);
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
    protected EntityCache getEntityCache()
    {
        return entityCache;
    }


    @Override
    protected String getPKDBName()
    {
        return "ruleIndex";
    }


    @Override
    protected String getSelectSQL()
    {
        return _SQL_SELECT_EMAILRULE;
    }


    @Override
    protected Map<String, Integer> getTableColumnsMap()
    {
        return EmailRuleModelImpl.TABLE_COLUMNS_MAP;
    }


    /**
     * Initializes the email rule persistence.
     */
    @Activate
    public void activate(BundleContext bundleContext)
    {
        _bundleContext = bundleContext;
        _argumentsResolverServiceRegistration = _bundleContext.registerService(ArgumentsResolver.class, new EmailRuleModelArgumentsResolver(),
                new HashMapDictionary<>());
        _finderPathWithPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0], new String[0], true);
        _finderPathWithoutPaginationFindAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0], new String[0],
                true);
        _finderPathCountAll = new FinderPath(FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll", new String[0], new String[0], false);
    }


    @Deactivate
    public void deactivate()
    {
        entityCache.removeCache(EmailRuleImpl.class.getName());
        _argumentsResolverServiceRegistration.unregister();
    }


    @Override
    @Reference(target = notificationPersistenceConstants.SERVICE_CONFIGURATION_FILTER, unbind = "-")
    public void setConfiguration(Configuration configuration)
    {
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setDataSource(DataSource dataSource)
    {
        super.setDataSource(dataSource);
    }


    @Override
    @Reference(target = notificationPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER, unbind = "-")
    public void setSessionFactory(SessionFactory sessionFactory)
    {
        super.setSessionFactory(sessionFactory);
    }

    private BundleContext _bundleContext;
    @Reference
    protected EntityCache entityCache;
    @Reference
    protected FinderCache finderCache;
    private static final String _SQL_SELECT_EMAILRULE = "SELECT emailRule FROM EmailRule emailRule";
    private static final String _SQL_COUNT_EMAILRULE = "SELECT COUNT(emailRule) FROM EmailRule emailRule";
    private static final String _ORDER_BY_ENTITY_ALIAS = "emailRule.";
    private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY = "No EmailRule exists with the primary key ";
    private static final Log _log = LogFactoryUtil.getLog(EmailRulePersistenceImpl.class);


    @Override
    protected FinderCache getFinderCache()
    {
        return finderCache;
    }

    private ServiceRegistration<ArgumentsResolver> _argumentsResolverServiceRegistration;

    private static class EmailRuleModelArgumentsResolver implements ArgumentsResolver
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
            EmailRuleModelImpl emailRuleModelImpl = (EmailRuleModelImpl) baseModel;
            long columnBitmask = emailRuleModelImpl.getColumnBitmask();
            if (!checkColumn || (columnBitmask == 0))
            {
                return _getValue(emailRuleModelImpl, columnNames, original);
            }
            Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(finderPath);
            if (finderPathColumnBitmask == null)
            {
                finderPathColumnBitmask = 0L;
                for (String columnName : columnNames)
                {
                    finderPathColumnBitmask |= emailRuleModelImpl.getColumnBitmask(columnName);
                }
                _finderPathColumnBitmasksCache.put(finderPath, finderPathColumnBitmask);
            }
            if ((columnBitmask & finderPathColumnBitmask) != 0)
            {
                return _getValue(emailRuleModelImpl, columnNames, original);
            }
            return null;
        }


        @Override
        public String getClassName()
        {
            return EmailRuleImpl.class.getName();
        }


        @Override
        public String getTableName()
        {
            return EmailRuleTable.INSTANCE.getTableName();
        }


        private Object[] _getValue(EmailRuleModelImpl emailRuleModelImpl, String[] columnNames, boolean original)
        {
            Object[] arguments = new Object[columnNames.length];
            for (int i = 0; i < arguments.length; i++)
            {
                String columnName = columnNames[i];
                if (original)
                {
                    arguments[i] = emailRuleModelImpl.getColumnOriginalValue(columnName);
                }
                else
                {
                    arguments[i] = emailRuleModelImpl.getColumnValue(columnName);
                }
            }
            return arguments;
        }

        private static Map<FinderPath, Long> _finderPathColumnBitmasksCache = new ConcurrentHashMap<>();
    }
}