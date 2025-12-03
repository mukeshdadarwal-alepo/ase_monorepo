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

import com.liferay.portal.kernel.service.ServiceWrapper;


/**
 * Provides a wrapper for {@link BankInstancesLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesLocalService
 * @generated
 */
public class BankInstancesLocalServiceWrapper implements BankInstancesLocalService, ServiceWrapper<BankInstancesLocalService>
{

    public BankInstancesLocalServiceWrapper(BankInstancesLocalService bankInstancesLocalService)
    {
        _bankInstancesLocalService = bankInstancesLocalService;
    }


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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances)
    {
        return _bankInstancesLocalService.addBankInstances(bankInstances);
    }


    @Deprecated
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstances(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            Long subscriberIndex, java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.addBankInstances(serviceBank, subscriberIndex, serviceEndDate, transaction);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstances(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.addBankInstances(serviceBank, subscriber, serviceEndDate, transaction);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances addBankInstancesForMigration(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank,
            Long subscriberIndex, java.util.Date serviceEndDate, com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.addBankInstancesForMigration(serviceBank, subscriberIndex, serviceEndDate, transaction);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances adjustBank(com.alepo.se.crm.subscriber.model.BankInstances subscriberBank,
            Long subscriberIndex, String transactionType, double transactionValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.adjustBank(subscriberBank, subscriberIndex, transactionType, transactionValue);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType,
            String durationOption, String duration) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType,
            String durationOption, String duration, String serviceIdentifierName, String serviceIdentifierValue)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration,
                serviceIdentifierName, serviceIdentifierValue);
    }


    @Deprecated
    @Override
    public long allocateSubscriberBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex,
            java.util.Date serviceEndDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriberIndex, serviceEndDate);
    }


    @Override
    public long allocateSubscriberBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            com.alepo.se.crm.subscriber.model.Subscriber subscriber, java.util.Date serviceEndDate)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriber, serviceEndDate);
    }


    @Override
    public long allocateSubscriberBankForMigration(com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, long serviceTransactionIndex,
            Long subscriberIndex, java.util.Date serviceEndDate) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.allocateSubscriberBankForMigration(serviceBank, serviceTransactionIndex, subscriberIndex, serviceEndDate);
    }


    @Override
    public void cancelBank(com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping mappingObj)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.cancelBank(mappingObj);
    }


    /**
     * Creates a new bank instances with the primary key. Does not add the bank instances
     * to the database.
     *
     * @param bankInstanceIndex the primary key for the new bank instances
     * @return the new bank instances
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances createBankInstances(long bankInstanceIndex)
    {
        return _bankInstancesLocalService.createBankInstances(bankInstanceIndex);
    }


    /**
     * Creates a new bank for subscriber from refill.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances createNewBankFromRefill(long subscriberIndex,
            com.alepo.se.crm.subscriber.pojo.RefillBank refillBank) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.createNewBankFromRefill(subscriberIndex, refillBank);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.createPersistedModel(primaryKeyObj);
    }


    @Override
    public void debitWalletBalance(com.alepo.se.crm.subscriber.model.Subscriber subscriber, double charge)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.debitWalletBalance(subscriber, charge);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances deleteBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances)
    {
        return _bankInstancesLocalService.deleteBankInstances(bankInstances);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances deleteBankInstances(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.deleteBankInstances(bankInstanceIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(com.liferay.portal.kernel.model.PersistedModel persistedModel)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.deletePersistedModel(persistedModel);
    }


    @Override
    public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery)
    {
        return _bankInstancesLocalService.dslQuery(dslQuery);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery()
    {
        return _bankInstancesLocalService.dynamicQuery();
    }


    /**
     * Performs a dynamic query on the database and returns the matching rows.
     *
     * @param dynamicQuery the dynamic query
     * @return the matching rows
     */
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _bankInstancesLocalService.dynamicQuery(dynamicQuery);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end)
    {
        return _bankInstancesLocalService.dynamicQuery(dynamicQuery, start, end);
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
    @Override
    public <T> java.util.List<T> dynamicQuery(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start, int end,
            com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator)
    {
        return _bankInstancesLocalService.dynamicQuery(dynamicQuery, start, end, orderByComparator);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery)
    {
        return _bankInstancesLocalService.dynamicQueryCount(dynamicQuery);
    }


    /**
     * Returns the number of rows matching the dynamic query.
     *
     * @param dynamicQuery the dynamic query
     * @param projection the projection to apply to the query
     * @return the number of rows matching the dynamic query
     */
    @Override
    public long dynamicQueryCount(com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
            com.liferay.portal.kernel.dao.orm.Projection projection)
    {
        return _bankInstancesLocalService.dynamicQueryCount(dynamicQuery, projection);
    }


    /**
     * Expires the bank and sets the wallet bank balance to zero if negative.
     *
     * @param serviceAllowance the service allowance
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Override
    public void expireBank(com.alepo.se.crm.pc.model.ServiceAllowance serviceAllowance,
            com.alepo.se.crm.subscriber.model.ServicesTransactions servicesTransactions)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.expireBank(serviceAllowance, servicesTransactions);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances fetchBankInstances(long bankInstanceIndex)
    {
        return _bankInstancesLocalService.fetchBankInstances(bankInstanceIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> fetchSubscriberAllBankUsingIndetifier(String identifierKey,
            String identifierValue, long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.fetchSubscriberAllBankUsingIndetifier(identifierKey, identifierValue, subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery getActionableDynamicQuery()
    {
        return _bankInstancesLocalService.getActionableDynamicQuery();
    }


    /**
     * Returns the active banks of the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return List of active banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getActiveBanksOfSubscriber(subscriberIndex);
    }


    /**
     * Returns all banks of the subscriber. If there is an error, returns empty bank list.
     *
     * @param subscriberIndex the subscriber index
     * @return List of complete banks of subscriber
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getAllBanksOfSubscriber(Long subscriberIndex)
    {
        return _bankInstancesLocalService.getAllBanksOfSubscriber(subscriberIndex);
    }


    /**
     * Returns the bank instances with the primary key.
     *
     * @param bankInstanceIndex the primary key of the bank instances
     * @return the bank instances
     * @throws PortalException if a bank instances with the primary key could not be found
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getBankInstances(long bankInstanceIndex)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.getBankInstances(bankInstanceIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getBankInstancesByBankTypeName(String bankName, long subscriberIndex)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getBankInstancesByBankTypeName(bankName, subscriberIndex);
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
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getBankInstanceses(int start, int end)
    {
        return _bankInstancesLocalService.getBankInstanceses(start, end);
    }


    /**
     * Returns the number of bank instanceses.
     *
     * @return the number of bank instanceses
     */
    @Override
    public int getBankInstancesesCount()
    {
        return _bankInstancesLocalService.getBankInstancesesCount();
    }


    /**
     * Returns the banks associated with identifier.
     *
     * @param msisdn the identifier value
     * @return List of banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getBanksByIdentifers(String subscriberIndex, String identifierKey,
            String identifierValue) throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getBanksByIdentifers(subscriberIndex, identifierKey, identifierValue);
    }


    @Override
    public Long getBanksSubscriptionIndex(com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getBanksSubscriptionIndex(refillBank);
    }


    /**
     * Returns the expired banks of the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return List of expired banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getExpireBanksOfSubscriber(subscriberIndex);
    }


    @Override
    public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery getIndexableActionableDynamicQuery()
    {
        return _bankInstancesLocalService.getIndexableActionableDynamicQuery();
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
    @Override
    public java.util.Date getMaxEndDateOfSubscriberBank(long serviceTransactionIndex, java.util.Date adjustValidity)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getMaxEndDateOfSubscriberBank(serviceTransactionIndex, adjustValidity);
    }


    /**
     * Returns the OSGi service identifier.
     *
     * @return the OSGi service identifier
     */
    @Override
    public String getOSGiServiceIdentifier()
    {
        return _bankInstancesLocalService.getOSGiServiceIdentifier();
    }


    /**
     * Returns the calculated overage charge for the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @return the overage charge
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Override
    public StringBuilder getOverageCharge(long subscriberIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getOverageCharge(subscriberIndex);
    }


    /**
     * @throws PortalException
     */
    @Override
    public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(java.io.Serializable primaryKeyObj)
            throws com.liferay.portal.kernel.exception.PortalException
    {
        return _bankInstancesLocalService.getPersistedModel(primaryKeyObj);
    }


    @Override
    public double getProrateCoefficient(long billingPolicyIndex, java.util.Date servicEndDate, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getProrateCoefficient(billingPolicyIndex, servicEndDate, serviceOptionIndex);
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
    @Override
    public Double getRollOveredBanks(com.alepo.se.crm.subscriber.model.BankInstances bankInstance, long serviceOptionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getRollOveredBanks(bankInstance, serviceOptionIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberActiveBankBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberActiveBankBySubscriptionIdentifierIndex(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex);
    }


    /**
     * Returns the subscriber bank object based on the bank type index. Returns null if no
     * bank exist with bank type index associated with the subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return subscriber Bank Object
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex)
    {
        return _bankInstancesLocalService.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, subscriptionIdentifierIndex);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, transaction);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId,
            long bankTypeIndex, long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex,
                subscriptionIdentifierIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankByNameAndIndentifier(String bankName, long subscriberIndex,
            String identifierKey, String identifierValue) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankByNameAndIndentifier(bankName, subscriberIndex, identifierKey, identifierValue);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId,
            long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex,
            Long bankTypeIndex, long serviceTransactionIndex)
    {
        return _bankInstancesLocalService.getSubscriberBankWithBankTypeAndServiceTransactionIndex(subscriberIndex, bankTypeIndex,
                serviceTransactionIndex);
    }


    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex,
            long serviceTransactionIndex, long subscriptionIdentifierIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.getSubscriberBankWithServiceTransactionIndex(subscriberIndex, serviceTransactionIndex,
                subscriptionIdentifierIndex);
    }


    /**
     * Returns the list of subscriber banks with negative balance. Returns null, if
     * subscriber bank balance is not negative.
     *
     * @param subscriberIndex the subscriber index
     * @return the subscriber negative balance bank
     */
    @Override
    public java.util.List<com.alepo.se.crm.subscriber.model.BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex)
    {
        return _bankInstancesLocalService.getSubscriberNegativeBalanceBank(subscriberIndex);
    }


    @Override
    public double getWalletBalance(Long subscriberIndex)
    {
        return _bankInstancesLocalService.getWalletBalance(subscriberIndex);
    }


    /**
     * Checks whether the bank type exists for a subscriber.
     *
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return true, if is bank type exist
     */
    @Override
    public boolean isBankNameExist(Long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refillBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.alepo.se.crm.rc.exception.NoSuchBankTypesException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.isBankNameExist(subscriberIndex, refillBank);
    }


    @Override
    public boolean isSubscriberBankExist(Long subscriberIndex, com.alepo.se.crm.subscriber.pojo.RefillBank refilBank)
            throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.isSubscriberBankExist(subscriberIndex, refilBank);
    }


    @Override
    public void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.mapBankInstanceIndexes(subscriptionIndex, serviceTransactionIndex);
    }


    /**
     * Posts the credit line in the subscriber's account.
     *
     * @param bankInstance
     * @param creditLine
     * @return
     * @throws SystemException
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances postCreditLine(com.alepo.se.crm.subscriber.model.BankInstances bankInstance,
            double creditLine) throws com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.postCreditLine(bankInstance, creditLine);
    }


    /**
     * Refills the subscriber's existing bank.
     */
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances refillExistingBank(long subscriberIndex,
            com.alepo.se.crm.subscriber.pojo.RefillBank refillBank, com.alepo.se.crm.subscriber.model.BankInstances existingBank)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.refillExistingBank(subscriberIndex, refillBank, existingBank);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances resetCreditLine(long bankInstanceIndex, double creditLine)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.resetCreditLine(bankInstanceIndex, creditLine);
    }


    /**
     * Sets the subscriber bank balance to zero.
     */
    @Override
    public void setBalanceToZero(java.util.List<Long> BankInstanceIndes)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.setBalanceToZero(BankInstanceIndes);
    }


    /**
     * Sets the bank validity date.
     *
     * @param serviceTransactionIndex the service transaction index
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    @Override
    public void setBankInstancesEndDate(long serviceTransactionIndex, java.util.Date serviceEndDate)
            throws com.liferay.portal.kernel.exception.PortalException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.setBankInstancesEndDate(serviceTransactionIndex, serviceEndDate);
    }


    @Override
    public void transferBanks(com.alepo.se.crm.subscriber.model.BankInstances sourceInstance,
            com.alepo.se.crm.subscriber.model.BankInstances destinationInstance, float valueToTransfer, String comments)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.transferBanks(sourceInstance, destinationInstance, valueToTransfer, comments);
    }


    /**
     * Resets the accumulated usage column of bank instances to 0.
     *
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     */
    @Override
    public void updateAccumulatedUsage(long subscriberIndex) throws com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.updateAccumulatedUsage(subscriberIndex);
    }


    /**
     * Resets the accumulated usage column of bank instances to 0.
     *
     * @throws SystemException the system exception
     */
    @Override
    public void updateAccumulatedUsage(com.alepo.se.crm.subscriber.model.ServicesTransactions servicetxn,
            com.alepo.se.crm.pc.model.ServiceOptions serviceOption) throws com.liferay.portal.kernel.exception.SystemException
    {
        _bankInstancesLocalService.updateAccumulatedUsage(servicetxn, serviceOption);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances)
    {
        return _bankInstancesLocalService.updateBankInstances(bankInstances);
    }


    @Deprecated
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances,
            com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction);
    }


    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankInstances(com.alepo.se.crm.subscriber.model.BankInstances bankInstances,
            com.alepo.se.crm.pc.model.ServiceAllowance serviceBank, java.util.Date serviceEndDate,
            com.alepo.se.crm.subscriber.model.ServicesTransactions transaction, com.alepo.se.crm.subscriber.model.Subscriber subscriber)
            throws com.alepo.se.administrator.custom.exception.AlepoRollBackException, com.liferay.portal.kernel.exception.PortalException,
            com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction, subscriber);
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
    @Override
    public com.alepo.se.crm.subscriber.model.BankInstances updateBankValidity(long subscriberIndex, String bankName, String transactionType,
            String durationOption, String duration) throws com.alepo.se.administrator.custom.exception.AlepoRollBackException,
            com.alepo.se.administrator.exception.NoSuchOperationsEventException, com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException,
            com.alepo.se.crm.rc.exception.NoSuchBankTypesException, com.liferay.portal.kernel.exception.SystemException
    {
        return _bankInstancesLocalService.updateBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    @Override
    public BankInstancesLocalService getWrappedService()
    {
        return _bankInstancesLocalService;
    }


    @Override
    public void setWrappedService(BankInstancesLocalService bankInstancesLocalService)
    {
        _bankInstancesLocalService = bankInstancesLocalService;
    }

    private BankInstancesLocalService _bankInstancesLocalService;
}