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

package com.alepo.se.crm.rc.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link AccountingLogLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see AccountingLogLocalService
 * @generated
 */
public class AccountingLogLocalServiceWrapper
	implements AccountingLogLocalService,
			   ServiceWrapper<AccountingLogLocalService> {

	public AccountingLogLocalServiceWrapper(
		AccountingLogLocalService accountingLogLocalService) {

		_accountingLogLocalService = accountingLogLocalService;
	}

	/**
	 * Adds the accounting log to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AccountingLogLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param accountingLog the accounting log
	 * @return the accounting log that was added
	 */
	@Override
	public com.alepo.se.crm.rc.model.AccountingLog addAccountingLog(
		com.alepo.se.crm.rc.model.AccountingLog accountingLog) {

		return _accountingLogLocalService.addAccountingLog(accountingLog);
	}

	/**
	 * Creates a new accounting log with the primary key. Does not add the accounting log to the database.
	 *
	 * @param accountingLogPK the primary key for the new accounting log
	 * @return the new accounting log
	 */
	@Override
	public com.alepo.se.crm.rc.model.AccountingLog createAccountingLog(
		com.alepo.se.crm.rc.service.persistence.AccountingLogPK
			accountingLogPK) {

		return _accountingLogLocalService.createAccountingLog(accountingLogPK);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _accountingLogLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Deletes the accounting log from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AccountingLogLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param accountingLog the accounting log
	 * @return the accounting log that was removed
	 */
	@Override
	public com.alepo.se.crm.rc.model.AccountingLog deleteAccountingLog(
		com.alepo.se.crm.rc.model.AccountingLog accountingLog) {

		return _accountingLogLocalService.deleteAccountingLog(accountingLog);
	}

	/**
	 * Deletes the accounting log with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AccountingLogLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log that was removed
	 * @throws PortalException if a accounting log with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.rc.model.AccountingLog deleteAccountingLog(
			com.alepo.se.crm.rc.service.persistence.AccountingLogPK
				accountingLogPK)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _accountingLogLocalService.deleteAccountingLog(accountingLogPK);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _accountingLogLocalService.deletePersistedModel(persistedModel);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _accountingLogLocalService.dslQuery(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _accountingLogLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _accountingLogLocalService.dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.rc.model.impl.AccountingLogModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _accountingLogLocalService.dynamicQuery(
			dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.rc.model.impl.AccountingLogModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _accountingLogLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _accountingLogLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _accountingLogLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.alepo.se.crm.rc.model.AccountingLog fetchAccountingLog(
		com.alepo.se.crm.rc.service.persistence.AccountingLogPK
			accountingLogPK) {

		return _accountingLogLocalService.fetchAccountingLog(accountingLogPK);
	}

	/**
	 * Returns the accounting log with the primary key.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log
	 * @throws PortalException if a accounting log with the primary key could not be found
	 */
	@Override
	public com.alepo.se.crm.rc.model.AccountingLog getAccountingLog(
			com.alepo.se.crm.rc.service.persistence.AccountingLogPK
				accountingLogPK)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _accountingLogLocalService.getAccountingLog(accountingLogPK);
	}

	/**
	 * Returns a range of all the accounting logs.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.alepo.se.crm.rc.model.impl.AccountingLogModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of accounting logs
	 * @param end the upper bound of the range of accounting logs (not inclusive)
	 * @return the range of accounting logs
	 */
	@Override
	public java.util.List<com.alepo.se.crm.rc.model.AccountingLog>
		getAccountingLogs(int start, int end) {

		return _accountingLogLocalService.getAccountingLogs(start, end);
	}

	/**
	 * Returns the number of accounting logs.
	 *
	 * @return the number of accounting logs
	 */
	@Override
	public int getAccountingLogsCount() {
		return _accountingLogLocalService.getAccountingLogsCount();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _accountingLogLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _accountingLogLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Updates the accounting log in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect AccountingLogLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param accountingLog the accounting log
	 * @return the accounting log that was updated
	 */
	@Override
	public com.alepo.se.crm.rc.model.AccountingLog updateAccountingLog(
		com.alepo.se.crm.rc.model.AccountingLog accountingLog) {

		return _accountingLogLocalService.updateAccountingLog(accountingLog);
	}

	@Override
	public AccountingLogLocalService getWrappedService() {
		return _accountingLogLocalService;
	}

	@Override
	public void setWrappedService(
		AccountingLogLocalService accountingLogLocalService) {

		_accountingLogLocalService = accountingLogLocalService;
	}

	private AccountingLogLocalService _accountingLogLocalService;

}