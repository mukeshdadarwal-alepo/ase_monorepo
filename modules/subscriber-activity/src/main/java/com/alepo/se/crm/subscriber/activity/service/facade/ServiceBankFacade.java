/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class ServiceBankFacade is used to perform operations associated with service banks
 * for a subscriber.
 */
public final class ServiceBankFacade
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(ServiceBankFacade.class.getName());


    /**
     * Instantiates a new service bank facade.
     */
    private ServiceBankFacade()
    {
    }


    @Deprecated
    public void allocatedServiceBank(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = servicesTransaction.fetchSubscriber();
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        allocatedServiceBank(servicesTransaction, serviceOption, subscriber, subscriberDetail);
    }


    /**
     * Allocates service banks to subscriber.
     * 
     * @param servicesTransaction the services transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    public void allocateBanks(ServicesTransactions servicesTransaction, ServiceOptions serviceOption)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = servicesTransaction.fetchSubscriber();
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        allocateBanks(servicesTransaction, serviceOption, subscriber, subscriberDetail);
    }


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
     * Validates whether the perpetual service contains bank.
     * 
     * @param serviceOption the service option
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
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
     * Allocates banks to the subscriber based on service allowance, service transaction
     * index and service end date.
     * 
     * @param serviceAllowance the service allowance
     * @param serviceTransactionIndex the service transaction index
     * @param subscriberIndex the subscriber index
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    @Deprecated
    protected void allocateSubscriberBank(ServiceAllowance serviceAllowance, Long serviceTransactionIndex, long subscriberIndex, Date serviceEndDate)
            throws SystemException, PortalException, AlepoRollBackException
    {
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        allocateSubscriberBank(serviceAllowance, serviceTransactionIndex, subscriber, serviceEndDate, subscriberDetail);
    }


    /**
     * Checks for child subscriber.
     * 
     * @param bankTypeIndex the bank type index
     * @param userIndex the user index
     * @return true, if successful
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the single instance of service bank facade.
     * 
     * @return single instance of ServiceBankFacade
     */
    public static ServiceBankFacade getInstance()
    {
        return new ServiceBankFacade();
    }


    /**
     * Cancels the bank.
     * 
     * @param servicesTransactions the services transactions
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException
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
     * Expires the bank when subscriber service get expired.
     * 
     * @param serviceTransaction the service transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Refills the subscriber bank.
     * 
     * @param refilBank
     * @return
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws AlepoCustomException
     * @throws PortalException
     * @throws ParseException
     */
    public long refillSubsciberBank(RefillBank refillBank, DelegateContext ctx)
            throws SystemException, AlepoRollBackException, AlepoCustomException, PortalException
    {
        BankInstances bankInstance = null;
        logger.info("refillBank object " + refillBank);
        long subscriberIndex = Long.parseLong(refillBank.getCrmSystemId());
        logger.debug("is subscriber have this bank of bank name " + refillBank.getBankName());
        BankInstances existingBank = BankInstancesLocalServiceUtil.getSubscriberBankByNameAndIndentifier(refillBank.getBankName(), subscriberIndex,
                refillBank.getServiceIdentifierName(), refillBank.getServiceIdentifierValue());
        recoverCreditLineIfFeeRecoveryPending(refillBank, ctx);
        if (existingBank != null)
        {
            bankInstance = BankInstancesLocalServiceUtil.refillExistingBank(subscriberIndex, refillBank, existingBank);
        }
        else
        {
            logger.info("creating new bank from refill bank name " + refillBank.getBankName());
            bankInstance = BankInstancesLocalServiceUtil.createNewBankFromRefill(subscriberIndex, refillBank);
        }
        return bankInstance.getBankInstanceIndex();
    }


    /**
     * recoverCreditLineIfFeeRecoveryPending for subscriber.
     * 
     * @param refilBank
     * @return
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws AlepoCustomException
     * @throws PortalException
     */
    public void recoverCreditLineIfFeeRecoveryPending(RefillBank refillBank, DelegateContext ctx)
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
                        return;
                    }
                }
                double amountToRecover = creditLineStatement.getChargeToRecover();
                logger.info(amountToRecover + " : amountToRecover");
                logger.info(chargeAmount + " : amount post for recovery");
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
            logger.error("Error occurred in fetching credit line: "+e.getMessage());
        }
        return creditLineStatement;
    }


    private boolean isMainWallet(BankTypes bankType)
    {
        if (bankType.isWalletBank() && StringUtils.isNotBlank(bankType.getCreditLimitTokenLabel())
                && bankType.getCreditLimitTokenLabel().equalsIgnoreCase("UBP"))
        {
            return true;
        }
        return false;
    }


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
     * Adjusts the bank validity based on bank name, transaction type and duration.
     * 
     * @param subscriberIndex
     * @param bankName
     * @param transactionType
     * @param durationOption
     * @param duration
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws ParseException
     */
    public void adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration,
            String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException, AlepoRollBackException, PortalException, ParseException
    {
        BankInstancesLocalServiceUtil.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration, serviceIdentifierName,
                serviceIdentifierValue);
    }


    public void adjustBankValidity(long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, PortalException, ParseException
    {
        BankInstancesLocalServiceUtil.adjustBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    /**
     * Posts the credit line if subscriber bank exists.
     * 
     * @param subscriberIndex
     * @param bankName
     * @param serviceIdentifireName
     * @param serviceIdentifireValue
     * @param creditLine
     * @param expiryDate
     * @param charge
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws PortalException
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
     * @param subscriber
     * @param intervalPeriod
     * @param serviceBankFace
     * @param servicesTransactions
     * @param transactionType
     * @param durationOption
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws ParseException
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
     * This function adjust only active bank validity.
     * 
     * @param subscriber
     * @param freezePeriod
     * @param serviceBankFace
     * @param servicesTransactions
     * @param transactionType
     * @param durationOption
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws ParseException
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
     * This method adjust the bank validity but not check the adjusted validity date with
     * current date.
     * 
     * @param subscriberIndex
     * @param bankName
     * @param transactionType
     * @param durationOption
     * @param duration
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws ParseException
     */
    public void updateBankValidity(Long subscriberIndex, String bankName, String transactionType, String durationOption, String duration)
            throws SystemException, AlepoRollBackException, PortalException, ParseException
    {
        BankInstancesLocalServiceUtil.updateBankValidity(subscriberIndex, bankName, transactionType, durationOption, duration);
    }


    /**
     * Allocates service banks to subscriber.
     * 
     * @param servicesTransaction the services transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Allocates banks to the subscriber based on service allowance, service transaction
     * index and service end date.
     * 
     * @param serviceAllowance the service allowance
     * @param serviceTransactionIndex the service transaction index
     * @param subscriberIndex the subscriber index
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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