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

import com.alepo.se.administrator.exception.NoSuchHelpDocException;
import com.alepo.se.administrator.model.HelpDoc;
import com.alepo.se.administrator.model.HelpDocTable;
import com.alepo.se.administrator.model.impl.HelpDocImpl;
import com.alepo.se.administrator.model.impl.HelpDocModelImpl;
import com.alepo.se.administrator.service.persistence.HelpDocPersistence;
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
 * The persistence implementation for the help doc service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {HelpDocPersistence.class, BasePersistence.class})
public class HelpDocPersistenceImpl
	extends BasePersistenceImpl<HelpDoc> implements HelpDocPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>HelpDocUtil</code> to access the help doc persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		HelpDocImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathFetchBypointer;
	private FinderPath _finderPathCountBypointer;

	/**
	 * Returns the help doc where pointer = &#63; or throws a <code>NoSuchHelpDocException</code> if it could not be found.
	 *
	 * @param pointer the pointer
	 * @return the matching help doc
	 * @throws NoSuchHelpDocException if a matching help doc could not be found
	 */
	@Override
	public HelpDoc findBypointer(String pointer) throws NoSuchHelpDocException {
		HelpDoc helpDoc = fetchBypointer(pointer);

		if (helpDoc == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("pointer=");
			sb.append(pointer);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchHelpDocException(sb.toString());
		}

		return helpDoc;
	}

	/**
	 * Returns the help doc where pointer = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param pointer the pointer
	 * @return the matching help doc, or <code>null</code> if a matching help doc could not be found
	 */
	@Override
	public HelpDoc fetchBypointer(String pointer) {
		return fetchBypointer(pointer, true);
	}

	/**
	 * Returns the help doc where pointer = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param pointer the pointer
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching help doc, or <code>null</code> if a matching help doc could not be found
	 */
	@Override
	public HelpDoc fetchBypointer(String pointer, boolean useFinderCache) {
		pointer = Objects.toString(pointer, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {pointer};
		}

		Object result = null;

		if (useFinderCache) {
			result = dummyFinderCache.getResult(
				_finderPathFetchBypointer, finderArgs);
		}

		if (result instanceof HelpDoc) {
			HelpDoc helpDoc = (HelpDoc)result;

			if (!Objects.equals(pointer, helpDoc.getPointer())) {
				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_SELECT_HELPDOC_WHERE);

			boolean bindPointer = false;

			if (pointer.isEmpty()) {
				sb.append(_FINDER_COLUMN_POINTER_POINTER_3);
			}
			else {
				bindPointer = true;

				sb.append(_FINDER_COLUMN_POINTER_POINTER_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPointer) {
					queryPos.add(pointer);
				}

				List<HelpDoc> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						dummyFinderCache.putResult(
							_finderPathFetchBypointer, finderArgs, list);
					}
				}
				else {
					if (list.size() > 1) {
						Collections.sort(list, Collections.reverseOrder());

						if (_log.isWarnEnabled()) {
							if (!useFinderCache) {
								finderArgs = new Object[] {pointer};
							}

							_log.warn(
								"HelpDocPersistenceImpl.fetchBypointer(String, boolean) with parameters (" +
									StringUtil.merge(finderArgs) +
										") yields a result set with more than 1 result. This violates the logical unique restriction. There is no order guarantee on which result is returned by this finder.");
						}
					}

					HelpDoc helpDoc = list.get(0);

					result = helpDoc;

					cacheResult(helpDoc);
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
			return (HelpDoc)result;
		}
	}

	/**
	 * Removes the help doc where pointer = &#63; from the database.
	 *
	 * @param pointer the pointer
	 * @return the help doc that was removed
	 */
	@Override
	public HelpDoc removeBypointer(String pointer)
		throws NoSuchHelpDocException {

		HelpDoc helpDoc = findBypointer(pointer);

		return remove(helpDoc);
	}

	/**
	 * Returns the number of help docs where pointer = &#63;.
	 *
	 * @param pointer the pointer
	 * @return the number of matching help docs
	 */
	@Override
	public int countBypointer(String pointer) {
		pointer = Objects.toString(pointer, "");

		FinderPath finderPath = _finderPathCountBypointer;

		Object[] finderArgs = new Object[] {pointer};

		Long count = (Long)dummyFinderCache.getResult(finderPath, finderArgs);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_HELPDOC_WHERE);

			boolean bindPointer = false;

			if (pointer.isEmpty()) {
				sb.append(_FINDER_COLUMN_POINTER_POINTER_3);
			}
			else {
				bindPointer = true;

				sb.append(_FINDER_COLUMN_POINTER_POINTER_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindPointer) {
					queryPos.add(pointer);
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

	private static final String _FINDER_COLUMN_POINTER_POINTER_2 =
		"helpDoc.pointer = ?";

	private static final String _FINDER_COLUMN_POINTER_POINTER_3 =
		"(helpDoc.pointer IS NULL OR helpDoc.pointer = '')";

	public HelpDocPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("helpDocId", "helpdocid");
		dbColumnNames.put("helpDocConfigurationId", "helpdocconfigurationid");

		setDBColumnNames(dbColumnNames);

		setModelClass(HelpDoc.class);

		setModelImplClass(HelpDocImpl.class);
		setModelPKClass(long.class);

		setTable(HelpDocTable.INSTANCE);
	}

	/**
	 * Caches the help doc in the entity cache if it is enabled.
	 *
	 * @param helpDoc the help doc
	 */
	@Override
	public void cacheResult(HelpDoc helpDoc) {
		dummyEntityCache.putResult(
			HelpDocImpl.class, helpDoc.getPrimaryKey(), helpDoc);

		dummyFinderCache.putResult(
			_finderPathFetchBypointer, new Object[] {helpDoc.getPointer()},
			helpDoc);
	}

	/**
	 * Caches the help docs in the entity cache if it is enabled.
	 *
	 * @param helpDocs the help docs
	 */
	@Override
	public void cacheResult(List<HelpDoc> helpDocs) {
		for (HelpDoc helpDoc : helpDocs) {
			if (dummyEntityCache.getResult(
					HelpDocImpl.class, helpDoc.getPrimaryKey()) == null) {

				cacheResult(helpDoc);
			}
		}
	}

	/**
	 * Clears the cache for all help docs.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(HelpDocImpl.class);

		dummyFinderCache.clearCache(HelpDocImpl.class);
	}

	/**
	 * Clears the cache for the help doc.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(HelpDoc helpDoc) {
		dummyEntityCache.removeResult(HelpDocImpl.class, helpDoc);
	}

	@Override
	public void clearCache(List<HelpDoc> helpDocs) {
		for (HelpDoc helpDoc : helpDocs) {
			dummyEntityCache.removeResult(HelpDocImpl.class, helpDoc);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(HelpDocImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(HelpDocImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(HelpDocModelImpl helpDocModelImpl) {
		Object[] args = new Object[] {helpDocModelImpl.getPointer()};

		dummyFinderCache.putResult(
			_finderPathCountBypointer, args, Long.valueOf(1));
		dummyFinderCache.putResult(
			_finderPathFetchBypointer, args, helpDocModelImpl);
	}

	/**
	 * Creates a new help doc with the primary key. Does not add the help doc to the database.
	 *
	 * @param helpDocId the primary key for the new help doc
	 * @return the new help doc
	 */
	@Override
	public HelpDoc create(long helpDocId) {
		HelpDoc helpDoc = new HelpDocImpl();

		helpDoc.setNew(true);
		helpDoc.setPrimaryKey(helpDocId);

		return helpDoc;
	}

	/**
	 * Removes the help doc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc that was removed
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	@Override
	public HelpDoc remove(long helpDocId) throws NoSuchHelpDocException {
		return remove((Serializable)helpDocId);
	}

	/**
	 * Removes the help doc with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the help doc
	 * @return the help doc that was removed
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	@Override
	public HelpDoc remove(Serializable primaryKey)
		throws NoSuchHelpDocException {

		Session session = null;

		try {
			session = openSession();

			HelpDoc helpDoc = (HelpDoc)session.get(
				HelpDocImpl.class, primaryKey);

			if (helpDoc == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchHelpDocException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(helpDoc);
		}
		catch (NoSuchHelpDocException noSuchEntityException) {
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
	protected HelpDoc removeImpl(HelpDoc helpDoc) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(helpDoc)) {
				helpDoc = (HelpDoc)session.get(
					HelpDocImpl.class, helpDoc.getPrimaryKeyObj());
			}

			if (helpDoc != null) {
				session.delete(helpDoc);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (helpDoc != null) {
			clearCache(helpDoc);
		}

		return helpDoc;
	}

	@Override
	public HelpDoc updateImpl(HelpDoc helpDoc) {
		boolean isNew = helpDoc.isNew();

		if (!(helpDoc instanceof HelpDocModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(helpDoc.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(helpDoc);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in helpDoc proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom HelpDoc implementation " +
					helpDoc.getClass());
		}

		HelpDocModelImpl helpDocModelImpl = (HelpDocModelImpl)helpDoc;

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(helpDoc);
			}
			else {
				helpDoc = (HelpDoc)session.merge(helpDoc);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(
			HelpDocImpl.class, helpDocModelImpl, false, true);

		cacheUniqueFindersCache(helpDocModelImpl);

		if (isNew) {
			helpDoc.setNew(false);
		}

		helpDoc.resetOriginalValues();

		return helpDoc;
	}

	/**
	 * Returns the help doc with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the help doc
	 * @return the help doc
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	@Override
	public HelpDoc findByPrimaryKey(Serializable primaryKey)
		throws NoSuchHelpDocException {

		HelpDoc helpDoc = fetchByPrimaryKey(primaryKey);

		if (helpDoc == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchHelpDocException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return helpDoc;
	}

	/**
	 * Returns the help doc with the primary key or throws a <code>NoSuchHelpDocException</code> if it could not be found.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc
	 * @throws NoSuchHelpDocException if a help doc with the primary key could not be found
	 */
	@Override
	public HelpDoc findByPrimaryKey(long helpDocId)
		throws NoSuchHelpDocException {

		return findByPrimaryKey((Serializable)helpDocId);
	}

	/**
	 * Returns the help doc with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param helpDocId the primary key of the help doc
	 * @return the help doc, or <code>null</code> if a help doc with the primary key could not be found
	 */
	@Override
	public HelpDoc fetchByPrimaryKey(long helpDocId) {
		return fetchByPrimaryKey((Serializable)helpDocId);
	}

	/**
	 * Returns all the help docs.
	 *
	 * @return the help docs
	 */
	@Override
	public List<HelpDoc> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @return the range of help docs
	 */
	@Override
	public List<HelpDoc> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of help docs
	 */
	@Override
	public List<HelpDoc> findAll(
		int start, int end, OrderByComparator<HelpDoc> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the help docs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>HelpDocModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of help docs
	 * @param end the upper bound of the range of help docs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of help docs
	 */
	@Override
	public List<HelpDoc> findAll(
		int start, int end, OrderByComparator<HelpDoc> orderByComparator,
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

		List<HelpDoc> list = null;

		if (useFinderCache) {
			list = (List<HelpDoc>)dummyFinderCache.getResult(
				finderPath, finderArgs);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_HELPDOC);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_HELPDOC;

				sql = sql.concat(HelpDocModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<HelpDoc>)QueryUtil.list(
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
	 * Removes all the help docs from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (HelpDoc helpDoc : findAll()) {
			remove(helpDoc);
		}
	}

	/**
	 * Returns the number of help docs.
	 *
	 * @return the number of help docs
	 */
	@Override
	public int countAll() {
		Long count = (Long)dummyFinderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_HELPDOC);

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
		return "helpdocid";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_HELPDOC;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return HelpDocModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the help doc persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new HelpDocModelArgumentsResolver(),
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

		_finderPathFetchBypointer = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchBypointer",
			new String[] {String.class.getName()}, new String[] {"pointer"},
			true);

		_finderPathCountBypointer = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countBypointer",
			new String[] {String.class.getName()}, new String[] {"pointer"},
			false);
	}

	@Deactivate
	public void deactivate() {
		dummyEntityCache.removeCache(HelpDocImpl.class.getName());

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

	private static final String _SQL_SELECT_HELPDOC =
		"SELECT helpDoc FROM HelpDoc helpDoc";

	private static final String _SQL_SELECT_HELPDOC_WHERE =
		"SELECT helpDoc FROM HelpDoc helpDoc WHERE ";

	private static final String _SQL_COUNT_HELPDOC =
		"SELECT COUNT(helpDoc) FROM HelpDoc helpDoc";

	private static final String _SQL_COUNT_HELPDOC_WHERE =
		"SELECT COUNT(helpDoc) FROM HelpDoc helpDoc WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "helpDoc.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No HelpDoc exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No HelpDoc exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		HelpDocPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"helpDocId", "helpDocConfigurationId"});

	@Override
	protected FinderCache getFinderCache() {
		return dummyFinderCache;
	}

	private ServiceRegistration<ArgumentsResolver>
		_argumentsResolverServiceRegistration;

	private static class HelpDocModelArgumentsResolver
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

			HelpDocModelImpl helpDocModelImpl = (HelpDocModelImpl)baseModel;

			long columnBitmask = helpDocModelImpl.getColumnBitmask();

			if (!checkColumn || (columnBitmask == 0)) {
				return _getValue(helpDocModelImpl, columnNames, original);
			}

			Long finderPathColumnBitmask = _finderPathColumnBitmasksCache.get(
				finderPath);

			if (finderPathColumnBitmask == null) {
				finderPathColumnBitmask = 0L;

				for (String columnName : columnNames) {
					finderPathColumnBitmask |=
						helpDocModelImpl.getColumnBitmask(columnName);
				}

				_finderPathColumnBitmasksCache.put(
					finderPath, finderPathColumnBitmask);
			}

			if ((columnBitmask & finderPathColumnBitmask) != 0) {
				return _getValue(helpDocModelImpl, columnNames, original);
			}

			return null;
		}

		@Override
		public String getClassName() {
			return HelpDocImpl.class.getName();
		}

		@Override
		public String getTableName() {
			return HelpDocTable.INSTANCE.getTableName();
		}

		private Object[] _getValue(
			HelpDocModelImpl helpDocModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] = helpDocModelImpl.getColumnOriginalValue(
						columnName);
				}
				else {
					arguments[i] = helpDocModelImpl.getColumnValue(columnName);
				}
			}

			return arguments;
		}

		private static Map<FinderPath, Long> _finderPathColumnBitmasksCache =
			new ConcurrentHashMap<>();

	}

}