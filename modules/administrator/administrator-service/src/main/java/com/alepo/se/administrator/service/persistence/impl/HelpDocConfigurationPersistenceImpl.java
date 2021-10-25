/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package com.alepo.se.administrator.service.persistence.impl;

import com.alepo.se.administrator.exception.NoSuchHelpDocConfigurationException;
import com.alepo.se.administrator.model.HelpDocConfiguration;
import com.alepo.se.administrator.model.HelpDocConfigurationTable;
import com.alepo.se.administrator.model.impl.HelpDocConfigurationImpl;
import com.alepo.se.administrator.model.impl.HelpDocConfigurationModelImpl;
import com.alepo.se.administrator.service.persistence.HelpDocConfigurationPersistence;
import com.alepo.se.administrator.service.persistence.impl.constants.administratorPersistenceConstants;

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
 * The persistence implementation for the help doc configuration service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(
	service = {HelpDocConfigurationPersistence.class, BasePersistence.class}
)
public class HelpDocConfigurationPersistenceImpl
	extends BasePersistenceImpl<HelpDocConfiguration>
	implements HelpDocConfigurationPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>HelpDocConfigurationUtil</code> to access the help doc configuration persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		HelpDocConfigurationImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathFetchBypagename;
	private FinderPath _finderPathCountBypagename;

	/**
	 * Returns the help doc configuration where pagename = &#63; or throws a <code>NoSuchHelpDocConfigurationException</code> if it could not be found.
	 *
	 * @param pagename the pagename
	 * @return the matching help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a matching help doc configuration could not be found
	 */
	@Override
	public HelpDocConfiguration findBypagename(String pagename)
		throws NoSuchHelpDocConfigurationException {

		HelpDocConfiguration helpDocConfiguration = fetchBypagename(pagename);

		if (helpDocConfiguration == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("pagename=");
			sb.append(pagename);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchHelpDocConfigurationException(sb.toString());
		}

		return helpDocConfiguration;
	}

	/**
	 * Returns the help doc configuration where pagename = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param pagename the pagename
	 * @return the matching help doc configuration, or <code>null</code> if a matching help doc configuration could not be found
	 */
	@Override
	public HelpDocConfiguration fetchBypagename(String pagename) {
		return fetchBypagename(pagename, true);
	}

	/**
	 * Returns the help doc configuration where pagename = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param pagename the pagename
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching help doc configuration, or <code>null</code> if a matching help doc configuration could not be found
	 */
	@Override
	public HelpDocConfiguration fetchBypagename(
		String pagename, boolean useFinderCache) {

		pagename = Objects.toString(pagename, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {pagename};
		}

		Object result = null;

		if (useFinderCache) {
			result = dummyFinderCache.getResult(
				_finderPathFetchBypagename, finderArgs);
		}

		if (result instanceof HelpDocConfiguration) {
			HelpDocConfiguration helpDocConfiguration =
				(HelpDocConfiguration)result;

			if (!Objects.equals(pagename, helpDocConfiguration.getPagename())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_HELPDOCCONFIGURATION_WHERE);

			boolean bindPagename = false;

			if (pagename.isEmpty()) {
				sb.append(_FINDER_COLUMN_PAGENAME_PAGENAME_3);
			}
			else {
				bindPagename = true;

				sb.append(_FINDER_COLUMN_PAGENAME_PAGENAME_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPagename) {
					queryPos.add(pagename);
				}

				List<HelpDocConfiguration> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						dummyFinderCache.putResult(
							_finderPathFetchBypagename, finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {pagename};
							}

							_log.warn(
								"HelpDocConfigurationPersistenceImpl.fetchBypagename(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					HelpDocConfiguration helpDocConfiguration = list.get(0);

					result = helpDocConfiguration;

					cacheResult(helpDocConfiguration);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (HelpDocConfiguration)result;
		}
	}

	/**
	 * Removes the help doc configuration where pagename = &#63; from the database.
	 *
	 * @param pagename the pagename
	 * @return the help doc configuration that was removed
	 */
	@Override
	public HelpDocConfiguration removeBypagename(String pagename)
		throws NoSuchHelpDocConfigurationException {

		HelpDocConfiguration helpDocConfiguration = findBypagename(pagename);

		return remove(helpDocConfiguration);
	}

	/**
	 * Returns the number of help doc configurations where pagename = &#63;.
	 *
	 * @param pagename the pagename
	 * @return the number of matching help doc configurations
	 */
	@Override
	public int countBypagename(String pagename) {
		pagename = Objects.toString(pagename, "");

		FinderPath finderPath = _finderPathCountBypagename;

		Object[] finderArgs = new Object[] {pagename};

		Long count = (Long)dummyFinderCache.getResult(finderPath, finderArgs);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_HELPDOCCONFIGURATION_WHERE);

			boolean bindPagename = false;

			if (pagename.isEmpty()) {
				sb.append(_FINDER_COLUMN_PAGENAME_PAGENAME_3);
			}
			else {
				bindPagename = true;

				sb.append(_FINDER_COLUMN_PAGENAME_PAGENAME_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPagename) {
					queryPos.add(pagename);
				}

				count = (Long)query.uniqueResult();

				dummyFinderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_PAGENAME_PAGENAME_2 =
		"helpDocConfiguration.pagename = ?";

	private static final String _FINDER_COLUMN_PAGENAME_PAGENAME_3 =
		"(helpDocConfiguration.pagename IS NULL OR helpDocConfiguration.pagename = '')";

	public HelpDocConfigurationPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("helpDocConfigurationId", "helpdocconfigurationid");

		setDBColumnNames(dbColumnNames);

		setModelClass(HelpDocConfiguration.class);

		setModelImplClass(HelpDocConfigurationImpl.class);
		setModelPKClass(long.class);

		setTable(HelpDocConfigurationTable.INSTANCE);
	}

	/**
	 * Caches the help doc configuration in the entity cache if it is enabled.
	 *
	 * @param helpDocConfiguration the help doc configuration
	 */
	@Override
	public void cacheResult(HelpDocConfiguration helpDocConfiguration) {
		dummyEntityCache.putResult(
			HelpDocConfigurationImpl.class,
			helpDocConfiguration.getPrimaryKey(), helpDocConfiguration);

		dummyFinderCache.putResult(
			_finderPathFetchBypagename,
			new Object[] {helpDocConfiguration.getPagename()},
			helpDocConfiguration);
	}

	/**
	 * Caches the help doc configurations in the entity cache if it is enabled.
	 *
	 * @param helpDocConfigurations the help doc configurations
	 */
	@Override
	public void cacheResult(List<HelpDocConfiguration> helpDocConfigurations) {
		for (HelpDocConfiguration helpDocConfiguration :
				helpDocConfigurations) {

			if (dummyEntityCache.getResult(
					HelpDocConfigurationImpl.class,
					helpDocConfiguration.getPrimaryKey()) == null) {

				cacheResult(helpDocConfiguration);
			}
		}
	}

	/**
	 * Clears the cache for all help doc configurations.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(HelpDocConfigurationImpl.class);

		dummyFinderCache.clearCache(HelpDocConfigurationImpl.class);
	}

	/**
	 * Clears the cache for the help doc configuration.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(HelpDocConfiguration helpDocConfiguration) {
		dummyEntityCache.removeResult(
			HelpDocConfigurationImpl.class, helpDocConfiguration);
	}

	@Override
	public void clearCache(List<HelpDocConfiguration> helpDocConfigurations) {
		for (HelpDocConfiguration helpDocConfiguration :
				helpDocConfigurations) {

			dummyEntityCache.removeResult(
				HelpDocConfigurationImpl.class, helpDocConfiguration);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(HelpDocConfigurationImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(
				HelpDocConfigurationImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		HelpDocConfigurationModelImpl helpDocConfigurationModelImpl) {

		Object[] args = new Object[] {
			helpDocConfigurationModelImpl.getPagename()
		};

		dummyFinderCache.putResult(
			_finderPathCountBypagename, args, Long.valueOf(1));
		dummyFinderCache.putResult(
			_finderPathFetchBypagename, args, helpDocConfigurationModelImpl);
	}

	/**
	 * Creates a new help doc configuration with the primary key. Does not add the help doc configuration to the database.
	 *
	 * @param helpDocConfigurationId the primary key for the new help doc configuration
	 * @return the new help doc configuration
	 */
	@Override
	public HelpDocConfiguration create(long helpDocConfigurationId) {
		HelpDocConfiguration helpDocConfiguration =
			new HelpDocConfigurationImpl();

		helpDocConfiguration.setNew(true);
		helpDocConfiguration.setPrimaryKey(helpDocConfigurationId);

		return helpDocConfiguration;
	}

	/**
	 * Removes the help doc configuration with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration that was removed
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	@Override
	public HelpDocConfiguration remove(long helpDocConfigurationId)
		throws NoSuchHelpDocConfigurationException {

		return remove((Serializable)helpDocConfigurationId);
	}

	/**
	 * Removes the help doc configuration with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the help doc configuration
	 * @return the help doc configuration that was removed
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	@Override
	public HelpDocConfiguration remove(Serializable primaryKey)
		throws NoSuchHelpDocConfigurationException {

		Session session = null;

		try {
			session = openSession();

			HelpDocConfiguration helpDocConfiguration =
				(HelpDocConfiguration)session.get(
					HelpDocConfigurationImpl.class, primaryKey);

			if (helpDocConfiguration == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchHelpDocConfigurationException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(helpDocConfiguration);
		}
		catch (NoSuchHelpDocConfigurationException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected HelpDocConfiguration removeImpl(
		HelpDocConfiguration helpDocConfiguration) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(helpDocConfiguration)) {
				helpDocConfiguration = (HelpDocConfiguration)session.get(
					HelpDocConfigurationImpl.class,
					helpDocConfiguration.getPrimaryKeyObj());
			}

			if (helpDocConfiguration != null) {
				session.delete(helpDocConfiguration);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (helpDocConfiguration != null) {
			clearCache(helpDocConfiguration);
		}

		return helpDocConfiguration;
	}

	@Override
	public HelpDocConfiguration updateImpl(
		HelpDocConfiguration helpDocConfiguration) {

		boolean isNew = helpDocConfiguration.isNew();

		if (!(helpDocConfiguration instanceof HelpDocConfigurationModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(helpDocConfiguration.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(
					helpDocConfiguration);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in helpDocConfiguration proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom HelpDocConfiguration implementation " +
					helpDocConfiguration.getClass());
		}

		HelpDocConfigurationModelImpl helpDocConfigurationModelImpl =
			(HelpDocConfigurationModelImpl)helpDocConfiguration;

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(helpDocConfiguration);
			}
			else {
				helpDocConfiguration = (HelpDocConfiguration)session.merge(
					helpDocConfiguration);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(
			HelpDocConfigurationImpl.class, helpDocConfigurationModelImpl,
			false, true);

		cacheUniqueFindersCache(helpDocConfigurationModelImpl);

		if (isNew) {
			helpDocConfiguration.setNew(false);
		}

		helpDocConfiguration.resetOriginalValues();

		return helpDocConfiguration;
	}

	/**
	 * Returns the help doc configuration with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the help doc configuration
	 * @return the help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	@Override
	public HelpDocConfiguration findByPrimaryKey(Serializable primaryKey)
		throws NoSuchHelpDocConfigurationException {

		HelpDocConfiguration helpDocConfiguration = fetchByPrimaryKey(
			primaryKey);

		if (helpDocConfiguration == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchHelpDocConfigurationException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return helpDocConfiguration;
	}

	/**
	 * Returns the help doc configuration with the primary key or throws a <code>NoSuchHelpDocConfigurationException</code> if it could not be found.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration
	 * @throws NoSuchHelpDocConfigurationException if a help doc configuration with the primary key could not be found
	 */
	@Override
	public HelpDocConfiguration findByPrimaryKey(long helpDocConfigurationId)
		throws NoSuchHelpDocConfigurationException {

		return findByPrimaryKey((Serializable)helpDocConfigurationId);
	}

	/**
	 * Returns the help doc configuration with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param helpDocConfigurationId the primary key of the help doc configuration
	 * @return the help doc configuration, or <code>null</code> if a help doc configuration with the primary key could not be found
	 */
	@Override
	public HelpDocConfiguration fetchByPrimaryKey(long helpDocConfigurationId) {
		return fetchByPrimaryKey((Serializable)helpDocConfigurationId);
	}

	/**
	 * Returns all the help doc configurations.
	 *
	 * @return the help doc configurations
	 */
	@Override
	public List<HelpDocConfiguration> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @return the range of help doc configurations
	 */
	@Override
	public List<HelpDocConfiguration> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of help doc configurations
	 */
	@Override
	public List<HelpDocConfiguration> findAll(
		int start, int end,
		OrderByComparator<HelpDocConfiguration> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the help doc configurations.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocConfigurationModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help doc configurations
	 * @param end the upper bound of the range of help doc configurations (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of help doc configurations
	 */
	@Override
	public List<HelpDocConfiguration> findAll(
		int start, int end,
		OrderByComparator<HelpDocConfiguration> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<HelpDocConfiguration> list = null;

		if (useFinderCache) {
			list = (List<HelpDocConfiguration>)dummyFinderCache.getResult(
				finderPath, finderArgs);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_HELPDOCCONFIGURATION);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_HELPDOCCONFIGURATION;

				sql = sql.concat(HelpDocConfigurationModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<HelpDocConfiguration>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					dummyFinderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the help doc configurations from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (HelpDocConfiguration helpDocConfiguration : findAll()) {
			remove(helpDocConfiguration);
		}
	}

	/**
	 * Returns the number of help doc configurations.
	 *
	 * @return the number of help doc configurations
	 */
	@Override
	public int countAll() {
		Long count = (Long)dummyFinderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(
					_SQL_COUNT_HELPDOCCONFIGURATION);

				count = (Long)query.uniqueResult();

				dummyFinderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	public Set<String> getBadColumnNames() {
		return _badColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return dummyEntityCache;
	}

	@Override
	protected String getPKDBName() {
		return "helpdocconfigurationid";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_HELPDOCCONFIGURATION;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return HelpDocConfigurationModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the help doc configuration persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class,
			new HelpDocConfigurationModelArgumentsResolver(),
			new HashMapDictionary<>());

		_finderPathWithPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathFetchBypagename = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBypagename",
			new String[] {String.class.getName()}, new String[] {"pagename"},
			true);

		_finderPathCountBypagename = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBypagename",
			new String[] {String.class.getName()}, new String[] {"pagename"},
			false);
	}

	@Deactivate
	public void deactivate() {
		dummyEntityCache.removeCache(HelpDocConfigurationImpl.class.getName());

		_argumentsResolverServiceRegistration.unregister();
	}

	@Override
	@Reference(
		target = administratorPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = administratorPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	private BundleContext _bundleContext;

	private static final String _SQL_SELECT_HELPDOCCONFIGURATION =
		"SELECT helpDocConfiguration FROM HelpDocConfiguration helpDocConfiguration";

	private static final String _SQL_SELECT_HELPDOCCONFIGURATION_WHERE =
		"SELECT helpDocConfiguration FROM HelpDocConfiguration helpDocConfiguration WHERE ";

	private static final String _SQL_COUNT_HELPDOCCONFIGURATION =
		"SELECT COUNT(helpDocConfiguration) FROM HelpDocConfiguration helpDocConfiguration";

	private static final String _SQL_COUNT_HELPDOCCONFIGURATION_WHERE =
		"SELECT COUNT(helpDocConfiguration) FROM HelpDocConfiguration helpDocConfiguration WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS =
		"helpDocConfiguration.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No HelpDocConfiguration exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No HelpDocConfiguration exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		HelpDocConfigurationPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"helpDocConfigurationId"});

	@Override
	protected FinderCache getFinderCache() {
		return dummyFinderCache;
	}

	private ServiceRegistration<ArgumentsResolver>
		_argumentsResolverServiceRegistration;

	private static class HelpDocConfigurationModelArgumentsResolver
		implements ArgumentsResolver {

		@Override
		public Object[] getArguments(
			FinderPath finderPath, BaseModel<?> baseModel, boolean checkColumn,
			boolean original) {

			String[] columnNames = finderPath.getColumnNames();

			if ((columnNames == null) || (columnNames.length == 0)) {
				if (baseModel.isNew()) {
					return FINDER_ARGS_EMPTY;
				}

				return null;
			}

			HelpDocConfigurationModelImpl helpDocConfigurationModelImpl =
				(HelpDocConfigurationModelImpl)baseModel;

			long columnBitmask =
				helpDocConfigurationModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(
					helpDocConfigurationModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						helpDocConfigurationModelImpl.getColumnBitmask(
							columnName);
				}

				_finderPathColumnBitmasksCache.put(
					finderPath, finderPathColumnBitmask);
			}

			if ((columnBitmask & finderPathColumnBitmask) != 0) {
				return _getValue(
					helpDocConfigurationModelImpl, columnNames, original);
			}

			return null;
		}

		@Override
		public String getClassName() {
			return HelpDocConfigurationImpl.class.getName();
		}

		@Override
		public String getTableName() {
			return HelpDocConfigurationTable.INSTANCE.getTableName();
		}

		private Object[] _getValue(
			HelpDocConfigurationModelImpl helpDocConfigurationModelImpl,
			String[] columnNames, boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] =
						helpDocConfigurationModelImpl.getColumnOriginalValue(
							columnName);
				}
				else {
					arguments[i] = helpDocConfigurationModelImpl.getColumnValue(
						columnName);
				}
			}

			return arguments;
		}

		private static Map<FinderPath, Long> _finderPathColumnBitmasksCache =
			new ConcurrentHashMap<>();

	}

}