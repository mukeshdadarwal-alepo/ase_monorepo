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
package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.BankInstanceState;
import com.alepo.se.crm.subscriber.exception.NoSuchBankInstancesException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.BankInstancesLocalServiceBaseImpl;
import com.alepo.se.crm.subscriber.threadlocal.CanceledBankInstancesThreadLocal;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.search.ParseException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The implementation of the bank instances local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.BankInstancesLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see BankInstancesLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.BankInstances", service = AopService.class)
public class BankInstancesLocalServiceImpl extends BankInstancesLocalServiceBaseImpl
{

    /** The logger_. */
    private static final Log logger_ = LogFactoryUtil.getLog(BankInstancesLocalServiceImpl.class);
    /** The Bank category constant */
    private static final int WALLET_CATEGORY = 1;
    private static final int TIME_CATEGORY = 2;
    private static final int DATA_VOLUME_CATEGORY = 3;
    private static final int SMS_CATEGORY = 5;
    private static final int MMS_CATEGORY = 6;


    /**
     * Returns all banks of the subscriber. If there is an error, returns empty bank list.
     * 
     * @param subscriberIndex the subscriber index
     * @return List of complete banks of subscriber
     */
    public List<BankInstances> getAllBanksOfSubscriber(Long subscriberIndex)
    {
        try
        {
            return this.bankInstancesPersistence.findBySubscriberBanks(subscriberIndex.toString());
        }
        catch (SystemException e)
        {
        }
        return Collections.emptyList();
    }


