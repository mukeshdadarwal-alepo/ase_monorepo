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

import com.alepo.se.crm.subscriber.model.BankInstances;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;


/**
 * Provides the local service utility for BankInstances. This utility wraps
 * <code>com.alepo.se.crm.subscriber.service.impl.BankInstancesLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running on the
 * local server. Methods of this service will not have security checks based on the
 * propagated JAAS credentials because this service can only be accessed from within the
 * same VM.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesLocalService
 * @generated
 */
public class BankInstancesLocalServiceUtil
{

    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never modify this class directly. Add custom service methods to
     * <code>com.alepo.se.crm.subscriber.service.impl.BankInstancesLocalServiceImpl</code>
     * and rerun ServiceBuilder to regenerate this class.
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
    public static BankInstances addBankInstances(BankInstances bankInstances)
    {
        return getService().addBankInstances(bankInstances);
    }


    @Deprecated
    public static BankInstances addBankInstances(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, Long subscriberIndex,
            java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().addBankInstances(serviceBank, subscriberIndex, serviceEndDate, transaction);
    }


    public static BankInstances addBankInstances(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().addBankInstances(serviceBank, subscriber, serviceEndDate, transaction);
    }


    public static BankInstances addBankInstancesForMigration(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, Long subscriberIndex,
            java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().addBankInstancesForMigration(serviceBank, subscriberIndex, serviceEndDate, transaction);
    }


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
    public static BankInstances adjustBank(BankInstances subscriberBank, Long subscriberIndex, String transactionType, double transactionValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().adjustBank(subscriberBank, subscriberIndex, transactionType, transactionValue);
    }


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
    public static BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption,
            String duration) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, SystemException
    {
        return getService().adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    public static BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption,
            String duration, String serviceIdentifierName, String serviceIdentifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, SystemException
    {
        return getService().adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration, serviceIdentifierName,
                serviceIdentifierValue);
    }


    @Deprecated
    public static long allocateSubscriberBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            Long subscriberIndex, java.util.Date serviceEndDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriberIndex, serviceEndDate);
    }


    public static long allocateSubscriberBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date serviceEndDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriber, serviceEndDate);
    }


    public static long allocateSubscriberBankForMigration(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            Long subscriberIndex, java.util.Date serviceEndDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().allocateSubscriberBankForMigration(serviceBank, serviceTransactionIndex, subscriberIndex, serviceEndDate);
    }


    public static void cancelBank(com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping mappingObj) throws PortalException, SystemException
    {
        getService().cancelBank(mappingObj);
    }


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    public static BankInstances createBankInstances(long bankInstanceIndex)
    {
        return getService().createBankInstances(bankInstanceIndex);
    }


    /**
     * Creates a new bank for subscriber from refill.
     */
    public static BankInstances createNewBankFromRefill(long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().createNewBankFromRefill(subscriberIndex, refillBank);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel createPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().createPersistedModel(primaryKeyObj);
    }


    public static void debitWalletBalance(com.alepo.se.crm.subscriber.model.Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        getService().debitWalletBalance(subscriber, charge);
    }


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
    public static BankInstances deleteBankInstances(BankInstances bankInstances)
    {
        return getService().deleteBankInstances(bankInstances);
    }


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
    public static BankInstances deleteBankInstances(long bankInstanceIndex) throws PortalException
    {
        return getService().deleteBankInstances(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel deletePersistedModel(PersistedModel persistedModel) throws PortalException
    {
        return getService().deletePersistedModel(persistedModel);
    }


    public static <T> T dslQuery(DSLQuery dslQuery)
    {
        return getService().dslQuery(dslQuery);
    }


    public static DynamicQuery dynamicQuery()
    {
        return getService().dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQuery(dynamicQuery);
    }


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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end)
    {
        return getService().dynamicQuery(dynamicQuery, start, end);
    }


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
    public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery, int start, int end, OrderByComparator<T> orderByComparator)
    {
        return getService().dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery)
    {
        return getService().dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    public static long dynamicQueryCount(DynamicQuery dynamicQuery, com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return getService().dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Expires the bank and sets the wallet bank balance to zero if negative.
     *
     * @param serviceAllowance the service allowance
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static void expireBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions) throws PortalException, SystemException
    {
        getService().expireBank(serviceAllowance, servicesTransactions);
    }


    public static BankInstances fetchBankInstances(long bankInstanceIndex)
    {
        return getService().fetchBankInstances(bankInstanceIndex);
    }


    public static List<BankInstances> fetchSubscriberAllBankUsingIndetifier(String identifierKey, String identifierValue, long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().fetchSubscriberAllBankUsingIndetifier(identifierKey, identifierValue, subscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return getService().getActionableDynamicQuery();
    }


    /**
     * Returns the active banks of the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return List of active banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static List<BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException
    {
        return getService().getActiveBanksOfSubscriber(subscriberIndex);
    }


    /**
     * Returns all banks of the subscriber. If there is an error, returns empty bank list.
     *
     * @param subscriberIndex the subscriber index
     * @return List of complete banks of subscriber
     */
    public static List<BankInstances> getAllBanksOfSubscriber(Long subscriberIndex)
    {
        return getService().getAllBanksOfSubscriber(subscriberIndex);
    }


    /**
     * Returns the bank instances with the primary key.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    public static BankInstances getBankInstances(long bankInstanceIndex) throws PortalException
    {
        return getService().getBankInstances(bankInstanceIndex);
    }


    /**
     * Returns the subscriber bank instance based on bank type name.
     *
     * @param bankName the bank name
     * @param subscriberIndex the subscriber index
     * @return the bank instances by bank type name
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public static BankInstances getBankInstancesByBankTypeName(String bankName, long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getBankInstancesByBankTypeName(bankName, subscriberIndex);
    }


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
    public static List<BankInstances> getBankInstanceses(int start, int end)
    {
        return getService().getBankInstanceses(start, end);
    }


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    public static int getBankInstancesesCount()
    {
        return getService().getBankInstancesesCount();
    }


    /**
     * Returns the banks associated with identifier.
     *
     * @param msisdn the identifier value
     * @return List of banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static List<BankInstances> getBanksByIdentifers(String subscriberIndex, String identifierKey, String identifierValue)
            throws PortalException, SystemException
    {
        return getService().getBanksByIdentifers(subscriberIndex, identifierKey, identifierValue);
    }


    public static Long getBanksSubscriptionIndex(com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, SystemException
    {
        return getService().getBanksSubscriptionIndex(refillBank);
    }


    /**
     * Returns the expired banks of the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return List of expired banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public static List<BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException
    {
        return getService().getExpireBanksOfSubscriber(subscriberIndex);
    }


    public static com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return getService().getIndexableActionableDynamicQuery();
    }


    /**
     * Returns the maximum end date for all the banks of a subscriber.
     *
     * @param subscriberIndex
     * @param currentDate
     * @return max validity date
     * @throws SystemException
     * @throws ParseException
     */
    public static java.util.Date getMaxEndDateOfSubscriberBank(long serviceTransactionIndex, java.util.Date adjustValidity)
            throws PortalException, SystemException
    {
        return getService().getMaxEndDateOfSubscriberBank(serviceTransactionIndex, adjustValidity);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    public static String getOSGiServiceIdentifier()
    {
        return getService().getOSGiServiceIdentifier();
    }


    /**
     * Returns the calculated overage charge for the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return the overage charge
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static StringBuilder getOverageCharge(long subscriberIndex) throws PortalException, SystemException
    {
        return getService().getOverageCharge(subscriberIndex);
    }


    /**
     * @throws PortalException
     */
    public static PersistedModel getPersistedModel(Serializable primaryKeyObj) throws PortalException
    {
        return getService().getPersistedModel(primaryKeyObj);
    }


    public static double getProrateCoefficient(long billingPolicyIndex, java.util.Date servicEndDate, long serviceOptionIndex)
            throws PortalException, SystemException
    {
        return getService().getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
    }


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
    public static Double getRollOveredBanks(BankInstances bankInstance, long serviceOptionIndex) throws PortalException, SystemException
    {
        return getService().getRollOveredBanks(bankInstance, serviceOptionIndex);
    }


    public static List<BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return getService().getSubscriberActiveBankBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    public static BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        return getService().getSubscriberActiveBankBySubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns the subscriber bank object based on the bank type index. Returns null if no
     * bank exist with bank type index associated with the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return subscriber Bank Object
     */
    public static BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex)
    {
        return getService().getSubscriberBankByBankType(subscriberIndex, bankTypeIndex);
    }


    public static BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return getService().getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, subscriptionIdentifierIndex);
    }


    public static BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction) throws PortalException, SystemException
    {
        return getService().getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, transaction);
    }


    public static BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        return getService().getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns the subscriber bank based on bank type name and identifier.
     *
     * @param bankName the bank name
     * @param subscriberIndex the subscriber index
     * @return the bank instances by bank type name
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     */
    public static BankInstances getSubscriberBankByNameAndIndentifier(String bankName, long subscriberIndex, String identifierKey,
            String identifierValue) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, SystemException
    {
        return getService().getSubscriberBankByNameAndIndentifier(bankName, subscriberIndex, identifierKey, identifierValue);
    }


    public static List<BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return getService().getSubscriberBankBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    /**
     * Returns the subscriber bank object based on the bank type index and service
     * transaction index. Returns null if no bank exist with bank type index associated
     * with the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return subscriber Bank Object
     */
    public static BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex, Long bankTypeIndex,
            long serviceTransactionIndex)
    {
        return getService().getSubscriberBankWithBankTypeAndServiceTransactionIndex(subscriberIndex, bankTypeIndex, serviceTransactionIndex);
    }


    public static List<BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex, long serviceTransactionIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        return getService().getSubscriberBankWithServiceTransactionIndex(subscriberIndex, serviceTransactionIndex, subscriptionIdentifierIndex);
    }


    /**
     * Returns the list of subscriber banks with negative balance. Returns null, if
     * subscriber bank balance is not negative.
     *
     * @param subscriberIndex the subscriber index
     * @return the subscriber negative balance bank
     */
    public static List<BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex)
    {
        return getService().getSubscriberNegativeBalanceBank(subscriberIndex);
    }


    public static double getWalletBalance(Long subscriberIndex)
    {
        return getService().getWalletBalance(subscriberIndex);
    }


    /**
     * Checks whether the bank type exists for a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return true, if is bank type exist
     */
    public static boolean isBankNameExist(Long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.alepo.se.crm.rc.exception.NoSuchBankTypesException,
            SystemException
    {
        return getService().isBankNameExist(subscriberIndex, refillBank);
    }


    public static boolean isSubscriberBankExist(Long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refilBank) throws SystemException
    {
        return getService().isSubscriberBankExist(subscriberIndex, refilBank);
    }


    public static void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex) throws PortalException, SystemException
    {
        getService().mapBankInstanceIndexes(subscriptionIndex, serviceTransactionIndex);
    }


    /**
     * Posts the credit line in the subscriber's account.
     *
     * @param bankInstance
     * @param creditLine
     * @return
     * @throws SystemException
     */
    public static BankInstances postCreditLine(BankInstances bankInstance, double creditLine) throws SystemException
    {
        return getService().postCreditLine(bankInstance, creditLine);
    }


    /**
     * Refills the subscriber's existing bank.
     */
    public static BankInstances refillExistingBank(long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refillBank,
            BankInstances existingBank) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().refillExistingBank(subscriberIndex, refillBank, existingBank);
    }


    public static BankInstances resetCreditLine(long bankInstanceIndex, double creditLine) throws PortalException, SystemException
    {
        return getService().resetCreditLine(bankInstanceIndex, creditLine);
    }


    /**
     * Sets the subscriber bank balance to zero.
     */
    public static void setBalanceToZero(List<Long> BankInstanceIndes) throws PortalException, SystemException
    {
        getService().setBalanceToZero(BankInstanceIndes);
    }


    /**
     * Sets the bank validity date.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public static void setBankInstancesEndDate(long serviceTransactionIndex, java.util.Date serviceEndDate) throws PortalException, SystemException
    {
        getService().setBankInstancesEndDate(serviceTransactionIndex, serviceEndDate);
    }


    public static void transferBanks(BankInstances sourceInstance, BankInstances destinationInstance, float valueToTransfer, String comments)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, SystemException
    {
        getService().transferBanks(sourceInstance, destinationInstance, valueToTransfer, comments);
    }


    /**
     * Resets the accumulated usage column of bank instances to 0.
     *
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     */
    public static void updateAccumulatedUsage(long subscriberIndex) throws SystemException
    {
        getService().updateAccumulatedUsage(subscriberIndex);
    }


    /**
     * Resets the accumulated usage column of bank instances to 0.
     *
     * @throws SystemException the system exception
     */
    public static void updateAccumulatedUsage(com.alepo.se.crm.subscriber.model.ServicesTransactions servicetxn,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption) throws SystemException
    {
        getService().updateAccumulatedUsage(servicetxn, serviceOption);
    }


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
    public static BankInstances updateBankInstances(BankInstances bankInstances)
    {
        return getService().updateBankInstances(bankInstances);
    }


    @Deprecated
    public static BankInstances updateBankInstances(BankInstances bankInstances, com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction);
    }


    public static BankInstances updateBankInstances(BankInstances bankInstances, com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, PortalException, SystemException
    {
        return getService().updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction, subscriber);
    }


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
    public static BankInstances updateBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption,
            String duration) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, SystemException
    {
        return getService().updateBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    public static BankInstancesLocalService getService()
    {
        return _service;
    }

    private static volatile BankInstancesLocalService _service;
}