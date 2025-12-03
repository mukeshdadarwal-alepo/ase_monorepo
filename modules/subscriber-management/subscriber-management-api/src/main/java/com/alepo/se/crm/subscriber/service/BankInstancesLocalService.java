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
package com.alepo.se.crm.subscriber.service;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.Projection;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.search.Indexable;
import com.liferay.portal.kernel.search.IndexableType;
import com.liferay.portal.kernel.service.BaseLocalService;
import com.liferay.portal.kernel.service.PersistedModelLocalService;
import com.liferay.portal.kernel.transaction.Isolation;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.transaction.Transactional;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.Date;
import java.util.List;

import org.osgi.annotation.versioning.ProviderType;


/**
 * Provides the local service interface for BankInstances. Methods of this service will
 * not have security checks based on the propagated JAAS credentials because this service
 * can only be accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesLocalServiceUtil
 * @generated
 */
@ProviderType
@Transactional(isolation = Isolation.PORTAL, rollbackFor = {PortalException.class, SystemException.class})
public interface BankInstancesLocalService extends BaseLocalService, PersistedModelLocalService
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this interface directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.BankInstancesLocalServiceImpl</code>
     * and rerun ServiceBuilder to automatically copy the method declarations to this
     * interface. Consume the bank instances local service via injection or a
     * <code>org.osgi.util.tracker.ServiceTracker</code>. Use {@link
     * BankInstancesLocalServiceUtil} if injection and service tracking are not available.
     */
    /**
     * Adds the bank instances to the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstances the bank instances
     * @return the bank instances that was added
     */
    @Indexable(type = IndexableType.REINDEX)
    public BankInstances addBankInstances(BankInstances bankInstances);


    @Deprecated
    public BankInstances addBankInstances(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate, ServicesTransactions transaction)
            throws AlepoRollBackException, PortalException, SystemException;


    public BankInstances addBankInstances(ServiceAllowance serviceBank, Subscriber subscriber, Date serviceEndDate, ServicesTransactions transaction)
            throws AlepoRollBackException, PortalException, SystemException;


    public BankInstances addBankInstancesForMigration(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate,
            ServicesTransactions transaction) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Determines the bank adjustment method to support credit and debit operation.
     *
     * @param bankName the bank name
     * @param subscriberIndex the subscriber index
     * @param transactionType the transaction type
     * @param transactionValue the transaction value
     * @return the bank instances
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException
     */
    public BankInstances adjustBank(BankInstances subscriberBank, Long subscriberIndex, String transactionType, double transactionValue)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Bank adjustment method to support credit and debit validity.
     *
     * @param subscriberIndex the subscriber index
     * @param bankName the bank name
     * @param transactionType the transaction type
     * @param durationOption the duration Option
     * @param durationOption the duration Option
     * @return the bank instances
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws AlepoRollBackException, NoSuchBankTypesException, NoSuchOperationsEventException, NoSuchUserAccumulateDaysException,
            SystemException;


    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration,
            String serviceIdentifierName, String serviceIdentifierValue) throws AlepoRollBackException, NoSuchBankTypesException,
            NoSuchOperationsEventException, NoSuchUserAccumulateDaysException, SystemException;


    @Deprecated
    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex, Date serviceEndDate)
            throws AlepoRollBackException, PortalException, SystemException;


    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Subscriber subscriber, Date serviceEndDate)
            throws AlepoRollBackException, PortalException, SystemException;


    public long allocateSubscriberBankForMigration(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex,
            Date serviceEndDate) throws AlepoRollBackException, PortalException, SystemException;


    public void cancelBank(ServiceTransactionsBankMapping mappingObj) throws PortalException, SystemException;


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    @Transactional(enabled = false)
    public BankInstances createBankInstances(long bankInstanceIndex);


    /**
     * Creates a new bank for subscriber from refill.
     */
    public BankInstances createNewBankFromRefill(long subscriberIndex, RefillBank refillBank)
            throws AlepoRollBackException, PortalException, SystemException;


    /**
     * @throws PortalException
     */
    public PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException;


    public void debitWalletBalance(Subscriber subscriber, double charge) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * Deletes the bank instances from the database. Also notifies the appropriate model
     * listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstances the bank instances
     * @return the bank instances that was removed
     */
    @Indexable(type = IndexableType.DELETE)
    public BankInstances deleteBankInstances(BankInstances bankInstances);


    /**
     * Deletes the bank instances with the primary key from the database. Also notifies
     * the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances that was removed
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    @Indexable(type = IndexableType.DELETE)
    public BankInstances deleteBankInstances(long bankInstanceIndex) throws PortalException;


    /**
     * @throws PortalException
     */
    @Override
    public PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> T dslQuery(DSLQuery dslQuery);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public DynamicQuery dynamicQuery();


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery);


    /**
     * Performs a dynamic query on the database and returns a range of the matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @return the range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end);


    /**
     * Performs a dynamic query on the database and returns an ordered range of the
     * matching rows.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
     * </p>
     *
     * @param dynamicQuery the dynamic query
     * @param start the lower bound of the range of model instances
     * @param end the upper bound of the range of model instances (not inclusive)
     * @param orderByComparator the comparator to order the results by (optionally
     *            <code>null</code>)
     * @return the ordered range of matching rows
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery);


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public long dynamicQueryCount(DynamicQuery dynamicQuery, Projection projection);


    /**
     * Expires the bank and sets the wallet bank balance to zero if negative.
     *
     * @param serviceAllowance the service allowance
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public void expireBank(ServiceAllowance serviceAllowance, ServicesTransactions servicesTransactions) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances fetchBankInstances(long bankInstanceIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> fetchSubscriberAllBankUsingIndetifier(String identifierKey, String identifierValue, long subscriberIndex)
            throws AlepoRollBackException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public ActionableDynamicQuery getActionableDynamicQuery();


    /**
     * Returns the active banks of the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return List of active banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException;


    /**
     * Returns all banks of the subscriber. If there is an error, returns empty bank list.
     *
     * @param subscriberIndex the subscriber index
     * @return List of complete banks of subscriber
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getAllBanksOfSubscriber(Long subscriberIndex);


    /**
     * Returns the bank instances with the primary key.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getBankInstances(long bankInstanceIndex) throws PortalException;


    /**
     * Returns the subscriber bank instance based on bank type name.
     *
     * @param bankName the bank name
     * @param subscriberIndex the subscriber index
     * @return the bank instances by bank type name
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getBankInstancesByBankTypeName(String bankName, long subscriberIndex) throws AlepoRollBackException, SystemException;


    /**
     * Returns a range of all the bank instanceses.
     *
     * <p>
     * Useful when paginating results. Returns a maximum of <code>end - start</code>
     * instances. <code>start</code> and <code>end</code> are not primary keys, they are
     * indexes in the result set. Thus, <code>0</code> refers to the first result in the
     * set. Setting both <code>start</code> and <code>end</code> to
     * <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the
     * full result set. If <code>orderByComparator</code> is specified, then the query
     * will include the given ORDER BY logic. If <code>orderByComparator</code> is absent,
     * then the query will include the default ORDER BY logic from
     * <code>com.alepo.se.crm.subscriber.model.impl.BankInstancesModelImpl</code>.
     * </p>
     *
     * @param start the lower bound of the range of bank instanceses
     * @param end the upper bound of the range of bank instanceses (not inclusive)
     * @return the range of bank instanceses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getBankInstanceses(int start, int end);


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public int getBankInstancesesCount();


    /**
     * Returns the banks associated with identifier.
     *
     * @param msisdn the identifier value
     * @return List of banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getBanksByIdentifers(String subscriberIndex, String identifierKey, String identifierValue)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Long getBanksSubscriptionIndex(RefillBank refillBank) throws AlepoRollBackException, SystemException;


    /**
     * Returns the expired banks of the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return List of expired banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public IndexableActionableDynamicQuery getIndexableActionableDynamicQuery();


    /**
     * Returns the maximum end date for all the banks of a subscriber.
     *
     * @param subscriberIndex
     * @param currentDate
     * @return max validity date
     * @throws SystemException
     * @throws ParseException
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Date getMaxEndDateOfSubscriberBank(long serviceTransactionIndex, Date adjustValidity) throws PortalException, SystemException;


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public String getOSGiServiceIdentifier();


    /**
     * Returns the calculated overage charge for the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return the overage charge
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public StringBuilder getOverageCharge(long subscriberIndex) throws PortalException, SystemException;


    /**
     * @throws PortalException
     */
    @Override
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException;


    /**
     * Returns the rollOvered balance if service option type is set as auto renewed.
     *
     * @param subscriberIndex the subscriber index
     * @param serviceOptionIndex the service option index
     * @return the rollOvered balance or no prorated balance if service option is not
     *         AUTORENEW type
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public Double getRollOveredBanks(BankInstances bankInstance, long serviceOptionIndex) throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException;


    /**
     * Returns the subscriber bank object based on the bank type index. Returns null if no
     * bank exist with bank type index associated with the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return subscriber Bank Object
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, long subscriptionIdentifierIndex)
            throws SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, ServicesTransactions transaction)
            throws PortalException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException;


    /**
     * Returns the subscriber bank based on bank type name and identifier.
     *
     * @param bankName the bank name
     * @param subscriberIndex the subscriber index
     * @return the bank instances by bank type name
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankByNameAndIndentifier(String bankName, long subscriberIndex, String identifierKey, String identifierValue)
            throws AlepoRollBackException, NoSuchBankTypesException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException;


    /**
     * Returns the subscriber bank object based on the bank type index and service
     * transaction index. Returns null if no bank exist with bank type index associated
     * with the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return subscriber Bank Object
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex, Long bankTypeIndex,
            long serviceTransactionIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex, long serviceTransactionIndex,
            long subscriptionIdentifierIndex) throws SystemException;


    /**
     * Returns the list of subscriber banks with negative balance. Returns null, if
     * subscriber bank balance is not negative.
     *
     * @param subscriberIndex the subscriber index
     * @return the subscriber negative balance bank
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public List<BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex);


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public double getWalletBalance(Long subscriberIndex);


    /**
     * Checks whether the bank type exists for a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return true, if is bank type exist
     */
    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isBankNameExist(Long subscriberIndex, RefillBank refillBank)
            throws AlepoRollBackException, NoSuchBankTypesException, SystemException;


    @Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
    public boolean isSubscriberBankExist(Long subscriberIndex, RefillBank refilBank) throws SystemException;


    public void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex) throws PortalException, SystemException;


    /**
     * Posts the credit line in the subscriber's account.
     *
     * @param bankInstance
     * @param creditLine
     * @return
     * @throws SystemException
     */
    public BankInstances postCreditLine(BankInstances bankInstance, double creditLine) throws SystemException;


    /**
     * Refills the subscriber's existing bank.
     */
    public BankInstances refillExistingBank(long subscriberIndex, RefillBank refillBank, BankInstances existingBank)
            throws AlepoRollBackException, PortalException, SystemException;


    public BankInstances resetCreditLine(long bankInstanceIndex, double creditLine) throws PortalException, SystemException;


    /**
     * Sets the subscriber bank balance to zero.
     */
    public void setBalanceToZero(List<Long> BankInstanceIndes) throws PortalException, SystemException;


    /**
     * Sets the bank validity date.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public void setBankInstancesEndDate(long serviceTransactionIndex, Date serviceEndDate) throws PortalException, SystemException;


    public void transferBanks(BankInstances sourceInstance, BankInstances destinationInstance, float valueToTransfer, String comments)
            throws AlepoRollBackException, NoSuchOperationsEventException, SystemException;


    /**
     * Resets the accumulated usage column of bank instances to 0.
     *
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     */
    public void updateAccumulatedUsage(long subscriberIndex) throws SystemException;


    /**
     * Resets the accumulated usage column of bank instances to 0.
     *
     * @throws SystemException the system exception
     */
    public void updateAccumulatedUsage(ServicesTransactions servicetxn, ServiceOptions serviceOption) throws SystemException;


    /**
     * Updates the bank instances in the database or adds it if it does not yet exist.
     * Also notifies the appropriate model listeners.
     *
     * <p>
     * <strong>Important:</strong> Inspect BankInstancesLocalServiceImpl for overloaded
     * versions of the method. If provided, use these entry points to the API, as the
     * implementation logic may require the additional parameters defined there.
     * </p>
     *
     * @param bankInstances the bank instances
     * @return the bank instances that was updated
     */
    @Indexable(type = IndexableType.REINDEX)
    public BankInstances updateBankInstances(BankInstances bankInstances);


    @Deprecated
    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction) throws AlepoRollBackException, PortalException, SystemException;


    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction, Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException;


    /**
     * This method adjust the bank validity but not check the adjusted validity date with
     * current date.
     *
     * @param subscriberIndex the subscriber index
     * @param bankName the bank name
     * @param transactionType the transaction type
     * @param durationOption the duration Option
     * @param durationOption the duration Option
     * @return the bank instances
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public BankInstances updateBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws AlepoRollBackException, NoSuchBankTypesException, NoSuchOperationsEventException, NoSuchUserAccumulateDaysException,
            SystemException;
}