package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.billing.exception.NoSuchUserAccumulateDaysException;
import com.alepo.se.crm.billing.service.UserAccumulateDaysLocalServiceUtil;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.RolloverPolicies;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.RolloverPoliciesLocalServiceUtil;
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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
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
 * Provides local service implementation for managing bank instances. This class handles
 * the business logic for CRUD operations on BankInstances entities, interfacing with the
 * persistence layer to perform database transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.BankInstances", service = AopService.class)
public class BankInstancesLocalServiceImpl extends BankInstancesLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.BankInstancesLocalService</code> via
     * injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil</code>.
     */

    private static final Log logger_ = LogFactoryUtil.getLog(BankInstancesLocalServiceImpl.class);
    private static final int WALLET_CATEGORY = 1;
    private static final int TIME_CATEGORY = 2;
    private static final int DATA_VOLUME_CATEGORY = 3;
    private static final int SMS_CATEGORY = 5;
    private static final int MMS_CATEGORY = 6;


    /**
     * Retrieves all BankInstances associated with a given subscriber, regardless of
     * status. This method provides a comprehensive list of all bank instances tied to a
     * subscriber, which can be used for auditing or comprehensive account review
     * purposes.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A complete list of BankInstances for the subscriber.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getAllBanksOfSubscriber(Long subscriberIndex)
    {
        try
        {
            return this.bankInstancesPersistence.findBySubscriberBanks(subscriberIndex.toString(), CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
        }
        return Collections.emptyList();
    }


    /**
     * Retrieves a list of active BankInstances for a subscriber. This method is used to
     * obtain all current and operational bank instances associated with a subscriber,
     * excluding any that are expired or inactive.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of active BankInstances for the subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error during retrieval.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getActiveBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException
    {
        return this.bankInstancesPersistence.findBySubscriberActiveBanks(subscriberIndex.toString(), new Date(), CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of BankInstances for a subscriber that are set to expire. This
     * method is used to manage and monitor bank accounts or financial instruments that
     * have an expiry date, ensuring timely updates or renewals.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of expiring BankInstances for the specified subscriber.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If there is a system-level error during retrieval.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getExpireBanksOfSubscriber(Long subscriberIndex) throws PortalException, SystemException
    {
        return this.bankInstancesPersistence.findBySubscriberExpiredBanks(subscriberIndex.toString(), new Date(), CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of BankInstances for a subscriber based on a pair of identifiers.
     * This method allows for the retrieval of bank instances by matching against
     * custom-defined identifier keys and values, providing a flexible search mechanism.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param identifierKey The key used for identifying the bank instances.
     * @param identifierValue The value associated with the identifier key.
     * @return A list of BankInstances that match the given identifiers for the
     *         subscriber.
     *
     * @AIGeneratedComment.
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
     * Retrieves the BankInstance associated with a subscriber for a specific bank type.
     * This method is used to find the financial account information for a subscriber
     * based on the type of bank account they have.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param bankTypeIndex The index representing the type of bank.
     * @return The BankInstance with the specified bank type for the subscriber, or null
     *         if it does not exist.
     *
     * @AIGeneratedComment.
     */
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, Long bankTypeIndex)
    {
        try
        {
            return this.bankInstancesPersistence.findBySubscriberBankOnBankTypeBase(subscriberIndex.toString(), bankTypeIndex,
                    CompanyThreadLocal.getCompanyId());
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
     * Retrieves a specific BankInstance for a subscriber based on the bank type and
     * service transaction index. This method is useful for identifying a particular
     * financial account or ledger entry that corresponds to a certain type of bank
     * account and a specific service transaction.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param bankTypeIndex The index representing the type of bank.
     * @param serviceTransactionIndex The index of the service transaction.
     * @return The BankInstance that matches the criteria, or null if no match is found.
     *
     * @AIGeneratedComment.
     */
    public BankInstances getSubscriberBankWithBankTypeAndServiceTransactionIndex(Long subscriberIndex, Long bankTypeIndex,
            long serviceTransactionIndex)
    {
        try
        {
            return this.bankInstancesPersistence.findByBankWithTypeAndServiceTransactionIndex(subscriberIndex.toString(), bankTypeIndex,
                    serviceTransactionIndex + "", CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchBankInstancesException | SystemException e)
        {
            return null;
        }
    }


    /**
     * Retrieves a list of BankInstances for a subscriber that are associated with a
     * specific service transaction. This method filters the bank instances by a service
     * transaction index and subscription identifier index. It is useful for tracking
     * financial transactions related to a particular service.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return A list of BankInstances associated with the given transaction and
     *         subscription indices.
     * @throws SystemException If there is a system-level error during retrieval.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getSubscriberBankWithServiceTransactionIndex(Long subscriberIndex, long serviceTransactionIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        return this.bankInstancesPersistence.findByServiceTransactionIndex(subscriberIndex.toString(), serviceTransactionIndex + "",
                subscriptionIdentifierIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of BankInstances for a subscriber with a negative balance. This
     * method is used to identify all bank instances associated with a subscriber that
     * have a balance less than zero, indicating a debt or credit situation.
     *
     * @param subscriberIndex The unique index of the subscriber.
     * @return A list of BankInstances with negative balances for the specified
     *         subscriber.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getSubscriberNegativeBalanceBank(long subscriberIndex)
    {
        List<BankInstances> negativeBankBalanceList = null;
        try
        {
            negativeBankBalanceList = this.bankInstancesPersistence.findBySubscriberBankofNagetiveBalance(subscriberIndex + "", 0d,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (SystemException e)
        {
        }
        return negativeBankBalanceList;
    }


    /**
     * Calculates and retrieves the overage charges for a subscriber based on their usage.
     *
     * This method is responsible for determining any additional charges a subscriber may
     * incur for exceeding their service allowances. It is an essential part of the
     * billing process, ensuring subscribers are charged correctly for their usage.
     *
     * @param subscriberIndex The index of the subscriber for whom to calculate overage
     *            charges.
     * @return A StringBuilder containing the details of the overage charges.
     * @throws SystemException If there is an error calculating the overage charges.
     * @throws PortalException If there is an issue accessing necessary portal resources.
     *
     * @AIGeneratedComment.
     */
    public StringBuilder getOverageCharge(long subscriberIndex) throws SystemException, PortalException
    {
        List<BankInstances> negativeBankBalnce = this.bankInstancesPersistence.findBySubscriberBankofNagetiveBalance(subscriberIndex + "", 0d,
                CompanyThreadLocal.getCompanyId());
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
     * Updates the accumulated usage metrics for all service options associated with a
     * subscriber.
     *
     * This method is a bulk operation that refreshes the usage statistics across all
     * services for a subscriber. It is used when a comprehensive update of usage data is
     * required, such as at the end of a billing cycle or after a batch of transactions.
     *
     * @param subscriberIndex The index of the subscriber whose usage is to be updated.
     * @throws SystemException If there is an error during the update process.
     *
     * @AIGeneratedComment.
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
     * Updates the accumulated usage metrics for a given service option based on a service
     * transaction.
     *
     * This method is used to track and update the usage statistics for services, such as
     * data or voice services, based on transactions. It is crucial for maintaining
     * accurate records of subscriber usage for billing and monitoring purposes.
     *
     * @param servicetxn The ServicesTransactions object containing the usage details.
     * @param serviceOption The ServiceOptions object to update with the new usage data.
     * @throws SystemException If there is an error updating the usage data.
     *
     * @AIGeneratedComment.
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
     * Fetches the bank instance associated with a given bank type name for a subscriber.
     *
     * This method is used to retrieve the bank instance for a subscriber based on the
     * bank type name. It is essential for operations where bank instances need to be
     * identified and manipulated based on their types.
     *
     * @param bankName The bank type name to use for the search.
     * @param subscriberIndex The index of the subscriber whose bank instance is to be
     *            retrieved.
     * @return The retrieved BankInstances object, or null if not found.
     * @throws AlepoRollBackException If a rollback is required due to an error during the
     *             process.
     * @throws SystemException If there is a system-level error encountered.
     *
     * @AIGeneratedComment.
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
     * Retrieves a subscriber's bank instance by bank name and an additional identifier.
     *
     * This method is used to fetch a specific bank instance from a subscriber's account
     * using the bank's name and an identifier key-value pair for more precise retrieval.
     * It is useful when multiple banks with the same name exist but are differentiated by
     * identifiers.
     *
     * @param bankName The name of the bank to retrieve.
     * @param subscriberIndex The index of the subscriber whose bank is to be retrieved.
     * @param identifierKey The key of the identifier used for bank retrieval.
     * @param identifierValue The value of the identifier key to match.
     * @return The BankInstances object matching the criteria, or null if not found.
     *
     * @AIGeneratedComment.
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
     * Adjusts the attributes of a bank instance based on a transaction value.
     *
     * This method applies a transaction value to a subscriber's bank instance,
     * potentially altering its balance or other attributes depending on the transaction
     * type. It is used to process transactions like credits, debits, or adjustments.
     *
     * @param subscriberBank The BankInstances object representing the subscriber's bank
     *            to adjust.
     * @param subscriberIndex The index of the subscriber whose bank is being adjusted.
     * @param transactionType The type of transaction to apply.
     * @param transactionValue The value of the transaction to apply to the bank.
     * @return The updated BankInstances object after the transaction has been applied.
     *
     * @AIGeneratedComment.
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
            try
            {
                UserBankLogLocalServiceUtil.addUserBankLog(subscriberBank.getCrmSystemId(), transactionValue, subscriberBank.getBankTypeIndex(),
                        transactionType, operationComment);
            }
            catch (Exception e)
            {
                logger_.error("Error while adding user bank log" + e.getMessage());
            }
            BankInstancesLocalServiceUtil.updateBankInstances(subscriberBank);
            return subscriberBank;
        }
        // in case of zero transaction value we allowing the bank refill to support extend
        // validity of subscriber
        return subscriberBank;
    }


    /**
     * Adjusts the validity of a bank instance based on the specified duration and option.
     *
     * This method is similar to updateBankValidity but intended for more general cases
     * where service-specific identifiers are not required. It updates the bank's validity
     * for the subscriber without targeting a specific service.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            adjusted.
     * @param bankName The name of the bank to adjust.
     * @param transactionType The type of transaction affecting the validity.
     * @param durationOption The unit of the duration (e.g., 'Days', 'Months').
     * @param duration The duration amount by which to adjust the validity.
     * @return The updated BankInstances object reflecting the adjusted validity.
     *
     * @AIGeneratedComment.
     */
    public BankInstances adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, NoSuchUserAccumulateDaysException, NoSuchBankTypesException,
            NoSuchOperationsEventException
    {
        return adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration, "", "");
    }


    /**
     * Adjusts the validity of a bank instance for a specific service based on the
     * provided parameters.
     *
     * This method is an extension of the updateBankValidity method with additional
     * parameters for service identification. It allows for fine-tuned adjustments of bank
     * validity in relation to specific services tied to the subscriber's account.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            adjusted.
     * @param bankName The name of the bank to adjust.
     * @param transactionType The type of transaction affecting the validity.
     * @param durationOption The unit of the duration (e.g., 'Days', 'Months').
     * @param duration The duration amount by which to adjust the validity.
     * @param serviceIdentifierName The name of the service identifier for targeted
     *            adjustment.
     * @param serviceIdentifierValue The value of the service identifier for targeted
     *            adjustment.
     * @return The updated BankInstances object reflecting the adjusted validity.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is an error that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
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
     * Updates the validity of a bank instance based on the specified duration and option.
     *
     * This method is used to extend or reduce the validity of a bank instance for a
     * subscriber based on a given duration and the type of transaction. The duration
     * option specifies the unit (e.g., days, months) of the duration.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            updated.
     * @param bankName The name of the bank to update.
     * @param transactionType The type of transaction affecting the validity.
     * @param durationOption The unit of the duration (e.g., 'Days', 'Months').
     * @param duration The duration amount by which to extend or reduce the validity.
     * @return The updated BankInstances object reflecting the new validity.
     *
     * @AIGeneratedComment.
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
     * Checks whether a bank name already exists for a given subscriber index.
     *
     * This method is used to ensure that each subscriber has unique bank names associated
     * with their account. It is used to prevent duplication of bank names which could
     * lead to inconsistencies.
     *
     * @param subscriberIndex The index of the subscriber to check the bank name against.
     * @param refillBank The RefillBank object containing the bank name to check.
     * @return true if the bank name exists, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isBankNameExist(Long subscriberIndex, RefillBank refillBank)
            throws SystemException, AlepoRollBackException, NoSuchBankTypesException
    {
        BankInstances bankInstances = getSubscriberBankByNameAndIndentifier(refillBank.getBankName(), subscriberIndex,
                refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
        return bankInstances == null ? false : true;
    }


    /**
     * Allocates a bank to a subscriber identified by index, with a given service
     * allowance, transaction index, and service end date. This method handles the
     * creation or update of a bank instance and returns the index of the allocated bank
     * for record-keeping.
     *
     * @param serviceBank The service allowance dictating the terms of the bank
     *            allocation.
     * @param serviceTransactionIndex The index of the service transaction during which
     *            the bank is allocated.
     * @param subscriberIndex The index identifying the subscriber to whom the bank is
     *            allocated.
     * @param serviceEndDate The end date of the service affecting the bank's validity
     *            period.
     * @return The index of the allocated bank instance.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public long allocateSubscriberBank(ServiceAllowance serviceBank, long serviceTransactionIndex, Long subscriberIndex, Date serviceEndDate)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        return allocateSubscriberBank(serviceBank, serviceTransactionIndex, subscriber, serviceEndDate);
    }


    /**
     * Allocates a bank to a subscriber based on the service allowance, transaction index,
     * and service end date. This method is responsible for creating or updating a bank
     * instance for a subscriber and returning the index of the allocated bank.
     *
     * @param serviceBank The service allowance based on which the bank is to be
     *            allocated.
     * @param serviceTransactionIndex The index of the service transaction under which the
     *            bank is allocated.
     * @param subscriber The subscriber to whom the bank is allocated.
     * @param serviceEndDate The end date of the service which may affect the validity of
     *            the bank.
     * @return The index of the allocated bank instance.
     *
     * @AIGeneratedComment.
     */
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
            DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
            ctx.setValue("isAddBankInstances", "true");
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


    /**
     * Retrieves a subscriber's bank instance by bank type and associates it with a
     * specific transaction. This method is used when a transaction needs to be linked to
     * a specific bank instance of a subscriber.
     *
     * @param subscriberIndex The index of the subscriber whose bank instance is to be
     *            retrieved.
     * @param bankTypeIndex The index of the bank type to filter the bank instances.
     * @param transaction The transaction that is to be associated with the bank instance.
     * @return The bank instance matching the criteria and associated with the
     *         transaction, or null if no such instance exists.
     *
     * @AIGeneratedComment.
     */
    public BankInstances getSubscriberBankByBankType(Long subscriberIndex, long bankTypeIndex, ServicesTransactions transaction)
            throws PortalException, SystemException
    {
        return getSubscriberBankByBankType(subscriberIndex, bankTypeIndex, transaction.getSubscriptionIdentifierIndex());
    }


    /**
     * Retrieves a subscriber's bank instance by bank type and subscription identifier
     * indexes. This method searches for the bank instance that matches the provided
     * criteria and returns it.
     *
     * @param subscriberIndex The index of the subscriber whose bank instance is to be
     *            retrieved.
     * @param bankTypeIndex The index of the bank type to filter the bank instances.
     * @param subscriptionIdentifierIndex The index of the subscription identifier to
     *            further filter the bank instances.
     * @return The bank instance matching the criteria, or null if no such instance
     *         exists.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Creates and adds new bank instances for a subscriber identified by index, with
     * specified service allowance and transaction details. The bank instance's validity
     * is determined by the service end date provided.
     *
     * @param serviceBank The service allowance that dictates the terms of the new bank
     *            instance.
     * @param subscriberIndex The index identifying the subscriber for whom the bank
     *            instance is being created.
     * @param serviceEndDate The end date of the service which impacts the validity of the
     *            bank instance.
     * @param transaction The transaction details that may include the creation of the
     *            bank instance.
     * @return The newly created bank instance.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public BankInstances addBankInstances(ServiceAllowance serviceBank, Long subscriberIndex, Date serviceEndDate, ServicesTransactions transaction)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        return addBankInstances(serviceBank, subscriber, serviceEndDate, transaction);
    }


    /**
     * Creates and adds new bank instances for a subscriber based on the service allowance
     * and transaction details. The method takes into account the service end date to
     * determine the validity of the bank instance.
     *
     * @param serviceBank The service allowance that dictates the terms of the new bank
     *            instance.
     * @param subscriber The subscriber for whom the bank instance is being created.
     * @param serviceEndDate The end date of the service which impacts the validity of the
     *            bank instance.
     * @param transaction The transaction details that may include the creation of the
     *            bank instance.
     * @return The newly created bank instance.
     *
     * @AIGeneratedComment.
     */
    public BankInstances addBankInstances(ServiceAllowance serviceBank, Subscriber subscriber, Date serviceEndDate, ServicesTransactions transaction)
            throws SystemException, PortalException, AlepoRollBackException
    {
        logger_.info("creating new bank for subscriber " + subscriber.getSubscriberId() + " for bank  "
                + BankTypesLocalServiceUtil.getBankTypes(serviceBank.getBankTypeIndex()).getBankName());
        BankInstances bankInstances = createBankInstances(CounterLocalServiceUtil.increment(BankInstances.class.getName()));
        bankInstances.setBalance(0d);
        bankInstances.setCreditLimit((double) serviceBank.getCreditLimit());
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


    /**
     * Updates bank instances with new service allowance, end date, and transaction
     * details. This method may throw exceptions if the update process encounters system
     * errors or if the operation must be rolled back.
     *
     * @param bankInstances The bank instances to be updated.
     * @param serviceBank The new service allowance to apply to the bank instances.
     * @param serviceEndDate The new end date for the service.
     * @param transaction The transaction details associated with the service update.
     * @throws SystemException If a system error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If the transaction must be rolled back.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public BankInstances updateBankInstances(BankInstances bankInstances, ServiceAllowance serviceBank, Date serviceEndDate,
            ServicesTransactions transaction) throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = transaction.fetchSubscriber();
        return updateBankInstances(bankInstances, serviceBank, serviceEndDate, transaction, subscriber);
    }


    /**
     * Updates bank instances with new service allowance, end date, transaction details,
     * and subscriber information. This method may throw exceptions if the update process
     * encounters system errors or if the operation must be rolled back.
     *
     * @param bankInstances The bank instances to be updated.
     * @param serviceBank The new service allowance to apply to the bank instances.
     * @param serviceEndDate The new end date for the service.
     * @param transaction The transaction details associated with the service update.
     * @param subscriber The subscriber associated with the bank instances.
     * @throws SystemException If a system error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If the transaction must be rolled back.
     *
     * @AIGeneratedComment.
     */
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
     * Sets the validity period for a bank instance based on the service allowance
     * provided. This method adjusts the start and end dates of the bank instance to match
     * the validity period of the service allowance.
     *
     * @param bankInstances The bank instance to update with the new validity period.
     * @param serviceBank The service allowance that determines the validity period of the
     *            bank instance.
     *
     * @AIGeneratedComment.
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
     * Calculates the balance of a bank instance for a given service bank and billing
     * policy as of a specific end date. This method takes into account the service's
     * allowance and the billing policy to update the bank instance's balance accordingly.
     *
     * @param bankInstance The bank instance whose balance is to be calculated.
     * @param serviceBank The service allowance associated with the bank instance.
     * @param serviceEndDate The date on which the service ends and up to which the
     *            balance should be calculated.
     * @param billingPolicyIndex The index of the billing policy that governs how the
     *            balance is calculated.
     *
     * @AIGeneratedComment.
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
            if (ctx.containsKey("transferRolloverBank"))
            {
                String policyIndexStr = (String) ctx.getValue("rolloverPolicyIndex");
                logger_.debug("Rollover policy index:" + Long.parseLong(policyIndexStr));
                RolloverPolicies rolloverPolicy = RolloverPoliciesLocalServiceUtil.getRolloverPolicies(Long.parseLong(policyIndexStr));
                if (rolloverPolicy != null && !rolloverPolicy.isCarryForwardAcrossCycles())
                {
                    bankInstance.setBalance(proratedBalance);
                    logger_.debug(
                            "As carry forward across cycle is true, removing rollover balance from previous month and assigning balance of last month"
                                    + proratedBalance);
                }
                else
                {
                    bankInstance.setBalance(bankInstance.getBalance() + proratedBalance);
                }
            }
            else
            {
                bankInstance.setBalance(bankInstance.getBalance() + proratedBalance);
            }
        }
    }


    /**
     * Sets the end date for bank instances associated with a given service transaction.
     * This method is used to update the expiration date of bank instances when a service
     * period is modified or extended. It ensures that bank instances reflect the correct
     * validity period.
     *
     * @param serviceTransactionIndex The index of the service transaction whose
     *            associated bank instances need updating.
     * @param serviceEndDate The new end date to be set for the bank instances.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal operations.
     *
     * @AIGeneratedComment.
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
     * Retrieves the amount of balance rolled over from a previous service cycle for a
     * given bank instance. This method is used to calculate and return the amount of
     * balance that can be carried over to the next billing cycle. It is essential for
     * services with rollover policies.
     *
     * @param bankInstance The bank instance for which the rollover amount is to be
     *            calculated.
     * @param serviceOptionIndex The service option index associated with the bank
     *            instance.
     * @return The amount of rolled over balance as a Double.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal operations.
     *
     * @AIGeneratedComment.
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
     * Computes the prorate coefficient for a given service end date, billing policy, and
     * service option. This private method is similar to getProrateCoefficient but is used
     * internally for calculations that require a Double return type.
     *
     * @param serviceEndDate The end date of the service period for proration.
     * @param billingPolicyIndex The billing policy index to be considered in the
     *            calculation.
     * @param serviceOptionIndex The service option index for which the proration is to be
     *            calculated.
     * @return The calculated prorate coefficient as a Double.
     *
     * @AIGeneratedComment.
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


    /**
     * Calculates the prorate coefficient based on the billing policy and the service end
     * date. This method is used to determine the proration factor for partial service
     * periods when applying charges or credits. It takes into account the billing policy
     * and service options to compute the coefficient.
     *
     * @param billingPolicyIndex The index of the billing policy to use in the
     *            calculation.
     * @param servicEndDate The end date of the service period.
     * @param serviceOptionIndex The index of the service option associated with the
     *            proration.
     * @return The prorate coefficient for the given parameters.
     * @throws PortalException If there are issues related to the portal operations.
     * @throws SystemException If there is a system-level failure.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calculates the total number of days in a service cycle based on the end date. This
     * private method is used internally to determine the duration of a service cycle,
     * which may be needed for proration calculations.
     *
     * @param servicEndDate The end date of the service cycle.
     * @return The total number of days in the service cycle.
     *
     * @AIGeneratedComment.
     */
    private double getTotalServiceCycleDays(Date servicEndDate)
    {
        long totalDays = 0;
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        //
        totalDays = DateUtil.daysBetween(cal.getTime(), servicEndDate);
        return totalDays;
    }


    /**
     * Cancels a bank instance based on a service transaction bank mapping. This method is
     * used to mark a bank as cancelled and reverse any associated balances or allowances.
     * It is typically called during service cancellations or when reverting a
     * transaction.
     *
     * @param mappingObj The service transaction bank mapping object which contains the
     *            reference to the bank to be cancelled.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal operations.
     *
     * @AIGeneratedComment.
     */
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
            if (bankInstance.isMainWallet() && context.containsKey("isFromPurchaseService"))
            {
                logger_.info("This is main wallet and operation is purchase service so balance will not get reset");
            }
            else
            {
                bankInstance.setBalance(0D);
            }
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
     * Expires a bank associated with a service allowance. This method is called to mark a
     * bank as expired based on the service allowance details. It is used when a service
     * allowance period ends or when a subscriber's service is terminated.
     *
     * @param serviceAllowance The service allowance associated with the bank to be
     *            expired.
     * @param servicesTransactions The transactions associated with the service allowance.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there are issues related to the portal operations.
     *
     * @AIGeneratedComment.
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


    /**
     * Retrieves the current balance of a subscriber's wallet. This method fetches the
     * total available balance from all bank instances associated with the subscriber. It
     * is used to display the subscriber's total balance or for calculations in other
     * operations.
     *
     * @param subscriberIndex The index of the subscriber whose wallet balance is to be
     *            retrieved.
     * @return The total balance available in the subscriber's wallet.
     *
     * @AIGeneratedComment.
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
                        bankTypes.getBankTypeIndex(), CompanyThreadLocal.getCompanyId());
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


    /**
     * Transfers a specified value from one bank instance to another. This method is used
     * to move a portion of balance from a source bank instance to a destination bank
     * instance. It is typically used in scenarios such as service migrations or
     * adjustments.
     *
     * @param sourceInstance The bank instance from which the value is to be deducted.
     * @param destinationInstance The bank instance to which the value is to be added.
     * @param valueToTransfer The amount of value to transfer between the bank instances.
     * @param comments Additional comments or notes about the transfer.
     *
     * @AIGeneratedComment.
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
     * Refills the existing bank instance for a subscriber with the specified refill
     * details. This method updates the existing bank instance's balance based on the
     * refillBank information. It is used to add credit to a subscriber's bank without
     * creating a new bank instance.
     *
     * @param subscriberIndex The index of the subscriber whose bank is to be refilled.
     * @param refillBank The refill details including the amount to add.
     * @param existingBank The existing bank instance to be refilled.
     * @return The updated BankInstances object after the refill operation.
     *
     * @AIGeneratedComment.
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
     * Refills the credit limit of an existing bank instance for a subscriber. This
     * private method increases the credit limit of a bank instance using the credit
     * information from a refill bank. It is used when a subscriber's bank instance
     * requires an increase in its credit limit.
     *
     * @param refillBank The refill bank containing the credit limit to be added.
     * @param existingBank The existing bank instance whose credit limit is to be
     *            refilled.
     * @param subscriberIndex The index of the subscriber associated with the bank
     *            instance.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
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
     * Refills the validity period of an existing bank instance for a subscriber. This
     * private method extends the validity period of a bank instance based on the validity
     * information provided in the refill bank. It is used when a subscriber's bank
     * instance requires an extension in its validity period.
     *
     * @param refillBank The refill bank containing the new validity information.
     * @param bankToRefill The bank instance whose validity is to be extended.
     * @param subscriberIndex The index of the subscriber associated with the bank
     *            instance.
     *
     * @AIGeneratedComment.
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
     * Refills the balance of an existing bank instance for a subscriber. This private
     * method is used to add a specified amount from a refill bank to the balance of an
     * existing bank instance associated with a subscriber, identified by subscriberIndex.
     *
     * @param refillBank The refill bank containing the amount to add to the balance.
     * @param existingBank The existing bank instance whose balance is to be refilled.
     * @param subscriberIndex The index of the subscriber associated with the bank
     *            instance.
     *
     * @AIGeneratedComment.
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
     * Creates a new bank instance from a refill operation for a given subscriber. This
     * method is used when a subscriber refills their account, resulting in the creation
     * of a new bank instance that is associated with the subscriber and populated with
     * the refill information.
     *
     * @param subscriberIndex The index of the subscriber for whom the new bank is being
     *            created.
     * @param refillBank The refill bank containing the information to populate the new
     *            bank instance.
     * @return The newly created BankInstances object.
     *
     * @AIGeneratedComment.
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


    /**
     * Creates and populates a new bank instance with specified parameters. This private
     * method is used internally to create a BankInstances object, populate it with
     * information from a refill bank, bank type, and subscription identifier, and then
     * assign it a unique index.
     *
     * @param nextBankInstanceIndex The index to be assigned to the new bank instance.
     * @param refillBank The refill bank data used to populate the bank instance.
     * @param bankTypeIndex The index of the bank type.
     * @param subscriptionIdentifier The subscription identifier associated with the bank
     *            instance.
     * @return The newly created and populated BankInstances object.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates rolling back
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Debits a specified charge from a subscriber's wallet balance. This method is
     * responsible for deducting a given amount from the subscriber's wallet. It ensures
     * that the balance is not reduced below any minimum required balance and handles
     * rollback if necessary.
     *
     * @param subscriber The subscriber whose wallet balance is to be debited.
     * @param charge The amount to be debited from the wallet balance.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that necessitates rolling back
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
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
     * Sets the balance of specified bank instances to zero. This method is used to reset
     * the balance of a list of bank instances, identified by their indexes, to zero. It
     * is commonly used in scenarios where the bank balances need to be cleared or reset.
     *
     * @param BankInstanceIndes A list of indexes corresponding to the bank instances
     *            whose balances are to be reset.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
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
     * Calculates the maximum end date of a subscriber's bank based on service transaction
     * index and validity adjustment. This method determines the farthest end date
     * possible for a subscriber's bank by considering the existing bank instances and an
     * optional validity adjustment date.
     *
     * @param serviceTransactionIndex The index of the service transaction to query.
     * @param adjustValidity An optional Date to adjust the validity period of the bank
     *            instances.
     * @return The latest possible end date among the subscriber's bank instances.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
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


    /**
     * Maps bank instance indexes to a subscription and service transaction. This method
     * is responsible for associating a given subscription index with a service
     * transaction index within the context of bank instance management.
     *
     * @param subscriptionIndex The index of the subscription to be mapped.
     * @param serviceTransactionIndex The index of the service transaction to be
     *            associated with the subscription.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves all bank instances for a subscriber based on a specific identifier key
     * and value. This method is used to fetch a list of BankInstances objects that match
     * the given identifierKey and identifierValue for a particular subscriber, identified
     * by subscriberIndex.
     *
     * @param identifierKey The key used to identify the bank instances.
     * @param identifierValue The value corresponding to the identifierKey.
     * @param subscriberIndex The index of the subscriber whose bank instances are to be
     *            fetched.
     * @return A list of BankInstances objects that match the criteria.
     *
     * @AIGeneratedComment.
     */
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
     * Posts a new credit line to a given bank instance. This method records a new credit
     * line for the specified bank instance, potentially affecting the available balance.
     *
     * @param bankInstance The bank instance to post the new credit line to.
     * @param creditLine The credit line amount to post.
     * @return The BankInstances object with the updated credit line.
     * @throws SystemException If there is a system-level failure.
     *
     * @AIGeneratedComment.
     */
    public BankInstances postCreditLine(BankInstances bankInstance, double creditLine) throws SystemException
    {
        double oldCreditLine = bankInstance.getCreditLine() == null ? 0 : bankInstance.getCreditLine();
        double newcreditLine = creditLine + oldCreditLine;
        logger_.info("calculate creditLine " + newcreditLine + "passed creditLine " + creditLine + " old creditLine " + oldCreditLine);
        bankInstance.setCreditLine(newcreditLine);
        return BankInstancesLocalServiceUtil.updateBankInstances(bankInstance);
    }


    /**
     * Resets the credit line for a specific bank instance to a new value. This method
     * updates the credit line for a bank instance identified by its index and applies the
     * new credit line amount.
     *
     * @param bankInstanceIndex The index of the bank instance to reset the credit line
     *            for.
     * @param creditLine The new credit line amount to set.
     * @return The updated BankInstances object with the new credit line amount.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Checks if a bank instance exists for a subscriber based on a refill bank. This
     * method determines whether a specific refill bank is already associated with a given
     * subscriber.
     *
     * @param subscriberIndex The index of the subscriber to check for the bank existence.
     * @param refilBank The refill bank to check against the subscriber.
     * @return true if the bank instance exists for the subscriber, false otherwise.
     * @throws SystemException If there is a system-level failure.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves all bank instances for a subscriber based on the subscription identifier
     * index. This method fetches both active and inactive banks that are linked to a
     * specific subscription.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return A list of BankInstances objects for the subscriber, which may be empty if
     *         no banks are found.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getSubscriberBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return bankInstancesPersistence.findBySubscriptionIdentifierIndex(crmSystemId, subscriptionIdentifierIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves all active bank instances for a subscriber based on the subscription
     * identifier index. This method is intended to collect all active banks associated
     * with a particular subscription.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return A list of active BankInstances objects for the subscriber, which may be
     *         empty if no active banks are found.
     *
     * @AIGeneratedComment.
     */
    public List<BankInstances> getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long subscriptionIdentifierIndex)
            throws SystemException
    {
        return bankInstancesPersistence.findBySubscriptionIdentifierIndexAndValidity(crmSystemId, subscriptionIdentifierIndex, new Date(),
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a specific bank instance for a subscriber based on bank type and
     * subscription identifier index. This method locates the bank instance for a given
     * bank type and subscription, which may or may not be active.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param bankTypeIndex The index of the bank type to retrieve.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return The BankInstances object matching the given parameters, or null if not
     *         found.
     * @throws SystemException If there is a system-level failure.
     *
     * @AIGeneratedComment.
     */
    public BankInstances getSubscriberBankByBankTypeIndexAndSubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        try
        {
            return bankInstancesPersistence.findByBankTypeIndexAndSubscriptionIdentifierIndex(crmSystemId, bankTypeIndex, subscriptionIdentifierIndex,
                    CompanyThreadLocal.getCompanyId());
        }
        catch (NoSuchBankInstancesException e)
        {
            return null;
        }
    }


    /**
     * Retrieves the active bank instance for a subscriber based on the subscription
     * identifier index. This method is used to fetch the bank instance that is currently
     * active for a given bank type and subscription.
     *
     * @param crmSystemId The CRM system identifier for the subscriber.
     * @param bankTypeIndex The index of the bank type to retrieve.
     * @param subscriptionIdentifierIndex The index of the subscription identifier.
     * @return The active BankInstances object for the given parameters, or null if not
     *         found.
     * @throws SystemException If there is a system-level failure.
     *
     * @AIGeneratedComment.
     */
    public BankInstances getSubscriberActiveBankBySubscriptionIdentifierIndex(String crmSystemId, long bankTypeIndex,
            long subscriptionIdentifierIndex) throws SystemException
    {
        List<BankInstances> bankInstancesList = bankInstancesPersistence.findByBankTypeIndexAndSubscriptionIdentifierIndexAndValidity(crmSystemId,
                bankTypeIndex, subscriptionIdentifierIndex, new Date(), CompanyThreadLocal.getCompanyId());
        return bankInstancesList.get(0);
    }


    /**
     * Retrieves the subscription index associated with a given refill bank. This method
     * is used to obtain the index that uniquely identifies the subscription to which the
     * refill bank belongs.
     *
     * @param refillBank The refill bank from which to retrieve the subscription index.
     * @return The subscription index associated with the refill bank, or null if not
     *         found.
     * @throws SystemException If there is a system-level failure.
     * @throws AlepoRollBackException If there is a failure that requires a rollback.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Allocates a bank for a subscriber during the migration process. This method
     * reserves a bank for the subscriber based on the provided service allowance and
     * transaction index. It sets the service end date for the bank and returns the index
     * of the allocated bank.
     *
     * @param serviceBank The service allowance details for the bank allocation.
     * @param serviceTransactionIndex The index of the service transaction for the bank
     *            allocation.
     * @param subscriberIndex The index of the subscriber for whom the bank is being
     *            allocated.
     * @param serviceEndDate The end date for the service associated with the bank
     *            allocation.
     * @return The index of the allocated bank.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure.
     * @throws AlepoRollBackException If there is a failure that requires a rollback.
     *
     * @AIGeneratedComment.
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


    /**
     * Adds a new bank instance for a subscriber as part of the migration process. This
     * method creates a bank instance based on the provided service allowance and
     * associates it with the subscriber. It also sets the service end date and links the
     * bank instance to a specific transaction.
     *
     * @param serviceBank The service allowance details for the bank instance.
     * @param subscriberIndex The index of the subscriber for whom the bank is being
     *            added.
     * @param serviceEndDate The end date for the service associated with the bank
     *            instance.
     * @param transaction The transaction to link with the bank instance.
     * @return The newly created BankInstances object.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is a portal-level failure.
     * @throws AlepoRollBackException If there is a failure that requires a rollback.
     *
     * @AIGeneratedComment.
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
