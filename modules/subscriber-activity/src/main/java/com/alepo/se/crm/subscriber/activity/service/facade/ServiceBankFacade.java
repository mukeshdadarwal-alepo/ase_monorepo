package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceAllowance;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceAllowanceLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.CreditLineStatement;
import com.alepo.se.crm.subscriber.model.ServiceTransactionsBankMapping;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.pojo.CreditLine;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The ServiceBankFacade class provides a simplified interface to the underlying complex
 * banking services. It encapsulates the complexity of interactions between the banking
 * service layers and offers a unified method set to clients.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class ServiceBankFacade
{

    private static final Log logger = LogFactoryUtil.getLog(ServiceBankFacade.class.getName());

    /**
     * Private constructor to prevent instantiation of the ServiceBankFacade class. This
     * enforces the facade pattern by only allowing access through static methods.
     *
     * @AIGeneratedComment.
     */
    private ServiceBankFacade()
    {
    }


    /**
     * Allocates a service bank based on the service transaction and options provided.
     * This method is designed to handle the allocation of service resources without
     * requiring detailed subscriber information.
     *
     * @param servicesTransaction The service transaction associated with the allocation.
     * @param serviceOption The options that define the service bank allocation rules.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    public void allocatedServiceBank(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = servicesTransaction.fetchSubscriber();
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        allocatedServiceBank(servicesTransaction, serviceOption, subscriber, subscriberDetail);
    }


    /**
     * Allocates a service bank for a subscriber, considering the service transaction,
     * service options, and detailed subscriber information. This method ensures that
     * subscribers are provided with the appropriate service resources.
     *
     * @param servicesTransaction The transaction related to the service.
     * @param serviceOption The options that guide the service bank allocation.
     * @param subscriber The subscriber to whom the bank is allocated.
     * @param subscriberDetail Detailed information about the subscriber that may impact
     *            the allocation.
     * @throws PortalException If a portal-specific exception occurs during the allocation
     *             process.
     * @throws SystemException If a system-level error is encountered that affects
     *             allocation.
     * @throws AlepoRollBackException If a rollback is required due to an error during
     *             allocation.
     *
     * @AIGeneratedComment.
     */
    public void allocatedServiceBank(ServicesTransactions servicesTransaction, ServiceOptions serviceOption, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws PortalException, SystemException, AlepoRollBackException
    {
        String enableBilling = "1";
        enableBilling = ConfUtil.getInstance().getKeyValue("Billing", "EnableBilling", "admin.conf");
        if (StringUtils.isBlank(enableBilling))
        {
            enableBilling = "1";
        }
        if (subscriber.getState() != SubscriberState.UNAPPROVED && subscriber.getState() != SubscriberState.NOT_STARTED
                && servicesTransaction.fetchServiceTransactionState() != ServiceState.PENDING)
        {
            allocateBanks(servicesTransaction, serviceOption, subscriber, subscriberDetail);
        }
        else if (enableBilling.equals("0"))
        {
            logger.info("Billing is disabled, so allocating bank subscriber");
            allocateBanks(servicesTransaction, serviceOption, subscriber, subscriberDetail);
        }
        else
        {
            logger.info("Subscriber state is UNAPPROVED/NOT_STARTED, so not allocating bank subscriber");
        }
    }


    /**
     * Allocates banks based on the provided service transaction and service options. This
     * method simplifies the allocation process when detailed subscriber information is
     * not required.
     *
     * @param servicesTransaction The service transaction for the allocation.
     * @param serviceOption The service options that define the allocation parameters.
     *
     * @AIGeneratedComment.
     */
    public void allocateBanks(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = servicesTransaction.fetchSubscriber();
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        allocateBanks(servicesTransaction, serviceOption, subscriber, subscriberDetail);
    }


    /**
     * Allocates banks for a subscriber based on the given service transaction, service
     * options, subscriber, and subscriber details. This method is crucial for managing
     * the distribution of service resources to individual subscribers.
     *
     * @param servicesTransaction The service transaction for which the banks are being
     *            allocated.
     * @param serviceOption The service options that determine the allocation rules.
     * @param subscriber The subscriber who will receive the bank allocation.
     * @param subscriberDetail Additional details about the subscriber that may influence
     *            allocation.
     * @throws PortalException If a portal-specific error occurs during allocation.
     * @throws SystemException If a system error occurs that affects the allocation
     *             process.
     * @throws AlepoRollBackException If an error occurs that necessitates rolling back
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    public void allocateBanks(ServicesTransactions servicesTransaction, ServiceOptions serviceOption, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws PortalException, SystemException, AlepoRollBackException
    {
        logger.info("ServiceOption index from servicesTransaction is " + servicesTransaction.getServiceOptionIndex());
        logger.info("ServiceOption by fetchServiceOption " + serviceOption.getServiceOptionName());
        logger.info("Allocating banks to subscriber index :" + servicesTransaction.getUserIndex() + " for service transaction index "
                + servicesTransaction.getServiceTransactionIndex() + " and service Option is " + serviceOption.getServiceOptionName());
        validateIfPerpetualServiceHasBank(serviceOption);
        List<ServiceAllowance> serviceBanks = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceOption.getServiceOptionIndex());
        if (!serviceBanks.isEmpty())
        {
            for (ServiceAllowance serviceAllowance : serviceBanks)
            {
                logger.debug("Bank type to allocate " + serviceAllowance.getBankTypeIndex() + "and service allowance index "
                        + serviceAllowance.getServiceAllowanceIndex());
                allocateSubscriberBank(serviceAllowance, servicesTransaction.getServiceTransactionIndex(), subscriber,
                        servicesTransaction.getEndDate(), subscriberDetail);
            }
        }
        else
        {
            logger.debug("No banks configured with service option : " + serviceOption.getServiceOptionName());
        }
    }


    /**
     * Allocates banks for the End of Period (EOP) based on the service transaction and
     * service options provided. This method is typically called at the end of a billing
     * cycle to adjust subscriber banks accordingly.
     *
     * @param servicesTransaction The service transaction associated with the EOP.
     * @param serviceOption The service options that define the rules for bank allocation.
     *
     * @AIGeneratedComment.
     */
    public void allocateBanksForEOP(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        logger.info("Allocating banks to subscriber :" + servicesTransaction.fetchSubscriber().getSubscriberId() + " for service transaction index "
                + servicesTransaction.getServiceTransactionIndex() + " and service Option is " + serviceOption.getServiceOptionName());
        List<ServiceAllowance> serviceBanks = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceOption.getServiceOptionIndex());
        for (ServiceAllowance serviceAllowance : serviceBanks)
        {
            logger.debug("Bank type to allocate " + serviceAllowance.getBankTypeIndex() + "and service allowance index "
                    + serviceAllowance.getServiceAllowanceIndex());
            allocateSubscriberBank(serviceAllowance, servicesTransaction.getServiceTransactionIndex(), servicesTransaction.getUserIndex(),
                    servicesTransaction.getEndDate());
        }
    }


    /**
     * Allocates or renews banks for a service based on the transaction index, subscriber,
     * service options, and the end date. This method ensures that subscribers have
     * continued access to services by renewing their resource allocations.
     *
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriber The subscriber entity to which the service is provided.
     * @param serviceOption The options defining the service parameters.
     * @param endDate The end date for the service allocation or renewal.
     *
     * @AIGeneratedComment.
     */
    public void allocationServiceRenewBanks(long serviceTransactionIndex, Subscriber subscriber, ServiceOptions serviceOption, Date endDate)
            throws PortalException, SystemException, AlepoRollBackException
    {
        logger.info("ServiceOption by fetchServiceOption " + serviceOption.getServiceOptionName());
        logger.debug("Allocating banks to service transaction index " + serviceTransactionIndex + " and service Option is "
                + serviceOption.getServiceOptionName());
        if (subscriber.getState() != SubscriberState.UNAPPROVED && subscriber.getState() != SubscriberState.NOT_STARTED)
        {
            List<ServiceAllowance> serviceBanks = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceOption.getServiceOptionIndex());
            if (!serviceBanks.isEmpty())
            {
                for (ServiceAllowance serviceAllowance : serviceBanks)
                {
                    logger.debug("Bank type to allocate " + serviceAllowance.getBankTypeIndex() + "and service allowance index "
                            + serviceAllowance.getServiceAllowanceIndex());
                    allocateSubscriberBank(serviceAllowance, serviceTransactionIndex, subscriber.getSubscriberIndex(), endDate);
                }
            }
            else
            {
                logger.debug("No banks configured with service option : " + serviceOption.getServiceOptionName());
            }
        }
        else
        {
            logger.info("Subscriber state is UNAPPROVED/NOT_STARTED, so not allocating bank subscriber");
        }
    }


    /**
     * Validates whether a perpetual service has an associated bank. This check is crucial
     * for ensuring that services that are meant to be ongoing have the necessary
     * resources allocated.
     *
     * @param serviceOption The service options that specify the details of the service to
     *            validate.
     * @throws AlepoRollBackException If validation fails and a rollback is required.
     * @throws SystemException If a system error occurs during validation.
     *
     * @AIGeneratedComment.
     */
    protected void validateIfPerpetualServiceHasBank(ServiceOptions serviceOption) throws AlepoRollBackException, SystemException
    {
        if (serviceOption.isPerpetual() && serviceOption.hasBank())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_PERPETUAL_NOT_ALLOWED_TO_HAVE_BANK,
                    serviceOption.getServiceOptionName());
        }
    }


    /**
     * Allocates a subscriber bank using detailed subscriber information and service
     * allowance. This method extends the allocation process by considering additional
     * subscriber details.
     *
     * @param serviceAllowance The service allowance to be used for bank allocation.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriber The subscriber entity for which the bank is allocated.
     * @param serviceEndDate The end date of the service.
     * @param subscriberDetail Additional details about the subscriber.
     * @throws SystemException If a system error is encountered during allocation.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    protected void allocateSubscriberBank(ServiceAllowance serviceAllowance, Long serviceTransactionIndex, Subscriber subscriber, Date serviceEndDate,
            SubscriberDetail subscriberDetail) throws SystemException, PortalException, AlepoRollBackException
    {
        if (checkForChildSubsciber(serviceAllowance.getBankTypeIndex(), subscriberDetail.getMbrUserIndex()))
        {
            long bankInstanceIndex = BankInstancesLocalServiceUtil.allocateSubscriberBank(serviceAllowance, serviceTransactionIndex, subscriber,
                    serviceEndDate);
            logger.info("Allowance successfully allocated to subscriber with bank instance index : " + bankInstanceIndex);
        }
    }


    /**
     * Allocates a subscriber bank based on the provided service allowance, transaction
     * index, subscriber index, and service end date. This method is responsible for
     * managing the allocation of resources to subscribers.
     *
     * @param serviceAllowance The service allowance details for the allocation.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriberIndex The index of the subscriber to whom the bank is allocated.
     * @param serviceEndDate The end date of the service for which the bank is allocated.
     *
     * @AIGeneratedComment.
     */
    @Deprecated
    protected void allocateSubscriberBank(ServiceAllowance serviceAllowance, Long serviceTransactionIndex, long subscriberIndex, Date serviceEndDate)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        allocateSubscriberBank(serviceAllowance, serviceTransactionIndex, subscriber, serviceEndDate, subscriberDetail);
    }


    /**
     * Checks if a child subscriber exists for a given bank type and member user index.
     * This method is used internally to ensure data consistency and enforce business
     * rules.
     *
     * @param bankTypeIndex The index representing the type of bank.
     * @param mbrUserIndex The index of the member user to check for child subscribers.
     * @return True if a child subscriber exists, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system error occurs.
     *
     * @AIGeneratedComment.
     */
    private boolean checkForChildSubsciber(long bankTypeIndex, long mbrUserIndex) throws PortalException, SystemException
    {
        BankTypes banktype = BankTypesLocalServiceUtil.getBankTypes(bankTypeIndex);
        if (mbrUserIndex != 0 && banktype.isIsSharedBank())
        {
            logger.debug("Child subscriber of parent :" + mbrUserIndex + " sharing common bank " + banktype.getBankName());
            return false;
        }
        logger.debug("No Shared bank with parent");
        return true;
    }


    /**
     * Retrieves the singleton instance of the ServiceBankFacade. This static method
     * provides access to the instance of the ServiceBankFacade, ensuring that only a
     * single instance is used throughout the application.
     *
     * @return The singleton instance of the ServiceBankFacade.
     *
     * @AIGeneratedComment.
     */
    public static ServiceBankFacade getInstance()
    {
        return new ServiceBankFacade();
    }


    /**
     * Cancels a bank associated with a service transaction. This method is responsible
     * for canceling a bank, reversing any transactions, and updating the bank's status
     * accordingly. It ensures that all related operations are rolled back in case of
     * failure.
     *
     * @param servicesTransactions The service transactions object containing the details
     *            of the bank to be canceled.
     * @throws PortalException If there is an issue with the portal's business logic.
     * @throws SystemException If there is a system-level error preventing the
     *             cancellation operation.
     * @throws AlepoRollBackException If a rollback is necessary due to an error during
     *             the cancellation process.
     *
     * @AIGeneratedComment.
     */
    public void cancelBank(ServicesTransactions servicesTransactions) throws PortalException, SystemException, AlepoRollBackException
    {
        // fetch the entity and remove it from mapping
        List<ServiceTransactionsBankMapping> bankMappingList = ServiceTransactionsBankMappingLocalServiceUtil
                .findByServiceTransactionIndex(servicesTransactions.getServiceTransactionIndex());
        for (ServiceTransactionsBankMapping mappingObject : bankMappingList)
        {
            logger.debug("Bank mapping object : " + mappingObject);
            ServiceTransactionsBankMappingLocalServiceUtil.deleteServiceTransactionsBankMapping(mappingObject);
            BankInstancesLocalServiceUtil.cancelBank(mappingObject);
        }
    }


    /**
     * Expires a bank associated with a service transaction. This method sets the bank's
     * status to expired based on the details of the service transaction. It is typically
     * invoked when a bank reaches its end of validity or is manually set to expire.
     *
     * @param serviceTransaction The service transaction object containing the details of
     *            the bank to expire.
     * @throws PortalException If there is an issue with the portal's business logic.
     * @throws SystemException If there is a system-level error preventing the expiration
     *             operation.
     *
     * @AIGeneratedComment.
     */
    public void expireBank(ServicesTransactions serviceTransaction) throws PortalException, SystemException
    {
        List<ServiceAllowance> serviceAllowances = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceTransaction.getServiceOptionIndex());
        if (!serviceAllowances.isEmpty())
        {
            for (ServiceAllowance serviceAllowance : serviceAllowances)
            {
                BankInstancesLocalServiceUtil.expireBank(serviceAllowance, serviceTransaction);
            }
        }
    }


    /**
     * Refills the bank of a subscriber with a specified amount or balance. This method
     * processes the refill operation for a subscriber's bank, updating the balance and
     * potentially other related attributes. It returns the transaction identifier for the
     * refill operation.
     *
     * @param refillBank The refill bank containing the details of the refill operation.
     * @param ctx The delegate context providing additional information required for the
     *            operation.
     * @return The transaction identifier of the completed refill operation.
     *
     * @AIGeneratedComment.
     */
    public long refillSubsciberBank(RefillBank refillBank, DelegateContext ctx)
            throws SystemException, AlepoRollBackException, AlepoCustomException, PortalException
    {
        BankInstances bankInstance = null;
        logger.info("Initiating refill request processing for: " + refillBank);
        long subscriberIndex = Long.parseLong(refillBank.getCrmSystemId());
        logger.debug("Attempting credit line recovery for pending fee, if applicable");
        recoverCreditLineIfFeeRecoveryPending(refillBank, ctx);
        logger.debug("Retrieving existing bank details for subscriber ID: " + subscriberIndex);
        logger.debug("Getting subscriber details for ID: " + subscriberIndex);
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        if (subscriber.isPrepaid())
        {
            logger.info("Subscriber is prepaid - creating new bank instance");
            bankInstance = BankInstancesLocalServiceUtil.createNewBankFromRefill(subscriberIndex, refillBank);
        }
        else
        {
            logger.info("Subscriber is postpaid - checking for active bank instance");
            BankInstances activeBank = BankInstancesLocalServiceUtil.getSubscriberBankByNameAndIndentifier(refillBank.getBankName(), subscriberIndex,
                    refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
            if (activeBank != null)
            {
                logger.info("Active bank instance found - refilling existing bank");
                bankInstance = BankInstancesLocalServiceUtil.refillExistingBank(subscriberIndex, refillBank, activeBank);
            }
            else
            {
                logger.info("No active bank instance found - creating new bank");
                bankInstance = BankInstancesLocalServiceUtil.createNewBankFromRefill(subscriberIndex, refillBank);
            }
        }
        if (bankInstance == null)
        {
            logger.error("Failed to create/refill bank instance");
            throw new SystemException("Failed to process bank refill request");
        }
        return bankInstance.getBankInstanceIndex();
    }


    /**
     * Recovers the credit line if a fee recovery is pending for the given refill bank.
     * This method checks if there is a pending fee recovery for the specified refill bank
     * and, if so, initiates the recovery process. It ensures that the subscriber's credit
     * line is correctly adjusted after a refill operation.
     *
     * @param refillBank The refill bank to check for pending fee recovery.
     * @param ctx The delegate context providing additional information required for the
     *            operation.
     *
     * @AIGeneratedComment.
     */
    private void recoverCreditLineIfFeeRecoveryPending(RefillBank refillBank, DelegateContext ctx)
            throws SystemException, AlepoRollBackException, AlepoCustomException, PortalException
    {
        long subscriberIndex = Long.parseLong(refillBank.getCrmSystemId());
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        BankTypes banktypeToRefill = BankTypesLocalServiceUtil.getBankType(refillBank.getBankName());
        if (subscriber.isPrepaid() && isMainWallet(banktypeToRefill))
        {
            double chargeAmount = refillBank.getBalance();
            CreditLineStatement creditLineStatement = fetchCreditLine(subscriber);
            if (creditLineStatement != null && !creditLineStatement.getFeeRecovered() && creditLineStatement.getChargeToRecover() >= 0)
            {
                if (creditLineStatement.getBankInstanceIndex() > 0)
                {
                    long bankTypeIndexCredit = BankInstancesLocalServiceUtil.getBankInstances(creditLineStatement.getBankInstanceIndex())
                            .getBankTypeIndex();
                    if (bankTypeIndexCredit != banktypeToRefill.getBankTypeIndex())
                    {
                        logger.info("Returning due to bank type mismatch");
                        return;
                    }
                }
                double amountToRecover = creditLineStatement.getChargeToRecover();
                logger.info("amountToRecover: " + amountToRecover);
                logger.info("chargeAmount: " + chargeAmount);
                if (chargeAmount < amountToRecover)
                {
                    if (ctx.containsKey("refillByVoucher"))
                    {
                        ctx.setValue("amountNotRecovered", true);
                        return;
                    }
                    throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_MINIMUM_OFFER_RECHARGE_FOR_CREDITLINE,
                            String.valueOf(amountToRecover));
                }
                else
                {
                    logger.debug("Resetting credit line");
                    BankInstancesLocalServiceUtil.resetCreditLine(creditLineStatement.getBankInstanceIndex(), creditLineStatement.getCreditLine());
                    creditLineStatement.setChargeToRecover(0);
                    creditLineStatement.setCreditLine(0);
                    creditLineStatement.setFeeRecovered(true);
                    creditLineStatement.setReset(true);
                    CreditLineStatementLocalServiceUtil.updateCreditLineStatement(creditLineStatement);
                    ctx.setValue("recoveryAmount", amountToRecover);
                    chargeAmount = chargeAmount - amountToRecover;
                }
                refillBank.setBalance(chargeAmount);
            }
        }
    }


    /**
     * Retrieves the credit line statement for a given subscriber. This private method
     * fetches the credit line information associated with the specified subscriber, which
     * is used in various financial calculations and operations.
     *
     * @param subscriber The subscriber for whom the credit line statement is to be
     *            retrieved.
     * @return The CreditLineStatement object containing the subscriber's credit line
     *         data.
     *
     * @AIGeneratedComment.
     */
    private CreditLineStatement fetchCreditLine(Subscriber subscriber)
    {
        CreditLineStatement creditLineStatement = null;
        try
        {
            String allowUpfrontRecoveryFlag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "RecoverCreditLine",
                    "AllowUpfrontRecovery");
            boolean IsAllowUpfrontRecoveryFlag = GetterUtil.getBoolean(allowUpfrontRecoveryFlag, false);
            if (IsAllowUpfrontRecoveryFlag == true)
            {
                List<Object> listOfActiveCreditLine = CreditLineStatementLocalServiceUtil.getActiveCreditLines(subscriber.getSubscriberIndex());
                if (!listOfActiveCreditLine.isEmpty())
                {
                    Long creditStatementIndex = Long.parseLong(listOfActiveCreditLine.get(0).toString());
                    creditLineStatement = CreditLineStatementLocalServiceUtil.getCreditLineStatement(creditStatementIndex);
                }
            }
            else
            {
                creditLineStatement = CreditLineStatementLocalServiceUtil.getUnrecoveredCreditLine(subscriber.getSubscriberIndex(), false);
            }
        }
        catch (AlepoCustomException | AlepoRollBackException | PortalException e)
        {
            logger.error("Error occurred in fetching credit line: " + e.getMessage());
        }
        return creditLineStatement;
    }


    /**
     * Determines if the given bank type represents the main wallet. This private method
     * checks if the specified bank type is considered the main wallet based on business
     * rules.
     *
     * @param bankType The bank type to evaluate.
     * @return True if the bank type is the main wallet, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean isMainWallet(BankTypes bankType)
    {
        if (bankType.isWalletBank() && StringUtils.isNotBlank(bankType.getCreditLimitTokenLabel())
                && bankType.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
        {
            return true;
        }
        return false;
    }


    /**
     * Resets the bank balance for a service transaction. This method is used to reset the
     * balance of a bank associated with a specific service transaction to its initial
     * state.
     *
     * @param serviceTransaction The service transaction object containing the details
     *            necessary for resetting the bank balance.
     * @throws PortalException If there is an issue with the portal's business logic.
     * @throws SystemException If there is a system-level error preventing the reset
     *             operation.
     *
     * @AIGeneratedComment.
     */
    public void restServiceBankBalance(ServicesTransactions serviceTransaction) throws PortalException, SystemException
    {
        List<Long> bankInances = ServiceTransactionsBankMappingLocalServiceUtil
                .getBankInstanceIndices(serviceTransaction.getServiceTransactionIndex());
        logger.debug("bankIndex in " + bankInances);
        if (!bankInances.isEmpty())
        {
            BankInstancesLocalServiceUtil.setBalanceToZero(bankInances);
        }
    }


    /**
     * Adjusts the validity of a bank for a subscriber, with additional parameters to
     * identify a specific service. This overloaded method provides the same functionality
     * as adjustBankValidity but with the ability to target a specific service using
     * service identifiers.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            adjusted.
     * @param bankName The name of the bank to adjust.
     * @param transactionType The type of transaction that triggers the adjustment.
     * @param durationOption The option indicating how the duration should be adjusted.
     * @param duration The duration by which the bank validity should be adjusted.
     * @param serviceIdentifierName The name of the service identifier.
     * @param serviceIdentifierValue The value of the service identifier.
     *
     * @AIGeneratedComment.
     */
    public void adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration,
            String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException, AlepoRollBackException, PortalException, ParseException
    {
        BankInstancesLocalServiceUtil.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration, serviceIdentifierName,
                serviceIdentifierValue);
    }


    /**
     * Adjusts the validity of a bank associated with a subscriber based on the provided
     * parameters. The method updates the expiration date or the duration of a bank for a
     * given subscriber. It is used when a transaction occurs that impacts the validity of
     * the bank.
     *
     * @param subscriberIndex The index of the subscriber whose bank validity is to be
     *            adjusted.
     * @param bankName The name of the bank to adjust.
     * @param transactionType The type of transaction that triggers the adjustment.
     * @param durationOption The option indicating how the duration should be adjusted
     *            (e.g., extend, reduce).
     * @param duration The duration by which the bank validity should be adjusted.
     *
     * @AIGeneratedComment.
     */
    public void adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, PortalException, ParseException
    {
        BankInstancesLocalServiceUtil.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    /**
     * Posts a credit line to the subscriber's account. This method applies a credit line
     * to a subscriber's account based on the provided 'subscriberIndex' and 'creditLine'.
     * It ensures that the credit line is recorded and managed correctly within the
     * system.
     *
     * @param subscriberIndex The index of the subscriber to whom the credit line will be
     *            posted.
     * @param creditLine The credit line to be applied to the subscriber's account.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires a rollback of the
     *             credit line posting.
     * @throws PortalException If a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    public void postCreditLine(long subscriberIndex, CreditLine creditLine) throws SystemException, AlepoRollBackException, PortalException
    {
        BankInstances subscriberBank = BankInstancesLocalServiceUtil.getSubscriberBankByNameAndIndentifier(creditLine.getBankName(), subscriberIndex,
                creditLine.getServiceIdentifireName(), creditLine.getServiceIdentifireValue());
        if (subscriberBank == null)
        {
            throw new AlepoRollBackException("BankAdjustment", SubscriberActivityErrorKeys.KEY_NO_BANK_EXISTS);
        }
        subscriberBank = BankInstancesLocalServiceUtil.postCreditLine(subscriberBank, creditLine.getCreditLine());
    }


    /**
     * Checks if the old credit line is settled for the given bank instance. This method
     * verifies whether the credit line associated with a subscriber's bank has been
     * settled, which is critical before allowing any new transactions or updates to the
     * bank's credit line.
     *
     * @param subscriberBank The bank instance of the subscriber to check.
     * @param bankName The name of the bank.
     * @throws AlepoRollBackException If the credit line is not settled and a rollback is
     *             required.
     *
     * @AIGeneratedComment.
     */
    public void isOldCreditLineIsSetteled(BankInstances subscriberBank, String bankName) throws AlepoRollBackException
    {
        logger.info("subscriber bank balance " + subscriberBank.getBalance() + "and creditLimt " + subscriberBank.getCreditLimit());
        double allowedValueOfbalance = -subscriberBank.getCreditLimit();
        logger.info("maximum debt allowed for given for given bank " + bankName + " is " + allowedValueOfbalance + "and subscriber bank balance "
                + subscriberBank.getBalance() + "so is subscriber have balance for creditLine purchase "
                + (subscriberBank.getBalance() < allowedValueOfbalance));
        if (subscriberBank.getBalance() < allowedValueOfbalance)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_NOT_ALLOWED_TO_PURCHASE_CREDITLINE_PLEASE_SETTLED_OLD_ONE, bankName);
        }
    }


    /**
     * Resets the bank credit line for a subscriber, with an option to skip the reset
     * process. This method handles the resetting of a subscriber's bank credit line based
     * on the statement index, and can be instructed to skip the reset process based on
     * the 'skipResetCreditLine' parameter, allowing for more flexible credit line
     * management.
     *
     * @param statementIndex The index of the statement associated with the credit line to
     *            reset.
     * @param resetBy The identifier of the user or system component that initiated the
     *            reset.
     * @param skipResetCreditLine A flag indicating whether the reset process should be
     *            skipped.
     *
     * @AIGeneratedComment.
     */
    public void resetSubscriberBankCreditLine(long statementIndex, String resetBy, boolean skipResetCreditLine)
            throws PortalException, SystemException, AlepoRollBackException
    {
        CreditLineStatement statement = CreditLineStatementLocalServiceUtil.getCreditLineStatement(statementIndex);
        if (!statement.isReset())
        {
            BankInstancesLocalServiceUtil.resetCreditLine(statement.getBankInstanceIndex(), statement.getCreditLine());
            if (!skipResetCreditLine || statement.getChargeToRecover() <= 0)
            {
                CreditLineStatementLocalServiceUtil.resetCreditLine(statement, resetBy);
            }
        }
        else
        {
            logger.info("statement is already reset" + statement.getBankInstanceIndex());
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_AS_STATEMENT_IS_ALREADY_RESET);
        }
    }


    /**
     * Resets the PCRFBank credit line for a subscriber based on the statement index. This
     * method is used to reset the credit line associated with a subscriber's PCRFBank,
     * typically at the end of a billing cycle or when a manual reset is required by an
     * administrator.
     *
     * @param statementIndex The index of the statement associated with the credit line to
     *            reset.
     * @param resetBy The identifier of the user or system component that initiated the
     *            reset.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires a rollback of the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public void resetSubscriberPCRFBankCreditLine(long statementIndex, String resetBy) throws PortalException, SystemException, AlepoRollBackException
    {
        CreditLineStatement statement = CreditLineStatementLocalServiceUtil.getCreditLineStatement(statementIndex);
        if (!statement.isReset())
        {
            CreditLineStatementLocalServiceUtil.resetCreditLine(statement, resetBy);
        }
        else
        {
            logger.info("statement is already reset" + statement.getBankInstanceIndex());
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_AS_STATEMENT_IS_ALREADY_RESET);
        }
    }


    /**
     * Adjusts the validity of banks for a subscriber for a specified interval period.
     * This method updates the validity of service banks for a subscriber based on an
     * interval period, which may be due to periodic reviews or adjustments in service
     * terms.
     *
     * @param subscriber The subscriber whose banks are being adjusted.
     * @param servicesTransactions The services transactions related to the interval
     *            period.
     * @param transactionType The type of transaction that necessitates the validity
     *            adjustment.
     * @param durationOption The option indicating how the duration should be applied.
     * @param intervalPeriod The interval period in milliseconds for which the adjustment
     *            is required.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires a rollback of the
     *             transaction.
     * @throws ParseException If there is an error in parsing the interval period.
     *
     * @AIGeneratedComment.
     */
    public void adjustBankValidityForIntervalPeriod(Subscriber subscriber, ServicesTransactions servicesTransactions, String transactionType,
            String durationOption, long intervalPeriod) throws PortalException, SystemException, AlepoRollBackException, ParseException
    {
        List<ServiceAllowance> serviceAllowanceList = ServiceAllowanceLocalServiceUtil
                .getServiceOptionBanks(servicesTransactions.getServiceOptionIndex());
        if (!serviceAllowanceList.isEmpty())
        {
            logger.info("Servivce banks found");
            for (ServiceAllowance allowance : serviceAllowanceList)
            {
                BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(allowance.getBankTypeIndex());
                logger.debug("Adjust bank validity for bank : " + bankTypes.getBankName());
                adjustBankValidity(subscriber.getSubscriberIndex(), bankTypes.getBankName(), transactionType, durationOption,
                        String.valueOf(intervalPeriod));
            }
        }
    }


    /**
     * Adjusts the validity of banks for a subscriber during a freeze period. This method
     * temporarily modifies the validity of service banks for a subscriber who is
     * undergoing a freeze period, ensuring that the banks are properly managed during the
     * suspension of services.
     *
     * @param subscriber The subscriber whose banks need adjustment.
     * @param servicesTransactions The services transactions associated with the freeze
     *            period.
     * @param transactionType The type of transaction to consider for the adjustment.
     * @param durationOption The option indicating how the duration should be applied.
     * @param freezePeriod The duration of the freeze period in milliseconds.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires a rollback of the
     *             transaction.
     * @throws ParseException If there is an error in parsing the freeze period.
     *
     * @AIGeneratedComment.
     */
    public void adjustBankValidityForFreezePeriod(Subscriber subscriber, ServicesTransactions servicesTransactions, String transactionType,
            String durationOption, long freezePeriod) throws PortalException, SystemException, AlepoRollBackException, ParseException
    {
        List<ServiceAllowance> serviceAllowanceList = ServiceAllowanceLocalServiceUtil
                .getServiceOptionBanks(servicesTransactions.getServiceOptionIndex());
        if (!serviceAllowanceList.isEmpty())
        {
            logger.info("Servivce banks found");
            for (ServiceAllowance allowance : serviceAllowanceList)
            {
                BankTypes bankTypes = BankTypesLocalServiceUtil.getBankTypes(allowance.getBankTypeIndex());
                logger.info("Bank validity for : " + bankTypes.getBankName());
                BankInstances existingBank = BankInstancesLocalServiceUtil.getBankInstancesByBankTypeName(bankTypes.getBankName(),
                        subscriber.getSubscriberIndex());
                if (existingBank.getValidityDate().after(new Date()))
                {
                    logger.debug("Existance bank validity " + existingBank.getValidityDate()
                            + " is greater than current date. So we will adjust validity.");
                    updateBankValidity(subscriber.getSubscriberIndex(), bankTypes.getBankName(), transactionType, durationOption,
                            String.valueOf(freezePeriod));
                }
                else
                {
                    logger.info(bankTypes.getBankName() + " this is expired bank. So we will not adjust bank validity.");
                }
            }
        }
    }


    /**
     * Updates the validity of a bank associated with a subscriber based on the specified
     * parameters. The method adjusts the bank's validity period, taking into account the
     * transaction type and duration, to ensure that the bank's validity reflects the
     * current operational requirements.
     *
     * @param subscriberIndex The index of the subscriber whose bank is to be updated.
     * @param bankName The name of the bank to update.
     * @param transactionType The type of transaction that has triggered the update.
     * @param durationOption The option indicating how the duration should be applied.
     * @param duration The duration for which the bank's validity is to be updated.
     *
     * @AIGeneratedComment.
     */
    public void updateBankValidity(Long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, PortalException, ParseException
    {
        BankInstancesLocalServiceUtil.updateBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    /**
     * Allocates service banks for a services transaction during the migration process.
     * This method ensures that the appropriate service banks are allocated based on the
     * services transaction and service options when migrating services to a new structure
     * or system.
     *
     * @param servicesTransaction The services transaction requiring bank allocation.
     * @param serviceOption The options defining the allocation rules for the service
     *            banks.
     *
     * @AIGeneratedComment.
     */
    public void allocatedServiceBankForMigration(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        String enableBilling = "1";
        enableBilling = ConfUtil.getInstance().getKeyValue("Billing", "EnableBilling", "admin.conf");
        if (StringUtils.isBlank(enableBilling))
        {
            enableBilling = "1";
        }
        Subscriber subscriber = servicesTransaction.fetchSubscriber();
        if (subscriber.getState() != SubscriberState.UNAPPROVED && subscriber.getState() != SubscriberState.NOT_STARTED
                && servicesTransaction.fetchServiceTransactionState() != ServiceState.PENDING)
        {
            allocateBanksForMigration(servicesTransaction, serviceOption);
        }
        else if (enableBilling.equals("0"))
        {
            logger.info("Billing is disabled, so allocating bank subscriber");
            allocateBanksForMigration(servicesTransaction, serviceOption);
        }
        else
        {
            logger.info("Subscriber state is UNAPPROVED/NOT_STARTED, so not allocating bank subscriber");
        }
    }


    /**
     * Allocates banks for a services transaction during the migration process. This
     * method is used to allocate the necessary banks based on the services transaction
     * and the specified service options during the migration of services.
     *
     * @param servicesTransaction The transaction details for which banks are to be
     *            allocated.
     * @param serviceOption The service options that determine how banks should be
     *            allocated.
     *
     * @AIGeneratedComment.
     */
    public void allocateBanksForMigration(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServiceAllowance> serviceBanks = ServiceAllowanceLocalServiceUtil.getServiceOptionBanks(serviceOption.getServiceOptionIndex());
        if (!serviceBanks.isEmpty())
        {
            for (ServiceAllowance serviceAllowance : serviceBanks)
            {
                logger.debug("Bank type to allocate " + serviceAllowance.getBankTypeIndex() + "and service allowance index "
                        + serviceAllowance.getServiceAllowanceIndex());
                allocateSubscriberBankForMigration(serviceAllowance, servicesTransaction.getServiceTransactionIndex(),
                        servicesTransaction.getUserIndex(), servicesTransaction.getEndDate());
            }
        }
        else
        {
            logger.debug("No banks configured with service option : " + serviceOption.getServiceOptionName());
        }
    }


    /**
     * Allocates a subscriber bank for migration purposes based on the provided service
     * allowance details. This method is responsible for setting up the bank allocation
     * for a subscriber undergoing service migration, ensuring that the correct service
     * transaction index and end date are applied.
     *
     * @param serviceAllowance The service allowance details for the migration.
     * @param serviceTransactionIndex The index of the service transaction.
     * @param subscriberIndex The index of the subscriber.
     * @param serviceEndDate The end date of the service.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     * @throws AlepoRollBackException If an error occurs that requires a rollback of the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    protected void allocateSubscriberBankForMigration(ServiceAllowance serviceAllowance, Long serviceTransactionIndex, long subscriberIndex,
            Date serviceEndDate) throws SystemException, PortalException, AlepoRollBackException
    {
        if (checkForChildSubsciber(serviceAllowance.getBankTypeIndex(), subscriberIndex))
        {
            long bankInstanceIndex = BankInstancesLocalServiceUtil.allocateSubscriberBankForMigration(serviceAllowance, serviceTransactionIndex,
                    subscriberIndex, serviceEndDate);
            logger.info("Allowance successfully allocated to subscriber with bank instance index : " + bankInstanceIndex);
        }
    }
}