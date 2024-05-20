/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.pc.constants.FeeCategoryConstants;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.exception.NoSuchServicesException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.subscriber.action.utils.ServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.bonusPoint.RewardPointUtils;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.helper.ServiceRequestExecutionOrder;
import com.alepo.se.crm.subscriber.helper.ServiceRequestUtil;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.FreezeRequests;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.threadlocal.CanceledServiceOptionThreadLocal;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.StringJoiner;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * This class is service facade which perform service operation.
 * 
 * @author alepo
 */
public final class ServiceFacade
{

    /** The logger. */
    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    /** The Constant CANCEL_SERVICE. */
    private static final String CANCEL_SERVICE = "cancelService";
    private static final String DEPOSIT_WAIVER_AMOUNT = "DepositWaiverAmount";
    private static final String SETUPFEE_WAIVER_AMOUNT = "SetupFeeWaiverAmount";
    /** The Constant PURCHASE_SERVICE. */
    private static final String PURCHASE_SERVICE = "purchaseService";
    private String operation = StringPool.BLANK;
    private static final List<String> ADD_OPERATION_LIST = Arrays.asList(PipelineOperationsConstants.ADDSUBSCRIBER,
            PipelineOperationsConstants.ADDSUBSCRIBERMIGRATION);
    private DecimalFormat currencyFormat = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("currencyFormat"));


    private ServiceFacade()
    {
        // Default constructor
    }


    private ServiceFacade(String operation)
    {
        this.operation = operation;
    }


    public static ServiceFacade getInstance()
    {
        return new ServiceFacade();
    }


    public static ServiceFacade getInstance(String operation)
    {
        return new ServiceFacade(operation);
    }


    /**
     * Converts the request to compatible key/value pair of service request and purchases
     * the service.
     * 
     * @param ctx the ctx
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void purchaseServices(DelegateContext ctx) throws SystemException, PortalException, AlepoRollBackException
    {
        SubscriberState subscriberState = null;
        if (ctx.getOperationCode().equalsIgnoreCase(PURCHASE_SERVICE))
        {
            ctx.setValue("fromPurchaseServices", true);
        }
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        setExceQutionOrder(serviceRequests);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        setSubscriberState(subscriber);
        subscriberState = subscriber.getState();
        if (subscriberState == SubscriberState.UNAPPROVED)
        {
            ctx.setValue("skipBilling", true);
        }
        List<ServicesTransactions> purchasedTxns = new ArrayList<ServicesTransactions>();
        Map<Long, ServiceOptions> serviceOptMap = new HashMap<Long, ServiceOptions>();
        List<Long> serviceOptionsList = new ArrayList<>();
        StringJoiner servicesIndex = new StringJoiner(",");
        StringJoiner servicesTransactionIndex = new StringJoiner(",");
        StringJoiner serviceName = new StringJoiner(",");
        StringJoiner serviceOptionName = new StringJoiner(",");
        Set<String> ratingTokensSet = new HashSet<>();
        Set<String> providesTokensSet = new HashSet<>();
        Set<String> creditLimitTokenSet = new HashSet<>();
        SortedMap<String, Object> updatedChangedAttributes = new TreeMap<String, Object>();
        ArrayList<String> unableAddserviceList = new ArrayList<>();
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            serviceRequest.log(logger);
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
            String subscriberToken = "";
            subscriberToken = subscriber.getUsertokens();
            logger.info("Subscriber token " + subscriberToken);
            if (ADD_OPERATION_LIST.contains(ctx.getOperationCode()))
            {
                try
                {
                    ServiceOptionsLocalServiceUtil.validateServices(serviceOption, subscriberToken);
                }
                catch (AlepoRollBackException e)
                {
                    unableAddserviceList.add(serviceOption.getServiceName());
                    ctx.setValue("Message", "Unable to add service  [" + unableAddserviceList + "]. Required Token missing");
                    continue;
                }
            }
            serviceOptMap.put(serviceOption.getServiceOptionIndex(), serviceOption);
            serviceOptionsList.add(serviceOption.getServiceOptionIndex());
            serviceOption.validate();
            //
            ratingTokensSet.add(serviceOption.getRatingTokens());
            providesTokensSet.add(serviceOption.getProvidesTokens());
            creditLimitTokenSet.add(serviceOption.fetchCreditLimitToken());
            //
            ServicesTransactionsLocalServiceUtil.validatePLPService(subscriber, serviceOption, serviceRequest.getInputDataParameters());
            validateServicePurchaseCount(serviceOption, subscriber, ctx);
            // Following Method Query does not seem to check anything related to
            // subscribes service option
            // ServiceOptionsLocalServiceUtil.isServiceOptionAvailableToUser(serviceRequest.getServiceName(),
            // serviceRequest.getServiceOptionName(),
            // subscriber.getSubscriberIndex());
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.addServicesTransactions(subscriber, subscriberDetail,
                    serviceOption, serviceRequest.getInputDataParameters(), servicesTransactionIndex);
            //
            logger.info("Subscriber before setTokens:" + subscriber);
            SubscriberLocalServiceUtil.setTokens(subscriber, serviceOption);
            logger.info("Subscriber after setTokens:" + subscriber);
            //
            logger.info("Service purchased successfully with ServiceTransactionIndex " + serviceTransaction.getServiceTransactionIndex()
                    + " and valid upto " + serviceTransaction.getEndDate());
            // HERE WE PROCESS SERVICE FEE WAIVER AMOUNT
            processServiceWaivers(ctx, serviceRequest, serviceTransaction, serviceOption);
            servicesIndex.add(String.valueOf(serviceTransaction.getServiceIndex()));
            servicesTransactionIndex.add(String.valueOf(serviceTransaction.getServiceTransactionIndex()));
            serviceName.add(String.valueOf(serviceRequest.getServiceName()));
            serviceOptionName.add(String.valueOf(serviceRequest.getServiceOptionName()));
            double subscriberBalance = 0;
            List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
            logger.info("walletBanks previous " + walletBanks);
            if (!walletBanks.isEmpty())
            {
                BankInstances bankInstances = walletBanks.get(0);
                subscriberBalance = bankInstances.getBalance();
            }
            ServiceBankFacade.getInstance().allocatedServiceBank(serviceTransaction, serviceOption, subscriber, subscriberDetail);
            logger.info("Service purchased successfully " + serviceTransaction);
            List<BankInstances> walletBanksafterUpdate = subscriber.fetchWalletBanks();
            logger.info("walletBanks after " + walletBanksafterUpdate);
            if (ctx.getOperationCode().equalsIgnoreCase(PURCHASE_SERVICE)
                    || ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.ADDSUBSCRIBER))
            {
                if (ctx.getOperationCode().equalsIgnoreCase(PURCHASE_SERVICE))
                {
                    List<ServiceOptionsFees> serviceOptionsFees = ServiceOptionsFeesLocalServiceUtil
                            .findByServiceOption(serviceOption.getServiceOptionIndex());
                    if (serviceTransaction.fetchServiceTransactionState() == ServiceState.PENDING)
                    {
                        ctx.setValue("skipBilling", true);
                    }
                    long bonusPoint = RewardPointUtils.getRewardPoint(ctx);
                    if (bonusPoint > 0 && serviceTransaction.fetchServiceTransactionState() != ServiceState.PENDING)
                    {
                        RewardPointUtils.setRewardPointAndMakeStatement(bonusPoint, subscriberDetail.getUserIndex(),
                                RewardPointUtils.getComments(ctx), serviceOptionsList);
                    }
                    if (serviceOptionsFees != null && serviceOptionsFees.size() > 0)
                    {
                        for (ServiceOptionsFees fees : serviceOptionsFees)
                        {
                            FeesType feesType = FeesTypeLocalServiceUtil.getFeesType(fees.getFeeTypeIndex());
                            if (feesType != null)
                            {
                                updatedChangedAttributes.put(feesType.getName(), fees.getFeeAmount());
                            }
                        }
                    }
                    updatedChangedAttributes.put("Deposit Waiver", ctx.getValue("waiverDepositAmount"));
                    updatedChangedAttributes.put("Setup Waiver", ctx.getValue("setupFeeWaiverAmount"));
                }
                updatedChangedAttributes.putAll(serviceRequest.getInputDataParameters());
            }
            if (!walletBanksafterUpdate.isEmpty())
            {
                BankInstances bankInstances = walletBanksafterUpdate.get(0);
                double balance = bankInstances.getBalance();
                if (balance != subscriberBalance)
                {
                    SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
                    originalAttributes.put("Main Wallet Balance", subscriberBalance);
                    logger.info("old main balance " + subscriberBalance);
                    ctx.setValue("originalAttributes", originalAttributes);
                    SortedMap<String, Object> changedAttributes = new TreeMap<String, Object>();
                    changedAttributes.put("Main Wallet Balance", balance);
                    logger.info("new main balance " + balance);
                    ctx.setValue("changedAttributes", changedAttributes);
                }
            }
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            purchasedTxns.add(serviceTransaction);
        }
        if (ctx.getOperationCode().equalsIgnoreCase(PURCHASE_SERVICE)
                || ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.ADDSUBSCRIBER))
        {
            Object changedAttributesObject = ctx.getValue("changedAttributes");
            if (changedAttributesObject != null)
            {
                updatedChangedAttributes.putAll((SortedMap<String, Object>) changedAttributesObject);
            }
            ctx.setValue("changedAttributes", updatedChangedAttributes);
        }
        Date endDate = validateAndGetUserExpirationDate(subscriber, purchasedTxns, serviceOptMap);
        calculateToken(subscriber, ratingTokensSet, providesTokensSet, creditLimitTokenSet);
        logger.info("Subscriber end date " + endDate);
        if (endDate != null)
        {
            subscriber.setExpiryDate(endDate);
        }
        //
        if (ADD_OPERATION_LIST.contains(ctx.getOperationCode()))
        {
            subscriber = SubscriberLocalServiceUtil.addSubscriber(subscriber);
            SubscriberDetailLocalServiceUtil.addSubscriberDetail(subscriberDetail);
        }
        else
        {
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        }
        ctx.setValue("servicesTransactionIndex", String.valueOf(servicesTransactionIndex));
        ctx.setValue("serviceIndex", String.valueOf(servicesIndex));
        ctx.setValue("serviceName", String.valueOf(serviceName));
        ctx.setValue("serviceOptionName", String.valueOf(serviceOptionName));
        //
        ctx.setValue("newObject", subscriber);
        ctx.setValue(Subscriber.class.getName(), subscriber);
        ctx.setValue(SubscriberDetail.class.getName(), subscriberDetail);
    }


    private void validateServicePurchaseCount(ServiceOptions serviceOption, Subscriber subscriber, DelegateContext ctx) throws AlepoRollBackException
    {
        if ((!serviceOption.getPerpetual() || !ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD))
                && !ADD_OPERATION_LIST.contains(ctx.getOperationCode()))
        {
            ServiceOptionsLocalServiceUtil.validatePurchaseCount(serviceOption, subscriber.getSubscriberIndex(), ctx.getDateStamp());
        }
    }


    private void setSubscriberState(Subscriber subscriber)
    {// if subscriber state is inactive then only below block get executed
     // TODO: Subscriber detail record being read for getting getState
        if (subscriber.getState() == SubscriberState.INACTIVE)
        {
            subscriber.setUserActive(true);
            subscriber.setBarringStatus(SubscriberState.UNAPPROVED.getIntValue());
            // subscriber.calculateAndSetSubscriberRatingTokens(serviceOption);
            // subscriber.calculateAndSetSubscriberTokens(serviceOption);
        }
    }


    private void calculateToken(Subscriber subscriber, Set<String> ratingTokensSet, Set<String> providesTokensSet, Set<String> creditLimitTokenSet)
    {
        String ratingTokens = ratingTokensSet.stream().filter(pr -> pr != null || StringUtils.isNotEmpty(pr)).collect(Collectors.joining(","));
        String providesTokens = providesTokensSet.stream().filter(pr -> pr != null || StringUtils.isNotEmpty(pr)).collect(Collectors.joining(","));
        String creditLimitToken = creditLimitTokenSet.stream().filter(pr -> pr != null || StringUtils.isNotEmpty(pr))
                .collect(Collectors.joining(","));
        subscriber.calculateAndSetSubscriberRatingTokens(ratingTokens);
        subscriber.calculateAndSetSubscriberTokens(providesTokens, creditLimitToken);
    }


    private Date validateAndGetUserExpirationDate(Subscriber subscriber, List<ServicesTransactions> purchasedTxns,
            Map<Long, ServiceOptions> serviceOptMap) throws SystemException, PortalException, AlepoRollBackException
    {
        return subscriber.getType() == SubscriberType.CYCLIC ? null : calculatePrepaidSubscriberEnDate(subscriber, purchasedTxns, serviceOptMap);
    }


    private Date calculatePrepaidSubscriberEnDate(Subscriber subscriber, List<ServicesTransactions> purchasedTxns,
            Map<Long, ServiceOptions> serviceOptMap) throws SystemException, PortalException, AlepoRollBackException
    {
        if (ADD_OPERATION_LIST.contains(DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode()))
        {
            List<ServicesTransactions> listOfActiveTransactions = new ArrayList<ServicesTransactions>();
            List<ServicesTransactions> listOfTransactionsWithDriveAccountValidity = purchasedTxns.stream().filter(txn -> {
                boolean value = serviceOptMap.get(Long.valueOf(String.valueOf(txn.getServiceOptionIndex()))).isDriveAccountValidity();
                if (!value)
                {
                    listOfActiveTransactions.add(txn);
                }
                return value;
            }).collect(Collectors.toList());
            return listOfTransactionsWithDriveAccountValidity.size() > 0
                    ? getMaxEndDate(listOfTransactionsWithDriveAccountValidity)
                    : (listOfActiveTransactions.size() > 0 ? getMaxEndDate(listOfActiveTransactions) : null);
        }
        return calculatePrepaidSubEndDateFromDB(subscriber);
    }


    private Date calculatePrepaidSubEndDateFromDB(Subscriber subscriber) throws SystemException, PortalException, AlepoRollBackException
    {
        Date expirationDateForUser = null;
        List<ServicesTransactions> listOfTransactionsWithDriveAccountValidity = ServicesTransactionsLocalServiceUtil
                .getTxnsByDriveAccountValidity(subscriber);
        Date maxTxnEndDate = null;
        if (listOfTransactionsWithDriveAccountValidity.size() > 0)
        {
            logger.info("multiple txns with drive account validity found");
            // As we are checking it after adding servicetransactions , we should get it
            // in the following result.
            // listOfTransactionsWithDriveAccountValidity.add(servicetxn);
            maxTxnEndDate = getMaxEndDate(listOfTransactionsWithDriveAccountValidity);
        }
        else
        {
            List<ServicesTransactions> activeTxns = ServicesTransactionsLocalServiceUtil
                    .getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            maxTxnEndDate = activeTxns.size() > 0 ? getMaxEndDate(activeTxns) : null;
        }
        expirationDateForUser = maxTxnEndDate != null ? getExpirationDateForUser(subscriber, maxTxnEndDate) : null;
        return expirationDateForUser;
    }


    private Date getMaxEndDate(List<ServicesTransactions> srcTxnsList)
    {
        Comparator<ServicesTransactions> dateComparator = Comparator.comparing(ServicesTransactions::getEndDate);
        ServicesTransactions maxDateTxn = srcTxnsList.stream().filter(txn -> txn.getEndDate() != null).max(dateComparator).get();
        return maxDateTxn.getEndDate();
    }


    private Date getExpirationDateForUser(Subscriber subscriber, Date serviceEndDate) throws PortalException, SystemException
    {
        Date endDate = serviceEndDate;
        logger.info("Setting subscriber end date");
        logger.debug("Old subscriber end date " + subscriber.getExpiryDate());
        Date subExpiryDate = subscriber.getExpiryDate();
        if (subExpiryDate == null || (subExpiryDate != null && !endDate.equals(subExpiryDate) && endDate.after(subExpiryDate)))
        {
            return endDate;
        }
        else
        {
            return subExpiryDate;
        }
    }


    // processServiceWaivers will apply waivers if provided on service option fees
    private void processServiceWaivers(DelegateContext ctx, ServiceRequest serviceRequest, ServicesTransactions serviceTransaction,
            ServiceOptions serviceOption) throws AlepoRollBackException, SystemException
    {
        long contractIndex = 0;
        if (ctx.containsKey("contractIndex"))
        {
            contractIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex")));
        }
        String waiverDepositAmount = getWaiverDepositAmount(serviceTransaction, serviceRequest, ctx);
        ctx.setValue("waiverDepositAmount", waiverDepositAmount);
        String setupFeeWaiverAmount = getSetupFeeWaiverAmount(serviceTransaction, serviceRequest, ctx);
        ctx.setValue("setupFeeWaiverAmount", setupFeeWaiverAmount);
        // PROCESSING DEPOSIT WAIVER AMOUNT
        ServicesTransactionsLocalServiceUtil.processServiceDepositAmount(serviceTransaction, serviceOption, waiverDepositAmount, contractIndex);
        // PROCESSING SET UP WAIVER AMOUNT
        ServicesTransactionsLocalServiceUtil.processServiceSetupFeeAmount(serviceTransaction, serviceOption, setupFeeWaiverAmount, contractIndex);
    }


    public String getWaiverDepositAmount(ServicesTransactions serviceTransaction, ServiceRequest serviceRequest, DelegateContext ctx)
            throws AlepoRollBackException, SystemException
    {
        logger.info("Fetching deposit service options fees for service option index: " + serviceTransaction.getServiceOptionIndex());
        // Retrieve deposit service options fees list
        List<ServiceOptionsFees> depositServiceOptionsFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeCategory(
                serviceTransaction.getServiceOptionIndex(), FeeCategoryConstants.FeeCategory.DEPOSIT_FEE.getCategory());
        // If no deposit service options fees found, return an empty string
        if (depositServiceOptionsFeesList.isEmpty())
        {
            logger.info("No deposit service options fees found.");
            return "";
        }
        // Initialize JSON arrays to store deposit waiver and deposit fee details
        JSONArray depositWaiverFeeArray = JSONFactoryUtil.createJSONArray();
        JSONArray depositFeeArray = JSONFactoryUtil.createJSONArray();
        // Iterate through each service option fee
        for (ServiceOptionsFees optionFee : depositServiceOptionsFeesList)
        {
            logger.debug("Processing option fee with fee type index: " + optionFee.getFeeTypeIndex());
            JSONObject fee = JSONFactoryUtil.createJSONObject();
            FeesType feeType = fetchFeesType(optionFee.getFeeTypeIndex());
            // If fee type is null, continue to the next iteration
            if (feeType == null)
            {
                logger.error("Fee type not found for fee type index: " + optionFee.getFeeTypeIndex());
                continue;
            }
            // Populate deposit fee details in JSON
            fee.put("feeTypeIndex", optionFee.getFeeTypeIndex());
            fee.put("feeAmount", currencyFormat.format(optionFee.getFeeAmount()));
            fee.put("feeName", feeType.getName());
            fee.put("glCode", feeType.getGlCode());
            depositFeeArray.put(fee);
            JSONObject waiverFee = JSONFactoryUtil.createJSONObject();
            String waiverDepositServiceKey = serviceRequest.getServiceName() + StringPool.UNDERLINE + DEPOSIT_WAIVER_AMOUNT + StringPool.UNDERLINE
                    + feeType.getName();
            // Check if waiver amount is available in context for the current fee
            if (ctx.containsKey(waiverDepositServiceKey) && StringUtils.isNotBlank(ctx.getStringValue(waiverDepositServiceKey))
                    && GetterUtil.getFloat((String) ctx.getValue(waiverDepositServiceKey)) > 0)
            {
                checkWaiverAllowedForCurrentRole(serviceRequest, ctx);
                float waiverAmount = GetterUtil.getFloat(ctx.getStringValue(waiverDepositServiceKey), 0);
                waiverFee.put("feeTypeIndex", optionFee.getFeeTypeIndex());
                waiverFee.put("feeAmount", currencyFormat.format(waiverAmount));
                waiverFee.put("feeName", feeType.getName());
                waiverFee.put("glCode", feeType.getGlCode());
                logger.debug("Waiver fee details for fee name " + feeType.getName() + ". Contents: " + waiverFee.toString());
                depositWaiverFeeArray.put(waiverFee);
            }
        }
        // Set deposit fee details to the service transaction
        serviceTransaction.setDeposit(depositFeeArray.toString());
        // If no deposit waiver fees are applicable, return an empty string
        if (depositWaiverFeeArray.length() == 0)
        {
            logger.info("No deposit waiver fees found.");
            return "";
        }
        logger.debug("Deposit Waiver fees processed successfully.");
        // Return deposit waiver fees as a JSON string
        return depositWaiverFeeArray.toString();
    }


    public String getSetupFeeWaiverAmount(ServicesTransactions serviceTransaction, ServiceRequest serviceRequest, DelegateContext ctx)
            throws AlepoRollBackException, SystemException
    {
        logger.info("Fetching setup service options fees for service option: " + serviceTransaction.getServiceOptionIndex());
        // Retrieve setup service options fees list
        List<ServiceOptionsFees> setUpServiceOptionsFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeCategory(
                serviceTransaction.getServiceOptionIndex(), FeeCategoryConstants.FeeCategory.SERVICE_SETUP_FEE.getCategory());
        // If no setup service options fees found, return an empty string
        if (setUpServiceOptionsFeesList.isEmpty())
        {
            logger.info("No setup fees found for service option: " + serviceTransaction.getServiceOptionIndex());
            return "";
        }
        // Initialize JSON array to store setup fee waiver details
        JSONArray setUpWaiverFeeArray = JSONFactoryUtil.createJSONArray();
        // Iterate through each setup service option fee
        for (ServiceOptionsFees optionFee : setUpServiceOptionsFeesList)
        {
            logger.debug("Processing option fee with fee type index: " + optionFee.getFeeTypeIndex());
            FeesType feeType = fetchFeesType(optionFee.getFeeTypeIndex());
            // If fee type is null, continue to the next iteration
            if (feeType == null)
            {
                logger.error("Fee type not found for fee type index: " + optionFee.getFeeTypeIndex());
                continue;
            }
            JSONObject waiverFee = JSONFactoryUtil.createJSONObject();
            String waiverSetUpServiceKey = serviceRequest.getServiceName() + StringPool.UNDERLINE + SETUPFEE_WAIVER_AMOUNT + StringPool.UNDERLINE
                    + feeType.getName();
            // Check if waiver amount is available in context for the current fee
            if (ctx.containsKey(waiverSetUpServiceKey) && StringUtils.isNotBlank(ctx.getStringValue(waiverSetUpServiceKey))
                    && GetterUtil.getFloat((String) ctx.getValue(waiverSetUpServiceKey)) > 0)
            {
                checkWaiverAllowedForCurrentRole(serviceRequest, ctx);
                float waiverAmount = GetterUtil.getFloat(ctx.getStringValue(waiverSetUpServiceKey), 0);
                waiverFee.put("feeTypeIndex", optionFee.getFeeTypeIndex());
                waiverFee.put("feeAmount", currencyFormat.format(waiverAmount));
                waiverFee.put("feeName", feeType.getName());
                waiverFee.put("glCode", feeType.getGlCode());
                logger.debug("Waiver fee details for fee name " + feeType.getName() + ". Contents: " + waiverFee.toString());
                setUpWaiverFeeArray.put(waiverFee);
            }
        }
        // If no setup fee waiver fees are applicable, return an empty string
        if (setUpWaiverFeeArray.length() == 0)
        {
            logger.info("No setup waiver fees found.");
            return "";
        }
        logger.debug("Set up Waiver fees processed successfully.");
        // Return set up waiver fees as a JSON string
        return setUpWaiverFeeArray.toString();
    }


    /**
     * Retrieves a FeesType object using the provided index from the local service
     * utility. If there is no FeesType found or an error occurs, it logs the error and
     * returns null.
     *
     * @param feeTypeIndex The index of the FeesType to retrieve.
     * @return A FeesType object if found, otherwise null.
     */
    private FeesType fetchFeesType(long feeTypeIndex)
    {
        FeesType feesType = null;
        try
        {
            feesType = FeesTypeLocalServiceUtil.getFeesType(feeTypeIndex);
        }
        catch (PortalException e)
        {
            logger.error("Error retrieving fees type for the fee type index - " + feeTypeIndex + " : " + e.getMessage());
        }
        return feesType;
    }


    private void checkWaiverAllowedForCurrentRole(ServiceRequest serviceRequest, DelegateContext ctx) throws AlepoRollBackException
    {
        User user = ctx.getUser();
        List<Role> userRoles = user.getRoles();
        StringBuilder queryString = new StringBuilder();
        queryString.append(SqlQueriesUtil.getInstance().getQuery("WAIVERALLOWEDFORCURRENTROLE.LIST"));
        logger.debug("Executing Query : WAIVERALLOWEDFORCURRENTROLE.LIST : " + queryString.toString());
        for (Role userRole : userRoles)
        {
            String roleName = userRole.getName();
            logger.info("User current role : " + roleName);
            try
            {
                List<Object> fieldPermission = CustomQueryLocalServiceUtil.queryResultSet(queryString.toString().replace("[ROLE_NAME]", roleName), 1);
                if (fieldPermission != null && !(fieldPermission.get(0).toString()).equals("0"))
                {
                    logger.info("current role has no permission to process waiver deposit .");
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_USER_ROLE_NOT_ALLOWED_TO_WAIVER_DEPOSIT);
                }
                logger.info("current role has permission to process waiver deposit." + roleName);
            }
            catch (SystemException e)
            {
                logger.error("No role exists : " + roleName);
                logger.trace(e);
            }
        }
    }


    private void checkSetupFeeWaiverAllowedForCurrentRole(ServiceRequest serviceRequest, DelegateContext ctx) throws AlepoRollBackException
    {
        User user = ctx.getUser();
        List<Role> userRoles = user.getRoles();
        StringBuilder queryString = new StringBuilder();
        queryString.append(SqlQueriesUtil.getInstance().getQuery("SETUPFEEWAIVERALLOWEDFORCURRENTROLE.LIST"));
        logger.debug("Executing Query : SETUPFEEWAIVERALLOWEDFORCURRENTROLE.LIST : " + queryString.toString());
        for (Role userRole : userRoles)
        {
            String roleName = userRole.getName();
            logger.info("User current role : " + roleName);
            try
            {
                List<Object> fieldPermission = CustomQueryLocalServiceUtil.queryResultSet(queryString.toString().replace("[ROLE_NAME]", roleName), 1);
                if (fieldPermission != null && !(fieldPermission.get(0).toString()).equals("0"))
                {
                    logger.info("current role has no permission to process waiver setup fee .");
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_USER_ROLE_NOT_ALLOWED_TO_WAIVER_SETUPFEE);
                }
                logger.info("current role has permission to process waiver setup fee ." + roleName);
            }
            catch (SystemException e)
            {
                logger.error("No role exists : " + roleName);
                logger.trace(e);
            }
        }
    }


    /**
     * This function sets the request in ascending order of compulsory to optional
     * 
     * 
     * @param serviceRequests the new exce qution order
     * @throws NoSuchServiceOptionsException the no such service options exception
     * @throws SystemException the system exception
     */
    public void setExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        Collections.sort(serviceRequests, new ServiceRequestExecutionOrder());
    }


    /**
     * This function is used to cancel services and banks before finalizing user.
     * 
     * @param ctx the ctx
     * @param users the users
     * @return the delegate response
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void finalizeSubscriberServices(DelegateContext ctx, Subscriber users) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> servicesTransactionsList = ServicesTransactionsLocalServiceUtil
                .getSubscriberNonCancelServices(users.getSubscriberIndex(), users.getProductIndex());
        logger.debug("list of ServicesTransactions for finalizing Subscriber" + servicesTransactionsList);
        for (ServicesTransactions servicesTransactions : servicesTransactionsList)
        {
            ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(servicesTransactions, servicesTransactions.fetchSubscriber(),
                    servicesTransactions.fetchServiceOption(), ctx.getDateStamp());
            SubscriberLocalServiceUtil.removeSubscriberTokens(users, servicesTransactions.fetchServiceOption());
            ServiceBankFacade.getInstance().cancelBank(servicesTransactions);
        }
        logger.info("Subscriber's service and banks cancelled before finalize.");
    }


    /**
     * This function is used to update subscriber service.
     * 
     * @param ctx the ctx
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public void updateService(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        Object changedAttributes = ctx.getValue("changedAttributes");
        SortedMap<String, Object> updatedChangedAttributes = new TreeMap<String, Object>();
        SortedMap<String, Object> originalAttributes = new TreeMap<String, Object>();
        if (changedAttributes != null)
        {
            updatedChangedAttributes.putAll((SortedMap<String, Object>) changedAttributes);
        }
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            long serviceTransactionIndex = Long.parseLong(serviceRequest.getServiceTransactionIndex());
            updatedChangedAttributes.putAll(serviceRequest.getInputDataParameters());
            if (ctx.getOperationCode().equalsIgnoreCase("updateSubscriberService"))
            {
                paramDifference(originalAttributes, updatedChangedAttributes, serviceTransactionIndex);
            }
            ServicesTransactionsLocalServiceUtil.updateServiceTransaction(serviceTransactionIndex, serviceRequest.getInputDataParameters(),
                    subscriber, subscriberDetail);
        }
        if (ctx.getOperationCode().equalsIgnoreCase("updateSubscriberService"))
        {
            ctx.setValue("changedAttributes", updatedChangedAttributes);
            ctx.setValue("originalAttributes", originalAttributes);
        }
    }


    /**
     * Param difference.
     *
     * @param originalAttributes the original attributes
     * @param updatedChangedAttributes the updated changed attributes
     * @param serviceTransactionIndex the service transaction index
     */
    private void paramDifference(SortedMap<String, Object> originalAttributes, SortedMap<String, Object> updatedChangedAttributes,
            long serviceTransactionIndex)
    {
        addOriginalParametersInContext(originalAttributes, serviceTransactionIndex);
        SortedMap<String, Object> map1 = new TreeMap<>(originalAttributes);
        SortedMap<String, Object> map2 = new TreeMap<>(updatedChangedAttributes);
        for (Map.Entry<String, Object> entry : map2.entrySet())
        {
            if (originalAttributes.containsKey(entry.getKey())
                    && String.valueOf(originalAttributes.get(entry.getKey())).equals(String.valueOf(entry.getValue())))
            {
                originalAttributes.remove(entry.getKey());
            }
        }
        for (Map.Entry<String, Object> entry : map1.entrySet())
        {
            if (updatedChangedAttributes.containsKey(entry.getKey())
                    && String.valueOf(updatedChangedAttributes.get(entry.getKey())).equals(String.valueOf(entry.getValue())))
            {
                updatedChangedAttributes.remove(entry.getKey());
            }
        }
        logger.info(" originalAttributes " + originalAttributes);
        logger.info(" updatedChangedAttributes " + updatedChangedAttributes);
    }


    /**
     * Adds the original parameters in context.
     *
     * @param originalAttributes the original attributes
     * @param serviceTransactionIndex the service transaction index
     */
    private void addOriginalParametersInContext(SortedMap<String, Object> originalAttributes, long serviceTransactionIndex)
    {
        try
        {
            ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            if (servicesTransaction != null)
            {
                ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil
                        .getServiceOptions(Long.valueOf(servicesTransaction.getServiceOptionIndex()));
                if (serviceOption != null)
                {
                    Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
                    if (serviceParamMap != null)
                    {
                        Map<String, Method> servicesTransactionsImplMethodMap = AjaxHelper.getGetterMethods(ServicesTransactions.class);
                        for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
                        {
                            String storeValueIn = entry.getValue().getStoreValueIn();
                            if (!StringUtils.isEmpty(storeValueIn) && storeValueIn.toUpperCase().startsWith("SERVICESTRANSACTIONS"))
                            {
                                String[] values = storeValueIn.split("\\.");
                                String columnName = values[1];
                                if (!StringUtils.isEmpty(columnName))
                                {
                                    Object object = servicesTransaction;
                                    Method pkMethod = servicesTransactionsImplMethodMap.get(columnName);
                                    Object value = pkMethod.invoke(object);
                                    originalAttributes.put(entry.getValue().getParameterName(), value);
                                }
                            }
                        }
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
        }
    }


    /**
     * Process renew subscriber service.
     * 
     * @param ctx the ctx
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void processRenewSubscriberService(DelegateContext ctx) throws PortalException, SystemException, AlepoRollBackException
    {
        long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
        logger.info("Service Transaction : " + servicesTransactionIndex);
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex);
        Subscriber subscriber = serviceTransaction.fetchSubscriber();
        renewSubscriberService(serviceTransaction);
        resetAllSubscriberAndServiceTokens(subscriber, serviceTransaction);
    }


    /**
     * Renew subscriber service.
     * 
     * @param serviceTransaction the service transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void renewSubscriberService(ServicesTransactions serviceTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber subscriber = serviceTransaction.fetchSubscriber();
        ServiceOptions serviceOption = serviceTransaction.fetchServiceOption();
        ServicesTransactions updatedServiceTransaction = ServicesTransactionsLocalServiceUtil.renewServiceTransaction(serviceTransaction,
                serviceOption, subscriber);
        ServiceBankFacade.getInstance().allocatedServiceBank(updatedServiceTransaction, serviceOption);
        logger.info("Bank allocation is done. So need to reset subscriber accumulated usage.");
        BankInstancesLocalServiceUtil.updateAccumulatedUsage(subscriber.getSubscriberIndex());
        logger.info("Reset subscriber accumulated usage.");
    }


    // this method is introduced for switchPLanEOP
    public void processSubscriberBanksRenew(DelegateContext ctx) throws PortalException, SystemException, AlepoRollBackException
    {
        long servicesTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"));
        logger.info("Service Transaction : " + servicesTransactionIndex);
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(servicesTransactionIndex);
        ServiceBankFacade.getInstance().allocateBanksForEOP(serviceTransaction, serviceTransaction.fetchServiceOption());
        logger.info("Bank allocation is done. So need to reset subscriber accumulated usage.");
        BankInstancesLocalServiceUtil.updateAccumulatedUsage(serviceTransaction, serviceTransaction.fetchServiceOption());
        logger.info("Reset subscriber accumulated usage.");
    }


    /**
     * Reset all subscriber and service tokens.
     * 
     * @param subscriber the subscriber
     * @param servicesTransaction the services transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void resetAllSubscriberAndServiceTokens(Subscriber subscriber, ServicesTransactions servicesTransaction)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions((long) servicesTransaction.getServiceOptionIndex());
        logger.debug("Subscriber service option : " + serviceOptions.getServiceOptionName());
        SubscriberLocalServiceUtil.setTokens(subscriber);
    }


    /**
     * This function is used to expire subscriber service and subscriber along with
     * subscriber bank.
     * 
     * @param serviceTransactionIndex the service transaction index
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void expireService(long serviceTransactionIndex) throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        ServiceOptionType OptionType = serviceTransaction.fetchServiceOption().getServiceOptionType();
        if (OptionType == ServiceOptionType.PERPETUAL)
        {
            logger.info("Perpetual service found.");
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_PERPETUAL_NOT_ALLOWED_TO_EXPIRE);
        }
        ServicesTransactionsLocalServiceUtil.expireService(serviceTransaction);
        logger.info("Expire Service successfully.");
        SubscriberLocalServiceUtil.expireSubscriber(serviceTransaction.fetchSubscriber(), serviceTransaction.fetchServiceOption());
        logger.info("Subscriber Expire successfully.");
        ServiceBankFacade serviceBankFace = ServiceBankFacade.getInstance();
        serviceBankFace.expireBank(serviceTransaction);
        logger.info("Bank Expiresuccessfully.");
    }


    /**
     * this function check given subscriber service index is fix validity then cancel
     * service.
     * 
     * @param serviceTransactionIndex the service transaction index
     * @param requestDateTime the request date time
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void cancelFixedValidityService(long serviceTransactionIndex, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        ServiceOptionType serviceOptionType = serviceTransaction.fetchServiceOption().getServiceOptionType();
        if (serviceOptionType == ServiceOptionType.FIXEDVALIDITY || serviceOptionType == ServiceOptionType.EXPIERAFTERCYCLES)
        {
            cancelServiceAndExpireSubscriber(serviceTransaction, requestDateTime);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_NOT_FIXED_VALIDITY_SERVICE);
        }
    }


    /**
     * this function cancel the fixed validity service give by billing, also invoke the
     * subscriber expire.
     * 
     * @param serviceTransaction the service transaction
     * @param requestDateTime the request date time
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    protected void cancelServiceAndExpireSubscriber(ServicesTransactions serviceTransaction, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException
    {
        cancelService(serviceTransaction, requestDateTime);
        SubscriberLocalServiceUtil.expireSubscriber(serviceTransaction.fetchSubscriber(), serviceTransaction.fetchServiceOption());
    }


    /**
     * Process for cancel old service.
     * 
     * @param ctx the ctx
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     */
    public void processForCancelOldService(DelegateContext ctx) throws AlepoRollBackException, SystemException, NumberFormatException, PortalException
    {
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        // there is will be one service to purchase one time
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            ServiceOptions serviceOptionPurchase = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
            Services servicesPurchase = ServicesLocalServiceUtil.getServices(serviceRequest.getServiceName());
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            long subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                    .getServiceRequestSubscriptionIdentifier(subscriber.getSubscriberIndex(), serviceRequest, servicesPurchase.getSubscriptionType());
            if (subscriptionIdentifier != 0)
            {
                List<ServicesTransactions> servicesTransactionList = ServicesTransactionsLocalServiceUtil
                        .getTransactionWithSameServiceAndDifferentServiceOption(subscriber, serviceOptionPurchase.getServiceIndex(),
                                (int) serviceOptionPurchase.getServiceOptionIndex(), ctx.getDateStamp(), subscriptionIdentifier);
                StringJoiner canceledServicesTransactionIndex = new StringJoiner(",");
                String operationName = ctx.getOperationCode();
                ctx.setValue("optionSwitch", "0");
                try
                {
                    if (servicesTransactionList != null && !servicesTransactionList.isEmpty()
                            && !PipelineOperationsConstants.CANCELSERVICE.equalsIgnoreCase(operationName))
                    {
                        // Setting operation Name cancel service as Provisioning scripts
                        // written are tightly coupled (logic is based on operation
                        // name)
                        ctx.setOperationCode(PipelineOperationsConstants.CANCELSERVICE);
                        // skip to reset subscriptionIdentifier as it is a purchase
                        // request of same service and different service option
                        ctx.setValue("skipResettingIdentifier", "true");
                        ctx.setValue("optionSwitch", "1");
                    }
                    for (ServicesTransactions servicesTransactions : servicesTransactionList)
                    {
                        invokeCancelService(servicesTransactions, servicesTransactions.fetchServiceOption(), true);
                        canceledServicesTransactionIndex.add(String.valueOf(servicesTransactions.getServiceTransactionIndex()));
                    }
                }
                finally
                {
                    ctx.setOperationCode(operationName);
                    logger.info("operation Name:" + operationName);
                }
                ctx.setValue("canceledServicesTransactionIndex", String.valueOf(canceledServicesTransactionIndex));
            }
            else
            {
                logger.info("subscriptionIdentifier is not available to cancel old service");
            }
        }
    }


    /**
     * Invoke cancel service.
     * 
     * @param servicesTransactions the services transactions
     * @param optionToPurchase the option to purchase
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    protected void invokeCancelService(ServicesTransactions servicesTransactions, ServiceOptions optionToPurchase)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        invokeCancelService(servicesTransactions, optionToPurchase, false);
    }


    /**
     * Invoke cancel service.
     * 
     * @param servicesTransactions the services transactions
     * @param optionToCancel the option to cancel
     * @param skipSettingTokens the skip setting tokens
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    protected void invokeCancelService(ServicesTransactions servicesTransactions, ServiceOptions optionToCancel, boolean skipSettingTokens)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException
    {
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil
                .getServiceOptions(Long.parseLong(servicesTransactions.getServiceOptionIndex() + ""));
        Services services = ServicesLocalServiceUtil.getServices(Long.parseLong(servicesTransactions.getServiceIndex() + ""));
        DelegateContext cancelServiceContext = new DelegateContext();
        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(servicesTransactions.getUserIndex());
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(servicesTransactions.getUserIndex());
        cancelServiceContext.setOperationCode(CANCEL_SERVICE);
        cancelServiceContext.setValue("subscriberIndex", servicesTransactions.getUserIndex());
        try
        {
            cancelServiceContext.setDateStamp(new Date());
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        cancelServiceContext.setValue("serviceName", services.getServiceName());
        cancelServiceContext.setValue("serviceOptionName", serviceOption.getServiceOptionName());
        cancelServiceContext.setValue("serviceTransactionIndex", String.valueOf(servicesTransactions.getServiceTransactionIndex()));
        cancelServiceContext.setValue("isPurchaseRequest", "true");
        cancelServiceContext.setValue("purchaseOptionIndex", optionToCancel.getServiceOptionIndex());
        cancelServiceContext.setValue("purchaseOptionName", optionToCancel.getServiceOptionName());
        cancelServiceContext.setValue(Subscriber.class.getName(), subscriber);
        cancelServiceContext.setValue(SubscriberDetail.class.getName(), subscriberDetail);;
        if (skipSettingTokens)
        {
            cancelServiceContext.setValue("skipSettingSubscriberTokens", "true");
        }
        ServiceFacade servicefacade = ServiceFacade.getInstance(cancelServiceContext.getOperationCode());
        DelegateResponse delegateResponse = servicefacade.cancelSubscriberService(cancelServiceContext);
        if (delegateResponse.getStatusCode() != 0)
        {
            throw new AlepoRollBackException(delegateResponse);
        }
    }


    /**
     * Cancel service.
     * 
     * @param serviceTransaction the service transaction
     * @param requestDateTime the request date time
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void cancelService(ServicesTransactions serviceTransaction, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(serviceTransaction, serviceTransaction.fetchSubscriber(),
                serviceTransaction.fetchServiceOption(), requestDateTime);
        ServiceBankFacade.getInstance().cancelBank(serviceTransaction);
    }


    /**
     * This method is validate the Update Service is not allowed for PLP service
     * 
     * @param serviceName
     * @throws AlepoRollBackException
     * @throws SystemException
     * @throws NoSuchServicesException
     */
    public void validateUpdateServiceByType(String serviceName) throws AlepoRollBackException, SystemException, NoSuchServicesException
    {
        Services service = ServicesLocalServiceUtil.getServices(serviceName);
        if (service.getServiceType() == 1)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FRIENDS_AND_FAMILY_SERVICE_NOT_ALLOWED_TO_UPDATE);
        }
    }


    public void cancelServiceEOP(DelegateContext ctx, ServicesTransactions serviceTransaction, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException
    {
        Subscriber sub = (Subscriber) ctx.getValue(Subscriber.class.getName());
        ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(serviceTransaction, sub, serviceTransaction.fetchServiceOption(),
                requestDateTime);
        SubscriberLocalServiceUtil.removeSubscriberTokens(sub, serviceTransaction.fetchServiceOption());
        CanceledServiceOptionThreadLocal.addServiceOptionIndex(serviceTransaction.fetchServiceOption().getServiceOptionIndex(),
                (long) serviceTransaction.getUserIndex());
        ServiceBankFacade.getInstance().cancelBank(serviceTransaction);
    }


    public List<ServicesTransactions> getServicesTransactionsByServiceIdentifier(String identifierKey, String identifierValue)
            throws SystemException, AlepoRollBackException, NoSuchServicesTransactionsException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
        return ServicesTransactionsLocalServiceUtil
                .getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
    }


    public String getServiceParameterValue(ServicesTransactions serviceTransaction, String serviceParameterName)
            throws SystemException, AlepoRollBackException
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber((long) serviceTransaction.getUserIndex());
            int serviceIndex = serviceTransaction.getServiceIndex();
            ServiceParameters serviceParameter = ServiceParametersLocalServiceUtil.findParameterServiceAndServiceOptions(serviceParameterName,
                    serviceIndex, serviceTransaction.getServiceOptionIndex());
            String storeValueIn = serviceParameter.getStoreValueIn();
            String tableName = storeValueIn.split("\\.")[0];
            String columnValue = storeValueIn.split("\\.")[1];
            if ("Subscriber".equalsIgnoreCase(tableName))
            {
                return String.valueOf(UIHelper.getValue(subscriber, columnValue));
            }
            else if ("SubscriberDetail".equalsIgnoreCase(tableName))
            {
                return String.valueOf(UIHelper.getValue(subscriber.fetchSubscriberDetail(), columnValue));
            }
            else if ("ServicesTransactions".equalsIgnoreCase(tableName))
            {
                return String.valueOf(UIHelper.getValue(serviceTransaction, columnValue));
            }
            else
            {
                throw new AlepoRollBackException(AdminErrorCodes.KEY_OBJECT_NOT_FOUND);
            }
        }
        catch (PortalException e)
        {
            logger.debug(e);
        }
        return StringPool.BLANK;
    }


    /**
     * This method FREEZE the subscriber active services.
     * 
     * <pre>
     * When extendValidity = true then
     *      We will extend the service validity.
     *      
     *      extendValidity = false
     *      We do not extend the service validity.
     * 
     * </pre>
     * 
     * @param subscriber
     * @param freezeRequests
     * @param extendValidity
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws ParseException
     */
    public void freezeServices(Subscriber subscriber, FreezeRequests freezeRequests, boolean extendValidity)
            throws PortalException, SystemException, AlepoRollBackException, ParseException
    {
        ServiceBankFacade serviceBankFace = ServiceBankFacade.getInstance();
        List<ServicesTransactions> activeTransactions = ServicesTransactionsLocalServiceUtil
                .getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getPIndex());
        long freezePeriod = DateUtil.daysBetween(freezeRequests.getStartFreezeDate(), freezeRequests.getEndFreezeDate());
        for (ServicesTransactions servicesTransactions : activeTransactions)
        {
            logger.debug("Freeze Extend validity flag : " + extendValidity);
            ServicesTransactionsLocalServiceUtil.freezeService(servicesTransactions, freezePeriod, extendValidity);
            if (extendValidity)
                serviceBankFace.adjustBankValidityForFreezePeriod(subscriber, servicesTransactions, "Credit", "Days", freezePeriod);
        }
    }


    /**
     * This method UNFREEZE the subscriber freeze services.
     * 
     * @param subscriber
     * @param freezeRequests
     * @param extendValidity
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws ParseException
     */
    public void unFreezeServices(Subscriber subscriber, FreezeRequests freezeRequests, boolean extendValidity)
            throws PortalException, SystemException, AlepoRollBackException, ParseException
    {
        ServiceBankFacade serviceBankFace = ServiceBankFacade.getInstance();
        List<ServicesTransactions> activeTransactions = ServicesTransactionsLocalServiceUtil
                .getFreezeServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getPIndex());
        long freezePeriod = DateUtil.daysBetween(new Date(), freezeRequests.getEndFreezeDate());
        for (ServicesTransactions servicesTransactions : activeTransactions)
        {
            logger.debug("UnFreeze Extend validity flag : " + extendValidity);
            ServicesTransactionsLocalServiceUtil.unFreezeService(servicesTransactions, freezePeriod, extendValidity);
            if (extendValidity)
                serviceBankFace.adjustBankValidityForFreezePeriod(subscriber, servicesTransactions, "Debit", "Days", freezePeriod);
        }
    }


    public void blockService(long serviceTransactionIndex) throws PortalException, SystemException
    {
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        servicesTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(servicesTransaction);
        servicesTransaction.setState(ServiceState.BLOCKED.getIntValue());
        servicesTransaction.setBarringStatus(1);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
    }


    public void unBlockService(long serviceTransactionIndex) throws PortalException, SystemException
    {
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        servicesTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(servicesTransaction);
        servicesTransaction.setState(ServiceState.ACTIVE.getIntValue());
        servicesTransaction.setBarringStatus(0);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
    }


    public void activateService(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        // Extracting subscription identifier index from context
        long subscriptionIdentifierIndex = GetterUtil.getLong((String) ctx.getValue("subscriptionIdentifierIndex"), 0);
        List<String> serviceTransactionIndexList;
        if (subscriptionIdentifierIndex > 0)
        {
            // Retrieving service transactions based on subscription identifier
            List<ServicesTransactions> serviceTransactionsList = ServicesTransactionsLocalServiceUtil
                    .getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifierIndex);
            serviceTransactionIndexList = ServiceRequestUtil.createOrderedServiceRequestFromTransactionList(serviceTransactionsList).stream()
                    .map(ServiceRequest::getServiceTransactionIndex).collect(Collectors.toList());
        }
        else
        {
            // Extracting service transaction indexes from context
            String[] serviceTransactionIndexesArray = ctx.getStringValue("serviceTransactionIndex").split(",");
            serviceTransactionIndexList = Arrays.asList(serviceTransactionIndexesArray);
        }
        // Initializing StringBuilder objects for accumulating data
        StringBuilder serviceIndexes = new StringBuilder();
        StringBuilder serviceTransactionIndexes = new StringBuilder();
        for (String serviceTransactionIndex : serviceTransactionIndexList)
        {
            long transactionIndex = Long.parseLong(serviceTransactionIndex);
            // Activating the service transaction
            serviceIndexes.append(",").append(activateService(ctx, transactionIndex));
            serviceTransactionIndexes.append(",").append(serviceTransactionIndex);
        }
        // Logging the activated service transactions
        logger.info("Activated the service transactions with the following index: " + serviceTransactionIndexes.substring(1));
        // Setting values back to context
        ctx.setValue("serviceIndex", serviceIndexes.substring(1));
        ctx.setValue("servicesTransactionIndex", serviceTransactionIndexes.substring(1));
    }


    private String activateService(DelegateContext ctx, long serviceTransactionIndex) throws PortalException, SystemException, AlepoRollBackException
    {
        /**
         * If billing policy of the selected plan/service is StartOnFirstConnect , then it
         * should put the service in suspended state (as that of for the not started plan)
         * , and in case the subscriber is already activated, then ?, otherwise activate
         * the service. TODO
         */
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        ServicesTransactionsLocalServiceUtil.activatServiceTransaction(servicesTransaction, subscriber);
        List<Long> serviceOptionList = new ArrayList<>();
        ServiceOptions serviceOption = servicesTransaction.fetchServiceOption();
        long serviceOptionidx = serviceOption.getServiceOptionIndex();
        if (serviceOption.getRewardPoint() > 0)
        {
            serviceOptionList.add(serviceOptionidx);
        }
        long bonusPoint = serviceOption.getRewardPoint();
        long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")), 0);
        RewardPointUtils.setRewardPointAndMakeStatement(bonusPoint, subscriberIndex, RewardPointUtils.getComments(ctx), serviceOptionList);
        ServiceBankFacade.getInstance().allocatedServiceBank(servicesTransaction, servicesTransaction.fetchServiceOption());
        return String.valueOf(servicesTransaction.getServiceIndex());
    }


    /**
     * This method allocates inventory to requested and dependent services.
     * 
     * @param ctx
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    public void allocateServiceInventory(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        long serviceTransactionIndex = GetterUtil.getLong((String) ctx.getValue("serviceTransactionIndex"), 0);
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions((long) servicesTransaction.getServiceOptionIndex());
        //
        ctx.setValue("service_" + serviceOption.getServiceName(), serviceOption.getServiceOptionName());
        ctx.setValue(serviceOption.getServiceName() + "_identifier", String.valueOf(serviceTransactionIndex));
        ctx.setValue(serviceOption.getServiceName() + "_Parameters", ctx.getValue("parameters"));
        //
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        if (!serviceRequests.isEmpty())
        {
            ServicesTransactionsLocalServiceUtil.updateServiceTransaction(Long.parseLong(serviceRequests.get(0).getServiceTransactionIndex()),
                    serviceRequests.get(0).getInputDataParameters(), subscriber, subscriberDetail);
        }
        else
        {
            throw new AlepoRollBackException(AdminErrorCodes.KEY_INVALID_DATA_RECEIVED);
        }
    }


    /**
     * This method will allocate inventory to only requested service.
     * 
     * @param ctx
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    public void allocateSingleServiceInventory(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        long serviceTransactionIndex = GetterUtil.getLong((String) ctx.getValue("serviceTransactionIndex"), 0);
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions((long) servicesTransaction.getServiceOptionIndex());
        //
        ctx.setValue("service_" + serviceOption.getServiceName(), serviceOption.getServiceOptionName());
        ctx.setValue(serviceOption.getServiceName() + "_identifier", String.valueOf(serviceTransactionIndex));
        ctx.setValue(serviceOption.getServiceName() + "_Parameters", ctx.getValue("parameters"));
        //
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        if (!serviceRequests.isEmpty())
        {
            ServicesTransactionsLocalServiceUtil.updateServiceTransaction(Long.parseLong(serviceRequests.get(0).getServiceTransactionIndex()),
                    serviceRequests.get(0).getInputDataParameters(), subscriber, subscriberDetail, false);
        }
        else
        {
            throw new AlepoRollBackException(AdminErrorCodes.KEY_INVALID_DATA_RECEIVED);
        }
    }


    /**
     * Method updates shared inventory to all services.
     * 
     * @param ctx
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    public void allocateSharedInventory(DelegateContext ctx) throws AlepoRollBackException, PortalException, SystemException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        List<ServicesTransactions> servicesTransactionList = ServicesTransactionsLocalServiceUtil
                .getServicesOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        for (Iterator iterator = servicesTransactionList.iterator(); iterator.hasNext();)
        {
            ServicesTransactions servicesTransactions = (ServicesTransactions) iterator.next();
            ServiceOptions serviceOption = servicesTransactions.fetchServiceOption();
            long serviceTransactionIndex = servicesTransactions.getServiceTransactionIndex();
            ctx.setValue("service_" + serviceOption.getServiceName(), serviceOption.getServiceOptionName());
            ctx.setValue(serviceOption.getServiceName() + "_identifier", String.valueOf(serviceTransactionIndex));
            ctx.setValue(serviceOption.getServiceName() + "_Parameters", ctx.getValue("parameters"));
            //
            List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
            if (!serviceRequests.isEmpty())
            {
                ServicesTransactionsLocalServiceUtil.processSharedInventory(serviceTransactionIndex, serviceRequests.get(0).getInputDataParameters(),
                        subscriber, subscriberDetail);
            }
            else
            {
                throw new AlepoRollBackException(AdminErrorCodes.KEY_INVALID_DATA_RECEIVED);
            }
        }
    }


    public DelegateResponse cancelSubscriberService(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            long subscriptionIdentifierIndex = GetterUtil.getLong((String) ctx.getValue("subscriptionIdentifierIndex"), 0);
            String serviceTransactionIndexValue = ctx.getStringValue("serviceTransactionIndex");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            // If serviceTransactionIndexes present in the request then cancel only those
            // service transactions
            List<ServicesTransactions> serviceTransactionsList = new ArrayList<>();
            if (!serviceTransactionIndexValue.isEmpty())
            {
                List<String> serviceTransactionIndexList = Arrays.asList(serviceTransactionIndexValue.split(","));
                for (String serviceTransactionIndex : serviceTransactionIndexList)
                {
                    ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil
                            .getServicesTransactions(Long.valueOf(serviceTransactionIndex));
                    serviceTransactionsList.add(servicesTransaction);
                }
            }
            // If the subscriptionIdentifierIndex is present in the request then cancel
            // all those services associated with that subscription identifier
            else if (subscriptionIdentifierIndex > 0)
            {
                serviceTransactionsList = ServicesTransactionsLocalServiceUtil
                        .getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifierIndex);
            }
            // This is traditional cancel request code , will work for old call
            else
            {
                ServiceUtil.convertServiceParametersForUpdateOrPurchase(ctx);
                List<ServiceRequest> serviceRequestList = ServiceRequestUtil.processContextAndValidate(ctx);
                List<String> serviceTransactionIndexList = serviceRequestList.stream().map(ServiceRequest::getServiceTransactionIndex)
                        .collect(Collectors.toList());
                for (String serviceTransactionIndex : serviceTransactionIndexList)
                {
                    ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil
                            .getServicesTransactions(Long.valueOf(serviceTransactionIndex));
                    serviceTransactionsList.add(servicesTransaction);
                }
            }
            cancelServicesForSubscriber(serviceTransactionsList, subscriber, ctx, response);
            updateServiceAndTransactionIndexesInContext(serviceTransactionsList, ctx);
        }
        catch (AlepoRollBackException e)
        {
            logger.trace(e);
            response.setStatus(operation, e);
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_TO_UPDATE_SERVICE, e.getMessage());
        }
        return response;
    }


    /**
     * Cancels a list of services for a subscriber.
     *
     * @param serviceTransactionsList List of services transactions to be cancelled
     * @param subscriber The subscriber for whom the services are to be cancelled
     * @param ctx The delegate context
     * @param response The delegate response
     * @throws SystemException the System exception
     * @throws PortalException the Portal exception
     * @throws AlepoRollBackException the Alepo Roll Back exception
     */
    private void cancelServicesForSubscriber(List<ServicesTransactions> serviceTransactionsList, Subscriber subscriber, DelegateContext ctx,
            DelegateResponse response) throws PortalException, SystemException, AlepoRollBackException
    {
        for (ServicesTransactions serviceTransaction : serviceTransactionsList)
        {
            // Check if external activation or cancellation is required & if the context
            // is internal
            if (serviceTransaction.fetchService().isExternalCancellationRequired()
                    && DelegateHandlerThreadLocal.getThreadObect().getContext().isInternal())
            {
                // Initiate external provisioning
                initiateExternalProvisioning(serviceTransaction, null, ctx);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_REQUEST_INITIATED_TO_OMS);
            }
            else
            {
                // Cancel a single service
                cancelSingleService(serviceTransaction, subscriber, ctx);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
        }
    }


    /**
     * Set comma separated transactionIndices to the context.
     * 
     * @param serviceTransactionsList
     * @param ctx
     */
    private void updateServiceAndTransactionIndexesInContext(List<ServicesTransactions> serviceTransactionsList, DelegateContext ctx)
    {
        if (serviceTransactionsList != null && !serviceTransactionsList.isEmpty())
        {
            String transactionIndices = serviceTransactionsList.stream()
                    .map((transaction) -> String.valueOf(transaction.getServiceTransactionIndex())).collect(Collectors.joining(","));
            String serviceIndices = serviceTransactionsList.stream().map((transaction) -> String.valueOf(transaction.getServiceIndex()))
                    .collect(Collectors.joining(","));
            logger.debug("service transaction indexes ... " + transactionIndices);
            logger.debug("service indexes ... " + serviceIndices);
            if (StringUtils.isNotEmpty(transactionIndices))
                ctx.setValue("servicesTransactionIndex", transactionIndices);
            if (StringUtils.isNotEmpty(serviceIndices))
                ctx.setValue("serviceIndex", serviceIndices);
        }
    }


    private void cancelSingleService(ServicesTransactions serviceTransaction, Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException
    {
        boolean isPurchaseOperation = GetterUtil.getBoolean((String) ctx.getValue("isPurchaseRequest", "false"), false);
        SortedMap<String, Object> parameterAttributesBeforeCancel = new TreeMap<String, Object>();
        SortedMap<String, Object> parameterAttributesAfterCancel = new TreeMap<String, Object>();
        addOriginalParametersInContext(parameterAttributesBeforeCancel, serviceTransaction.getServiceTransactionIndex());
        /**
         * Check If service is eligible to be cancelled
         */
        if (!isPurchaseOperation)
        {
            ServicesTransactionsLocalServiceUtil.validateIfServiceEligibleToCancel(serviceTransaction, ctx.getDateStamp());
        }
        BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(subscriber.getBillingPolicyIndex());
        /**
         * Setting ServiceBillState to 1 as service is already charged for auto approved
         * plan.
         */
        if (billingPolicy.isIsBillInAdvance())
        {
            serviceTransaction.setServiceBillState(1);
            logger.debug("Setting ServiceBillState to 1 as service is already charged for auto approved plan.");
        }
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        serviceFacade.cancelService(serviceTransaction, ctx.getDateStamp());
        if (ctx.getOperationCode().equalsIgnoreCase(CANCEL_SERVICE))
        {
            paramDifference(parameterAttributesAfterCancel, parameterAttributesBeforeCancel, serviceTransaction.getServiceTransactionIndex());
            ctx.setValue("originalAttributes", parameterAttributesBeforeCancel);
            ctx.setValue("changedAttributes", parameterAttributesAfterCancel);
        }
    }


    private boolean isExternalActionRequired(String subscriptionType, String actionType) throws PortalException, SystemException
    {
        logger.debug("Checking if external " + actionType + " is required.");
        boolean isExternalActionRequired = false;
        String workflowConfigKey = "SubscriptionTagsFor" + actionType + "WorkFlow";
        String tagsForWorkflowConf = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems", workflowConfigKey);
        if (StringUtils.isNotEmpty(tagsForWorkflowConf))
        {
            List<String> configuredTokenList = Arrays.asList(tagsForWorkflowConf.split(","));
            // Check if the subscription type is among the configured tokens
            if (configuredTokenList.contains(subscriptionType))
            {
                isExternalActionRequired = true;
            }
        }
        return isExternalActionRequired;
    }


    public boolean isExternalActivationRequired(String subscriptionType) throws PortalException, SystemException
    {
        return isExternalActionRequired(subscriptionType, "Activation");
    }


    public boolean isExternalCancellationRequired(String subscriptionType) throws PortalException, SystemException
    {
        return isExternalActionRequired(subscriptionType, "Cancellation");
    }


    /**
     * In case the provisioniong is to be triggered without persisting the
     * servicesTransaction object. e.g. OMS provisioning
     * 
     * @param servicesTransaction
     * @param serviceRequest
     * @param ctx
     * @throws AlepoRollBackException
     */
    public void initiateExternalProvisioning(ServicesTransactions servicesTransaction, ServiceRequest serviceRequest, DelegateContext ctx)
            throws AlepoRollBackException
    {
        try
        {
            /**
             * In case of cancel it only needs servicesTransactionIndex to be cancelled.
             * But in case of update service parameters from GUI should be copied into
             * servicesTransaction clone. So that servicesTransaction is not persisted but
             * given parameters be passed to OMS.
             */
            ServicesTransactions servicesTransactionsClone = servicesTransaction.deepClone();
            if (serviceRequest != null)
            {
                Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
                logger.debug(" servicesTransaction before cloning parameter " + servicesTransactionsClone);
                CopyParameterToTxnClone.mapServiceParameter(servicesTransactionsClone, serviceRequest.getInputDataParameters(),
                        servicesTransaction.fetchServiceOption(), subscriber, subscriberDetail);
                logger.debug(" servicesTransaction after cloning parameter " + servicesTransactionsClone);
            }
            servicesTransactionsClone.setState(ServiceState.PENDING.getIntValue());
            // TODO: resolve for pending service
            // ServiceTxnUpdateProvisioningAdvice advice = new
            // ServiceTxnUpdateProvisioningAdvice();
            // advice.serviceTxnUpdateProvisioningAdvice(null, servicesTransactionsClone);
            ctx.setValue("skipBilling", "true");
        }
        catch (Throwable e)
        {
            logger.error(e);
            throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_PROVISION_SERVICE);
        }
    }


    public boolean checkForAvailableServiceState(Subscriber subscriber, List<String> notAllowedStateList)
    {
        List<ServicesTransactions> txnList;
        boolean checkContents = false;
        try
        {
            txnList = ServicesTransactionsLocalServiceUtil.getServicesOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
            checkContents = txnList != null && !txnList.stream()
                    .filter(txnServices -> notAllowedStateList.stream()
                            .anyMatch(state -> state.equalsIgnoreCase(txnServices.fetchServiceTransactionState().toString())))
                    .collect(Collectors.toList()).isEmpty();
        }
        catch (PortalException | SystemException e)
        {
            logger.info(e.getMessage());
        }
        return checkContents;
    }


    /**
     * Converts the request to compatible key/value pair of service request and purchases
     * migration the service.
     * 
     * @param ctx the ctx
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void purchaseServicesMigration(DelegateContext ctx) throws SystemException, PortalException, AlepoRollBackException
    {
        ctx.setValue("isMigration", "true");
        List<ServiceRequest> serviceRequests = ServiceRequestUtil.processContextAndValidate(ctx);
        Subscriber subscriber = null;
        SubscriberDetail subscriberDetail = null;
        if (ctx.containsKey("subscriberIndex"))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
        }
        else if (ctx.containsKey("subscriberId"))
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
            ctx.setValue("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
            subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
        }
        StringJoiner servicesIndex = new StringJoiner(",");
        StringJoiner servicesTransactionIndex = new StringJoiner(",");
        for (ServiceRequest serviceRequest : serviceRequests)
        {
            serviceRequest.log(logger);
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceRequest.getServiceOptionName());
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.addServicesTransactions(subscriber, subscriberDetail,
                    serviceOption, serviceRequest.getInputDataParameters(), null);
            logger.info("Service purchased successfully with ServiceTransactionIndex " + serviceTransaction.getServiceTransactionIndex()
                    + " and valid upto " + serviceTransaction.getEndDate());
            long contractIndex = 0;
            if (ctx.containsKey("contractIndex"))
            {
                contractIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex")));
            }
            servicesIndex.add(String.valueOf(serviceTransaction.getServiceIndex()));
            servicesTransactionIndex.add(String.valueOf(serviceTransaction.getServiceTransactionIndex()));
            ServiceBankFacade.getInstance().allocatedServiceBankForMigration(serviceTransaction, serviceOption);
            logger.info("Service purchased successfully " + serviceTransaction);
        }
        ctx.setValue("servicesTransactionIndex", String.valueOf(servicesTransactionIndex));
        ctx.setValue("serviceIndex", String.valueOf(servicesIndex));
    }
}