    /**
     * Returns the active banks of the subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @return List of active banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException
    {
        return this.bankInstancesPersistence.findBySubscriberActiveBanks(subscriberIndex.toString(), new Date());
    }


    /**
     * Returns the expired banks of the subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @return List of expired banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException
    {
        return this.bankInstancesPersistence.findBySubscriberExpiredBanks(subscriberIndex.toString(), new Date());
    }


    /**
     * Returns the banks associated with identifier.
     * 
     * @param msisdn the identifier value
     * @return List of banks of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<BankInstances> getBanksByIdentifers(String subscriberIndex, String identifierKey, String identifierValue)
            throws PortalException, SystemException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                .getBySubscriberAndIdentifier(Long.parseLong(subscriberIndex), identifierKey, identifierValue);
        List<BankInstances> bankInstancesList = Collections.emptyList();
        if (subscriptionIdentifier != null)
        {
            bankInstancesList = getSubscriberBankBySubscriptionIdentifierIndex(String.valueOf(subscriberIndex),
                    subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        return bankInstancesList;
    }


    /**
     * Returns the subscriber bank object based on the bank type index. Returns null if no
     * bank exist with bank type index associated with the subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return subscriber Bank Object
     */
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex)
    {
        try
        {
            return this.bankInstancesPersistence.findBySubscriberBankOnBankTypeBase(subscriberIndex.toString(), bankTypeIndex);
        }
        catch (NoSuchBankInstancesException e)
        {
            return null;
        }
        catch (SystemException e)
        {
            return null;
        }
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
    public BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex, Long bankTypeIndex,
            long serviceTransactionIndex)
    {
        try
        {
            return this.bankInstancesPersistence.findByBankWithTypeAndServiceTransactionIndex(subscriberIndex.toString(), bankTypeIndex,
                    serviceTransactionIndex + "");
        }
        catch (NoSuchBankInstancesException | SystemException e)
        {
            return null;
        }
    }


    public List<BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex, long serviceTransactionIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        return this.bankInstancesPersistence.findByServiceTransactionIndex(subscriberIndex.toString(), serviceTransactionIndex + "",
                subscriptionIdentifierIndex);
    }


    /**
     * Returns the list of subscriber banks with negative balance. Returns null, if
     * subscriber bank balance is not negative.
     * 
     * @param subscriberIndex the subscriber index
     * @return the subscriber negative balance bank
     */
    public List<BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex)
    {
        List<BankInstances> negativeBankBalanceList = null;
        try
        {
            negativeBankBalanceList = this.bankInstancesPersistence.findBySubscriberBankofNagetiveBalance(subscriberIndex + "", 0d);
        }
        catch (SystemException e)
        {
        }
        return negativeBankBalanceList;
    }


    /**
     * Returns the calculated overage charge for the subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @return the overage charge
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public StringBuilder getOverageCharge(long subscriberIndex) throws SystemException, PortalException
    {
        List<BankInstances> negativeBankBalnce = this.bankInstancesPersistence.findBySubscriberBankofNagetiveBalance(subscriberIndex + "", 0d);
        StringBuilder overageCharge = new StringBuilder();
        if (negativeBankBalnce != null)
        {
            for (BankInstances bankInstances : negativeBankBalnce)
            {
                BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(bankInstances.getBankTypeIndex());
                if (bankTypes.getBankCategory() == 1)
                {
                    String endSeperator = "";
                    if (overageCharge.length() > 0)
                    {
                        endSeperator = ",";
                    }
                    overageCharge.append(endSeperator + bankTypes.getGlCodeForOverageUsage() + ":" + bankInstances.getBalance());
                }
            }
            logger_.debug("calaculate overage charge" + overageCharge);
        }
        else
        {
            logger_.info("no negtative balance wallate");
        }
        return overageCharge;
    }


    /**
     * Resets the accumulated usage column of bank instances to 0.
     * 
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     */
    public void updateAccumulatedUsage(long subscriberIndex) throws SystemException
    {
        List<BankInstances> bankInstances = getAllBanksOfSubscriber(subscriberIndex);
        if (bankInstances.size() != 0)
        {
            for (BankInstances bankInstance : bankInstances)
            {
                String assoicateService = bankInstance.getAssociatedServices();
                if (StringUtils.isNotBlank(assoicateService))
                {
                    bankInstance.setAccumulatedUsage(0d);
                    BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
                    logger_.debug("Update bankInstances : " + bankInstances);
                }
            }
        }
    }


    /**
     * Resets the accumulated usage column of bank instances to 0.
     * 
     * 
     * @throws SystemException the system exception
     */
    public void updateAccumulatedUsage(ServicesTransactions servicetxn, ServiceOptions serviceOption) throws SystemException
    {
        List<ServiceAllowance> serviceBanks = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceOption.getServiceOptionIndex());
        for (ServiceAllowance serviceBank : serviceBanks)
        {
            BankInstances bankInstance = getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String.valueOf(servicetxn.getUserIndex()),
                    serviceBank.getBankTypeIndex(), servicetxn.getSubscriptionIdentifierIndex());
            String assoicateService = bankInstance.getAssociatedServices();
            if (StringUtils.isNotBlank(assoicateService))
            {
                bankInstance.setAccumulatedUsage(0d);
                BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
                logger_.debug("Update bankInstances : " + bankInstance);
            }
        }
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
    public BankInstances getBankInstancesByBankTypeName(String bankName, long subscriberIndex) throws AlepoRollBackException, SystemException
    {
        BankInstances subscriberBank = null;
        BankTypes banktype = null;
        try
        {
            banktype = BankTypesLocalServiceUtil.getBankType(bankName);
        }
        catch (NoSuchBankTypesException nex)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVALID_BANK, bankName);
        }
        subscriberBank = getSubscriberBankByBankType(subscriberIndex, banktype.getBankTypeIndex());
        if (subscriberBank == null)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SUBSCRIBER_DO_NOT_HAVE_BANK, bankName);
        }
        return subscriberBank;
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
    public BankInstances getSubscriberBankByNameAndIndentifier(String bankName, long subscriberIndex, String identifierKey, String identifierValue)
            throws AlepoRollBackException, SystemException, NoSuchBankTypesException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getBySubscriberAndIdentifier(subscriberIndex,
                identifierKey, identifierValue);
        BankInstances bankInstances = null;
        if (subscriptionIdentifier != null)
        {
            BankTypes banktype = BankTypesLocalServiceUtil.getBankType(bankName);
            bankInstances = BankInstancesLocalServiceUtil.getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(
                    String.valueOf(subscriberIndex), banktype.getBankTypeIndex(), subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        return bankInstances;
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
    public BankInstances adjustBank(BankInstances subscriberBank, Long subscriberIndex, String transactionType, double transactionValue)
            throws SystemException, AlepoRollBackException, PortalException
    {
        if (transactionValue != 0f)
        {
            BankTypes banktype = BankTypesLocalServiceUtil.getBankTypes(subscriberBank.getBankTypeIndex());
            if (transactionType.equalsIgnoreCase("Debit"))
            {
                transactionValue = transactionValue * (-1);
            }
            double updatedBalance = 0.0;
            if (subscriberBank.getValidityDate().after(ContextHelperUtil.getContextDate())
                    || (banktype.isWalletBank() && "UBP".equalsIgnoreCase(banktype.getCreditLimitTokenLabel())))
            {
                updatedBalance = (new BigDecimal(subscriberBank.getBalance()).add(new BigDecimal(transactionValue))).doubleValue();
            }
            else
            {
                updatedBalance = (new BigDecimal(transactionValue)).doubleValue();
            }
            DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
            String operationComment = GetterUtil.getString(String.valueOf(ctx.getValue("operationComment")), "");
            subscriberBank.setBalance(updatedBalance);
            UserBankLogLocalServiceUtil.addUserBankLog(subscriberBank.getCrmSystemId(), transactionValue, subscriberBank.getBankTypeIndex(),
                    transactionType, operationComment);
            BankInstancesLocalServiceUtil.updateBankInstances(subscriberBank);
            return subscriberBank;
        }
        // in case of zero transaction value we allowing the bank refill to support extend
        // validity of subscriber
        return subscriberBank;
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
    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, NoSuchUserAccumulateDaysException, NoSuchBankTypesException,
            NoSuchOperationsEventException
    {
        return adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration, "", "");
    }


    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration,
            String serviceIdentifierName, String serviceIdentifierValue) throws SystemException, AlepoRollBackException,
            NoSuchUserAccumulateDaysException, NoSuchBankTypesException, NoSuchOperationsEventException
    {
        BankInstances existingBank = null;
        if (StringUtils.isEmpty(serviceIdentifierName) || StringUtils.isEmpty(serviceIdentifierValue))
        {
            existingBank = getBankInstancesByBankTypeName(bankName, subscriberIndex);
        }
        else
        {
            existingBank = getSubscriberBankByNameAndIndentifier(bankName, subscriberIndex, serviceIdentifierName, serviceIdentifierValue);
        }
        logger_.debug("bank name " + bankName + " for subscriber index  " + subscriberIndex + " validity " + duration + ":" + durationOption);
        Date validityDate = DateUtil.calculateValidityDate(existingBank.getValidityDate(), transactionType, durationOption, duration);
        logger_.debug("new validity " + validityDate);
        existingBank.setValidityDate(validityDate);
        UserAccumulateDaysLocalServiceUtil.logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration, bankName);
        return BankInstancesLocalServiceUtil.updateBankInstances(existingBank);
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
    public BankInstances updateBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, NoSuchUserAccumulateDaysException, NoSuchBankTypesException,
            NoSuchOperationsEventException
    {
        BankInstances bankInstanceObj = getBankInstancesByBankTypeName(bankName, subscriberIndex);
        Date calculatedDate = DateUtil.calculateDate(bankInstanceObj.getValidityDate(), transactionType, durationOption, duration);
        logger_.debug("Calculated validity date : " + calculatedDate);
        bankInstanceObj.setValidityDate(calculatedDate);
        logger_.debug(
                "Adjusted bank name " + bankName + " for subscriber index  " + subscriberIndex + " validity " + duration + " : " + durationOption);
        UserAccumulateDaysLocalServiceUtil.logSubscriberAccumulateDays(subscriberIndex, transactionType, durationOption, duration, bankName);
        return BankInstancesLocalServiceUtil.updateBankInstances(bankInstanceObj);
    }


    /**
     * Checks whether the bank type exists for a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param bankTypeIndex the bank type index
     * @return true, if is bank type exist
     */
    public boolean isBankNameExist(Long subscriberIndex, RefillBank refillBank)
            throws SystemException, AlepoRollBackException, NoSuchBankTypesException
    {
        BankInstances bankInstances = getSubscriberBankByNameAndIndentifier(refillBank.getBankName(), subscriberIndex,
                refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
        return bankInstances == null ? false : true;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#
     * allocatedSubscriberBank (com.alepo.product.ase.model.ServiceAllowance,
     * java.lang.Long, java.util.Date)
     */
    @Deprecated
    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex, Date serviceEndDate)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        return allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriber, serviceEndDate);
    }


    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Subscriber subscriber, Date serviceEndDate)
            throws SystemException, PortalException, AlepoRollBackException
    {
        // need to change this...
        ServicesTransactions transaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        long bankTypeIndex = serviceBank.getBankTypeIndex();
        BankInstances bankInstance = getSubscriberBankByBankType(subscriber.getSubscriberIndex(), bankTypeIndex, transaction);
        double currentBalance = 0d;
        if (bankInstance == null)
        {
            logger_.info("Subscriber don't have allowance with bank type index " + bankTypeIndex
                    + " so creating new allowance from service allowance index " + serviceBank.getServiceAllowanceIndex());
            bankInstance = addBankInstances(serviceBank, subscriber, serviceEndDate, transaction);
        }
        else
        {
            logger_.info("Subscriber have allowance with bank type index " + bankTypeIndex + " so update existing bank instance index "
                    + bankInstance.getBankInstanceIndex());
            currentBalance = bankInstance.getBalance();
            bankInstance = updateBankInstances(bankInstance, serviceBank, serviceEndDate, transaction, subscriber);
        }
        logger_.debug("Allocated bank object : " + bankInstance);
        return bankInstance.getBankInstanceIndex();
    }


    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, ServicesTransactions transaction)
            throws PortalException, SystemException
    {
        return getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, transaction.getSubscriptionIdentifierIndex());
    }


    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, long subscriptionIdentifierIndex)
            throws SystemException
    {
        SubscriptionIdentifier subscriptionIdentifier = null;
        try
        {
            subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getSubscriptionIdentifier(subscriptionIdentifierIndex);
        }
        catch (Exception e)
        {
            logger_.warn("SubscriptionIdentifier not found , will search bankInstance by subscriberIndex & bankTypeIndex");
        }
        BankInstances bankInstances = null;
        if (subscriptionIdentifier != null)
        {
            bankInstances = getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String.valueOf(subscriberIndex), bankTypeIndex,
                    subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        else
        {
            bankInstances = getSubscriberBankByBankType(subscriberIndex, bankTypeIndex);
        }
        return bankInstances;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#addBankInstances(
     * com.alepo .product.ase.model.ServiceAllowance, java.lang.Long, java.util.Date)
     */
    @Deprecated
    public BankInstances addBankInstances(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate, ServicesTransactions transaction)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        return addBankInstances(serviceBank, subscriber, serviceEndDate, transaction);
    }


    public BankInstances addBankInstances(ServiceAllowance serviceBank, Subscriber subscriber, Date serviceEndDate, ServicesTransactions transaction)
            throws SystemException, PortalException, AlepoRollBackException
    {
        logger_.info("creating new bank for subscriber " + subscriber.getSubscriberId() + " for bank  "
                + BankTypesLocalServiceUtil.getBankTypes(serviceBank.getBankTypeIndex()).getBankName());
        BankInstances bankInstances = createBankInstances(CounterLocalServiceUtil.increment(BankInstances.class.getName()));
        bankInstances.setBalance(0d);
        bankInstances.setCreditLimit((double) serviceBank.getCreditLimit());
        /*
         * Subscriptions sub =
         * SubscriptionsLocalServiceUtil.getSubscriptionsBySubscriberIndex(subscriber.
         * getSubscriberIndex()+""); if(sub != null)
         * bankInstances.setSubscriptionIndex(sub.getSubscriptionIndex());
         */
        DynamicQuery dynamicQuery = SubscriptionsLocalServiceUtil.dynamicQuery().setProjection(ProjectionFactoryUtil.property("subscriptionIndex"))
                .add(PropertyFactoryUtil.forName("subscriberId").eq(subscriber.getSubscriberIndex() + ""));
        List<Long> subscriptionIndex = (List) SubscriptionsLocalServiceUtil.dynamicQuery(dynamicQuery, 0, 1);
        if (!subscriptionIndex.isEmpty())
            bankInstances.setSubscriptionIndex(subscriptionIndex.get(0));
        bankInstances.setBankTypeIndex(serviceBank.getBankTypeIndex());
        bankInstances.setIsUnlimitedBank(serviceBank.getUnlimited());
        Date contextDateStamp = DelegateHandlerThreadLocal.getThreadObect().getContext().getDateStamp();
        if (contextDateStamp != null)
        {
            bankInstances.setStartDate(contextDateStamp);
        }
        // if service bank level validity is not zero
        if (serviceBank.getValidity() != 0)
        {
            setBankValidityForServiceBank(bankInstances, serviceBank);
        }
        else
        {
            bankInstances.setValidityDate(serviceEndDate);
        }
        bankInstances.setAssociatedServices(String.valueOf(transaction.getServiceTransactionIndex()));
        bankInstances.setSubscriptionIdentifierIndex(transaction.getSubscriptionIdentifierIndex());
        bankInstances.setCrmSystemId(String.valueOf(subscriber.getSubscriberIndex()));
        if (bankInstances.getIsUnlimitedBank() != 1)
        {
            bankInstances.setRecurringBalance((double) serviceBank.getCreditValue());
        }
        else
        {
            bankInstances.setRecurringBalance(0.00);
        }
        calculateBankBalance(bankInstances, serviceBank, serviceEndDate, subscriber.getBillingPolicyIndex());
        super.addBankInstances(bankInstances);
        BankInstances bankInstanceFromDB = getSubscriberBankWithBankTypeAndServiceTransactionIndex(subscriber.getSubscriberIndex(),
                serviceBank.getBankTypeIndex(), transaction.getServiceTransactionIndex());
        ServiceTransactionsBankMappingLocalServiceUtil.createServiceBankMapping(transaction.getServiceTransactionIndex(),
                bankInstanceFromDB.getBankInstanceIndex(), serviceBank.getBankTypeIndex());
        return bankInstanceFromDB;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#
     * updateBankInstances(com .alepo.product.ase.model.BankInstances,
     * com.alepo.product.ase.model.ServiceAllowance, java.util.Date)
     */
    @Deprecated
    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction) throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = transaction.fetchSubscriber();
        return updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction, subscriber);
    }


    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction, Subscriber subscriber) throws SystemException, PortalException, AlepoRollBackException
    {
        if (serviceBank.getIsUnlimited())
        {
            logger_.info("Service Allowence is Unlimited so we will update the bank instance with Unlimited bank.");
            bankInstances.setIsUnlimitedBank(1);
            bankInstances.setCreditLimit((double) serviceBank.getCreditLimit());
            bankInstances.setBalance(0d);
            logger_.debug("For Unlimited bank we set balance to ZERO and credit limit set as " + serviceBank.getCreditLimit());
        }
        else
        {
            logger_.info("Service Allowence is not unlimited bank.");
            bankInstances.setIsUnlimitedBank(0);
            bankInstances.setCreditLimit((double) serviceBank.getCreditLimit());
            logger_.debug("We set credit limit set as " + serviceBank.getCreditLimit());
        }
        calculateBankBalance(bankInstances, serviceBank, serviceEndDate, subscriber.getBillingPolicyIndex());
        if (serviceBank.getValidity() != 0)
        {
            setBankValidityForServiceBank(bankInstances, serviceBank);
        }
        else if (bankInstances.getValidityDate().before(serviceEndDate))
        {
            bankInstances.setValidityDate(serviceEndDate);
        }
        else if ("SwitchProduct".equalsIgnoreCase(ContextHelperUtil.getOpereationCode())
                && bankInstances.getValidityDate().compareTo(serviceEndDate) != 0)
        {
            bankInstances.setValidityDate(serviceEndDate);
        }
        ServiceTransactionsBankMappingLocalServiceUtil.createServiceBankMapping(transaction.getServiceTransactionIndex(),
                bankInstances.getBankInstanceIndex(), serviceBank.getBankTypeIndex());
        bankInstances.setAssociatedServices(String.valueOf(transaction.getServiceTransactionIndex()));
        return BankInstancesLocalServiceUtil.updateBankInstances(bankInstances);
    }


    /**
     * Sets the bank service validity.
     * 
     * @param bankInstances
     * @param serviceBank
     */
    private void setBankValidityForServiceBank(BankInstances bankInstances, ServiceAllowance serviceBank)
    {
        if (bankInstances != null)
        {
            Calendar cal = Calendar.getInstance();
            cal.setTime(new Date());
            cal.add(Calendar.SECOND, (int) serviceBank.getValidity());
            logger_.debug("calculated Date :" + cal.getTime());
            logger_.debug("bankInstances date:" + bankInstances.getValidityDate());
            DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
            if (ctx != null && bankInstances.getValidityDate() != null && ctx.containsKey("transferRolloverBank")
                    && String.valueOf(bankInstances.getBankTypeIndex()).equals(ctx.getStringValue("transferRolloverBank")))
            {
                if (cal.getTime().after(bankInstances.getValidityDate()))
                {
                    bankInstances.setValidityDate(cal.getTime());
                }
                ctx.setValue("transferRolloverBank", "");
            }
            else
            {
                bankInstances.setValidityDate(cal.getTime());
            }
        }
    }


    /**
     * Calculates the bank balance.
     * 
     * @param bankInstance the bank instance
     * @param serviceBank the service bank
     * @param serviceEndDate the service end date
     * @param subscriberIndex the subscriber index
     * @return the double
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    private void calculateBankBalance(BankInstances bankInstance, ServiceAllowance serviceBank, Date serviceEndDate, long billingPolicyIndex)
            throws SystemException, PortalException
    {
        double proratedBalance = 0.0d;
        double prorateCoefficient = 1d;
        if (bankInstance.getIsUnlimitedBank() == 1)
        {
            logger_.info("Bank is unlimited");
            return;
        }
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        logger_.info(ctx.getValue("transferRolloverBank") + ":::" + bankInstance.getBankTypeIndex());
        if (ctx != null && ctx.containsKey("transferRolloverBank")
                && String.valueOf(bankInstance.getBankTypeIndex()).equals(ctx.getStringValue("transferRolloverBank")))
        {
            prorateCoefficient = 1d;
        }
        else
        {
            prorateCoefficient = getProrateCoefficient(serviceEndDate, billingPolicyIndex, serviceBank.getServiceOptionIndex());
        }
        int bankCategory = BankTypesLocalServiceUtil.getBankCategory(serviceBank.getBankTypeIndex());
        // Allow decimal bank balance only if bank category is wallet
        if (bankCategory == WALLET_CATEGORY)
        {
            proratedBalance = serviceBank.getCreditValue() * prorateCoefficient;
        }
        else
        {
            proratedBalance = (double) Math.round(serviceBank.getCreditValue() * prorateCoefficient);
        }
        logger_.debug("Prorated allowance balance :" + proratedBalance + " for bank type index :" + serviceBank.getBankTypeIndex());
        // SER-9911:Previous Cycle left Rollover bank values ( Rollover bank are expired
        // as per rollover policy ) added in next cycle Rollover Bank
        // bankInstance.setBalance(bankInstance.getBalance() + proratedBalance);
        if (!bankInstance.getValidityDate().after(new Date()) && ctx != null && ctx.containsKey("transferRolloverBank")
                && String.valueOf(bankInstance.getBankTypeIndex()).equals(ctx.getStringValue("transferRolloverBank")))
        {
            logger_.debug("Bank is Expired.so data can't be Accumulated in case of rollover");
            bankInstance.setBalance(proratedBalance);
        }
        else
        {
            logger_.debug("Bank is Active.so data can be Accumulated/Rollovered");
            bankInstance.setBalance(bankInstance.getBalance() + proratedBalance);
        }
    }


    /**
     * Sets the bank validity date.
     * 
     * @param serviceTransactionIndex the service transaction index
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public void setBankInstancesEndDate(long serviceTransactionIndex, Date serviceEndDate) throws SystemException, PortalException
    {
        List<Long> bankInstanceIndices = ServiceTransactionsBankMappingLocalServiceUtil.getBankInstanceIndices(serviceTransactionIndex);
        if (!bankInstanceIndices.isEmpty())
        {
            for (Long bankInstanceIndex : bankInstanceIndices)
            {
                BankInstances serviceBank = BankInstancesLocalServiceUtil.getBankInstances(bankInstanceIndex);
                serviceBank.setValidityDate(serviceEndDate);
                BankInstancesLocalServiceUtil.updateBankInstances(serviceBank);
            }
        }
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
    public Double getRollOveredBanks(BankInstances bankInstance, long serviceOptionIndex) throws SystemException, PortalException
    {
        ServiceAllowance serviceBank = ServiceAllowanceLocalServiceUtil.getServiceBank(bankInstance.getBankTypeIndex(), serviceOptionIndex);
        logger_.debug("ServiceAllowance to rollover : " + serviceBank.toString());
        double rollOveredBalance = 0;
        String rollOverValue = serviceBank.getRollOverRule();
        if (rollOverValue != null)
        {
            String rollOverArray[] = rollOverValue.split("\\[");
            rollOverValue = rollOverArray[1];
            rollOverArray = rollOverValue.split("\\]");
            rollOverValue = rollOverArray[0];
            logger_.info("rollOverValue configured for serviceAllowance [" + rollOverValue);
            ServiceOptionType optionType = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceBank.getServiceOptionIndex())
                    .getServiceOptionType();
            if (optionType == ServiceOptionType.AUTORENEW)
            {
                if (rollOverValue.equalsIgnoreCase("0"))// None
                {
                    rollOveredBalance = 0;
                }
                else if (rollOverValue.equalsIgnoreCase("All"))
                {
                    rollOveredBalance = bankInstance.getBalance();
                }
                else
                {
                    if (Double.parseDouble(rollOverValue) > bankInstance.getBalance())
                    {
                        rollOveredBalance = bankInstance.getBalance();
                    }
                    else
                    {
                        rollOveredBalance = Double.parseDouble(rollOverValue);
                    }
                }
                return rollOveredBalance;
            }
            else
            {
                logger_.info("Skiping rollOver calculation as service option is not an auto renewed one the serviceOption type: " + optionType);
                return rollOveredBalance;
            }
        }
        return rollOveredBalance;
    }


    /**
     * Returns the prorated balance if service option type is set as auto renewed.
     * 
     * @param serviceEndDate the service end date
     * @param subscriberIndex the subscriber index
     * @param serviceOptionIndex the service option index
     * @return the proreated balance or no prorated balance if service option is not
     *         AUTORENEW type
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    private Double getProrateCoefficient(Date serviceEndDate, long billingPolicyIndex, long serviceOptionIndex)
            throws SystemException, PortalException
    {
        ServiceOptionType optionType = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex).getServiceOptionType();
        if (optionType == ServiceOptionType.AUTORENEW)
        {
            return getProrateCoefficient(billingPolicyIndex, serviceEndDate, serviceOptionIndex);
        }
        else
        {
            logger_.info(
                    "Skiping prorated cofficient calculation as service option is not an auto renewed one the serviceOption type: " + optionType);
            return 1d;
        }
    }


    public double getProrateCoefficient(long billingPolicyIndex, Date servicEndDate, long serviceOptionIndex) throws PortalException, SystemException
    {
        double proratedCofficent = 1;
        BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(billingPolicyIndex);
        // CSUP-3453 ,SER-8867 : If the subcriber is added after billing date of the
        // current month then period length calculation is wrong
        // we have not handled multicycle billing case
        double totalDuration = billingPolicy.getBillingPolicyDuration(); // getTotalServiceCycleDays(servicEndDate);
        String operationCode = ContextHelperUtil.getOpereationCode();
        if (PipelineOperationsConstants.RENEWSUBSCRIBERSERVICE.equalsIgnoreCase(operationCode))
        {
            return proratedCofficent;
        }
        if (billingPolicy.isIsPrepaid() || ((PipelineOperationsConstants.ADDSUBSCRIBER.equalsIgnoreCase(operationCode)
                || PipelineOperationsConstants.APPROVESUBSCRIBER.equalsIgnoreCase(operationCode)
                || PipelineOperationsConstants.STARTONFIRSTCONNECT.equalsIgnoreCase(operationCode)) && billingPolicy.getBillOnAnniversary()))
        {
            return proratedCofficent;
        }
        if (!billingPolicy.isProrateFirstPeriod())
        {
            return proratedCofficent;
        }
        if (totalDuration == 0)
        {
            return proratedCofficent;
        }
        else
        {
            logger_.debug("totalDuration " + totalDuration);
            int serviceStartDay = new Date().getDate();
            logger_.debug("service start date " + serviceStartDay);
            int serviceEndDay = servicEndDate.getDate();
            logger_.debug("service end date " + serviceEndDay);
            double differOfDays = DateUtil.daysBetween(new Date(), servicEndDate);
            logger_.debug("differ Of Days " + differOfDays);
            if (differOfDays == 0)
            {
                return proratedCofficent;
            }
            else if (differOfDays < 0)
            {
                proratedCofficent = (double) ((-1 * differOfDays) / totalDuration);
            }
            else if (differOfDays <= totalDuration)
            {
                proratedCofficent = (double) ((differOfDays) / totalDuration);
            }
            else
            {
                proratedCofficent = (double) ((totalDuration - differOfDays) / totalDuration);
            }
            logger_.info("proratedCofficent " + proratedCofficent);
            if (proratedCofficent == 0d)
            {
                return 1;
            }
            return proratedCofficent;
        }
    }


    private double getTotalServiceCycleDays(Date servicEndDate)
    {
        long totalDays = 0;
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        //
        totalDays = DateUtil.daysBetween(cal.getTime(), servicEndDate);
        return totalDays;
    }


    public void cancelBank(ServiceTransactionsBankMapping mappingObj) throws SystemException, PortalException
    {
        if (mappingObj != null)
        {
            DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
            Long bankInstanceIndex = mappingObj.getBankInstanceIndex();
            // TODO In case of Wallet Bank BankCategory=1 special handling will
            // be
            // required.
            BankInstances bankInstance = getBankInstances(bankInstanceIndex);
            boolean bankWithOnseActive = ServiceTransactionsBankMappingLocalServiceUtil
                    .isBankAssociateWithOneService(bankInstance.getBankInstanceIndex());
            Map<Long, Boolean> bankWithOneActiveServiceMap = null;
            if (context.getValue("bankWithOneActiveServiceMap") == null)
            {
                bankWithOneActiveServiceMap = new HashMap<>();
            }
            else
            {
                bankWithOneActiveServiceMap = (Map<Long, Boolean>) context.getValue("bankWithOneActiveServiceMap");
            }
            boolean isBankToBeCarried = bankInstance.isMainWallet() ? true : !bankWithOnseActive;
            bankWithOneActiveServiceMap.put(bankInstance.getBankTypeIndex(), isBankToBeCarried);
            CanceledBankInstancesThreadLocal.addBankInstancesItem(bankInstance, GetterUtil.getLong(bankInstance.getCrmSystemId()));
            logger_.debug("BankInstance in cancel bank : " + bankInstance);
            logger_.debug("BankInstance cancel flags bankWithOnseActive:" + bankWithOnseActive + " isMainWallet : " + !bankInstance.isMainWallet());
            bankInstance.setBalance(0D);
            bankInstance.setValidityDate(new Date());
            logger_.debug("Cancelling bank : " + bankInstance.getBankTypeIndex());
            if (bankInstance.getCreditLimit() > 0)
            {
                ServicesTransactions transaction = ServicesTransactionsLocalServiceUtil
                        .getServicesTransactions(mappingObj.getServiceTransactionIndex());
                ServiceAllowance allowances = ServiceAllowanceLocalServiceUtil.getServiceBank(bankInstance.getBankTypeIndex(),
                        (long) transaction.getServiceOptionIndex());
                logger_.debug("Resetting credit limit  : " + bankInstance.getBankTypeIndex());
                if (allowances != null && allowances.getCreditLimit() > 0)
                {
                    bankInstance.setCreditLimit(bankInstance.getCreditLimit() - allowances.getCreditLimit());
                }
            }
            BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
            logger_.debug("After cancelling bank instance : " + bankInstance);
            context.setValue("bankWithOneActiveServiceMap", bankWithOneActiveServiceMap);
        }
    }


    /**
     * Expires the bank and sets the wallet bank balance to zero if negative.
     * 
     * @param serviceAllowance the service allowance
     * @param subscriberIndex the subscriber index
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     */
    public void expireBank(ServiceAllowance serviceAllowance, ServicesTransactions servicesTransactions) throws SystemException, PortalException
    {
        long bankTypeIndex = serviceAllowance.getBankTypeIndex();
        boolean wallateBank = BankTypesLocalServiceUtil.getBankTypes(bankTypeIndex).isWalletBank();
        BankInstances bankInstance = getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(
                String.valueOf(servicesTransactions.getUserIndex()), bankTypeIndex, servicesTransactions.getSubscriptionIdentifierIndex());
        if (bankInstance != null)
        {
            if (wallateBank && bankInstance.getBalance() < 0d)
            {
                logger_.info("setting wallet bank balance to 0 as it is in negative " + bankInstance.getBalance());
                bankInstance.setBalance(0D);
            }
            logger_.info("(Batch billing expire for Non cyclic user)Re-setting accumulate usage to 0, previous usage value is "
                    + bankInstance.getAccumulatedUsage());
            bankInstance.setAccumulatedUsage(0D);
            // SER-7422: Previous Service Instance Expiration Expires Banks associated
            // with Active Service
            // logger_.info("setting all bank validity to context date " +
            // ContextHelperUtil.getContextDate());
            // bankInstance.setValidityDate(new Date());
            BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#getWalletBalance(
     * java.lang .Long)
     */
    public double getWalletBalance(Long subscriberIndex)
    {
        double walletBalance = 0;
        try
        {
            String crmSystemId = String.valueOf(subscriberIndex);
            Date validityDate = new Date();
            List<BankTypes> bankTypesList = BankTypesLocalServiceUtil.findByBankTypesByCategory(1);
            for (BankTypes bankTypes : bankTypesList)
            {
                List<BankInstances> findByNegativeWalletBalance = bankInstancesPersistence.findByWalletBalance(crmSystemId, validityDate,
                        bankTypes.getBankTypeIndex());
                for (BankInstances bankInstances : findByNegativeWalletBalance)
                {
                    walletBalance += bankInstances.getBalance();
                }
            }
        }
        catch (Exception e)
        {
            logger_.error("Failed to get wallet balance of subscriber" + e);
        }
        return walletBalance;
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#transferBanks(com
     * .alepo .product.ase.model.BankInstances, com.alepo.product.ase.model.BankInstances,
     * float)
     */
    public void transferBanks(BankInstances sourceInstance, BankInstances destinationInstance, float valueToTransfer, String comments)
            throws AlepoRollBackException, SystemException, NoSuchOperationsEventException
    {
        if (sourceInstance.getState() != BankInstanceState.ACTIVE || destinationInstance.getState() != BankInstanceState.ACTIVE)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_NOT_A_VALID_BANK_TO_TRANSFER);
        }
        if (sourceInstance.getIsUnlimitedBank() == 1 || destinationInstance.getIsUnlimitedBank() == 1)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_UNLIMITED_BANKS_CANNOT_BE_TRANSFERED);
        }
        if (BigDecimal.valueOf(sourceInstance.getBalance() + sourceInstance.getCreditLimit()).compareTo(BigDecimal.valueOf(valueToTransfer)) > -1)
        {
            StringBuilder remark = new StringBuilder();
            // source bank instance
            UserBankLogLocalServiceUtil.addUserBankLog(sourceInstance.getCrmSystemId(), sourceInstance.getBalance(),
                    sourceInstance.getBankTypeIndex(), "credit");
            remark.append("Debit [");
            remark.append(BigDecimal.valueOf(sourceInstance.getBalance()).toPlainString());
            double updatedBalanceDebit = (BigDecimal.valueOf(sourceInstance.getBalance()).subtract(BigDecimal.valueOf(valueToTransfer)))
                    .doubleValue();
            sourceInstance.setBalance(updatedBalanceDebit);
            remark.append("-");
            remark.append(BigDecimal.valueOf(sourceInstance.getBalance()).toPlainString());
            remark.append("] ");
            BankInstancesLocalServiceUtil.updateBankInstances(sourceInstance);
            UserBankLogLocalServiceUtil.addUserBankLog(sourceInstance.getCrmSystemId(), sourceInstance.getBalance(),
                    sourceInstance.getBankTypeIndex(), "debit");
            // destination bank instance
            UserBankLogLocalServiceUtil.addUserBankLog(destinationInstance.getCrmSystemId(), destinationInstance.getBalance(),
                    destinationInstance.getBankTypeIndex(), "credit");
            remark.append("Credit [");
            remark.append(BigDecimal.valueOf(destinationInstance.getBalance()).toPlainString());
            double updatedBalanceCredit = (BigDecimal.valueOf(destinationInstance.getBalance()).add(BigDecimal.valueOf(valueToTransfer)))
                    .doubleValue();
            destinationInstance.setBalance(updatedBalanceCredit);
            remark.append("-");
            remark.append(BigDecimal.valueOf(destinationInstance.getBalance()).toPlainString());
            remark.append("]");
            BankInstancesLocalServiceUtil.updateBankInstances(destinationInstance);
            UserBankLogLocalServiceUtil.addUserBankLog(destinationInstance.getCrmSystemId(), destinationInstance.getBalance(),
                    destinationInstance.getBankTypeIndex(), "credit");
            CreditTransferHistoryLocalServiceUtil.createTransferHistory(GetterUtil.getLong(sourceInstance.getCrmSystemId()),
                    GetterUtil.getLong(destinationInstance.getCrmSystemId()), sourceInstance.getBankTypeIndex(),
                    BigDecimal.valueOf(valueToTransfer).doubleValue(), remark.toString(), comments);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_CREDIT_SHARING_INSUFFICIENT_BALANCE,
                    BigDecimal.valueOf(valueToTransfer).toPlainString());
        }
    }


    /**
     * Refills the subscriber's existing bank.
     */
    public BankInstances refillExistingBank(long subscriberIndex, RefillBank refillBank, BankInstances existingBank)
            throws SystemException, PortalException, AlepoRollBackException
    {
        if (StringUtils.isNotEmpty(refillBank.getFeatures()))
        {
            existingBank.setFeatures(refillBank.getFeatures());
        }
        refillBalance(refillBank, existingBank, subscriberIndex);
        refillValidity(refillBank, existingBank, subscriberIndex);
        refillCreditLimt(refillBank, existingBank, subscriberIndex);
        BankInstancesLocalServiceUtil.updateBankInstances(existingBank);
        return existingBank;
    }


    /**
     * Refills the subscriber's bank credit limit.
     * 
     * @param refillBank
     * @param existingBank
     * @param subscriberIndex
     * @throws SystemException
     */
    private void refillCreditLimt(RefillBank refillBank, BankInstances existingBank, long subscriberIndex) throws SystemException, PortalException
    {
        if (refillBank.getCreditLimit() != 0d)
        {
            double existingCreditLimit = existingBank.getCreditLimit();
            double calculateCreditlimt = 0.0;
            BankTypes banktype = BankTypesLocalServiceUtil.getBankTypes(existingBank.getBankTypeIndex());
            if (existingBank.getValidityDate().after(ContextHelperUtil.getContextDate())
                    || (banktype.isWalletBank() && "UBP".equalsIgnoreCase(banktype.getCreditLimitTokenLabel())))
            {
                calculateCreditlimt = existingCreditLimit + refillBank.getCreditLimit();
            }
            else
            {
                calculateCreditlimt = refillBank.getCreditLimit();
            }
            logger_.info("calculate credit limit " + calculateCreditlimt + "old creditLimit " + existingCreditLimit + " new one "
                    + refillBank.getCreditLimit());
            existingBank.setCreditLimit(calculateCreditlimt);
        }
    }


    /**
     * Refills the subscriber's bank validity.
     * 
     * @param refillBank
     * @param servicesTransactions
     * @param subscriberIndex
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws PortalException
     */
    private void refillValidity(RefillBank refillBank, BankInstances bankToRefill, long subscriberIndex)
            throws SystemException, AlepoRollBackException, PortalException
    {
        Date calculateValidity = null;
        if (refillBank.getValidity() != 0)
        {
            logger_.info("is bank expire or active ::" + bankToRefill.getState());
            if (bankToRefill.getState() == BankInstanceState.EXPIRED)
            {
                calculateValidity = DateUtil.calculateValidityDate(ContextHelperUtil.getContextDate(), "Credit", refillBank.getValidityUnit(),
                        String.valueOf(refillBank.getValidity()));
            }
            else
            {
                logger_.info("is maxValidity parameter define ::" + refillBank.isMaxValidity());
                if (refillBank.isMaxValidity())
                {
                    calculateValidity = DateUtil.calculateValidityDate(ContextHelperUtil.getContextDate(), "Credit", refillBank.getValidityUnit(),
                            String.valueOf(refillBank.getValidity()));
                }
                else
                {
                    calculateValidity = DateUtil.calculateValidityDate(bankToRefill.getValidityDate(), "Credit", refillBank.getValidityUnit(),
                            String.valueOf(refillBank.getValidity()));
                }
            }
        }
        else if (refillBank.getFixedValidityDate() != null)
        {
            calculateValidity = refillBank.getFixedValidityDate();
        }
        if (calculateValidity != null && calculateValidity.after(bankToRefill.getValidityDate()))
        {
            bankToRefill.setValidityDate(calculateValidity);
        }
        else
        {
            logger_.info("calculate validity " + calculateValidity + "is less then existing validity " + bankToRefill.getValidityDate());
        }
    }


    /**
     * Refills the subscriber's bank balance.
     * 
     * @param refillBank
     * @param existingBank
     * @param subscriberIndex
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws PortalException
     */
    private void refillBalance(RefillBank refillBank, BankInstances existingBank, long subscriberIndex)
            throws SystemException, AlepoRollBackException, PortalException
    {
        if (!existingBank.isMainWallet())
        {
            existingBank.setBalance(0D);
        }
        if (existingBank.getIsUnlimitedBank() == 0)
        {
            adjustBank(existingBank, subscriberIndex, "credit", refillBank.getBalance());
        }
        else
        {
            logger_.debug("existing bank is unlimieted " + refillBank.getBankName() + "no balance update");
        }
    }


    /**
     * Creates a new bank for subscriber from refill.
     */
    public BankInstances createNewBankFromRefill(long subscriberIndex, RefillBank refillBank)
            throws SystemException, PortalException, AlepoRollBackException
    {
        logger_.info("Initiating new bank creation from refill for subscriber: " + subscriberIndex);
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getBySubscriberAndIdentifier(subscriberIndex,
                refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
        if (subscriptionIdentifier == null)
        {
            logger_.error("Failed to retrieve subscription identifier for subscriber: " + subscriberIndex);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAILED_TO_GET_IDENTIFIER,
                    refillBank.getServiceIdentifierName() + ":" + refillBank.getServiceIdentifierValue());
        }
        Long bankTypeIndex = BankTypesLocalServiceUtil.getBankType(refillBank.getBankName()).getBankTypeIndex();
        logger_.debug("Retrieved bank type index: " + bankTypeIndex + " for bank: " + refillBank.getBankName());
        long nextBankInstanceIndex = 0L;
        DynamicQuery maxIndexQuery = BankInstancesLocalServiceUtil.dynamicQuery().setProjection(ProjectionFactoryUtil.max("bankInstanceIndex"));
        maxIndexQuery.setLimit(0, 1);
        List<Number> maxIndexResult = BankInstancesLocalServiceUtil.dynamicQuery(maxIndexQuery);
        if (!maxIndexResult.isEmpty() && maxIndexResult.get(0) != null)
        {
            nextBankInstanceIndex = maxIndexResult.get(0).longValue() + 1;
        }
        else
        {
            nextBankInstanceIndex = 1L;
            logger_.debug("No existing bank instances found. Starting with index: " + nextBankInstanceIndex);
        }
        BankInstances newBankInstance = createAndPopulateBankInstance(nextBankInstanceIndex, refillBank, bankTypeIndex, subscriptionIdentifier);
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        String operationComment = GetterUtil.getString(String.valueOf(ctx.getValue("operationComment")), "");
        UserBankLogLocalServiceUtil.addUserBankLog(refillBank.getCrmSystemId(), refillBank.getBalance(), bankTypeIndex, "credit", operationComment);
        logger_.info("New bank instance created successfully with index: " + nextBankInstanceIndex);
        return newBankInstance;
    }


    private BankInstances createAndPopulateBankInstance(long nextBankInstanceIndex, RefillBank refillBank, Long bankTypeIndex,
            SubscriptionIdentifier subscriptionIdentifier) throws SystemException, AlepoRollBackException
    {
        logger_.debug("Populating new bank instance with index: " + nextBankInstanceIndex);
        BankInstances newBankInstance = createBankInstances(nextBankInstanceIndex);
        newBankInstance.setIsUnlimitedBank(refillBank.getIsUnlimited());
        newBankInstance.setBalance(refillBank.getBalance());
        newBankInstance.setCreditLimit(refillBank.getCreditLimit());
        newBankInstance.setCrmSystemId(refillBank.getCrmSystemId());
        newBankInstance.setSubscriptionIndex(getBanksSubscriptionIndex(refillBank));
        newBankInstance.setBankTypeIndex(bankTypeIndex);
        newBankInstance.setSubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
        if (StringUtils.isNotEmpty(refillBank.getFeatures()))
        {
            newBankInstance.setFeatures(refillBank.getFeatures());
            logger_.debug("Features set for bank instance: " + nextBankInstanceIndex);
        }
        if (refillBank.getFixedStartDate() != null)
        {
            logger_.debug("Setting start date for bank instance: " + nextBankInstanceIndex + ", Date: " + refillBank.getFixedStartDate());
            newBankInstance.setStartDate(refillBank.getFixedStartDate());
        }
        if (refillBank.getFixedValidityDate() != null)
        {
            newBankInstance.setValidityDate(refillBank.getFixedValidityDate());
            logger_.debug("Fixed validity date set for bank instance: " + nextBankInstanceIndex);
        }
        else if (refillBank.getValidity() != 0)
        {
            Date validityDate = DateUtil.calculateValidityDate(ContextHelperUtil.getContextDate(), "credit", refillBank.getValidityUnit(),
                    String.valueOf(refillBank.getValidity()));
            logger_.debug("Calculated validity date for bank instance: " + nextBankInstanceIndex + ", Date: " + validityDate);
            newBankInstance.setValidityDate(validityDate);
        }
        else
        {
            logger_.error("Cannot create new bank without validity for bank: " + refillBank.getBankName());
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_CAN_NOT_CREAT_NEW_BANK_WITHOUT_VALIDITY, refillBank.getBankName());
        }
        logger_.info("New bank instance populated and ready to be added, index: " + nextBankInstanceIndex);
        return BankInstancesLocalServiceUtil.addBankInstances(newBankInstance);
    }


    // Debits the balance from wallet bank.
    public void debitWalletBalance(Subscriber subscriber, double charge) throws PortalException, SystemException, AlepoRollBackException
    {
        List<BankInstances> banks = subscriber.fetchWalletBanks();
        BankInstances bankInstance = null;
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        double remainingBalance = charge;
        if (!banks.isEmpty())
        {
            boolean isDebited = false;
            for (BankInstances bank : banks)
            {
                if (remainingBalance > 0)
                {
                    double wallateBankBalance = bank.getBalance() + bank.getCreditLimit() + (bank.getCreditLine() == null ? 0 : bank.getCreditLine());
                    if (wallateBankBalance >= remainingBalance)
                    {
                        bank.setBalance(bank.getBalance() - remainingBalance);
                        BankInstancesLocalServiceUtil.updateBankInstances(bank);
                        UserBankLogLocalServiceUtil.addBankLog(bank.getCrmSystemId(), remainingBalance, bank.getBankTypeIndex(), "debit");
                        isDebited = true;
                        remainingBalance = 0;
                    }
                    else
                    {
                        remainingBalance = remainingBalance - bank.getBalance();
                        bank.setBalance(0D);
                        BankInstancesLocalServiceUtil.updateBankInstances(bank);
                        UserBankLogLocalServiceUtil.addBankLog(bank.getCrmSystemId(), remainingBalance, bank.getBankTypeIndex(), "debit");
                        logger_.info("Updated remaining balance is : " + remainingBalance);
                    }
                    bankInstance = bank;
                }
            }
            if (!isDebited || remainingBalance > 0)
            {
                logger_.info("Full charge is not debited and remaining amount is : " + remainingBalance);
                if (ctx != null && ctx.getOperationCode().equalsIgnoreCase("debitBalance"))
                {
                    bankInstance.setBalance(bankInstance.getBalance() - remainingBalance);
                    BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
                    UserBankLogLocalServiceUtil.addBankLog(bankInstance.getCrmSystemId(), remainingBalance, bankInstance.getBankTypeIndex(), "debit");
                    logger_.debug(
                            "Deduct from main wallet for debitBalance operation in case subscriber doesn't have sufficient balance. Remaining amount : "
                                    + remainingBalance);
                }
                else
                {
                    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DO_NOT_HAVE_SUFFICIENT_BALANCE,
                            String.valueOf(remainingBalance));
                }
            }
        }
        else
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_DO_NOT_HAVE_SUFFICIENT_BALANCE, String.valueOf(charge));
        }
    }


    /**
     * Sets the subscriber bank balance to zero.
     */
    public void setBalanceToZero(List<Long> BankInstanceIndes) throws SystemException, PortalException
    {
        for (long bankIndex : BankInstanceIndes)
        {
            BankInstances bank = getBankInstances(bankIndex);
            if (!bank.isMainWallet() || (bank.getBalance() < 0))
            {
                bank.setBalance(0d);
                BankInstancesLocalServiceUtil.updateBankInstances(bank);
            }
        }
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
    public Date getMaxEndDateOfSubscriberBank(long serviceTransactionIndex, Date adjustValidity) throws SystemException, PortalException
    {
        Date endDate = adjustValidity;
        List<Long> mappedTransactionBankIndex = ServiceTransactionsBankMappingLocalServiceUtil.getBankInstanceIndices(serviceTransactionIndex);
        for (Long index : mappedTransactionBankIndex)
        {
            BankInstances associsatedBank = getBankInstances(index);
            if (associsatedBank.getValidityDate().after(endDate))
            {
                endDate = associsatedBank.getValidityDate();
            }
        }
        return endDate;
    }


    // Maps the bank instance for sharing between the parent and child account.
    public void mapBankInstanceIndexes(long subscriptionIndex, long serviceTransactionIndex) throws PortalException, SystemException
    {
        ServicesTransactions servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        List<BankInstances> bankInstancesList = getSubscriberBankWithServiceTransactionIndex(servicesTransactions.getUserIndex(),
                servicesTransactions.getServiceTransactionIndex(), servicesTransactions.getSubscriptionIdentifierIndex());
        logger_.info("*******servicesTransactions.getUserIndex()*****" + servicesTransactions.getUserIndex()
                + " *****servicesTransactions.getServiceTransactionIndex()**" + servicesTransactions.getServiceTransactionIndex()
                + "***servicesTransactions.getSubscriptionIdentifierIndex()***" + servicesTransactions.getSubscriptionIdentifierIndex());
        for (BankInstances instance : bankInstancesList)
        {
            if (subscriptionIndex != Math.abs(instance.getSubscriptionIndex()))
            {
                BankTypes type = BankTypesLocalServiceUtil.getBankTypes(instance.getBankTypeIndex());
                if (type.getIsSharedBank())
                {
                    instance.setSubscriptionIndex(-subscriptionIndex);
                }
                else
                {
                    instance.setSubscriptionIndex(subscriptionIndex);
                }
                BankInstancesLocalServiceUtil.updateBankInstances(instance);
            }
        }
    }


    public List<BankInstances> fetchSubscriberAllBankUsingIndetifier(String identifierKey, String identifierValue, long subscriberIndex)
            throws SystemException, AlepoRollBackException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getBySubscriberAndIdentifier(subscriberIndex,
                identifierKey, identifierValue);
        List<BankInstances> bankInstanceList = Collections.emptyList();
        if (subscriptionIdentifier != null)
        {
            bankInstanceList = getSubscriberBankBySubscriptionIdentifierIndex(String.valueOf(subscriberIndex),
                    subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        return bankInstanceList;
    }


    /**
     * Posts the credit line in the subscriber's account.
     * 
     * @param bankInstance
     * @param creditLine
     * @return
     * @throws SystemException
     */
    public BankInstances postCreditLine(BankInstances bankInstance, double creditLine) throws SystemException
    {
        double oldCreditLine = bankInstance.getCreditLine() == null ? 0 : bankInstance.getCreditLine();
        double newcreditLine = creditLine + oldCreditLine;
        logger_.info("calculate creditLine " + newcreditLine + "passed creditLine " + creditLine + " old creditLine " + oldCreditLine);
        bankInstance.setCreditLine(newcreditLine);
        return BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
    }


    public BankInstances resetCreditLine(long bankInstanceIndex, double creditLine) throws SystemException, PortalException
    {
        BankInstances subscriberBank = getBankInstances(bankInstanceIndex);
        double oldCreditLine = subscriberBank.getCreditLine();
        double newcreditLine = oldCreditLine - creditLine;
        if (newcreditLine < 0)
        {
            logger_.info("new credit line is less then zero so setting it do zero :" + newcreditLine);
            newcreditLine = 0;
        }
        logger_.info("calculate creditLine " + newcreditLine + "passed creditLine " + creditLine + " old creditLine " + oldCreditLine);
        subscriberBank.setCreditLine(newcreditLine);
        return BankInstancesLocalServiceUtil.updateBankInstances(subscriberBank);
    }


    public boolean isSubscriberBankExist(Long subscriberIndex, RefillBank refilBank) throws SystemException
    {
        String identifierKey = refilBank.getServiceIdentifierName().toUpperCase();
        String identifierValue = refilBank.getServiceIdentifierValue();
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.getBySubscriberAndIdentifier(subscriberIndex,
                identifierKey, identifierValue);
        List<BankInstances> bankInstanceList = Collections.emptyList();
        if (subscriptionIdentifier != null)
        {
            bankInstanceList = getSubscriberBankBySubscriptionIdentifierIndex(String.valueOf(subscriberIndex),
                    subscriptionIdentifier.getSubscriptionIdentifierIndex());
        }
        return bankInstanceList.isEmpty() ? false : true;
    }


    public List<BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return bankInstancesPersistence.findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex);
    }


    public List<BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return bankInstancesPersistence.findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, new Date());
    }


    public BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        try
        {
            return bankInstancesPersistence.findByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex,
                    subscriptionIdentifierIndex);
        }
        catch (NoSuchBankInstancesException e)
        {
            return null;
        }
    }


    public BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        List<BankInstances> bankInstancesList = bankInstancesPersistence.findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId,
                bankTypeIndex, subscriptionIdentifierIndex, new Date());
        return bankInstancesList.get(0);
    }


    // fetches SubscriptionIndex based on service Identifier
    public Long getBanksSubscriptionIndex(RefillBank refillBank) throws SystemException, AlepoRollBackException
    {
        if (refillBank.getSubscriptionIndex() == 0)
        {
            Subscriptions sub = SubscriptionsLocalServiceUtil.fetchSubscriptionUsingServiceIdentifier(refillBank.getServiceIdentifierName(),
                    refillBank.getServiceIdentifierValue());
            return sub.getSubscriptionIndex();
        }
        return refillBank.getSubscriptionIndex();
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#
     * allocatedSubscriberBank (com.alepo.product.ase.model.ServiceAllowance,
     * java.lang.Long, java.util.Date)
     */
    public long allocateSubscriberBankForMigration(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex,
            Date serviceEndDate) throws SystemException, PortalException, AlepoRollBackException
    {
        // need to change this...
        ServicesTransactions transaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        long bankTypeIndex = serviceBank.getBankTypeIndex();
        BankInstances bankInstance = getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, transaction);
        double currentBalance = 0d;
        if (bankInstance == null)
        {
            bankInstance = addBankInstancesForMigration(serviceBank, subscriberIndex, serviceEndDate, transaction);
        }
        else
        {
            currentBalance = bankInstance.getBalance();
            // Subscriber to be replaced with proper object
            bankInstance = updateBankInstances(bankInstance, serviceBank, serviceEndDate, transaction, null);
        }
        return bankInstance.getBankInstanceIndex();
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.BankInstancesLocalService#addBankInstances(
     * com.alepo .product.ase.model.ServiceAllowance, java.lang.Long, java.util.Date)
     */
    public BankInstances addBankInstancesForMigration(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate,
            ServicesTransactions transaction) throws SystemException, PortalException, AlepoRollBackException
    {
        logger_.info("creating new bank for subscriber " + subscriberIndex + " for bank  "
                + BankTypesLocalServiceUtil.getBankTypes(serviceBank.getBankTypeIndex()).getBankName());
        BankInstances bankInstances = createBankInstances(CounterLocalServiceUtil.increment(BankInstances.class.getName()));
        bankInstances.setBalance(0d);
        bankInstances.setCreditLimit((double) serviceBank.getCreditLimit());
        bankInstances.setBankTypeIndex(serviceBank.getBankTypeIndex());
        bankInstances.setIsUnlimitedBank(serviceBank.getUnlimited());
        Date contextDateStamp = DelegateHandlerThreadLocal.getThreadObect().getContext().getDateStamp();
        if (contextDateStamp != null)
        {
            bankInstances.setStartDate(contextDateStamp);
        }
        // if service bank level validity is not zero
        if (serviceBank.getValidity() != 0)
        {
            setBankValidityForServiceBank(bankInstances, serviceBank);
        }
        else
        {
            bankInstances.setValidityDate(serviceEndDate);
        }
        bankInstances.setAssociatedServices(String.valueOf(transaction.getServiceTransactionIndex()));
        bankInstances.setSubscriptionIdentifierIndex(transaction.getSubscriptionIdentifierIndex());
        bankInstances.setCrmSystemId(String.valueOf(subscriberIndex));
        if (bankInstances.getIsUnlimitedBank() != 1)
        {
            bankInstances.setRecurringBalance((double) serviceBank.getCreditValue());
        }
        else
        {
            bankInstances.setRecurringBalance(0.00);
        }
        calculateBankBalance(bankInstances, serviceBank, serviceEndDate, subscriberIndex);
        super.addBankInstances(bankInstances);
        BankInstances bankInstanceFromDB = getSubscriberBankWithBankTypeAndServiceTransactionIndex(subscriberIndex, serviceBank.getBankTypeIndex(),
                transaction.getServiceTransactionIndex());
        ServiceTransactionsBankMappingLocalServiceUtil.createServiceBankMappingForMigration(transaction.getServiceTransactionIndex(),
                bankInstanceFromDB.getBankInstanceIndex(), serviceBank.getBankTypeIndex());
        return bankInstanceFromDB;
    }
}