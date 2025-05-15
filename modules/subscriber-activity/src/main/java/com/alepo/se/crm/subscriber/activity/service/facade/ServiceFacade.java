package com.alepo.se.crm.subscriber.activity.service.facade;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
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
import com.alepo.se.crm.subscriber.activity.processor.esim.EsimActivityUtil;
import com.alepo.se.crm.subscriber.activity.processor.switchproduct.eop.ManageServiceEOPRequestProcessor;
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
import com.alepo.se.utils.constants.StringPoolExt;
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
 * Encapsulates the logic for service-related operations within the system. This final
 * class provides a facade for various service operations such as purchase, validation,
 * and state management. It acts as an intermediary between the client code and the
 * underlying service logic. @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class ServiceFacade
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    private static final String CANCEL_SERVICE = "cancelService";
    private static final String DEPOSIT_WAIVER_AMOUNT = "DepositWaiverAmount";
    private static final String SETUPFEE_WAIVER_AMOUNT = "SetupFeeWaiverAmount";
    private static final String PURCHASE_SERVICE = "purchaseService";
    private String operation = StringPool.BLANK;
    private static final List<String> ADD_OPERATION_LIST = Arrays.asList(PipelineOperationsConstants.ADDSUBSCRIBER,
            PipelineOperationsConstants.ADDSUBSCRIBERMIGRATION);
    /**
     * The currency format pattern used for formatting monetary values. This field holds
     * the DecimalFormat initialized with the pattern specified in the application's
     * configuration, which is used throughout the ServiceFacade to ensure consistent
     * currency formatting. @AIGeneratedComment.
     */
    private DecimalFormat currencyFormat = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("currencyFormat"));


    /**
     * Constructs a new default ServiceFacade. This constructor initializes a new instance
     * of ServiceFacade with default settings. @AIGeneratedComment.
     */
    private ServiceFacade()
    {
        // Default constructor
    }


    /**
     * Constructs a new ServiceFacade with the specified operation. This constructor
     * initializes a new instance of ServiceFacade tailored to the provided operation
     * type.
     *
     * @param operation The operation type to be handled by this ServiceFacade
     *            instance. @AIGeneratedComment.
     */
    private ServiceFacade(String operation)
    {
        this.operation = operation;
    }


    /**
     * Retrieves a default instance of ServiceFacade. This method provides access to a
     * ServiceFacade instance with default configuration.
     *
     * @return A default instance of ServiceFacade. @AIGeneratedComment.
     */
    public static ServiceFacade getInstance()
    {
        return new ServiceFacade();
    }


    /**
     * Retrieves an instance of ServiceFacade for a specific operation. This method
     * provides access to a ServiceFacade instance configured to handle the given
     * operation type.
     *
     * @param operation The operation type for which the ServiceFacade instance is
     *            required.
     * @return An instance of ServiceFacade configured for the specified
     *         operation. @AIGeneratedComment.
     */
    public static ServiceFacade getInstance(String operation)
    {
        return new ServiceFacade(operation);
    }


    /**
     * Handles the purchase of services within a delegate context. This method
     * orchestrates the workflow of purchasing services, including validation, token
     * calculation, and state updates. It may throw exceptions if any step in the process
     * fails.
     *
     * @param ctx The delegate context that holds information relevant to the service
     *            purchase.
     * @throws SystemException If there is a system-level failure.
     * @throws PortalException If there is an issue specific to the portal environment.
     * @throws AlepoRollBackException If there is a need to roll back the transaction due
     *             to an error. @AIGeneratedComment.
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
            if (isESimService(serviceRequest))
            {
                EsimActivityUtil.processEsimInventoryAllocation(ctx, serviceRequest);
            }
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


    /**
     * Validates the number of service purchases against the allowed count. This method
     * checks if the subscriber has reached the limit of service purchases based on the
     * provided service options and throws an exception if the limit is exceeded.
     *
     * @param serviceOption The service options containing the purchase limits.
     * @param subscriber The subscriber whose service purchase count is to be validated.
     * @param ctx The delegate context for additional information.
     * @throws AlepoRollBackException If the purchase count exceeds the allowed
     *             limit. @AIGeneratedComment.
     */
    private void validateServicePurchaseCount(ServiceOptions serviceOption, Subscriber subscriber, DelegateContext ctx) throws AlepoRollBackException
    {
        if ((!serviceOption.getPerpetual() || !ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD))
                && !ADD_OPERATION_LIST.contains(ctx.getOperationCode()))
        {
            ServiceOptionsLocalServiceUtil.validatePurchaseCount(serviceOption, subscriber.getSubscriberIndex(), ctx.getDateStamp());
        }
    }


    /**
     * Sets the state of the subscriber based on specific business rules. This method
     * updates the subscriber's state attribute after evaluating the current state and any
     * other relevant data.
     *
     * @param subscriber The subscriber whose state is to be updated. @AIGeneratedComment.
     */
    private void setSubscriberState(Subscriber subscriber)
    {// if subscriber
     // state is inactive
     // then only below
     // block get
     // executed
     // TODO: Subscriber
     // detail record
     // being read for
     // getting
     // getState
        if (subscriber.getState() == SubscriberState.INACTIVE)
        {
            subscriber.setUserActive(true);
            subscriber.setBarringStatus(SubscriberState.UNAPPROVED.getIntValue());
            // subscriber.calculateAndSetSubscriberRatingTokens(serviceOption);
            // subscriber.calculateAndSetSubscriberTokens(serviceOption);
        }
    }


    /**
     * Calculates and updates the tokens associated with the subscriber. This method
     * processes the subscriber's information to determine the rating tokens, provided
     * tokens, and credit limit tokens, updating the respective sets.
     *
     * @param subscriber The subscriber whose tokens are to be calculated.
     * @param ratingTokensSet The set to be updated with rating tokens.
     * @param providesTokensSet The set to be updated with provided tokens.
     * @param creditLimitTokenSet The set to be updated with credit limit
     *            tokens. @AIGeneratedComment.
     */
    private void calculateToken(Subscriber subscriber, Set<String> ratingTokensSet, Set<String> providesTokensSet, Set<String> creditLimitTokenSet)
    {
        String ratingTokens = ratingTokensSet.stream().filter(pr -> pr != null || StringUtils.isNotEmpty(pr)).collect(Collectors.joining(","));
        String providesTokens = providesTokensSet.stream().filter(pr -> pr != null || StringUtils.isNotEmpty(pr)).collect(Collectors.joining(","));
        String creditLimitToken = creditLimitTokenSet.stream().filter(pr -> pr != null || StringUtils.isNotEmpty(pr))
                .collect(Collectors.joining(","));
        subscriber.calculateAndSetSubscriberRatingTokens(ratingTokens);
        subscriber.calculateAndSetSubscriberTokens(providesTokens, creditLimitToken);
    }


    /**
     * Validates and retrieves the expiration date for a subscriber's service based on
     * their transactions and service options. This method ensures the accuracy of the
     * expiration date calculation by validating the subscriber's details and the
     * associated service transactions.
     * 
     * @param subscriber The subscriber whose expiration date is being validated and
     *            retrieved.
     * @param purchasedTxns The list of service transactions to consider in the validation
     *            process.
     * @param serviceOptMap A map of service options that may affect the expiration date.
     * @return The validated expiration date for the subscriber's service.
     * @throws SystemException if a system-level error occurs during validation.
     * @throws PortalException if there is an issue with accessing subscriber details.
     * @throws AlepoRollBackException if a rollback is required due to a validation
     *             error. @AIGeneratedComment.
     */
    private Date validateAndGetUserExpirationDate(Subscriber subscriber, List<ServicesTransactions> purchasedTxns,
            Map<Long, ServiceOptions> serviceOptMap) throws SystemException, PortalException, AlepoRollBackException
    {
        return subscriber.getType() == SubscriberType.CYCLIC ? null : calculatePrepaidSubscriberEnDate(subscriber, purchasedTxns, serviceOptMap);
    }


    /**
     * Determines the end date for a prepaid subscriber's subscription based on purchased
     * transactions and service options. This method takes into account the transactions
     * made by the subscriber and the options of the services purchased to calculate the
     * subscription end date.
     * 
     * @param subscriber The prepaid subscriber in question.
     * @param purchasedTxns The list of service transactions made by the subscriber.
     * @param serviceOptMap A map of service options associated with the transactions.
     * @return The computed end date for the subscriber's subscription.
     * @throws SystemException if there is a system-level error during the calculation.
     * @throws PortalException if there is an issue accessing the subscriber information.
     * @throws AlepoRollBackException if a rollback is necessary due to a processing
     *             error. @AIGeneratedComment.
     */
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


    /**
     * Calculates the end date for a prepaid subscriber's subscription based on database
     * records. This method queries the database for transaction records related to the
     * subscriber and computes the subscription end date accordingly.
     * 
     * @param subscriber The prepaid subscriber whose subscription end date is to be
     *            calculated.
     * @return The calculated end date for the subscriber's prepaid subscription.
     * @throws SystemException if there is a system-level error during the database query.
     * @throws PortalException if there is an issue accessing the subscriber information.
     * @throws AlepoRollBackException if a rollback is necessary due to a processing
     *             error. @AIGeneratedComment.
     */
    private Date calculatePrepaidSubEndDateFromDB(Subscriber subscriber) throws SystemException, PortalException, AlepoRollBackException
    {
        Date expirationDateForUser = null;
        List<ServicesTransactions> listOfTransactionsWithDriveAccountValidity = ServicesTransactionsLocalServiceUtil
                .getTxnsByDriveAccountValidity(subscriber);
        Date maxTxnEndDate = null;
        if (listOfTransactionsWithDriveAccountValidity.size() > 0)
        {
            logger.info("multiple txns with drive account validity found");
            // As we are checking it after adding servicetransactions , we
            // should get it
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


    /**
     * Finds the maximum end date among a list of service transactions. This method is
     * used to determine the latest end date for a set of transactions, which can be used
     * to calculate subscription validity.
     * 
     * @param srcTxnsList The list of service transactions to evaluate.
     * @return The latest end date found among the service transactions, or null if the
     *         list is empty. @AIGeneratedComment.
     */
    private Date getMaxEndDate(List<ServicesTransactions> srcTxnsList)
    {
        Comparator<ServicesTransactions> dateComparator = Comparator.comparing(ServicesTransactions::getEndDate);
        ServicesTransactions maxDateTxn = srcTxnsList.stream().filter(txn -> txn.getEndDate() != null).max(dateComparator).get();
        return maxDateTxn.getEndDate();
    }


    /**
     * Determines the expiration date for a user's subscription based on the subscriber
     * details and a specified end date. This method calculates the date on which the
     * user's service is set to expire, considering the current subscription status and
     * the given end date.
     * 
     * @param subscriber The subscriber for whom the expiration date is to be calculated.
     * @param serviceEndDate The proposed end date for the service, which may influence
     *            the expiration date.
     * @return The calculated expiration date for the subscriber's service.
     * @throws PortalException if there is an issue accessing the subscriber information.
     * @throws SystemException if there is a system-level error during the calculation
     *             process. @AIGeneratedComment.
     */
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


    /**
     * Processes service waivers based on the given context, service request, transaction,
     * and options. This method handles the logic for applying waivers to service
     * transactions, considering the service options specified.
     * 
     * @param ctx The delegate context providing the necessary environment for processing.
     * @param serviceRequest The service request potentially containing waiver
     *            instructions.
     * @param serviceTransaction The service transaction to which waivers may be applied.
     * @param serviceOption The service options that may influence the waiver process.
     * @throws AlepoRollBackException if an error occurs that requires transaction
     *             rollback.
     * @throws SystemException if a system-level error prevents waiver
     *             processing. @AIGeneratedComment.
     */
    // processServiceWaivers will apply waivers if provided on service option
    // fees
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


    /**
     * Computes the deposit amount eligible for a waiver based on the service transaction
     * and request. The method assesses the transaction details and service request to
     * determine the waiver amount for the deposit.
     * 
     * @param serviceTransaction The service transaction associated with the deposit.
     * @param serviceRequest The service request that may include waiver criteria.
     * @param ctx The delegate context that provides additional data for calculation.
     * @return A string representing the waiver amount for the
     *         deposit. @AIGeneratedComment.
     */
    public String getWaiverDepositAmount(ServicesTransactions serviceTransaction, ServiceRequest serviceRequest, DelegateContext ctx)
            throws AlepoRollBackException, SystemException
    {
        // Retrieve deposit service options fees list
        List<ServiceOptionsFees> depositServiceOptionsFeesList = new ArrayList<>();
        String serviceNameKey = serviceRequest.getServiceName().concat("_serviceOptionIndex");
        if (serviceTransaction == null)
        {
            if (ctx.containsKey(serviceNameKey))
            {
                depositServiceOptionsFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeCategory(
                        Long.parseLong(ctx.getStringValue(serviceNameKey)), FeeCategoryConstants.FeeCategory.DEPOSIT_FEE.getCategory());
            }
        }
        else
        {
            depositServiceOptionsFeesList = ServiceOptionsFeesLocalServiceUtil.findByServiceOptionAndFeeCategory(
                    serviceTransaction.getServiceOptionIndex(), FeeCategoryConstants.FeeCategory.DEPOSIT_FEE.getCategory());
            logger.info("Fetching deposit service options fees for service option index: " + serviceTransaction.getServiceOptionIndex());
        }
        // If no deposit service options fees found, return an empty string
        if (depositServiceOptionsFeesList.isEmpty())
        {
            logger.info("No deposit service options fees found.");
            return "";
        }
        // Initialize JSON arrays to store deposit waiver and deposit fee
        // details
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
            // Check if waiver amount is available in context for the current
            // fee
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
        if (serviceTransaction != null)
        {
            serviceTransaction.setDeposit(depositFeeArray.toString());
        }
        else
        {
            ctx.setValue("depositObjectString", depositFeeArray.toString());
        }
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


    /**
     * Calculates the setup fee waiver amount for a given service transaction and request.
     * This method takes into account the specifics of the service transaction and any
     * applicable waivers that may be granted as part of the service request within the
     * given context.
     * 
     * @param serviceTransaction The service transaction for which the setup fee waiver is
     *            calculated.
     * @param serviceRequest The service request that may include waiver conditions.
     * @param ctx The delegate context with additional information for the calculation.
     * @return A string representing the calculated waiver amount. @AIGeneratedComment.
     */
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
            // Check if waiver amount is available in context for the current
            // fee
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
     * Retrieves the fees type information based on the provided fee type index. This
     * method is used to fetch the corresponding fees type details from a predefined set
     * of fee types.
     * 
     * @param feeTypeIndex The index used to identify the specific fees type.
     * @return The FeesType object associated with the given index, or null if not
     *         found. @AIGeneratedComment.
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


    /**
     * Checks if a waiver is allowed for the current role associated with the service
     * request. The method evaluates the role's permissions and determines if a waiver can
     * be applied within the given context.
     * 
     * @param serviceRequest The service request containing the role information.
     * @param ctx The delegate context for additional data required during processing.
     * @throws AlepoRollBackException if the waiver is not permitted for the current role
     *             or if there is a processing error. @AIGeneratedComment.
     */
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


    /**
     * Checks if the setup fee waiver is allowed for the current role within the context.
     * This private method ensures that the role associated with the current operation has
     * the necessary permissions to waive setup fees, throwing an exception if the waiver
     * is not permitted.
     *
     * @param serviceRequest The service request that may include a setup fee waiver.
     * @param ctx The delegate context containing role and permission information.
     * @throws AlepoRollBackException if the current role is not allowed to waive the
     *             setup fee. @AIGeneratedComment.
     */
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
     * Sets the execution order for a list of service requests. This method is used to
     * determine the sequence in which service requests should be processed, potentially
     * throwing exceptions if the service options are not found or if a system error
     * occurs.
     *
     * @param serviceRequests The list of service requests whose execution order is to be
     *            set.
     * @throws NoSuchServiceOptionsException if the service options associated with the
     *             requests are not found.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
     */
    public void setExceQutionOrder(List<ServiceRequest> serviceRequests) throws NoSuchServiceOptionsException, SystemException
    {
        Collections.sort(serviceRequests, new ServiceRequestExecutionOrder());
    }


    /**
     * Finalizes the services for a list of subscribers provided in the context. This
     * method is responsible for completing any pending operations and ensuring that the
     * subscriber services are in a consistent state upon completion.
     *
     * @param ctx The context containing the subscribers and their services.
     * @param users The subscribers whose services are to be finalized.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws AlepoRollBackException if there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
    public void finalizeSubscriberServices(DelegateContext ctx, Subscriber users) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> servicesTransactionsList = ServicesTransactionsLocalServiceUtil
                .getSubscriberNonCancelServices(users.getSubscriberIndex(), users.getProductIndex());
        logger.debug("list of ServicesTransactions for finalizing Subscriber" + servicesTransactionsList);
        for (ServicesTransactions servicesTransactions : servicesTransactionsList)
        {
            boolean isEsimService = servicesTransactions.isEsimService();
            ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(servicesTransactions, servicesTransactions.fetchSubscriber(),
                    servicesTransactions.fetchServiceOption(), ctx.getDateStamp());
            SubscriberLocalServiceUtil.removeSubscriberTokens(users, servicesTransactions.fetchServiceOption());
            ServiceBankFacade.getInstance().cancelBank(servicesTransactions);
            if (isEsimService)
            {
                handleEsimPostCancellation(ctx, servicesTransactions);
            }
        }
        logger.info("Subscriber's service and banks cancelled before finalize.");
    }


    /**
     * Updates the service details within the provided delegate context. This method
     * applies changes to a service, handling the necessary business logic, and ensures
     * that any updates are correctly persisted, with error handling for rollback
     * scenarios.
     *
     * @param ctx The delegate context containing the service details to be updated.
     * @throws AlepoRollBackException if there is an error that requires a transaction
     *             rollback.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs. @AIGeneratedComment.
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
            ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            Map<String, String> serviceParameters = serviceRequest.getInputDataParameters();
            updatedChangedAttributes.putAll(serviceParameters);
            if (ctx.getOperationCode().equalsIgnoreCase("updateSubscriberService"))
            {
                paramDifference(originalAttributes, updatedChangedAttributes, serviceTransactionIndex);
            }
            boolean isESimSwitchRequest = false;
            if (isESimService(serviceRequest))
            {
                isESimSwitchRequest = EsimActivityUtil.isESimSwitchRequest(servicesTransaction, serviceParameters);
                if (isESimSwitchRequest)
                {
                    validateEsimServiceCancellation(ctx, servicesTransaction);
                    EsimActivityUtil.processEsimInventoryAllocation(ctx, serviceRequest);
                }
            }
            // Update Service
            ServicesTransactionsLocalServiceUtil.updateServiceTransaction(serviceTransactionIndex, serviceRequest.getInputDataParameters(),
                    subscriber, subscriberDetail);
            //
            if (isESimSwitchRequest)
            {
                handleEsimPostUpdate(ctx, servicesTransaction);
            }
        }
        if (ctx.getOperationCode().equalsIgnoreCase("updateSubscriberService"))
        {
            ctx.setValue("changedAttributes", updatedChangedAttributes);
            ctx.setValue("originalAttributes", originalAttributes);
        }
    }


    /**
     * Calculates the difference between the original and updated attributes for a service
     * transaction. This private method is utilized to identify changes in parameters and
     * may be used for auditing or rollback purposes.
     *
     * @param originalAttributes The original set of attributes before any updates.
     * @param updatedChangedAttributes The updated set of attributes after changes.
     * @param serviceTransactionIndex The index of the service transaction for which the
     *            difference is calculated. @AIGeneratedComment.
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
     * Adds the original attributes to the context for a given service transaction index.
     * This private method is used internally to maintain the state of original parameters
     * before any modifications, ensuring that the original state can be referenced if
     * needed.
     *
     * @param originalAttributes The original attributes to be added to the context.
     * @param serviceTransactionIndex The index identifying the specific service
     *            transaction. @AIGeneratedComment.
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
     * Initiates the process of renewing a subscriber's service within the given context.
     * This method orchestrates the steps required to renew a service, including
     * validation, transaction handling, and exception management.
     *
     * @param ctx The delegate context that provides the necessary information for service
     *            renewal.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws AlepoRollBackException if there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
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
     * Renews the service for a subscriber based on the provided service transaction. This
     * method is responsible for extending the validity of a subscriber's service,
     * handling any necessary business logic and exception scenarios that may arise during
     * the process.
     *
     * @param serviceTransaction The service transaction that contains details for the
     *            renewal.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws AlepoRollBackException if there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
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


    /**
     * Processes the renewal of bank information for subscribers within the given context.
     * This method handles the business logic associated with updating subscribers' bank
     * details during a renewal operation, potentially throwing exceptions if the renewal
     * process fails.
     *
     * @param ctx The context in which the subscriber banks are to be renewed.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws AlepoRollBackException if there is an error that requires a transaction
     *             rollback. @AIGeneratedComment.
     */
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
     * Resets all tokens for a given subscriber and associated service transactions. This
     * method is typically called when a subscriber's session needs to be refreshed or
     * invalidated for security reasons, ensuring that old tokens cannot be reused.
     *
     * @param subscriber The subscriber whose tokens are to be reset.
     * @param servicesTransaction The service transactions associated with the
     *            subscriber. @AIGeneratedComment.
     */
    public void resetAllSubscriberAndServiceTokens(Subscriber subscriber, ServicesTransactions servicesTransaction)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions((long) servicesTransaction.getServiceOptionIndex());
        logger.debug("Subscriber service option : " + serviceOptions.getServiceOptionName());
        SubscriberLocalServiceUtil.setTokens(subscriber);
    }


    /**
     * Expires a service based on its transaction index. This method marks the service as
     * expired and performs any necessary cleanup or state updates.
     *
     * @param serviceTransactionIndex The index of the service transaction to be expired.
     * @throws PortalException If there is an issue specific to the portal environment.
     * @throws SystemException If there is a system-level error.
     * @throws AlepoRollBackException If there is a business logic error that requires
     *             transaction rollback. @AIGeneratedComment.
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
     * Cancels a service with fixed validity based on its transaction index. This method
     * specifically handles services that have a set duration and ensures they are
     * canceled appropriately.
     *
     * @param serviceTransactionIndex The index of the service transaction to be canceled.
     * @param requestDateTime The date and time when the cancellation request was
     *            made. @AIGeneratedComment.
     */
    public void cancelFixedValidityService(long serviceTransactionIndex, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException, AlepoCustomException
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
     * Cancels the service transaction and expires the associated subscriber. This method
     * is used to handle the scenario where a service cancellation leads to the
     * termination of a subscriber's account.
     *
     * @param serviceTransaction The service transaction that triggers the subscriber
     *            expiration.
     * @param requestDateTime The date and time when the service cancellation and
     *            subscriber expiration request was made. @AIGeneratedComment.
     */
    protected void cancelServiceAndExpireSubscriber(ServicesTransactions serviceTransaction, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException, AlepoCustomException
    {
        cancelService(serviceTransaction, requestDateTime);
        SubscriberLocalServiceUtil.expireSubscriber(serviceTransaction.fetchSubscriber(), serviceTransaction.fetchServiceOption());
    }


    /**
     * Processes the cancellation of an old service as part of a service transition or
     * upgrade. This method ensures that any previous service is properly canceled before
     * a new service is activated.
     *
     * @param ctx The delegate context for the current operation.
     * @throws AlepoRollBackException If a rollback is necessary due to a business logic
     *             error.
     * @throws SystemException If there is a system-level issue that prevents processing.
     * @throws NumberFormatException If there is an issue with number formatting during
     *             processing.
     * @throws PortalException If there is an issue specific to the portal
     *             environment. @AIGeneratedComment.
     */
    public void processForCancelOldService(DelegateContext ctx)
            throws AlepoRollBackException, SystemException, NumberFormatException, PortalException, AlepoCustomException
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
                        // Setting operation Name cancel service as Provisioning
                        // scripts
                        // written are tightly coupled (logic is based on
                        // operation
                        // name)
                        ctx.setOperationCode(PipelineOperationsConstants.CANCELSERVICE);
                        // skip to reset subscriptionIdentifier as it is a
                        // purchase
                        // request of same service and different service option
                        ctx.setValue("skipResettingIdentifier", "true");
                        ctx.setValue("optionSwitch", "1");
                        ctx.setValue("isFromPurchaseService", "true");
                    }
                    for (ServicesTransactions servicesTransactions : servicesTransactionList)
                    {
                        boolean forceCancel = false;
                        if (servicesTransactions.isEsimService())
                        {
                            forceCancel = Boolean.parseBoolean((String) ctx.getValue("forceCancellationOfEsimService"));
                        }
                        invokeCancelService(servicesTransactions, servicesTransactions.fetchServiceOption(), true, forceCancel);
                        canceledServicesTransactionIndex.add(String.valueOf(servicesTransactions.getServiceTransactionIndex()));
                    }
                }
                finally
                {
                    ctx.setOperationCode(operationName);
                    // Context in thread local is changed in case of eSIM to Physical SIM
                    // switch, so resetting context in thread local
                    DelegateHandlerThreadLocal.getThreadObect().setContext(ctx);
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


    public void handleEsimPostCancelOrUpdate(DelegateContext ctx, ServicesTransactions serviceTransaction)
    {
        boolean isBlockICCID = Boolean.parseBoolean(ctx.getStringValue("isBlockICCID"));
        boolean isPurchaseOperation = Boolean.parseBoolean(ctx.getStringValue("isPurchaseRequest"));
        if (isBlockICCID)
        {
            blockICCID(ctx.getStringValue("iccidToBlock"));
        }
        else if (isPurchaseOperation)
        {
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(ctx.getStringValue("ICCID"));
            EsimActivityUtil.processESimCancelOrder(ctx.getStringValue("EID"), ctx.getStringValue("ICCID"), ctx.getStringValue("subscriberIndex"),
                    inventory, true, true);
        }
    }


    public void handleEsimPostCancellation(DelegateContext ctx, ServicesTransactions serviceTransaction)
    {
        handleEsimPostCancelOrUpdate(ctx, serviceTransaction);
    }


    public void handleEsimPostUpdate(DelegateContext ctx, ServicesTransactions serviceTransaction)
    {
        handleEsimPostCancelOrUpdate(ctx, serviceTransaction);
    }


    public void validateEsimServiceCancellation(DelegateContext ctx, ServicesTransactions servicesTransactions)
    {
        String iccidValue = servicesTransactions.getServiceParameterValue(StringPoolExt.ICCID);
        String eidValue = servicesTransactions.getServiceParameterValue(StringPoolExt.EID);
        ctx.setValue("ICCID", iccidValue);
        ctx.setValue("EID", eidValue);
        InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccidValue);
        int esimStatus = inventoryRepository.getEsimStatus();
        boolean isAllowCancel = true;
        boolean forceCancel = Boolean.parseBoolean((String) ctx.getValue("forceCancellationOfEsimService"));
        if (esimStatus == InventoryState.INSTALLED.getIntValue() || esimStatus == InventoryState.DOWNLOADED.getIntValue())
        {
            isAllowCancel = false;
            if (forceCancel)
            {
                ctx.setValue("isBlockICCID", "true");
                ctx.setValue("iccidToBlock", iccidValue);
            }
        }
        if (!isAllowCancel && !forceCancel)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ESIM_SERVICE_CANCEL_NOT_ALLOWED);
        }
    }


    /**
     * Invokes the cancellation process for a service transaction with a specific service
     * option. This method is used internally to encapsulate the common cancellation logic
     * for different service options.
     *
     * @param servicesTransactions The service transaction to be canceled.
     * @param optionToPurchase The service option that was intended to be purchased before
     *            cancellation. @AIGeneratedComment.
     */
    protected void invokeCancelService(ServicesTransactions servicesTransactions, ServiceOptions optionToPurchase)
            throws NumberFormatException, PortalException, SystemException, AlepoRollBackException, AlepoCustomException
    {
        invokeCancelService(servicesTransactions, optionToPurchase, false, false);
    }


    /**
     * Invokes the cancellation process for a service transaction with the option to skip
     * setting tokens. This method is an internal operation used to handle the
     * cancellation logic with additional control.
     *
     * @param servicesTransactions The service transaction to be canceled.
     * @param optionToCancel The specific service option that is to be canceled.
     * @param skipSettingTokens Flag indicating whether to skip setting tokens during the
     *            cancellation process. @AIGeneratedComment.
     */
    protected void invokeCancelService(ServicesTransactions servicesTransactions, ServiceOptions optionToCancel, boolean skipSettingTokens,
            boolean forceCancel) throws NumberFormatException, PortalException, SystemException, AlepoRollBackException, AlepoCustomException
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
        cancelServiceContext.setValue("forceCancellationOfEsimService", String.valueOf(forceCancel));
        cancelServiceContext.setValue(Subscriber.class.getName(), subscriber);
        cancelServiceContext.setValue(SubscriberDetail.class.getName(), subscriberDetail);;
        if (skipSettingTokens)
        {
            cancelServiceContext.setValue("skipSettingSubscriberTokens", "true");
        }
        ServiceFacade servicefacade = ServiceFacade.getInstance(cancelServiceContext.getOperationCode());
        DelegateResponse delegateResponse = servicefacade.cancelSubscriberService(cancelServiceContext);
        revokeScheduledEopCancellation(servicesTransactions);
        if (delegateResponse.getStatusCode() != 0)
        {
            throw new AlepoRollBackException(delegateResponse);
        }
    }


    /**
     * Revokes any scheduled End of Period (EOP) service cancellation for the given
     * service transaction. This ensures that no lingering cancellation requests remain
     * after a service has been cancelled.
     *
     * @param servicesTransaction The service transaction to check for EOP cancellation
     * @throws AlepoCustomException if there's an error during the revocation process
     */
    private void revokeScheduledEopCancellation(ServicesTransactions servicesTransaction) throws AlepoCustomException
    {
        DelegateContext revocationContext = new DelegateContext();
        revocationContext.setValue("subscriberIndex", servicesTransaction.getUserIndex());
        revocationContext.setValue("serviceTransactionIndex", servicesTransaction.getServiceTransactionIndex());
        new ManageServiceEOPRequestProcessor("revoke").process(revocationContext);
    }


    /**
     * Cancels the specified service transaction immediately, without waiting for the end
     * of the period. This method handles the necessary updates to the service transaction
     * and system state.
     *
     * @param serviceTransaction The service transaction to cancel.
     * @param requestDateTime The date and time when the cancellation request was
     *            made. @AIGeneratedComment.
     */
    public void cancelService(ServicesTransactions serviceTransaction, Date requestDateTime)
            throws PortalException, SystemException, AlepoRollBackException, AlepoCustomException
    {
        ServicesTransactionsLocalServiceUtil.cancelServiceTransaction(serviceTransaction, serviceTransaction.fetchSubscriber(),
                serviceTransaction.fetchServiceOption(), requestDateTime);
        revokeScheduledEopCancellation(serviceTransaction);
        ServiceBankFacade.getInstance().cancelBank(serviceTransaction);
    }


    /**
     * Validates if the update operation can be performed on the service of the specified
     * type. This method checks for service-specific constraints and throws exceptions if
     * the update is not allowed.
     *
     * @param serviceName The name of the service to validate for update.
     * @throws AlepoRollBackException If there is a business logic error that requires
     *             rolling back the transaction.
     * @throws SystemException If there is a system-level error.
     * @throws NoSuchServicesException If the specified service does not
     *             exist. @AIGeneratedComment.
     */
    public void validateUpdateServiceByType(String serviceName) throws AlepoRollBackException, SystemException, NoSuchServicesException
    {
        Services service = ServicesLocalServiceUtil.getServices(serviceName);
        if (service.getServiceType() == 1)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FRIENDS_AND_FAMILY_SERVICE_NOT_ALLOWED_TO_UPDATE);
        }
    }


    /**
     * Cancels the service at the end of the period (EOP) based on the service transaction
     * provided. This involves updating the service transaction's state and handling any
     * necessary cleanup.
     *
     * @param ctx The delegate context for the current operation.
     * @param serviceTransaction The service transaction to be canceled.
     * @param requestDateTime The date and time when the cancellation request was
     *            made. @AIGeneratedComment.
     */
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


    /**
     * Retrieves a list of ServicesTransactions that match the specified service
     * identifier key and value. This method is typically used to find all transactions
     * associated with a particular service attribute.
     *
     * @param identifierKey The key of the service identifier to match.
     * @param identifierValue The value of the service identifier to match.
     * @return A list of ServicesTransactions that correspond to the given identifier key
     *         and value. @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServicesTransactionsByServiceIdentifier(String identifierKey, String identifierValue)
            throws SystemException, AlepoRollBackException, NoSuchServicesTransactionsException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
        return ServicesTransactionsLocalServiceUtil
                .getServiceTransactionsBySubscriptionIdentifierIndex(subscriptionIdentifier.getSubscriptionIdentifierIndex());
    }


    /**
     * Retrieves the value of a specific parameter from a service transaction. This method
     * is used to access configurable parameters that may affect the behavior or
     * properties of a service transaction.
     *
     * @param serviceTransaction The service transaction from which to retrieve the
     *            parameter value.
     * @param serviceParameterName The name of the parameter whose value is to be
     *            retrieved.
     * @return The value of the specified service parameter, or null if not
     *         found. @AIGeneratedComment.
     */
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
     * Freezes services for a subscriber as specified in the freeze requests. This method
     * can optionally extend the validity of the service during the freeze period.
     * Freezing services temporarily suspends them, typically for administrative reasons.
     *
     * @param subscriber The subscriber whose services are to be frozen.
     * @param freezeRequests The freeze requests containing the details of which services
     *            to freeze.
     * @param extendValidity If true, the service validity period will be extended
     *            accordingly. @AIGeneratedComment.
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
     * Unfreezes services for a subscriber based on the provided freeze request details.
     * This method also has the option to extend the validity of the service if required.
     * Unfreezing restores the service to its normal operational state after a temporary
     * suspension.
     *
     * @param subscriber The subscriber whose services are to be unfrozen.
     * @param freezeRequests The details of the freeze requests to process for unfreezing.
     * @param extendValidity If true, extends the validity period of the
     *            service. @AIGeneratedComment.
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


    /**
     * Blocks a service based on the provided service transaction index. This method is
     * used to temporarily suspend or restrict a service, typically due to non-compliance
     * or other predefined criteria.
     *
     * @param serviceTransactionIndex The index identifying the service transaction to
     *            block.
     * @throws PortalException If portal-specific errors occur during the blocking
     *             process.
     * @throws SystemException If system-level issues prevent the service from being
     *             blocked. @AIGeneratedComment.
     */
    public void blockService(long serviceTransactionIndex) throws PortalException, SystemException
    {
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        servicesTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(servicesTransaction);
        servicesTransaction.setState(ServiceState.BLOCKED.getIntValue());
        servicesTransaction.setBarringStatus(1);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
    }


    /**
     * Unblocks a previously blocked service using the service transaction index as a
     * reference. This method is responsible for changing the state of the service to
     * allow normal operations after it was temporarily restricted or suspended.
     *
     * @param serviceTransactionIndex The index of the service transaction to unblock.
     * @throws PortalException If portal-specific issues arise during the unblocking
     *             process.
     * @throws SystemException If system-level problems occur that prevent the service
     *             from being unblocked. @AIGeneratedComment.
     */
    public void unBlockService(long serviceTransactionIndex) throws PortalException, SystemException
    {
        ServicesTransactions servicesTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        servicesTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(servicesTransaction);
        servicesTransaction.setState(ServiceState.ACTIVE.getIntValue());
        servicesTransaction.setBarringStatus(0);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
    }


    /**
     * Activates the service associated with the current delegate context. This method
     * handles the complete process of activating a service, including resource
     * allocation, state changes, and potentially triggering other dependent actions.
     *
     * @param ctx The delegate context that contains service transaction details for
     *            activation.
     * @throws AlepoRollBackException If an error during activation necessitates a
     *             transaction rollback.
     * @throws PortalException If there are portal-specific errors during service
     *             activation.
     * @throws SystemException If a system-level error occurs that impedes the service
     *             activation. @AIGeneratedComment.
     */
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


    /**
     * Activates a service based on a given transaction index within a delegate context.
     * This private method is used internally to process the activation of an individual
     * service and may update the state of the service transaction.
     *
     * @param ctx The delegate context with the relevant service information.
     * @param serviceTransactionIndex The index identifying the specific service
     *            transaction to activate.
     * @return A string indicating the result of the service activation.
     * @throws PortalException If portal-specific activation errors occur.
     * @throws SystemException If system-level issues prevent service activation.
     * @throws AlepoRollBackException If an error requires rolling back the
     *             transaction. @AIGeneratedComment.
     */
    private String activateService(DelegateContext ctx, long serviceTransactionIndex) throws PortalException, SystemException, AlepoRollBackException
    {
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
     * Allocates the necessary inventory for services within the delegate context. It is a
     * general method that handles the allocation for any number of services specified
     * within the context, ensuring each service has the required resources.
     *
     * @param ctx The delegate context that includes all the service and inventory
     *            information.
     * @throws AlepoRollBackException If an error necessitates a transaction rollback.
     * @throws PortalException If there are errors specific to the portal during
     *             allocation.
     * @throws SystemException If there are system-level errors that affect the allocation
     *             process. @AIGeneratedComment.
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
     * Allocates inventory for a single service within the provided delegate context. This
     * method focuses on ensuring that the necessary resources are available for an
     * individual service, as opposed to shared resources across multiple services.
     *
     * @param ctx The delegate context containing the service details and inventory
     *            requirements.
     * @throws AlepoRollBackException If a rollback is necessary due to an allocation
     *             failure.
     * @throws PortalException If portal-specific errors occur during inventory
     *             allocation.
     * @throws SystemException If system-level issues prevent proper inventory
     *             allocation. @AIGeneratedComment.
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
     * Allocates shared inventory resources within a given delegate context. This method
     * ensures that shared resources are properly distributed among all services that
     * require them.
     *
     * @param ctx The delegate context containing service and inventory information.
     * @throws AlepoRollBackException If an error occurs that requires a transaction
     *             rollback.
     * @throws PortalException If there are portal-specific errors during the allocation.
     * @throws SystemException If a system-level error occurs during the allocation
     *             process. @AIGeneratedComment.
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


    /**
     * Handles the cancellation of a subscriber's service. This method serves as the entry
     * point for canceling services associated with a subscriber. It prepares the
     * necessary data, invokes the cancellation process, and returns the cancellation
     * result.
     *
     * @param ctx The context containing subscriber and service information for
     *            cancellation.
     * @return The response object encapsulating the result of the cancellation
     *         operation. @AIGeneratedComment.
     */
    public DelegateResponse cancelSubscriberService(DelegateContext ctx)
    {
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            long subscriptionIdentifierIndex = GetterUtil.getLong((String) ctx.getValue("subscriptionIdentifierIndex"), 0);
            String serviceTransactionIndexValue = ctx.getStringValue("serviceTransactionIndex");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            // If serviceTransactionIndexes present in the request then cancel
            // only those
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
            // If the subscriptionIdentifierIndex is present in the request then
            // cancel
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
     * Cancels all services for a given subscriber. This method orchestrates the
     * cancellation of multiple services by iterating over the service transactions list.
     * It manages the cancellation process, handles exceptions, and updates the response
     * accordingly.
     *
     * @param serviceTransactionsList The list of service transactions to be canceled.
     * @param subscriber The subscriber whose services are to be canceled.
     * @param ctx The context providing necessary data for the cancellation process.
     * @param response The response object to record the outcome of the cancellations.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             cancellation process. @AIGeneratedComment.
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
                try
                {
                    cancelSingleService(serviceTransaction, subscriber, ctx);
                }
                catch (AlepoCustomException e)
                {
                }
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
        }
    }


    /**
     * Updates the context with the indexes of services and transactions. This method is
     * responsible for maintaining the current state of service transactions within the
     * given context. It ensures that the context reflects the most recent changes to the
     * service transactions list.
     *
     * @param serviceTransactionsList The list of service transactions to be indexed.
     * @param ctx The delegate context to be updated with the
     *            indexes. @AIGeneratedComment.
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


    /**
     * Cancels a single service for a subscriber. This method handles the cancellation of
     * a service for a subscriber, updating the service transaction and maintaining the
     * context state throughout the process.
     *
     * @param serviceTransaction The transaction record of the service to be canceled.
     * @param subscriber The subscriber whose service is to be canceled.
     * @param ctx The delegate context that provides additional information required
     *            during cancellation. @AIGeneratedComment.
     */
    private void cancelSingleService(ServicesTransactions serviceTransaction, Subscriber subscriber, DelegateContext ctx)
            throws PortalException, SystemException, AlepoRollBackException, AlepoCustomException
    {
        boolean isPurchaseOperation = GetterUtil.getBoolean((String) ctx.getValue("isPurchaseRequest", "false"), false);
        SortedMap<String, Object> parameterAttributesBeforeCancel = new TreeMap<String, Object>();
        SortedMap<String, Object> parameterAttributesAfterCancel = new TreeMap<String, Object>();
        addOriginalParametersInContext(parameterAttributesBeforeCancel, serviceTransaction.getServiceTransactionIndex());
        if (!isPurchaseOperation)
        {
            ServicesTransactionsLocalServiceUtil.validateIfServiceEligibleToCancel(serviceTransaction, ctx.getDateStamp());
        }
        BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(subscriber.getBillingPolicyIndex());
        if (billingPolicy.isIsBillInAdvance())
        {
            serviceTransaction.setServiceBillState(1);
            logger.debug("Setting ServiceBillState to 1 as service is already charged for auto approved plan.");
        }
        boolean isEsimService = serviceTransaction.isEsimService();
        if (isEsimService)
        {
            validateEsimServiceCancellation(ctx, serviceTransaction);
        }
        // Cancel Service
        ServiceFacade serviceFacade = ServiceFacade.getInstance(ctx.getOperationCode());
        serviceFacade.cancelService(serviceTransaction, ctx.getDateStamp());
        //
        if (isEsimService)
        {
            handleEsimPostCancellation(ctx, serviceTransaction);
        }
        if (ctx.getOperationCode().equalsIgnoreCase(CANCEL_SERVICE))
        {
            paramDifference(parameterAttributesAfterCancel, parameterAttributesBeforeCancel, serviceTransaction.getServiceTransactionIndex());
            ctx.setValue("originalAttributes", parameterAttributesBeforeCancel);
            ctx.setValue("changedAttributes", parameterAttributesAfterCancel);
        }
    }


    /**
     * Helper method to determine if an external action (activation or cancellation) is
     * required based on subscription type and action type. This method is used internally
     * to abstract the common logic for checking external action requirements.
     *
     * @param subscriptionType The type of subscription to check.
     * @param actionType The type of action to check (e.g., 'activation' or
     *            'cancellation').
     * @return True if an external action is required, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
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


    /**
     * Determines if an external activation process is necessary for a given subscription
     * type. This method checks if the subscription type requires an external system to
     * handle service activation.
     *
     * @param subscriptionType The type of subscription to check for external activation
     *            requirements.
     * @return True if external activation is required, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isExternalActivationRequired(String subscriptionType) throws PortalException, SystemException
    {
        return isExternalActionRequired(subscriptionType, "Activation");
    }


    /**
     * Determines if an external cancellation process is necessary for a given
     * subscription type. This method checks if the subscription type requires an external
     * system to handle service cancellation.
     *
     * @param subscriptionType The type of subscription to check for external cancellation
     *            requirements.
     * @return True if external cancellation is required, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs. @AIGeneratedComment.
     */
    public boolean isExternalCancellationRequired(String subscriptionType) throws PortalException, SystemException
    {
        return isExternalActionRequired(subscriptionType, "Cancellation");
    }


    /**
     * Initiates the provisioning of services to an external system. This method triggers
     * the process to provision services as part of an external system's requirements. It
     * may involve communicating with external APIs, updating the transaction status, and
     * handling context data.
     *
     * @param servicesTransaction The transaction data for the services being provisioned.
     * @param serviceRequest The service request details.
     * @param ctx The context with additional information for
     *            provisioning. @AIGeneratedComment.
     */
    public void initiateExternalProvisioning(ServicesTransactions servicesTransaction, ServiceRequest serviceRequest, DelegateContext ctx)
            throws AlepoRollBackException
    {
        try
        {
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
            // advice.serviceTxnUpdateProvisioningAdvice(null,
            // servicesTransactionsClone);
            ctx.setValue("skipBilling", "true");
        }
        catch (Throwable e)
        {
            logger.error(e);
            throw new AlepoRollBackException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_PROVISION_SERVICE);
        }
    }


    /**
     * Checks if the subscriber's service is in an allowed state. This method verifies
     * that the subscriber's current service state is not in the list of prohibited
     * states.
     *
     * @param subscriber The subscriber whose service state is to be checked.
     * @param notAllowedStateList A list of service states that are not permitted.
     * @return True if the service state is allowed, false if it is in the
     *         notAllowedStateList. @AIGeneratedComment.
     */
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
     * Executes the migration of purchased services within the system. This method handles
     * the logic of transferring service data as part of a migration process. It may
     * involve updating service records, handling exceptions, and ensuring data
     * consistency.
     *
     * @param ctx The context object containing necessary data for migration.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific error occurs.
     * @throws AlepoRollBackException If a rollback is required due to a failure in the
     *             migration process. @AIGeneratedComment.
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


    private boolean isESimService(ServiceRequest serviceRequest)
    {
        try
        {
            ServiceParameters serviceParameter = ServiceParametersLocalServiceUtil.findParameterServiceAndServiceOptions(StringPoolExt.ESIM,
                    (int) serviceRequest.getServiceIndex(), (int) serviceRequest.getServiceOptionIndex());
            return serviceParameter.getDefaultValue().equals(StringPoolExt.ESIM_TRUE);
        }
        catch (SystemException e)
        {
            return false;
        }
    }


    private void blockICCID(String iccid)
    {
        try
        {
            logger.info("Blocking ICCID inventory " + iccid);
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccid);
            InventoryRepositoryLocalServiceUtil.blockInventory(inventory);
        }
        catch (SystemException | PortalException e)
        {
            logger.error(e);
        }
    }
}
