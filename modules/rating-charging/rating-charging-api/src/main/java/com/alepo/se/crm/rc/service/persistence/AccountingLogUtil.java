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

package com.alepo.se.crm.rc.service.persistence;

import com.alepo.se.crm.rc.exception.NoSuchAccountingLogException;
import com.alepo.se.crm.rc.model.AccountingLog;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;
import org.osgi.util.tracker.ServiceTracker;

/**
 * The persistence utility for the accounting log service. This utility wraps <code>com.alepo.se.crm.rc.service.persistence.impl.AccountingLogPersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountingLogPersistence
 * @generated
 */
public class AccountingLogUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(AccountingLog accountingLog) {
		getPersistence().clearCache(accountingLog);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, AccountingLog> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<AccountingLog> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<AccountingLog> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<AccountingLog> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<AccountingLog> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static AccountingLog update(AccountingLog accountingLog) {
		return getPersistence().update(accountingLog);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static AccountingLog update(
		AccountingLog accountingLog, ServiceContext serviceContext) {

		return getPersistence().update(accountingLog, serviceContext);
	}

	/**
	 * Caches the accounting log in the entity cache if it is enabled.
	 *
	 * @param accountingLog the accounting log
	 */
	public static void cacheResult(AccountingLog accountingLog) {
		getPersistence().cacheResult(accountingLog);
	}

	/**
	 * Caches the accounting logs in the entity cache if it is enabled.
	 *
	 * @param accountingLogs the accounting logs
	 */
	public static void cacheResult(List<AccountingLog> accountingLogs) {
		getPersistence().cacheResult(accountingLogs);
	}

	/**
	 * Creates a new accounting log with the primary key. Does not add the accounting log to the database.
	 *
	 * @param accountingLogPK the primary key for the new accounting log
	 * @return the new accounting log
	 */
	public static AccountingLog create(AccountingLogPK accountingLogPK) {
		return getPersistence().create(accountingLogPK);
	}

	/**
	 * Removes the accounting log with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log that was removed
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	public static AccountingLog remove(AccountingLogPK accountingLogPK)
		throws com.alepo.se.crm.rc.exception.NoSuchAccountingLogException {

		return getPersistence().remove(accountingLogPK);
	}

	public static AccountingLog updateImpl(AccountingLog accountingLog) {
		return getPersistence().updateImpl(accountingLog);
	}

	/**
	 * Returns the accounting log with the primary key or throws a <code>NoSuchAccountingLogException</code> if it could not be found.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	public static AccountingLog findByPrimaryKey(
			AccountingLogPK accountingLogPK)
		throws com.alepo.se.crm.rc.exception.NoSuchAccountingLogException {

		return getPersistence().findByPrimaryKey(accountingLogPK);
	}

	/**
	 * Returns the accounting log with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log, or <code>null</code> if a accounting log with the primary key could not be found
	 */
	public static AccountingLog fetchByPrimaryKey(
		AccountingLogPK accountingLogPK) {

		return getPersistence().fetchByPrimaryKey(accountingLogPK);
	}

	/**
	 * Returns all the accounting logs.
	 *
	 * @return the accounting logs
	 */
	public static List<AccountingLog> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the accounting logs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>AccountingLogModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of accounting logs
	 * @param end the upper bound of the range of accounting logs (not inclusive)
	 * @return the range of accounting logs
	 */
	public static List<AccountingLog> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the accounting logs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>AccountingLogModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of accounting logs
	 * @param end the upper bound of the range of accounting logs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of accounting logs
	 */
	public static List<AccountingLog> findAll(
		int start, int end,
		OrderByComparator<AccountingLog> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the accounting logs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>AccountingLogModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of accounting logs
	 * @param end the upper bound of the range of accounting logs (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of accounting logs
	 */
	public static List<AccountingLog> findAll(
		int start, int end, OrderByComparator<AccountingLog> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the accounting logs from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of accounting logs.
	 *
	 * @return the number of accounting logs
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static Set<String> getCompoundPKColumnNames() {
		return getPersistence().getCompoundPKColumnNames();
	}

	public static AccountingLogPersistence getPersistence() {
		return _serviceTracker.getService();
	}

	private static ServiceTracker
		<AccountingLogPersistence, AccountingLogPersistence> _serviceTracker;

	static {
		Bundle bundle = FrameworkUtil.getBundle(AccountingLogPersistence.class);

		ServiceTracker<AccountingLogPersistence, AccountingLogPersistence>
			serviceTracker =
				new ServiceTracker
					<AccountingLogPersistence, AccountingLogPersistence>(
						bundle.getBundleContext(),
						AccountingLogPersistence.class, null);

		serviceTracker.open();

		_serviceTracker = serviceTracker;
	}

}