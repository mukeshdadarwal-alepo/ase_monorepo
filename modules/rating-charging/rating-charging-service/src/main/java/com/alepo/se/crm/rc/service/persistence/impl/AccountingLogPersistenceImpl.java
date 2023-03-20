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

package com.alepo.se.crm.rc.service.persistence.impl;

import com.alepo.se.crm.rc.exception.NoSuchAccountingLogException;
import com.alepo.se.crm.rc.model.AccountingLog;
import com.alepo.se.crm.rc.model.AccountingLogTable;
import com.alepo.se.crm.rc.model.impl.AccountingLogImpl;
import com.alepo.se.crm.rc.model.impl.AccountingLogModelImpl;
import com.alepo.se.crm.rc.service.persistence.AccountingLogPK;
import com.alepo.se.crm.rc.service.persistence.AccountingLogPersistence;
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
import com.liferay.portal.kernel.util.SetUtil;

import java.io.Serializable;

import java.util.Arrays;
import java.util.HashMap;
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
 * The persistence implementation for the accounting log service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = {AccountingLogPersistence.class, BasePersistence.class})
public class AccountingLogPersistenceImpl
	extends BasePersistenceImpl<AccountingLog>
	implements AccountingLogPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>AccountingLogUtil</code> to access the accounting log persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		AccountingLogImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public AccountingLogPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("alepoEdrId", "AlepoEDRId");
		dbColumnNames.put("parentSessionId", "ParentSessionId");
		dbColumnNames.put("nasIdentifier", "NASIdentifier");
		dbColumnNames.put("nasPort", "NASPort");
		dbColumnNames.put("acctSessionId", "AcctSessionId");
		dbColumnNames.put("acctStatusType", "AcctStatusType");
		dbColumnNames.put("acctTimeMark", "AcctTimeMark");
		dbColumnNames.put("acctDate", "AcctDate");
		dbColumnNames.put("userId", "UserId");
		dbColumnNames.put("acctAuthentic", "AcctAuthentic");
		dbColumnNames.put("ispService", "ISPService");
		dbColumnNames.put("serviceType", "ServiceType");
		dbColumnNames.put("framedProtocol", "FramedProtocol");
		dbColumnNames.put("framedCompression", "FramedCompression");
		dbColumnNames.put("framedAddress", "FramedAddress");
		dbColumnNames.put("loginService", "LoginService");
		dbColumnNames.put("loginHost", "LoginHost");
		dbColumnNames.put("acctDelayTime", "AcctDelayTime");
		dbColumnNames.put("acctSessionTime", "AcctSessionTime");
		dbColumnNames.put("acctInputOctets", "AcctInputOctets");
		dbColumnNames.put("acctOutputOctets", "AcctOutputOctets");
		dbColumnNames.put("nasPortType", "NASPortType");
		dbColumnNames.put("acctTerminateCause", "AcctTerminateCause");
		dbColumnNames.put("callerId", "CallerId");
		dbColumnNames.put("callLeg", "CallLeg");
		dbColumnNames.put("calledStationId", "CalledStationId");
		dbColumnNames.put("originalUserId", "OriginalUserId");
		dbColumnNames.put("acctCharge", "AcctCharge");
		dbColumnNames.put("timeCharged", "TimeCharged");
		dbColumnNames.put("bytesCharged", "BytesCharged");
		dbColumnNames.put("dollarBankDeducted", "DollarBankDeducted");
		dbColumnNames.put("timeBankDeducted", "TimeBankDeducted");
		dbColumnNames.put("kbBankDeducted", "KBBankDeducted");
		dbColumnNames.put("supplierId", "SupplierId");
		dbColumnNames.put("buyNumberPrefix", "BuyNumberPrefix");
		dbColumnNames.put("sellNumberPrefix", "SellNumberPrefix");
		dbColumnNames.put("callSuccess", "CallSuccess");
		dbColumnNames.put("buyCharge", "BuyCharge");
		dbColumnNames.put("rated", "Rated");
		dbColumnNames.put("tieredTariffName", "TieredTariffName");
		dbColumnNames.put("loggedByInterimPacket", "LoggedByInterimPacket");
		dbColumnNames.put("nasPortId", "NASPortId");
		dbColumnNames.put("authoritative", "Authoritative");
		dbColumnNames.put("pdfId", "PDFID");
		dbColumnNames.put("sdfID", "SDFID");
		dbColumnNames.put("cugId", "CugId");
		dbColumnNames.put("volumeQuotaLog", "VolumeQuotaLog");
		dbColumnNames.put("nasLocation", "NasLocation");
		dbColumnNames.put("acctPacketsIn", "AcctPacketsIn");
		dbColumnNames.put("acctPacketsOut", "AcctPacketsOut");
		dbColumnNames.put("customField1", "CustomField1");
		dbColumnNames.put("customField2", "CustomField2");
		dbColumnNames.put("customField3", "CustomField3");
		dbColumnNames.put("customField4", "CustomField4");
		dbColumnNames.put("customField5", "CustomField5");
		dbColumnNames.put("customField6", "CustomField6");
		dbColumnNames.put("customField7", "CustomField7");
		dbColumnNames.put("customField8", "CustomField8");
		dbColumnNames.put("customField9", "CustomField9");
		dbColumnNames.put("customField10", "CustomField10");
		dbColumnNames.put("framedInterfaceId", "FramedInterfaceId");
		dbColumnNames.put("framedIPv6Prefix", "FramedIPv6Prefix");
		dbColumnNames.put("bankDeducted", "BankDeducted");
		dbColumnNames.put("sharedBankDeducted", "SharedBankDeducted");
		dbColumnNames.put("serviceidentifier", "Serviceidentifier");
		dbColumnNames.put("ratinggroupidentifier", "Ratinggroupidentifier");
		dbColumnNames.put("rerated", "Rerated");
		dbColumnNames.put("applicationId", "ApplicationId");
		dbColumnNames.put("connectFee", "ConnectFee");
		dbColumnNames.put("acctTotalOctets", "AcctTotalOctets");
		dbColumnNames.put("originatingPartyAddress", "OriginatingPartyAddress");
		dbColumnNames.put("destinationPartyAddress", "DestinationPartyAddress");
		dbColumnNames.put("numberPrefix", "NumberPrefix");
		dbColumnNames.put("chargelabel", "Chargelabel");

		setDBColumnNames(dbColumnNames);

		setModelClass(AccountingLog.class);

		setModelImplClass(AccountingLogImpl.class);
		setModelPKClass(AccountingLogPK.class);

		setTable(AccountingLogTable.INSTANCE);
	}

	/**
	 * Caches the accounting log in the entity cache if it is enabled.
	 *
	 * @param accountingLog the accounting log
	 */
	@Override
	public void cacheResult(AccountingLog accountingLog) {
		dummyEntityCache.putResult(
			AccountingLogImpl.class, accountingLog.getPrimaryKey(),
			accountingLog);
	}

	/**
	 * Caches the accounting logs in the entity cache if it is enabled.
	 *
	 * @param accountingLogs the accounting logs
	 */
	@Override
	public void cacheResult(List<AccountingLog> accountingLogs) {
		for (AccountingLog accountingLog : accountingLogs) {
			if (dummyEntityCache.getResult(
					AccountingLogImpl.class, accountingLog.getPrimaryKey()) ==
						null) {

				cacheResult(accountingLog);
			}
		}
	}

	/**
	 * Clears the cache for all accounting logs.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(AccountingLogImpl.class);

		dummyFinderCache.clearCache(AccountingLogImpl.class);
	}

	/**
	 * Clears the cache for the accounting log.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(AccountingLog accountingLog) {
		dummyEntityCache.removeResult(AccountingLogImpl.class, accountingLog);
	}

	@Override
	public void clearCache(List<AccountingLog> accountingLogs) {
		for (AccountingLog accountingLog : accountingLogs) {
			dummyEntityCache.removeResult(
				AccountingLogImpl.class, accountingLog);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(AccountingLogImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(AccountingLogImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new accounting log with the primary key. Does not add the accounting log to the database.
	 *
	 * @param accountingLogPK the primary key for the new accounting log
	 * @return the new accounting log
	 */
	@Override
	public AccountingLog create(AccountingLogPK accountingLogPK) {
		AccountingLog accountingLog = new AccountingLogImpl();

		accountingLog.setNew(true);
		accountingLog.setPrimaryKey(accountingLogPK);

		return accountingLog;
	}

	/**
	 * Removes the accounting log with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log that was removed
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	@Override
	public AccountingLog remove(AccountingLogPK accountingLogPK)
		throws NoSuchAccountingLogException {

		return remove((Serializable)accountingLogPK);
	}

	/**
	 * Removes the accounting log with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the accounting log
	 * @return the accounting log that was removed
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	@Override
	public AccountingLog remove(Serializable primaryKey)
		throws NoSuchAccountingLogException {

		Session session = null;

		try {
			session = openSession();

			AccountingLog accountingLog = (AccountingLog)session.get(
				AccountingLogImpl.class, primaryKey);

			if (accountingLog == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchAccountingLogException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(accountingLog);
		}
		catch (NoSuchAccountingLogException noSuchEntityException) {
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
	protected AccountingLog removeImpl(AccountingLog accountingLog) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(accountingLog)) {
				accountingLog = (AccountingLog)session.get(
					AccountingLogImpl.class, accountingLog.getPrimaryKeyObj());
			}

			if (accountingLog != null) {
				session.delete(accountingLog);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (accountingLog != null) {
			clearCache(accountingLog);
		}

		return accountingLog;
	}

	@Override
	public AccountingLog updateImpl(AccountingLog accountingLog) {
		boolean isNew = accountingLog.isNew();

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(accountingLog);
			}
			else {
				accountingLog = (AccountingLog)session.merge(accountingLog);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(
			AccountingLogImpl.class, accountingLog, false, true);

		if (isNew) {
			accountingLog.setNew(false);
		}

		accountingLog.resetOriginalValues();

		return accountingLog;
	}

	/**
	 * Returns the accounting log with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the accounting log
	 * @return the accounting log
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	@Override
	public AccountingLog findByPrimaryKey(Serializable primaryKey)
		throws NoSuchAccountingLogException {

		AccountingLog accountingLog = fetchByPrimaryKey(primaryKey);

		if (accountingLog == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchAccountingLogException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return accountingLog;
	}

	/**
	 * Returns the accounting log with the primary key or throws a <code>NoSuchAccountingLogException</code> if it could not be found.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log
	 * @throws NoSuchAccountingLogException if a accounting log with the primary key could not be found
	 */
	@Override
	public AccountingLog findByPrimaryKey(AccountingLogPK accountingLogPK)
		throws NoSuchAccountingLogException {

		return findByPrimaryKey((Serializable)accountingLogPK);
	}

	/**
	 * Returns the accounting log with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param accountingLogPK the primary key of the accounting log
	 * @return the accounting log, or <code>null</code> if a accounting log with the primary key could not be found
	 */
	@Override
	public AccountingLog fetchByPrimaryKey(AccountingLogPK accountingLogPK) {
		return fetchByPrimaryKey((Serializable)accountingLogPK);
	}

	/**
	 * Returns all the accounting logs.
	 *
	 * @return the accounting logs
	 */
	@Override
	public List<AccountingLog> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<AccountingLog> findAll(int start, int end) {
		return findAll(start, end, null);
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
	@Override
	public List<AccountingLog> findAll(
		int start, int end,
		OrderByComparator<AccountingLog> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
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
	@Override
	public List<AccountingLog> findAll(
		int start, int end, OrderByComparator<AccountingLog> orderByComparator,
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

		List<AccountingLog> list = null;

		if (useFinderCache) {
			list = (List<AccountingLog>)dummyFinderCache.getResult(
				finderPath, finderArgs);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_ACCOUNTINGLOG);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_ACCOUNTINGLOG;

				sql = sql.concat(AccountingLogModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<AccountingLog>)QueryUtil.list(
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
	 * Removes all the accounting logs from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (AccountingLog accountingLog : findAll()) {
			remove(accountingLog);
		}
	}

	/**
	 * Returns the number of accounting logs.
	 *
	 * @return the number of accounting logs
	 */
	@Override
	public int countAll() {
		Long count = (Long)dummyFinderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_ACCOUNTINGLOG);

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
	public Set<String> getCompoundPKColumnNames() {
		return _compoundPKColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return dummyEntityCache;
	}

	@Override
	protected String getPKDBName() {
		return "accountingLogPK";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_ACCOUNTINGLOG;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return AccountingLogModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the accounting log persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class, new AccountingLogModelArgumentsResolver(),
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
	}

	@Deactivate
	public void deactivate() {
		dummyEntityCache.removeCache(AccountingLogImpl.class.getName());

		_argumentsResolverServiceRegistration.unregister();
	}

	@Override
	@Reference(
		target = ratingchargingPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = ratingchargingPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	private BundleContext _bundleContext;

	private static final String _SQL_SELECT_ACCOUNTINGLOG =
		"SELECT accountingLog FROM AccountingLog accountingLog";

	private static final String _SQL_COUNT_ACCOUNTINGLOG =
		"SELECT COUNT(accountingLog) FROM AccountingLog accountingLog";

	private static final String _ORDER_BY_ENTITY_ALIAS = "accountingLog.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No AccountingLog exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		AccountingLogPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {
			"alepoEdrId", "parentSessionId", "nasIdentifier", "nasPort",
			"acctSessionId", "acctStatusType", "acctTimeMark", "acctDate",
			"userId", "acctAuthentic", "ispService", "serviceType",
			"framedProtocol", "framedCompression", "framedAddress",
			"loginService", "loginHost", "acctDelayTime", "acctSessionTime",
			"acctInputOctets", "acctOutputOctets", "nasPortType",
			"acctTerminateCause", "callerId", "callLeg", "calledStationId",
			"originalUserId", "acctCharge", "timeCharged", "bytesCharged",
			"dollarBankDeducted", "timeBankDeducted", "kbBankDeducted",
			"supplierId", "buyNumberPrefix", "sellNumberPrefix", "callSuccess",
			"buyCharge", "rated", "tieredTariffName", "loggedByInterimPacket",
			"nasPortId", "authoritative", "pdfId", "sdfID", "cugId",
			"volumeQuotaLog", "nasLocation", "acctPacketsIn", "acctPacketsOut",
			"customField1", "customField2", "customField3", "customField4",
			"customField5", "customField6", "customField7", "customField8",
			"customField9", "customField10", "framedInterfaceId",
			"framedIPv6Prefix", "bankDeducted", "sharedBankDeducted",
			"serviceidentifier", "ratinggroupidentifier", "rerated",
			"applicationId", "connectFee", "acctTotalOctets",
			"originatingPartyAddress", "destinationPartyAddress",
			"numberPrefix", "chargelabel"
		});
	private static final Set<String> _compoundPKColumnNames = SetUtil.fromArray(
		new String[] {"alepoEdrId", "acctTimeMark", "authoritative"});

	@Override
	protected FinderCache getFinderCache() {
		return dummyFinderCache;
	}

	private ServiceRegistration<ArgumentsResolver>
		_argumentsResolverServiceRegistration;

	private static class AccountingLogModelArgumentsResolver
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

			AccountingLogModelImpl accountingLogModelImpl =
				(AccountingLogModelImpl)baseModel;

			Object[] values = _getValue(
				accountingLogModelImpl, columnNames, original);

			if (!checkColumn ||
				!Arrays.equals(
					values,
					_getValue(
						accountingLogModelImpl, columnNames, !original))) {

				return values;
			}

			return null;
		}

		@Override
		public String getClassName() {
			return AccountingLogImpl.class.getName();
		}

		@Override
		public String getTableName() {
			return AccountingLogTable.INSTANCE.getTableName();
		}

		private Object[] _getValue(
			AccountingLogModelImpl accountingLogModelImpl, String[] columnNames,
			boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] =
						accountingLogModelImpl.getColumnOriginalValue(
							columnName);
				}
				else {
					arguments[i] = accountingLogModelImpl.getColumnValue(
						columnName);
				}
			}

			return arguments;
		}

		private static Map<FinderPath, Long> _finderPathColumnBitmasksCache =
			new ConcurrentHashMap<>();

	}

}