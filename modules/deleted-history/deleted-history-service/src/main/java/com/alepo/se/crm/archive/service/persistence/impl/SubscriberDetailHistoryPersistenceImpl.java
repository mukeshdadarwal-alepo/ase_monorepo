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

package com.alepo.se.crm.archive.service.persistence.impl;

import com.alepo.se.crm.archive.exception.NoSuchSubscriberDetailHistoryException;
import com.alepo.se.crm.archive.model.SubscriberDetailHistory;
import com.alepo.se.crm.archive.model.SubscriberDetailHistoryTable;
import com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryImpl;
import com.alepo.se.crm.archive.model.impl.SubscriberDetailHistoryModelImpl;
import com.alepo.se.crm.archive.service.persistence.SubscriberDetailHistoryPersistence;
import com.alepo.se.crm.archive.service.persistence.impl.constants.deletedhistoryPersistenceConstants;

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
 * The persistence implementation for the subscriber detail history service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(
	service = {SubscriberDetailHistoryPersistence.class, BasePersistence.class}
)
public class SubscriberDetailHistoryPersistenceImpl
	extends BasePersistenceImpl<SubscriberDetailHistory>
	implements SubscriberDetailHistoryPersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>SubscriberDetailHistoryUtil</code> to access the subscriber detail history persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		SubscriberDetailHistoryImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;

	public SubscriberDetailHistoryPersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("historyDate", "HistoryDate");
		dbColumnNames.put("userIndex", "UserIndex");
		dbColumnNames.put("encryptedFirstName", "Firstname");
		dbColumnNames.put("encryptedMiddleName", "MiddleName");
		dbColumnNames.put("encryptedLastName", "LastName");
		dbColumnNames.put("encryptedCompany", "Company");
		dbColumnNames.put("encryptedAddress1", "Address1");
		dbColumnNames.put("encryptedAddress2", "Address2");
		dbColumnNames.put("encryptedCity", "City");
		dbColumnNames.put("state", "State");
		dbColumnNames.put("country", "Country");
		dbColumnNames.put("encryptedZip", "Zip");
		dbColumnNames.put("encryptedPhoneHome", "PhoneHome");
		dbColumnNames.put("encryptedPhoneWork", "PhoneWork");
		dbColumnNames.put("encryptedPhoneFax", "PhoneFax");
		dbColumnNames.put("encryptedEmail", "Email");
		dbColumnNames.put("createDate", "CreateDate");
		dbColumnNames.put("lastModify", "LastModify");
		dbColumnNames.put("newUser", "NewUser");
		dbColumnNames.put("taxType", "TaxType");
		dbColumnNames.put("creditCardType", "CreditCardType");
		dbColumnNames.put("creditCardNumber", "CreditCardNumber");
		dbColumnNames.put("creditExpiration", "CreditExpiration");
		dbColumnNames.put("encryptedCreditHolderName", "CreditHolderName");
		dbColumnNames.put(
			"encryptedCreditHolderAddress", "CreditHolderAddress");
		dbColumnNames.put("encryptedCreditHolderCity", "CreditHolderCity");
		dbColumnNames.put("encryptedCreditHolderState", "CreditHolderState");
		dbColumnNames.put(
			"encryptedCreditHolderCountry", "CreditHolderCountry");
		dbColumnNames.put(
			"encryptedCreditHolderCityZip", "CreditHolderCityZip");
		dbColumnNames.put("encryptedCustomInfo1", "CustomInfo1");
		dbColumnNames.put("encryptedCustomInfo2", "CustomInfo2");
		dbColumnNames.put("encryptedCustomInfo3", "CustomInfo3");
		dbColumnNames.put("encryptedCustomInfo4", "CustomInfo4");
		dbColumnNames.put("encryptedCustomInfo5", "CustomInfo5");
		dbColumnNames.put("encryptedCustomInfo6", "CustomInfo6");
		dbColumnNames.put("encryptedCustomInfo7", "CustomInfo7");
		dbColumnNames.put("encryptedCustomInfo8", "CustomInfo8");
		dbColumnNames.put("encryptedCustomInfo9", "CustomInfo9");
		dbColumnNames.put("encryptedCustomInfo10", "CustomInfo10");
		dbColumnNames.put("encryptedCustomInfo11", "CustomInfo11");
		dbColumnNames.put("encryptedCustomInfo12", "CustomInfo12");
		dbColumnNames.put("encryptedCustomInfo13", "CustomInfo13");
		dbColumnNames.put("encryptedCustomInfo14", "CustomInfo14");
		dbColumnNames.put("encryptedCustomInfo15", "CustomInfo15");
		dbColumnNames.put("encryptedCustomInfo16", "CustomInfo16");
		dbColumnNames.put("encryptedCustomInfo17", "CustomInfo17");
		dbColumnNames.put("encryptedCustomInfo18", "CustomInfo18");
		dbColumnNames.put("encryptedCustomInfo19", "CustomInfo19");
		dbColumnNames.put("encryptedCustomInfo20", "CustomInfo20");
		dbColumnNames.put("encryptedCustomInfo21", "CustomInfo21");
		dbColumnNames.put("encryptedCustomInfo22", "CustomInfo22");
		dbColumnNames.put("encryptedCustomInfo23", "CustomInfo23");
		dbColumnNames.put("encryptedCustomInfo24", "CustomInfo24");
		dbColumnNames.put("encryptedCustomInfo25", "CustomInfo25");
		dbColumnNames.put("encryptedCustomInfo26", "CustomInfo26");
		dbColumnNames.put("encryptedCustomInfo27", "CustomInfo27");
		dbColumnNames.put("encryptedCustomInfo28", "CustomInfo28");
		dbColumnNames.put("encryptedCustomInfo29", "CustomInfo29");
		dbColumnNames.put("encryptedCustomInfo30", "CustomInfo30");
		dbColumnNames.put("comments", "Comments");
		dbColumnNames.put("onExpireAction", "OnExpireAction");
		dbColumnNames.put("newUserBill", "NewUserBill");
		dbColumnNames.put("mbrUserIndex", "MbrUserindex");
		dbColumnNames.put("isMbr", "IsMbr");
		dbColumnNames.put("affiliateIndex", "AffiliateIndex");
		dbColumnNames.put("paymentMethod", "PaymentMethod");
		dbColumnNames.put("token", "Token");
		dbColumnNames.put("encryptedBankName", "BankName");
		dbColumnNames.put("encryptedBankAddress", "BankAddress");
		dbColumnNames.put("encryptedBankAccountName", "BankAccountName");
		dbColumnNames.put("encryptedBankAccountNumber", "BankAccountNumber");
		dbColumnNames.put("transferCurrencyType", "TransferCurrencyType");
		dbColumnNames.put("newPlanIndex", "NewPlanIndex");
		dbColumnNames.put("language", "Language");
		dbColumnNames.put("preferredCurrency", "PreferredCurrency");
		dbColumnNames.put("encryptedUserCategory", "UserCategory");
		dbColumnNames.put("userIdentificationNo", "UserIdentificationNo");
		dbColumnNames.put("encryptedMobile", "Mobile");
		dbColumnNames.put("encryptedSecurityQuestion", "SecurityQuestion");
		dbColumnNames.put("encryptedSecurityAnswer", "SecurityAnswer");
		dbColumnNames.put("encryptedFaxHome", "FaxHome");
		dbColumnNames.put("encryptedSalutation", "Salutation");
		dbColumnNames.put("dateOfBirth", "DateOfBirth");
		dbColumnNames.put("userFieldsUpdateFor", "UserFieldsUpdateFor");

		setDBColumnNames(dbColumnNames);

		setModelClass(SubscriberDetailHistory.class);

		setModelImplClass(SubscriberDetailHistoryImpl.class);
		setModelPKClass(long.class);

		setTable(SubscriberDetailHistoryTable.INSTANCE);
	}

	/**
	 * Caches the subscriber detail history in the entity cache if it is enabled.
	 *
	 * @param subscriberDetailHistory the subscriber detail history
	 */
	@Override
	public void cacheResult(SubscriberDetailHistory subscriberDetailHistory) {
		dummyEntityCache.putResult(
			SubscriberDetailHistoryImpl.class,
			subscriberDetailHistory.getPrimaryKey(), subscriberDetailHistory);
	}

	/**
	 * Caches the subscriber detail histories in the entity cache if it is enabled.
	 *
	 * @param subscriberDetailHistories the subscriber detail histories
	 */
	@Override
	public void cacheResult(
		List<SubscriberDetailHistory> subscriberDetailHistories) {

		for (SubscriberDetailHistory subscriberDetailHistory :
				subscriberDetailHistories) {

			if (dummyEntityCache.getResult(
					SubscriberDetailHistoryImpl.class,
					subscriberDetailHistory.getPrimaryKey()) == null) {

				cacheResult(subscriberDetailHistory);
			}
		}
	}

	/**
	 * Clears the cache for all subscriber detail histories.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		dummyEntityCache.clearCache(SubscriberDetailHistoryImpl.class);

		dummyFinderCache.clearCache(SubscriberDetailHistoryImpl.class);
	}

	/**
	 * Clears the cache for the subscriber detail history.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(SubscriberDetailHistory subscriberDetailHistory) {
		dummyEntityCache.removeResult(
			SubscriberDetailHistoryImpl.class, subscriberDetailHistory);
	}

	@Override
	public void clearCache(
		List<SubscriberDetailHistory> subscriberDetailHistories) {

		for (SubscriberDetailHistory subscriberDetailHistory :
				subscriberDetailHistories) {

			dummyEntityCache.removeResult(
				SubscriberDetailHistoryImpl.class, subscriberDetailHistory);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		dummyFinderCache.clearCache(SubscriberDetailHistoryImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			dummyEntityCache.removeResult(
				SubscriberDetailHistoryImpl.class, primaryKey);
		}
	}

	/**
	 * Creates a new subscriber detail history with the primary key. Does not add the subscriber detail history to the database.
	 *
	 * @param userIndex the primary key for the new subscriber detail history
	 * @return the new subscriber detail history
	 */
	@Override
	public SubscriberDetailHistory create(long userIndex) {
		SubscriberDetailHistory subscriberDetailHistory =
			new SubscriberDetailHistoryImpl();

		subscriberDetailHistory.setNew(true);
		subscriberDetailHistory.setPrimaryKey(userIndex);

		return subscriberDetailHistory;
	}

	/**
	 * Removes the subscriber detail history with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param userIndex the primary key of the subscriber detail history
	 * @return the subscriber detail history that was removed
	 * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with the primary key could not be found
	 */
	@Override
	public SubscriberDetailHistory remove(long userIndex)
		throws NoSuchSubscriberDetailHistoryException {

		return remove((Serializable)userIndex);
	}

	/**
	 * Removes the subscriber detail history with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the subscriber detail history
	 * @return the subscriber detail history that was removed
	 * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with the primary key could not be found
	 */
	@Override
	public SubscriberDetailHistory remove(Serializable primaryKey)
		throws NoSuchSubscriberDetailHistoryException {

		Session session = null;

		try {
			session = openSession();

			SubscriberDetailHistory subscriberDetailHistory =
				(SubscriberDetailHistory)session.get(
					SubscriberDetailHistoryImpl.class, primaryKey);

			if (subscriberDetailHistory == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchSubscriberDetailHistoryException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(subscriberDetailHistory);
		}
		catch (NoSuchSubscriberDetailHistoryException noSuchEntityException) {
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
	protected SubscriberDetailHistory removeImpl(
		SubscriberDetailHistory subscriberDetailHistory) {

		Session session = null;

		try {
			session = openSession();

			if (!session.contains(subscriberDetailHistory)) {
				subscriberDetailHistory = (SubscriberDetailHistory)session.get(
					SubscriberDetailHistoryImpl.class,
					subscriberDetailHistory.getPrimaryKeyObj());
			}

			if (subscriberDetailHistory != null) {
				session.delete(subscriberDetailHistory);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (subscriberDetailHistory != null) {
			clearCache(subscriberDetailHistory);
		}

		return subscriberDetailHistory;
	}

	@Override
	public SubscriberDetailHistory updateImpl(
		SubscriberDetailHistory subscriberDetailHistory) {

		boolean isNew = subscriberDetailHistory.isNew();

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(subscriberDetailHistory);
			}
			else {
				subscriberDetailHistory =
					(SubscriberDetailHistory)session.merge(
						subscriberDetailHistory);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		dummyEntityCache.putResult(
			SubscriberDetailHistoryImpl.class, subscriberDetailHistory, false,
			true);

		if (isNew) {
			subscriberDetailHistory.setNew(false);
		}

		subscriberDetailHistory.resetOriginalValues();

		return subscriberDetailHistory;
	}

	/**
	 * Returns the subscriber detail history with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the subscriber detail history
	 * @return the subscriber detail history
	 * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with the primary key could not be found
	 */
	@Override
	public SubscriberDetailHistory findByPrimaryKey(Serializable primaryKey)
		throws NoSuchSubscriberDetailHistoryException {

		SubscriberDetailHistory subscriberDetailHistory = fetchByPrimaryKey(
			primaryKey);

		if (subscriberDetailHistory == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchSubscriberDetailHistoryException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return subscriberDetailHistory;
	}

	/**
	 * Returns the subscriber detail history with the primary key or throws a <code>NoSuchSubscriberDetailHistoryException</code> if it could not be found.
	 *
	 * @param userIndex the primary key of the subscriber detail history
	 * @return the subscriber detail history
	 * @throws NoSuchSubscriberDetailHistoryException if a subscriber detail history with the primary key could not be found
	 */
	@Override
	public SubscriberDetailHistory findByPrimaryKey(long userIndex)
		throws NoSuchSubscriberDetailHistoryException {

		return findByPrimaryKey((Serializable)userIndex);
	}

	/**
	 * Returns the subscriber detail history with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param userIndex the primary key of the subscriber detail history
	 * @return the subscriber detail history, or <code>null</code> if a subscriber detail history with the primary key could not be found
	 */
	@Override
	public SubscriberDetailHistory fetchByPrimaryKey(long userIndex) {
		return fetchByPrimaryKey((Serializable)userIndex);
	}

	/**
	 * Returns all the subscriber detail histories.
	 *
	 * @return the subscriber detail histories
	 */
	@Override
	public List<SubscriberDetailHistory> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
	}

	/**
	 * Returns a range of all the subscriber detail histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>SubscriberDetailHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of subscriber detail histories
	 * @param end the upper bound of the range of subscriber detail histories (not inclusive)
	 * @return the range of subscriber detail histories
	 */
	@Override
	public List<SubscriberDetailHistory> findAll(int start, int end) {
		return findAll(start, end, null);
	}

	/**
	 * Returns an ordered range of all the subscriber detail histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>SubscriberDetailHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of subscriber detail histories
	 * @param end the upper bound of the range of subscriber detail histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of subscriber detail histories
	 */
	@Override
	public List<SubscriberDetailHistory> findAll(
		int start, int end,
		OrderByComparator<SubscriberDetailHistory> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
	}

	/**
	 * Returns an ordered range of all the subscriber detail histories.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>SubscriberDetailHistoryModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of subscriber detail histories
	 * @param end the upper bound of the range of subscriber detail histories (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of subscriber detail histories
	 */
	@Override
	public List<SubscriberDetailHistory> findAll(
		int start, int end,
		OrderByComparator<SubscriberDetailHistory> orderByComparator,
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

		List<SubscriberDetailHistory> list = null;

		if (useFinderCache) {
			list = (List<SubscriberDetailHistory>)dummyFinderCache.getResult(
				finderPath, finderArgs);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_SUBSCRIBERDETAILHISTORY);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_SUBSCRIBERDETAILHISTORY;

				sql = sql.concat(
					SubscriberDetailHistoryModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<SubscriberDetailHistory>)QueryUtil.list(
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
	 * Removes all the subscriber detail histories from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (SubscriberDetailHistory subscriberDetailHistory : findAll()) {
			remove(subscriberDetailHistory);
		}
	}

	/**
	 * Returns the number of subscriber detail histories.
	 *
	 * @return the number of subscriber detail histories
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
					_SQL_COUNT_SUBSCRIBERDETAILHISTORY);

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
		return "UserIndex";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_SUBSCRIBERDETAILHISTORY;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return SubscriberDetailHistoryModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the subscriber detail history persistence.
	 */
	@Activate
	public void activate(BundleContext bundleContext) {
		_bundleContext = bundleContext;

		_argumentsResolverServiceRegistration = _bundleContext.registerService(
			ArgumentsResolver.class,
			new SubscriberDetailHistoryModelArgumentsResolver(),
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
		dummyEntityCache.removeCache(
			SubscriberDetailHistoryImpl.class.getName());

		_argumentsResolverServiceRegistration.unregister();
	}

	@Override
	@Reference(
		target = deletedhistoryPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = deletedhistoryPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	private BundleContext _bundleContext;

	private static final String _SQL_SELECT_SUBSCRIBERDETAILHISTORY =
		"SELECT subscriberDetailHistory FROM SubscriberDetailHistory subscriberDetailHistory";

	private static final String _SQL_COUNT_SUBSCRIBERDETAILHISTORY =
		"SELECT COUNT(subscriberDetailHistory) FROM SubscriberDetailHistory subscriberDetailHistory";

	private static final String _ORDER_BY_ENTITY_ALIAS =
		"subscriberDetailHistory.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No SubscriberDetailHistory exists with the primary key ";

	private static final Log _log = LogFactoryUtil.getLog(
		SubscriberDetailHistoryPersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {
			"historyDate", "userIndex", "encryptedFirstName",
			"encryptedMiddleName", "encryptedLastName", "encryptedCompany",
			"encryptedAddress1", "encryptedAddress2", "encryptedCity", "state",
			"country", "encryptedZip", "encryptedPhoneHome",
			"encryptedPhoneWork", "encryptedPhoneFax", "encryptedEmail",
			"createDate", "lastModify", "newUser", "taxType", "creditCardType",
			"creditCardNumber", "creditExpiration", "encryptedCreditHolderName",
			"encryptedCreditHolderAddress", "encryptedCreditHolderCity",
			"encryptedCreditHolderState", "encryptedCreditHolderCountry",
			"encryptedCreditHolderCityZip", "encryptedCustomInfo1",
			"encryptedCustomInfo2", "encryptedCustomInfo3",
			"encryptedCustomInfo4", "encryptedCustomInfo5",
			"encryptedCustomInfo6", "encryptedCustomInfo7",
			"encryptedCustomInfo8", "encryptedCustomInfo9",
			"encryptedCustomInfo10", "encryptedCustomInfo11",
			"encryptedCustomInfo12", "encryptedCustomInfo13",
			"encryptedCustomInfo14", "encryptedCustomInfo15",
			"encryptedCustomInfo16", "encryptedCustomInfo17",
			"encryptedCustomInfo18", "encryptedCustomInfo19",
			"encryptedCustomInfo20", "encryptedCustomInfo21",
			"encryptedCustomInfo22", "encryptedCustomInfo23",
			"encryptedCustomInfo24", "encryptedCustomInfo25",
			"encryptedCustomInfo26", "encryptedCustomInfo27",
			"encryptedCustomInfo28", "encryptedCustomInfo29",
			"encryptedCustomInfo30", "comments", "onExpireAction",
			"newUserBill", "mbrUserIndex", "isMbr", "affiliateIndex",
			"paymentMethod", "token", "encryptedBankName",
			"encryptedBankAddress", "encryptedBankAccountName",
			"encryptedBankAccountNumber", "transferCurrencyType",
			"newPlanIndex", "language", "preferredCurrency",
			"encryptedUserCategory", "userIdentificationNo", "encryptedMobile",
			"encryptedSecurityQuestion", "encryptedSecurityAnswer",
			"encryptedFaxHome", "encryptedSalutation", "dateOfBirth",
			"userFieldsUpdateFor"
		});

	@Override
	protected FinderCache getFinderCache() {
		return dummyFinderCache;
	}

	private ServiceRegistration<ArgumentsResolver>
		_argumentsResolverServiceRegistration;

	private static class SubscriberDetailHistoryModelArgumentsResolver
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

			SubscriberDetailHistoryModelImpl subscriberDetailHistoryModelImpl =
				(SubscriberDetailHistoryModelImpl)baseModel;

			Object[] values = _getValue(
				subscriberDetailHistoryModelImpl, columnNames, original);

			if (!checkColumn ||
				!Arrays.equals(
					values,
					_getValue(
						subscriberDetailHistoryModelImpl, columnNames,
						!original))) {

				return values;
			}

			return null;
		}

		@Override
		public String getClassName() {
			return SubscriberDetailHistoryImpl.class.getName();
		}

		@Override
		public String getTableName() {
			return SubscriberDetailHistoryTable.INSTANCE.getTableName();
		}

		private Object[] _getValue(
			SubscriberDetailHistoryModelImpl subscriberDetailHistoryModelImpl,
			String[] columnNames, boolean original) {

			Object[] arguments = new Object[columnNames.length];

			for (int i = 0; i < arguments.length; i++) {
				String columnName = columnNames[i];

				if (original) {
					arguments[i] =
						subscriberDetailHistoryModelImpl.getColumnOriginalValue(
							columnName);
				}
				else {
					arguments[i] =
						subscriberDetailHistoryModelImpl.getColumnValue(
							columnName);
				}
			}

			return arguments;
		}

		private static Map<FinderPath, Long> _finderPathColumnBitmasksCache =
			new ConcurrentHashMap<>();

	}

}