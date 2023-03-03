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

import com.liferay.portal.kernel.service.persistence.BasePersistence;

import java.util.Set;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The persistence interface for the accounting log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AccountingLogUtil
 * @generated
 */
@ProviderType
public interface AccountingLogPersistence
	extends BasePersistence<AccountingLog> {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this interface directly. Always use {@link AccountingLogUtil} to access the accounting log persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this interface.
	 */

	/**
	 * Caches the accounting log in the entity cache if it is enabled.
	 *
	 * @param accountingLog the accounting log
	 */
	public void cacheResult(AccountingLog accountingLog);

	/**
	 * Caches the accounting logs in the entity cache if it is enabled.
	 *
	 * @param accountingLogs the accounting logs
	 */
	public void cacheResult(java.util.List<AccountingLog> accountingLogs);

	/**
	 * Creates a new accounting log with the primary key. Does not add the accounting log to the database.
	 *
	 * @param accountingLogPK the primary key for the new accounting log
	 * @return the new accounting log
	 */
	public AccountingLog create(AccountingLogPK accountingLogPK);

	/**
	 * Removes the accounting log with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log that was removed
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	public AccountingLog remove(AccountingLogPK accountingLogPK)
		throws NoSuchAccountingLogException;

	public AccountingLog updateImpl(AccountingLog accountingLog);

	/**
	 * Returns the accounting log with the primary key or throws a <code>NoSuchAccountingLogException</code> if it could not be found.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	public AccountingLog findByPrimaryKey(AccountingLogPK accountingLogPK)
		throws NoSuchAccountingLogException;

	/**
	 * Returns the accounting log with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log, or <code>null</code> if a accounting log with the primary key could not be found
	 */
	public AccountingLog fetchByPrimaryKey(AccountingLogPK accountingLogPK);

	/**
	 * Returns all the accounting logs.
	 *
	 * @return the accounting logs
	 */
	public java.util.List<AccountingLog> findAll();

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
	public java.util.List<AccountingLog> findAll(int start, int end);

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
	public java.util.List<AccountingLog> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<AccountingLog>
			orderByComparator);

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
	public java.util.List<AccountingLog> findAll(
		int start, int end,
		com.liferay.portal.kernel.util.OrderByComparator<AccountingLog>
			orderByComparator,
		boolean useFinderCache);

	/**
	 * Removes all the accounting logs from the database.
	 */
	public void removeAll();

	/**
	 * Returns the number of accounting logs.
	 *
	 * @return the number of accounting logs
	 */
	public int countAll();

	public Set<String> getCompoundPKColumnNames();

}